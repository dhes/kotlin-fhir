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

import dev.ohs.fhir.model.r4b.ExampleScenario
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object ExampleScenarioElements :
  TypeElements(
    "ExampleScenario",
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
      "status",
      "experimental",
      "date",
      "publisher",
      "contact",
      "useContext",
      "jurisdiction",
      "copyright",
      "purpose",
      "actor",
      "instance",
      "process",
      "workflow",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ExampleScenario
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
      "status" -> value.status
      "experimental" -> value.experimental
      "date" -> value.date
      "publisher" -> value.publisher
      "contact" -> value.contact
      "useContext" -> value.useContext
      "jurisdiction" -> value.jurisdiction
      "copyright" -> value.copyright
      "purpose" -> value.purpose
      "actor" -> value.actor
      "instance" -> value.instance
      "process" -> value.process
      "workflow" -> value.workflow
      else -> null
    }
  }
}

internal object ExampleScenarioActorElements :
  TypeElements(
    "ExampleScenario.actor",
    listOf("id", "extension", "modifierExtension", "actorId", "type", "name", "description"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ExampleScenario.Actor
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "actorId" -> value.actorId
      "type" -> value.type
      "name" -> value.name
      "description" -> value.description
      else -> null
    }
  }
}

internal object ExampleScenarioInstanceElements :
  TypeElements(
    "ExampleScenario.instance",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "resourceId",
      "resourceType",
      "name",
      "description",
      "version",
      "containedInstance",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ExampleScenario.Instance
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "resourceId" -> value.resourceId
      "resourceType" -> value.resourceType
      "name" -> value.name
      "description" -> value.description
      "version" -> value.version
      "containedInstance" -> value.containedInstance
      else -> null
    }
  }
}

internal object ExampleScenarioInstanceVersionElements :
  TypeElements(
    "ExampleScenario.instance.version",
    listOf("id", "extension", "modifierExtension", "versionId", "description"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ExampleScenario.Instance.Version
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "versionId" -> value.versionId
      "description" -> value.description
      else -> null
    }
  }
}

internal object ExampleScenarioInstanceContainedInstanceElements :
  TypeElements(
    "ExampleScenario.instance.containedInstance",
    listOf("id", "extension", "modifierExtension", "resourceId", "versionId"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ExampleScenario.Instance.ContainedInstance
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "resourceId" -> value.resourceId
      "versionId" -> value.versionId
      else -> null
    }
  }
}

internal object ExampleScenarioProcessElements :
  TypeElements(
    "ExampleScenario.process",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "title",
      "description",
      "preConditions",
      "postConditions",
      "step",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ExampleScenario.Process
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "title" -> value.title
      "description" -> value.description
      "preConditions" -> value.preConditions
      "postConditions" -> value.postConditions
      "step" -> value.step
      else -> null
    }
  }
}

internal object ExampleScenarioProcessStepElements :
  TypeElements(
    "ExampleScenario.process.step",
    listOf("id", "extension", "modifierExtension", "process", "pause", "operation", "alternative"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ExampleScenario.Process.Step
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "process" -> value.process
      "pause" -> value.pause
      "operation" -> value.operation
      "alternative" -> value.alternative
      else -> null
    }
  }
}

internal object ExampleScenarioProcessStepOperationElements :
  TypeElements(
    "ExampleScenario.process.step.operation",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "number",
      "type",
      "name",
      "initiator",
      "receiver",
      "description",
      "initiatorActive",
      "receiverActive",
      "request",
      "response",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ExampleScenario.Process.Step.Operation
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "number" -> value.number
      "type" -> value.type
      "name" -> value.name
      "initiator" -> value.initiator
      "receiver" -> value.`receiver`
      "description" -> value.description
      "initiatorActive" -> value.initiatorActive
      "receiverActive" -> value.receiverActive
      "request" -> value.request
      "response" -> value.response
      else -> null
    }
  }
}

internal object ExampleScenarioProcessStepAlternativeElements :
  TypeElements(
    "ExampleScenario.process.step.alternative",
    listOf("id", "extension", "modifierExtension", "title", "description", "step"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ExampleScenario.Process.Step.Alternative
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "title" -> value.title
      "description" -> value.description
      "step" -> value.step
      else -> null
    }
  }
}
