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

import dev.ohs.fhir.model.r5.ExampleScenario
import dev.ohs.fhir.model.r5.TypeElements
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
      "versionAlgorithm",
      "name",
      "title",
      "status",
      "experimental",
      "date",
      "publisher",
      "contact",
      "description",
      "useContext",
      "jurisdiction",
      "purpose",
      "copyright",
      "copyrightLabel",
      "actor",
      "instance",
      "process",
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
      "versionAlgorithm" -> value.versionAlgorithm
      "name" -> value.name
      "title" -> value.title
      "status" -> value.status
      "experimental" -> value.experimental
      "date" -> value.date
      "publisher" -> value.publisher
      "contact" -> value.contact
      "description" -> value.description
      "useContext" -> value.useContext
      "jurisdiction" -> value.jurisdiction
      "purpose" -> value.purpose
      "copyright" -> value.copyright
      "copyrightLabel" -> value.copyrightLabel
      "actor" -> value.actor
      "instance" -> value.instance
      "process" -> value.process
      else -> null
    }
  }
}

internal object ExampleScenarioActorElements :
  TypeElements(
    "ExampleScenario.actor",
    listOf("id", "extension", "modifierExtension", "key", "type", "title", "description"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ExampleScenario.Actor
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "key" -> value.key
      "type" -> value.type
      "title" -> value.title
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
      "key",
      "structureType",
      "structureVersion",
      "structureProfile",
      "title",
      "description",
      "content",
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
      "key" -> value.key
      "structureType" -> value.structureType
      "structureVersion" -> value.structureVersion
      "structureProfile" -> value.structureProfile
      "title" -> value.title
      "description" -> value.description
      "content" -> value.content
      "version" -> value.version
      "containedInstance" -> value.containedInstance
      else -> null
    }
  }
}

internal object ExampleScenarioInstanceVersionElements :
  TypeElements(
    "ExampleScenario.instance.version",
    listOf("id", "extension", "modifierExtension", "key", "title", "description", "content"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ExampleScenario.Instance.Version
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "key" -> value.key
      "title" -> value.title
      "description" -> value.description
      "content" -> value.content
      else -> null
    }
  }
}

internal object ExampleScenarioInstanceContainedInstanceElements :
  TypeElements(
    "ExampleScenario.instance.containedInstance",
    listOf("id", "extension", "modifierExtension", "instanceReference", "versionReference"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ExampleScenario.Instance.ContainedInstance
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "instanceReference" -> value.instanceReference
      "versionReference" -> value.versionReference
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
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "number",
      "process",
      "workflow",
      "operation",
      "alternative",
      "pause",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ExampleScenario.Process.Step
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "number" -> value.number
      "process" -> value.process
      "workflow" -> value.workflow
      "operation" -> value.operation
      "alternative" -> value.alternative
      "pause" -> value.pause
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
      "type",
      "title",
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
      "type" -> value.type
      "title" -> value.title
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
