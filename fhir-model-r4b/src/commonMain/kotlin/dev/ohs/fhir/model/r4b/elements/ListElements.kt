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

import dev.ohs.fhir.model.r4b.List
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object ListElements :
  TypeElements(
    "List",
    listOf(
      "id",
      "meta",
      "implicitRules",
      "language",
      "text",
      "contained",
      "extension",
      "modifierExtension",
      "identifier",
      "status",
      "mode",
      "title",
      "code",
      "subject",
      "encounter",
      "date",
      "source",
      "orderedBy",
      "note",
      "entry",
      "emptyReason",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as List
    return when (name) {
      "id" -> value.id
      "meta" -> value.meta
      "implicitRules" -> value.implicitRules
      "language" -> value.language
      "text" -> value.text
      "contained" -> value.contained
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "identifier" -> value.identifier
      "status" -> value.status
      "mode" -> value.mode
      "title" -> value.title
      "code" -> value.code
      "subject" -> value.subject
      "encounter" -> value.encounter
      "date" -> value.date
      "source" -> value.source
      "orderedBy" -> value.orderedBy
      "note" -> value.note
      "entry" -> value.entry
      "emptyReason" -> value.emptyReason
      else -> null
    }
  }
}

internal object ListEntryElements :
  TypeElements(
    "List.entry",
    listOf("id", "extension", "modifierExtension", "flag", "deleted", "date", "item"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as List.Entry
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "flag" -> value.flag
      "deleted" -> value.deleted
      "date" -> value.date
      "item" -> value.item
      else -> null
    }
  }
}
