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

import dev.ohs.fhir.model.r4b.Claim
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object ClaimElements :
  TypeElements(
    "Claim",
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
      "subType",
      "use",
      "patient",
      "billablePeriod",
      "created",
      "enterer",
      "insurer",
      "provider",
      "priority",
      "fundsReserve",
      "related",
      "prescription",
      "originalPrescription",
      "payee",
      "referral",
      "facility",
      "careTeam",
      "supportingInfo",
      "diagnosis",
      "procedure",
      "insurance",
      "accident",
      "item",
      "total",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Claim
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
      "subType" -> value.subType
      "use" -> value.use
      "patient" -> value.patient
      "billablePeriod" -> value.billablePeriod
      "created" -> value.created
      "enterer" -> value.enterer
      "insurer" -> value.insurer
      "provider" -> value.provider
      "priority" -> value.priority
      "fundsReserve" -> value.fundsReserve
      "related" -> value.related
      "prescription" -> value.prescription
      "originalPrescription" -> value.originalPrescription
      "payee" -> value.payee
      "referral" -> value.referral
      "facility" -> value.facility
      "careTeam" -> value.careTeam
      "supportingInfo" -> value.supportingInfo
      "diagnosis" -> value.diagnosis
      "procedure" -> value.procedure
      "insurance" -> value.insurance
      "accident" -> value.accident
      "item" -> value.item
      "total" -> value.total
      else -> null
    }
  }
}

internal object ClaimRelatedElements :
  TypeElements(
    "Claim.related",
    listOf("id", "extension", "modifierExtension", "claim", "relationship", "reference"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Claim.Related
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "claim" -> value.claim
      "relationship" -> value.relationship
      "reference" -> value.reference
      else -> null
    }
  }
}

internal object ClaimPayeeElements :
  TypeElements("Claim.payee", listOf("id", "extension", "modifierExtension", "type", "party")) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Claim.Payee
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "party" -> value.party
      else -> null
    }
  }
}

internal object ClaimCareTeamElements :
  TypeElements(
    "Claim.careTeam",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "sequence",
      "provider",
      "responsible",
      "role",
      "qualification",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Claim.CareTeam
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "sequence" -> value.sequence
      "provider" -> value.provider
      "responsible" -> value.responsible
      "role" -> value.role
      "qualification" -> value.qualification
      else -> null
    }
  }
}

internal object ClaimSupportingInfoElements :
  TypeElements(
    "Claim.supportingInfo",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "sequence",
      "category",
      "code",
      "timing",
      "value",
      "reason",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Claim.SupportingInfo
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "sequence" -> value.sequence
      "category" -> value.category
      "code" -> value.code
      "timing" -> value.timing
      "value" -> value.`value`
      "reason" -> value.reason
      else -> null
    }
  }
}

internal object ClaimDiagnosisElements :
  TypeElements(
    "Claim.diagnosis",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "sequence",
      "diagnosis",
      "type",
      "onAdmission",
      "packageCode",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Claim.Diagnosis
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "sequence" -> value.sequence
      "diagnosis" -> value.diagnosis
      "type" -> value.type
      "onAdmission" -> value.onAdmission
      "packageCode" -> value.packageCode
      else -> null
    }
  }
}

internal object ClaimProcedureElements :
  TypeElements(
    "Claim.procedure",
    listOf("id", "extension", "modifierExtension", "sequence", "type", "date", "procedure", "udi"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Claim.Procedure
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "sequence" -> value.sequence
      "type" -> value.type
      "date" -> value.date
      "procedure" -> value.procedure
      "udi" -> value.udi
      else -> null
    }
  }
}

internal object ClaimInsuranceElements :
  TypeElements(
    "Claim.insurance",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "sequence",
      "focal",
      "identifier",
      "coverage",
      "businessArrangement",
      "preAuthRef",
      "claimResponse",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Claim.Insurance
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "sequence" -> value.sequence
      "focal" -> value.focal
      "identifier" -> value.identifier
      "coverage" -> value.coverage
      "businessArrangement" -> value.businessArrangement
      "preAuthRef" -> value.preAuthRef
      "claimResponse" -> value.claimResponse
      else -> null
    }
  }
}

internal object ClaimAccidentElements :
  TypeElements(
    "Claim.accident",
    listOf("id", "extension", "modifierExtension", "date", "type", "location"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Claim.Accident
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "date" -> value.date
      "type" -> value.type
      "location" -> value.location
      else -> null
    }
  }
}

internal object ClaimItemElements :
  TypeElements(
    "Claim.item",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "sequence",
      "careTeamSequence",
      "diagnosisSequence",
      "procedureSequence",
      "informationSequence",
      "revenue",
      "category",
      "productOrService",
      "modifier",
      "programCode",
      "serviced",
      "location",
      "quantity",
      "unitPrice",
      "factor",
      "net",
      "udi",
      "bodySite",
      "subSite",
      "encounter",
      "detail",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Claim.Item
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "sequence" -> value.sequence
      "careTeamSequence" -> value.careTeamSequence
      "diagnosisSequence" -> value.diagnosisSequence
      "procedureSequence" -> value.procedureSequence
      "informationSequence" -> value.informationSequence
      "revenue" -> value.revenue
      "category" -> value.category
      "productOrService" -> value.productOrService
      "modifier" -> value.modifier
      "programCode" -> value.programCode
      "serviced" -> value.serviced
      "location" -> value.location
      "quantity" -> value.quantity
      "unitPrice" -> value.unitPrice
      "factor" -> value.factor
      "net" -> value.net
      "udi" -> value.udi
      "bodySite" -> value.bodySite
      "subSite" -> value.subSite
      "encounter" -> value.encounter
      "detail" -> value.detail
      else -> null
    }
  }
}

internal object ClaimItemDetailElements :
  TypeElements(
    "Claim.item.detail",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "sequence",
      "revenue",
      "category",
      "productOrService",
      "modifier",
      "programCode",
      "quantity",
      "unitPrice",
      "factor",
      "net",
      "udi",
      "subDetail",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Claim.Item.Detail
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "sequence" -> value.sequence
      "revenue" -> value.revenue
      "category" -> value.category
      "productOrService" -> value.productOrService
      "modifier" -> value.modifier
      "programCode" -> value.programCode
      "quantity" -> value.quantity
      "unitPrice" -> value.unitPrice
      "factor" -> value.factor
      "net" -> value.net
      "udi" -> value.udi
      "subDetail" -> value.subDetail
      else -> null
    }
  }
}

internal object ClaimItemDetailSubDetailElements :
  TypeElements(
    "Claim.item.detail.subDetail",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "sequence",
      "revenue",
      "category",
      "productOrService",
      "modifier",
      "programCode",
      "quantity",
      "unitPrice",
      "factor",
      "net",
      "udi",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Claim.Item.Detail.SubDetail
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "sequence" -> value.sequence
      "revenue" -> value.revenue
      "category" -> value.category
      "productOrService" -> value.productOrService
      "modifier" -> value.modifier
      "programCode" -> value.programCode
      "quantity" -> value.quantity
      "unitPrice" -> value.unitPrice
      "factor" -> value.factor
      "net" -> value.net
      "udi" -> value.udi
      else -> null
    }
  }
}
