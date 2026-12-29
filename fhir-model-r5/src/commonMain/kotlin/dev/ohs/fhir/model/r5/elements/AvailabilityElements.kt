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

import dev.ohs.fhir.model.r5.Availability
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object AvailabilityElements :
  TypeElements("Availability", listOf("id", "extension", "availableTime", "notAvailableTime")) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Availability
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "availableTime" -> value.availableTime
      "notAvailableTime" -> value.notAvailableTime
      else -> null
    }
  }
}

internal object AvailabilityAvailableTimeElements :
  TypeElements(
    "Availability.availableTime",
    listOf("id", "extension", "daysOfWeek", "allDay", "availableStartTime", "availableEndTime"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Availability.AvailableTime
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "daysOfWeek" -> value.daysOfWeek
      "allDay" -> value.allDay
      "availableStartTime" -> value.availableStartTime
      "availableEndTime" -> value.availableEndTime
      else -> null
    }
  }
}

internal object AvailabilityNotAvailableTimeElements :
  TypeElements(
    "Availability.notAvailableTime",
    listOf("id", "extension", "description", "during"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Availability.NotAvailableTime
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "description" -> value.description
      "during" -> value.during
      else -> null
    }
  }
}
