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

import dev.ohs.fhir.model.r4b.Consent
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object ConsentElements :
  TypeElements(
    "Consent",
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
      "scope",
      "category",
      "patient",
      "dateTime",
      "performer",
      "organization",
      "source",
      "policy",
      "policyRule",
      "verification",
      "provision",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Consent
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
      "scope" -> value.scope
      "category" -> value.category
      "patient" -> value.patient
      "dateTime" -> value.dateTime
      "performer" -> value.performer
      "organization" -> value.organization
      "source" -> value.source
      "policy" -> value.policy
      "policyRule" -> value.policyRule
      "verification" -> value.verification
      "provision" -> value.provision
      else -> null
    }
  }
}

internal object ConsentPolicyElements :
  TypeElements(
    "Consent.policy",
    listOf("id", "extension", "modifierExtension", "authority", "uri"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Consent.Policy
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "authority" -> value.authority
      "uri" -> value.uri
      else -> null
    }
  }
}

internal object ConsentVerificationElements :
  TypeElements(
    "Consent.verification",
    listOf("id", "extension", "modifierExtension", "verified", "verifiedWith", "verificationDate"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Consent.Verification
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "verified" -> value.verified
      "verifiedWith" -> value.verifiedWith
      "verificationDate" -> value.verificationDate
      else -> null
    }
  }
}

internal object ConsentProvisionElements :
  TypeElements(
    "Consent.provision",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "type",
      "period",
      "actor",
      "action",
      "securityLabel",
      "purpose",
      "class",
      "code",
      "dataPeriod",
      "data",
      "provision",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Consent.Provision
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "period" -> value.period
      "actor" -> value.actor
      "action" -> value.action
      "securityLabel" -> value.securityLabel
      "purpose" -> value.purpose
      "class" -> value.`class`
      "code" -> value.code
      "dataPeriod" -> value.dataPeriod
      "data" -> value.`data`
      "provision" -> value.provision
      else -> null
    }
  }
}

internal object ConsentProvisionActorElements :
  TypeElements(
    "Consent.provision.actor",
    listOf("id", "extension", "modifierExtension", "role", "reference"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Consent.Provision.Actor
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "role" -> value.role
      "reference" -> value.reference
      else -> null
    }
  }
}

internal object ConsentProvisionDataElements :
  TypeElements(
    "Consent.provision.data",
    listOf("id", "extension", "modifierExtension", "meaning", "reference"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Consent.Provision.Data
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "meaning" -> value.meaning
      "reference" -> value.reference
      else -> null
    }
  }
}
