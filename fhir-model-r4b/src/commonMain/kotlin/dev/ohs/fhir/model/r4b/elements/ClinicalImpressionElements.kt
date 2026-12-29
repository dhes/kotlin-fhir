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

import dev.ohs.fhir.model.r4b.ClinicalImpression
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object ClinicalImpressionElements :
  TypeElements(
    "ClinicalImpression",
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
      "statusReason",
      "code",
      "description",
      "subject",
      "encounter",
      "effective",
      "date",
      "assessor",
      "previous",
      "problem",
      "investigation",
      "protocol",
      "summary",
      "finding",
      "prognosisCodeableConcept",
      "prognosisReference",
      "supportingInfo",
      "note",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ClinicalImpression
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
      "statusReason" -> value.statusReason
      "code" -> value.code
      "description" -> value.description
      "subject" -> value.subject
      "encounter" -> value.encounter
      "effective" -> value.effective
      "date" -> value.date
      "assessor" -> value.assessor
      "previous" -> value.previous
      "problem" -> value.problem
      "investigation" -> value.investigation
      "protocol" -> value.protocol
      "summary" -> value.summary
      "finding" -> value.finding
      "prognosisCodeableConcept" -> value.prognosisCodeableConcept
      "prognosisReference" -> value.prognosisReference
      "supportingInfo" -> value.supportingInfo
      "note" -> value.note
      else -> null
    }
  }
}

internal object ClinicalImpressionInvestigationElements :
  TypeElements(
    "ClinicalImpression.investigation",
    listOf("id", "extension", "modifierExtension", "code", "item"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ClinicalImpression.Investigation
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "item" -> value.item
      else -> null
    }
  }
}

internal object ClinicalImpressionFindingElements :
  TypeElements(
    "ClinicalImpression.finding",
    listOf("id", "extension", "modifierExtension", "itemCodeableConcept", "itemReference", "basis"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ClinicalImpression.Finding
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "itemCodeableConcept" -> value.itemCodeableConcept
      "itemReference" -> value.itemReference
      "basis" -> value.basis
      else -> null
    }
  }
}
