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

import dev.ohs.fhir.model.r5.HealthcareService
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object HealthcareServiceElements :
  TypeElements(
    "HealthcareService",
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
      "providedBy",
      "offeredIn",
      "category",
      "type",
      "specialty",
      "location",
      "name",
      "comment",
      "extraDetails",
      "photo",
      "contact",
      "coverageArea",
      "serviceProvisionCode",
      "eligibility",
      "program",
      "characteristic",
      "communication",
      "referralMethod",
      "appointmentRequired",
      "availability",
      "endpoint",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as HealthcareService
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
      "providedBy" -> value.providedBy
      "offeredIn" -> value.offeredIn
      "category" -> value.category
      "type" -> value.type
      "specialty" -> value.specialty
      "location" -> value.location
      "name" -> value.name
      "comment" -> value.comment
      "extraDetails" -> value.extraDetails
      "photo" -> value.photo
      "contact" -> value.contact
      "coverageArea" -> value.coverageArea
      "serviceProvisionCode" -> value.serviceProvisionCode
      "eligibility" -> value.eligibility
      "program" -> value.program
      "characteristic" -> value.characteristic
      "communication" -> value.communication
      "referralMethod" -> value.referralMethod
      "appointmentRequired" -> value.appointmentRequired
      "availability" -> value.availability
      "endpoint" -> value.endpoint
      else -> null
    }
  }
}

internal object HealthcareServiceEligibilityElements :
  TypeElements(
    "HealthcareService.eligibility",
    listOf("id", "extension", "modifierExtension", "code", "comment"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as HealthcareService.Eligibility
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "comment" -> value.comment
      else -> null
    }
  }
}
