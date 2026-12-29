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

import dev.ohs.fhir.model.r4b.MedicationRequest
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object MedicationRequestElements :
  TypeElements(
    "MedicationRequest",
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
      "statusReason",
      "intent",
      "category",
      "priority",
      "doNotPerform",
      "reported",
      "medication",
      "subject",
      "encounter",
      "supportingInformation",
      "authoredOn",
      "requester",
      "performer",
      "performerType",
      "recorder",
      "reasonCode",
      "reasonReference",
      "instantiatesCanonical",
      "instantiatesUri",
      "basedOn",
      "groupIdentifier",
      "courseOfTherapyType",
      "insurance",
      "note",
      "dosageInstruction",
      "dispenseRequest",
      "substitution",
      "priorPrescription",
      "detectedIssue",
      "eventHistory",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationRequest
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
      "statusReason" -> value.statusReason
      "intent" -> value.intent
      "category" -> value.category
      "priority" -> value.priority
      "doNotPerform" -> value.doNotPerform
      "reported" -> value.reported
      "medication" -> value.medication
      "subject" -> value.subject
      "encounter" -> value.encounter
      "supportingInformation" -> value.supportingInformation
      "authoredOn" -> value.authoredOn
      "requester" -> value.requester
      "performer" -> value.performer
      "performerType" -> value.performerType
      "recorder" -> value.recorder
      "reasonCode" -> value.reasonCode
      "reasonReference" -> value.reasonReference
      "instantiatesCanonical" -> value.instantiatesCanonical
      "instantiatesUri" -> value.instantiatesUri
      "basedOn" -> value.basedOn
      "groupIdentifier" -> value.groupIdentifier
      "courseOfTherapyType" -> value.courseOfTherapyType
      "insurance" -> value.insurance
      "note" -> value.note
      "dosageInstruction" -> value.dosageInstruction
      "dispenseRequest" -> value.dispenseRequest
      "substitution" -> value.substitution
      "priorPrescription" -> value.priorPrescription
      "detectedIssue" -> value.detectedIssue
      "eventHistory" -> value.eventHistory
      else -> null
    }
  }
}

internal object MedicationRequestDispenseRequestElements :
  TypeElements(
    "MedicationRequest.dispenseRequest",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "initialFill",
      "dispenseInterval",
      "validityPeriod",
      "numberOfRepeatsAllowed",
      "quantity",
      "expectedSupplyDuration",
      "performer",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationRequest.DispenseRequest
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "initialFill" -> value.initialFill
      "dispenseInterval" -> value.dispenseInterval
      "validityPeriod" -> value.validityPeriod
      "numberOfRepeatsAllowed" -> value.numberOfRepeatsAllowed
      "quantity" -> value.quantity
      "expectedSupplyDuration" -> value.expectedSupplyDuration
      "performer" -> value.performer
      else -> null
    }
  }
}

internal object MedicationRequestDispenseRequestInitialFillElements :
  TypeElements(
    "MedicationRequest.dispenseRequest.initialFill",
    listOf("id", "extension", "modifierExtension", "quantity", "duration"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationRequest.DispenseRequest.InitialFill
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "quantity" -> value.quantity
      "duration" -> value.duration
      else -> null
    }
  }
}

internal object MedicationRequestSubstitutionElements :
  TypeElements(
    "MedicationRequest.substitution",
    listOf("id", "extension", "modifierExtension", "allowed", "reason"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationRequest.Substitution
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "allowed" -> value.allowed
      "reason" -> value.reason
      else -> null
    }
  }
}
