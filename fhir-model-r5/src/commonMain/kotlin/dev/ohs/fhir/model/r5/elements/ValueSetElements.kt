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

import dev.ohs.fhir.model.r5.TypeElements
import dev.ohs.fhir.model.r5.ValueSet
import kotlin.Any
import kotlin.String

internal object ValueSetElements :
  TypeElements(
    "ValueSet",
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
      "immutable",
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
      "compose",
      "expansion",
      "scope",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ValueSet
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
      "immutable" -> value.immutable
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
      "compose" -> value.compose
      "expansion" -> value.expansion
      "scope" -> value.scope
      else -> null
    }
  }
}

internal object ValueSetComposeElements :
  TypeElements(
    "ValueSet.compose",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "lockedDate",
      "inactive",
      "include",
      "exclude",
      "property",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ValueSet.Compose
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "lockedDate" -> value.lockedDate
      "inactive" -> value.inactive
      "include" -> value.include
      "exclude" -> value.exclude
      "property" -> value.`property`
      else -> null
    }
  }
}

internal object ValueSetComposeIncludeElements :
  TypeElements(
    "ValueSet.compose.include",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "system",
      "version",
      "concept",
      "filter",
      "valueSet",
      "copyright",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ValueSet.Compose.Include
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "system" -> value.system
      "version" -> value.version
      "concept" -> value.concept
      "filter" -> value.filter
      "valueSet" -> value.valueSet
      "copyright" -> value.copyright
      else -> null
    }
  }
}

internal object ValueSetComposeIncludeConceptElements :
  TypeElements(
    "ValueSet.compose.include.concept",
    listOf("id", "extension", "modifierExtension", "code", "display", "designation"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ValueSet.Compose.Include.Concept
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "display" -> value.display
      "designation" -> value.designation
      else -> null
    }
  }
}

internal object ValueSetComposeIncludeConceptDesignationElements :
  TypeElements(
    "ValueSet.compose.include.concept.designation",
    listOf("id", "extension", "modifierExtension", "language", "use", "additionalUse", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ValueSet.Compose.Include.Concept.Designation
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

internal object ValueSetComposeIncludeFilterElements :
  TypeElements(
    "ValueSet.compose.include.filter",
    listOf("id", "extension", "modifierExtension", "property", "op", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ValueSet.Compose.Include.Filter
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "property" -> value.`property`
      "op" -> value.op
      "value" -> value.`value`
      else -> null
    }
  }
}

internal object ValueSetExpansionElements :
  TypeElements(
    "ValueSet.expansion",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "identifier",
      "next",
      "timestamp",
      "total",
      "offset",
      "parameter",
      "property",
      "contains",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ValueSet.Expansion
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "identifier" -> value.identifier
      "next" -> value.next
      "timestamp" -> value.timestamp
      "total" -> value.total
      "offset" -> value.offset
      "parameter" -> value.parameter
      "property" -> value.`property`
      "contains" -> value.contains
      else -> null
    }
  }
}

internal object ValueSetExpansionParameterElements :
  TypeElements(
    "ValueSet.expansion.parameter",
    listOf("id", "extension", "modifierExtension", "name", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ValueSet.Expansion.Parameter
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

internal object ValueSetExpansionPropertyElements :
  TypeElements(
    "ValueSet.expansion.property",
    listOf("id", "extension", "modifierExtension", "code", "uri"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ValueSet.Expansion.Property
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "uri" -> value.uri
      else -> null
    }
  }
}

internal object ValueSetExpansionContainsElements :
  TypeElements(
    "ValueSet.expansion.contains",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "system",
      "abstract",
      "inactive",
      "version",
      "code",
      "display",
      "designation",
      "property",
      "contains",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ValueSet.Expansion.Contains
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "system" -> value.system
      "abstract" -> value.`abstract`
      "inactive" -> value.inactive
      "version" -> value.version
      "code" -> value.code
      "display" -> value.display
      "designation" -> value.designation
      "property" -> value.`property`
      "contains" -> value.contains
      else -> null
    }
  }
}

internal object ValueSetExpansionContainsPropertyElements :
  TypeElements(
    "ValueSet.expansion.contains.property",
    listOf("id", "extension", "modifierExtension", "code", "value", "subProperty"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ValueSet.Expansion.Contains.Property
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "value" -> value.`value`
      "subProperty" -> value.subProperty
      else -> null
    }
  }
}

internal object ValueSetExpansionContainsPropertySubPropertyElements :
  TypeElements(
    "ValueSet.expansion.contains.property.subProperty",
    listOf("id", "extension", "modifierExtension", "code", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ValueSet.Expansion.Contains.Property.SubProperty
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

internal object ValueSetScopeElements :
  TypeElements(
    "ValueSet.scope",
    listOf("id", "extension", "modifierExtension", "inclusionCriteria", "exclusionCriteria"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ValueSet.Scope
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "inclusionCriteria" -> value.inclusionCriteria
      "exclusionCriteria" -> value.exclusionCriteria
      else -> null
    }
  }
}
