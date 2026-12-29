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

import dev.ohs.fhir.model.r4b.Device
import dev.ohs.fhir.model.r4b.TypeElements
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
      "definition",
      "udiCarrier",
      "status",
      "statusReason",
      "distinctIdentifier",
      "manufacturer",
      "manufactureDate",
      "expirationDate",
      "lotNumber",
      "serialNumber",
      "deviceName",
      "modelNumber",
      "partNumber",
      "type",
      "specialization",
      "version",
      "property",
      "patient",
      "owner",
      "contact",
      "location",
      "url",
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
      "definition" -> value.definition
      "udiCarrier" -> value.udiCarrier
      "status" -> value.status
      "statusReason" -> value.statusReason
      "distinctIdentifier" -> value.distinctIdentifier
      "manufacturer" -> value.manufacturer
      "manufactureDate" -> value.manufactureDate
      "expirationDate" -> value.expirationDate
      "lotNumber" -> value.lotNumber
      "serialNumber" -> value.serialNumber
      "deviceName" -> value.deviceName
      "modelNumber" -> value.modelNumber
      "partNumber" -> value.partNumber
      "type" -> value.type
      "specialization" -> value.specialization
      "version" -> value.version
      "property" -> value.`property`
      "patient" -> value.patient
      "owner" -> value.owner
      "contact" -> value.contact
      "location" -> value.location
      "url" -> value.url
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

internal object DeviceDeviceNameElements :
  TypeElements(
    "Device.deviceName",
    listOf("id", "extension", "modifierExtension", "name", "type"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Device.DeviceName
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "name" -> value.name
      "type" -> value.type
      else -> null
    }
  }
}

internal object DeviceSpecializationElements :
  TypeElements(
    "Device.specialization",
    listOf("id", "extension", "modifierExtension", "systemType", "version"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Device.Specialization
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "systemType" -> value.systemType
      "version" -> value.version
      else -> null
    }
  }
}

internal object DeviceVersionElements :
  TypeElements(
    "Device.version",
    listOf("id", "extension", "modifierExtension", "type", "component", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Device.Version
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "component" -> value.component
      "value" -> value.`value`
      else -> null
    }
  }
}

internal object DevicePropertyElements :
  TypeElements(
    "Device.property",
    listOf("id", "extension", "modifierExtension", "type", "valueQuantity", "valueCode"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Device.Property
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "valueQuantity" -> value.valueQuantity
      "valueCode" -> value.valueCode
      else -> null
    }
  }
}
