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

import dev.ohs.fhir.model.r4.EvidenceVariable
import dev.ohs.fhir.model.r4.TypeElements
import kotlin.Any
import kotlin.String

internal object EvidenceVariableElements :
  TypeElements(
    "EvidenceVariable",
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
      "type",
      "characteristic",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as EvidenceVariable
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
      "type" -> value.type
      "characteristic" -> value.characteristic
      else -> null
    }
  }
}

internal object EvidenceVariableCharacteristicElements :
  TypeElements(
    "EvidenceVariable.characteristic",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "description",
      "definition",
      "usageContext",
      "exclude",
      "participantEffective",
      "timeFromStart",
      "groupMeasure",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as EvidenceVariable.Characteristic
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "description" -> value.description
      "definition" -> value.definition
      "usageContext" -> value.usageContext
      "exclude" -> value.exclude
      "participantEffective" -> value.participantEffective
      "timeFromStart" -> value.timeFromStart
      "groupMeasure" -> value.groupMeasure
      else -> null
    }
  }
}
