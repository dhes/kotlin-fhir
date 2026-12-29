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

import dev.ohs.fhir.model.r5.ChargeItem
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object ChargeItemElements :
  TypeElements(
    "ChargeItem",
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
      "definitionUri",
      "definitionCanonical",
      "status",
      "partOf",
      "code",
      "subject",
      "encounter",
      "occurrence",
      "performer",
      "performingOrganization",
      "requestingOrganization",
      "costCenter",
      "quantity",
      "bodysite",
      "unitPriceComponent",
      "totalPriceComponent",
      "overrideReason",
      "enterer",
      "enteredDate",
      "reason",
      "service",
      "product",
      "account",
      "note",
      "supportingInformation",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ChargeItem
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
      "definitionUri" -> value.definitionUri
      "definitionCanonical" -> value.definitionCanonical
      "status" -> value.status
      "partOf" -> value.partOf
      "code" -> value.code
      "subject" -> value.subject
      "encounter" -> value.encounter
      "occurrence" -> value.occurrence
      "performer" -> value.performer
      "performingOrganization" -> value.performingOrganization
      "requestingOrganization" -> value.requestingOrganization
      "costCenter" -> value.costCenter
      "quantity" -> value.quantity
      "bodysite" -> value.bodysite
      "unitPriceComponent" -> value.unitPriceComponent
      "totalPriceComponent" -> value.totalPriceComponent
      "overrideReason" -> value.overrideReason
      "enterer" -> value.enterer
      "enteredDate" -> value.enteredDate
      "reason" -> value.reason
      "service" -> value.service
      "product" -> value.product
      "account" -> value.account
      "note" -> value.note
      "supportingInformation" -> value.supportingInformation
      else -> null
    }
  }
}

internal object ChargeItemPerformerElements :
  TypeElements(
    "ChargeItem.performer",
    listOf("id", "extension", "modifierExtension", "function", "actor"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ChargeItem.Performer
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "function" -> value.function
      "actor" -> value.actor
      else -> null
    }
  }
}
