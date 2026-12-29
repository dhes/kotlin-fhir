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

import dev.ohs.fhir.model.r4b.Contract
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object ContractElements :
  TypeElements(
    "Contract",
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
      "url",
      "version",
      "status",
      "legalState",
      "instantiatesCanonical",
      "instantiatesUri",
      "contentDerivative",
      "issued",
      "applies",
      "expirationType",
      "subject",
      "authority",
      "domain",
      "site",
      "name",
      "title",
      "subtitle",
      "alias",
      "author",
      "scope",
      "topic",
      "type",
      "subType",
      "contentDefinition",
      "term",
      "supportingInfo",
      "relevantHistory",
      "signer",
      "friendly",
      "legal",
      "rule",
      "legallyBinding",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Contract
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
      "url" -> value.url
      "version" -> value.version
      "status" -> value.status
      "legalState" -> value.legalState
      "instantiatesCanonical" -> value.instantiatesCanonical
      "instantiatesUri" -> value.instantiatesUri
      "contentDerivative" -> value.contentDerivative
      "issued" -> value.issued
      "applies" -> value.applies
      "expirationType" -> value.expirationType
      "subject" -> value.subject
      "authority" -> value.authority
      "domain" -> value.domain
      "site" -> value.site
      "name" -> value.name
      "title" -> value.title
      "subtitle" -> value.subtitle
      "alias" -> value.alias
      "author" -> value.author
      "scope" -> value.scope
      "topic" -> value.topic
      "type" -> value.type
      "subType" -> value.subType
      "contentDefinition" -> value.contentDefinition
      "term" -> value.term
      "supportingInfo" -> value.supportingInfo
      "relevantHistory" -> value.relevantHistory
      "signer" -> value.signer
      "friendly" -> value.friendly
      "legal" -> value.legal
      "rule" -> value.rule
      "legallyBinding" -> value.legallyBinding
      else -> null
    }
  }
}

internal object ContractContentDefinitionElements :
  TypeElements(
    "Contract.contentDefinition",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "type",
      "subType",
      "publisher",
      "publicationDate",
      "publicationStatus",
      "copyright",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Contract.ContentDefinition
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "subType" -> value.subType
      "publisher" -> value.publisher
      "publicationDate" -> value.publicationDate
      "publicationStatus" -> value.publicationStatus
      "copyright" -> value.copyright
      else -> null
    }
  }
}

internal object ContractTermElements :
  TypeElements(
    "Contract.term",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "identifier",
      "issued",
      "applies",
      "topic",
      "type",
      "subType",
      "text",
      "securityLabel",
      "offer",
      "asset",
      "action",
      "group",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Contract.Term
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "identifier" -> value.identifier
      "issued" -> value.issued
      "applies" -> value.applies
      "topic" -> value.topic
      "type" -> value.type
      "subType" -> value.subType
      "text" -> value.text
      "securityLabel" -> value.securityLabel
      "offer" -> value.offer
      "asset" -> value.asset
      "action" -> value.action
      "group" -> value.group
      else -> null
    }
  }
}

internal object ContractTermSecurityLabelElements :
  TypeElements(
    "Contract.term.securityLabel",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "number",
      "classification",
      "category",
      "control",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Contract.Term.SecurityLabel
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "number" -> value.number
      "classification" -> value.classification
      "category" -> value.category
      "control" -> value.control
      else -> null
    }
  }
}

internal object ContractTermOfferElements :
  TypeElements(
    "Contract.term.offer",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "identifier",
      "party",
      "topic",
      "type",
      "decision",
      "decisionMode",
      "answer",
      "text",
      "linkId",
      "securityLabelNumber",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Contract.Term.Offer
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "identifier" -> value.identifier
      "party" -> value.party
      "topic" -> value.topic
      "type" -> value.type
      "decision" -> value.decision
      "decisionMode" -> value.decisionMode
      "answer" -> value.answer
      "text" -> value.text
      "linkId" -> value.linkId
      "securityLabelNumber" -> value.securityLabelNumber
      else -> null
    }
  }
}

internal object ContractTermOfferPartyElements :
  TypeElements(
    "Contract.term.offer.party",
    listOf("id", "extension", "modifierExtension", "reference", "role"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Contract.Term.Offer.Party
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "reference" -> value.reference
      "role" -> value.role
      else -> null
    }
  }
}

internal object ContractTermOfferAnswerElements :
  TypeElements(
    "Contract.term.offer.answer",
    listOf("id", "extension", "modifierExtension", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Contract.Term.Offer.Answer
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "value" -> value.`value`
      else -> null
    }
  }
}

internal object ContractTermAssetElements :
  TypeElements(
    "Contract.term.asset",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "scope",
      "type",
      "typeReference",
      "subtype",
      "relationship",
      "context",
      "condition",
      "periodType",
      "period",
      "usePeriod",
      "text",
      "linkId",
      "answer",
      "securityLabelNumber",
      "valuedItem",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Contract.Term.Asset
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "scope" -> value.scope
      "type" -> value.type
      "typeReference" -> value.typeReference
      "subtype" -> value.subtype
      "relationship" -> value.relationship
      "context" -> value.context
      "condition" -> value.condition
      "periodType" -> value.periodType
      "period" -> value.period
      "usePeriod" -> value.usePeriod
      "text" -> value.text
      "linkId" -> value.linkId
      "answer" -> value.answer
      "securityLabelNumber" -> value.securityLabelNumber
      "valuedItem" -> value.valuedItem
      else -> null
    }
  }
}

internal object ContractTermAssetContextElements :
  TypeElements(
    "Contract.term.asset.context",
    listOf("id", "extension", "modifierExtension", "reference", "code", "text"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Contract.Term.Asset.Context
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "reference" -> value.reference
      "code" -> value.code
      "text" -> value.text
      else -> null
    }
  }
}

internal object ContractTermAssetValuedItemElements :
  TypeElements(
    "Contract.term.asset.valuedItem",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "entity",
      "identifier",
      "effectiveTime",
      "quantity",
      "unitPrice",
      "factor",
      "points",
      "net",
      "payment",
      "paymentDate",
      "responsible",
      "recipient",
      "linkId",
      "securityLabelNumber",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Contract.Term.Asset.ValuedItem
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "entity" -> value.entity
      "identifier" -> value.identifier
      "effectiveTime" -> value.effectiveTime
      "quantity" -> value.quantity
      "unitPrice" -> value.unitPrice
      "factor" -> value.factor
      "points" -> value.points
      "net" -> value.net
      "payment" -> value.payment
      "paymentDate" -> value.paymentDate
      "responsible" -> value.responsible
      "recipient" -> value.recipient
      "linkId" -> value.linkId
      "securityLabelNumber" -> value.securityLabelNumber
      else -> null
    }
  }
}

internal object ContractTermActionElements :
  TypeElements(
    "Contract.term.action",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "doNotPerform",
      "type",
      "subject",
      "intent",
      "linkId",
      "status",
      "context",
      "contextLinkId",
      "occurrence",
      "requester",
      "requesterLinkId",
      "performerType",
      "performerRole",
      "performer",
      "performerLinkId",
      "reasonCode",
      "reasonReference",
      "reason",
      "reasonLinkId",
      "note",
      "securityLabelNumber",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Contract.Term.Action
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "doNotPerform" -> value.doNotPerform
      "type" -> value.type
      "subject" -> value.subject
      "intent" -> value.intent
      "linkId" -> value.linkId
      "status" -> value.status
      "context" -> value.context
      "contextLinkId" -> value.contextLinkId
      "occurrence" -> value.occurrence
      "requester" -> value.requester
      "requesterLinkId" -> value.requesterLinkId
      "performerType" -> value.performerType
      "performerRole" -> value.performerRole
      "performer" -> value.performer
      "performerLinkId" -> value.performerLinkId
      "reasonCode" -> value.reasonCode
      "reasonReference" -> value.reasonReference
      "reason" -> value.reason
      "reasonLinkId" -> value.reasonLinkId
      "note" -> value.note
      "securityLabelNumber" -> value.securityLabelNumber
      else -> null
    }
  }
}

internal object ContractTermActionSubjectElements :
  TypeElements(
    "Contract.term.action.subject",
    listOf("id", "extension", "modifierExtension", "reference", "role"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Contract.Term.Action.Subject
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "reference" -> value.reference
      "role" -> value.role
      else -> null
    }
  }
}

internal object ContractSignerElements :
  TypeElements(
    "Contract.signer",
    listOf("id", "extension", "modifierExtension", "type", "party", "signature"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Contract.Signer
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "party" -> value.party
      "signature" -> value.signature
      else -> null
    }
  }
}

internal object ContractFriendlyElements :
  TypeElements("Contract.friendly", listOf("id", "extension", "modifierExtension", "content")) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Contract.Friendly
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "content" -> value.content
      else -> null
    }
  }
}

internal object ContractLegalElements :
  TypeElements("Contract.legal", listOf("id", "extension", "modifierExtension", "content")) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Contract.Legal
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "content" -> value.content
      else -> null
    }
  }
}

internal object ContractRuleElements :
  TypeElements("Contract.rule", listOf("id", "extension", "modifierExtension", "content")) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Contract.Rule
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "content" -> value.content
      else -> null
    }
  }
}
