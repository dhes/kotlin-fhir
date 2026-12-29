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

import dev.ohs.fhir.model.r4b.Immunization
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object ImmunizationElements :
  TypeElements(
    "Immunization",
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
      "statusReason",
      "vaccineCode",
      "patient",
      "encounter",
      "occurrence",
      "recorded",
      "primarySource",
      "reportOrigin",
      "location",
      "manufacturer",
      "lotNumber",
      "expirationDate",
      "site",
      "route",
      "doseQuantity",
      "performer",
      "note",
      "reasonCode",
      "reasonReference",
      "isSubpotent",
      "subpotentReason",
      "education",
      "programEligibility",
      "fundingSource",
      "reaction",
      "protocolApplied",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Immunization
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
      "statusReason" -> value.statusReason
      "vaccineCode" -> value.vaccineCode
      "patient" -> value.patient
      "encounter" -> value.encounter
      "occurrence" -> value.occurrence
      "recorded" -> value.recorded
      "primarySource" -> value.primarySource
      "reportOrigin" -> value.reportOrigin
      "location" -> value.location
      "manufacturer" -> value.manufacturer
      "lotNumber" -> value.lotNumber
      "expirationDate" -> value.expirationDate
      "site" -> value.site
      "route" -> value.route
      "doseQuantity" -> value.doseQuantity
      "performer" -> value.performer
      "note" -> value.note
      "reasonCode" -> value.reasonCode
      "reasonReference" -> value.reasonReference
      "isSubpotent" -> value.isSubpotent
      "subpotentReason" -> value.subpotentReason
      "education" -> value.education
      "programEligibility" -> value.programEligibility
      "fundingSource" -> value.fundingSource
      "reaction" -> value.reaction
      "protocolApplied" -> value.protocolApplied
      else -> null
    }
  }
}

internal object ImmunizationPerformerElements :
  TypeElements(
    "Immunization.performer",
    listOf("id", "extension", "modifierExtension", "function", "actor"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Immunization.Performer
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "function" -> value.function
      "actor" -> value.actor
      else -> null
    }
  }
}

internal object ImmunizationEducationElements :
  TypeElements(
    "Immunization.education",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "documentType",
      "reference",
      "publicationDate",
      "presentationDate",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Immunization.Education
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "documentType" -> value.documentType
      "reference" -> value.reference
      "publicationDate" -> value.publicationDate
      "presentationDate" -> value.presentationDate
      else -> null
    }
  }
}

internal object ImmunizationReactionElements :
  TypeElements(
    "Immunization.reaction",
    listOf("id", "extension", "modifierExtension", "date", "detail", "reported"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Immunization.Reaction
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "date" -> value.date
      "detail" -> value.detail
      "reported" -> value.reported
      else -> null
    }
  }
}

internal object ImmunizationProtocolAppliedElements :
  TypeElements(
    "Immunization.protocolApplied",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "series",
      "authority",
      "targetDisease",
      "doseNumber",
      "seriesDoses",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Immunization.ProtocolApplied
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "series" -> value.series
      "authority" -> value.authority
      "targetDisease" -> value.targetDisease
      "doseNumber" -> value.doseNumber
      "seriesDoses" -> value.seriesDoses
      else -> null
    }
  }
}
