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

import dev.ohs.fhir.model.r5.Evidence
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object EvidenceElements :
  TypeElements(
    "Evidence",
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
      "citeAs",
      "status",
      "experimental",
      "date",
      "approvalDate",
      "lastReviewDate",
      "publisher",
      "contact",
      "author",
      "editor",
      "reviewer",
      "endorser",
      "useContext",
      "purpose",
      "copyright",
      "copyrightLabel",
      "relatedArtifact",
      "description",
      "assertion",
      "note",
      "variableDefinition",
      "synthesisType",
      "studyDesign",
      "statistic",
      "certainty",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Evidence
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
      "citeAs" -> value.citeAs
      "status" -> value.status
      "experimental" -> value.experimental
      "date" -> value.date
      "approvalDate" -> value.approvalDate
      "lastReviewDate" -> value.lastReviewDate
      "publisher" -> value.publisher
      "contact" -> value.contact
      "author" -> value.author
      "editor" -> value.editor
      "reviewer" -> value.reviewer
      "endorser" -> value.endorser
      "useContext" -> value.useContext
      "purpose" -> value.purpose
      "copyright" -> value.copyright
      "copyrightLabel" -> value.copyrightLabel
      "relatedArtifact" -> value.relatedArtifact
      "description" -> value.description
      "assertion" -> value.assertion
      "note" -> value.note
      "variableDefinition" -> value.variableDefinition
      "synthesisType" -> value.synthesisType
      "studyDesign" -> value.studyDesign
      "statistic" -> value.statistic
      "certainty" -> value.certainty
      else -> null
    }
  }
}

internal object EvidenceVariableDefinitionElements :
  TypeElements(
    "Evidence.variableDefinition",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "description",
      "note",
      "variableRole",
      "observed",
      "intended",
      "directnessMatch",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Evidence.VariableDefinition
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "description" -> value.description
      "note" -> value.note
      "variableRole" -> value.variableRole
      "observed" -> value.observed
      "intended" -> value.intended
      "directnessMatch" -> value.directnessMatch
      else -> null
    }
  }
}

internal object EvidenceStatisticElements :
  TypeElements(
    "Evidence.statistic",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "description",
      "note",
      "statisticType",
      "category",
      "quantity",
      "numberOfEvents",
      "numberAffected",
      "sampleSize",
      "attributeEstimate",
      "modelCharacteristic",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Evidence.Statistic
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "description" -> value.description
      "note" -> value.note
      "statisticType" -> value.statisticType
      "category" -> value.category
      "quantity" -> value.quantity
      "numberOfEvents" -> value.numberOfEvents
      "numberAffected" -> value.numberAffected
      "sampleSize" -> value.sampleSize
      "attributeEstimate" -> value.attributeEstimate
      "modelCharacteristic" -> value.modelCharacteristic
      else -> null
    }
  }
}

internal object EvidenceStatisticSampleSizeElements :
  TypeElements(
    "Evidence.statistic.sampleSize",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "description",
      "note",
      "numberOfStudies",
      "numberOfParticipants",
      "knownDataCount",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Evidence.Statistic.SampleSize
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "description" -> value.description
      "note" -> value.note
      "numberOfStudies" -> value.numberOfStudies
      "numberOfParticipants" -> value.numberOfParticipants
      "knownDataCount" -> value.knownDataCount
      else -> null
    }
  }
}

internal object EvidenceStatisticAttributeEstimateElements :
  TypeElements(
    "Evidence.statistic.attributeEstimate",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "description",
      "note",
      "type",
      "quantity",
      "level",
      "range",
      "attributeEstimate",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Evidence.Statistic.AttributeEstimate
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "description" -> value.description
      "note" -> value.note
      "type" -> value.type
      "quantity" -> value.quantity
      "level" -> value.level
      "range" -> value.range
      "attributeEstimate" -> value.attributeEstimate
      else -> null
    }
  }
}

internal object EvidenceStatisticModelCharacteristicElements :
  TypeElements(
    "Evidence.statistic.modelCharacteristic",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "code",
      "value",
      "variable",
      "attributeEstimate",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Evidence.Statistic.ModelCharacteristic
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "value" -> value.`value`
      "variable" -> value.variable
      "attributeEstimate" -> value.attributeEstimate
      else -> null
    }
  }
}

internal object EvidenceStatisticModelCharacteristicVariableElements :
  TypeElements(
    "Evidence.statistic.modelCharacteristic.variable",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "variableDefinition",
      "handling",
      "valueCategory",
      "valueQuantity",
      "valueRange",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Evidence.Statistic.ModelCharacteristic.Variable
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "variableDefinition" -> value.variableDefinition
      "handling" -> value.handling
      "valueCategory" -> value.valueCategory
      "valueQuantity" -> value.valueQuantity
      "valueRange" -> value.valueRange
      else -> null
    }
  }
}

internal object EvidenceCertaintyElements :
  TypeElements(
    "Evidence.certainty",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "description",
      "note",
      "type",
      "rating",
      "rater",
      "subcomponent",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Evidence.Certainty
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "description" -> value.description
      "note" -> value.note
      "type" -> value.type
      "rating" -> value.rating
      "rater" -> value.rater
      "subcomponent" -> value.subcomponent
      else -> null
    }
  }
}
