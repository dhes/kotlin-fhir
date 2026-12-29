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

import dev.ohs.fhir.model.r4b.Appointment
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object AppointmentElements :
  TypeElements(
    "Appointment",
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
      "status",
      "cancelationReason",
      "serviceCategory",
      "serviceType",
      "specialty",
      "appointmentType",
      "reasonCode",
      "reasonReference",
      "priority",
      "description",
      "supportingInformation",
      "start",
      "end",
      "minutesDuration",
      "slot",
      "created",
      "comment",
      "patientInstruction",
      "basedOn",
      "participant",
      "requestedPeriod",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Appointment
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
      "status" -> value.status
      "cancelationReason" -> value.cancelationReason
      "serviceCategory" -> value.serviceCategory
      "serviceType" -> value.serviceType
      "specialty" -> value.specialty
      "appointmentType" -> value.appointmentType
      "reasonCode" -> value.reasonCode
      "reasonReference" -> value.reasonReference
      "priority" -> value.priority
      "description" -> value.description
      "supportingInformation" -> value.supportingInformation
      "start" -> value.start
      "end" -> value.end
      "minutesDuration" -> value.minutesDuration
      "slot" -> value.slot
      "created" -> value.created
      "comment" -> value.comment
      "patientInstruction" -> value.patientInstruction
      "basedOn" -> value.basedOn
      "participant" -> value.participant
      "requestedPeriod" -> value.requestedPeriod
      else -> null
    }
  }
}

internal object AppointmentParticipantElements :
  TypeElements(
    "Appointment.participant",
    listOf("id", "extension", "modifierExtension", "type", "actor", "required", "status", "period"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Appointment.Participant
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "actor" -> value.actor
      "required" -> value.required
      "status" -> value.status
      "period" -> value.period
      else -> null
    }
  }
}
