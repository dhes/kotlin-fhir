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

import dev.ohs.fhir.model.r5.NutritionProduct
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object NutritionProductElements :
  TypeElements(
    "NutritionProduct",
    listOf(
      "id",
      "meta",
      "implicitRules",
      "language",
      "text",
      "contained",
      "extension",
      "modifierExtension",
      "code",
      "status",
      "category",
      "manufacturer",
      "nutrient",
      "ingredient",
      "knownAllergen",
      "characteristic",
      "instance",
      "note",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as NutritionProduct
    return when (name) {
      "id" -> value.id
      "meta" -> value.meta
      "implicitRules" -> value.implicitRules
      "language" -> value.language
      "text" -> value.text
      "contained" -> value.contained
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "status" -> value.status
      "category" -> value.category
      "manufacturer" -> value.manufacturer
      "nutrient" -> value.nutrient
      "ingredient" -> value.ingredient
      "knownAllergen" -> value.knownAllergen
      "characteristic" -> value.characteristic
      "instance" -> value.instance
      "note" -> value.note
      else -> null
    }
  }
}

internal object NutritionProductNutrientElements :
  TypeElements(
    "NutritionProduct.nutrient",
    listOf("id", "extension", "modifierExtension", "item", "amount"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as NutritionProduct.Nutrient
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

internal object NutritionProductIngredientElements :
  TypeElements(
    "NutritionProduct.ingredient",
    listOf("id", "extension", "modifierExtension", "item", "amount"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as NutritionProduct.Ingredient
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

internal object NutritionProductCharacteristicElements :
  TypeElements(
    "NutritionProduct.characteristic",
    listOf("id", "extension", "modifierExtension", "type", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as NutritionProduct.Characteristic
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

internal object NutritionProductInstanceElements :
  TypeElements(
    "NutritionProduct.instance",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "quantity",
      "identifier",
      "name",
      "lotNumber",
      "expiry",
      "useBy",
      "biologicalSourceEvent",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as NutritionProduct.Instance
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "quantity" -> value.quantity
      "identifier" -> value.identifier
      "name" -> value.name
      "lotNumber" -> value.lotNumber
      "expiry" -> value.expiry
      "useBy" -> value.useBy
      "biologicalSourceEvent" -> value.biologicalSourceEvent
      else -> null
    }
  }
}
