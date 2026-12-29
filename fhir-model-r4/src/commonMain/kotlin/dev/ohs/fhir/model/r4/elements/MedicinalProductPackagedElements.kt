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

package dev.ohs.fhir.model.r4.elements

import dev.ohs.fhir.model.r4.MedicinalProductPackaged
import dev.ohs.fhir.model.r4.TypeElements
import kotlin.Any
import kotlin.String

internal object MedicinalProductPackagedElements :
  TypeElements(
    "MedicinalProductPackaged",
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
      "subject",
      "description",
      "legalStatusOfSupply",
      "marketingStatus",
      "marketingAuthorization",
      "manufacturer",
      "batchIdentifier",
      "packageItem",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicinalProductPackaged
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
      "subject" -> value.subject
      "description" -> value.description
      "legalStatusOfSupply" -> value.legalStatusOfSupply
      "marketingStatus" -> value.marketingStatus
      "marketingAuthorization" -> value.marketingAuthorization
      "manufacturer" -> value.manufacturer
      "batchIdentifier" -> value.batchIdentifier
      "packageItem" -> value.packageItem
      else -> null
    }
  }
}

internal object MedicinalProductPackagedBatchIdentifierElements :
  TypeElements(
    "MedicinalProductPackaged.batchIdentifier",
    listOf("id", "extension", "modifierExtension", "outerPackaging", "immediatePackaging"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicinalProductPackaged.BatchIdentifier
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "outerPackaging" -> value.outerPackaging
      "immediatePackaging" -> value.immediatePackaging
      else -> null
    }
  }
}

internal object MedicinalProductPackagedPackageItemElements :
  TypeElements(
    "MedicinalProductPackaged.packageItem",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "identifier",
      "type",
      "quantity",
      "material",
      "alternateMaterial",
      "device",
      "manufacturedItem",
      "packageItem",
      "physicalCharacteristics",
      "otherCharacteristics",
      "shelfLifeStorage",
      "manufacturer",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicinalProductPackaged.PackageItem
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "identifier" -> value.identifier
      "type" -> value.type
      "quantity" -> value.quantity
      "material" -> value.material
      "alternateMaterial" -> value.alternateMaterial
      "device" -> value.device
      "manufacturedItem" -> value.manufacturedItem
      "packageItem" -> value.packageItem
      "physicalCharacteristics" -> value.physicalCharacteristics
      "otherCharacteristics" -> value.otherCharacteristics
      "shelfLifeStorage" -> value.shelfLifeStorage
      "manufacturer" -> value.manufacturer
      else -> null
    }
  }
}
