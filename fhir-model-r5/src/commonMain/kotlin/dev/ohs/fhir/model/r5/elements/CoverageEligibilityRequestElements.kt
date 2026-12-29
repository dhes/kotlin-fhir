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

import dev.ohs.fhir.model.r5.CoverageEligibilityRequest
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object CoverageEligibilityRequestElements :
  TypeElements(
    "CoverageEligibilityRequest",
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
      "priority",
      "purpose",
      "patient",
      "event",
      "serviced",
      "created",
      "enterer",
      "provider",
      "insurer",
      "facility",
      "supportingInfo",
      "insurance",
      "item",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CoverageEligibilityRequest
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
      "priority" -> value.priority
      "purpose" -> value.purpose
      "patient" -> value.patient
      "event" -> value.event
      "serviced" -> value.serviced
      "created" -> value.created
      "enterer" -> value.enterer
      "provider" -> value.provider
      "insurer" -> value.insurer
      "facility" -> value.facility
      "supportingInfo" -> value.supportingInfo
      "insurance" -> value.insurance
      "item" -> value.item
      else -> null
    }
  }
}

internal object CoverageEligibilityRequestEventElements :
  TypeElements(
    "CoverageEligibilityRequest.event",
    listOf("id", "extension", "modifierExtension", "type", "when"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CoverageEligibilityRequest.Event
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "when" -> value.`when`
      else -> null
    }
  }
}

internal object CoverageEligibilityRequestSupportingInfoElements :
  TypeElements(
    "CoverageEligibilityRequest.supportingInfo",
    listOf("id", "extension", "modifierExtension", "sequence", "information", "appliesToAll"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CoverageEligibilityRequest.SupportingInfo
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "sequence" -> value.sequence
      "information" -> value.information
      "appliesToAll" -> value.appliesToAll
      else -> null
    }
  }
}

internal object CoverageEligibilityRequestInsuranceElements :
  TypeElements(
    "CoverageEligibilityRequest.insurance",
    listOf("id", "extension", "modifierExtension", "focal", "coverage", "businessArrangement"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CoverageEligibilityRequest.Insurance
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "focal" -> value.focal
      "coverage" -> value.coverage
      "businessArrangement" -> value.businessArrangement
      else -> null
    }
  }
}

internal object CoverageEligibilityRequestItemElements :
  TypeElements(
    "CoverageEligibilityRequest.item",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "supportingInfoSequence",
      "category",
      "productOrService",
      "modifier",
      "provider",
      "quantity",
      "unitPrice",
      "facility",
      "diagnosis",
      "detail",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CoverageEligibilityRequest.Item
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "supportingInfoSequence" -> value.supportingInfoSequence
      "category" -> value.category
      "productOrService" -> value.productOrService
      "modifier" -> value.modifier
      "provider" -> value.provider
      "quantity" -> value.quantity
      "unitPrice" -> value.unitPrice
      "facility" -> value.facility
      "diagnosis" -> value.diagnosis
      "detail" -> value.detail
      else -> null
    }
  }
}

internal object CoverageEligibilityRequestItemDiagnosisElements :
  TypeElements(
    "CoverageEligibilityRequest.item.diagnosis",
    listOf("id", "extension", "modifierExtension", "diagnosis"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CoverageEligibilityRequest.Item.Diagnosis
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "diagnosis" -> value.diagnosis
      else -> null
    }
  }
}
