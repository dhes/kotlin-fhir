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

import dev.ohs.fhir.model.r5.ConditionDefinition
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object ConditionDefinitionElements :
  TypeElements(
    "ConditionDefinition",
    listOf(
      "id",
      "meta",
      "implicitRules",
      "language",
      "text",
      "contained",
      "extension",
      "modifierExtension",
      "url",
      "identifier",
      "version",
      "versionAlgorithm",
      "name",
      "title",
      "subtitle",
      "status",
      "experimental",
      "date",
      "publisher",
      "contact",
      "description",
      "useContext",
      "jurisdiction",
      "code",
      "severity",
      "bodySite",
      "stage",
      "hasSeverity",
      "hasBodySite",
      "hasStage",
      "definition",
      "observation",
      "medication",
      "precondition",
      "team",
      "questionnaire",
      "plan",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ConditionDefinition
    return when (name) {
      "id" -> value.id
      "meta" -> value.meta
      "implicitRules" -> value.implicitRules
      "language" -> value.language
      "text" -> value.text
      "contained" -> value.contained
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "url" -> value.url
      "identifier" -> value.identifier
      "version" -> value.version
      "versionAlgorithm" -> value.versionAlgorithm
      "name" -> value.name
      "title" -> value.title
      "subtitle" -> value.subtitle
      "status" -> value.status
      "experimental" -> value.experimental
      "date" -> value.date
      "publisher" -> value.publisher
      "contact" -> value.contact
      "description" -> value.description
      "useContext" -> value.useContext
      "jurisdiction" -> value.jurisdiction
      "code" -> value.code
      "severity" -> value.severity
      "bodySite" -> value.bodySite
      "stage" -> value.stage
      "hasSeverity" -> value.hasSeverity
      "hasBodySite" -> value.hasBodySite
      "hasStage" -> value.hasStage
      "definition" -> value.definition
      "observation" -> value.observation
      "medication" -> value.medication
      "precondition" -> value.precondition
      "team" -> value.team
      "questionnaire" -> value.questionnaire
      "plan" -> value.plan
      else -> null
    }
  }
}

internal object ConditionDefinitionObservationElements :
  TypeElements(
    "ConditionDefinition.observation",
    listOf("id", "extension", "modifierExtension", "category", "code"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ConditionDefinition.Observation
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "category" -> value.category
      "code" -> value.code
      else -> null
    }
  }
}

internal object ConditionDefinitionMedicationElements :
  TypeElements(
    "ConditionDefinition.medication",
    listOf("id", "extension", "modifierExtension", "category", "code"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ConditionDefinition.Medication
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "category" -> value.category
      "code" -> value.code
      else -> null
    }
  }
}

internal object ConditionDefinitionPreconditionElements :
  TypeElements(
    "ConditionDefinition.precondition",
    listOf("id", "extension", "modifierExtension", "type", "code", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ConditionDefinition.Precondition
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "code" -> value.code
      "value" -> value.`value`
      else -> null
    }
  }
}

internal object ConditionDefinitionQuestionnaireElements :
  TypeElements(
    "ConditionDefinition.questionnaire",
    listOf("id", "extension", "modifierExtension", "purpose", "reference"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ConditionDefinition.Questionnaire
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "purpose" -> value.purpose
      "reference" -> value.reference
      else -> null
    }
  }
}

internal object ConditionDefinitionPlanElements :
  TypeElements(
    "ConditionDefinition.plan",
    listOf("id", "extension", "modifierExtension", "role", "reference"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ConditionDefinition.Plan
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
