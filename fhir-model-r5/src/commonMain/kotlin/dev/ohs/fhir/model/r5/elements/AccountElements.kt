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

import dev.ohs.fhir.model.r5.Account
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object AccountElements :
  TypeElements(
    "Account",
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
      "billingStatus",
      "type",
      "name",
      "subject",
      "servicePeriod",
      "coverage",
      "owner",
      "description",
      "guarantor",
      "diagnosis",
      "procedure",
      "relatedAccount",
      "currency",
      "balance",
      "calculatedAt",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Account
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
      "billingStatus" -> value.billingStatus
      "type" -> value.type
      "name" -> value.name
      "subject" -> value.subject
      "servicePeriod" -> value.servicePeriod
      "coverage" -> value.coverage
      "owner" -> value.owner
      "description" -> value.description
      "guarantor" -> value.guarantor
      "diagnosis" -> value.diagnosis
      "procedure" -> value.procedure
      "relatedAccount" -> value.relatedAccount
      "currency" -> value.currency
      "balance" -> value.balance
      "calculatedAt" -> value.calculatedAt
      else -> null
    }
  }
}

internal object AccountCoverageElements :
  TypeElements(
    "Account.coverage",
    listOf("id", "extension", "modifierExtension", "coverage", "priority"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Account.Coverage
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "coverage" -> value.coverage
      "priority" -> value.priority
      else -> null
    }
  }
}

internal object AccountGuarantorElements :
  TypeElements(
    "Account.guarantor",
    listOf("id", "extension", "modifierExtension", "party", "onHold", "period"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Account.Guarantor
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "party" -> value.party
      "onHold" -> value.onHold
      "period" -> value.period
      else -> null
    }
  }
}

internal object AccountDiagnosisElements :
  TypeElements(
    "Account.diagnosis",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "sequence",
      "condition",
      "dateOfDiagnosis",
      "type",
      "onAdmission",
      "packageCode",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Account.Diagnosis
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "sequence" -> value.sequence
      "condition" -> value.condition
      "dateOfDiagnosis" -> value.dateOfDiagnosis
      "type" -> value.type
      "onAdmission" -> value.onAdmission
      "packageCode" -> value.packageCode
      else -> null
    }
  }
}

internal object AccountProcedureElements :
  TypeElements(
    "Account.procedure",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "sequence",
      "code",
      "dateOfService",
      "type",
      "packageCode",
      "device",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Account.Procedure
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "sequence" -> value.sequence
      "code" -> value.code
      "dateOfService" -> value.dateOfService
      "type" -> value.type
      "packageCode" -> value.packageCode
      "device" -> value.device
      else -> null
    }
  }
}

internal object AccountRelatedAccountElements :
  TypeElements(
    "Account.relatedAccount",
    listOf("id", "extension", "modifierExtension", "relationship", "account"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Account.RelatedAccount
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "relationship" -> value.relationship
      "account" -> value.account
      else -> null
    }
  }
}

internal object AccountBalanceElements :
  TypeElements(
    "Account.balance",
    listOf("id", "extension", "modifierExtension", "aggregate", "term", "estimate", "amount"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Account.Balance
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "aggregate" -> value.aggregate
      "term" -> value.term
      "estimate" -> value.estimate
      "amount" -> value.amount
      else -> null
    }
  }
}
