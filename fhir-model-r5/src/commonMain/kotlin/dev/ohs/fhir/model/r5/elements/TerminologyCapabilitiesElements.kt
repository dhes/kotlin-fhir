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

import dev.ohs.fhir.model.r5.TerminologyCapabilities
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object TerminologyCapabilitiesElements :
  TypeElements(
    "TerminologyCapabilities",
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
      "kind",
      "software",
      "implementation",
      "lockedDate",
      "codeSystem",
      "expansion",
      "codeSearch",
      "validateCode",
      "translation",
      "closure",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TerminologyCapabilities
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
      "kind" -> value.kind
      "software" -> value.software
      "implementation" -> value.implementation
      "lockedDate" -> value.lockedDate
      "codeSystem" -> value.codeSystem
      "expansion" -> value.expansion
      "codeSearch" -> value.codeSearch
      "validateCode" -> value.validateCode
      "translation" -> value.translation
      "closure" -> value.closure
      else -> null
    }
  }
}

internal object TerminologyCapabilitiesSoftwareElements :
  TypeElements(
    "TerminologyCapabilities.software",
    listOf("id", "extension", "modifierExtension", "name", "version"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TerminologyCapabilities.Software
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "name" -> value.name
      "version" -> value.version
      else -> null
    }
  }
}

internal object TerminologyCapabilitiesImplementationElements :
  TypeElements(
    "TerminologyCapabilities.implementation",
    listOf("id", "extension", "modifierExtension", "description", "url"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TerminologyCapabilities.Implementation
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "description" -> value.description
      "url" -> value.url
      else -> null
    }
  }
}

internal object TerminologyCapabilitiesCodeSystemElements :
  TypeElements(
    "TerminologyCapabilities.codeSystem",
    listOf("id", "extension", "modifierExtension", "uri", "version", "content", "subsumption"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TerminologyCapabilities.CodeSystem
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "uri" -> value.uri
      "version" -> value.version
      "content" -> value.content
      "subsumption" -> value.subsumption
      else -> null
    }
  }
}

internal object TerminologyCapabilitiesCodeSystemVersionElements :
  TypeElements(
    "TerminologyCapabilities.codeSystem.version",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "code",
      "isDefault",
      "compositional",
      "language",
      "filter",
      "property",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TerminologyCapabilities.CodeSystem.Version
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "isDefault" -> value.isDefault
      "compositional" -> value.compositional
      "language" -> value.language
      "filter" -> value.filter
      "property" -> value.`property`
      else -> null
    }
  }
}

internal object TerminologyCapabilitiesCodeSystemVersionFilterElements :
  TypeElements(
    "TerminologyCapabilities.codeSystem.version.filter",
    listOf("id", "extension", "modifierExtension", "code", "op"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TerminologyCapabilities.CodeSystem.Version.Filter
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "op" -> value.op
      else -> null
    }
  }
}

internal object TerminologyCapabilitiesExpansionElements :
  TypeElements(
    "TerminologyCapabilities.expansion",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "hierarchical",
      "paging",
      "incomplete",
      "parameter",
      "textFilter",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TerminologyCapabilities.Expansion
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "hierarchical" -> value.hierarchical
      "paging" -> value.paging
      "incomplete" -> value.incomplete
      "parameter" -> value.parameter
      "textFilter" -> value.textFilter
      else -> null
    }
  }
}

internal object TerminologyCapabilitiesExpansionParameterElements :
  TypeElements(
    "TerminologyCapabilities.expansion.parameter",
    listOf("id", "extension", "modifierExtension", "name", "documentation"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TerminologyCapabilities.Expansion.Parameter
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "name" -> value.name
      "documentation" -> value.documentation
      else -> null
    }
  }
}

internal object TerminologyCapabilitiesValidateCodeElements :
  TypeElements(
    "TerminologyCapabilities.validateCode",
    listOf("id", "extension", "modifierExtension", "translations"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TerminologyCapabilities.ValidateCode
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "translations" -> value.translations
      else -> null
    }
  }
}

internal object TerminologyCapabilitiesTranslationElements :
  TypeElements(
    "TerminologyCapabilities.translation",
    listOf("id", "extension", "modifierExtension", "needsMap"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TerminologyCapabilities.Translation
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "needsMap" -> value.needsMap
      else -> null
    }
  }
}

internal object TerminologyCapabilitiesClosureElements :
  TypeElements(
    "TerminologyCapabilities.closure",
    listOf("id", "extension", "modifierExtension", "translation"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TerminologyCapabilities.Closure
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "translation" -> value.translation
      else -> null
    }
  }
}
