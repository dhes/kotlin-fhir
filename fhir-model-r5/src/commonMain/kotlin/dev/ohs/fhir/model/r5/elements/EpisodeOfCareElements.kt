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

import dev.ohs.fhir.model.r5.EpisodeOfCare
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object EpisodeOfCareElements :
  TypeElements(
    "EpisodeOfCare",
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
      "type",
      "reason",
      "diagnosis",
      "patient",
      "managingOrganization",
      "period",
      "referralRequest",
      "careManager",
      "careTeam",
      "account",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as EpisodeOfCare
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
      "type" -> value.type
      "reason" -> value.reason
      "diagnosis" -> value.diagnosis
      "patient" -> value.patient
      "managingOrganization" -> value.managingOrganization
      "period" -> value.period
      "referralRequest" -> value.referralRequest
      "careManager" -> value.careManager
      "careTeam" -> value.careTeam
      "account" -> value.account
      else -> null
    }
  }
}

internal object EpisodeOfCareStatusHistoryElements :
  TypeElements(
    "EpisodeOfCare.statusHistory",
    listOf("id", "extension", "modifierExtension", "status", "period"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as EpisodeOfCare.StatusHistory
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

internal object EpisodeOfCareReasonElements :
  TypeElements(
    "EpisodeOfCare.reason",
    listOf("id", "extension", "modifierExtension", "use", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as EpisodeOfCare.Reason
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

internal object EpisodeOfCareDiagnosisElements :
  TypeElements(
    "EpisodeOfCare.diagnosis",
    listOf("id", "extension", "modifierExtension", "condition", "use"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as EpisodeOfCare.Diagnosis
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
