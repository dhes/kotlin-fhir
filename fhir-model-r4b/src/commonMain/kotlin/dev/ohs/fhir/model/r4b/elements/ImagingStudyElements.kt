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

import dev.ohs.fhir.model.r4b.ImagingStudy
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object ImagingStudyElements :
  TypeElements(
    "ImagingStudy",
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
      "modality",
      "subject",
      "encounter",
      "started",
      "basedOn",
      "referrer",
      "interpreter",
      "endpoint",
      "numberOfSeries",
      "numberOfInstances",
      "procedureReference",
      "procedureCode",
      "location",
      "reasonCode",
      "reasonReference",
      "note",
      "description",
      "series",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ImagingStudy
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
      "modality" -> value.modality
      "subject" -> value.subject
      "encounter" -> value.encounter
      "started" -> value.started
      "basedOn" -> value.basedOn
      "referrer" -> value.referrer
      "interpreter" -> value.interpreter
      "endpoint" -> value.endpoint
      "numberOfSeries" -> value.numberOfSeries
      "numberOfInstances" -> value.numberOfInstances
      "procedureReference" -> value.procedureReference
      "procedureCode" -> value.procedureCode
      "location" -> value.location
      "reasonCode" -> value.reasonCode
      "reasonReference" -> value.reasonReference
      "note" -> value.note
      "description" -> value.description
      "series" -> value.series
      else -> null
    }
  }
}

internal object ImagingStudySeriesElements :
  TypeElements(
    "ImagingStudy.series",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "uid",
      "number",
      "modality",
      "description",
      "numberOfInstances",
      "endpoint",
      "bodySite",
      "laterality",
      "specimen",
      "started",
      "performer",
      "instance",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ImagingStudy.Series
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "uid" -> value.uid
      "number" -> value.number
      "modality" -> value.modality
      "description" -> value.description
      "numberOfInstances" -> value.numberOfInstances
      "endpoint" -> value.endpoint
      "bodySite" -> value.bodySite
      "laterality" -> value.laterality
      "specimen" -> value.specimen
      "started" -> value.started
      "performer" -> value.performer
      "instance" -> value.instance
      else -> null
    }
  }
}

internal object ImagingStudySeriesPerformerElements :
  TypeElements(
    "ImagingStudy.series.performer",
    listOf("id", "extension", "modifierExtension", "function", "actor"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ImagingStudy.Series.Performer
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "function" -> value.function
      "actor" -> value.actor
      else -> null
    }
  }
}

internal object ImagingStudySeriesInstanceElements :
  TypeElements(
    "ImagingStudy.series.instance",
    listOf("id", "extension", "modifierExtension", "uid", "sopClass", "number", "title"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ImagingStudy.Series.Instance
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "uid" -> value.uid
      "sopClass" -> value.sopClass
      "number" -> value.number
      "title" -> value.title
      else -> null
    }
  }
}
