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

package dev.ohs.fhir.model.r4.elements

import dev.ohs.fhir.model.r4.EffectEvidenceSynthesis
import dev.ohs.fhir.model.r4.TypeElements
import kotlin.Any
import kotlin.String

internal object EffectEvidenceSynthesisElements :
  TypeElements(
    "EffectEvidenceSynthesis",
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
      "status",
      "date",
      "publisher",
      "contact",
      "description",
      "note",
      "useContext",
      "jurisdiction",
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
      "synthesisType",
      "studyType",
      "population",
      "exposure",
      "exposureAlternative",
      "outcome",
      "sampleSize",
      "resultsByExposure",
      "effectEstimate",
      "certainty",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as EffectEvidenceSynthesis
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
      "status" -> value.status
      "date" -> value.date
      "publisher" -> value.publisher
      "contact" -> value.contact
      "description" -> value.description
      "note" -> value.note
      "useContext" -> value.useContext
      "jurisdiction" -> value.jurisdiction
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
      "synthesisType" -> value.synthesisType
      "studyType" -> value.studyType
      "population" -> value.population
      "exposure" -> value.exposure
      "exposureAlternative" -> value.exposureAlternative
      "outcome" -> value.outcome
      "sampleSize" -> value.sampleSize
      "resultsByExposure" -> value.resultsByExposure
      "effectEstimate" -> value.effectEstimate
      "certainty" -> value.certainty
      else -> null
    }
  }
}

internal object EffectEvidenceSynthesisSampleSizeElements :
  TypeElements(
    "EffectEvidenceSynthesis.sampleSize",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "description",
      "numberOfStudies",
      "numberOfParticipants",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as EffectEvidenceSynthesis.SampleSize
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "description" -> value.description
      "numberOfStudies" -> value.numberOfStudies
      "numberOfParticipants" -> value.numberOfParticipants
      else -> null
    }
  }
}

internal object EffectEvidenceSynthesisResultsByExposureElements :
  TypeElements(
    "EffectEvidenceSynthesis.resultsByExposure",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "description",
      "exposureState",
      "variantState",
      "riskEvidenceSynthesis",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as EffectEvidenceSynthesis.ResultsByExposure
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "description" -> value.description
      "exposureState" -> value.exposureState
      "variantState" -> value.variantState
      "riskEvidenceSynthesis" -> value.riskEvidenceSynthesis
      else -> null
    }
  }
}

internal object EffectEvidenceSynthesisEffectEstimateElements :
  TypeElements(
    "EffectEvidenceSynthesis.effectEstimate",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "description",
      "type",
      "variantState",
      "value",
      "unitOfMeasure",
      "precisionEstimate",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as EffectEvidenceSynthesis.EffectEstimate
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "description" -> value.description
      "type" -> value.type
      "variantState" -> value.variantState
      "value" -> value.`value`
      "unitOfMeasure" -> value.unitOfMeasure
      "precisionEstimate" -> value.precisionEstimate
      else -> null
    }
  }
}

internal object EffectEvidenceSynthesisEffectEstimatePrecisionEstimateElements :
  TypeElements(
    "EffectEvidenceSynthesis.effectEstimate.precisionEstimate",
    listOf("id", "extension", "modifierExtension", "type", "level", "from", "to"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as EffectEvidenceSynthesis.EffectEstimate.PrecisionEstimate
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "level" -> value.level
      "from" -> value.from
      "to" -> value.to
      else -> null
    }
  }
}

internal object EffectEvidenceSynthesisCertaintyElements :
  TypeElements(
    "EffectEvidenceSynthesis.certainty",
    listOf("id", "extension", "modifierExtension", "rating", "note", "certaintySubcomponent"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as EffectEvidenceSynthesis.Certainty
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "rating" -> value.rating
      "note" -> value.note
      "certaintySubcomponent" -> value.certaintySubcomponent
      else -> null
    }
  }
}

internal object EffectEvidenceSynthesisCertaintyCertaintySubcomponentElements :
  TypeElements(
    "EffectEvidenceSynthesis.certainty.certaintySubcomponent",
    listOf("id", "extension", "modifierExtension", "type", "rating", "note"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as EffectEvidenceSynthesis.Certainty.CertaintySubcomponent
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "rating" -> value.rating
      "note" -> value.note
      else -> null
    }
  }
}
