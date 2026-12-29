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

import dev.ohs.fhir.model.r4b.TypeElements
import dev.ohs.fhir.model.r4b.VerificationResult
import kotlin.Any
import kotlin.String

internal object VerificationResultElements :
  TypeElements(
    "VerificationResult",
    listOf(
      "id",
      "meta",
      "implicitRules",
      "language",
      "text",
      "contained",
      "extension",
      "modifierExtension",
      "target",
      "targetLocation",
      "need",
      "status",
      "statusDate",
      "validationType",
      "validationProcess",
      "frequency",
      "lastPerformed",
      "nextScheduled",
      "failureAction",
      "primarySource",
      "attestation",
      "validator",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as VerificationResult
    return when (name) {
      "id" -> value.id
      "meta" -> value.meta
      "implicitRules" -> value.implicitRules
      "language" -> value.language
      "text" -> value.text
      "contained" -> value.contained
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "target" -> value.target
      "targetLocation" -> value.targetLocation
      "need" -> value.need
      "status" -> value.status
      "statusDate" -> value.statusDate
      "validationType" -> value.validationType
      "validationProcess" -> value.validationProcess
      "frequency" -> value.frequency
      "lastPerformed" -> value.lastPerformed
      "nextScheduled" -> value.nextScheduled
      "failureAction" -> value.failureAction
      "primarySource" -> value.primarySource
      "attestation" -> value.attestation
      "validator" -> value.validator
      else -> null
    }
  }
}

internal object VerificationResultPrimarySourceElements :
  TypeElements(
    "VerificationResult.primarySource",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "who",
      "type",
      "communicationMethod",
      "validationStatus",
      "validationDate",
      "canPushUpdates",
      "pushTypeAvailable",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as VerificationResult.PrimarySource
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "who" -> value.who
      "type" -> value.type
      "communicationMethod" -> value.communicationMethod
      "validationStatus" -> value.validationStatus
      "validationDate" -> value.validationDate
      "canPushUpdates" -> value.canPushUpdates
      "pushTypeAvailable" -> value.pushTypeAvailable
      else -> null
    }
  }
}

internal object VerificationResultAttestationElements :
  TypeElements(
    "VerificationResult.attestation",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "who",
      "onBehalfOf",
      "communicationMethod",
      "date",
      "sourceIdentityCertificate",
      "proxyIdentityCertificate",
      "proxySignature",
      "sourceSignature",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as VerificationResult.Attestation
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "who" -> value.who
      "onBehalfOf" -> value.onBehalfOf
      "communicationMethod" -> value.communicationMethod
      "date" -> value.date
      "sourceIdentityCertificate" -> value.sourceIdentityCertificate
      "proxyIdentityCertificate" -> value.proxyIdentityCertificate
      "proxySignature" -> value.proxySignature
      "sourceSignature" -> value.sourceSignature
      else -> null
    }
  }
}

internal object VerificationResultValidatorElements :
  TypeElements(
    "VerificationResult.validator",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "organization",
      "identityCertificate",
      "attestationSignature",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as VerificationResult.Validator
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "organization" -> value.organization
      "identityCertificate" -> value.identityCertificate
      "attestationSignature" -> value.attestationSignature
      else -> null
    }
  }
}
