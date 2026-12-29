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

import dev.ohs.fhir.model.r4b.Patient
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object PatientElements :
  TypeElements(
    "Patient",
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
      "multipleBirth",
      "photo",
      "contact",
      "communication",
      "generalPractitioner",
      "managingOrganization",
      "link",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Patient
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
      "multipleBirth" -> value.multipleBirth
      "photo" -> value.photo
      "contact" -> value.contact
      "communication" -> value.communication
      "generalPractitioner" -> value.generalPractitioner
      "managingOrganization" -> value.managingOrganization
      "link" -> value.link
      else -> null
    }
  }
}

internal object PatientContactElements :
  TypeElements(
    "Patient.contact",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "relationship",
      "name",
      "telecom",
      "address",
      "gender",
      "organization",
      "period",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Patient.Contact
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "relationship" -> value.relationship
      "name" -> value.name
      "telecom" -> value.telecom
      "address" -> value.address
      "gender" -> value.gender
      "organization" -> value.organization
      "period" -> value.period
      else -> null
    }
  }
}

internal object PatientCommunicationElements :
  TypeElements(
    "Patient.communication",
    listOf("id", "extension", "modifierExtension", "language", "preferred"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Patient.Communication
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

internal object PatientLinkElements :
  TypeElements("Patient.link", listOf("id", "extension", "modifierExtension", "other", "type")) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Patient.Link
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "other" -> value.other
      "type" -> value.type
      else -> null
    }
  }
}
