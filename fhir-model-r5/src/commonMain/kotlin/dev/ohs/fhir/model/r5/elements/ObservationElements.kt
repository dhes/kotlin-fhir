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

import dev.ohs.fhir.model.r5.Observation
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object ObservationElements :
  TypeElements(
    "Observation",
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
      "instantiates",
      "basedOn",
      "triggeredBy",
      "partOf",
      "status",
      "category",
      "code",
      "subject",
      "focus",
      "encounter",
      "effective",
      "issued",
      "performer",
      "value",
      "dataAbsentReason",
      "interpretation",
      "note",
      "bodySite",
      "bodyStructure",
      "method",
      "specimen",
      "device",
      "referenceRange",
      "hasMember",
      "derivedFrom",
      "component",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Observation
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
      "instantiates" -> value.instantiates
      "basedOn" -> value.basedOn
      "triggeredBy" -> value.triggeredBy
      "partOf" -> value.partOf
      "status" -> value.status
      "category" -> value.category
      "code" -> value.code
      "subject" -> value.subject
      "focus" -> value.focus
      "encounter" -> value.encounter
      "effective" -> value.effective
      "issued" -> value.issued
      "performer" -> value.performer
      "value" -> value.`value`
      "dataAbsentReason" -> value.dataAbsentReason
      "interpretation" -> value.interpretation
      "note" -> value.note
      "bodySite" -> value.bodySite
      "bodyStructure" -> value.bodyStructure
      "method" -> value.method
      "specimen" -> value.specimen
      "device" -> value.device
      "referenceRange" -> value.referenceRange
      "hasMember" -> value.hasMember
      "derivedFrom" -> value.derivedFrom
      "component" -> value.component
      else -> null
    }
  }
}

internal object ObservationTriggeredByElements :
  TypeElements(
    "Observation.triggeredBy",
    listOf("id", "extension", "modifierExtension", "observation", "type", "reason"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Observation.TriggeredBy
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "observation" -> value.observation
      "type" -> value.type
      "reason" -> value.reason
      else -> null
    }
  }
}

internal object ObservationReferenceRangeElements :
  TypeElements(
    "Observation.referenceRange",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "low",
      "high",
      "normalValue",
      "type",
      "appliesTo",
      "age",
      "text",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Observation.ReferenceRange
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "low" -> value.low
      "high" -> value.high
      "normalValue" -> value.normalValue
      "type" -> value.type
      "appliesTo" -> value.appliesTo
      "age" -> value.age
      "text" -> value.text
      else -> null
    }
  }
}

internal object ObservationComponentElements :
  TypeElements(
    "Observation.component",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "code",
      "value",
      "dataAbsentReason",
      "interpretation",
      "referenceRange",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Observation.Component
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "value" -> value.`value`
      "dataAbsentReason" -> value.dataAbsentReason
      "interpretation" -> value.interpretation
      "referenceRange" -> value.referenceRange
      else -> null
    }
  }
}
