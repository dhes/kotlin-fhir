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

import dev.ohs.fhir.model.r5.ExplanationOfBenefit
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object ExplanationOfBenefitElements :
  TypeElements(
    "ExplanationOfBenefit",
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
      "traceNumber",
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
      "fundsReserveRequested",
      "fundsReserve",
      "related",
      "prescription",
      "originalPrescription",
      "event",
      "payee",
      "referral",
      "encounter",
      "facility",
      "claim",
      "claimResponse",
      "outcome",
      "decision",
      "disposition",
      "preAuthRef",
      "preAuthRefPeriod",
      "diagnosisRelatedGroup",
      "careTeam",
      "supportingInfo",
      "diagnosis",
      "procedure",
      "precedence",
      "insurance",
      "accident",
      "patientPaid",
      "item",
      "addItem",
      "adjudication",
      "total",
      "payment",
      "formCode",
      "form",
      "processNote",
      "benefitPeriod",
      "benefitBalance",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ExplanationOfBenefit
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
      "traceNumber" -> value.traceNumber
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
      "fundsReserveRequested" -> value.fundsReserveRequested
      "fundsReserve" -> value.fundsReserve
      "related" -> value.related
      "prescription" -> value.prescription
      "originalPrescription" -> value.originalPrescription
      "event" -> value.event
      "payee" -> value.payee
      "referral" -> value.referral
      "encounter" -> value.encounter
      "facility" -> value.facility
      "claim" -> value.claim
      "claimResponse" -> value.claimResponse
      "outcome" -> value.outcome
      "decision" -> value.decision
      "disposition" -> value.disposition
      "preAuthRef" -> value.preAuthRef
      "preAuthRefPeriod" -> value.preAuthRefPeriod
      "diagnosisRelatedGroup" -> value.diagnosisRelatedGroup
      "careTeam" -> value.careTeam
      "supportingInfo" -> value.supportingInfo
      "diagnosis" -> value.diagnosis
      "procedure" -> value.procedure
      "precedence" -> value.precedence
      "insurance" -> value.insurance
      "accident" -> value.accident
      "patientPaid" -> value.patientPaid
      "item" -> value.item
      "addItem" -> value.addItem
      "adjudication" -> value.adjudication
      "total" -> value.total
      "payment" -> value.payment
      "formCode" -> value.formCode
      "form" -> value.form
      "processNote" -> value.processNote
      "benefitPeriod" -> value.benefitPeriod
      "benefitBalance" -> value.benefitBalance
      else -> null
    }
  }
}

internal object ExplanationOfBenefitRelatedElements :
  TypeElements(
    "ExplanationOfBenefit.related",
    listOf("id", "extension", "modifierExtension", "claim", "relationship", "reference"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ExplanationOfBenefit.Related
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

internal object ExplanationOfBenefitEventElements :
  TypeElements(
    "ExplanationOfBenefit.event",
    listOf("id", "extension", "modifierExtension", "type", "when"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ExplanationOfBenefit.Event
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "when" -> value.`when`
      else -> null
    }
  }
}

internal object ExplanationOfBenefitPayeeElements :
  TypeElements(
    "ExplanationOfBenefit.payee",
    listOf("id", "extension", "modifierExtension", "type", "party"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ExplanationOfBenefit.Payee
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

internal object ExplanationOfBenefitCareTeamElements :
  TypeElements(
    "ExplanationOfBenefit.careTeam",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "sequence",
      "provider",
      "responsible",
      "role",
      "specialty",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ExplanationOfBenefit.CareTeam
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "sequence" -> value.sequence
      "provider" -> value.provider
      "responsible" -> value.responsible
      "role" -> value.role
      "specialty" -> value.specialty
      else -> null
    }
  }
}

internal object ExplanationOfBenefitSupportingInfoElements :
  TypeElements(
    "ExplanationOfBenefit.supportingInfo",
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
    value as ExplanationOfBenefit.SupportingInfo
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

internal object ExplanationOfBenefitDiagnosisElements :
  TypeElements(
    "ExplanationOfBenefit.diagnosis",
    listOf("id", "extension", "modifierExtension", "sequence", "diagnosis", "type", "onAdmission"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ExplanationOfBenefit.Diagnosis
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "sequence" -> value.sequence
      "diagnosis" -> value.diagnosis
      "type" -> value.type
      "onAdmission" -> value.onAdmission
      else -> null
    }
  }
}

internal object ExplanationOfBenefitProcedureElements :
  TypeElements(
    "ExplanationOfBenefit.procedure",
    listOf("id", "extension", "modifierExtension", "sequence", "type", "date", "procedure", "udi"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ExplanationOfBenefit.Procedure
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

internal object ExplanationOfBenefitInsuranceElements :
  TypeElements(
    "ExplanationOfBenefit.insurance",
    listOf("id", "extension", "modifierExtension", "focal", "coverage", "preAuthRef"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ExplanationOfBenefit.Insurance
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "focal" -> value.focal
      "coverage" -> value.coverage
      "preAuthRef" -> value.preAuthRef
      else -> null
    }
  }
}

internal object ExplanationOfBenefitAccidentElements :
  TypeElements(
    "ExplanationOfBenefit.accident",
    listOf("id", "extension", "modifierExtension", "date", "type", "location"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ExplanationOfBenefit.Accident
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

internal object ExplanationOfBenefitItemElements :
  TypeElements(
    "ExplanationOfBenefit.item",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "sequence",
      "careTeamSequence",
      "diagnosisSequence",
      "procedureSequence",
      "informationSequence",
      "traceNumber",
      "revenue",
      "category",
      "productOrService",
      "productOrServiceEnd",
      "request",
      "modifier",
      "programCode",
      "serviced",
      "location",
      "patientPaid",
      "quantity",
      "unitPrice",
      "factor",
      "tax",
      "net",
      "udi",
      "bodySite",
      "encounter",
      "noteNumber",
      "reviewOutcome",
      "adjudication",
      "detail",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ExplanationOfBenefit.Item
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "sequence" -> value.sequence
      "careTeamSequence" -> value.careTeamSequence
      "diagnosisSequence" -> value.diagnosisSequence
      "procedureSequence" -> value.procedureSequence
      "informationSequence" -> value.informationSequence
      "traceNumber" -> value.traceNumber
      "revenue" -> value.revenue
      "category" -> value.category
      "productOrService" -> value.productOrService
      "productOrServiceEnd" -> value.productOrServiceEnd
      "request" -> value.request
      "modifier" -> value.modifier
      "programCode" -> value.programCode
      "serviced" -> value.serviced
      "location" -> value.location
      "patientPaid" -> value.patientPaid
      "quantity" -> value.quantity
      "unitPrice" -> value.unitPrice
      "factor" -> value.factor
      "tax" -> value.tax
      "net" -> value.net
      "udi" -> value.udi
      "bodySite" -> value.bodySite
      "encounter" -> value.encounter
      "noteNumber" -> value.noteNumber
      "reviewOutcome" -> value.reviewOutcome
      "adjudication" -> value.adjudication
      "detail" -> value.detail
      else -> null
    }
  }
}

internal object ExplanationOfBenefitItemBodySiteElements :
  TypeElements(
    "ExplanationOfBenefit.item.bodySite",
    listOf("id", "extension", "modifierExtension", "site", "subSite"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ExplanationOfBenefit.Item.BodySite
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "site" -> value.site
      "subSite" -> value.subSite
      else -> null
    }
  }
}

internal object ExplanationOfBenefitItemReviewOutcomeElements :
  TypeElements(
    "ExplanationOfBenefit.item.reviewOutcome",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "decision",
      "reason",
      "preAuthRef",
      "preAuthPeriod",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ExplanationOfBenefit.Item.ReviewOutcome
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "decision" -> value.decision
      "reason" -> value.reason
      "preAuthRef" -> value.preAuthRef
      "preAuthPeriod" -> value.preAuthPeriod
      else -> null
    }
  }
}

internal object ExplanationOfBenefitItemAdjudicationElements :
  TypeElements(
    "ExplanationOfBenefit.item.adjudication",
    listOf("id", "extension", "modifierExtension", "category", "reason", "amount", "quantity"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ExplanationOfBenefit.Item.Adjudication
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "category" -> value.category
      "reason" -> value.reason
      "amount" -> value.amount
      "quantity" -> value.quantity
      else -> null
    }
  }
}

internal object ExplanationOfBenefitItemDetailElements :
  TypeElements(
    "ExplanationOfBenefit.item.detail",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "sequence",
      "traceNumber",
      "revenue",
      "category",
      "productOrService",
      "productOrServiceEnd",
      "modifier",
      "programCode",
      "patientPaid",
      "quantity",
      "unitPrice",
      "factor",
      "tax",
      "net",
      "udi",
      "noteNumber",
      "reviewOutcome",
      "adjudication",
      "subDetail",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ExplanationOfBenefit.Item.Detail
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "sequence" -> value.sequence
      "traceNumber" -> value.traceNumber
      "revenue" -> value.revenue
      "category" -> value.category
      "productOrService" -> value.productOrService
      "productOrServiceEnd" -> value.productOrServiceEnd
      "modifier" -> value.modifier
      "programCode" -> value.programCode
      "patientPaid" -> value.patientPaid
      "quantity" -> value.quantity
      "unitPrice" -> value.unitPrice
      "factor" -> value.factor
      "tax" -> value.tax
      "net" -> value.net
      "udi" -> value.udi
      "noteNumber" -> value.noteNumber
      "reviewOutcome" -> value.reviewOutcome
      "adjudication" -> value.adjudication
      "subDetail" -> value.subDetail
      else -> null
    }
  }
}

internal object ExplanationOfBenefitItemDetailSubDetailElements :
  TypeElements(
    "ExplanationOfBenefit.item.detail.subDetail",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "sequence",
      "traceNumber",
      "revenue",
      "category",
      "productOrService",
      "productOrServiceEnd",
      "modifier",
      "programCode",
      "patientPaid",
      "quantity",
      "unitPrice",
      "factor",
      "tax",
      "net",
      "udi",
      "noteNumber",
      "reviewOutcome",
      "adjudication",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ExplanationOfBenefit.Item.Detail.SubDetail
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "sequence" -> value.sequence
      "traceNumber" -> value.traceNumber
      "revenue" -> value.revenue
      "category" -> value.category
      "productOrService" -> value.productOrService
      "productOrServiceEnd" -> value.productOrServiceEnd
      "modifier" -> value.modifier
      "programCode" -> value.programCode
      "patientPaid" -> value.patientPaid
      "quantity" -> value.quantity
      "unitPrice" -> value.unitPrice
      "factor" -> value.factor
      "tax" -> value.tax
      "net" -> value.net
      "udi" -> value.udi
      "noteNumber" -> value.noteNumber
      "reviewOutcome" -> value.reviewOutcome
      "adjudication" -> value.adjudication
      else -> null
    }
  }
}

internal object ExplanationOfBenefitAddItemElements :
  TypeElements(
    "ExplanationOfBenefit.addItem",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "itemSequence",
      "detailSequence",
      "subDetailSequence",
      "traceNumber",
      "provider",
      "revenue",
      "productOrService",
      "productOrServiceEnd",
      "request",
      "modifier",
      "programCode",
      "serviced",
      "location",
      "patientPaid",
      "quantity",
      "unitPrice",
      "factor",
      "tax",
      "net",
      "bodySite",
      "noteNumber",
      "reviewOutcome",
      "adjudication",
      "detail",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ExplanationOfBenefit.AddItem
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "itemSequence" -> value.itemSequence
      "detailSequence" -> value.detailSequence
      "subDetailSequence" -> value.subDetailSequence
      "traceNumber" -> value.traceNumber
      "provider" -> value.provider
      "revenue" -> value.revenue
      "productOrService" -> value.productOrService
      "productOrServiceEnd" -> value.productOrServiceEnd
      "request" -> value.request
      "modifier" -> value.modifier
      "programCode" -> value.programCode
      "serviced" -> value.serviced
      "location" -> value.location
      "patientPaid" -> value.patientPaid
      "quantity" -> value.quantity
      "unitPrice" -> value.unitPrice
      "factor" -> value.factor
      "tax" -> value.tax
      "net" -> value.net
      "bodySite" -> value.bodySite
      "noteNumber" -> value.noteNumber
      "reviewOutcome" -> value.reviewOutcome
      "adjudication" -> value.adjudication
      "detail" -> value.detail
      else -> null
    }
  }
}

internal object ExplanationOfBenefitAddItemBodySiteElements :
  TypeElements(
    "ExplanationOfBenefit.addItem.bodySite",
    listOf("id", "extension", "modifierExtension", "site", "subSite"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ExplanationOfBenefit.AddItem.BodySite
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "site" -> value.site
      "subSite" -> value.subSite
      else -> null
    }
  }
}

internal object ExplanationOfBenefitAddItemDetailElements :
  TypeElements(
    "ExplanationOfBenefit.addItem.detail",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "traceNumber",
      "revenue",
      "productOrService",
      "productOrServiceEnd",
      "modifier",
      "patientPaid",
      "quantity",
      "unitPrice",
      "factor",
      "tax",
      "net",
      "noteNumber",
      "reviewOutcome",
      "adjudication",
      "subDetail",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ExplanationOfBenefit.AddItem.Detail
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "traceNumber" -> value.traceNumber
      "revenue" -> value.revenue
      "productOrService" -> value.productOrService
      "productOrServiceEnd" -> value.productOrServiceEnd
      "modifier" -> value.modifier
      "patientPaid" -> value.patientPaid
      "quantity" -> value.quantity
      "unitPrice" -> value.unitPrice
      "factor" -> value.factor
      "tax" -> value.tax
      "net" -> value.net
      "noteNumber" -> value.noteNumber
      "reviewOutcome" -> value.reviewOutcome
      "adjudication" -> value.adjudication
      "subDetail" -> value.subDetail
      else -> null
    }
  }
}

internal object ExplanationOfBenefitAddItemDetailSubDetailElements :
  TypeElements(
    "ExplanationOfBenefit.addItem.detail.subDetail",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "traceNumber",
      "revenue",
      "productOrService",
      "productOrServiceEnd",
      "modifier",
      "patientPaid",
      "quantity",
      "unitPrice",
      "factor",
      "tax",
      "net",
      "noteNumber",
      "reviewOutcome",
      "adjudication",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ExplanationOfBenefit.AddItem.Detail.SubDetail
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "traceNumber" -> value.traceNumber
      "revenue" -> value.revenue
      "productOrService" -> value.productOrService
      "productOrServiceEnd" -> value.productOrServiceEnd
      "modifier" -> value.modifier
      "patientPaid" -> value.patientPaid
      "quantity" -> value.quantity
      "unitPrice" -> value.unitPrice
      "factor" -> value.factor
      "tax" -> value.tax
      "net" -> value.net
      "noteNumber" -> value.noteNumber
      "reviewOutcome" -> value.reviewOutcome
      "adjudication" -> value.adjudication
      else -> null
    }
  }
}

internal object ExplanationOfBenefitTotalElements :
  TypeElements(
    "ExplanationOfBenefit.total",
    listOf("id", "extension", "modifierExtension", "category", "amount"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ExplanationOfBenefit.Total
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "category" -> value.category
      "amount" -> value.amount
      else -> null
    }
  }
}

internal object ExplanationOfBenefitPaymentElements :
  TypeElements(
    "ExplanationOfBenefit.payment",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "type",
      "adjustment",
      "adjustmentReason",
      "date",
      "amount",
      "identifier",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ExplanationOfBenefit.Payment
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "adjustment" -> value.adjustment
      "adjustmentReason" -> value.adjustmentReason
      "date" -> value.date
      "amount" -> value.amount
      "identifier" -> value.identifier
      else -> null
    }
  }
}

internal object ExplanationOfBenefitProcessNoteElements :
  TypeElements(
    "ExplanationOfBenefit.processNote",
    listOf("id", "extension", "modifierExtension", "number", "type", "text", "language"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ExplanationOfBenefit.ProcessNote
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "number" -> value.number
      "type" -> value.type
      "text" -> value.text
      "language" -> value.language
      else -> null
    }
  }
}

internal object ExplanationOfBenefitBenefitBalanceElements :
  TypeElements(
    "ExplanationOfBenefit.benefitBalance",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "category",
      "excluded",
      "name",
      "description",
      "network",
      "unit",
      "term",
      "financial",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ExplanationOfBenefit.BenefitBalance
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "category" -> value.category
      "excluded" -> value.excluded
      "name" -> value.name
      "description" -> value.description
      "network" -> value.network
      "unit" -> value.unit
      "term" -> value.term
      "financial" -> value.financial
      else -> null
    }
  }
}

internal object ExplanationOfBenefitBenefitBalanceFinancialElements :
  TypeElements(
    "ExplanationOfBenefit.benefitBalance.financial",
    listOf("id", "extension", "modifierExtension", "type", "allowed", "used"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ExplanationOfBenefit.BenefitBalance.Financial
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "allowed" -> value.allowed
      "used" -> value.used
      else -> null
    }
  }
}
