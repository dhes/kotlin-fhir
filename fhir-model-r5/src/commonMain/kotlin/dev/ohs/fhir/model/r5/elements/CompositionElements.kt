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

import dev.ohs.fhir.model.r5.Composition
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object CompositionElements :
  TypeElements(
    "Composition",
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
      "status",
      "type",
      "category",
      "subject",
      "encounter",
      "date",
      "useContext",
      "author",
      "name",
      "title",
      "note",
      "attester",
      "custodian",
      "relatesTo",
      "event",
      "section",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Composition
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
      "status" -> value.status
      "type" -> value.type
      "category" -> value.category
      "subject" -> value.subject
      "encounter" -> value.encounter
      "date" -> value.date
      "useContext" -> value.useContext
      "author" -> value.author
      "name" -> value.name
      "title" -> value.title
      "note" -> value.note
      "attester" -> value.attester
      "custodian" -> value.custodian
      "relatesTo" -> value.relatesTo
      "event" -> value.event
      "section" -> value.section
      else -> null
    }
  }
}

internal object CompositionAttesterElements :
  TypeElements(
    "Composition.attester",
    listOf("id", "extension", "modifierExtension", "mode", "time", "party"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Composition.Attester
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "mode" -> value.mode
      "time" -> value.time
      "party" -> value.party
      else -> null
    }
  }
}

internal object CompositionEventElements :
  TypeElements(
    "Composition.event",
    listOf("id", "extension", "modifierExtension", "period", "detail"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Composition.Event
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "period" -> value.period
      "detail" -> value.detail
      else -> null
    }
  }
}

internal object CompositionSectionElements :
  TypeElements(
    "Composition.section",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "title",
      "code",
      "author",
      "focus",
      "text",
      "orderedBy",
      "entry",
      "emptyReason",
      "section",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Composition.Section
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "title" -> value.title
      "code" -> value.code
      "author" -> value.author
      "focus" -> value.focus
      "text" -> value.text
      "orderedBy" -> value.orderedBy
      "entry" -> value.entry
      "emptyReason" -> value.emptyReason
      "section" -> value.section
      else -> null
    }
  }
}
