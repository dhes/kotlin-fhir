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

import dev.ohs.fhir.model.r4b.Address
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object AddressElements :
  TypeElements(
    "Address",
    listOf(
      "id",
      "extension",
      "use",
      "type",
      "text",
      "line",
      "city",
      "district",
      "state",
      "postalCode",
      "country",
      "period",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Address
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "use" -> value.use
      "type" -> value.type
      "text" -> value.text
      "line" -> value.line
      "city" -> value.city
      "district" -> value.district
      "state" -> value.state
      "postalCode" -> value.postalCode
      "country" -> value.country
      "period" -> value.period
      else -> null
    }
  }
}
