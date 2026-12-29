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

import dev.ohs.fhir.model.r5.MessageDefinition
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object MessageDefinitionElements :
  TypeElements(
    "MessageDefinition",
    listOf(
      "id",
      "meta",
      "implicitRules",
      "language",
      "text",
      "contained",
      "extension",
      "modifierExtension",
      "url",
      "identifier",
      "version",
      "versionAlgorithm",
      "name",
      "title",
      "replaces",
      "status",
      "experimental",
      "date",
      "publisher",
      "contact",
      "description",
      "useContext",
      "jurisdiction",
      "purpose",
      "copyright",
      "copyrightLabel",
      "base",
      "parent",
      "event",
      "category",
      "focus",
      "responseRequired",
      "allowedResponse",
      "graph",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MessageDefinition
    return when (name) {
      "id" -> value.id
      "meta" -> value.meta
      "implicitRules" -> value.implicitRules
      "language" -> value.language
      "text" -> value.text
      "contained" -> value.contained
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "url" -> value.url
      "identifier" -> value.identifier
      "version" -> value.version
      "versionAlgorithm" -> value.versionAlgorithm
      "name" -> value.name
      "title" -> value.title
      "replaces" -> value.replaces
      "status" -> value.status
      "experimental" -> value.experimental
      "date" -> value.date
      "publisher" -> value.publisher
      "contact" -> value.contact
      "description" -> value.description
      "useContext" -> value.useContext
      "jurisdiction" -> value.jurisdiction
      "purpose" -> value.purpose
      "copyright" -> value.copyright
      "copyrightLabel" -> value.copyrightLabel
      "base" -> value.base
      "parent" -> value.parent
      "event" -> value.event
      "category" -> value.category
      "focus" -> value.focus
      "responseRequired" -> value.responseRequired
      "allowedResponse" -> value.allowedResponse
      "graph" -> value.graph
      else -> null
    }
  }
}

internal object MessageDefinitionFocusElements :
  TypeElements(
    "MessageDefinition.focus",
    listOf("id", "extension", "modifierExtension", "code", "profile", "min", "max"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MessageDefinition.Focus
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "profile" -> value.profile
      "min" -> value.min
      "max" -> value.max
      else -> null
    }
  }
}

internal object MessageDefinitionAllowedResponseElements :
  TypeElements(
    "MessageDefinition.allowedResponse",
    listOf("id", "extension", "modifierExtension", "message", "situation"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MessageDefinition.AllowedResponse
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "message" -> value.message
      "situation" -> value.situation
      else -> null
    }
  }
}
