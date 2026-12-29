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

import dev.ohs.fhir.model.r5.Device
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object DeviceElements :
  TypeElements(
    "Device",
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
      "displayName",
      "definition",
      "udiCarrier",
      "status",
      "availabilityStatus",
      "biologicalSourceEvent",
      "manufacturer",
      "manufactureDate",
      "expirationDate",
      "lotNumber",
      "serialNumber",
      "name",
      "modelNumber",
      "partNumber",
      "category",
      "type",
      "version",
      "conformsTo",
      "property",
      "mode",
      "cycle",
      "duration",
      "owner",
      "contact",
      "location",
      "url",
      "endpoint",
      "gateway",
      "note",
      "safety",
      "parent",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Device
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
      "displayName" -> value.displayName
      "definition" -> value.definition
      "udiCarrier" -> value.udiCarrier
      "status" -> value.status
      "availabilityStatus" -> value.availabilityStatus
      "biologicalSourceEvent" -> value.biologicalSourceEvent
      "manufacturer" -> value.manufacturer
      "manufactureDate" -> value.manufactureDate
      "expirationDate" -> value.expirationDate
      "lotNumber" -> value.lotNumber
      "serialNumber" -> value.serialNumber
      "name" -> value.name
      "modelNumber" -> value.modelNumber
      "partNumber" -> value.partNumber
      "category" -> value.category
      "type" -> value.type
      "version" -> value.version
      "conformsTo" -> value.conformsTo
      "property" -> value.`property`
      "mode" -> value.mode
      "cycle" -> value.cycle
      "duration" -> value.duration
      "owner" -> value.owner
      "contact" -> value.contact
      "location" -> value.location
      "url" -> value.url
      "endpoint" -> value.endpoint
      "gateway" -> value.gateway
      "note" -> value.note
      "safety" -> value.safety
      "parent" -> value.parent
      else -> null
    }
  }
}

internal object DeviceUdiCarrierElements :
  TypeElements(
    "Device.udiCarrier",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "deviceIdentifier",
      "issuer",
      "jurisdiction",
      "carrierAIDC",
      "carrierHRF",
      "entryType",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Device.UdiCarrier
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "deviceIdentifier" -> value.deviceIdentifier
      "issuer" -> value.issuer
      "jurisdiction" -> value.jurisdiction
      "carrierAIDC" -> value.carrierAIDC
      "carrierHRF" -> value.carrierHRF
      "entryType" -> value.entryType
      else -> null
    }
  }
}

internal object DeviceNameElements :
  TypeElements(
    "Device.name",
    listOf("id", "extension", "modifierExtension", "value", "type", "display"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Device.Name
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "value" -> value.`value`
      "type" -> value.type
      "display" -> value.display
      else -> null
    }
  }
}

internal object DeviceVersionElements :
  TypeElements(
    "Device.version",
    listOf("id", "extension", "modifierExtension", "type", "component", "installDate", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Device.Version
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "component" -> value.component
      "installDate" -> value.installDate
      "value" -> value.`value`
      else -> null
    }
  }
}

internal object DeviceConformsToElements :
  TypeElements(
    "Device.conformsTo",
    listOf("id", "extension", "modifierExtension", "category", "specification", "version"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Device.ConformsTo
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "category" -> value.category
      "specification" -> value.specification
      "version" -> value.version
      else -> null
    }
  }
}

internal object DevicePropertyElements :
  TypeElements("Device.property", listOf("id", "extension", "modifierExtension", "type", "value")) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Device.Property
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
