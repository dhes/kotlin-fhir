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

import dev.ohs.fhir.model.r4b.CarePlan
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object CarePlanElements :
  TypeElements(
    "CarePlan",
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
      "instantiatesCanonical",
      "instantiatesUri",
      "basedOn",
      "replaces",
      "partOf",
      "status",
      "intent",
      "category",
      "title",
      "description",
      "subject",
      "encounter",
      "period",
      "created",
      "author",
      "contributor",
      "careTeam",
      "addresses",
      "supportingInfo",
      "goal",
      "activity",
      "note",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CarePlan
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
      "instantiatesCanonical" -> value.instantiatesCanonical
      "instantiatesUri" -> value.instantiatesUri
      "basedOn" -> value.basedOn
      "replaces" -> value.replaces
      "partOf" -> value.partOf
      "status" -> value.status
      "intent" -> value.intent
      "category" -> value.category
      "title" -> value.title
      "description" -> value.description
      "subject" -> value.subject
      "encounter" -> value.encounter
      "period" -> value.period
      "created" -> value.created
      "author" -> value.author
      "contributor" -> value.contributor
      "careTeam" -> value.careTeam
      "addresses" -> value.addresses
      "supportingInfo" -> value.supportingInfo
      "goal" -> value.goal
      "activity" -> value.activity
      "note" -> value.note
      else -> null
    }
  }
}

internal object CarePlanActivityElements :
  TypeElements(
    "CarePlan.activity",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "outcomeCodeableConcept",
      "outcomeReference",
      "progress",
      "reference",
      "detail",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CarePlan.Activity
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "outcomeCodeableConcept" -> value.outcomeCodeableConcept
      "outcomeReference" -> value.outcomeReference
      "progress" -> value.progress
      "reference" -> value.reference
      "detail" -> value.detail
      else -> null
    }
  }
}

internal object CarePlanActivityDetailElements :
  TypeElements(
    "CarePlan.activity.detail",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "kind",
      "instantiatesCanonical",
      "instantiatesUri",
      "code",
      "reasonCode",
      "reasonReference",
      "goal",
      "status",
      "statusReason",
      "doNotPerform",
      "scheduled",
      "location",
      "performer",
      "product",
      "dailyAmount",
      "quantity",
      "description",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CarePlan.Activity.Detail
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "kind" -> value.kind
      "instantiatesCanonical" -> value.instantiatesCanonical
      "instantiatesUri" -> value.instantiatesUri
      "code" -> value.code
      "reasonCode" -> value.reasonCode
      "reasonReference" -> value.reasonReference
      "goal" -> value.goal
      "status" -> value.status
      "statusReason" -> value.statusReason
      "doNotPerform" -> value.doNotPerform
      "scheduled" -> value.scheduled
      "location" -> value.location
      "performer" -> value.performer
      "product" -> value.product
      "dailyAmount" -> value.dailyAmount
      "quantity" -> value.quantity
      "description" -> value.description
      else -> null
    }
  }
}
