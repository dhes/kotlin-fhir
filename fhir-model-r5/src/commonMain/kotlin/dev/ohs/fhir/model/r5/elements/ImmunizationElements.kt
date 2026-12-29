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

import dev.ohs.fhir.model.r5.Immunization
import dev.ohs.fhir.model.r5.TypeElements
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
      "basedOn",
      "status",
      "statusReason",
      "vaccineCode",
      "administeredProduct",
      "manufacturer",
      "lotNumber",
      "expirationDate",
      "patient",
      "encounter",
      "supportingInformation",
      "occurrence",
      "primarySource",
      "informationSource",
      "location",
      "site",
      "route",
      "doseQuantity",
      "performer",
      "note",
      "reason",
      "isSubpotent",
      "subpotentReason",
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
      "basedOn" -> value.basedOn
      "status" -> value.status
      "statusReason" -> value.statusReason
      "vaccineCode" -> value.vaccineCode
      "administeredProduct" -> value.administeredProduct
      "manufacturer" -> value.manufacturer
      "lotNumber" -> value.lotNumber
      "expirationDate" -> value.expirationDate
      "patient" -> value.patient
      "encounter" -> value.encounter
      "supportingInformation" -> value.supportingInformation
      "occurrence" -> value.occurrence
      "primarySource" -> value.primarySource
      "informationSource" -> value.informationSource
      "location" -> value.location
      "site" -> value.site
      "route" -> value.route
      "doseQuantity" -> value.doseQuantity
      "performer" -> value.performer
      "note" -> value.note
      "reason" -> value.reason
      "isSubpotent" -> value.isSubpotent
      "subpotentReason" -> value.subpotentReason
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

internal object ImmunizationProgramEligibilityElements :
  TypeElements(
    "Immunization.programEligibility",
    listOf("id", "extension", "modifierExtension", "program", "programStatus"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Immunization.ProgramEligibility
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "program" -> value.program
      "programStatus" -> value.programStatus
      else -> null
    }
  }
}

internal object ImmunizationReactionElements :
  TypeElements(
    "Immunization.reaction",
    listOf("id", "extension", "modifierExtension", "date", "manifestation", "reported"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Immunization.Reaction
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "date" -> value.date
      "manifestation" -> value.manifestation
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
