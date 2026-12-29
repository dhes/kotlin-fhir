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

import dev.ohs.fhir.model.r5.EvidenceVariable
import dev.ohs.fhir.model.r5.TypeElements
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
      "versionAlgorithm",
      "name",
      "title",
      "shortTitle",
      "status",
      "experimental",
      "date",
      "publisher",
      "contact",
      "description",
      "note",
      "useContext",
      "purpose",
      "copyright",
      "copyrightLabel",
      "approvalDate",
      "lastReviewDate",
      "effectivePeriod",
      "author",
      "editor",
      "reviewer",
      "endorser",
      "relatedArtifact",
      "actual",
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
      "versionAlgorithm" -> value.versionAlgorithm
      "name" -> value.name
      "title" -> value.title
      "shortTitle" -> value.shortTitle
      "status" -> value.status
      "experimental" -> value.experimental
      "date" -> value.date
      "publisher" -> value.publisher
      "contact" -> value.contact
      "description" -> value.description
      "note" -> value.note
      "useContext" -> value.useContext
      "purpose" -> value.purpose
      "copyright" -> value.copyright
      "copyrightLabel" -> value.copyrightLabel
      "approvalDate" -> value.approvalDate
      "lastReviewDate" -> value.lastReviewDate
      "effectivePeriod" -> value.effectivePeriod
      "author" -> value.author
      "editor" -> value.editor
      "reviewer" -> value.reviewer
      "endorser" -> value.endorser
      "relatedArtifact" -> value.relatedArtifact
      "actual" -> value.`actual`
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
      "linkId",
      "description",
      "note",
      "exclude",
      "definitionReference",
      "definitionCanonical",
      "definitionCodeableConcept",
      "definitionExpression",
      "definitionId",
      "definitionByTypeAndValue",
      "definitionByCombination",
      "instances",
      "duration",
      "timeFromEvent",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as EvidenceVariable.Characteristic
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "linkId" -> value.linkId
      "description" -> value.description
      "note" -> value.note
      "exclude" -> value.exclude
      "definitionReference" -> value.definitionReference
      "definitionCanonical" -> value.definitionCanonical
      "definitionCodeableConcept" -> value.definitionCodeableConcept
      "definitionExpression" -> value.definitionExpression
      "definitionId" -> value.definitionId
      "definitionByTypeAndValue" -> value.definitionByTypeAndValue
      "definitionByCombination" -> value.definitionByCombination
      "instances" -> value.instances
      "duration" -> value.duration
      "timeFromEvent" -> value.timeFromEvent
      else -> null
    }
  }
}

internal object EvidenceVariableCharacteristicDefinitionByTypeAndValueElements :
  TypeElements(
    "EvidenceVariable.characteristic.definitionByTypeAndValue",
    listOf("id", "extension", "modifierExtension", "type", "method", "device", "value", "offset"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as EvidenceVariable.Characteristic.DefinitionByTypeAndValue
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "method" -> value.method
      "device" -> value.device
      "value" -> value.`value`
      "offset" -> value.offset
      else -> null
    }
  }
}

internal object EvidenceVariableCharacteristicDefinitionByCombinationElements :
  TypeElements(
    "EvidenceVariable.characteristic.definitionByCombination",
    listOf("id", "extension", "modifierExtension", "code", "threshold", "characteristic"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as EvidenceVariable.Characteristic.DefinitionByCombination
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "threshold" -> value.threshold
      "characteristic" -> value.characteristic
      else -> null
    }
  }
}

internal object EvidenceVariableCharacteristicTimeFromEventElements :
  TypeElements(
    "EvidenceVariable.characteristic.timeFromEvent",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "description",
      "note",
      "event",
      "quantity",
      "range",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as EvidenceVariable.Characteristic.TimeFromEvent
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "description" -> value.description
      "note" -> value.note
      "event" -> value.event
      "quantity" -> value.quantity
      "range" -> value.range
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
