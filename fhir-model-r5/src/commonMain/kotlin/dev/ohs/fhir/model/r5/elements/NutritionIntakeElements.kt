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

import dev.ohs.fhir.model.r5.NutritionIntake
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object NutritionIntakeElements :
  TypeElements(
    "NutritionIntake",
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
      "basedOn",
      "partOf",
      "status",
      "statusReason",
      "code",
      "subject",
      "encounter",
      "occurrence",
      "recorded",
      "reported",
      "consumedItem",
      "ingredientLabel",
      "performer",
      "location",
      "derivedFrom",
      "reason",
      "note",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as NutritionIntake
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
      "basedOn" -> value.basedOn
      "partOf" -> value.partOf
      "status" -> value.status
      "statusReason" -> value.statusReason
      "code" -> value.code
      "subject" -> value.subject
      "encounter" -> value.encounter
      "occurrence" -> value.occurrence
      "recorded" -> value.recorded
      "reported" -> value.reported
      "consumedItem" -> value.consumedItem
      "ingredientLabel" -> value.ingredientLabel
      "performer" -> value.performer
      "location" -> value.location
      "derivedFrom" -> value.derivedFrom
      "reason" -> value.reason
      "note" -> value.note
      else -> null
    }
  }
}

internal object NutritionIntakeConsumedItemElements :
  TypeElements(
    "NutritionIntake.consumedItem",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "type",
      "nutritionProduct",
      "schedule",
      "amount",
      "rate",
      "notConsumed",
      "notConsumedReason",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as NutritionIntake.ConsumedItem
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "nutritionProduct" -> value.nutritionProduct
      "schedule" -> value.schedule
      "amount" -> value.amount
      "rate" -> value.rate
      "notConsumed" -> value.notConsumed
      "notConsumedReason" -> value.notConsumedReason
      else -> null
    }
  }
}

internal object NutritionIntakeIngredientLabelElements :
  TypeElements(
    "NutritionIntake.ingredientLabel",
    listOf("id", "extension", "modifierExtension", "nutrient", "amount"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as NutritionIntake.IngredientLabel
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "nutrient" -> value.nutrient
      "amount" -> value.amount
      else -> null
    }
  }
}

internal object NutritionIntakePerformerElements :
  TypeElements(
    "NutritionIntake.performer",
    listOf("id", "extension", "modifierExtension", "function", "actor"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as NutritionIntake.Performer
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "function" -> value.function
      "actor" -> value.actor
      else -> null
    }
  }
}
