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

import dev.ohs.fhir.model.r5.ServiceRequest
import dev.ohs.fhir.model.r5.TypeElements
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
      "focus",
      "encounter",
      "occurrence",
      "asNeeded",
      "authoredOn",
      "requester",
      "performerType",
      "performer",
      "location",
      "reason",
      "insurance",
      "supportingInfo",
      "specimen",
      "bodySite",
      "bodyStructure",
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
      "focus" -> value.focus
      "encounter" -> value.encounter
      "occurrence" -> value.occurrence
      "asNeeded" -> value.asNeeded
      "authoredOn" -> value.authoredOn
      "requester" -> value.requester
      "performerType" -> value.performerType
      "performer" -> value.performer
      "location" -> value.location
      "reason" -> value.reason
      "insurance" -> value.insurance
      "supportingInfo" -> value.supportingInfo
      "specimen" -> value.specimen
      "bodySite" -> value.bodySite
      "bodyStructure" -> value.bodyStructure
      "note" -> value.note
      "patientInstruction" -> value.patientInstruction
      "relevantHistory" -> value.relevantHistory
      else -> null
    }
  }
}

internal object ServiceRequestOrderDetailElements :
  TypeElements(
    "ServiceRequest.orderDetail",
    listOf("id", "extension", "modifierExtension", "parameterFocus", "parameter"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ServiceRequest.OrderDetail
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "parameterFocus" -> value.parameterFocus
      "parameter" -> value.parameter
      else -> null
    }
  }
}

internal object ServiceRequestOrderDetailParameterElements :
  TypeElements(
    "ServiceRequest.orderDetail.parameter",
    listOf("id", "extension", "modifierExtension", "code", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ServiceRequest.OrderDetail.Parameter
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "value" -> value.`value`
      else -> null
    }
  }
}

internal object ServiceRequestPatientInstructionElements :
  TypeElements(
    "ServiceRequest.patientInstruction",
    listOf("id", "extension", "modifierExtension", "instruction"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ServiceRequest.PatientInstruction
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "instruction" -> value.instruction
      else -> null
    }
  }
}
