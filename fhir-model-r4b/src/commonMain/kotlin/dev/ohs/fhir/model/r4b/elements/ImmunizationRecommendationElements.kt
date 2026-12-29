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

import dev.ohs.fhir.model.r4b.ImmunizationRecommendation
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object ImmunizationRecommendationElements :
  TypeElements(
    "ImmunizationRecommendation",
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
      "patient",
      "date",
      "authority",
      "recommendation",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ImmunizationRecommendation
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
      "patient" -> value.patient
      "date" -> value.date
      "authority" -> value.authority
      "recommendation" -> value.recommendation
      else -> null
    }
  }
}

internal object ImmunizationRecommendationRecommendationElements :
  TypeElements(
    "ImmunizationRecommendation.recommendation",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "vaccineCode",
      "targetDisease",
      "contraindicatedVaccineCode",
      "forecastStatus",
      "forecastReason",
      "dateCriterion",
      "description",
      "series",
      "doseNumber",
      "seriesDoses",
      "supportingImmunization",
      "supportingPatientInformation",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ImmunizationRecommendation.Recommendation
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "vaccineCode" -> value.vaccineCode
      "targetDisease" -> value.targetDisease
      "contraindicatedVaccineCode" -> value.contraindicatedVaccineCode
      "forecastStatus" -> value.forecastStatus
      "forecastReason" -> value.forecastReason
      "dateCriterion" -> value.dateCriterion
      "description" -> value.description
      "series" -> value.series
      "doseNumber" -> value.doseNumber
      "seriesDoses" -> value.seriesDoses
      "supportingImmunization" -> value.supportingImmunization
      "supportingPatientInformation" -> value.supportingPatientInformation
      else -> null
    }
  }
}

internal object ImmunizationRecommendationRecommendationDateCriterionElements :
  TypeElements(
    "ImmunizationRecommendation.recommendation.dateCriterion",
    listOf("id", "extension", "modifierExtension", "code", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ImmunizationRecommendation.Recommendation.DateCriterion
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "value" -> value.`value`
      else -> null
    }
  }
}
