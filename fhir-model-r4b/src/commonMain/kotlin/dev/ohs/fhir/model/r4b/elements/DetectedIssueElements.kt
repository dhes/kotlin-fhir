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

import dev.ohs.fhir.model.r4b.DetectedIssue
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object DetectedIssueElements :
  TypeElements(
    "DetectedIssue",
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
      "code",
      "severity",
      "patient",
      "identified",
      "author",
      "implicated",
      "evidence",
      "detail",
      "reference",
      "mitigation",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DetectedIssue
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
      "code" -> value.code
      "severity" -> value.severity
      "patient" -> value.patient
      "identified" -> value.identified
      "author" -> value.author
      "implicated" -> value.implicated
      "evidence" -> value.evidence
      "detail" -> value.detail
      "reference" -> value.reference
      "mitigation" -> value.mitigation
      else -> null
    }
  }
}

internal object DetectedIssueEvidenceElements :
  TypeElements(
    "DetectedIssue.evidence",
    listOf("id", "extension", "modifierExtension", "code", "detail"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DetectedIssue.Evidence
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

internal object DetectedIssueMitigationElements :
  TypeElements(
    "DetectedIssue.mitigation",
    listOf("id", "extension", "modifierExtension", "action", "date", "author"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DetectedIssue.Mitigation
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "action" -> value.action
      "date" -> value.date
      "author" -> value.author
      else -> null
    }
  }
}
