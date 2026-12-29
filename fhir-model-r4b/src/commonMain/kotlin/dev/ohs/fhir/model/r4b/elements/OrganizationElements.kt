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

import dev.ohs.fhir.model.r4b.Organization
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object OrganizationElements :
  TypeElements(
    "Organization",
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
      "active",
      "type",
      "name",
      "alias",
      "telecom",
      "address",
      "partOf",
      "contact",
      "endpoint",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Organization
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
      "active" -> value.active
      "type" -> value.type
      "name" -> value.name
      "alias" -> value.alias
      "telecom" -> value.telecom
      "address" -> value.address
      "partOf" -> value.partOf
      "contact" -> value.contact
      "endpoint" -> value.endpoint
      else -> null
    }
  }
}

internal object OrganizationContactElements :
  TypeElements(
    "Organization.contact",
    listOf("id", "extension", "modifierExtension", "purpose", "name", "telecom", "address"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Organization.Contact
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "purpose" -> value.purpose
      "name" -> value.name
      "telecom" -> value.telecom
      "address" -> value.address
      else -> null
    }
  }
}
