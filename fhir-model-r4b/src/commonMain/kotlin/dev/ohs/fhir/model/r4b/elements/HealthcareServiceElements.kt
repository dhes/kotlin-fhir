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

import dev.ohs.fhir.model.r4b.HealthcareService
import dev.ohs.fhir.model.r4b.TypeElements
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
      "category",
      "type",
      "specialty",
      "location",
      "name",
      "comment",
      "extraDetails",
      "photo",
      "telecom",
      "coverageArea",
      "serviceProvisionCode",
      "eligibility",
      "program",
      "characteristic",
      "communication",
      "referralMethod",
      "appointmentRequired",
      "availableTime",
      "notAvailable",
      "availabilityExceptions",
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
      "category" -> value.category
      "type" -> value.type
      "specialty" -> value.specialty
      "location" -> value.location
      "name" -> value.name
      "comment" -> value.comment
      "extraDetails" -> value.extraDetails
      "photo" -> value.photo
      "telecom" -> value.telecom
      "coverageArea" -> value.coverageArea
      "serviceProvisionCode" -> value.serviceProvisionCode
      "eligibility" -> value.eligibility
      "program" -> value.program
      "characteristic" -> value.characteristic
      "communication" -> value.communication
      "referralMethod" -> value.referralMethod
      "appointmentRequired" -> value.appointmentRequired
      "availableTime" -> value.availableTime
      "notAvailable" -> value.notAvailable
      "availabilityExceptions" -> value.availabilityExceptions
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

internal object HealthcareServiceAvailableTimeElements :
  TypeElements(
    "HealthcareService.availableTime",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "daysOfWeek",
      "allDay",
      "availableStartTime",
      "availableEndTime",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as HealthcareService.AvailableTime
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "daysOfWeek" -> value.daysOfWeek
      "allDay" -> value.allDay
      "availableStartTime" -> value.availableStartTime
      "availableEndTime" -> value.availableEndTime
      else -> null
    }
  }
}

internal object HealthcareServiceNotAvailableElements :
  TypeElements(
    "HealthcareService.notAvailable",
    listOf("id", "extension", "modifierExtension", "description", "during"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as HealthcareService.NotAvailable
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "description" -> value.description
      "during" -> value.during
      else -> null
    }
  }
}
