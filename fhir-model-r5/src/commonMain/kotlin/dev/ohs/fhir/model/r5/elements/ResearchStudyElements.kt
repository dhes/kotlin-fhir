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

import dev.ohs.fhir.model.r5.ResearchStudy
import dev.ohs.fhir.model.r5.TypeElements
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
      "url",
      "identifier",
      "version",
      "name",
      "title",
      "label",
      "protocol",
      "partOf",
      "relatedArtifact",
      "date",
      "status",
      "primaryPurposeType",
      "phase",
      "studyDesign",
      "focus",
      "condition",
      "keyword",
      "region",
      "descriptionSummary",
      "description",
      "period",
      "site",
      "note",
      "classifier",
      "associatedParty",
      "progressStatus",
      "whyStopped",
      "recruitment",
      "comparisonGroup",
      "objective",
      "outcomeMeasure",
      "result",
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
      "url" -> value.url
      "identifier" -> value.identifier
      "version" -> value.version
      "name" -> value.name
      "title" -> value.title
      "label" -> value.label
      "protocol" -> value.protocol
      "partOf" -> value.partOf
      "relatedArtifact" -> value.relatedArtifact
      "date" -> value.date
      "status" -> value.status
      "primaryPurposeType" -> value.primaryPurposeType
      "phase" -> value.phase
      "studyDesign" -> value.studyDesign
      "focus" -> value.focus
      "condition" -> value.condition
      "keyword" -> value.keyword
      "region" -> value.region
      "descriptionSummary" -> value.descriptionSummary
      "description" -> value.description
      "period" -> value.period
      "site" -> value.site
      "note" -> value.note
      "classifier" -> value.classifier
      "associatedParty" -> value.associatedParty
      "progressStatus" -> value.progressStatus
      "whyStopped" -> value.whyStopped
      "recruitment" -> value.recruitment
      "comparisonGroup" -> value.comparisonGroup
      "objective" -> value.objective
      "outcomeMeasure" -> value.outcomeMeasure
      "result" -> value.result
      else -> null
    }
  }
}

internal object ResearchStudyLabelElements :
  TypeElements(
    "ResearchStudy.label",
    listOf("id", "extension", "modifierExtension", "type", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ResearchStudy.Label
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "value" -> value.`value`
      else -> null
    }
  }
}

internal object ResearchStudyAssociatedPartyElements :
  TypeElements(
    "ResearchStudy.associatedParty",
    listOf("id", "extension", "modifierExtension", "name", "role", "period", "classifier", "party"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ResearchStudy.AssociatedParty
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "name" -> value.name
      "role" -> value.role
      "period" -> value.period
      "classifier" -> value.classifier
      "party" -> value.party
      else -> null
    }
  }
}

internal object ResearchStudyProgressStatusElements :
  TypeElements(
    "ResearchStudy.progressStatus",
    listOf("id", "extension", "modifierExtension", "state", "actual", "period"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ResearchStudy.ProgressStatus
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "state" -> value.state
      "actual" -> value.`actual`
      "period" -> value.period
      else -> null
    }
  }
}

internal object ResearchStudyRecruitmentElements :
  TypeElements(
    "ResearchStudy.recruitment",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "targetNumber",
      "actualNumber",
      "eligibility",
      "actualGroup",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ResearchStudy.Recruitment
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "targetNumber" -> value.targetNumber
      "actualNumber" -> value.actualNumber
      "eligibility" -> value.eligibility
      "actualGroup" -> value.actualGroup
      else -> null
    }
  }
}

internal object ResearchStudyComparisonGroupElements :
  TypeElements(
    "ResearchStudy.comparisonGroup",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "linkId",
      "name",
      "type",
      "description",
      "intendedExposure",
      "observedGroup",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ResearchStudy.ComparisonGroup
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "linkId" -> value.linkId
      "name" -> value.name
      "type" -> value.type
      "description" -> value.description
      "intendedExposure" -> value.intendedExposure
      "observedGroup" -> value.observedGroup
      else -> null
    }
  }
}

internal object ResearchStudyObjectiveElements :
  TypeElements(
    "ResearchStudy.objective",
    listOf("id", "extension", "modifierExtension", "name", "type", "description"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ResearchStudy.Objective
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

internal object ResearchStudyOutcomeMeasureElements :
  TypeElements(
    "ResearchStudy.outcomeMeasure",
    listOf("id", "extension", "modifierExtension", "name", "type", "description", "reference"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ResearchStudy.OutcomeMeasure
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "name" -> value.name
      "type" -> value.type
      "description" -> value.description
      "reference" -> value.reference
      else -> null
    }
  }
}
