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

import dev.ohs.fhir.model.r5.AllergyIntolerance
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object AllergyIntoleranceElements :
  TypeElements(
    "AllergyIntolerance",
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
      "clinicalStatus",
      "verificationStatus",
      "type",
      "category",
      "criticality",
      "code",
      "patient",
      "encounter",
      "onset",
      "recordedDate",
      "participant",
      "lastOccurrence",
      "note",
      "reaction",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as AllergyIntolerance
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
      "clinicalStatus" -> value.clinicalStatus
      "verificationStatus" -> value.verificationStatus
      "type" -> value.type
      "category" -> value.category
      "criticality" -> value.criticality
      "code" -> value.code
      "patient" -> value.patient
      "encounter" -> value.encounter
      "onset" -> value.onset
      "recordedDate" -> value.recordedDate
      "participant" -> value.participant
      "lastOccurrence" -> value.lastOccurrence
      "note" -> value.note
      "reaction" -> value.reaction
      else -> null
    }
  }
}

internal object AllergyIntoleranceParticipantElements :
  TypeElements(
    "AllergyIntolerance.participant",
    listOf("id", "extension", "modifierExtension", "function", "actor"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as AllergyIntolerance.Participant
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "function" -> value.function
      "actor" -> value.actor
      else -> null
    }
  }
}

internal object AllergyIntoleranceReactionElements :
  TypeElements(
    "AllergyIntolerance.reaction",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "substance",
      "manifestation",
      "description",
      "onset",
      "severity",
      "exposureRoute",
      "note",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as AllergyIntolerance.Reaction
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "substance" -> value.substance
      "manifestation" -> value.manifestation
      "description" -> value.description
      "onset" -> value.onset
      "severity" -> value.severity
      "exposureRoute" -> value.exposureRoute
      "note" -> value.note
      else -> null
    }
  }
}
