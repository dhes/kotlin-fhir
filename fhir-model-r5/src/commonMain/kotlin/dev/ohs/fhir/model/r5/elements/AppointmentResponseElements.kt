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

import dev.ohs.fhir.model.r5.AppointmentResponse
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object AppointmentResponseElements :
  TypeElements(
    "AppointmentResponse",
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
      "appointment",
      "proposedNewTime",
      "start",
      "end",
      "participantType",
      "actor",
      "participantStatus",
      "comment",
      "recurring",
      "occurrenceDate",
      "recurrenceId",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as AppointmentResponse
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
      "appointment" -> value.appointment
      "proposedNewTime" -> value.proposedNewTime
      "start" -> value.start
      "end" -> value.end
      "participantType" -> value.participantType
      "actor" -> value.actor
      "participantStatus" -> value.participantStatus
      "comment" -> value.comment
      "recurring" -> value.recurring
      "occurrenceDate" -> value.occurrenceDate
      "recurrenceId" -> value.recurrenceId
      else -> null
    }
  }
}
