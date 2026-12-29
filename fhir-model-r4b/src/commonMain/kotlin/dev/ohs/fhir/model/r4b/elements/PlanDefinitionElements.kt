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

import dev.ohs.fhir.model.r4b.PlanDefinition
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object PlanDefinitionElements :
  TypeElements(
    "PlanDefinition",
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
      "name",
      "title",
      "subtitle",
      "type",
      "status",
      "experimental",
      "subject",
      "date",
      "publisher",
      "contact",
      "description",
      "useContext",
      "jurisdiction",
      "purpose",
      "usage",
      "copyright",
      "approvalDate",
      "lastReviewDate",
      "effectivePeriod",
      "topic",
      "author",
      "editor",
      "reviewer",
      "endorser",
      "relatedArtifact",
      "library",
      "goal",
      "action",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as PlanDefinition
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
      "name" -> value.name
      "title" -> value.title
      "subtitle" -> value.subtitle
      "type" -> value.type
      "status" -> value.status
      "experimental" -> value.experimental
      "subject" -> value.subject
      "date" -> value.date
      "publisher" -> value.publisher
      "contact" -> value.contact
      "description" -> value.description
      "useContext" -> value.useContext
      "jurisdiction" -> value.jurisdiction
      "purpose" -> value.purpose
      "usage" -> value.usage
      "copyright" -> value.copyright
      "approvalDate" -> value.approvalDate
      "lastReviewDate" -> value.lastReviewDate
      "effectivePeriod" -> value.effectivePeriod
      "topic" -> value.topic
      "author" -> value.author
      "editor" -> value.editor
      "reviewer" -> value.reviewer
      "endorser" -> value.endorser
      "relatedArtifact" -> value.relatedArtifact
      "library" -> value.library
      "goal" -> value.goal
      "action" -> value.action
      else -> null
    }
  }
}

internal object PlanDefinitionGoalElements :
  TypeElements(
    "PlanDefinition.goal",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "category",
      "description",
      "priority",
      "start",
      "addresses",
      "documentation",
      "target",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as PlanDefinition.Goal
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "category" -> value.category
      "description" -> value.description
      "priority" -> value.priority
      "start" -> value.start
      "addresses" -> value.addresses
      "documentation" -> value.documentation
      "target" -> value.target
      else -> null
    }
  }
}

internal object PlanDefinitionGoalTargetElements :
  TypeElements(
    "PlanDefinition.goal.target",
    listOf("id", "extension", "modifierExtension", "measure", "detail", "due"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as PlanDefinition.Goal.Target
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "measure" -> value.measure
      "detail" -> value.detail
      "due" -> value.due
      else -> null
    }
  }
}

internal object PlanDefinitionActionElements :
  TypeElements(
    "PlanDefinition.action",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "prefix",
      "title",
      "description",
      "textEquivalent",
      "priority",
      "code",
      "reason",
      "documentation",
      "goalId",
      "subject",
      "trigger",
      "condition",
      "input",
      "output",
      "relatedAction",
      "timing",
      "participant",
      "type",
      "groupingBehavior",
      "selectionBehavior",
      "requiredBehavior",
      "precheckBehavior",
      "cardinalityBehavior",
      "definition",
      "transform",
      "dynamicValue",
      "action",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as PlanDefinition.Action
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "prefix" -> value.prefix
      "title" -> value.title
      "description" -> value.description
      "textEquivalent" -> value.textEquivalent
      "priority" -> value.priority
      "code" -> value.code
      "reason" -> value.reason
      "documentation" -> value.documentation
      "goalId" -> value.goalId
      "subject" -> value.subject
      "trigger" -> value.trigger
      "condition" -> value.condition
      "input" -> value.input
      "output" -> value.output
      "relatedAction" -> value.relatedAction
      "timing" -> value.timing
      "participant" -> value.participant
      "type" -> value.type
      "groupingBehavior" -> value.groupingBehavior
      "selectionBehavior" -> value.selectionBehavior
      "requiredBehavior" -> value.requiredBehavior
      "precheckBehavior" -> value.precheckBehavior
      "cardinalityBehavior" -> value.cardinalityBehavior
      "definition" -> value.definition
      "transform" -> value.transform
      "dynamicValue" -> value.dynamicValue
      "action" -> value.action
      else -> null
    }
  }
}

internal object PlanDefinitionActionConditionElements :
  TypeElements(
    "PlanDefinition.action.condition",
    listOf("id", "extension", "modifierExtension", "kind", "expression"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as PlanDefinition.Action.Condition
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "kind" -> value.kind
      "expression" -> value.expression
      else -> null
    }
  }
}

internal object PlanDefinitionActionRelatedActionElements :
  TypeElements(
    "PlanDefinition.action.relatedAction",
    listOf("id", "extension", "modifierExtension", "actionId", "relationship", "offset"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as PlanDefinition.Action.RelatedAction
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "actionId" -> value.actionId
      "relationship" -> value.relationship
      "offset" -> value.offset
      else -> null
    }
  }
}

internal object PlanDefinitionActionParticipantElements :
  TypeElements(
    "PlanDefinition.action.participant",
    listOf("id", "extension", "modifierExtension", "type", "role"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as PlanDefinition.Action.Participant
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "role" -> value.role
      else -> null
    }
  }
}

internal object PlanDefinitionActionDynamicValueElements :
  TypeElements(
    "PlanDefinition.action.dynamicValue",
    listOf("id", "extension", "modifierExtension", "path", "expression"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as PlanDefinition.Action.DynamicValue
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "path" -> value.path
      "expression" -> value.expression
      else -> null
    }
  }
}
