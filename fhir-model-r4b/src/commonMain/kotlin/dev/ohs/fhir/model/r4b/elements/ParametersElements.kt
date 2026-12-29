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

import dev.ohs.fhir.model.r4b.Parameters
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object ParametersElements :
  TypeElements("Parameters", listOf("id", "meta", "implicitRules", "language", "parameter")) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Parameters
    return when (name) {
      "id" -> value.id
      "meta" -> value.meta
      "implicitRules" -> value.implicitRules
      "language" -> value.language
      "parameter" -> value.parameter
      else -> null
    }
  }
}

internal object ParametersParameterElements :
  TypeElements(
    "Parameters.parameter",
    listOf("id", "extension", "modifierExtension", "name", "value", "resource", "part"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Parameters.Parameter
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "name" -> value.name
      "value" -> value.`value`
      "resource" -> value.resource
      "part" -> value.part
      else -> null
    }
  }
}
