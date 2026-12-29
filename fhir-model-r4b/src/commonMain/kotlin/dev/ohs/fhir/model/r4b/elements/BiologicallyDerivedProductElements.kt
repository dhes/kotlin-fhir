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

import dev.ohs.fhir.model.r4b.BiologicallyDerivedProduct
import dev.ohs.fhir.model.r4b.TypeElements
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
      "identifier",
      "productCategory",
      "productCode",
      "status",
      "request",
      "quantity",
      "parent",
      "collection",
      "processing",
      "manipulation",
      "storage",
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
      "identifier" -> value.identifier
      "productCategory" -> value.productCategory
      "productCode" -> value.productCode
      "status" -> value.status
      "request" -> value.request
      "quantity" -> value.quantity
      "parent" -> value.parent
      "collection" -> value.collection
      "processing" -> value.processing
      "manipulation" -> value.manipulation
      "storage" -> value.storage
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

internal object BiologicallyDerivedProductProcessingElements :
  TypeElements(
    "BiologicallyDerivedProduct.processing",
    listOf("id", "extension", "modifierExtension", "description", "procedure", "additive", "time"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as BiologicallyDerivedProduct.Processing
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "description" -> value.description
      "procedure" -> value.procedure
      "additive" -> value.additive
      "time" -> value.time
      else -> null
    }
  }
}

internal object BiologicallyDerivedProductManipulationElements :
  TypeElements(
    "BiologicallyDerivedProduct.manipulation",
    listOf("id", "extension", "modifierExtension", "description", "time"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as BiologicallyDerivedProduct.Manipulation
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "description" -> value.description
      "time" -> value.time
      else -> null
    }
  }
}

internal object BiologicallyDerivedProductStorageElements :
  TypeElements(
    "BiologicallyDerivedProduct.storage",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "description",
      "temperature",
      "scale",
      "duration",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as BiologicallyDerivedProduct.Storage
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "description" -> value.description
      "temperature" -> value.temperature
      "scale" -> value.scale
      "duration" -> value.duration
      else -> null
    }
  }
}
