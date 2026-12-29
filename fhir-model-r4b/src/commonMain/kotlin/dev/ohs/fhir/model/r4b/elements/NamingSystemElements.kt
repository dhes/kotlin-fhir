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

import dev.ohs.fhir.model.r4b.NamingSystem
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object NamingSystemElements :
  TypeElements(
    "NamingSystem",
    listOf(
      "id",
      "meta",
      "implicitRules",
      "language",
      "text",
      "contained",
      "extension",
      "modifierExtension",
      "name",
      "status",
      "kind",
      "date",
      "publisher",
      "contact",
      "responsible",
      "type",
      "description",
      "useContext",
      "jurisdiction",
      "usage",
      "uniqueId",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as NamingSystem
    return when (name) {
      "id" -> value.id
      "meta" -> value.meta
      "implicitRules" -> value.implicitRules
      "language" -> value.language
      "text" -> value.text
      "contained" -> value.contained
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "name" -> value.name
      "status" -> value.status
      "kind" -> value.kind
      "date" -> value.date
      "publisher" -> value.publisher
      "contact" -> value.contact
      "responsible" -> value.responsible
      "type" -> value.type
      "description" -> value.description
      "useContext" -> value.useContext
      "jurisdiction" -> value.jurisdiction
      "usage" -> value.usage
      "uniqueId" -> value.uniqueId
      else -> null
    }
  }
}

internal object NamingSystemUniqueIdElements :
  TypeElements(
    "NamingSystem.uniqueId",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "type",
      "value",
      "preferred",
      "comment",
      "period",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as NamingSystem.UniqueId
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "value" -> value.`value`
      "preferred" -> value.preferred
      "comment" -> value.comment
      "period" -> value.period
      else -> null
    }
  }
}
