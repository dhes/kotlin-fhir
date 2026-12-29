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

import dev.ohs.fhir.model.r5.Dosage
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object DosageElements :
  TypeElements(
    "Dosage",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "sequence",
      "text",
      "additionalInstruction",
      "patientInstruction",
      "timing",
      "asNeeded",
      "asNeededFor",
      "site",
      "route",
      "method",
      "doseAndRate",
      "maxDosePerPeriod",
      "maxDosePerAdministration",
      "maxDosePerLifetime",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Dosage
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "sequence" -> value.sequence
      "text" -> value.text
      "additionalInstruction" -> value.additionalInstruction
      "patientInstruction" -> value.patientInstruction
      "timing" -> value.timing
      "asNeeded" -> value.asNeeded
      "asNeededFor" -> value.asNeededFor
      "site" -> value.site
      "route" -> value.route
      "method" -> value.method
      "doseAndRate" -> value.doseAndRate
      "maxDosePerPeriod" -> value.maxDosePerPeriod
      "maxDosePerAdministration" -> value.maxDosePerAdministration
      "maxDosePerLifetime" -> value.maxDosePerLifetime
      else -> null
    }
  }
}

internal object DosageDoseAndRateElements :
  TypeElements("Dosage.doseAndRate", listOf("id", "extension", "type", "dose", "rate")) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Dosage.DoseAndRate
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "type" -> value.type
      "dose" -> value.dose
      "rate" -> value.rate
      else -> null
    }
  }
}
