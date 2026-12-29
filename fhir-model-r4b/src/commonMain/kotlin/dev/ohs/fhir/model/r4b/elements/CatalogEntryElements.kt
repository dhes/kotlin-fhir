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

import dev.ohs.fhir.model.r4b.CatalogEntry
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object CatalogEntryElements :
  TypeElements(
    "CatalogEntry",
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
      "type",
      "orderable",
      "referencedItem",
      "additionalIdentifier",
      "classification",
      "status",
      "validityPeriod",
      "validTo",
      "lastUpdated",
      "additionalCharacteristic",
      "additionalClassification",
      "relatedEntry",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CatalogEntry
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
      "type" -> value.type
      "orderable" -> value.orderable
      "referencedItem" -> value.referencedItem
      "additionalIdentifier" -> value.additionalIdentifier
      "classification" -> value.classification
      "status" -> value.status
      "validityPeriod" -> value.validityPeriod
      "validTo" -> value.validTo
      "lastUpdated" -> value.lastUpdated
      "additionalCharacteristic" -> value.additionalCharacteristic
      "additionalClassification" -> value.additionalClassification
      "relatedEntry" -> value.relatedEntry
      else -> null
    }
  }
}

internal object CatalogEntryRelatedEntryElements :
  TypeElements(
    "CatalogEntry.relatedEntry",
    listOf("id", "extension", "modifierExtension", "relationtype", "item"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CatalogEntry.RelatedEntry
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "relationtype" -> value.relationtype
      "item" -> value.item
      else -> null
    }
  }
}
