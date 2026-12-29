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

import dev.ohs.fhir.model.r5.BiologicallyDerivedProduct
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object BiologicallyDerivedProductElements :
  TypeElements(
    "BiologicallyDerivedProduct",
    listOf(
      "id",
      "meta",
      "implicitRules",
      "language",
      "text",
      "contained",
      "extension",
      "modifierExtension",
      "productCategory",
      "productCode",
      "parent",
      "request",
      "identifier",
      "biologicalSourceEvent",
      "processingFacility",
      "division",
      "productStatus",
      "expirationDate",
      "collection",
      "storageTempRequirements",
      "property",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as BiologicallyDerivedProduct
    return when (name) {
      "id" -> value.id
      "meta" -> value.meta
      "implicitRules" -> value.implicitRules
      "language" -> value.language
      "text" -> value.text
      "contained" -> value.contained
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "productCategory" -> value.productCategory
      "productCode" -> value.productCode
      "parent" -> value.parent
      "request" -> value.request
      "identifier" -> value.identifier
      "biologicalSourceEvent" -> value.biologicalSourceEvent
      "processingFacility" -> value.processingFacility
      "division" -> value.division
      "productStatus" -> value.productStatus
      "expirationDate" -> value.expirationDate
      "collection" -> value.collection
      "storageTempRequirements" -> value.storageTempRequirements
      "property" -> value.`property`
      else -> null
    }
  }
}

internal object BiologicallyDerivedProductCollectionElements :
  TypeElements(
    "BiologicallyDerivedProduct.collection",
    listOf("id", "extension", "modifierExtension", "collector", "source", "collected"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as BiologicallyDerivedProduct.Collection
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "collector" -> value.collector
      "source" -> value.source
      "collected" -> value.collected
      else -> null
    }
  }
}

internal object BiologicallyDerivedProductPropertyElements :
  TypeElements(
    "BiologicallyDerivedProduct.property",
    listOf("id", "extension", "modifierExtension", "type", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as BiologicallyDerivedProduct.Property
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
