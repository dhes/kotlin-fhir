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

import dev.ohs.fhir.model.r4b.DeviceDefinition
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object DeviceDefinitionElements :
  TypeElements(
    "DeviceDefinition",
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
      "udiDeviceIdentifier",
      "manufacturer",
      "deviceName",
      "modelNumber",
      "type",
      "specialization",
      "version",
      "safety",
      "shelfLifeStorage",
      "physicalCharacteristics",
      "languageCode",
      "capability",
      "property",
      "owner",
      "contact",
      "url",
      "onlineInformation",
      "note",
      "quantity",
      "parentDevice",
      "material",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DeviceDefinition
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
      "udiDeviceIdentifier" -> value.udiDeviceIdentifier
      "manufacturer" -> value.manufacturer
      "deviceName" -> value.deviceName
      "modelNumber" -> value.modelNumber
      "type" -> value.type
      "specialization" -> value.specialization
      "version" -> value.version
      "safety" -> value.safety
      "shelfLifeStorage" -> value.shelfLifeStorage
      "physicalCharacteristics" -> value.physicalCharacteristics
      "languageCode" -> value.languageCode
      "capability" -> value.capability
      "property" -> value.`property`
      "owner" -> value.owner
      "contact" -> value.contact
      "url" -> value.url
      "onlineInformation" -> value.onlineInformation
      "note" -> value.note
      "quantity" -> value.quantity
      "parentDevice" -> value.parentDevice
      "material" -> value.material
      else -> null
    }
  }
}

internal object DeviceDefinitionUdiDeviceIdentifierElements :
  TypeElements(
    "DeviceDefinition.udiDeviceIdentifier",
    listOf("id", "extension", "modifierExtension", "deviceIdentifier", "issuer", "jurisdiction"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DeviceDefinition.UdiDeviceIdentifier
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "deviceIdentifier" -> value.deviceIdentifier
      "issuer" -> value.issuer
      "jurisdiction" -> value.jurisdiction
      else -> null
    }
  }
}

internal object DeviceDefinitionDeviceNameElements :
  TypeElements(
    "DeviceDefinition.deviceName",
    listOf("id", "extension", "modifierExtension", "name", "type"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DeviceDefinition.DeviceName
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

internal object DeviceDefinitionSpecializationElements :
  TypeElements(
    "DeviceDefinition.specialization",
    listOf("id", "extension", "modifierExtension", "systemType", "version"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DeviceDefinition.Specialization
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

internal object DeviceDefinitionCapabilityElements :
  TypeElements(
    "DeviceDefinition.capability",
    listOf("id", "extension", "modifierExtension", "type", "description"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DeviceDefinition.Capability
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "description" -> value.description
      else -> null
    }
  }
}

internal object DeviceDefinitionPropertyElements :
  TypeElements(
    "DeviceDefinition.property",
    listOf("id", "extension", "modifierExtension", "type", "valueQuantity", "valueCode"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DeviceDefinition.Property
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

internal object DeviceDefinitionMaterialElements :
  TypeElements(
    "DeviceDefinition.material",
    listOf("id", "extension", "modifierExtension", "substance", "alternate", "allergenicIndicator"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DeviceDefinition.Material
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "substance" -> value.substance
      "alternate" -> value.alternate
      "allergenicIndicator" -> value.allergenicIndicator
      else -> null
    }
  }
}
