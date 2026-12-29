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

import dev.ohs.fhir.model.r4b.MedicationDispense
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object MedicationDispenseElements :
  TypeElements(
    "MedicationDispense",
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
      "partOf",
      "status",
      "statusReason",
      "category",
      "medication",
      "subject",
      "context",
      "supportingInformation",
      "performer",
      "location",
      "authorizingPrescription",
      "type",
      "quantity",
      "daysSupply",
      "whenPrepared",
      "whenHandedOver",
      "destination",
      "receiver",
      "note",
      "dosageInstruction",
      "substitution",
      "detectedIssue",
      "eventHistory",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationDispense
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
      "partOf" -> value.partOf
      "status" -> value.status
      "statusReason" -> value.statusReason
      "category" -> value.category
      "medication" -> value.medication
      "subject" -> value.subject
      "context" -> value.context
      "supportingInformation" -> value.supportingInformation
      "performer" -> value.performer
      "location" -> value.location
      "authorizingPrescription" -> value.authorizingPrescription
      "type" -> value.type
      "quantity" -> value.quantity
      "daysSupply" -> value.daysSupply
      "whenPrepared" -> value.whenPrepared
      "whenHandedOver" -> value.whenHandedOver
      "destination" -> value.destination
      "receiver" -> value.`receiver`
      "note" -> value.note
      "dosageInstruction" -> value.dosageInstruction
      "substitution" -> value.substitution
      "detectedIssue" -> value.detectedIssue
      "eventHistory" -> value.eventHistory
      else -> null
    }
  }
}

internal object MedicationDispensePerformerElements :
  TypeElements(
    "MedicationDispense.performer",
    listOf("id", "extension", "modifierExtension", "function", "actor"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationDispense.Performer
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

internal object MedicationDispenseSubstitutionElements :
  TypeElements(
    "MedicationDispense.substitution",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "wasSubstituted",
      "type",
      "reason",
      "responsibleParty",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationDispense.Substitution
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "wasSubstituted" -> value.wasSubstituted
      "type" -> value.type
      "reason" -> value.reason
      "responsibleParty" -> value.responsibleParty
      else -> null
    }
  }
}
