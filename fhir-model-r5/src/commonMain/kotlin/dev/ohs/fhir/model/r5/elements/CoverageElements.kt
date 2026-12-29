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

import dev.ohs.fhir.model.r5.Coverage
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object CoverageElements :
  TypeElements(
    "Coverage",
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
      "kind",
      "paymentBy",
      "type",
      "policyHolder",
      "subscriber",
      "subscriberId",
      "beneficiary",
      "dependent",
      "relationship",
      "period",
      "insurer",
      "class",
      "order",
      "network",
      "costToBeneficiary",
      "subrogation",
      "contract",
      "insurancePlan",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Coverage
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
      "kind" -> value.kind
      "paymentBy" -> value.paymentBy
      "type" -> value.type
      "policyHolder" -> value.policyHolder
      "subscriber" -> value.subscriber
      "subscriberId" -> value.subscriberId
      "beneficiary" -> value.beneficiary
      "dependent" -> value.dependent
      "relationship" -> value.relationship
      "period" -> value.period
      "insurer" -> value.insurer
      "class" -> value.`class`
      "order" -> value.order
      "network" -> value.network
      "costToBeneficiary" -> value.costToBeneficiary
      "subrogation" -> value.subrogation
      "contract" -> value.contract
      "insurancePlan" -> value.insurancePlan
      else -> null
    }
  }
}

internal object CoveragePaymentByElements :
  TypeElements(
    "Coverage.paymentBy",
    listOf("id", "extension", "modifierExtension", "party", "responsibility"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Coverage.PaymentBy
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "party" -> value.party
      "responsibility" -> value.responsibility
      else -> null
    }
  }
}

internal object CoverageClassElements :
  TypeElements(
    "Coverage.class",
    listOf("id", "extension", "modifierExtension", "type", "value", "name"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Coverage.Class
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "value" -> value.`value`
      "name" -> value.name
      else -> null
    }
  }
}

internal object CoverageCostToBeneficiaryElements :
  TypeElements(
    "Coverage.costToBeneficiary",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "type",
      "category",
      "network",
      "unit",
      "term",
      "value",
      "exception",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Coverage.CostToBeneficiary
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "category" -> value.category
      "network" -> value.network
      "unit" -> value.unit
      "term" -> value.term
      "value" -> value.`value`
      "exception" -> value.exception
      else -> null
    }
  }
}

internal object CoverageCostToBeneficiaryExceptionElements :
  TypeElements(
    "Coverage.costToBeneficiary.exception",
    listOf("id", "extension", "modifierExtension", "type", "period"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Coverage.CostToBeneficiary.Exception
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "period" -> value.period
      else -> null
    }
  }
}
