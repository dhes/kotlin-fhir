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

import dev.ohs.fhir.model.r4b.ResearchStudy
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object ResearchStudyElements :
  TypeElements(
    "ResearchStudy",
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
      "title",
      "protocol",
      "partOf",
      "status",
      "primaryPurposeType",
      "phase",
      "category",
      "focus",
      "condition",
      "contact",
      "relatedArtifact",
      "keyword",
      "location",
      "description",
      "enrollment",
      "period",
      "sponsor",
      "principalInvestigator",
      "site",
      "reasonStopped",
      "note",
      "arm",
      "objective",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ResearchStudy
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
      "title" -> value.title
      "protocol" -> value.protocol
      "partOf" -> value.partOf
      "status" -> value.status
      "primaryPurposeType" -> value.primaryPurposeType
      "phase" -> value.phase
      "category" -> value.category
      "focus" -> value.focus
      "condition" -> value.condition
      "contact" -> value.contact
      "relatedArtifact" -> value.relatedArtifact
      "keyword" -> value.keyword
      "location" -> value.location
      "description" -> value.description
      "enrollment" -> value.enrollment
      "period" -> value.period
      "sponsor" -> value.sponsor
      "principalInvestigator" -> value.principalInvestigator
      "site" -> value.site
      "reasonStopped" -> value.reasonStopped
      "note" -> value.note
      "arm" -> value.arm
      "objective" -> value.objective
      else -> null
    }
  }
}

internal object ResearchStudyArmElements :
  TypeElements(
    "ResearchStudy.arm",
    listOf("id", "extension", "modifierExtension", "name", "type", "description"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ResearchStudy.Arm
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "name" -> value.name
      "type" -> value.type
      "description" -> value.description
      else -> null
    }
  }
}

internal object ResearchStudyObjectiveElements :
  TypeElements(
    "ResearchStudy.objective",
    listOf("id", "extension", "modifierExtension", "name", "type"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ResearchStudy.Objective
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "name" -> value.name
      "type" -> value.type
      else -> null
    }
  }
}
