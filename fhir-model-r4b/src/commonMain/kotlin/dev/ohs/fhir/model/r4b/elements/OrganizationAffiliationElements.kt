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

import dev.ohs.fhir.model.r4b.OrganizationAffiliation
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object OrganizationAffiliationElements :
  TypeElements(
    "OrganizationAffiliation",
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
      "organization",
      "participatingOrganization",
      "network",
      "code",
      "specialty",
      "location",
      "healthcareService",
      "telecom",
      "endpoint",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as OrganizationAffiliation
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
      "organization" -> value.organization
      "participatingOrganization" -> value.participatingOrganization
      "network" -> value.network
      "code" -> value.code
      "specialty" -> value.specialty
      "location" -> value.location
      "healthcareService" -> value.healthcareService
      "telecom" -> value.telecom
      "endpoint" -> value.endpoint
      else -> null
    }
  }
}
