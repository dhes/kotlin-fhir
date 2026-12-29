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

import dev.ohs.fhir.model.r5.Encounter
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object EncounterElements :
  TypeElements(
    "Encounter",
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
      "class",
      "priority",
      "type",
      "serviceType",
      "subject",
      "subjectStatus",
      "episodeOfCare",
      "basedOn",
      "careTeam",
      "partOf",
      "serviceProvider",
      "participant",
      "appointment",
      "virtualService",
      "actualPeriod",
      "plannedStartDate",
      "plannedEndDate",
      "length",
      "reason",
      "diagnosis",
      "account",
      "dietPreference",
      "specialArrangement",
      "specialCourtesy",
      "admission",
      "location",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Encounter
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
      "class" -> value.`class`
      "priority" -> value.priority
      "type" -> value.type
      "serviceType" -> value.serviceType
      "subject" -> value.subject
      "subjectStatus" -> value.subjectStatus
      "episodeOfCare" -> value.episodeOfCare
      "basedOn" -> value.basedOn
      "careTeam" -> value.careTeam
      "partOf" -> value.partOf
      "serviceProvider" -> value.serviceProvider
      "participant" -> value.participant
      "appointment" -> value.appointment
      "virtualService" -> value.virtualService
      "actualPeriod" -> value.actualPeriod
      "plannedStartDate" -> value.plannedStartDate
      "plannedEndDate" -> value.plannedEndDate
      "length" -> value.length
      "reason" -> value.reason
      "diagnosis" -> value.diagnosis
      "account" -> value.account
      "dietPreference" -> value.dietPreference
      "specialArrangement" -> value.specialArrangement
      "specialCourtesy" -> value.specialCourtesy
      "admission" -> value.admission
      "location" -> value.location
      else -> null
    }
  }
}

internal object EncounterParticipantElements :
  TypeElements(
    "Encounter.participant",
    listOf("id", "extension", "modifierExtension", "type", "period", "actor"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Encounter.Participant
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "period" -> value.period
      "actor" -> value.actor
      else -> null
    }
  }
}

internal object EncounterReasonElements :
  TypeElements("Encounter.reason", listOf("id", "extension", "modifierExtension", "use", "value")) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Encounter.Reason
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "use" -> value.use
      "value" -> value.`value`
      else -> null
    }
  }
}

internal object EncounterDiagnosisElements :
  TypeElements(
    "Encounter.diagnosis",
    listOf("id", "extension", "modifierExtension", "condition", "use"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Encounter.Diagnosis
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "condition" -> value.condition
      "use" -> value.use
      else -> null
    }
  }
}

internal object EncounterAdmissionElements :
  TypeElements(
    "Encounter.admission",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "preAdmissionIdentifier",
      "origin",
      "admitSource",
      "reAdmission",
      "destination",
      "dischargeDisposition",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Encounter.Admission
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "preAdmissionIdentifier" -> value.preAdmissionIdentifier
      "origin" -> value.origin
      "admitSource" -> value.admitSource
      "reAdmission" -> value.reAdmission
      "destination" -> value.destination
      "dischargeDisposition" -> value.dischargeDisposition
      else -> null
    }
  }
}

internal object EncounterLocationElements :
  TypeElements(
    "Encounter.location",
    listOf("id", "extension", "modifierExtension", "location", "status", "form", "period"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Encounter.Location
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "location" -> value.location
      "status" -> value.status
      "form" -> value.form
      "period" -> value.period
      else -> null
    }
  }
}
