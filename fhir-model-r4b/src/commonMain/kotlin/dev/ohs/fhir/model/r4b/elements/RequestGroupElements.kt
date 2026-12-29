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

import dev.ohs.fhir.model.r4b.RequestGroup
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object RequestGroupElements :
  TypeElements(
    "RequestGroup",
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
      "reasonCode",
      "reasonReference",
      "note",
      "action",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as RequestGroup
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
      "reasonCode" -> value.reasonCode
      "reasonReference" -> value.reasonReference
      "note" -> value.note
      "action" -> value.action
      else -> null
    }
  }
}

internal object RequestGroupActionElements :
  TypeElements(
    "RequestGroup.action",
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
      "documentation",
      "condition",
      "relatedAction",
      "timing",
      "participant",
      "type",
      "groupingBehavior",
      "selectionBehavior",
      "requiredBehavior",
      "precheckBehavior",
      "cardinalityBehavior",
      "resource",
      "action",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as RequestGroup.Action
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
      "documentation" -> value.documentation
      "condition" -> value.condition
      "relatedAction" -> value.relatedAction
      "timing" -> value.timing
      "participant" -> value.participant
      "type" -> value.type
      "groupingBehavior" -> value.groupingBehavior
      "selectionBehavior" -> value.selectionBehavior
      "requiredBehavior" -> value.requiredBehavior
      "precheckBehavior" -> value.precheckBehavior
      "cardinalityBehavior" -> value.cardinalityBehavior
      "resource" -> value.resource
      "action" -> value.action
      else -> null
    }
  }
}

internal object RequestGroupActionConditionElements :
  TypeElements(
    "RequestGroup.action.condition",
    listOf("id", "extension", "modifierExtension", "kind", "expression"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as RequestGroup.Action.Condition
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

internal object RequestGroupActionRelatedActionElements :
  TypeElements(
    "RequestGroup.action.relatedAction",
    listOf("id", "extension", "modifierExtension", "actionId", "relationship", "offset"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as RequestGroup.Action.RelatedAction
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
