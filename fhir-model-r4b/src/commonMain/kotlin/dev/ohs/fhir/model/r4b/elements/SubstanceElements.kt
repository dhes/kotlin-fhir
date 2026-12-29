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

import dev.ohs.fhir.model.r4b.Substance
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object SubstanceElements :
  TypeElements(
    "Substance",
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
      "category",
      "code",
      "description",
      "instance",
      "ingredient",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Substance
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
      "category" -> value.category
      "code" -> value.code
      "description" -> value.description
      "instance" -> value.instance
      "ingredient" -> value.ingredient
      else -> null
    }
  }
}

internal object SubstanceInstanceElements :
  TypeElements(
    "Substance.instance",
    listOf("id", "extension", "modifierExtension", "identifier", "expiry", "quantity"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Substance.Instance
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "identifier" -> value.identifier
      "expiry" -> value.expiry
      "quantity" -> value.quantity
      else -> null
    }
  }
}

internal object SubstanceIngredientElements :
  TypeElements(
    "Substance.ingredient",
    listOf("id", "extension", "modifierExtension", "quantity", "substance"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Substance.Ingredient
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "quantity" -> value.quantity
      "substance" -> value.substance
      else -> null
    }
  }
}
