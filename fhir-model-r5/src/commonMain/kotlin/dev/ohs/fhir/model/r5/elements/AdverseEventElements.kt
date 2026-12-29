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

import dev.ohs.fhir.model.r5.AdverseEvent
import dev.ohs.fhir.model.r5.TypeElements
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
      "status",
      "actuality",
      "category",
      "code",
      "subject",
      "encounter",
      "occurrence",
      "detected",
      "recordedDate",
      "resultingEffect",
      "location",
      "seriousness",
      "outcome",
      "recorder",
      "participant",
      "study",
      "expectedInResearchStudy",
      "suspectEntity",
      "contributingFactor",
      "preventiveAction",
      "mitigatingAction",
      "supportingInfo",
      "note",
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
      "status" -> value.status
      "actuality" -> value.actuality
      "category" -> value.category
      "code" -> value.code
      "subject" -> value.subject
      "encounter" -> value.encounter
      "occurrence" -> value.occurrence
      "detected" -> value.detected
      "recordedDate" -> value.recordedDate
      "resultingEffect" -> value.resultingEffect
      "location" -> value.location
      "seriousness" -> value.seriousness
      "outcome" -> value.outcome
      "recorder" -> value.recorder
      "participant" -> value.participant
      "study" -> value.study
      "expectedInResearchStudy" -> value.expectedInResearchStudy
      "suspectEntity" -> value.suspectEntity
      "contributingFactor" -> value.contributingFactor
      "preventiveAction" -> value.preventiveAction
      "mitigatingAction" -> value.mitigatingAction
      "supportingInfo" -> value.supportingInfo
      "note" -> value.note
      else -> null
    }
  }
}

internal object AdverseEventParticipantElements :
  TypeElements(
    "AdverseEvent.participant",
    listOf("id", "extension", "modifierExtension", "function", "actor"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as AdverseEvent.Participant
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
      "assessmentMethod",
      "entityRelatedness",
      "author",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as AdverseEvent.SuspectEntity.Causality
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "assessmentMethod" -> value.assessmentMethod
      "entityRelatedness" -> value.entityRelatedness
      "author" -> value.author
      else -> null
    }
  }
}

internal object AdverseEventContributingFactorElements :
  TypeElements(
    "AdverseEvent.contributingFactor",
    listOf("id", "extension", "modifierExtension", "item"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as AdverseEvent.ContributingFactor
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "item" -> value.item
      else -> null
    }
  }
}

internal object AdverseEventPreventiveActionElements :
  TypeElements(
    "AdverseEvent.preventiveAction",
    listOf("id", "extension", "modifierExtension", "item"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as AdverseEvent.PreventiveAction
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "item" -> value.item
      else -> null
    }
  }
}

internal object AdverseEventMitigatingActionElements :
  TypeElements(
    "AdverseEvent.mitigatingAction",
    listOf("id", "extension", "modifierExtension", "item"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as AdverseEvent.MitigatingAction
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "item" -> value.item
      else -> null
    }
  }
}

internal object AdverseEventSupportingInfoElements :
  TypeElements(
    "AdverseEvent.supportingInfo",
    listOf("id", "extension", "modifierExtension", "item"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as AdverseEvent.SupportingInfo
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "item" -> value.item
      else -> null
    }
  }
}
