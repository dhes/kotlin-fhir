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

import dev.ohs.fhir.model.r5.Appointment
import dev.ohs.fhir.model.r5.TypeElements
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
      "cancellationReason",
      "class",
      "serviceCategory",
      "serviceType",
      "specialty",
      "appointmentType",
      "reason",
      "priority",
      "description",
      "replaces",
      "virtualService",
      "supportingInformation",
      "previousAppointment",
      "originatingAppointment",
      "start",
      "end",
      "minutesDuration",
      "requestedPeriod",
      "slot",
      "account",
      "created",
      "cancellationDate",
      "note",
      "patientInstruction",
      "basedOn",
      "subject",
      "participant",
      "recurrenceId",
      "occurrenceChanged",
      "recurrenceTemplate",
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
      "cancellationReason" -> value.cancellationReason
      "class" -> value.`class`
      "serviceCategory" -> value.serviceCategory
      "serviceType" -> value.serviceType
      "specialty" -> value.specialty
      "appointmentType" -> value.appointmentType
      "reason" -> value.reason
      "priority" -> value.priority
      "description" -> value.description
      "replaces" -> value.replaces
      "virtualService" -> value.virtualService
      "supportingInformation" -> value.supportingInformation
      "previousAppointment" -> value.previousAppointment
      "originatingAppointment" -> value.originatingAppointment
      "start" -> value.start
      "end" -> value.end
      "minutesDuration" -> value.minutesDuration
      "requestedPeriod" -> value.requestedPeriod
      "slot" -> value.slot
      "account" -> value.account
      "created" -> value.created
      "cancellationDate" -> value.cancellationDate
      "note" -> value.note
      "patientInstruction" -> value.patientInstruction
      "basedOn" -> value.basedOn
      "subject" -> value.subject
      "participant" -> value.participant
      "recurrenceId" -> value.recurrenceId
      "occurrenceChanged" -> value.occurrenceChanged
      "recurrenceTemplate" -> value.recurrenceTemplate
      else -> null
    }
  }
}

internal object AppointmentParticipantElements :
  TypeElements(
    "Appointment.participant",
    listOf("id", "extension", "modifierExtension", "type", "period", "actor", "required", "status"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Appointment.Participant
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "period" -> value.period
      "actor" -> value.actor
      "required" -> value.required
      "status" -> value.status
      else -> null
    }
  }
}

internal object AppointmentRecurrenceTemplateElements :
  TypeElements(
    "Appointment.recurrenceTemplate",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "timezone",
      "recurrenceType",
      "lastOccurrenceDate",
      "occurrenceCount",
      "occurrenceDate",
      "weeklyTemplate",
      "monthlyTemplate",
      "yearlyTemplate",
      "excludingDate",
      "excludingRecurrenceId",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Appointment.RecurrenceTemplate
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "timezone" -> value.timezone
      "recurrenceType" -> value.recurrenceType
      "lastOccurrenceDate" -> value.lastOccurrenceDate
      "occurrenceCount" -> value.occurrenceCount
      "occurrenceDate" -> value.occurrenceDate
      "weeklyTemplate" -> value.weeklyTemplate
      "monthlyTemplate" -> value.monthlyTemplate
      "yearlyTemplate" -> value.yearlyTemplate
      "excludingDate" -> value.excludingDate
      "excludingRecurrenceId" -> value.excludingRecurrenceId
      else -> null
    }
  }
}

internal object AppointmentRecurrenceTemplateWeeklyTemplateElements :
  TypeElements(
    "Appointment.recurrenceTemplate.weeklyTemplate",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "monday",
      "tuesday",
      "wednesday",
      "thursday",
      "friday",
      "saturday",
      "sunday",
      "weekInterval",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Appointment.RecurrenceTemplate.WeeklyTemplate
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "monday" -> value.monday
      "tuesday" -> value.tuesday
      "wednesday" -> value.wednesday
      "thursday" -> value.thursday
      "friday" -> value.friday
      "saturday" -> value.saturday
      "sunday" -> value.sunday
      "weekInterval" -> value.weekInterval
      else -> null
    }
  }
}

internal object AppointmentRecurrenceTemplateMonthlyTemplateElements :
  TypeElements(
    "Appointment.recurrenceTemplate.monthlyTemplate",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "dayOfMonth",
      "nthWeekOfMonth",
      "dayOfWeek",
      "monthInterval",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Appointment.RecurrenceTemplate.MonthlyTemplate
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "dayOfMonth" -> value.dayOfMonth
      "nthWeekOfMonth" -> value.nthWeekOfMonth
      "dayOfWeek" -> value.dayOfWeek
      "monthInterval" -> value.monthInterval
      else -> null
    }
  }
}

internal object AppointmentRecurrenceTemplateYearlyTemplateElements :
  TypeElements(
    "Appointment.recurrenceTemplate.yearlyTemplate",
    listOf("id", "extension", "modifierExtension", "yearInterval"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Appointment.RecurrenceTemplate.YearlyTemplate
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "yearInterval" -> value.yearInterval
      else -> null
    }
  }
}
