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

import dev.ohs.fhir.model.r4b.NutritionOrder
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object NutritionOrderElements :
  TypeElements(
    "NutritionOrder",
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
      "instantiatesCanonical",
      "instantiatesUri",
      "instantiates",
      "status",
      "intent",
      "patient",
      "encounter",
      "dateTime",
      "orderer",
      "allergyIntolerance",
      "foodPreferenceModifier",
      "excludeFoodModifier",
      "oralDiet",
      "supplement",
      "enteralFormula",
      "note",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as NutritionOrder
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
      "instantiatesCanonical" -> value.instantiatesCanonical
      "instantiatesUri" -> value.instantiatesUri
      "instantiates" -> value.instantiates
      "status" -> value.status
      "intent" -> value.intent
      "patient" -> value.patient
      "encounter" -> value.encounter
      "dateTime" -> value.dateTime
      "orderer" -> value.orderer
      "allergyIntolerance" -> value.allergyIntolerance
      "foodPreferenceModifier" -> value.foodPreferenceModifier
      "excludeFoodModifier" -> value.excludeFoodModifier
      "oralDiet" -> value.oralDiet
      "supplement" -> value.supplement
      "enteralFormula" -> value.enteralFormula
      "note" -> value.note
      else -> null
    }
  }
}

internal object NutritionOrderOralDietElements :
  TypeElements(
    "NutritionOrder.oralDiet",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "type",
      "schedule",
      "nutrient",
      "texture",
      "fluidConsistencyType",
      "instruction",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as NutritionOrder.OralDiet
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "schedule" -> value.schedule
      "nutrient" -> value.nutrient
      "texture" -> value.texture
      "fluidConsistencyType" -> value.fluidConsistencyType
      "instruction" -> value.instruction
      else -> null
    }
  }
}

internal object NutritionOrderOralDietNutrientElements :
  TypeElements(
    "NutritionOrder.oralDiet.nutrient",
    listOf("id", "extension", "modifierExtension", "modifier", "amount"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as NutritionOrder.OralDiet.Nutrient
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "modifier" -> value.modifier
      "amount" -> value.amount
      else -> null
    }
  }
}

internal object NutritionOrderOralDietTextureElements :
  TypeElements(
    "NutritionOrder.oralDiet.texture",
    listOf("id", "extension", "modifierExtension", "modifier", "foodType"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as NutritionOrder.OralDiet.Texture
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "modifier" -> value.modifier
      "foodType" -> value.foodType
      else -> null
    }
  }
}

internal object NutritionOrderSupplementElements :
  TypeElements(
    "NutritionOrder.supplement",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "type",
      "productName",
      "schedule",
      "quantity",
      "instruction",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as NutritionOrder.Supplement
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "productName" -> value.productName
      "schedule" -> value.schedule
      "quantity" -> value.quantity
      "instruction" -> value.instruction
      else -> null
    }
  }
}

internal object NutritionOrderEnteralFormulaElements :
  TypeElements(
    "NutritionOrder.enteralFormula",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "baseFormulaType",
      "baseFormulaProductName",
      "additiveType",
      "additiveProductName",
      "caloricDensity",
      "routeofAdministration",
      "administration",
      "maxVolumeToDeliver",
      "administrationInstruction",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as NutritionOrder.EnteralFormula
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "baseFormulaType" -> value.baseFormulaType
      "baseFormulaProductName" -> value.baseFormulaProductName
      "additiveType" -> value.additiveType
      "additiveProductName" -> value.additiveProductName
      "caloricDensity" -> value.caloricDensity
      "routeofAdministration" -> value.routeofAdministration
      "administration" -> value.administration
      "maxVolumeToDeliver" -> value.maxVolumeToDeliver
      "administrationInstruction" -> value.administrationInstruction
      else -> null
    }
  }
}

internal object NutritionOrderEnteralFormulaAdministrationElements :
  TypeElements(
    "NutritionOrder.enteralFormula.administration",
    listOf("id", "extension", "modifierExtension", "schedule", "quantity", "rate"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as NutritionOrder.EnteralFormula.Administration
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "schedule" -> value.schedule
      "quantity" -> value.quantity
      "rate" -> value.rate
      else -> null
    }
  }
}
