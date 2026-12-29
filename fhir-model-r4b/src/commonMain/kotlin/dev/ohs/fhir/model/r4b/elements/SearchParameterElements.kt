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

import dev.ohs.fhir.model.r4b.SearchParameter
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object SearchParameterElements :
  TypeElements(
    "SearchParameter",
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
      "derivedFrom",
      "status",
      "experimental",
      "date",
      "publisher",
      "contact",
      "description",
      "useContext",
      "jurisdiction",
      "purpose",
      "code",
      "base",
      "type",
      "expression",
      "xpath",
      "xpathUsage",
      "target",
      "multipleOr",
      "multipleAnd",
      "comparator",
      "modifier",
      "chain",
      "component",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SearchParameter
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
      "derivedFrom" -> value.derivedFrom
      "status" -> value.status
      "experimental" -> value.experimental
      "date" -> value.date
      "publisher" -> value.publisher
      "contact" -> value.contact
      "description" -> value.description
      "useContext" -> value.useContext
      "jurisdiction" -> value.jurisdiction
      "purpose" -> value.purpose
      "code" -> value.code
      "base" -> value.base
      "type" -> value.type
      "expression" -> value.expression
      "xpath" -> value.xpath
      "xpathUsage" -> value.xpathUsage
      "target" -> value.target
      "multipleOr" -> value.multipleOr
      "multipleAnd" -> value.multipleAnd
      "comparator" -> value.comparator
      "modifier" -> value.modifier
      "chain" -> value.chain
      "component" -> value.component
      else -> null
    }
  }
}

internal object SearchParameterComponentElements :
  TypeElements(
    "SearchParameter.component",
    listOf("id", "extension", "modifierExtension", "definition", "expression"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SearchParameter.Component
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "definition" -> value.definition
      "expression" -> value.expression
      else -> null
    }
  }
}
