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

import dev.ohs.fhir.model.r4b.GuidanceResponse
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object GuidanceResponseElements :
  TypeElements(
    "GuidanceResponse",
    listOf(
      "id",
      "meta",
      "implicitRules",
      "language",
      "text",
      "contained",
      "extension",
      "modifierExtension",
      "requestIdentifier",
      "identifier",
      "module",
      "status",
      "subject",
      "encounter",
      "occurrenceDateTime",
      "performer",
      "reasonCode",
      "reasonReference",
      "note",
      "evaluationMessage",
      "outputParameters",
      "result",
      "dataRequirement",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as GuidanceResponse
    return when (name) {
      "id" -> value.id
      "meta" -> value.meta
      "implicitRules" -> value.implicitRules
      "language" -> value.language
      "text" -> value.text
      "contained" -> value.contained
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "requestIdentifier" -> value.requestIdentifier
      "identifier" -> value.identifier
      "module" -> value.module
      "status" -> value.status
      "subject" -> value.subject
      "encounter" -> value.encounter
      "occurrenceDateTime" -> value.occurrenceDateTime
      "performer" -> value.performer
      "reasonCode" -> value.reasonCode
      "reasonReference" -> value.reasonReference
      "note" -> value.note
      "evaluationMessage" -> value.evaluationMessage
      "outputParameters" -> value.outputParameters
      "result" -> value.result
      "dataRequirement" -> value.dataRequirement
      else -> null
    }
  }
}
