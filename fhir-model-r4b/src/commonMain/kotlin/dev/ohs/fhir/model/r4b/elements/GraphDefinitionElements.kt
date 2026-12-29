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

import dev.ohs.fhir.model.r4b.GraphDefinition
import dev.ohs.fhir.model.r4b.TypeElements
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
      "version",
      "name",
      "status",
      "experimental",
      "date",
      "publisher",
      "contact",
      "description",
      "useContext",
      "jurisdiction",
      "purpose",
      "start",
      "profile",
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
      "version" -> value.version
      "name" -> value.name
      "status" -> value.status
      "experimental" -> value.experimental
      "date" -> value.date
      "publisher" -> value.publisher
      "contact" -> value.contact
      "description" -> value.description
      "useContext" -> value.useContext
      "jurisdiction" -> value.jurisdiction
      "purpose" -> value.purpose
      "start" -> value.start
      "profile" -> value.profile
      "link" -> value.link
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
      "path",
      "sliceName",
      "min",
      "max",
      "description",
      "target",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as GraphDefinition.Link
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "path" -> value.path
      "sliceName" -> value.sliceName
      "min" -> value.min
      "max" -> value.max
      "description" -> value.description
      "target" -> value.target
      else -> null
    }
  }
}

internal object GraphDefinitionLinkTargetElements :
  TypeElements(
    "GraphDefinition.link.target",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "type",
      "params",
      "profile",
      "compartment",
      "link",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as GraphDefinition.Link.Target
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "params" -> value.params
      "profile" -> value.profile
      "compartment" -> value.compartment
      "link" -> value.link
      else -> null
    }
  }
}

internal object GraphDefinitionLinkTargetCompartmentElements :
  TypeElements(
    "GraphDefinition.link.target.compartment",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "use",
      "code",
      "rule",
      "expression",
      "description",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as GraphDefinition.Link.Target.Compartment
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "use" -> value.use
      "code" -> value.code
      "rule" -> value.rule
      "expression" -> value.expression
      "description" -> value.description
      else -> null
    }
  }
}
