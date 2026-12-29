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

import dev.ohs.fhir.model.r5.MedicationStatement
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object MedicationStatementElements :
  TypeElements(
    "MedicationStatement",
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
      "partOf",
      "status",
      "category",
      "medication",
      "subject",
      "encounter",
      "effective",
      "dateAsserted",
      "informationSource",
      "derivedFrom",
      "reason",
      "note",
      "relatedClinicalInformation",
      "renderedDosageInstruction",
      "dosage",
      "adherence",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationStatement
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
      "partOf" -> value.partOf
      "status" -> value.status
      "category" -> value.category
      "medication" -> value.medication
      "subject" -> value.subject
      "encounter" -> value.encounter
      "effective" -> value.effective
      "dateAsserted" -> value.dateAsserted
      "informationSource" -> value.informationSource
      "derivedFrom" -> value.derivedFrom
      "reason" -> value.reason
      "note" -> value.note
      "relatedClinicalInformation" -> value.relatedClinicalInformation
      "renderedDosageInstruction" -> value.renderedDosageInstruction
      "dosage" -> value.dosage
      "adherence" -> value.adherence
      else -> null
    }
  }
}

internal object MedicationStatementAdherenceElements :
  TypeElements(
    "MedicationStatement.adherence",
    listOf("id", "extension", "modifierExtension", "code", "reason"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationStatement.Adherence
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "reason" -> value.reason
      else -> null
    }
  }
}
