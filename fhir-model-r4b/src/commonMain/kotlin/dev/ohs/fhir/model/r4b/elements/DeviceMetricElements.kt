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

import dev.ohs.fhir.model.r4b.DeviceMetric
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object DeviceMetricElements :
  TypeElements(
    "DeviceMetric",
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
      "type",
      "unit",
      "source",
      "parent",
      "operationalStatus",
      "color",
      "category",
      "measurementPeriod",
      "calibration",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DeviceMetric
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
      "type" -> value.type
      "unit" -> value.unit
      "source" -> value.source
      "parent" -> value.parent
      "operationalStatus" -> value.operationalStatus
      "color" -> value.color
      "category" -> value.category
      "measurementPeriod" -> value.measurementPeriod
      "calibration" -> value.calibration
      else -> null
    }
  }
}

internal object DeviceMetricCalibrationElements :
  TypeElements(
    "DeviceMetric.calibration",
    listOf("id", "extension", "modifierExtension", "type", "state", "time"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DeviceMetric.Calibration
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "state" -> value.state
      "time" -> value.time
      else -> null
    }
  }
}
