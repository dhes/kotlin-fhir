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

import dev.ohs.fhir.model.r5.PaymentReconciliation
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object PaymentReconciliationElements :
  TypeElements(
    "PaymentReconciliation",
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
      "status",
      "kind",
      "period",
      "created",
      "enterer",
      "issuerType",
      "paymentIssuer",
      "request",
      "requestor",
      "outcome",
      "disposition",
      "date",
      "location",
      "method",
      "cardBrand",
      "accountNumber",
      "expirationDate",
      "processor",
      "referenceNumber",
      "authorization",
      "tenderedAmount",
      "returnedAmount",
      "amount",
      "paymentIdentifier",
      "allocation",
      "formCode",
      "processNote",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as PaymentReconciliation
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
      "status" -> value.status
      "kind" -> value.kind
      "period" -> value.period
      "created" -> value.created
      "enterer" -> value.enterer
      "issuerType" -> value.issuerType
      "paymentIssuer" -> value.paymentIssuer
      "request" -> value.request
      "requestor" -> value.requestor
      "outcome" -> value.outcome
      "disposition" -> value.disposition
      "date" -> value.date
      "location" -> value.location
      "method" -> value.method
      "cardBrand" -> value.cardBrand
      "accountNumber" -> value.accountNumber
      "expirationDate" -> value.expirationDate
      "processor" -> value.processor
      "referenceNumber" -> value.referenceNumber
      "authorization" -> value.authorization
      "tenderedAmount" -> value.tenderedAmount
      "returnedAmount" -> value.returnedAmount
      "amount" -> value.amount
      "paymentIdentifier" -> value.paymentIdentifier
      "allocation" -> value.allocation
      "formCode" -> value.formCode
      "processNote" -> value.processNote
      else -> null
    }
  }
}

internal object PaymentReconciliationAllocationElements :
  TypeElements(
    "PaymentReconciliation.allocation",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "identifier",
      "predecessor",
      "target",
      "targetItem",
      "encounter",
      "account",
      "type",
      "submitter",
      "response",
      "date",
      "responsible",
      "payee",
      "amount",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as PaymentReconciliation.Allocation
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "identifier" -> value.identifier
      "predecessor" -> value.predecessor
      "target" -> value.target
      "targetItem" -> value.targetItem
      "encounter" -> value.encounter
      "account" -> value.account
      "type" -> value.type
      "submitter" -> value.submitter
      "response" -> value.response
      "date" -> value.date
      "responsible" -> value.responsible
      "payee" -> value.payee
      "amount" -> value.amount
      else -> null
    }
  }
}

internal object PaymentReconciliationProcessNoteElements :
  TypeElements(
    "PaymentReconciliation.processNote",
    listOf("id", "extension", "modifierExtension", "type", "text"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as PaymentReconciliation.ProcessNote
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "text" -> value.text
      else -> null
    }
  }
}
