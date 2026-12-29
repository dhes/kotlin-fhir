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

import dev.ohs.fhir.model.r4b.Task
import dev.ohs.fhir.model.r4b.TypeElements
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
      "code",
      "description",
      "focus",
      "for",
      "encounter",
      "executionPeriod",
      "authoredOn",
      "lastModified",
      "requester",
      "performerType",
      "owner",
      "location",
      "reasonCode",
      "reasonReference",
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
      "code" -> value.code
      "description" -> value.description
      "focus" -> value.focus
      "for" -> value.`for`
      "encounter" -> value.encounter
      "executionPeriod" -> value.executionPeriod
      "authoredOn" -> value.authoredOn
      "lastModified" -> value.lastModified
      "requester" -> value.requester
      "performerType" -> value.performerType
      "owner" -> value.owner
      "location" -> value.location
      "reasonCode" -> value.reasonCode
      "reasonReference" -> value.reasonReference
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
