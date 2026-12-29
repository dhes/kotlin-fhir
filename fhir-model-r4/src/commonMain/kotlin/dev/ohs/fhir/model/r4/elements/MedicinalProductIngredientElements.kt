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

import dev.ohs.fhir.model.r4.MedicinalProductIngredient
import dev.ohs.fhir.model.r4.TypeElements
import kotlin.Any
import kotlin.String

internal object MedicinalProductIngredientElements :
  TypeElements(
    "MedicinalProductIngredient",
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
      "role",
      "allergenicIndicator",
      "manufacturer",
      "specifiedSubstance",
      "substance",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicinalProductIngredient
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
      "role" -> value.role
      "allergenicIndicator" -> value.allergenicIndicator
      "manufacturer" -> value.manufacturer
      "specifiedSubstance" -> value.specifiedSubstance
      "substance" -> value.substance
      else -> null
    }
  }
}

internal object MedicinalProductIngredientSpecifiedSubstanceElements :
  TypeElements(
    "MedicinalProductIngredient.specifiedSubstance",
    listOf("id", "extension", "modifierExtension", "code", "group", "confidentiality", "strength"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicinalProductIngredient.SpecifiedSubstance
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "group" -> value.group
      "confidentiality" -> value.confidentiality
      "strength" -> value.strength
      else -> null
    }
  }
}

internal object MedicinalProductIngredientSpecifiedSubstanceStrengthElements :
  TypeElements(
    "MedicinalProductIngredient.specifiedSubstance.strength",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "presentation",
      "presentationLowLimit",
      "concentration",
      "concentrationLowLimit",
      "measurementPoint",
      "country",
      "referenceStrength",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicinalProductIngredient.SpecifiedSubstance.Strength
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "presentation" -> value.presentation
      "presentationLowLimit" -> value.presentationLowLimit
      "concentration" -> value.concentration
      "concentrationLowLimit" -> value.concentrationLowLimit
      "measurementPoint" -> value.measurementPoint
      "country" -> value.country
      "referenceStrength" -> value.referenceStrength
      else -> null
    }
  }
}

internal object MedicinalProductIngredientSpecifiedSubstanceStrengthReferenceStrengthElements :
  TypeElements(
    "MedicinalProductIngredient.specifiedSubstance.strength.referenceStrength",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "substance",
      "strength",
      "strengthLowLimit",
      "measurementPoint",
      "country",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicinalProductIngredient.SpecifiedSubstance.Strength.ReferenceStrength
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "substance" -> value.substance
      "strength" -> value.strength
      "strengthLowLimit" -> value.strengthLowLimit
      "measurementPoint" -> value.measurementPoint
      "country" -> value.country
      else -> null
    }
  }
}

internal object MedicinalProductIngredientSubstanceElements :
  TypeElements(
    "MedicinalProductIngredient.substance",
    listOf("id", "extension", "modifierExtension", "code", "strength"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicinalProductIngredient.Substance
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
