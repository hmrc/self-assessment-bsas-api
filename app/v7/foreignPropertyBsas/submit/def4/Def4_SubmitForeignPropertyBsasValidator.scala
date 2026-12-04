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

package v7.foreignPropertyBsas.submit.def4

import api.controllers.validators.Validator
import api.controllers.validators.resolvers.*
import api.models.errors.MtdError
import api.models.domain.TaxYear
import cats.data.Validated
import cats.data.Validated.Valid
import cats.implicits.*
import play.api.libs.json.JsValue
import v7.foreignPropertyBsas.submit.def4.model.request.{Def4_SubmitForeignPropertyBsasRequestBody, Def4_SubmitForeignPropertyBsasRequestData}
import v7.foreignPropertyBsas.submit.model.request.SubmitForeignPropertyBsasRequestData

object Def4_SubmitForeignPropertyBsasValidator extends ResolverSupport {

  private val resolveJson = ResolveNonEmptyJsonObject.resolver[Def4_SubmitForeignPropertyBsasRequestBody]
}

class Def4_SubmitForeignPropertyBsasValidator(nino: String, calculationId: String, taxYear: String, body: JsValue)
    extends Validator[SubmitForeignPropertyBsasRequestData] {
  import Def4_SubmitForeignPropertyBsasValidator.*

  def validate: Validated[Seq[MtdError], SubmitForeignPropertyBsasRequestData] = {
    (
      ResolveNino(nino),
      ResolveCalculationId(calculationId),
      Valid(TaxYear.fromMtd(taxYear)),
      resolveJson(body)
    ).mapN(Def4_SubmitForeignPropertyBsasRequestData.apply) andThen Def4_SubmitForeignPropertyBsasRulesValidator.validateBusinessRules
  }

}
