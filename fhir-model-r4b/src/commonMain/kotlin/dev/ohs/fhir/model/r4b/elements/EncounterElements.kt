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

import dev.ohs.fhir.model.r4b.Encounter
import dev.ohs.fhir.model.r4b.TypeElements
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
      "statusHistory",
      "class",
      "classHistory",
      "type",
      "serviceType",
      "priority",
      "subject",
      "episodeOfCare",
      "basedOn",
      "participant",
      "appointment",
      "period",
      "length",
      "reasonCode",
      "reasonReference",
      "diagnosis",
      "account",
      "hospitalization",
      "location",
      "serviceProvider",
      "partOf",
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
      "statusHistory" -> value.statusHistory
      "class" -> value.`class`
      "classHistory" -> value.classHistory
      "type" -> value.type
      "serviceType" -> value.serviceType
      "priority" -> value.priority
      "subject" -> value.subject
      "episodeOfCare" -> value.episodeOfCare
      "basedOn" -> value.basedOn
      "participant" -> value.participant
      "appointment" -> value.appointment
      "period" -> value.period
      "length" -> value.length
      "reasonCode" -> value.reasonCode
      "reasonReference" -> value.reasonReference
      "diagnosis" -> value.diagnosis
      "account" -> value.account
      "hospitalization" -> value.hospitalization
      "location" -> value.location
      "serviceProvider" -> value.serviceProvider
      "partOf" -> value.partOf
      else -> null
    }
  }
}

internal object EncounterStatusHistoryElements :
  TypeElements(
    "Encounter.statusHistory",
    listOf("id", "extension", "modifierExtension", "status", "period"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Encounter.StatusHistory
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "status" -> value.status
      "period" -> value.period
      else -> null
    }
  }
}

internal object EncounterClassHistoryElements :
  TypeElements(
    "Encounter.classHistory",
    listOf("id", "extension", "modifierExtension", "class", "period"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Encounter.ClassHistory
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "class" -> value.`class`
      "period" -> value.period
      else -> null
    }
  }
}

internal object EncounterParticipantElements :
  TypeElements(
    "Encounter.participant",
    listOf("id", "extension", "modifierExtension", "type", "period", "individual"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Encounter.Participant
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "period" -> value.period
      "individual" -> value.individual
      else -> null
    }
  }
}

internal object EncounterDiagnosisElements :
  TypeElements(
    "Encounter.diagnosis",
    listOf("id", "extension", "modifierExtension", "condition", "use", "rank"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Encounter.Diagnosis
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "condition" -> value.condition
      "use" -> value.use
      "rank" -> value.rank
      else -> null
    }
  }
}

internal object EncounterHospitalizationElements :
  TypeElements(
    "Encounter.hospitalization",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "preAdmissionIdentifier",
      "origin",
      "admitSource",
      "reAdmission",
      "dietPreference",
      "specialCourtesy",
      "specialArrangement",
      "destination",
      "dischargeDisposition",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Encounter.Hospitalization
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "preAdmissionIdentifier" -> value.preAdmissionIdentifier
      "origin" -> value.origin
      "admitSource" -> value.admitSource
      "reAdmission" -> value.reAdmission
      "dietPreference" -> value.dietPreference
      "specialCourtesy" -> value.specialCourtesy
      "specialArrangement" -> value.specialArrangement
      "destination" -> value.destination
      "dischargeDisposition" -> value.dischargeDisposition
      else -> null
    }
  }
}

internal object EncounterLocationElements :
  TypeElements(
    "Encounter.location",
    listOf("id", "extension", "modifierExtension", "location", "status", "physicalType", "period"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Encounter.Location
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "location" -> value.location
      "status" -> value.status
      "physicalType" -> value.physicalType
      "period" -> value.period
      else -> null
    }
  }
}
