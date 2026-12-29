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

import dev.ohs.fhir.model.r5.DiagnosticReport
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object DiagnosticReportElements :
  TypeElements(
    "DiagnosticReport",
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
      "basedOn",
      "status",
      "category",
      "code",
      "subject",
      "encounter",
      "effective",
      "issued",
      "performer",
      "resultsInterpreter",
      "specimen",
      "result",
      "note",
      "study",
      "supportingInfo",
      "media",
      "composition",
      "conclusion",
      "conclusionCode",
      "presentedForm",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DiagnosticReport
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
      "basedOn" -> value.basedOn
      "status" -> value.status
      "category" -> value.category
      "code" -> value.code
      "subject" -> value.subject
      "encounter" -> value.encounter
      "effective" -> value.effective
      "issued" -> value.issued
      "performer" -> value.performer
      "resultsInterpreter" -> value.resultsInterpreter
      "specimen" -> value.specimen
      "result" -> value.result
      "note" -> value.note
      "study" -> value.study
      "supportingInfo" -> value.supportingInfo
      "media" -> value.media
      "composition" -> value.composition
      "conclusion" -> value.conclusion
      "conclusionCode" -> value.conclusionCode
      "presentedForm" -> value.presentedForm
      else -> null
    }
  }
}

internal object DiagnosticReportSupportingInfoElements :
  TypeElements(
    "DiagnosticReport.supportingInfo",
    listOf("id", "extension", "modifierExtension", "type", "reference"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DiagnosticReport.SupportingInfo
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "reference" -> value.reference
      else -> null
    }
  }
}

internal object DiagnosticReportMediaElements :
  TypeElements(
    "DiagnosticReport.media",
    listOf("id", "extension", "modifierExtension", "comment", "link"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DiagnosticReport.Media
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "comment" -> value.comment
      "link" -> value.link
      else -> null
    }
  }
}
