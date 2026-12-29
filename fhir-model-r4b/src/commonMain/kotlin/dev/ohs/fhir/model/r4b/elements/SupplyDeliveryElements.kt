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

import dev.ohs.fhir.model.r4b.SupplyDelivery
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object SupplyDeliveryElements :
  TypeElements(
    "SupplyDelivery",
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
      "patient",
      "type",
      "suppliedItem",
      "occurrence",
      "supplier",
      "destination",
      "receiver",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SupplyDelivery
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
      "patient" -> value.patient
      "type" -> value.type
      "suppliedItem" -> value.suppliedItem
      "occurrence" -> value.occurrence
      "supplier" -> value.supplier
      "destination" -> value.destination
      "receiver" -> value.`receiver`
      else -> null
    }
  }
}

internal object SupplyDeliverySuppliedItemElements :
  TypeElements(
    "SupplyDelivery.suppliedItem",
    listOf("id", "extension", "modifierExtension", "quantity", "item"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SupplyDelivery.SuppliedItem
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "quantity" -> value.quantity
      "item" -> value.item
      else -> null
    }
  }
}
