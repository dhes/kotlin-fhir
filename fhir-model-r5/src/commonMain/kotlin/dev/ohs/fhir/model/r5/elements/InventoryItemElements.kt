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

import dev.ohs.fhir.model.r5.InventoryItem
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object InventoryItemElements :
  TypeElements(
    "InventoryItem",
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
      "code",
      "name",
      "responsibleOrganization",
      "description",
      "inventoryStatus",
      "baseUnit",
      "netContent",
      "association",
      "characteristic",
      "instance",
      "productReference",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as InventoryItem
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
      "code" -> value.code
      "name" -> value.name
      "responsibleOrganization" -> value.responsibleOrganization
      "description" -> value.description
      "inventoryStatus" -> value.inventoryStatus
      "baseUnit" -> value.baseUnit
      "netContent" -> value.netContent
      "association" -> value.association
      "characteristic" -> value.characteristic
      "instance" -> value.instance
      "productReference" -> value.productReference
      else -> null
    }
  }
}

internal object InventoryItemNameElements :
  TypeElements(
    "InventoryItem.name",
    listOf("id", "extension", "modifierExtension", "nameType", "language", "name"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as InventoryItem.Name
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "nameType" -> value.nameType
      "language" -> value.language
      "name" -> value.name
      else -> null
    }
  }
}

internal object InventoryItemResponsibleOrganizationElements :
  TypeElements(
    "InventoryItem.responsibleOrganization",
    listOf("id", "extension", "modifierExtension", "role", "organization"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as InventoryItem.ResponsibleOrganization
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "role" -> value.role
      "organization" -> value.organization
      else -> null
    }
  }
}

internal object InventoryItemDescriptionElements :
  TypeElements(
    "InventoryItem.description",
    listOf("id", "extension", "modifierExtension", "language", "description"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as InventoryItem.Description
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "language" -> value.language
      "description" -> value.description
      else -> null
    }
  }
}

internal object InventoryItemAssociationElements :
  TypeElements(
    "InventoryItem.association",
    listOf("id", "extension", "modifierExtension", "associationType", "relatedItem", "quantity"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as InventoryItem.Association
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "associationType" -> value.associationType
      "relatedItem" -> value.relatedItem
      "quantity" -> value.quantity
      else -> null
    }
  }
}

internal object InventoryItemCharacteristicElements :
  TypeElements(
    "InventoryItem.characteristic",
    listOf("id", "extension", "modifierExtension", "characteristicType", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as InventoryItem.Characteristic
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "characteristicType" -> value.characteristicType
      "value" -> value.`value`
      else -> null
    }
  }
}

internal object InventoryItemInstanceElements :
  TypeElements(
    "InventoryItem.instance",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "identifier",
      "lotNumber",
      "expiry",
      "subject",
      "location",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as InventoryItem.Instance
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "identifier" -> value.identifier
      "lotNumber" -> value.lotNumber
      "expiry" -> value.expiry
      "subject" -> value.subject
      "location" -> value.location
      else -> null
    }
  }
}
