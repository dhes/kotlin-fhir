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

import dev.ohs.fhir.model.r5.ConceptMap
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object ConceptMapElements :
  TypeElements(
    "ConceptMap",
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
      "property",
      "additionalAttribute",
      "sourceScope",
      "targetScope",
      "group",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ConceptMap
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
      "property" -> value.`property`
      "additionalAttribute" -> value.additionalAttribute
      "sourceScope" -> value.sourceScope
      "targetScope" -> value.targetScope
      "group" -> value.group
      else -> null
    }
  }
}

internal object ConceptMapPropertyElements :
  TypeElements(
    "ConceptMap.property",
    listOf("id", "extension", "modifierExtension", "code", "uri", "description", "type", "system"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ConceptMap.Property
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "uri" -> value.uri
      "description" -> value.description
      "type" -> value.type
      "system" -> value.system
      else -> null
    }
  }
}

internal object ConceptMapAdditionalAttributeElements :
  TypeElements(
    "ConceptMap.additionalAttribute",
    listOf("id", "extension", "modifierExtension", "code", "uri", "description", "type"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ConceptMap.AdditionalAttribute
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

internal object ConceptMapGroupElements :
  TypeElements(
    "ConceptMap.group",
    listOf("id", "extension", "modifierExtension", "source", "target", "element", "unmapped"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ConceptMap.Group
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "source" -> value.source
      "target" -> value.target
      "element" -> value.element
      "unmapped" -> value.unmapped
      else -> null
    }
  }
}

internal object ConceptMapGroupElementElements :
  TypeElements(
    "ConceptMap.group.element",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "code",
      "display",
      "valueSet",
      "noMap",
      "target",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ConceptMap.Group.Element
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "display" -> value.display
      "valueSet" -> value.valueSet
      "noMap" -> value.noMap
      "target" -> value.target
      else -> null
    }
  }
}

internal object ConceptMapGroupElementTargetElements :
  TypeElements(
    "ConceptMap.group.element.target",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "code",
      "display",
      "valueSet",
      "relationship",
      "comment",
      "property",
      "dependsOn",
      "product",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ConceptMap.Group.Element.Target
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "display" -> value.display
      "valueSet" -> value.valueSet
      "relationship" -> value.relationship
      "comment" -> value.comment
      "property" -> value.`property`
      "dependsOn" -> value.dependsOn
      "product" -> value.product
      else -> null
    }
  }
}

internal object ConceptMapGroupElementTargetPropertyElements :
  TypeElements(
    "ConceptMap.group.element.target.property",
    listOf("id", "extension", "modifierExtension", "code", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ConceptMap.Group.Element.Target.Property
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

internal object ConceptMapGroupElementTargetDependsOnElements :
  TypeElements(
    "ConceptMap.group.element.target.dependsOn",
    listOf("id", "extension", "modifierExtension", "attribute", "value", "valueSet"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ConceptMap.Group.Element.Target.DependsOn
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "attribute" -> value.attribute
      "value" -> value.`value`
      "valueSet" -> value.valueSet
      else -> null
    }
  }
}

internal object ConceptMapGroupUnmappedElements :
  TypeElements(
    "ConceptMap.group.unmapped",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "mode",
      "code",
      "display",
      "valueSet",
      "relationship",
      "otherMap",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ConceptMap.Group.Unmapped
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "mode" -> value.mode
      "code" -> value.code
      "display" -> value.display
      "valueSet" -> value.valueSet
      "relationship" -> value.relationship
      "otherMap" -> value.otherMap
      else -> null
    }
  }
}
