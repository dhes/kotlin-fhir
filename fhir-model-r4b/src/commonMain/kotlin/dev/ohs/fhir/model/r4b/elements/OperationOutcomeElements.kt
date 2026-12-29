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

import dev.ohs.fhir.model.r4b.OperationOutcome
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object OperationOutcomeElements :
  TypeElements(
    "OperationOutcome",
    listOf(
      "id",
      "meta",
      "implicitRules",
      "language",
      "text",
      "contained",
      "extension",
      "modifierExtension",
      "issue",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as OperationOutcome
    return when (name) {
      "id" -> value.id
      "meta" -> value.meta
      "implicitRules" -> value.implicitRules
      "language" -> value.language
      "text" -> value.text
      "contained" -> value.contained
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "issue" -> value.issue
      else -> null
    }
  }
}

internal object OperationOutcomeIssueElements :
  TypeElements(
    "OperationOutcome.issue",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "severity",
      "code",
      "details",
      "diagnostics",
      "location",
      "expression",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as OperationOutcome.Issue
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "severity" -> value.severity
      "code" -> value.code
      "details" -> value.details
      "diagnostics" -> value.diagnostics
      "location" -> value.location
      "expression" -> value.expression
      else -> null
    }
  }
}
