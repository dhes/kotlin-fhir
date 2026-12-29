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

import dev.ohs.fhir.model.r4b.ResearchElementDefinition
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object ResearchElementDefinitionElements :
  TypeElements(
    "ResearchElementDefinition",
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
      "shortTitle",
      "subtitle",
      "status",
      "experimental",
      "subject",
      "date",
      "publisher",
      "contact",
      "description",
      "comment",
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
      "type",
      "variableType",
      "characteristic",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ResearchElementDefinition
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
      "shortTitle" -> value.shortTitle
      "subtitle" -> value.subtitle
      "status" -> value.status
      "experimental" -> value.experimental
      "subject" -> value.subject
      "date" -> value.date
      "publisher" -> value.publisher
      "contact" -> value.contact
      "description" -> value.description
      "comment" -> value.comment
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
      "type" -> value.type
      "variableType" -> value.variableType
      "characteristic" -> value.characteristic
      else -> null
    }
  }
}

internal object ResearchElementDefinitionCharacteristicElements :
  TypeElements(
    "ResearchElementDefinition.characteristic",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "definition",
      "usageContext",
      "exclude",
      "unitOfMeasure",
      "studyEffectiveDescription",
      "studyEffective",
      "studyEffectiveTimeFromStart",
      "studyEffectiveGroupMeasure",
      "participantEffectiveDescription",
      "participantEffective",
      "participantEffectiveTimeFromStart",
      "participantEffectiveGroupMeasure",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ResearchElementDefinition.Characteristic
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "definition" -> value.definition
      "usageContext" -> value.usageContext
      "exclude" -> value.exclude
      "unitOfMeasure" -> value.unitOfMeasure
      "studyEffectiveDescription" -> value.studyEffectiveDescription
      "studyEffective" -> value.studyEffective
      "studyEffectiveTimeFromStart" -> value.studyEffectiveTimeFromStart
      "studyEffectiveGroupMeasure" -> value.studyEffectiveGroupMeasure
      "participantEffectiveDescription" -> value.participantEffectiveDescription
      "participantEffective" -> value.participantEffective
      "participantEffectiveTimeFromStart" -> value.participantEffectiveTimeFromStart
      "participantEffectiveGroupMeasure" -> value.participantEffectiveGroupMeasure
      else -> null
    }
  }
}
