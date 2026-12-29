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

import dev.ohs.fhir.model.r5.Requirements
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object RequirementsElements :
  TypeElements(
    "Requirements",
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
      "derivedFrom",
      "reference",
      "actor",
      "statement",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Requirements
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
      "derivedFrom" -> value.derivedFrom
      "reference" -> value.reference
      "actor" -> value.actor
      "statement" -> value.statement
      else -> null
    }
  }
}

internal object RequirementsStatementElements :
  TypeElements(
    "Requirements.statement",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "key",
      "label",
      "conformance",
      "conditionality",
      "requirement",
      "derivedFrom",
      "parent",
      "satisfiedBy",
      "reference",
      "source",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Requirements.Statement
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "key" -> value.key
      "label" -> value.label
      "conformance" -> value.conformance
      "conditionality" -> value.conditionality
      "requirement" -> value.requirement
      "derivedFrom" -> value.derivedFrom
      "parent" -> value.parent
      "satisfiedBy" -> value.satisfiedBy
      "reference" -> value.reference
      "source" -> value.source
      else -> null
    }
  }
}
