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

import dev.ohs.fhir.model.r4b.Invoice
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object InvoiceElements :
  TypeElements(
    "Invoice",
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
      "cancelledReason",
      "type",
      "subject",
      "recipient",
      "date",
      "participant",
      "issuer",
      "account",
      "lineItem",
      "totalPriceComponent",
      "totalNet",
      "totalGross",
      "paymentTerms",
      "note",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Invoice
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
      "cancelledReason" -> value.cancelledReason
      "type" -> value.type
      "subject" -> value.subject
      "recipient" -> value.recipient
      "date" -> value.date
      "participant" -> value.participant
      "issuer" -> value.issuer
      "account" -> value.account
      "lineItem" -> value.lineItem
      "totalPriceComponent" -> value.totalPriceComponent
      "totalNet" -> value.totalNet
      "totalGross" -> value.totalGross
      "paymentTerms" -> value.paymentTerms
      "note" -> value.note
      else -> null
    }
  }
}

internal object InvoiceParticipantElements :
  TypeElements(
    "Invoice.participant",
    listOf("id", "extension", "modifierExtension", "role", "actor"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Invoice.Participant
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "role" -> value.role
      "actor" -> value.actor
      else -> null
    }
  }
}

internal object InvoiceLineItemElements :
  TypeElements(
    "Invoice.lineItem",
    listOf("id", "extension", "modifierExtension", "sequence", "chargeItem", "priceComponent"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Invoice.LineItem
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "sequence" -> value.sequence
      "chargeItem" -> value.chargeItem
      "priceComponent" -> value.priceComponent
      else -> null
    }
  }
}

internal object InvoiceLineItemPriceComponentElements :
  TypeElements(
    "Invoice.lineItem.priceComponent",
    listOf("id", "extension", "modifierExtension", "type", "code", "factor", "amount"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Invoice.LineItem.PriceComponent
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "code" -> value.code
      "factor" -> value.factor
      "amount" -> value.amount
      else -> null
    }
  }
}
