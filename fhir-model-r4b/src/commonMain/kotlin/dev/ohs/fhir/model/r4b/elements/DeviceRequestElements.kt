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

import dev.ohs.fhir.model.r4b.DeviceRequest
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object DeviceRequestElements :
  TypeElements(
    "DeviceRequest",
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
      "priorRequest",
      "groupIdentifier",
      "status",
      "intent",
      "priority",
      "code",
      "parameter",
      "subject",
      "encounter",
      "occurrence",
      "authoredOn",
      "requester",
      "performerType",
      "performer",
      "reasonCode",
      "reasonReference",
      "insurance",
      "supportingInfo",
      "note",
      "relevantHistory",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DeviceRequest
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
      "priorRequest" -> value.priorRequest
      "groupIdentifier" -> value.groupIdentifier
      "status" -> value.status
      "intent" -> value.intent
      "priority" -> value.priority
      "code" -> value.code
      "parameter" -> value.parameter
      "subject" -> value.subject
      "encounter" -> value.encounter
      "occurrence" -> value.occurrence
      "authoredOn" -> value.authoredOn
      "requester" -> value.requester
      "performerType" -> value.performerType
      "performer" -> value.performer
      "reasonCode" -> value.reasonCode
      "reasonReference" -> value.reasonReference
      "insurance" -> value.insurance
      "supportingInfo" -> value.supportingInfo
      "note" -> value.note
      "relevantHistory" -> value.relevantHistory
      else -> null
    }
  }
}

internal object DeviceRequestParameterElements :
  TypeElements(
    "DeviceRequest.parameter",
    listOf("id", "extension", "modifierExtension", "code", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DeviceRequest.Parameter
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
