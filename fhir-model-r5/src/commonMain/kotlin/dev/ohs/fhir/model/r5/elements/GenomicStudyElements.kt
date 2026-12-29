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

import dev.ohs.fhir.model.r5.GenomicStudy
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object GenomicStudyElements :
  TypeElements(
    "GenomicStudy",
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
      "subject",
      "encounter",
      "startDate",
      "basedOn",
      "referrer",
      "interpreter",
      "reason",
      "instantiatesCanonical",
      "instantiatesUri",
      "note",
      "description",
      "analysis",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as GenomicStudy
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
      "subject" -> value.subject
      "encounter" -> value.encounter
      "startDate" -> value.startDate
      "basedOn" -> value.basedOn
      "referrer" -> value.referrer
      "interpreter" -> value.interpreter
      "reason" -> value.reason
      "instantiatesCanonical" -> value.instantiatesCanonical
      "instantiatesUri" -> value.instantiatesUri
      "note" -> value.note
      "description" -> value.description
      "analysis" -> value.analysis
      else -> null
    }
  }
}

internal object GenomicStudyAnalysisElements :
  TypeElements(
    "GenomicStudy.analysis",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "identifier",
      "methodType",
      "changeType",
      "genomeBuild",
      "instantiatesCanonical",
      "instantiatesUri",
      "title",
      "focus",
      "specimen",
      "date",
      "note",
      "protocolPerformed",
      "regionsStudied",
      "regionsCalled",
      "input",
      "output",
      "performer",
      "device",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as GenomicStudy.Analysis
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "identifier" -> value.identifier
      "methodType" -> value.methodType
      "changeType" -> value.changeType
      "genomeBuild" -> value.genomeBuild
      "instantiatesCanonical" -> value.instantiatesCanonical
      "instantiatesUri" -> value.instantiatesUri
      "title" -> value.title
      "focus" -> value.focus
      "specimen" -> value.specimen
      "date" -> value.date
      "note" -> value.note
      "protocolPerformed" -> value.protocolPerformed
      "regionsStudied" -> value.regionsStudied
      "regionsCalled" -> value.regionsCalled
      "input" -> value.input
      "output" -> value.output
      "performer" -> value.performer
      "device" -> value.device
      else -> null
    }
  }
}

internal object GenomicStudyAnalysisInputElements :
  TypeElements(
    "GenomicStudy.analysis.input",
    listOf("id", "extension", "modifierExtension", "file", "type", "generatedBy"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as GenomicStudy.Analysis.Input
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "file" -> value.`file`
      "type" -> value.type
      "generatedBy" -> value.generatedBy
      else -> null
    }
  }
}

internal object GenomicStudyAnalysisOutputElements :
  TypeElements(
    "GenomicStudy.analysis.output",
    listOf("id", "extension", "modifierExtension", "file", "type"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as GenomicStudy.Analysis.Output
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "file" -> value.`file`
      "type" -> value.type
      else -> null
    }
  }
}

internal object GenomicStudyAnalysisPerformerElements :
  TypeElements(
    "GenomicStudy.analysis.performer",
    listOf("id", "extension", "modifierExtension", "actor", "role"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as GenomicStudy.Analysis.Performer
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "actor" -> value.actor
      "role" -> value.role
      else -> null
    }
  }
}

internal object GenomicStudyAnalysisDeviceElements :
  TypeElements(
    "GenomicStudy.analysis.device",
    listOf("id", "extension", "modifierExtension", "device", "function"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as GenomicStudy.Analysis.Device
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "device" -> value.device
      "function" -> value.function
      else -> null
    }
  }
}
