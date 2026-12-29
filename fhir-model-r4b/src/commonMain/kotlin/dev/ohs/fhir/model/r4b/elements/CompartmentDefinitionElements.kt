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

import dev.ohs.fhir.model.r4b.CompartmentDefinition
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object CompartmentDefinitionElements :
  TypeElements(
    "CompartmentDefinition",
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
      "version",
      "name",
      "status",
      "experimental",
      "date",
      "publisher",
      "contact",
      "description",
      "useContext",
      "purpose",
      "code",
      "search",
      "resource",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CompartmentDefinition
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
      "version" -> value.version
      "name" -> value.name
      "status" -> value.status
      "experimental" -> value.experimental
      "date" -> value.date
      "publisher" -> value.publisher
      "contact" -> value.contact
      "description" -> value.description
      "useContext" -> value.useContext
      "purpose" -> value.purpose
      "code" -> value.code
      "search" -> value.search
      "resource" -> value.resource
      else -> null
    }
  }
}

internal object CompartmentDefinitionResourceElements :
  TypeElements(
    "CompartmentDefinition.resource",
    listOf("id", "extension", "modifierExtension", "code", "param", "documentation"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CompartmentDefinition.Resource
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "param" -> value.`param`
      "documentation" -> value.documentation
      else -> null
    }
  }
}
