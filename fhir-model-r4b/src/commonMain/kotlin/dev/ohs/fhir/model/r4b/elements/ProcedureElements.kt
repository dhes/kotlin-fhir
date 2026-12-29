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

import dev.ohs.fhir.model.r4b.Procedure
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object ProcedureElements :
  TypeElements(
    "Procedure",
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
      "basedOn",
      "partOf",
      "status",
      "statusReason",
      "category",
      "code",
      "subject",
      "encounter",
      "performed",
      "recorder",
      "asserter",
      "performer",
      "location",
      "reasonCode",
      "reasonReference",
      "bodySite",
      "outcome",
      "report",
      "complication",
      "complicationDetail",
      "followUp",
      "note",
      "focalDevice",
      "usedReference",
      "usedCode",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Procedure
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
      "basedOn" -> value.basedOn
      "partOf" -> value.partOf
      "status" -> value.status
      "statusReason" -> value.statusReason
      "category" -> value.category
      "code" -> value.code
      "subject" -> value.subject
      "encounter" -> value.encounter
      "performed" -> value.performed
      "recorder" -> value.recorder
      "asserter" -> value.asserter
      "performer" -> value.performer
      "location" -> value.location
      "reasonCode" -> value.reasonCode
      "reasonReference" -> value.reasonReference
      "bodySite" -> value.bodySite
      "outcome" -> value.outcome
      "report" -> value.report
      "complication" -> value.complication
      "complicationDetail" -> value.complicationDetail
      "followUp" -> value.followUp
      "note" -> value.note
      "focalDevice" -> value.focalDevice
      "usedReference" -> value.usedReference
      "usedCode" -> value.usedCode
      else -> null
    }
  }
}

internal object ProcedurePerformerElements :
  TypeElements(
    "Procedure.performer",
    listOf("id", "extension", "modifierExtension", "function", "actor", "onBehalfOf"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Procedure.Performer
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "function" -> value.function
      "actor" -> value.actor
      "onBehalfOf" -> value.onBehalfOf
      else -> null
    }
  }
}

internal object ProcedureFocalDeviceElements :
  TypeElements(
    "Procedure.focalDevice",
    listOf("id", "extension", "modifierExtension", "action", "manipulated"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Procedure.FocalDevice
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "action" -> value.action
      "manipulated" -> value.manipulated
      else -> null
    }
  }
}
