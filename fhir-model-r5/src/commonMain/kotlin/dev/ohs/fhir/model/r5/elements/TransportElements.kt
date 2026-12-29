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

import dev.ohs.fhir.model.r5.Transport
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object TransportElements :
  TypeElements(
    "Transport",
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
      "intent",
      "priority",
      "code",
      "description",
      "focus",
      "for",
      "encounter",
      "completionTime",
      "authoredOn",
      "lastModified",
      "requester",
      "performerType",
      "owner",
      "location",
      "insurance",
      "note",
      "relevantHistory",
      "restriction",
      "input",
      "output",
      "requestedLocation",
      "currentLocation",
      "reason",
      "history",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Transport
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
      "intent" -> value.intent
      "priority" -> value.priority
      "code" -> value.code
      "description" -> value.description
      "focus" -> value.focus
      "for" -> value.`for`
      "encounter" -> value.encounter
      "completionTime" -> value.completionTime
      "authoredOn" -> value.authoredOn
      "lastModified" -> value.lastModified
      "requester" -> value.requester
      "performerType" -> value.performerType
      "owner" -> value.owner
      "location" -> value.location
      "insurance" -> value.insurance
      "note" -> value.note
      "relevantHistory" -> value.relevantHistory
      "restriction" -> value.restriction
      "input" -> value.input
      "output" -> value.output
      "requestedLocation" -> value.requestedLocation
      "currentLocation" -> value.currentLocation
      "reason" -> value.reason
      "history" -> value.history
      else -> null
    }
  }
}

internal object TransportRestrictionElements :
  TypeElements(
    "Transport.restriction",
    listOf("id", "extension", "modifierExtension", "repetitions", "period", "recipient"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Transport.Restriction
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

internal object TransportInputElements :
  TypeElements("Transport.input", listOf("id", "extension", "modifierExtension", "type", "value")) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Transport.Input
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

internal object TransportOutputElements :
  TypeElements(
    "Transport.output",
    listOf("id", "extension", "modifierExtension", "type", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Transport.Output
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
