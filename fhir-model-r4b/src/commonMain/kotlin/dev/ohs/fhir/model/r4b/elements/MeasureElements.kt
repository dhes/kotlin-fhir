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

import dev.ohs.fhir.model.r4b.Measure
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object MeasureElements :
  TypeElements(
    "Measure",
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
      "subtitle",
      "status",
      "experimental",
      "subject",
      "date",
      "publisher",
      "contact",
      "description",
      "useContext",
      "jurisdiction",
      "purpose",
      "usage",
      "copyright",
      "approvalDate",
      "lastReviewDate",
      "effectivePeriod",
      "topic",
      "author",
      "editor",
      "reviewer",
      "endorser",
      "relatedArtifact",
      "library",
      "disclaimer",
      "scoring",
      "compositeScoring",
      "type",
      "riskAdjustment",
      "rateAggregation",
      "rationale",
      "clinicalRecommendationStatement",
      "improvementNotation",
      "definition",
      "guidance",
      "group",
      "supplementalData",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Measure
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
      "subtitle" -> value.subtitle
      "status" -> value.status
      "experimental" -> value.experimental
      "subject" -> value.subject
      "date" -> value.date
      "publisher" -> value.publisher
      "contact" -> value.contact
      "description" -> value.description
      "useContext" -> value.useContext
      "jurisdiction" -> value.jurisdiction
      "purpose" -> value.purpose
      "usage" -> value.usage
      "copyright" -> value.copyright
      "approvalDate" -> value.approvalDate
      "lastReviewDate" -> value.lastReviewDate
      "effectivePeriod" -> value.effectivePeriod
      "topic" -> value.topic
      "author" -> value.author
      "editor" -> value.editor
      "reviewer" -> value.reviewer
      "endorser" -> value.endorser
      "relatedArtifact" -> value.relatedArtifact
      "library" -> value.library
      "disclaimer" -> value.disclaimer
      "scoring" -> value.scoring
      "compositeScoring" -> value.compositeScoring
      "type" -> value.type
      "riskAdjustment" -> value.riskAdjustment
      "rateAggregation" -> value.rateAggregation
      "rationale" -> value.rationale
      "clinicalRecommendationStatement" -> value.clinicalRecommendationStatement
      "improvementNotation" -> value.improvementNotation
      "definition" -> value.definition
      "guidance" -> value.guidance
      "group" -> value.group
      "supplementalData" -> value.supplementalData
      else -> null
    }
  }
}

internal object MeasureGroupElements :
  TypeElements(
    "Measure.group",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "code",
      "description",
      "population",
      "stratifier",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Measure.Group
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "description" -> value.description
      "population" -> value.population
      "stratifier" -> value.stratifier
      else -> null
    }
  }
}

internal object MeasureGroupPopulationElements :
  TypeElements(
    "Measure.group.population",
    listOf("id", "extension", "modifierExtension", "code", "description", "criteria"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Measure.Group.Population
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "description" -> value.description
      "criteria" -> value.criteria
      else -> null
    }
  }
}

internal object MeasureGroupStratifierElements :
  TypeElements(
    "Measure.group.stratifier",
    listOf("id", "extension", "modifierExtension", "code", "description", "criteria", "component"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Measure.Group.Stratifier
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "description" -> value.description
      "criteria" -> value.criteria
      "component" -> value.component
      else -> null
    }
  }
}

internal object MeasureGroupStratifierComponentElements :
  TypeElements(
    "Measure.group.stratifier.component",
    listOf("id", "extension", "modifierExtension", "code", "description", "criteria"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Measure.Group.Stratifier.Component
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "description" -> value.description
      "criteria" -> value.criteria
      else -> null
    }
  }
}

internal object MeasureSupplementalDataElements :
  TypeElements(
    "Measure.supplementalData",
    listOf("id", "extension", "modifierExtension", "code", "usage", "description", "criteria"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Measure.SupplementalData
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "usage" -> value.usage
      "description" -> value.description
      "criteria" -> value.criteria
      else -> null
    }
  }
}
