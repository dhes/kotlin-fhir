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

import dev.ohs.fhir.model.r5.CoverageEligibilityResponse
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object CoverageEligibilityResponseElements :
  TypeElements(
    "CoverageEligibilityResponse",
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
      "purpose",
      "patient",
      "event",
      "serviced",
      "created",
      "requestor",
      "request",
      "outcome",
      "disposition",
      "insurer",
      "insurance",
      "preAuthRef",
      "form",
      "error",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CoverageEligibilityResponse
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
      "purpose" -> value.purpose
      "patient" -> value.patient
      "event" -> value.event
      "serviced" -> value.serviced
      "created" -> value.created
      "requestor" -> value.requestor
      "request" -> value.request
      "outcome" -> value.outcome
      "disposition" -> value.disposition
      "insurer" -> value.insurer
      "insurance" -> value.insurance
      "preAuthRef" -> value.preAuthRef
      "form" -> value.form
      "error" -> value.error
      else -> null
    }
  }
}

internal object CoverageEligibilityResponseEventElements :
  TypeElements(
    "CoverageEligibilityResponse.event",
    listOf("id", "extension", "modifierExtension", "type", "when"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CoverageEligibilityResponse.Event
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

internal object CoverageEligibilityResponseInsuranceElements :
  TypeElements(
    "CoverageEligibilityResponse.insurance",
    listOf("id", "extension", "modifierExtension", "coverage", "inforce", "benefitPeriod", "item"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CoverageEligibilityResponse.Insurance
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "coverage" -> value.coverage
      "inforce" -> value.inforce
      "benefitPeriod" -> value.benefitPeriod
      "item" -> value.item
      else -> null
    }
  }
}

internal object CoverageEligibilityResponseInsuranceItemElements :
  TypeElements(
    "CoverageEligibilityResponse.insurance.item",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "category",
      "productOrService",
      "modifier",
      "provider",
      "excluded",
      "name",
      "description",
      "network",
      "unit",
      "term",
      "benefit",
      "authorizationRequired",
      "authorizationSupporting",
      "authorizationUrl",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CoverageEligibilityResponse.Insurance.Item
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "category" -> value.category
      "productOrService" -> value.productOrService
      "modifier" -> value.modifier
      "provider" -> value.provider
      "excluded" -> value.excluded
      "name" -> value.name
      "description" -> value.description
      "network" -> value.network
      "unit" -> value.unit
      "term" -> value.term
      "benefit" -> value.benefit
      "authorizationRequired" -> value.authorizationRequired
      "authorizationSupporting" -> value.authorizationSupporting
      "authorizationUrl" -> value.authorizationUrl
      else -> null
    }
  }
}

internal object CoverageEligibilityResponseInsuranceItemBenefitElements :
  TypeElements(
    "CoverageEligibilityResponse.insurance.item.benefit",
    listOf("id", "extension", "modifierExtension", "type", "allowed", "used"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CoverageEligibilityResponse.Insurance.Item.Benefit
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "allowed" -> value.allowed
      "used" -> value.used
      else -> null
    }
  }
}

internal object CoverageEligibilityResponseErrorElements :
  TypeElements(
    "CoverageEligibilityResponse.error",
    listOf("id", "extension", "modifierExtension", "code", "expression"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CoverageEligibilityResponse.Error
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "expression" -> value.expression
      else -> null
    }
  }
}
