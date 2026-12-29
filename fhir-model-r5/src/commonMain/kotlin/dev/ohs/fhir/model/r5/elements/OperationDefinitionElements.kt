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

import dev.ohs.fhir.model.r5.OperationDefinition
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object OperationDefinitionElements :
  TypeElements(
    "OperationDefinition",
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
      "kind",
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
      "affectsState",
      "code",
      "comment",
      "base",
      "resource",
      "system",
      "type",
      "instance",
      "inputProfile",
      "outputProfile",
      "parameter",
      "overload",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as OperationDefinition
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
      "kind" -> value.kind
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
      "affectsState" -> value.affectsState
      "code" -> value.code
      "comment" -> value.comment
      "base" -> value.base
      "resource" -> value.resource
      "system" -> value.system
      "type" -> value.type
      "instance" -> value.instance
      "inputProfile" -> value.inputProfile
      "outputProfile" -> value.outputProfile
      "parameter" -> value.parameter
      "overload" -> value.overload
      else -> null
    }
  }
}

internal object OperationDefinitionParameterElements :
  TypeElements(
    "OperationDefinition.parameter",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "name",
      "use",
      "scope",
      "min",
      "max",
      "documentation",
      "type",
      "allowedType",
      "targetProfile",
      "searchType",
      "binding",
      "referencedFrom",
      "part",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as OperationDefinition.Parameter
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "name" -> value.name
      "use" -> value.use
      "scope" -> value.scope
      "min" -> value.min
      "max" -> value.max
      "documentation" -> value.documentation
      "type" -> value.type
      "allowedType" -> value.allowedType
      "targetProfile" -> value.targetProfile
      "searchType" -> value.searchType
      "binding" -> value.binding
      "referencedFrom" -> value.referencedFrom
      "part" -> value.part
      else -> null
    }
  }
}

internal object OperationDefinitionParameterBindingElements :
  TypeElements(
    "OperationDefinition.parameter.binding",
    listOf("id", "extension", "modifierExtension", "strength", "valueSet"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as OperationDefinition.Parameter.Binding
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "strength" -> value.strength
      "valueSet" -> value.valueSet
      else -> null
    }
  }
}

internal object OperationDefinitionParameterReferencedFromElements :
  TypeElements(
    "OperationDefinition.parameter.referencedFrom",
    listOf("id", "extension", "modifierExtension", "source", "sourceId"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as OperationDefinition.Parameter.ReferencedFrom
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "source" -> value.source
      "sourceId" -> value.sourceId
      else -> null
    }
  }
}

internal object OperationDefinitionOverloadElements :
  TypeElements(
    "OperationDefinition.overload",
    listOf("id", "extension", "modifierExtension", "parameterName", "comment"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as OperationDefinition.Overload
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "parameterName" -> value.parameterName
      "comment" -> value.comment
      else -> null
    }
  }
}
