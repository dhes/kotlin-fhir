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

import dev.ohs.fhir.model.r4.MedicinalProductInteraction
import dev.ohs.fhir.model.r4.TypeElements
import kotlin.Any
import kotlin.String

internal object MedicinalProductInteractionElements :
  TypeElements(
    "MedicinalProductInteraction",
    listOf(
      "id",
      "meta",
      "implicitRules",
      "language",
      "text",
      "contained",
      "extension",
      "modifierExtension",
      "subject",
      "description",
      "interactant",
      "type",
      "effect",
      "incidence",
      "management",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicinalProductInteraction
    return when (name) {
      "id" -> value.id
      "meta" -> value.meta
      "implicitRules" -> value.implicitRules
      "language" -> value.language
      "text" -> value.text
      "contained" -> value.contained
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "subject" -> value.subject
      "description" -> value.description
      "interactant" -> value.interactant
      "type" -> value.type
      "effect" -> value.effect
      "incidence" -> value.incidence
      "management" -> value.management
      else -> null
    }
  }
}

internal object MedicinalProductInteractionInteractantElements :
  TypeElements(
    "MedicinalProductInteraction.interactant",
    listOf("id", "extension", "modifierExtension", "item"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicinalProductInteraction.Interactant
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "item" -> value.item
      else -> null
    }
  }
}
