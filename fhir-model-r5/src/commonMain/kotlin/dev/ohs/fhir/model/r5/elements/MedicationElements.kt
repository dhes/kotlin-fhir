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

import dev.ohs.fhir.model.r5.Medication
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object MedicationElements :
  TypeElements(
    "Medication",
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
      "code",
      "status",
      "marketingAuthorizationHolder",
      "doseForm",
      "totalVolume",
      "ingredient",
      "batch",
      "definition",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Medication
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
      "code" -> value.code
      "status" -> value.status
      "marketingAuthorizationHolder" -> value.marketingAuthorizationHolder
      "doseForm" -> value.doseForm
      "totalVolume" -> value.totalVolume
      "ingredient" -> value.ingredient
      "batch" -> value.batch
      "definition" -> value.definition
      else -> null
    }
  }
}

internal object MedicationIngredientElements :
  TypeElements(
    "Medication.ingredient",
    listOf("id", "extension", "modifierExtension", "item", "isActive", "strength"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Medication.Ingredient
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "item" -> value.item
      "isActive" -> value.isActive
      "strength" -> value.strength
      else -> null
    }
  }
}

internal object MedicationBatchElements :
  TypeElements(
    "Medication.batch",
    listOf("id", "extension", "modifierExtension", "lotNumber", "expirationDate"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Medication.Batch
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "lotNumber" -> value.lotNumber
      "expirationDate" -> value.expirationDate
      else -> null
    }
  }
}
