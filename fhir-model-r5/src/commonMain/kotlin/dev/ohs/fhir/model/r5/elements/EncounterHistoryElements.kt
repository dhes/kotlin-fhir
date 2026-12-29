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

package dev.ohs.fhir.model.r5.elements

import dev.ohs.fhir.model.r5.EncounterHistory
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object EncounterHistoryElements :
  TypeElements(
    "EncounterHistory",
    listOf(
      "id",
      "meta",
      "implicitRules",
      "language",
      "text",
      "contained",
      "extension",
      "modifierExtension",
      "encounter",
      "identifier",
      "status",
      "class",
      "type",
      "serviceType",
      "subject",
      "subjectStatus",
      "actualPeriod",
      "plannedStartDate",
      "plannedEndDate",
      "length",
      "location",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as EncounterHistory
    return when (name) {
      "id" -> value.id
      "meta" -> value.meta
      "implicitRules" -> value.implicitRules
      "language" -> value.language
      "text" -> value.text
      "contained" -> value.contained
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "encounter" -> value.encounter
      "identifier" -> value.identifier
      "status" -> value.status
      "class" -> value.`class`
      "type" -> value.type
      "serviceType" -> value.serviceType
      "subject" -> value.subject
      "subjectStatus" -> value.subjectStatus
      "actualPeriod" -> value.actualPeriod
      "plannedStartDate" -> value.plannedStartDate
      "plannedEndDate" -> value.plannedEndDate
      "length" -> value.length
      "location" -> value.location
      else -> null
    }
  }
}

internal object EncounterHistoryLocationElements :
  TypeElements(
    "EncounterHistory.location",
    listOf("id", "extension", "modifierExtension", "location", "form"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as EncounterHistory.Location
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "location" -> value.location
      "form" -> value.form
      else -> null
    }
  }
}
