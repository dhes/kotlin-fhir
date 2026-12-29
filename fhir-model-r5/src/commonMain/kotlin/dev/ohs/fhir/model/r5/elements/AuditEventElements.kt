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

import dev.ohs.fhir.model.r5.AuditEvent
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object AuditEventElements :
  TypeElements(
    "AuditEvent",
    listOf(
      "id",
      "meta",
      "implicitRules",
      "language",
      "text",
      "contained",
      "extension",
      "modifierExtension",
      "category",
      "code",
      "action",
      "severity",
      "occurred",
      "recorded",
      "outcome",
      "authorization",
      "basedOn",
      "patient",
      "encounter",
      "agent",
      "source",
      "entity",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as AuditEvent
    return when (name) {
      "id" -> value.id
      "meta" -> value.meta
      "implicitRules" -> value.implicitRules
      "language" -> value.language
      "text" -> value.text
      "contained" -> value.contained
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "category" -> value.category
      "code" -> value.code
      "action" -> value.action
      "severity" -> value.severity
      "occurred" -> value.occurred
      "recorded" -> value.recorded
      "outcome" -> value.outcome
      "authorization" -> value.authorization
      "basedOn" -> value.basedOn
      "patient" -> value.patient
      "encounter" -> value.encounter
      "agent" -> value.agent
      "source" -> value.source
      "entity" -> value.entity
      else -> null
    }
  }
}

internal object AuditEventOutcomeElements :
  TypeElements(
    "AuditEvent.outcome",
    listOf("id", "extension", "modifierExtension", "code", "detail"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as AuditEvent.Outcome
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "detail" -> value.detail
      else -> null
    }
  }
}

internal object AuditEventAgentElements :
  TypeElements(
    "AuditEvent.agent",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "type",
      "role",
      "who",
      "requestor",
      "location",
      "policy",
      "network",
      "authorization",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as AuditEvent.Agent
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "role" -> value.role
      "who" -> value.who
      "requestor" -> value.requestor
      "location" -> value.location
      "policy" -> value.policy
      "network" -> value.network
      "authorization" -> value.authorization
      else -> null
    }
  }
}

internal object AuditEventSourceElements :
  TypeElements(
    "AuditEvent.source",
    listOf("id", "extension", "modifierExtension", "site", "observer", "type"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as AuditEvent.Source
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "site" -> value.site
      "observer" -> value.observer
      "type" -> value.type
      else -> null
    }
  }
}

internal object AuditEventEntityElements :
  TypeElements(
    "AuditEvent.entity",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "what",
      "role",
      "securityLabel",
      "query",
      "detail",
      "agent",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as AuditEvent.Entity
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "what" -> value.what
      "role" -> value.role
      "securityLabel" -> value.securityLabel
      "query" -> value.query
      "detail" -> value.detail
      "agent" -> value.agent
      else -> null
    }
  }
}

internal object AuditEventEntityDetailElements :
  TypeElements(
    "AuditEvent.entity.detail",
    listOf("id", "extension", "modifierExtension", "type", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as AuditEvent.Entity.Detail
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "value" -> value.`value`
      else -> null
    }
  }
}
