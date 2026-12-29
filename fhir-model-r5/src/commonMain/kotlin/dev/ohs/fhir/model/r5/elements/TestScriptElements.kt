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

import dev.ohs.fhir.model.r5.TestScript
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object TestScriptElements :
  TypeElements(
    "TestScript",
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
      "origin",
      "destination",
      "metadata",
      "scope",
      "fixture",
      "profile",
      "variable",
      "setup",
      "test",
      "teardown",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TestScript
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
      "origin" -> value.origin
      "destination" -> value.destination
      "metadata" -> value.metadata
      "scope" -> value.scope
      "fixture" -> value.fixture
      "profile" -> value.profile
      "variable" -> value.variable
      "setup" -> value.setup
      "test" -> value.test
      "teardown" -> value.teardown
      else -> null
    }
  }
}

internal object TestScriptOriginElements :
  TypeElements(
    "TestScript.origin",
    listOf("id", "extension", "modifierExtension", "index", "profile", "url"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TestScript.Origin
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "index" -> value.index
      "profile" -> value.profile
      "url" -> value.url
      else -> null
    }
  }
}

internal object TestScriptDestinationElements :
  TypeElements(
    "TestScript.destination",
    listOf("id", "extension", "modifierExtension", "index", "profile", "url"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TestScript.Destination
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "index" -> value.index
      "profile" -> value.profile
      "url" -> value.url
      else -> null
    }
  }
}

internal object TestScriptMetadataElements :
  TypeElements(
    "TestScript.metadata",
    listOf("id", "extension", "modifierExtension", "link", "capability"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TestScript.Metadata
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "link" -> value.link
      "capability" -> value.capability
      else -> null
    }
  }
}

internal object TestScriptMetadataLinkElements :
  TypeElements(
    "TestScript.metadata.link",
    listOf("id", "extension", "modifierExtension", "url", "description"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TestScript.Metadata.Link
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "url" -> value.url
      "description" -> value.description
      else -> null
    }
  }
}

internal object TestScriptMetadataCapabilityElements :
  TypeElements(
    "TestScript.metadata.capability",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "required",
      "validated",
      "description",
      "origin",
      "destination",
      "link",
      "capabilities",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TestScript.Metadata.Capability
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "required" -> value.required
      "validated" -> value.validated
      "description" -> value.description
      "origin" -> value.origin
      "destination" -> value.destination
      "link" -> value.link
      "capabilities" -> value.capabilities
      else -> null
    }
  }
}

internal object TestScriptScopeElements :
  TypeElements(
    "TestScript.scope",
    listOf("id", "extension", "modifierExtension", "artifact", "conformance", "phase"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TestScript.Scope
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "artifact" -> value.artifact
      "conformance" -> value.conformance
      "phase" -> value.phase
      else -> null
    }
  }
}

internal object TestScriptFixtureElements :
  TypeElements(
    "TestScript.fixture",
    listOf("id", "extension", "modifierExtension", "autocreate", "autodelete", "resource"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TestScript.Fixture
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "autocreate" -> value.autocreate
      "autodelete" -> value.autodelete
      "resource" -> value.resource
      else -> null
    }
  }
}

internal object TestScriptVariableElements :
  TypeElements(
    "TestScript.variable",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "name",
      "defaultValue",
      "description",
      "expression",
      "headerField",
      "hint",
      "path",
      "sourceId",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TestScript.Variable
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "name" -> value.name
      "defaultValue" -> value.defaultValue
      "description" -> value.description
      "expression" -> value.expression
      "headerField" -> value.headerField
      "hint" -> value.hint
      "path" -> value.path
      "sourceId" -> value.sourceId
      else -> null
    }
  }
}

internal object TestScriptSetupElements :
  TypeElements("TestScript.setup", listOf("id", "extension", "modifierExtension", "action")) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TestScript.Setup
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "action" -> value.action
      else -> null
    }
  }
}

internal object TestScriptSetupActionElements :
  TypeElements(
    "TestScript.setup.action",
    listOf("id", "extension", "modifierExtension", "operation", "assert"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TestScript.Setup.Action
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

internal object TestScriptSetupActionOperationElements :
  TypeElements(
    "TestScript.setup.action.operation",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "type",
      "resource",
      "label",
      "description",
      "accept",
      "contentType",
      "destination",
      "encodeRequestUrl",
      "method",
      "origin",
      "params",
      "requestHeader",
      "requestId",
      "responseId",
      "sourceId",
      "targetId",
      "url",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TestScript.Setup.Action.Operation
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "resource" -> value.resource
      "label" -> value.label
      "description" -> value.description
      "accept" -> value.accept
      "contentType" -> value.contentType
      "destination" -> value.destination
      "encodeRequestUrl" -> value.encodeRequestUrl
      "method" -> value.method
      "origin" -> value.origin
      "params" -> value.params
      "requestHeader" -> value.requestHeader
      "requestId" -> value.requestId
      "responseId" -> value.responseId
      "sourceId" -> value.sourceId
      "targetId" -> value.targetId
      "url" -> value.url
      else -> null
    }
  }
}

internal object TestScriptSetupActionOperationRequestHeaderElements :
  TypeElements(
    "TestScript.setup.action.operation.requestHeader",
    listOf("id", "extension", "modifierExtension", "field", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TestScript.Setup.Action.Operation.RequestHeader
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "field" -> value.`field`
      "value" -> value.`value`
      else -> null
    }
  }
}

internal object TestScriptSetupActionAssertElements :
  TypeElements(
    "TestScript.setup.action.assert",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "label",
      "description",
      "direction",
      "compareToSourceId",
      "compareToSourceExpression",
      "compareToSourcePath",
      "contentType",
      "defaultManualCompletion",
      "expression",
      "headerField",
      "minimumId",
      "navigationLinks",
      "operator",
      "path",
      "requestMethod",
      "requestURL",
      "resource",
      "response",
      "responseCode",
      "sourceId",
      "stopTestOnFail",
      "validateProfileId",
      "value",
      "warningOnly",
      "requirement",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TestScript.Setup.Action.Assert
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "label" -> value.label
      "description" -> value.description
      "direction" -> value.direction
      "compareToSourceId" -> value.compareToSourceId
      "compareToSourceExpression" -> value.compareToSourceExpression
      "compareToSourcePath" -> value.compareToSourcePath
      "contentType" -> value.contentType
      "defaultManualCompletion" -> value.defaultManualCompletion
      "expression" -> value.expression
      "headerField" -> value.headerField
      "minimumId" -> value.minimumId
      "navigationLinks" -> value.navigationLinks
      "operator" -> value.`operator`
      "path" -> value.path
      "requestMethod" -> value.requestMethod
      "requestURL" -> value.requestURL
      "resource" -> value.resource
      "response" -> value.response
      "responseCode" -> value.responseCode
      "sourceId" -> value.sourceId
      "stopTestOnFail" -> value.stopTestOnFail
      "validateProfileId" -> value.validateProfileId
      "value" -> value.`value`
      "warningOnly" -> value.warningOnly
      "requirement" -> value.requirement
      else -> null
    }
  }
}

internal object TestScriptSetupActionAssertRequirementElements :
  TypeElements(
    "TestScript.setup.action.assert.requirement",
    listOf("id", "extension", "modifierExtension", "link"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TestScript.Setup.Action.Assert.Requirement
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "link" -> value.link
      else -> null
    }
  }
}

internal object TestScriptTestElements :
  TypeElements(
    "TestScript.test",
    listOf("id", "extension", "modifierExtension", "name", "description", "action"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TestScript.Test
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

internal object TestScriptTestActionElements :
  TypeElements(
    "TestScript.test.action",
    listOf("id", "extension", "modifierExtension", "operation", "assert"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TestScript.Test.Action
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

internal object TestScriptTeardownElements :
  TypeElements("TestScript.teardown", listOf("id", "extension", "modifierExtension", "action")) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TestScript.Teardown
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "action" -> value.action
      else -> null
    }
  }
}

internal object TestScriptTeardownActionElements :
  TypeElements(
    "TestScript.teardown.action",
    listOf("id", "extension", "modifierExtension", "operation"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TestScript.Teardown.Action
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "operation" -> value.operation
      else -> null
    }
  }
}
