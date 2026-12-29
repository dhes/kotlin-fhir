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

import dev.ohs.fhir.model.r5.FamilyMemberHistory
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object FamilyMemberHistoryElements :
  TypeElements(
    "FamilyMemberHistory",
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
      "instantiatesCanonical",
      "instantiatesUri",
      "status",
      "dataAbsentReason",
      "patient",
      "date",
      "participant",
      "name",
      "relationship",
      "sex",
      "born",
      "age",
      "estimatedAge",
      "deceased",
      "reason",
      "note",
      "condition",
      "procedure",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as FamilyMemberHistory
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
      "instantiatesCanonical" -> value.instantiatesCanonical
      "instantiatesUri" -> value.instantiatesUri
      "status" -> value.status
      "dataAbsentReason" -> value.dataAbsentReason
      "patient" -> value.patient
      "date" -> value.date
      "participant" -> value.participant
      "name" -> value.name
      "relationship" -> value.relationship
      "sex" -> value.sex
      "born" -> value.born
      "age" -> value.age
      "estimatedAge" -> value.estimatedAge
      "deceased" -> value.deceased
      "reason" -> value.reason
      "note" -> value.note
      "condition" -> value.condition
      "procedure" -> value.procedure
      else -> null
    }
  }
}

internal object FamilyMemberHistoryParticipantElements :
  TypeElements(
    "FamilyMemberHistory.participant",
    listOf("id", "extension", "modifierExtension", "function", "actor"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as FamilyMemberHistory.Participant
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

internal object FamilyMemberHistoryConditionElements :
  TypeElements(
    "FamilyMemberHistory.condition",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "code",
      "outcome",
      "contributedToDeath",
      "onset",
      "note",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as FamilyMemberHistory.Condition
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "outcome" -> value.outcome
      "contributedToDeath" -> value.contributedToDeath
      "onset" -> value.onset
      "note" -> value.note
      else -> null
    }
  }
}

internal object FamilyMemberHistoryProcedureElements :
  TypeElements(
    "FamilyMemberHistory.procedure",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "code",
      "outcome",
      "contributedToDeath",
      "performed",
      "note",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as FamilyMemberHistory.Procedure
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "outcome" -> value.outcome
      "contributedToDeath" -> value.contributedToDeath
      "performed" -> value.performed
      "note" -> value.note
      else -> null
    }
  }
}
