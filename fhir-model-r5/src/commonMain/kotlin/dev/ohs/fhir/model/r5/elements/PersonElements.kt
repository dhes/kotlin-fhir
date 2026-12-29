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

import dev.ohs.fhir.model.r5.Person
import dev.ohs.fhir.model.r5.TypeElements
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
      "active",
      "name",
      "telecom",
      "gender",
      "birthDate",
      "deceased",
      "address",
      "maritalStatus",
      "photo",
      "communication",
      "managingOrganization",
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
      "active" -> value.active
      "name" -> value.name
      "telecom" -> value.telecom
      "gender" -> value.gender
      "birthDate" -> value.birthDate
      "deceased" -> value.deceased
      "address" -> value.address
      "maritalStatus" -> value.maritalStatus
      "photo" -> value.photo
      "communication" -> value.communication
      "managingOrganization" -> value.managingOrganization
      "link" -> value.link
      else -> null
    }
  }
}

internal object PersonCommunicationElements :
  TypeElements(
    "Person.communication",
    listOf("id", "extension", "modifierExtension", "language", "preferred"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Person.Communication
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "language" -> value.language
      "preferred" -> value.preferred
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
