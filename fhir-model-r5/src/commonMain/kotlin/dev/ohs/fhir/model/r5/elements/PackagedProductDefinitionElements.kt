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

import dev.ohs.fhir.model.r5.PackagedProductDefinition
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object PackagedProductDefinitionElements :
  TypeElements(
    "PackagedProductDefinition",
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
      "name",
      "type",
      "packageFor",
      "status",
      "statusDate",
      "containedItemQuantity",
      "description",
      "legalStatusOfSupply",
      "marketingStatus",
      "copackagedIndicator",
      "manufacturer",
      "attachedDocument",
      "packaging",
      "characteristic",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as PackagedProductDefinition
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
      "name" -> value.name
      "type" -> value.type
      "packageFor" -> value.packageFor
      "status" -> value.status
      "statusDate" -> value.statusDate
      "containedItemQuantity" -> value.containedItemQuantity
      "description" -> value.description
      "legalStatusOfSupply" -> value.legalStatusOfSupply
      "marketingStatus" -> value.marketingStatus
      "copackagedIndicator" -> value.copackagedIndicator
      "manufacturer" -> value.manufacturer
      "attachedDocument" -> value.attachedDocument
      "packaging" -> value.packaging
      "characteristic" -> value.characteristic
      else -> null
    }
  }
}

internal object PackagedProductDefinitionLegalStatusOfSupplyElements :
  TypeElements(
    "PackagedProductDefinition.legalStatusOfSupply",
    listOf("id", "extension", "modifierExtension", "code", "jurisdiction"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as PackagedProductDefinition.LegalStatusOfSupply
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "jurisdiction" -> value.jurisdiction
      else -> null
    }
  }
}

internal object PackagedProductDefinitionPackagingElements :
  TypeElements(
    "PackagedProductDefinition.packaging",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "identifier",
      "type",
      "componentPart",
      "quantity",
      "material",
      "alternateMaterial",
      "shelfLifeStorage",
      "manufacturer",
      "property",
      "containedItem",
      "packaging",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as PackagedProductDefinition.Packaging
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "identifier" -> value.identifier
      "type" -> value.type
      "componentPart" -> value.componentPart
      "quantity" -> value.quantity
      "material" -> value.material
      "alternateMaterial" -> value.alternateMaterial
      "shelfLifeStorage" -> value.shelfLifeStorage
      "manufacturer" -> value.manufacturer
      "property" -> value.`property`
      "containedItem" -> value.containedItem
      "packaging" -> value.packaging
      else -> null
    }
  }
}

internal object PackagedProductDefinitionPackagingPropertyElements :
  TypeElements(
    "PackagedProductDefinition.packaging.property",
    listOf("id", "extension", "modifierExtension", "type", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as PackagedProductDefinition.Packaging.Property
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

internal object PackagedProductDefinitionPackagingContainedItemElements :
  TypeElements(
    "PackagedProductDefinition.packaging.containedItem",
    listOf("id", "extension", "modifierExtension", "item", "amount"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as PackagedProductDefinition.Packaging.ContainedItem
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "item" -> value.item
      "amount" -> value.amount
      else -> null
    }
  }
}
