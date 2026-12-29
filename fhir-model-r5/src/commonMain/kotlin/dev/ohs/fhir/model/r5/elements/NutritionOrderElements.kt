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

import dev.ohs.fhir.model.r5.NutritionOrder
import dev.ohs.fhir.model.r5.TypeElements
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
      "basedOn",
      "groupIdentifier",
      "status",
      "intent",
      "priority",
      "subject",
      "encounter",
      "supportingInformation",
      "dateTime",
      "orderer",
      "performer",
      "allergyIntolerance",
      "foodPreferenceModifier",
      "excludeFoodModifier",
      "outsideFoodAllowed",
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
      "basedOn" -> value.basedOn
      "groupIdentifier" -> value.groupIdentifier
      "status" -> value.status
      "intent" -> value.intent
      "priority" -> value.priority
      "subject" -> value.subject
      "encounter" -> value.encounter
      "supportingInformation" -> value.supportingInformation
      "dateTime" -> value.dateTime
      "orderer" -> value.orderer
      "performer" -> value.performer
      "allergyIntolerance" -> value.allergyIntolerance
      "foodPreferenceModifier" -> value.foodPreferenceModifier
      "excludeFoodModifier" -> value.excludeFoodModifier
      "outsideFoodAllowed" -> value.outsideFoodAllowed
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

internal object NutritionOrderOralDietScheduleElements :
  TypeElements(
    "NutritionOrder.oralDiet.schedule",
    listOf("id", "extension", "modifierExtension", "timing", "asNeeded", "asNeededFor"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as NutritionOrder.OralDiet.Schedule
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "timing" -> value.timing
      "asNeeded" -> value.asNeeded
      "asNeededFor" -> value.asNeededFor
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

internal object NutritionOrderSupplementScheduleElements :
  TypeElements(
    "NutritionOrder.supplement.schedule",
    listOf("id", "extension", "modifierExtension", "timing", "asNeeded", "asNeededFor"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as NutritionOrder.Supplement.Schedule
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "timing" -> value.timing
      "asNeeded" -> value.asNeeded
      "asNeededFor" -> value.asNeededFor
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
      "deliveryDevice",
      "additive",
      "caloricDensity",
      "routeOfAdministration",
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
      "deliveryDevice" -> value.deliveryDevice
      "additive" -> value.additive
      "caloricDensity" -> value.caloricDensity
      "routeOfAdministration" -> value.routeOfAdministration
      "administration" -> value.administration
      "maxVolumeToDeliver" -> value.maxVolumeToDeliver
      "administrationInstruction" -> value.administrationInstruction
      else -> null
    }
  }
}

internal object NutritionOrderEnteralFormulaAdditiveElements :
  TypeElements(
    "NutritionOrder.enteralFormula.additive",
    listOf("id", "extension", "modifierExtension", "type", "productName", "quantity"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as NutritionOrder.EnteralFormula.Additive
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "productName" -> value.productName
      "quantity" -> value.quantity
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

internal object NutritionOrderEnteralFormulaAdministrationScheduleElements :
  TypeElements(
    "NutritionOrder.enteralFormula.administration.schedule",
    listOf("id", "extension", "modifierExtension", "timing", "asNeeded", "asNeededFor"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as NutritionOrder.EnteralFormula.Administration.Schedule
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "timing" -> value.timing
      "asNeeded" -> value.asNeeded
      "asNeededFor" -> value.asNeededFor
      else -> null
    }
  }
}
