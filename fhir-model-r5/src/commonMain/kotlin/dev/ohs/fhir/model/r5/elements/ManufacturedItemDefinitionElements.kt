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

import dev.ohs.fhir.model.r5.ManufacturedItemDefinition
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object ManufacturedItemDefinitionElements :
  TypeElements(
    "ManufacturedItemDefinition",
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
      "name",
      "manufacturedDoseForm",
      "unitOfPresentation",
      "manufacturer",
      "marketingStatus",
      "ingredient",
      "property",
      "component",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ManufacturedItemDefinition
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
      "name" -> value.name
      "manufacturedDoseForm" -> value.manufacturedDoseForm
      "unitOfPresentation" -> value.unitOfPresentation
      "manufacturer" -> value.manufacturer
      "marketingStatus" -> value.marketingStatus
      "ingredient" -> value.ingredient
      "property" -> value.`property`
      "component" -> value.component
      else -> null
    }
  }
}

internal object ManufacturedItemDefinitionPropertyElements :
  TypeElements(
    "ManufacturedItemDefinition.property",
    listOf("id", "extension", "modifierExtension", "type", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ManufacturedItemDefinition.Property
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

internal object ManufacturedItemDefinitionComponentElements :
  TypeElements(
    "ManufacturedItemDefinition.component",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "type",
      "function",
      "amount",
      "constituent",
      "property",
      "component",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ManufacturedItemDefinition.Component
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "function" -> value.function
      "amount" -> value.amount
      "constituent" -> value.constituent
      "property" -> value.`property`
      "component" -> value.component
      else -> null
    }
  }
}

internal object ManufacturedItemDefinitionComponentConstituentElements :
  TypeElements(
    "ManufacturedItemDefinition.component.constituent",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "amount",
      "location",
      "function",
      "hasIngredient",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ManufacturedItemDefinition.Component.Constituent
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "amount" -> value.amount
      "location" -> value.location
      "function" -> value.function
      "hasIngredient" -> value.hasIngredient
      else -> null
    }
  }
}
