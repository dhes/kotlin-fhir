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

import dev.ohs.fhir.model.r4b.ConceptMap
import dev.ohs.fhir.model.r4b.TypeElements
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
      "source",
      "target",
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
      "source" -> value.source
      "target" -> value.target
      "group" -> value.group
      else -> null
    }
  }
}

internal object ConceptMapGroupElements :
  TypeElements(
    "ConceptMap.group",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "source",
      "sourceVersion",
      "target",
      "targetVersion",
      "element",
      "unmapped",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ConceptMap.Group
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "source" -> value.source
      "sourceVersion" -> value.sourceVersion
      "target" -> value.target
      "targetVersion" -> value.targetVersion
      "element" -> value.element
      "unmapped" -> value.unmapped
      else -> null
    }
  }
}

internal object ConceptMapGroupElementElements :
  TypeElements(
    "ConceptMap.group.element",
    listOf("id", "extension", "modifierExtension", "code", "display", "target"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ConceptMap.Group.Element
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "display" -> value.display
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
      "equivalence",
      "comment",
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
      "equivalence" -> value.equivalence
      "comment" -> value.comment
      "dependsOn" -> value.dependsOn
      "product" -> value.product
      else -> null
    }
  }
}

internal object ConceptMapGroupElementTargetDependsOnElements :
  TypeElements(
    "ConceptMap.group.element.target.dependsOn",
    listOf("id", "extension", "modifierExtension", "property", "system", "value", "display"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ConceptMap.Group.Element.Target.DependsOn
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "property" -> value.`property`
      "system" -> value.system
      "value" -> value.`value`
      "display" -> value.display
      else -> null
    }
  }
}

internal object ConceptMapGroupUnmappedElements :
  TypeElements(
    "ConceptMap.group.unmapped",
    listOf("id", "extension", "modifierExtension", "mode", "code", "display", "url"),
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
      "url" -> value.url
      else -> null
    }
  }
}
