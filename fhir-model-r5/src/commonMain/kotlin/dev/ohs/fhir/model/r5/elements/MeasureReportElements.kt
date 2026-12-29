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

import dev.ohs.fhir.model.r5.MeasureReport
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object MeasureReportElements :
  TypeElements(
    "MeasureReport",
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
      "type",
      "dataUpdateType",
      "measure",
      "subject",
      "date",
      "reporter",
      "reportingVendor",
      "location",
      "period",
      "inputParameters",
      "scoring",
      "improvementNotation",
      "group",
      "supplementalData",
      "evaluatedResource",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MeasureReport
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
      "type" -> value.type
      "dataUpdateType" -> value.dataUpdateType
      "measure" -> value.measure
      "subject" -> value.subject
      "date" -> value.date
      "reporter" -> value.reporter
      "reportingVendor" -> value.reportingVendor
      "location" -> value.location
      "period" -> value.period
      "inputParameters" -> value.inputParameters
      "scoring" -> value.scoring
      "improvementNotation" -> value.improvementNotation
      "group" -> value.group
      "supplementalData" -> value.supplementalData
      "evaluatedResource" -> value.evaluatedResource
      else -> null
    }
  }
}

internal object MeasureReportGroupElements :
  TypeElements(
    "MeasureReport.group",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "linkId",
      "code",
      "subject",
      "population",
      "measureScore",
      "stratifier",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MeasureReport.Group
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "linkId" -> value.linkId
      "code" -> value.code
      "subject" -> value.subject
      "population" -> value.population
      "measureScore" -> value.measureScore
      "stratifier" -> value.stratifier
      else -> null
    }
  }
}

internal object MeasureReportGroupPopulationElements :
  TypeElements(
    "MeasureReport.group.population",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "linkId",
      "code",
      "count",
      "subjectResults",
      "subjectReport",
      "subjects",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MeasureReport.Group.Population
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "linkId" -> value.linkId
      "code" -> value.code
      "count" -> value.count
      "subjectResults" -> value.subjectResults
      "subjectReport" -> value.subjectReport
      "subjects" -> value.subjects
      else -> null
    }
  }
}

internal object MeasureReportGroupStratifierElements :
  TypeElements(
    "MeasureReport.group.stratifier",
    listOf("id", "extension", "modifierExtension", "linkId", "code", "stratum"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MeasureReport.Group.Stratifier
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "linkId" -> value.linkId
      "code" -> value.code
      "stratum" -> value.stratum
      else -> null
    }
  }
}

internal object MeasureReportGroupStratifierStratumElements :
  TypeElements(
    "MeasureReport.group.stratifier.stratum",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "value",
      "component",
      "population",
      "measureScore",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MeasureReport.Group.Stratifier.Stratum
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "value" -> value.`value`
      "component" -> value.component
      "population" -> value.population
      "measureScore" -> value.measureScore
      else -> null
    }
  }
}

internal object MeasureReportGroupStratifierStratumComponentElements :
  TypeElements(
    "MeasureReport.group.stratifier.stratum.component",
    listOf("id", "extension", "modifierExtension", "linkId", "code", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MeasureReport.Group.Stratifier.Stratum.Component
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "linkId" -> value.linkId
      "code" -> value.code
      "value" -> value.`value`
      else -> null
    }
  }
}

internal object MeasureReportGroupStratifierStratumPopulationElements :
  TypeElements(
    "MeasureReport.group.stratifier.stratum.population",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "linkId",
      "code",
      "count",
      "subjectResults",
      "subjectReport",
      "subjects",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MeasureReport.Group.Stratifier.Stratum.Population
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "linkId" -> value.linkId
      "code" -> value.code
      "count" -> value.count
      "subjectResults" -> value.subjectResults
      "subjectReport" -> value.subjectReport
      "subjects" -> value.subjects
      else -> null
    }
  }
}
