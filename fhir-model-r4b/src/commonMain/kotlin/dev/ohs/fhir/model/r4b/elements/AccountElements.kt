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

import dev.ohs.fhir.model.r4b.Account
import dev.ohs.fhir.model.r4b.TypeElements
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
      "type",
      "name",
      "subject",
      "servicePeriod",
      "coverage",
      "owner",
      "description",
      "guarantor",
      "partOf",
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
      "type" -> value.type
      "name" -> value.name
      "subject" -> value.subject
      "servicePeriod" -> value.servicePeriod
      "coverage" -> value.coverage
      "owner" -> value.owner
      "description" -> value.description
      "guarantor" -> value.guarantor
      "partOf" -> value.partOf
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
