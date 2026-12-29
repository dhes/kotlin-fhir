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

import dev.ohs.fhir.model.r5.RequestOrchestration
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object RequestOrchestrationElements :
  TypeElements(
    "RequestOrchestration",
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
      "groupIdentifier",
      "status",
      "intent",
      "priority",
      "code",
      "subject",
      "encounter",
      "authoredOn",
      "author",
      "reason",
      "goal",
      "note",
      "action",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as RequestOrchestration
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
      "groupIdentifier" -> value.groupIdentifier
      "status" -> value.status
      "intent" -> value.intent
      "priority" -> value.priority
      "code" -> value.code
      "subject" -> value.subject
      "encounter" -> value.encounter
      "authoredOn" -> value.authoredOn
      "author" -> value.author
      "reason" -> value.reason
      "goal" -> value.goal
      "note" -> value.note
      "action" -> value.action
      else -> null
    }
  }
}

internal object RequestOrchestrationActionElements :
  TypeElements(
    "RequestOrchestration.action",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "linkId",
      "prefix",
      "title",
      "description",
      "textEquivalent",
      "priority",
      "code",
      "documentation",
      "goal",
      "condition",
      "input",
      "output",
      "relatedAction",
      "timing",
      "location",
      "participant",
      "type",
      "groupingBehavior",
      "selectionBehavior",
      "requiredBehavior",
      "precheckBehavior",
      "cardinalityBehavior",
      "resource",
      "definition",
      "transform",
      "dynamicValue",
      "action",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as RequestOrchestration.Action
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "linkId" -> value.linkId
      "prefix" -> value.prefix
      "title" -> value.title
      "description" -> value.description
      "textEquivalent" -> value.textEquivalent
      "priority" -> value.priority
      "code" -> value.code
      "documentation" -> value.documentation
      "goal" -> value.goal
      "condition" -> value.condition
      "input" -> value.input
      "output" -> value.output
      "relatedAction" -> value.relatedAction
      "timing" -> value.timing
      "location" -> value.location
      "participant" -> value.participant
      "type" -> value.type
      "groupingBehavior" -> value.groupingBehavior
      "selectionBehavior" -> value.selectionBehavior
      "requiredBehavior" -> value.requiredBehavior
      "precheckBehavior" -> value.precheckBehavior
      "cardinalityBehavior" -> value.cardinalityBehavior
      "resource" -> value.resource
      "definition" -> value.definition
      "transform" -> value.transform
      "dynamicValue" -> value.dynamicValue
      "action" -> value.action
      else -> null
    }
  }
}

internal object RequestOrchestrationActionConditionElements :
  TypeElements(
    "RequestOrchestration.action.condition",
    listOf("id", "extension", "modifierExtension", "kind", "expression"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as RequestOrchestration.Action.Condition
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

internal object RequestOrchestrationActionInputElements :
  TypeElements(
    "RequestOrchestration.action.input",
    listOf("id", "extension", "modifierExtension", "title", "requirement", "relatedData"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as RequestOrchestration.Action.Input
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "title" -> value.title
      "requirement" -> value.requirement
      "relatedData" -> value.relatedData
      else -> null
    }
  }
}

internal object RequestOrchestrationActionOutputElements :
  TypeElements(
    "RequestOrchestration.action.output",
    listOf("id", "extension", "modifierExtension", "title", "requirement", "relatedData"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as RequestOrchestration.Action.Output
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "title" -> value.title
      "requirement" -> value.requirement
      "relatedData" -> value.relatedData
      else -> null
    }
  }
}

internal object RequestOrchestrationActionRelatedActionElements :
  TypeElements(
    "RequestOrchestration.action.relatedAction",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "targetId",
      "relationship",
      "endRelationship",
      "offset",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as RequestOrchestration.Action.RelatedAction
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "targetId" -> value.targetId
      "relationship" -> value.relationship
      "endRelationship" -> value.endRelationship
      "offset" -> value.offset
      else -> null
    }
  }
}

internal object RequestOrchestrationActionParticipantElements :
  TypeElements(
    "RequestOrchestration.action.participant",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "type",
      "typeCanonical",
      "typeReference",
      "role",
      "function",
      "actor",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as RequestOrchestration.Action.Participant
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "typeCanonical" -> value.typeCanonical
      "typeReference" -> value.typeReference
      "role" -> value.role
      "function" -> value.function
      "actor" -> value.actor
      else -> null
    }
  }
}

internal object RequestOrchestrationActionDynamicValueElements :
  TypeElements(
    "RequestOrchestration.action.dynamicValue",
    listOf("id", "extension", "modifierExtension", "path", "expression"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as RequestOrchestration.Action.DynamicValue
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
