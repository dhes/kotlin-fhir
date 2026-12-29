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

import dev.ohs.fhir.model.r4b.MedicationAdministration
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object MedicationAdministrationElements :
  TypeElements(
    "MedicationAdministration",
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
      "instantiates",
      "partOf",
      "status",
      "statusReason",
      "category",
      "medication",
      "subject",
      "context",
      "supportingInformation",
      "effective",
      "performer",
      "reasonCode",
      "reasonReference",
      "request",
      "device",
      "note",
      "dosage",
      "eventHistory",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationAdministration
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
      "instantiates" -> value.instantiates
      "partOf" -> value.partOf
      "status" -> value.status
      "statusReason" -> value.statusReason
      "category" -> value.category
      "medication" -> value.medication
      "subject" -> value.subject
      "context" -> value.context
      "supportingInformation" -> value.supportingInformation
      "effective" -> value.effective
      "performer" -> value.performer
      "reasonCode" -> value.reasonCode
      "reasonReference" -> value.reasonReference
      "request" -> value.request
      "device" -> value.device
      "note" -> value.note
      "dosage" -> value.dosage
      "eventHistory" -> value.eventHistory
      else -> null
    }
  }
}

internal object MedicationAdministrationPerformerElements :
  TypeElements(
    "MedicationAdministration.performer",
    listOf("id", "extension", "modifierExtension", "function", "actor"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationAdministration.Performer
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

internal object MedicationAdministrationDosageElements :
  TypeElements(
    "MedicationAdministration.dosage",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "text",
      "site",
      "route",
      "method",
      "dose",
      "rate",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationAdministration.Dosage
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "text" -> value.text
      "site" -> value.site
      "route" -> value.route
      "method" -> value.method
      "dose" -> value.dose
      "rate" -> value.rate
      else -> null
    }
  }
}
