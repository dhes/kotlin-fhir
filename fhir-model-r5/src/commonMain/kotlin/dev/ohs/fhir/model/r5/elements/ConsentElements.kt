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

import dev.ohs.fhir.model.r5.Consent
import dev.ohs.fhir.model.r5.TypeElements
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
      "category",
      "subject",
      "date",
      "period",
      "grantor",
      "grantee",
      "manager",
      "controller",
      "sourceAttachment",
      "sourceReference",
      "regulatoryBasis",
      "policyBasis",
      "policyText",
      "verification",
      "decision",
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
      "category" -> value.category
      "subject" -> value.subject
      "date" -> value.date
      "period" -> value.period
      "grantor" -> value.grantor
      "grantee" -> value.grantee
      "manager" -> value.manager
      "controller" -> value.controller
      "sourceAttachment" -> value.sourceAttachment
      "sourceReference" -> value.sourceReference
      "regulatoryBasis" -> value.regulatoryBasis
      "policyBasis" -> value.policyBasis
      "policyText" -> value.policyText
      "verification" -> value.verification
      "decision" -> value.decision
      "provision" -> value.provision
      else -> null
    }
  }
}

internal object ConsentPolicyBasisElements :
  TypeElements(
    "Consent.policyBasis",
    listOf("id", "extension", "modifierExtension", "reference", "url"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Consent.PolicyBasis
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "reference" -> value.reference
      "url" -> value.url
      else -> null
    }
  }
}

internal object ConsentVerificationElements :
  TypeElements(
    "Consent.verification",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "verified",
      "verificationType",
      "verifiedBy",
      "verifiedWith",
      "verificationDate",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Consent.Verification
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "verified" -> value.verified
      "verificationType" -> value.verificationType
      "verifiedBy" -> value.verifiedBy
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
      "period",
      "actor",
      "action",
      "securityLabel",
      "purpose",
      "documentType",
      "resourceType",
      "code",
      "dataPeriod",
      "data",
      "expression",
      "provision",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Consent.Provision
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "period" -> value.period
      "actor" -> value.actor
      "action" -> value.action
      "securityLabel" -> value.securityLabel
      "purpose" -> value.purpose
      "documentType" -> value.documentType
      "resourceType" -> value.resourceType
      "code" -> value.code
      "dataPeriod" -> value.dataPeriod
      "data" -> value.`data`
      "expression" -> value.expression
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
