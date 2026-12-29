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

import dev.ohs.fhir.model.r5.DataRequirement
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object DataRequirementElements :
  TypeElements(
    "DataRequirement",
    listOf(
      "id",
      "extension",
      "type",
      "profile",
      "subject",
      "mustSupport",
      "codeFilter",
      "dateFilter",
      "valueFilter",
      "limit",
      "sort",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DataRequirement
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "type" -> value.type
      "profile" -> value.profile
      "subject" -> value.subject
      "mustSupport" -> value.mustSupport
      "codeFilter" -> value.codeFilter
      "dateFilter" -> value.dateFilter
      "valueFilter" -> value.valueFilter
      "limit" -> value.limit
      "sort" -> value.sort
      else -> null
    }
  }
}

internal object DataRequirementCodeFilterElements :
  TypeElements(
    "DataRequirement.codeFilter",
    listOf("id", "extension", "path", "searchParam", "valueSet", "code"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DataRequirement.CodeFilter
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "path" -> value.path
      "searchParam" -> value.searchParam
      "valueSet" -> value.valueSet
      "code" -> value.code
      else -> null
    }
  }
}

internal object DataRequirementDateFilterElements :
  TypeElements(
    "DataRequirement.dateFilter",
    listOf("id", "extension", "path", "searchParam", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DataRequirement.DateFilter
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "path" -> value.path
      "searchParam" -> value.searchParam
      "value" -> value.`value`
      else -> null
    }
  }
}

internal object DataRequirementValueFilterElements :
  TypeElements(
    "DataRequirement.valueFilter",
    listOf("id", "extension", "path", "searchParam", "comparator", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DataRequirement.ValueFilter
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "path" -> value.path
      "searchParam" -> value.searchParam
      "comparator" -> value.comparator
      "value" -> value.`value`
      else -> null
    }
  }
}

internal object DataRequirementSortElements :
  TypeElements("DataRequirement.sort", listOf("id", "extension", "path", "direction")) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DataRequirement.Sort
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "path" -> value.path
      "direction" -> value.direction
      else -> null
    }
  }
}
