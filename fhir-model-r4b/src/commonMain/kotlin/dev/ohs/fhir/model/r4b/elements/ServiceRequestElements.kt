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

import dev.ohs.fhir.model.r4b.ServiceRequest
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object ServiceRequestElements :
  TypeElements(
    "ServiceRequest",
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
      "instantiatesCanonical",
      "instantiatesUri",
      "basedOn",
      "replaces",
      "requisition",
      "status",
      "intent",
      "category",
      "priority",
      "doNotPerform",
      "code",
      "orderDetail",
      "quantity",
      "subject",
      "encounter",
      "occurrence",
      "asNeeded",
      "authoredOn",
      "requester",
      "performerType",
      "performer",
      "locationCode",
      "locationReference",
      "reasonCode",
      "reasonReference",
      "insurance",
      "supportingInfo",
      "specimen",
      "bodySite",
      "note",
      "patientInstruction",
      "relevantHistory",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ServiceRequest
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
      "instantiatesCanonical" -> value.instantiatesCanonical
      "instantiatesUri" -> value.instantiatesUri
      "basedOn" -> value.basedOn
      "replaces" -> value.replaces
      "requisition" -> value.requisition
      "status" -> value.status
      "intent" -> value.intent
      "category" -> value.category
      "priority" -> value.priority
      "doNotPerform" -> value.doNotPerform
      "code" -> value.code
      "orderDetail" -> value.orderDetail
      "quantity" -> value.quantity
      "subject" -> value.subject
      "encounter" -> value.encounter
      "occurrence" -> value.occurrence
      "asNeeded" -> value.asNeeded
      "authoredOn" -> value.authoredOn
      "requester" -> value.requester
      "performerType" -> value.performerType
      "performer" -> value.performer
      "locationCode" -> value.locationCode
      "locationReference" -> value.locationReference
      "reasonCode" -> value.reasonCode
      "reasonReference" -> value.reasonReference
      "insurance" -> value.insurance
      "supportingInfo" -> value.supportingInfo
      "specimen" -> value.specimen
      "bodySite" -> value.bodySite
      "note" -> value.note
      "patientInstruction" -> value.patientInstruction
      "relevantHistory" -> value.relevantHistory
      else -> null
    }
  }
}
