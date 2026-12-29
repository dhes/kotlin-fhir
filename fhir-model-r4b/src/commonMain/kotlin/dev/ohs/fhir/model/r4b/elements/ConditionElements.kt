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

import dev.ohs.fhir.model.r4b.Condition
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object ConditionElements :
  TypeElements(
    "Condition",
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
      "clinicalStatus",
      "verificationStatus",
      "category",
      "severity",
      "code",
      "bodySite",
      "subject",
      "encounter",
      "onset",
      "abatement",
      "recordedDate",
      "recorder",
      "asserter",
      "stage",
      "evidence",
      "note",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Condition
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
      "clinicalStatus" -> value.clinicalStatus
      "verificationStatus" -> value.verificationStatus
      "category" -> value.category
      "severity" -> value.severity
      "code" -> value.code
      "bodySite" -> value.bodySite
      "subject" -> value.subject
      "encounter" -> value.encounter
      "onset" -> value.onset
      "abatement" -> value.abatement
      "recordedDate" -> value.recordedDate
      "recorder" -> value.recorder
      "asserter" -> value.asserter
      "stage" -> value.stage
      "evidence" -> value.evidence
      "note" -> value.note
      else -> null
    }
  }
}

internal object ConditionStageElements :
  TypeElements(
    "Condition.stage",
    listOf("id", "extension", "modifierExtension", "summary", "assessment", "type"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Condition.Stage
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "summary" -> value.summary
      "assessment" -> value.assessment
      "type" -> value.type
      else -> null
    }
  }
}

internal object ConditionEvidenceElements :
  TypeElements(
    "Condition.evidence",
    listOf("id", "extension", "modifierExtension", "code", "detail"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Condition.Evidence
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "detail" -> value.detail
      else -> null
    }
  }
}
