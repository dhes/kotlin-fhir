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

import dev.ohs.fhir.model.r5.Ingredient
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object IngredientElements :
  TypeElements(
    "Ingredient",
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
      "for",
      "role",
      "function",
      "group",
      "allergenicIndicator",
      "comment",
      "manufacturer",
      "substance",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Ingredient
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
      "for" -> value.`for`
      "role" -> value.role
      "function" -> value.function
      "group" -> value.group
      "allergenicIndicator" -> value.allergenicIndicator
      "comment" -> value.comment
      "manufacturer" -> value.manufacturer
      "substance" -> value.substance
      else -> null
    }
  }
}

internal object IngredientManufacturerElements :
  TypeElements(
    "Ingredient.manufacturer",
    listOf("id", "extension", "modifierExtension", "role", "manufacturer"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Ingredient.Manufacturer
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "role" -> value.role
      "manufacturer" -> value.manufacturer
      else -> null
    }
  }
}

internal object IngredientSubstanceElements :
  TypeElements(
    "Ingredient.substance",
    listOf("id", "extension", "modifierExtension", "code", "strength"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Ingredient.Substance
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "strength" -> value.strength
      else -> null
    }
  }
}

internal object IngredientSubstanceStrengthElements :
  TypeElements(
    "Ingredient.substance.strength",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "presentation",
      "textPresentation",
      "concentration",
      "textConcentration",
      "basis",
      "measurementPoint",
      "country",
      "referenceStrength",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Ingredient.Substance.Strength
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "presentation" -> value.presentation
      "textPresentation" -> value.textPresentation
      "concentration" -> value.concentration
      "textConcentration" -> value.textConcentration
      "basis" -> value.basis
      "measurementPoint" -> value.measurementPoint
      "country" -> value.country
      "referenceStrength" -> value.referenceStrength
      else -> null
    }
  }
}

internal object IngredientSubstanceStrengthReferenceStrengthElements :
  TypeElements(
    "Ingredient.substance.strength.referenceStrength",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "substance",
      "strength",
      "measurementPoint",
      "country",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Ingredient.Substance.Strength.ReferenceStrength
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "substance" -> value.substance
      "strength" -> value.strength
      "measurementPoint" -> value.measurementPoint
      "country" -> value.country
      else -> null
    }
  }
}
