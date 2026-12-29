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

import dev.ohs.fhir.model.r5.Measure
import dev.ohs.fhir.model.r5.TypeElements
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
      "versionAlgorithm",
      "name",
      "title",
      "subtitle",
      "status",
      "experimental",
      "subject",
      "basis",
      "date",
      "publisher",
      "contact",
      "description",
      "useContext",
      "jurisdiction",
      "purpose",
      "usage",
      "copyright",
      "copyrightLabel",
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
      "scoringUnit",
      "compositeScoring",
      "type",
      "riskAdjustment",
      "rateAggregation",
      "rationale",
      "clinicalRecommendationStatement",
      "improvementNotation",
      "term",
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
      "versionAlgorithm" -> value.versionAlgorithm
      "name" -> value.name
      "title" -> value.title
      "subtitle" -> value.subtitle
      "status" -> value.status
      "experimental" -> value.experimental
      "subject" -> value.subject
      "basis" -> value.basis
      "date" -> value.date
      "publisher" -> value.publisher
      "contact" -> value.contact
      "description" -> value.description
      "useContext" -> value.useContext
      "jurisdiction" -> value.jurisdiction
      "purpose" -> value.purpose
      "usage" -> value.usage
      "copyright" -> value.copyright
      "copyrightLabel" -> value.copyrightLabel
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
      "scoringUnit" -> value.scoringUnit
      "compositeScoring" -> value.compositeScoring
      "type" -> value.type
      "riskAdjustment" -> value.riskAdjustment
      "rateAggregation" -> value.rateAggregation
      "rationale" -> value.rationale
      "clinicalRecommendationStatement" -> value.clinicalRecommendationStatement
      "improvementNotation" -> value.improvementNotation
      "term" -> value.term
      "guidance" -> value.guidance
      "group" -> value.group
      "supplementalData" -> value.supplementalData
      else -> null
    }
  }
}

internal object MeasureTermElements :
  TypeElements(
    "Measure.term",
    listOf("id", "extension", "modifierExtension", "code", "definition"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Measure.Term
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "definition" -> value.definition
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
      "linkId",
      "code",
      "description",
      "type",
      "subject",
      "basis",
      "scoring",
      "scoringUnit",
      "rateAggregation",
      "improvementNotation",
      "library",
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
      "linkId" -> value.linkId
      "code" -> value.code
      "description" -> value.description
      "type" -> value.type
      "subject" -> value.subject
      "basis" -> value.basis
      "scoring" -> value.scoring
      "scoringUnit" -> value.scoringUnit
      "rateAggregation" -> value.rateAggregation
      "improvementNotation" -> value.improvementNotation
      "library" -> value.library
      "population" -> value.population
      "stratifier" -> value.stratifier
      else -> null
    }
  }
}

internal object MeasureGroupPopulationElements :
  TypeElements(
    "Measure.group.population",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "linkId",
      "code",
      "description",
      "criteria",
      "groupDefinition",
      "inputPopulationId",
      "aggregateMethod",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Measure.Group.Population
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "linkId" -> value.linkId
      "code" -> value.code
      "description" -> value.description
      "criteria" -> value.criteria
      "groupDefinition" -> value.groupDefinition
      "inputPopulationId" -> value.inputPopulationId
      "aggregateMethod" -> value.aggregateMethod
      else -> null
    }
  }
}

internal object MeasureGroupStratifierElements :
  TypeElements(
    "Measure.group.stratifier",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "linkId",
      "code",
      "description",
      "criteria",
      "groupDefinition",
      "component",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Measure.Group.Stratifier
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "linkId" -> value.linkId
      "code" -> value.code
      "description" -> value.description
      "criteria" -> value.criteria
      "groupDefinition" -> value.groupDefinition
      "component" -> value.component
      else -> null
    }
  }
}

internal object MeasureGroupStratifierComponentElements :
  TypeElements(
    "Measure.group.stratifier.component",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "linkId",
      "code",
      "description",
      "criteria",
      "groupDefinition",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Measure.Group.Stratifier.Component
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "linkId" -> value.linkId
      "code" -> value.code
      "description" -> value.description
      "criteria" -> value.criteria
      "groupDefinition" -> value.groupDefinition
      else -> null
    }
  }
}

internal object MeasureSupplementalDataElements :
  TypeElements(
    "Measure.supplementalData",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "linkId",
      "code",
      "usage",
      "description",
      "criteria",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Measure.SupplementalData
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "linkId" -> value.linkId
      "code" -> value.code
      "usage" -> value.usage
      "description" -> value.description
      "criteria" -> value.criteria
      else -> null
    }
  }
}
