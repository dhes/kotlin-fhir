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

import dev.ohs.fhir.model.r4b.AdverseEvent
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object AdverseEventElements :
  TypeElements(
    "AdverseEvent",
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
      "actuality",
      "category",
      "event",
      "subject",
      "encounter",
      "date",
      "detected",
      "recordedDate",
      "resultingCondition",
      "location",
      "seriousness",
      "severity",
      "outcome",
      "recorder",
      "contributor",
      "suspectEntity",
      "subjectMedicalHistory",
      "referenceDocument",
      "study",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as AdverseEvent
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
      "actuality" -> value.actuality
      "category" -> value.category
      "event" -> value.event
      "subject" -> value.subject
      "encounter" -> value.encounter
      "date" -> value.date
      "detected" -> value.detected
      "recordedDate" -> value.recordedDate
      "resultingCondition" -> value.resultingCondition
      "location" -> value.location
      "seriousness" -> value.seriousness
      "severity" -> value.severity
      "outcome" -> value.outcome
      "recorder" -> value.recorder
      "contributor" -> value.contributor
      "suspectEntity" -> value.suspectEntity
      "subjectMedicalHistory" -> value.subjectMedicalHistory
      "referenceDocument" -> value.referenceDocument
      "study" -> value.study
      else -> null
    }
  }
}

internal object AdverseEventSuspectEntityElements :
  TypeElements(
    "AdverseEvent.suspectEntity",
    listOf("id", "extension", "modifierExtension", "instance", "causality"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as AdverseEvent.SuspectEntity
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "instance" -> value.instance
      "causality" -> value.causality
      else -> null
    }
  }
}

internal object AdverseEventSuspectEntityCausalityElements :
  TypeElements(
    "AdverseEvent.suspectEntity.causality",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "assessment",
      "productRelatedness",
      "author",
      "method",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as AdverseEvent.SuspectEntity.Causality
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "assessment" -> value.assessment
      "productRelatedness" -> value.productRelatedness
      "author" -> value.author
      "method" -> value.method
      else -> null
    }
  }
}
