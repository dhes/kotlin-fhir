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

import dev.ohs.fhir.model.r4b.MessageHeader
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object MessageHeaderElements :
  TypeElements(
    "MessageHeader",
    listOf(
      "id",
      "meta",
      "implicitRules",
      "language",
      "text",
      "contained",
      "extension",
      "modifierExtension",
      "event",
      "destination",
      "sender",
      "enterer",
      "author",
      "source",
      "responsible",
      "reason",
      "response",
      "focus",
      "definition",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MessageHeader
    return when (name) {
      "id" -> value.id
      "meta" -> value.meta
      "implicitRules" -> value.implicitRules
      "language" -> value.language
      "text" -> value.text
      "contained" -> value.contained
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "event" -> value.event
      "destination" -> value.destination
      "sender" -> value.sender
      "enterer" -> value.enterer
      "author" -> value.author
      "source" -> value.source
      "responsible" -> value.responsible
      "reason" -> value.reason
      "response" -> value.response
      "focus" -> value.focus
      "definition" -> value.definition
      else -> null
    }
  }
}

internal object MessageHeaderDestinationElements :
  TypeElements(
    "MessageHeader.destination",
    listOf("id", "extension", "modifierExtension", "name", "target", "endpoint", "receiver"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MessageHeader.Destination
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "name" -> value.name
      "target" -> value.target
      "endpoint" -> value.endpoint
      "receiver" -> value.`receiver`
      else -> null
    }
  }
}

internal object MessageHeaderSourceElements :
  TypeElements(
    "MessageHeader.source",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "name",
      "software",
      "version",
      "contact",
      "endpoint",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MessageHeader.Source
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "name" -> value.name
      "software" -> value.software
      "version" -> value.version
      "contact" -> value.contact
      "endpoint" -> value.endpoint
      else -> null
    }
  }
}

internal object MessageHeaderResponseElements :
  TypeElements(
    "MessageHeader.response",
    listOf("id", "extension", "modifierExtension", "identifier", "code", "details"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MessageHeader.Response
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "identifier" -> value.identifier
      "code" -> value.code
      "details" -> value.details
      else -> null
    }
  }
}
