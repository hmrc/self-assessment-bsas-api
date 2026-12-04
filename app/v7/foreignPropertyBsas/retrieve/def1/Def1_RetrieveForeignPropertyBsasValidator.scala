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

package v7.foreignPropertyBsas.retrieve.def1

import api.controllers.validators.Validator
import api.controllers.validators.resolvers.{ResolveCalculationId, ResolveNino}
import api.models.errors.MtdError
import api.models.domain.TaxYear
import cats.data.Validated
import cats.data.Validated.*
import cats.implicits.*
import v7.foreignPropertyBsas.retrieve.def1.model.request.Def1_RetrieveForeignPropertyBsasRequestData
import v7.foreignPropertyBsas.retrieve.model.request.RetrieveForeignPropertyBsasRequestData

class Def1_RetrieveForeignPropertyBsasValidator(nino: String, calculationId: String, taxYear: String)
    extends Validator[RetrieveForeignPropertyBsasRequestData] {

  def validate: Validated[Seq[MtdError], RetrieveForeignPropertyBsasRequestData] =
    (
      ResolveNino(nino),
      ResolveCalculationId(calculationId),
      Valid(TaxYear.fromMtd(taxYear))
    ).mapN(Def1_RetrieveForeignPropertyBsasRequestData.apply)

}
