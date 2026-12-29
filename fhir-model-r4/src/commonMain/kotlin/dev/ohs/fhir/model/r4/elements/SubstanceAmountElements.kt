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

import dev.ohs.fhir.model.r4.SubstanceAmount
import dev.ohs.fhir.model.r4.TypeElements
import kotlin.Any
import kotlin.String

internal object SubstanceAmountElements :
  TypeElements(
    "SubstanceAmount",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "amount",
      "amountType",
      "amountText",
      "referenceRange",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceAmount
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "amount" -> value.amount
      "amountType" -> value.amountType
      "amountText" -> value.amountText
      "referenceRange" -> value.referenceRange
      else -> null
    }
  }
}

internal object SubstanceAmountReferenceRangeElements :
  TypeElements(
    "SubstanceAmount.referenceRange",
    listOf("id", "extension", "lowLimit", "highLimit"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceAmount.ReferenceRange
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "lowLimit" -> value.lowLimit
      "highLimit" -> value.highLimit
      else -> null
    }
  }
}
