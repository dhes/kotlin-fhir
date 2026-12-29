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

import dev.ohs.fhir.model.r4b.CareTeam
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object CareTeamElements :
  TypeElements(
    "CareTeam",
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
      "category",
      "name",
      "subject",
      "encounter",
      "period",
      "participant",
      "reasonCode",
      "reasonReference",
      "managingOrganization",
      "telecom",
      "note",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CareTeam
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
      "category" -> value.category
      "name" -> value.name
      "subject" -> value.subject
      "encounter" -> value.encounter
      "period" -> value.period
      "participant" -> value.participant
      "reasonCode" -> value.reasonCode
      "reasonReference" -> value.reasonReference
      "managingOrganization" -> value.managingOrganization
      "telecom" -> value.telecom
      "note" -> value.note
      else -> null
    }
  }
}

internal object CareTeamParticipantElements :
  TypeElements(
    "CareTeam.participant",
    listOf("id", "extension", "modifierExtension", "role", "member", "onBehalfOf", "period"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CareTeam.Participant
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "role" -> value.role
      "member" -> value.member
      "onBehalfOf" -> value.onBehalfOf
      "period" -> value.period
      else -> null
    }
  }
}
