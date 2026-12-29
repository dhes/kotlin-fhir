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

import dev.ohs.fhir.model.r5.GraphDefinition
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object GraphDefinitionElements :
  TypeElements(
    "GraphDefinition",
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
      "start",
      "node",
      "link",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as GraphDefinition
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
      "start" -> value.start
      "node" -> value.node
      "link" -> value.link
      else -> null
    }
  }
}

internal object GraphDefinitionNodeElements :
  TypeElements(
    "GraphDefinition.node",
    listOf("id", "extension", "modifierExtension", "nodeId", "description", "type", "profile"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as GraphDefinition.Node
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "nodeId" -> value.nodeId
      "description" -> value.description
      "type" -> value.type
      "profile" -> value.profile
      else -> null
    }
  }
}

internal object GraphDefinitionLinkElements :
  TypeElements(
    "GraphDefinition.link",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "description",
      "min",
      "max",
      "sourceId",
      "path",
      "sliceName",
      "targetId",
      "params",
      "compartment",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as GraphDefinition.Link
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "description" -> value.description
      "min" -> value.min
      "max" -> value.max
      "sourceId" -> value.sourceId
      "path" -> value.path
      "sliceName" -> value.sliceName
      "targetId" -> value.targetId
      "params" -> value.params
      "compartment" -> value.compartment
      else -> null
    }
  }
}

internal object GraphDefinitionLinkCompartmentElements :
  TypeElements(
    "GraphDefinition.link.compartment",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "use",
      "rule",
      "code",
      "expression",
      "description",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as GraphDefinition.Link.Compartment
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "use" -> value.use
      "rule" -> value.rule
      "code" -> value.code
      "expression" -> value.expression
      "description" -> value.description
      else -> null
    }
  }
}
