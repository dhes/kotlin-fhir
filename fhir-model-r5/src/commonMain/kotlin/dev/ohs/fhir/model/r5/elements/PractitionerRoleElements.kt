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

import dev.ohs.fhir.model.r5.PractitionerRole
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object PractitionerRoleElements :
  TypeElements(
    "PractitionerRole",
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
      "period",
      "practitioner",
      "organization",
      "code",
      "specialty",
      "location",
      "healthcareService",
      "contact",
      "characteristic",
      "communication",
      "availability",
      "endpoint",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as PractitionerRole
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
      "period" -> value.period
      "practitioner" -> value.practitioner
      "organization" -> value.organization
      "code" -> value.code
      "specialty" -> value.specialty
      "location" -> value.location
      "healthcareService" -> value.healthcareService
      "contact" -> value.contact
      "characteristic" -> value.characteristic
      "communication" -> value.communication
      "availability" -> value.availability
      "endpoint" -> value.endpoint
      else -> null
    }
  }
}
