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

import dev.ohs.fhir.model.r5.Provenance
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object ProvenanceElements :
  TypeElements(
    "Provenance",
    listOf(
      "id",
      "meta",
      "implicitRules",
      "language",
      "text",
      "contained",
      "extension",
      "modifierExtension",
      "target",
      "occurred",
      "recorded",
      "policy",
      "location",
      "authorization",
      "activity",
      "basedOn",
      "patient",
      "encounter",
      "agent",
      "entity",
      "signature",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Provenance
    return when (name) {
      "id" -> value.id
      "meta" -> value.meta
      "implicitRules" -> value.implicitRules
      "language" -> value.language
      "text" -> value.text
      "contained" -> value.contained
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "target" -> value.target
      "occurred" -> value.occurred
      "recorded" -> value.recorded
      "policy" -> value.policy
      "location" -> value.location
      "authorization" -> value.authorization
      "activity" -> value.activity
      "basedOn" -> value.basedOn
      "patient" -> value.patient
      "encounter" -> value.encounter
      "agent" -> value.agent
      "entity" -> value.entity
      "signature" -> value.signature
      else -> null
    }
  }
}

internal object ProvenanceAgentElements :
  TypeElements(
    "Provenance.agent",
    listOf("id", "extension", "modifierExtension", "type", "role", "who", "onBehalfOf"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Provenance.Agent
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "role" -> value.role
      "who" -> value.who
      "onBehalfOf" -> value.onBehalfOf
      else -> null
    }
  }
}

internal object ProvenanceEntityElements :
  TypeElements(
    "Provenance.entity",
    listOf("id", "extension", "modifierExtension", "role", "what", "agent"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Provenance.Entity
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "role" -> value.role
      "what" -> value.what
      "agent" -> value.agent
      else -> null
    }
  }
}
