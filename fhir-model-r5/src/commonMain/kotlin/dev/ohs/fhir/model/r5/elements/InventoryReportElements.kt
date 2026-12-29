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

import dev.ohs.fhir.model.r5.InventoryReport
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object InventoryReportElements :
  TypeElements(
    "InventoryReport",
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
      "countType",
      "operationType",
      "operationTypeReason",
      "reportedDateTime",
      "reporter",
      "reportingPeriod",
      "inventoryListing",
      "note",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as InventoryReport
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
      "countType" -> value.countType
      "operationType" -> value.operationType
      "operationTypeReason" -> value.operationTypeReason
      "reportedDateTime" -> value.reportedDateTime
      "reporter" -> value.reporter
      "reportingPeriod" -> value.reportingPeriod
      "inventoryListing" -> value.inventoryListing
      "note" -> value.note
      else -> null
    }
  }
}

internal object InventoryReportInventoryListingElements :
  TypeElements(
    "InventoryReport.inventoryListing",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "location",
      "itemStatus",
      "countingDateTime",
      "item",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as InventoryReport.InventoryListing
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "location" -> value.location
      "itemStatus" -> value.itemStatus
      "countingDateTime" -> value.countingDateTime
      "item" -> value.item
      else -> null
    }
  }
}

internal object InventoryReportInventoryListingItemElements :
  TypeElements(
    "InventoryReport.inventoryListing.item",
    listOf("id", "extension", "modifierExtension", "category", "quantity", "item"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as InventoryReport.InventoryListing.Item
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "category" -> value.category
      "quantity" -> value.quantity
      "item" -> value.item
      else -> null
    }
  }
}
