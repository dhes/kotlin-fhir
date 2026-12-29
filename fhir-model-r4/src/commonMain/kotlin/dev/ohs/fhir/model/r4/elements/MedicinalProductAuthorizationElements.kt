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

package dev.ohs.fhir.model.r4.elements

import dev.ohs.fhir.model.r4.MedicinalProductAuthorization
import dev.ohs.fhir.model.r4.TypeElements
import kotlin.Any
import kotlin.String

internal object MedicinalProductAuthorizationElements :
  TypeElements(
    "MedicinalProductAuthorization",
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
      "subject",
      "country",
      "jurisdiction",
      "status",
      "statusDate",
      "restoreDate",
      "validityPeriod",
      "dataExclusivityPeriod",
      "dateOfFirstAuthorization",
      "internationalBirthDate",
      "legalBasis",
      "jurisdictionalAuthorization",
      "holder",
      "regulator",
      "procedure",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicinalProductAuthorization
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
      "subject" -> value.subject
      "country" -> value.country
      "jurisdiction" -> value.jurisdiction
      "status" -> value.status
      "statusDate" -> value.statusDate
      "restoreDate" -> value.restoreDate
      "validityPeriod" -> value.validityPeriod
      "dataExclusivityPeriod" -> value.dataExclusivityPeriod
      "dateOfFirstAuthorization" -> value.dateOfFirstAuthorization
      "internationalBirthDate" -> value.internationalBirthDate
      "legalBasis" -> value.legalBasis
      "jurisdictionalAuthorization" -> value.jurisdictionalAuthorization
      "holder" -> value.holder
      "regulator" -> value.regulator
      "procedure" -> value.procedure
      else -> null
    }
  }
}

internal object MedicinalProductAuthorizationJurisdictionalAuthorizationElements :
  TypeElements(
    "MedicinalProductAuthorization.jurisdictionalAuthorization",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "identifier",
      "country",
      "jurisdiction",
      "legalStatusOfSupply",
      "validityPeriod",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicinalProductAuthorization.JurisdictionalAuthorization
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "identifier" -> value.identifier
      "country" -> value.country
      "jurisdiction" -> value.jurisdiction
      "legalStatusOfSupply" -> value.legalStatusOfSupply
      "validityPeriod" -> value.validityPeriod
      else -> null
    }
  }
}

internal object MedicinalProductAuthorizationProcedureElements :
  TypeElements(
    "MedicinalProductAuthorization.procedure",
    listOf("id", "extension", "modifierExtension", "identifier", "type", "date", "application"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicinalProductAuthorization.Procedure
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "identifier" -> value.identifier
      "type" -> value.type
      "date" -> value.date
      "application" -> value.application
      else -> null
    }
  }
}
