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

import dev.ohs.fhir.model.r4b.AuditEvent
import dev.ohs.fhir.model.r4b.TypeElements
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
      "type",
      "subtype",
      "action",
      "period",
      "recorded",
      "outcome",
      "outcomeDesc",
      "purposeOfEvent",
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
      "type" -> value.type
      "subtype" -> value.subtype
      "action" -> value.action
      "period" -> value.period
      "recorded" -> value.recorded
      "outcome" -> value.outcome
      "outcomeDesc" -> value.outcomeDesc
      "purposeOfEvent" -> value.purposeOfEvent
      "agent" -> value.agent
      "source" -> value.source
      "entity" -> value.entity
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
      "altId",
      "name",
      "requestor",
      "location",
      "policy",
      "media",
      "network",
      "purposeOfUse",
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
      "altId" -> value.altId
      "name" -> value.name
      "requestor" -> value.requestor
      "location" -> value.location
      "policy" -> value.policy
      "media" -> value.media
      "network" -> value.network
      "purposeOfUse" -> value.purposeOfUse
      else -> null
    }
  }
}

internal object AuditEventAgentNetworkElements :
  TypeElements(
    "AuditEvent.agent.network",
    listOf("id", "extension", "modifierExtension", "address", "type"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as AuditEvent.Agent.Network
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "address" -> value.address
      "type" -> value.type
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
      "type",
      "role",
      "lifecycle",
      "securityLabel",
      "name",
      "description",
      "query",
      "detail",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as AuditEvent.Entity
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "what" -> value.what
      "type" -> value.type
      "role" -> value.role
      "lifecycle" -> value.lifecycle
      "securityLabel" -> value.securityLabel
      "name" -> value.name
      "description" -> value.description
      "query" -> value.query
      "detail" -> value.detail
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
