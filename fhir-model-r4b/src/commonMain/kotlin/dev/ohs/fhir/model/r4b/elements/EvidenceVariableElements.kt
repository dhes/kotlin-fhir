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

import dev.ohs.fhir.model.r4b.EvidenceVariable
import dev.ohs.fhir.model.r4b.TypeElements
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
      "description",
      "note",
      "useContext",
      "publisher",
      "contact",
      "author",
      "editor",
      "reviewer",
      "endorser",
      "relatedArtifact",
      "actual",
      "characteristicCombination",
      "characteristic",
      "handling",
      "category",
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
      "description" -> value.description
      "note" -> value.note
      "useContext" -> value.useContext
      "publisher" -> value.publisher
      "contact" -> value.contact
      "author" -> value.author
      "editor" -> value.editor
      "reviewer" -> value.reviewer
      "endorser" -> value.endorser
      "relatedArtifact" -> value.relatedArtifact
      "actual" -> value.`actual`
      "characteristicCombination" -> value.characteristicCombination
      "characteristic" -> value.characteristic
      "handling" -> value.handling
      "category" -> value.category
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
      "method",
      "device",
      "exclude",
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
      "method" -> value.method
      "device" -> value.device
      "exclude" -> value.exclude
      "timeFromStart" -> value.timeFromStart
      "groupMeasure" -> value.groupMeasure
      else -> null
    }
  }
}

internal object EvidenceVariableCharacteristicTimeFromStartElements :
  TypeElements(
    "EvidenceVariable.characteristic.timeFromStart",
    listOf("id", "extension", "modifierExtension", "description", "quantity", "range", "note"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as EvidenceVariable.Characteristic.TimeFromStart
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "description" -> value.description
      "quantity" -> value.quantity
      "range" -> value.range
      "note" -> value.note
      else -> null
    }
  }
}

internal object EvidenceVariableCategoryElements :
  TypeElements(
    "EvidenceVariable.category",
    listOf("id", "extension", "modifierExtension", "name", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as EvidenceVariable.Category
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "name" -> value.name
      "value" -> value.`value`
      else -> null
    }
  }
}
