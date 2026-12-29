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

import dev.ohs.fhir.model.r4b.Communication
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object CommunicationElements :
  TypeElements(
    "Communication",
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
      "inResponseTo",
      "status",
      "statusReason",
      "category",
      "priority",
      "medium",
      "subject",
      "topic",
      "about",
      "encounter",
      "sent",
      "received",
      "recipient",
      "sender",
      "reasonCode",
      "reasonReference",
      "payload",
      "note",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Communication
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
      "inResponseTo" -> value.inResponseTo
      "status" -> value.status
      "statusReason" -> value.statusReason
      "category" -> value.category
      "priority" -> value.priority
      "medium" -> value.medium
      "subject" -> value.subject
      "topic" -> value.topic
      "about" -> value.about
      "encounter" -> value.encounter
      "sent" -> value.sent
      "received" -> value.received
      "recipient" -> value.recipient
      "sender" -> value.sender
      "reasonCode" -> value.reasonCode
      "reasonReference" -> value.reasonReference
      "payload" -> value.payload
      "note" -> value.note
      else -> null
    }
  }
}

internal object CommunicationPayloadElements :
  TypeElements("Communication.payload", listOf("id", "extension", "modifierExtension", "content")) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Communication.Payload
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "content" -> value.content
      else -> null
    }
  }
}
