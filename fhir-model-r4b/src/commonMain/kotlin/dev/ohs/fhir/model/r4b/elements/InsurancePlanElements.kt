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

import dev.ohs.fhir.model.r4b.InsurancePlan
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object InsurancePlanElements :
  TypeElements(
    "InsurancePlan",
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
      "name",
      "alias",
      "period",
      "ownedBy",
      "administeredBy",
      "coverageArea",
      "contact",
      "endpoint",
      "network",
      "coverage",
      "plan",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as InsurancePlan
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
      "name" -> value.name
      "alias" -> value.alias
      "period" -> value.period
      "ownedBy" -> value.ownedBy
      "administeredBy" -> value.administeredBy
      "coverageArea" -> value.coverageArea
      "contact" -> value.contact
      "endpoint" -> value.endpoint
      "network" -> value.network
      "coverage" -> value.coverage
      "plan" -> value.plan
      else -> null
    }
  }
}

internal object InsurancePlanContactElements :
  TypeElements(
    "InsurancePlan.contact",
    listOf("id", "extension", "modifierExtension", "purpose", "name", "telecom", "address"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as InsurancePlan.Contact
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "purpose" -> value.purpose
      "name" -> value.name
      "telecom" -> value.telecom
      "address" -> value.address
      else -> null
    }
  }
}

internal object InsurancePlanCoverageElements :
  TypeElements(
    "InsurancePlan.coverage",
    listOf("id", "extension", "modifierExtension", "type", "network", "benefit"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as InsurancePlan.Coverage
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "network" -> value.network
      "benefit" -> value.benefit
      else -> null
    }
  }
}

internal object InsurancePlanCoverageBenefitElements :
  TypeElements(
    "InsurancePlan.coverage.benefit",
    listOf("id", "extension", "modifierExtension", "type", "requirement", "limit"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as InsurancePlan.Coverage.Benefit
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "requirement" -> value.requirement
      "limit" -> value.limit
      else -> null
    }
  }
}

internal object InsurancePlanCoverageBenefitLimitElements :
  TypeElements(
    "InsurancePlan.coverage.benefit.limit",
    listOf("id", "extension", "modifierExtension", "value", "code"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as InsurancePlan.Coverage.Benefit.Limit
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "value" -> value.`value`
      "code" -> value.code
      else -> null
    }
  }
}

internal object InsurancePlanPlanElements :
  TypeElements(
    "InsurancePlan.plan",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "identifier",
      "type",
      "coverageArea",
      "network",
      "generalCost",
      "specificCost",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as InsurancePlan.Plan
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "identifier" -> value.identifier
      "type" -> value.type
      "coverageArea" -> value.coverageArea
      "network" -> value.network
      "generalCost" -> value.generalCost
      "specificCost" -> value.specificCost
      else -> null
    }
  }
}

internal object InsurancePlanPlanGeneralCostElements :
  TypeElements(
    "InsurancePlan.plan.generalCost",
    listOf("id", "extension", "modifierExtension", "type", "groupSize", "cost", "comment"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as InsurancePlan.Plan.GeneralCost
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "groupSize" -> value.groupSize
      "cost" -> value.cost
      "comment" -> value.comment
      else -> null
    }
  }
}

internal object InsurancePlanPlanSpecificCostElements :
  TypeElements(
    "InsurancePlan.plan.specificCost",
    listOf("id", "extension", "modifierExtension", "category", "benefit"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as InsurancePlan.Plan.SpecificCost
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "category" -> value.category
      "benefit" -> value.benefit
      else -> null
    }
  }
}

internal object InsurancePlanPlanSpecificCostBenefitElements :
  TypeElements(
    "InsurancePlan.plan.specificCost.benefit",
    listOf("id", "extension", "modifierExtension", "type", "cost"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as InsurancePlan.Plan.SpecificCost.Benefit
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "cost" -> value.cost
      else -> null
    }
  }
}

internal object InsurancePlanPlanSpecificCostBenefitCostElements :
  TypeElements(
    "InsurancePlan.plan.specificCost.benefit.cost",
    listOf("id", "extension", "modifierExtension", "type", "applicability", "qualifiers", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as InsurancePlan.Plan.SpecificCost.Benefit.Cost
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "applicability" -> value.applicability
      "qualifiers" -> value.qualifiers
      "value" -> value.`value`
      else -> null
    }
  }
}
