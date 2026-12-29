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

import dev.ohs.fhir.model.r5.RegulatedAuthorization
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object RegulatedAuthorizationElements :
  TypeElements(
    "RegulatedAuthorization",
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
      "type",
      "description",
      "region",
      "status",
      "statusDate",
      "validityPeriod",
      "indication",
      "intendedUse",
      "basis",
      "holder",
      "regulator",
      "attachedDocument",
      "case",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as RegulatedAuthorization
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
      "type" -> value.type
      "description" -> value.description
      "region" -> value.region
      "status" -> value.status
      "statusDate" -> value.statusDate
      "validityPeriod" -> value.validityPeriod
      "indication" -> value.indication
      "intendedUse" -> value.intendedUse
      "basis" -> value.basis
      "holder" -> value.holder
      "regulator" -> value.regulator
      "attachedDocument" -> value.attachedDocument
      "case" -> value.case
      else -> null
    }
  }
}

internal object RegulatedAuthorizationCaseElements :
  TypeElements(
    "RegulatedAuthorization.case",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "identifier",
      "type",
      "status",
      "date",
      "application",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as RegulatedAuthorization.Case
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "identifier" -> value.identifier
      "type" -> value.type
      "status" -> value.status
      "date" -> value.date
      "application" -> value.application
      else -> null
    }
  }
}
