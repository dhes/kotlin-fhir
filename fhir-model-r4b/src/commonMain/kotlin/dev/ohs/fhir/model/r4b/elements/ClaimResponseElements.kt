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

import dev.ohs.fhir.model.r4b.ClaimResponse
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object ClaimResponseElements :
  TypeElements(
    "ClaimResponse",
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
      "type",
      "subType",
      "use",
      "patient",
      "created",
      "insurer",
      "requestor",
      "request",
      "outcome",
      "disposition",
      "preAuthRef",
      "preAuthPeriod",
      "payeeType",
      "item",
      "addItem",
      "adjudication",
      "total",
      "payment",
      "fundsReserve",
      "formCode",
      "form",
      "processNote",
      "communicationRequest",
      "insurance",
      "error",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ClaimResponse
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
      "type" -> value.type
      "subType" -> value.subType
      "use" -> value.use
      "patient" -> value.patient
      "created" -> value.created
      "insurer" -> value.insurer
      "requestor" -> value.requestor
      "request" -> value.request
      "outcome" -> value.outcome
      "disposition" -> value.disposition
      "preAuthRef" -> value.preAuthRef
      "preAuthPeriod" -> value.preAuthPeriod
      "payeeType" -> value.payeeType
      "item" -> value.item
      "addItem" -> value.addItem
      "adjudication" -> value.adjudication
      "total" -> value.total
      "payment" -> value.payment
      "fundsReserve" -> value.fundsReserve
      "formCode" -> value.formCode
      "form" -> value.form
      "processNote" -> value.processNote
      "communicationRequest" -> value.communicationRequest
      "insurance" -> value.insurance
      "error" -> value.error
      else -> null
    }
  }
}

internal object ClaimResponseItemElements :
  TypeElements(
    "ClaimResponse.item",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "itemSequence",
      "noteNumber",
      "adjudication",
      "detail",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ClaimResponse.Item
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "itemSequence" -> value.itemSequence
      "noteNumber" -> value.noteNumber
      "adjudication" -> value.adjudication
      "detail" -> value.detail
      else -> null
    }
  }
}

internal object ClaimResponseItemAdjudicationElements :
  TypeElements(
    "ClaimResponse.item.adjudication",
    listOf("id", "extension", "modifierExtension", "category", "reason", "amount", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ClaimResponse.Item.Adjudication
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "category" -> value.category
      "reason" -> value.reason
      "amount" -> value.amount
      "value" -> value.`value`
      else -> null
    }
  }
}

internal object ClaimResponseItemDetailElements :
  TypeElements(
    "ClaimResponse.item.detail",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "detailSequence",
      "noteNumber",
      "adjudication",
      "subDetail",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ClaimResponse.Item.Detail
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "detailSequence" -> value.detailSequence
      "noteNumber" -> value.noteNumber
      "adjudication" -> value.adjudication
      "subDetail" -> value.subDetail
      else -> null
    }
  }
}

internal object ClaimResponseItemDetailSubDetailElements :
  TypeElements(
    "ClaimResponse.item.detail.subDetail",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "subDetailSequence",
      "noteNumber",
      "adjudication",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ClaimResponse.Item.Detail.SubDetail
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "subDetailSequence" -> value.subDetailSequence
      "noteNumber" -> value.noteNumber
      "adjudication" -> value.adjudication
      else -> null
    }
  }
}

internal object ClaimResponseAddItemElements :
  TypeElements(
    "ClaimResponse.addItem",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "itemSequence",
      "detailSequence",
      "subdetailSequence",
      "provider",
      "productOrService",
      "modifier",
      "programCode",
      "serviced",
      "location",
      "quantity",
      "unitPrice",
      "factor",
      "net",
      "bodySite",
      "subSite",
      "noteNumber",
      "adjudication",
      "detail",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ClaimResponse.AddItem
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "itemSequence" -> value.itemSequence
      "detailSequence" -> value.detailSequence
      "subdetailSequence" -> value.subdetailSequence
      "provider" -> value.provider
      "productOrService" -> value.productOrService
      "modifier" -> value.modifier
      "programCode" -> value.programCode
      "serviced" -> value.serviced
      "location" -> value.location
      "quantity" -> value.quantity
      "unitPrice" -> value.unitPrice
      "factor" -> value.factor
      "net" -> value.net
      "bodySite" -> value.bodySite
      "subSite" -> value.subSite
      "noteNumber" -> value.noteNumber
      "adjudication" -> value.adjudication
      "detail" -> value.detail
      else -> null
    }
  }
}

internal object ClaimResponseAddItemDetailElements :
  TypeElements(
    "ClaimResponse.addItem.detail",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "productOrService",
      "modifier",
      "quantity",
      "unitPrice",
      "factor",
      "net",
      "noteNumber",
      "adjudication",
      "subDetail",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ClaimResponse.AddItem.Detail
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "productOrService" -> value.productOrService
      "modifier" -> value.modifier
      "quantity" -> value.quantity
      "unitPrice" -> value.unitPrice
      "factor" -> value.factor
      "net" -> value.net
      "noteNumber" -> value.noteNumber
      "adjudication" -> value.adjudication
      "subDetail" -> value.subDetail
      else -> null
    }
  }
}

internal object ClaimResponseAddItemDetailSubDetailElements :
  TypeElements(
    "ClaimResponse.addItem.detail.subDetail",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "productOrService",
      "modifier",
      "quantity",
      "unitPrice",
      "factor",
      "net",
      "noteNumber",
      "adjudication",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ClaimResponse.AddItem.Detail.SubDetail
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "productOrService" -> value.productOrService
      "modifier" -> value.modifier
      "quantity" -> value.quantity
      "unitPrice" -> value.unitPrice
      "factor" -> value.factor
      "net" -> value.net
      "noteNumber" -> value.noteNumber
      "adjudication" -> value.adjudication
      else -> null
    }
  }
}

internal object ClaimResponseTotalElements :
  TypeElements(
    "ClaimResponse.total",
    listOf("id", "extension", "modifierExtension", "category", "amount"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ClaimResponse.Total
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "category" -> value.category
      "amount" -> value.amount
      else -> null
    }
  }
}

internal object ClaimResponsePaymentElements :
  TypeElements(
    "ClaimResponse.payment",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "type",
      "adjustment",
      "adjustmentReason",
      "date",
      "amount",
      "identifier",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ClaimResponse.Payment
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "adjustment" -> value.adjustment
      "adjustmentReason" -> value.adjustmentReason
      "date" -> value.date
      "amount" -> value.amount
      "identifier" -> value.identifier
      else -> null
    }
  }
}

internal object ClaimResponseProcessNoteElements :
  TypeElements(
    "ClaimResponse.processNote",
    listOf("id", "extension", "modifierExtension", "number", "type", "text", "language"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ClaimResponse.ProcessNote
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "number" -> value.number
      "type" -> value.type
      "text" -> value.text
      "language" -> value.language
      else -> null
    }
  }
}

internal object ClaimResponseInsuranceElements :
  TypeElements(
    "ClaimResponse.insurance",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "sequence",
      "focal",
      "coverage",
      "businessArrangement",
      "claimResponse",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ClaimResponse.Insurance
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "sequence" -> value.sequence
      "focal" -> value.focal
      "coverage" -> value.coverage
      "businessArrangement" -> value.businessArrangement
      "claimResponse" -> value.claimResponse
      else -> null
    }
  }
}

internal object ClaimResponseErrorElements :
  TypeElements(
    "ClaimResponse.error",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "itemSequence",
      "detailSequence",
      "subDetailSequence",
      "code",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ClaimResponse.Error
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "itemSequence" -> value.itemSequence
      "detailSequence" -> value.detailSequence
      "subDetailSequence" -> value.subDetailSequence
      "code" -> value.code
      else -> null
    }
  }
}
