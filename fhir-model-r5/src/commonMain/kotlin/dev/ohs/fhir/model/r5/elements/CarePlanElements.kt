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

import dev.ohs.fhir.model.r5.CarePlan
import dev.ohs.fhir.model.r5.TypeElements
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
      "custodian",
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
      "custodian" -> value.custodian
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
      "performedActivity",
      "progress",
      "plannedActivityReference",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CarePlan.Activity
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "performedActivity" -> value.performedActivity
      "progress" -> value.progress
      "plannedActivityReference" -> value.plannedActivityReference
      else -> null
    }
  }
}
