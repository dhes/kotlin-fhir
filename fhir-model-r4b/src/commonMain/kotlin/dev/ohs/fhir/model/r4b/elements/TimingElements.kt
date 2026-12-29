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

import dev.ohs.fhir.model.r4b.Timing
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object TimingElements :
  TypeElements(
    "Timing",
    listOf("id", "extension", "modifierExtension", "event", "repeat", "code"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Timing
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "event" -> value.event
      "repeat" -> value.repeat
      "code" -> value.code
      else -> null
    }
  }
}

internal object TimingRepeatElements :
  TypeElements(
    "Timing.repeat",
    listOf(
      "id",
      "extension",
      "bounds",
      "count",
      "countMax",
      "duration",
      "durationMax",
      "durationUnit",
      "frequency",
      "frequencyMax",
      "period",
      "periodMax",
      "periodUnit",
      "dayOfWeek",
      "timeOfDay",
      "when",
      "offset",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Timing.Repeat
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "bounds" -> value.bounds
      "count" -> value.count
      "countMax" -> value.countMax
      "duration" -> value.duration
      "durationMax" -> value.durationMax
      "durationUnit" -> value.durationUnit
      "frequency" -> value.frequency
      "frequencyMax" -> value.frequencyMax
      "period" -> value.period
      "periodMax" -> value.periodMax
      "periodUnit" -> value.periodUnit
      "dayOfWeek" -> value.dayOfWeek
      "timeOfDay" -> value.timeOfDay
      "when" -> value.`when`
      "offset" -> value.offset
      else -> null
    }
  }
}
