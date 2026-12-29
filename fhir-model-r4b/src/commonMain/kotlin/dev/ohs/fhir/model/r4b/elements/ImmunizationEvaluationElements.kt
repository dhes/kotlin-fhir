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

import dev.ohs.fhir.model.r4b.ImmunizationEvaluation
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object ImmunizationEvaluationElements :
  TypeElements(
    "ImmunizationEvaluation",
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
      "status",
      "patient",
      "date",
      "authority",
      "targetDisease",
      "immunizationEvent",
      "doseStatus",
      "doseStatusReason",
      "description",
      "series",
      "doseNumber",
      "seriesDoses",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ImmunizationEvaluation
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
      "status" -> value.status
      "patient" -> value.patient
      "date" -> value.date
      "authority" -> value.authority
      "targetDisease" -> value.targetDisease
      "immunizationEvent" -> value.immunizationEvent
      "doseStatus" -> value.doseStatus
      "doseStatusReason" -> value.doseStatusReason
      "description" -> value.description
      "series" -> value.series
      "doseNumber" -> value.doseNumber
      "seriesDoses" -> value.seriesDoses
      else -> null
    }
  }
}
