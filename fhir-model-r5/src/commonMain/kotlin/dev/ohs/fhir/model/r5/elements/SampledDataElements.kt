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

import dev.ohs.fhir.model.r5.SampledData
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object SampledDataElements :
  TypeElements(
    "SampledData",
    listOf(
      "id",
      "extension",
      "origin",
      "interval",
      "intervalUnit",
      "factor",
      "lowerLimit",
      "upperLimit",
      "dimensions",
      "codeMap",
      "offsets",
      "data",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SampledData
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "origin" -> value.origin
      "interval" -> value.interval
      "intervalUnit" -> value.intervalUnit
      "factor" -> value.factor
      "lowerLimit" -> value.lowerLimit
      "upperLimit" -> value.upperLimit
      "dimensions" -> value.dimensions
      "codeMap" -> value.codeMap
      "offsets" -> value.offsets
      "data" -> value.`data`
      else -> null
    }
  }
}
