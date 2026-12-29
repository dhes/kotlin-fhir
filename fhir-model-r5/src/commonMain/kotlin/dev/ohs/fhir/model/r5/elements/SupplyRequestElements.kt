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

import dev.ohs.fhir.model.r5.SupplyRequest
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object SupplyRequestElements :
  TypeElements(
    "SupplyRequest",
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
      "basedOn",
      "category",
      "priority",
      "deliverFor",
      "item",
      "quantity",
      "parameter",
      "occurrence",
      "authoredOn",
      "requester",
      "supplier",
      "reason",
      "deliverFrom",
      "deliverTo",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SupplyRequest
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
      "basedOn" -> value.basedOn
      "category" -> value.category
      "priority" -> value.priority
      "deliverFor" -> value.deliverFor
      "item" -> value.item
      "quantity" -> value.quantity
      "parameter" -> value.parameter
      "occurrence" -> value.occurrence
      "authoredOn" -> value.authoredOn
      "requester" -> value.requester
      "supplier" -> value.supplier
      "reason" -> value.reason
      "deliverFrom" -> value.deliverFrom
      "deliverTo" -> value.deliverTo
      else -> null
    }
  }
}

internal object SupplyRequestParameterElements :
  TypeElements(
    "SupplyRequest.parameter",
    listOf("id", "extension", "modifierExtension", "code", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SupplyRequest.Parameter
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "value" -> value.`value`
      else -> null
    }
  }
}
