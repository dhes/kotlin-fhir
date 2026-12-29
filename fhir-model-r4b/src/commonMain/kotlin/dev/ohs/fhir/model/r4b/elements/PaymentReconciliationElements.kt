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

import dev.ohs.fhir.model.r4b.PaymentReconciliation
import dev.ohs.fhir.model.r4b.TypeElements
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
      "status",
      "period",
      "created",
      "paymentIssuer",
      "request",
      "requestor",
      "outcome",
      "disposition",
      "paymentDate",
      "paymentAmount",
      "paymentIdentifier",
      "detail",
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
      "status" -> value.status
      "period" -> value.period
      "created" -> value.created
      "paymentIssuer" -> value.paymentIssuer
      "request" -> value.request
      "requestor" -> value.requestor
      "outcome" -> value.outcome
      "disposition" -> value.disposition
      "paymentDate" -> value.paymentDate
      "paymentAmount" -> value.paymentAmount
      "paymentIdentifier" -> value.paymentIdentifier
      "detail" -> value.detail
      "formCode" -> value.formCode
      "processNote" -> value.processNote
      else -> null
    }
  }
}

internal object PaymentReconciliationDetailElements :
  TypeElements(
    "PaymentReconciliation.detail",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "identifier",
      "predecessor",
      "type",
      "request",
      "submitter",
      "response",
      "date",
      "responsible",
      "payee",
      "amount",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as PaymentReconciliation.Detail
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "identifier" -> value.identifier
      "predecessor" -> value.predecessor
      "type" -> value.type
      "request" -> value.request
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
