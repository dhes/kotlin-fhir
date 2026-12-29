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

import dev.ohs.fhir.model.r5.ExtendedContactDetail
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object ExtendedContactDetailElements :
  TypeElements(
    "ExtendedContactDetail",
    listOf("id", "extension", "purpose", "name", "telecom", "address", "organization", "period"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ExtendedContactDetail
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "purpose" -> value.purpose
      "name" -> value.name
      "telecom" -> value.telecom
      "address" -> value.address
      "organization" -> value.organization
      "period" -> value.period
      else -> null
    }
  }
}
