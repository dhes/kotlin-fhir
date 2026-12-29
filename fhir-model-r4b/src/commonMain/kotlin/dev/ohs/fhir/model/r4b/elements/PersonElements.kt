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

import dev.ohs.fhir.model.r4b.Person
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object PersonElements :
  TypeElements(
    "Person",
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
      "name",
      "telecom",
      "gender",
      "birthDate",
      "address",
      "photo",
      "managingOrganization",
      "active",
      "link",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Person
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
      "name" -> value.name
      "telecom" -> value.telecom
      "gender" -> value.gender
      "birthDate" -> value.birthDate
      "address" -> value.address
      "photo" -> value.photo
      "managingOrganization" -> value.managingOrganization
      "active" -> value.active
      "link" -> value.link
      else -> null
    }
  }
}

internal object PersonLinkElements :
  TypeElements(
    "Person.link",
    listOf("id", "extension", "modifierExtension", "target", "assurance"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Person.Link
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "target" -> value.target
      "assurance" -> value.assurance
      else -> null
    }
  }
}
