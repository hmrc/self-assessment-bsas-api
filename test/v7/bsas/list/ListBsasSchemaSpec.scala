/*
 * Copyright 2025 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package v7.bsas.list

import api.models.domain.{TaxYear, TaxYearPropertyCheckSupport, TaxYearTestSupport}
import api.models.errors.{RuleTaxYearRangeInvalidError, TaxYearFormatError, RuleTaxYearNotSupportedError}
import api.utils.UnitSpec
import cats.data.Validated.{Invalid, Valid}
import org.scalatestplus.scalacheck.ScalaCheckDrivenPropertyChecks

class ListBsasSchemaSpec extends UnitSpec with ScalaCheckDrivenPropertyChecks with TaxYearPropertyCheckSupport with TaxYearTestSupport {

  "schema lookup" when {
    "a valid tax year is present" must {
      "use Def1 for supported tax years from 2019-20 to 2024-25" in {
        forTaxYearsInRange(
          TaxYear.fromMtd("2019-20"),
          TaxYear.fromMtd("2024-25")
        ) { taxYear =>
          ListBsasSchema.schemaFor(taxYear.asMtd) shouldBe
            Valid(ListBsasSchema.Def1)
        }
      }

      "use Def2 for tax years from 2025-26" in {
        forTaxYearsFrom(TaxYear.fromMtd("2025-26")) { taxYear =>
          ListBsasSchema.schemaFor(taxYear.asMtd) shouldBe Valid(ListBsasSchema.Def2)
        }
      }

      "return RuleTaxYearNotSupportedError for a tax year earlier than 2019-20" in {
        ListBsasSchema.schemaFor("2018-19") shouldBe
          Invalid(Seq(RuleTaxYearNotSupportedError))
      }
    }

    "the tax year is present but not valid" when {
      "the tax year format is invalid" must {
        "return a TaxYearFormatError" in {
          ListBsasSchema.schemaFor("NotATaxYear") shouldBe Invalid(Seq(TaxYearFormatError))
        }
      }

      "the tax year range is invalid" must {
        "return a RuleTaxYearRangeInvalidError" in {
          ListBsasSchema.schemaFor("2020-99") shouldBe Invalid(Seq(RuleTaxYearRangeInvalidError))
        }
      }
    }
  }

}
