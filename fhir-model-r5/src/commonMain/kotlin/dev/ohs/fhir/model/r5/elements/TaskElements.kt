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

import dev.ohs.fhir.model.r5.Task
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object TaskElements :
  TypeElements(
    "Task",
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
      "instantiatesCanonical",
      "instantiatesUri",
      "basedOn",
      "groupIdentifier",
      "partOf",
      "status",
      "statusReason",
      "businessStatus",
      "intent",
      "priority",
      "doNotPerform",
      "code",
      "description",
      "focus",
      "for",
      "encounter",
      "requestedPeriod",
      "executionPeriod",
      "authoredOn",
      "lastModified",
      "requester",
      "requestedPerformer",
      "owner",
      "performer",
      "location",
      "reason",
      "insurance",
      "note",
      "relevantHistory",
      "restriction",
      "input",
      "output",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Task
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
      "instantiatesCanonical" -> value.instantiatesCanonical
      "instantiatesUri" -> value.instantiatesUri
      "basedOn" -> value.basedOn
      "groupIdentifier" -> value.groupIdentifier
      "partOf" -> value.partOf
      "status" -> value.status
      "statusReason" -> value.statusReason
      "businessStatus" -> value.businessStatus
      "intent" -> value.intent
      "priority" -> value.priority
      "doNotPerform" -> value.doNotPerform
      "code" -> value.code
      "description" -> value.description
      "focus" -> value.focus
      "for" -> value.`for`
      "encounter" -> value.encounter
      "requestedPeriod" -> value.requestedPeriod
      "executionPeriod" -> value.executionPeriod
      "authoredOn" -> value.authoredOn
      "lastModified" -> value.lastModified
      "requester" -> value.requester
      "requestedPerformer" -> value.requestedPerformer
      "owner" -> value.owner
      "performer" -> value.performer
      "location" -> value.location
      "reason" -> value.reason
      "insurance" -> value.insurance
      "note" -> value.note
      "relevantHistory" -> value.relevantHistory
      "restriction" -> value.restriction
      "input" -> value.input
      "output" -> value.output
      else -> null
    }
  }
}

internal object TaskPerformerElements :
  TypeElements(
    "Task.performer",
    listOf("id", "extension", "modifierExtension", "function", "actor"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Task.Performer
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "function" -> value.function
      "actor" -> value.actor
      else -> null
    }
  }
}

internal object TaskRestrictionElements :
  TypeElements(
    "Task.restriction",
    listOf("id", "extension", "modifierExtension", "repetitions", "period", "recipient"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Task.Restriction
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "repetitions" -> value.repetitions
      "period" -> value.period
      "recipient" -> value.recipient
      else -> null
    }
  }
}

internal object TaskInputElements :
  TypeElements("Task.input", listOf("id", "extension", "modifierExtension", "type", "value")) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Task.Input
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

internal object TaskOutputElements :
  TypeElements("Task.output", listOf("id", "extension", "modifierExtension", "type", "value")) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Task.Output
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
