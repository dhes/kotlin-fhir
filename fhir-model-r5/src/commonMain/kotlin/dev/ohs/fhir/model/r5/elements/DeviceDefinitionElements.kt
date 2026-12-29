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

import dev.ohs.fhir.model.r5.DeviceDefinition
import dev.ohs.fhir.model.r5.TypeElements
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
      "description",
      "identifier",
      "udiDeviceIdentifier",
      "regulatoryIdentifier",
      "partNumber",
      "manufacturer",
      "deviceName",
      "modelNumber",
      "classification",
      "conformsTo",
      "hasPart",
      "packaging",
      "version",
      "safety",
      "shelfLifeStorage",
      "languageCode",
      "property",
      "owner",
      "contact",
      "link",
      "note",
      "material",
      "productionIdentifierInUDI",
      "guideline",
      "correctiveAction",
      "chargeItem",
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
      "description" -> value.description
      "identifier" -> value.identifier
      "udiDeviceIdentifier" -> value.udiDeviceIdentifier
      "regulatoryIdentifier" -> value.regulatoryIdentifier
      "partNumber" -> value.partNumber
      "manufacturer" -> value.manufacturer
      "deviceName" -> value.deviceName
      "modelNumber" -> value.modelNumber
      "classification" -> value.classification
      "conformsTo" -> value.conformsTo
      "hasPart" -> value.hasPart
      "packaging" -> value.packaging
      "version" -> value.version
      "safety" -> value.safety
      "shelfLifeStorage" -> value.shelfLifeStorage
      "languageCode" -> value.languageCode
      "property" -> value.`property`
      "owner" -> value.owner
      "contact" -> value.contact
      "link" -> value.link
      "note" -> value.note
      "material" -> value.material
      "productionIdentifierInUDI" -> value.productionIdentifierInUDI
      "guideline" -> value.guideline
      "correctiveAction" -> value.correctiveAction
      "chargeItem" -> value.chargeItem
      else -> null
    }
  }
}

internal object DeviceDefinitionUdiDeviceIdentifierElements :
  TypeElements(
    "DeviceDefinition.udiDeviceIdentifier",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "deviceIdentifier",
      "issuer",
      "jurisdiction",
      "marketDistribution",
    ),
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
      "marketDistribution" -> value.marketDistribution
      else -> null
    }
  }
}

internal object DeviceDefinitionUdiDeviceIdentifierMarketDistributionElements :
  TypeElements(
    "DeviceDefinition.udiDeviceIdentifier.marketDistribution",
    listOf("id", "extension", "modifierExtension", "marketPeriod", "subJurisdiction"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DeviceDefinition.UdiDeviceIdentifier.MarketDistribution
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "marketPeriod" -> value.marketPeriod
      "subJurisdiction" -> value.subJurisdiction
      else -> null
    }
  }
}

internal object DeviceDefinitionRegulatoryIdentifierElements :
  TypeElements(
    "DeviceDefinition.regulatoryIdentifier",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "type",
      "deviceIdentifier",
      "issuer",
      "jurisdiction",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DeviceDefinition.RegulatoryIdentifier
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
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

internal object DeviceDefinitionClassificationElements :
  TypeElements(
    "DeviceDefinition.classification",
    listOf("id", "extension", "modifierExtension", "type", "justification"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DeviceDefinition.Classification
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "justification" -> value.justification
      else -> null
    }
  }
}

internal object DeviceDefinitionConformsToElements :
  TypeElements(
    "DeviceDefinition.conformsTo",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "category",
      "specification",
      "version",
      "source",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DeviceDefinition.ConformsTo
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "category" -> value.category
      "specification" -> value.specification
      "version" -> value.version
      "source" -> value.source
      else -> null
    }
  }
}

internal object DeviceDefinitionHasPartElements :
  TypeElements(
    "DeviceDefinition.hasPart",
    listOf("id", "extension", "modifierExtension", "reference", "count"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DeviceDefinition.HasPart
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "reference" -> value.reference
      "count" -> value.count
      else -> null
    }
  }
}

internal object DeviceDefinitionPackagingElements :
  TypeElements(
    "DeviceDefinition.packaging",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "identifier",
      "type",
      "count",
      "distributor",
      "udiDeviceIdentifier",
      "packaging",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DeviceDefinition.Packaging
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "identifier" -> value.identifier
      "type" -> value.type
      "count" -> value.count
      "distributor" -> value.distributor
      "udiDeviceIdentifier" -> value.udiDeviceIdentifier
      "packaging" -> value.packaging
      else -> null
    }
  }
}

internal object DeviceDefinitionPackagingDistributorElements :
  TypeElements(
    "DeviceDefinition.packaging.distributor",
    listOf("id", "extension", "modifierExtension", "name", "organizationReference"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DeviceDefinition.Packaging.Distributor
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "name" -> value.name
      "organizationReference" -> value.organizationReference
      else -> null
    }
  }
}

internal object DeviceDefinitionVersionElements :
  TypeElements(
    "DeviceDefinition.version",
    listOf("id", "extension", "modifierExtension", "type", "component", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DeviceDefinition.Version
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

internal object DeviceDefinitionPropertyElements :
  TypeElements(
    "DeviceDefinition.property",
    listOf("id", "extension", "modifierExtension", "type", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DeviceDefinition.Property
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

internal object DeviceDefinitionLinkElements :
  TypeElements(
    "DeviceDefinition.link",
    listOf("id", "extension", "modifierExtension", "relation", "relatedDevice"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DeviceDefinition.Link
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "relation" -> value.relation
      "relatedDevice" -> value.relatedDevice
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

internal object DeviceDefinitionGuidelineElements :
  TypeElements(
    "DeviceDefinition.guideline",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "useContext",
      "usageInstruction",
      "relatedArtifact",
      "indication",
      "contraindication",
      "warning",
      "intendedUse",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DeviceDefinition.Guideline
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "useContext" -> value.useContext
      "usageInstruction" -> value.usageInstruction
      "relatedArtifact" -> value.relatedArtifact
      "indication" -> value.indication
      "contraindication" -> value.contraindication
      "warning" -> value.warning
      "intendedUse" -> value.intendedUse
      else -> null
    }
  }
}

internal object DeviceDefinitionCorrectiveActionElements :
  TypeElements(
    "DeviceDefinition.correctiveAction",
    listOf("id", "extension", "modifierExtension", "recall", "scope", "period"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DeviceDefinition.CorrectiveAction
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "recall" -> value.recall
      "scope" -> value.scope
      "period" -> value.period
      else -> null
    }
  }
}

internal object DeviceDefinitionChargeItemElements :
  TypeElements(
    "DeviceDefinition.chargeItem",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "chargeItemCode",
      "count",
      "effectivePeriod",
      "useContext",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DeviceDefinition.ChargeItem
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "chargeItemCode" -> value.chargeItemCode
      "count" -> value.count
      "effectivePeriod" -> value.effectivePeriod
      "useContext" -> value.useContext
      else -> null
    }
  }
}
