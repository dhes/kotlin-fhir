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

import dev.ohs.fhir.model.r5.BiologicallyDerivedProductDispense
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object BiologicallyDerivedProductDispenseElements :
  TypeElements(
    "BiologicallyDerivedProductDispense",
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
      "basedOn",
      "partOf",
      "status",
      "originRelationshipType",
      "product",
      "patient",
      "matchStatus",
      "performer",
      "location",
      "quantity",
      "preparedDate",
      "whenHandedOver",
      "destination",
      "note",
      "usageInstruction",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as BiologicallyDerivedProductDispense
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
      "basedOn" -> value.basedOn
      "partOf" -> value.partOf
      "status" -> value.status
      "originRelationshipType" -> value.originRelationshipType
      "product" -> value.product
      "patient" -> value.patient
      "matchStatus" -> value.matchStatus
      "performer" -> value.performer
      "location" -> value.location
      "quantity" -> value.quantity
      "preparedDate" -> value.preparedDate
      "whenHandedOver" -> value.whenHandedOver
      "destination" -> value.destination
      "note" -> value.note
      "usageInstruction" -> value.usageInstruction
      else -> null
    }
  }
}

internal object BiologicallyDerivedProductDispensePerformerElements :
  TypeElements(
    "BiologicallyDerivedProductDispense.performer",
    listOf("id", "extension", "modifierExtension", "function", "actor"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as BiologicallyDerivedProductDispense.Performer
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
