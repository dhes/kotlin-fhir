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

import dev.ohs.fhir.model.r5.StructureMap
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object StructureMapElements :
  TypeElements(
    "StructureMap",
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
      "structure",
      "import",
      "const",
      "group",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as StructureMap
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
      "structure" -> value.structure
      "import" -> value.`import`
      "const" -> value.`const`
      "group" -> value.group
      else -> null
    }
  }
}

internal object StructureMapStructureElements :
  TypeElements(
    "StructureMap.structure",
    listOf("id", "extension", "modifierExtension", "url", "mode", "alias", "documentation"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as StructureMap.Structure
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "url" -> value.url
      "mode" -> value.mode
      "alias" -> value.alias
      "documentation" -> value.documentation
      else -> null
    }
  }
}

internal object StructureMapConstElements :
  TypeElements(
    "StructureMap.const",
    listOf("id", "extension", "modifierExtension", "name", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as StructureMap.Const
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

internal object StructureMapGroupElements :
  TypeElements(
    "StructureMap.group",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "name",
      "extends",
      "typeMode",
      "documentation",
      "input",
      "rule",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as StructureMap.Group
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "name" -> value.name
      "extends" -> value.extends
      "typeMode" -> value.typeMode
      "documentation" -> value.documentation
      "input" -> value.input
      "rule" -> value.rule
      else -> null
    }
  }
}

internal object StructureMapGroupInputElements :
  TypeElements(
    "StructureMap.group.input",
    listOf("id", "extension", "modifierExtension", "name", "type", "mode", "documentation"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as StructureMap.Group.Input
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "name" -> value.name
      "type" -> value.type
      "mode" -> value.mode
      "documentation" -> value.documentation
      else -> null
    }
  }
}

internal object StructureMapGroupRuleElements :
  TypeElements(
    "StructureMap.group.rule",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "name",
      "source",
      "target",
      "rule",
      "dependent",
      "documentation",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as StructureMap.Group.Rule
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "name" -> value.name
      "source" -> value.source
      "target" -> value.target
      "rule" -> value.rule
      "dependent" -> value.dependent
      "documentation" -> value.documentation
      else -> null
    }
  }
}

internal object StructureMapGroupRuleSourceElements :
  TypeElements(
    "StructureMap.group.rule.source",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "context",
      "min",
      "max",
      "type",
      "defaultValue",
      "element",
      "listMode",
      "variable",
      "condition",
      "check",
      "logMessage",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as StructureMap.Group.Rule.Source
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "context" -> value.context
      "min" -> value.min
      "max" -> value.max
      "type" -> value.type
      "defaultValue" -> value.defaultValue
      "element" -> value.element
      "listMode" -> value.listMode
      "variable" -> value.variable
      "condition" -> value.condition
      "check" -> value.check
      "logMessage" -> value.logMessage
      else -> null
    }
  }
}

internal object StructureMapGroupRuleTargetElements :
  TypeElements(
    "StructureMap.group.rule.target",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "context",
      "element",
      "variable",
      "listMode",
      "listRuleId",
      "transform",
      "parameter",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as StructureMap.Group.Rule.Target
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "context" -> value.context
      "element" -> value.element
      "variable" -> value.variable
      "listMode" -> value.listMode
      "listRuleId" -> value.listRuleId
      "transform" -> value.transform
      "parameter" -> value.parameter
      else -> null
    }
  }
}

internal object StructureMapGroupRuleTargetParameterElements :
  TypeElements(
    "StructureMap.group.rule.target.parameter",
    listOf("id", "extension", "modifierExtension", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as StructureMap.Group.Rule.Target.Parameter
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "value" -> value.`value`
      else -> null
    }
  }
}

internal object StructureMapGroupRuleDependentElements :
  TypeElements(
    "StructureMap.group.rule.dependent",
    listOf("id", "extension", "modifierExtension", "name", "parameter"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as StructureMap.Group.Rule.Dependent
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "name" -> value.name
      "parameter" -> value.parameter
      else -> null
    }
  }
}
