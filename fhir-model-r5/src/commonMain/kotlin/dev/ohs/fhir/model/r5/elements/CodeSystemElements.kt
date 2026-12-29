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

import dev.ohs.fhir.model.r5.CodeSystem
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object CodeSystemElements :
  TypeElements(
    "CodeSystem",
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
      "status",
      "experimental",
      "date",
      "publisher",
      "contact",
      "description",
      "useContext",
      "jurisdiction",
      "purpose",
      "copyright",
      "copyrightLabel",
      "approvalDate",
      "lastReviewDate",
      "effectivePeriod",
      "topic",
      "author",
      "editor",
      "reviewer",
      "endorser",
      "relatedArtifact",
      "caseSensitive",
      "valueSet",
      "hierarchyMeaning",
      "compositional",
      "versionNeeded",
      "content",
      "supplements",
      "count",
      "filter",
      "property",
      "concept",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CodeSystem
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
      "status" -> value.status
      "experimental" -> value.experimental
      "date" -> value.date
      "publisher" -> value.publisher
      "contact" -> value.contact
      "description" -> value.description
      "useContext" -> value.useContext
      "jurisdiction" -> value.jurisdiction
      "purpose" -> value.purpose
      "copyright" -> value.copyright
      "copyrightLabel" -> value.copyrightLabel
      "approvalDate" -> value.approvalDate
      "lastReviewDate" -> value.lastReviewDate
      "effectivePeriod" -> value.effectivePeriod
      "topic" -> value.topic
      "author" -> value.author
      "editor" -> value.editor
      "reviewer" -> value.reviewer
      "endorser" -> value.endorser
      "relatedArtifact" -> value.relatedArtifact
      "caseSensitive" -> value.caseSensitive
      "valueSet" -> value.valueSet
      "hierarchyMeaning" -> value.hierarchyMeaning
      "compositional" -> value.compositional
      "versionNeeded" -> value.versionNeeded
      "content" -> value.content
      "supplements" -> value.supplements
      "count" -> value.count
      "filter" -> value.filter
      "property" -> value.`property`
      "concept" -> value.concept
      else -> null
    }
  }
}

internal object CodeSystemFilterElements :
  TypeElements(
    "CodeSystem.filter",
    listOf("id", "extension", "modifierExtension", "code", "description", "operator", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CodeSystem.Filter
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "description" -> value.description
      "operator" -> value.`operator`
      "value" -> value.`value`
      else -> null
    }
  }
}

internal object CodeSystemPropertyElements :
  TypeElements(
    "CodeSystem.property",
    listOf("id", "extension", "modifierExtension", "code", "uri", "description", "type"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CodeSystem.Property
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "uri" -> value.uri
      "description" -> value.description
      "type" -> value.type
      else -> null
    }
  }
}

internal object CodeSystemConceptElements :
  TypeElements(
    "CodeSystem.concept",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "code",
      "display",
      "definition",
      "designation",
      "property",
      "concept",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CodeSystem.Concept
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "display" -> value.display
      "definition" -> value.definition
      "designation" -> value.designation
      "property" -> value.`property`
      "concept" -> value.concept
      else -> null
    }
  }
}

internal object CodeSystemConceptDesignationElements :
  TypeElements(
    "CodeSystem.concept.designation",
    listOf("id", "extension", "modifierExtension", "language", "use", "additionalUse", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CodeSystem.Concept.Designation
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "language" -> value.language
      "use" -> value.use
      "additionalUse" -> value.additionalUse
      "value" -> value.`value`
      else -> null
    }
  }
}

internal object CodeSystemConceptPropertyElements :
  TypeElements(
    "CodeSystem.concept.property",
    listOf("id", "extension", "modifierExtension", "code", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CodeSystem.Concept.Property
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "value" -> value.`value`
      else -> null
    }
  }
}
