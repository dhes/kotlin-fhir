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

import dev.ohs.fhir.model.r5.ResearchSubject
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object ResearchSubjectElements :
  TypeElements(
    "ResearchSubject",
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
      "progress",
      "period",
      "study",
      "subject",
      "assignedComparisonGroup",
      "actualComparisonGroup",
      "consent",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ResearchSubject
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
      "progress" -> value.progress
      "period" -> value.period
      "study" -> value.study
      "subject" -> value.subject
      "assignedComparisonGroup" -> value.assignedComparisonGroup
      "actualComparisonGroup" -> value.actualComparisonGroup
      "consent" -> value.consent
      else -> null
    }
  }
}

internal object ResearchSubjectProgressElements :
  TypeElements(
    "ResearchSubject.progress",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "type",
      "subjectState",
      "milestone",
      "reason",
      "startDate",
      "endDate",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ResearchSubject.Progress
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "subjectState" -> value.subjectState
      "milestone" -> value.milestone
      "reason" -> value.reason
      "startDate" -> value.startDate
      "endDate" -> value.endDate
      else -> null
    }
  }
}
