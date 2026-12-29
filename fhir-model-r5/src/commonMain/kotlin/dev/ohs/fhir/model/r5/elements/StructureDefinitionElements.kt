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

import dev.ohs.fhir.model.r5.StructureDefinition
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object StructureDefinitionElements :
  TypeElements(
    "StructureDefinition",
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
      "keyword",
      "fhirVersion",
      "mapping",
      "kind",
      "abstract",
      "context",
      "contextInvariant",
      "type",
      "baseDefinition",
      "derivation",
      "snapshot",
      "differential",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as StructureDefinition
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
      "keyword" -> value.keyword
      "fhirVersion" -> value.fhirVersion
      "mapping" -> value.mapping
      "kind" -> value.kind
      "abstract" -> value.`abstract`
      "context" -> value.context
      "contextInvariant" -> value.contextInvariant
      "type" -> value.type
      "baseDefinition" -> value.baseDefinition
      "derivation" -> value.derivation
      "snapshot" -> value.snapshot
      "differential" -> value.differential
      else -> null
    }
  }
}

internal object StructureDefinitionMappingElements :
  TypeElements(
    "StructureDefinition.mapping",
    listOf("id", "extension", "modifierExtension", "identity", "uri", "name", "comment"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as StructureDefinition.Mapping
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "identity" -> value.identity
      "uri" -> value.uri
      "name" -> value.name
      "comment" -> value.comment
      else -> null
    }
  }
}

internal object StructureDefinitionContextElements :
  TypeElements(
    "StructureDefinition.context",
    listOf("id", "extension", "modifierExtension", "type", "expression"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as StructureDefinition.Context
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "expression" -> value.expression
      else -> null
    }
  }
}

internal object StructureDefinitionSnapshotElements :
  TypeElements(
    "StructureDefinition.snapshot",
    listOf("id", "extension", "modifierExtension", "element"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as StructureDefinition.Snapshot
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "element" -> value.element
      else -> null
    }
  }
}

internal object StructureDefinitionDifferentialElements :
  TypeElements(
    "StructureDefinition.differential",
    listOf("id", "extension", "modifierExtension", "element"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as StructureDefinition.Differential
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "element" -> value.element
      else -> null
    }
  }
}
