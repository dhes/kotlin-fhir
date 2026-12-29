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

import dev.ohs.fhir.model.r5.Practitioner
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object PractitionerElements :
  TypeElements(
    "Practitioner",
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
      "photo",
      "qualification",
      "communication",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Practitioner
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
      "photo" -> value.photo
      "qualification" -> value.qualification
      "communication" -> value.communication
      else -> null
    }
  }
}

internal object PractitionerQualificationElements :
  TypeElements(
    "Practitioner.qualification",
    listOf("id", "extension", "modifierExtension", "identifier", "code", "period", "issuer"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Practitioner.Qualification
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "identifier" -> value.identifier
      "code" -> value.code
      "period" -> value.period
      "issuer" -> value.issuer
      else -> null
    }
  }
}

internal object PractitionerCommunicationElements :
  TypeElements(
    "Practitioner.communication",
    listOf("id", "extension", "modifierExtension", "language", "preferred"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Practitioner.Communication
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
