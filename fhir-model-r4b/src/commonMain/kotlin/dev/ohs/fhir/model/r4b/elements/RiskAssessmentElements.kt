/*
 * Copyright 2026 Open Health Stack Foundation
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *       http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package dev.ohs.fhir.model.r4b.elements

import dev.ohs.fhir.model.r4b.RiskAssessment
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object RiskAssessmentElements :
  TypeElements(
    "RiskAssessment",
    listOf(
      "id",
      "meta",
      "implicitRules",
      "language",
      "text",
      "contained",
      "extension",
      "modifierExtension",
      "identifier",
      "basedOn",
      "parent",
      "status",
      "method",
      "code",
      "subject",
      "encounter",
      "occurrence",
      "condition",
      "performer",
      "reasonCode",
      "reasonReference",
      "basis",
      "prediction",
      "mitigation",
      "note",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as RiskAssessment
    return when (name) {
      "id" -> value.id
      "meta" -> value.meta
      "implicitRules" -> value.implicitRules
      "language" -> value.language
      "text" -> value.text
      "contained" -> value.contained
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "identifier" -> value.identifier
      "basedOn" -> value.basedOn
      "parent" -> value.parent
      "status" -> value.status
      "method" -> value.method
      "code" -> value.code
      "subject" -> value.subject
      "encounter" -> value.encounter
      "occurrence" -> value.occurrence
      "condition" -> value.condition
      "performer" -> value.performer
      "reasonCode" -> value.reasonCode
      "reasonReference" -> value.reasonReference
      "basis" -> value.basis
      "prediction" -> value.prediction
      "mitigation" -> value.mitigation
      "note" -> value.note
      else -> null
    }
  }
}

internal object RiskAssessmentPredictionElements :
  TypeElements(
    "RiskAssessment.prediction",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "outcome",
      "probability",
      "qualitativeRisk",
      "relativeRisk",
      "when",
      "rationale",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as RiskAssessment.Prediction
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "outcome" -> value.outcome
      "probability" -> value.probability
      "qualitativeRisk" -> value.qualitativeRisk
      "relativeRisk" -> value.relativeRisk
      "when" -> value.`when`
      "rationale" -> value.rationale
      else -> null
    }
  }
}
