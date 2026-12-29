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

import dev.ohs.fhir.model.r5.TestReport
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object TestReportElements :
  TypeElements(
    "TestReport",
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
      "name",
      "status",
      "testScript",
      "result",
      "score",
      "tester",
      "issued",
      "participant",
      "setup",
      "test",
      "teardown",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TestReport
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
      "name" -> value.name
      "status" -> value.status
      "testScript" -> value.testScript
      "result" -> value.result
      "score" -> value.score
      "tester" -> value.tester
      "issued" -> value.issued
      "participant" -> value.participant
      "setup" -> value.setup
      "test" -> value.test
      "teardown" -> value.teardown
      else -> null
    }
  }
}

internal object TestReportParticipantElements :
  TypeElements(
    "TestReport.participant",
    listOf("id", "extension", "modifierExtension", "type", "uri", "display"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TestReport.Participant
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "uri" -> value.uri
      "display" -> value.display
      else -> null
    }
  }
}

internal object TestReportSetupElements :
  TypeElements("TestReport.setup", listOf("id", "extension", "modifierExtension", "action")) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TestReport.Setup
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "action" -> value.action
      else -> null
    }
  }
}

internal object TestReportSetupActionElements :
  TypeElements(
    "TestReport.setup.action",
    listOf("id", "extension", "modifierExtension", "operation", "assert"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TestReport.Setup.Action
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "operation" -> value.operation
      "assert" -> value.assert
      else -> null
    }
  }
}

internal object TestReportSetupActionOperationElements :
  TypeElements(
    "TestReport.setup.action.operation",
    listOf("id", "extension", "modifierExtension", "result", "message", "detail"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TestReport.Setup.Action.Operation
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "result" -> value.result
      "message" -> value.message
      "detail" -> value.detail
      else -> null
    }
  }
}

internal object TestReportSetupActionAssertElements :
  TypeElements(
    "TestReport.setup.action.assert",
    listOf("id", "extension", "modifierExtension", "result", "message", "detail", "requirement"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TestReport.Setup.Action.Assert
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "result" -> value.result
      "message" -> value.message
      "detail" -> value.detail
      "requirement" -> value.requirement
      else -> null
    }
  }
}

internal object TestReportSetupActionAssertRequirementElements :
  TypeElements(
    "TestReport.setup.action.assert.requirement",
    listOf("id", "extension", "modifierExtension", "link"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TestReport.Setup.Action.Assert.Requirement
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "link" -> value.link
      else -> null
    }
  }
}

internal object TestReportTestElements :
  TypeElements(
    "TestReport.test",
    listOf("id", "extension", "modifierExtension", "name", "description", "action"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TestReport.Test
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "name" -> value.name
      "description" -> value.description
      "action" -> value.action
      else -> null
    }
  }
}

internal object TestReportTestActionElements :
  TypeElements(
    "TestReport.test.action",
    listOf("id", "extension", "modifierExtension", "operation", "assert"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TestReport.Test.Action
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "operation" -> value.operation
      "assert" -> value.assert
      else -> null
    }
  }
}

internal object TestReportTeardownElements :
  TypeElements("TestReport.teardown", listOf("id", "extension", "modifierExtension", "action")) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TestReport.Teardown
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "action" -> value.action
      else -> null
    }
  }
}

internal object TestReportTeardownActionElements :
  TypeElements(
    "TestReport.teardown.action",
    listOf("id", "extension", "modifierExtension", "operation"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TestReport.Teardown.Action
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "operation" -> value.operation
      else -> null
    }
  }
}
