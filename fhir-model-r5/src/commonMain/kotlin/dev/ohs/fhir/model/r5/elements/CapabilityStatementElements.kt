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

import dev.ohs.fhir.model.r5.CapabilityStatement
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object CapabilityStatementElements :
  TypeElements(
    "CapabilityStatement",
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
      "kind",
      "instantiates",
      "imports",
      "software",
      "implementation",
      "fhirVersion",
      "format",
      "patchFormat",
      "acceptLanguage",
      "implementationGuide",
      "rest",
      "messaging",
      "document",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CapabilityStatement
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
      "kind" -> value.kind
      "instantiates" -> value.instantiates
      "imports" -> value.imports
      "software" -> value.software
      "implementation" -> value.implementation
      "fhirVersion" -> value.fhirVersion
      "format" -> value.format
      "patchFormat" -> value.patchFormat
      "acceptLanguage" -> value.acceptLanguage
      "implementationGuide" -> value.implementationGuide
      "rest" -> value.rest
      "messaging" -> value.messaging
      "document" -> value.document
      else -> null
    }
  }
}

internal object CapabilityStatementSoftwareElements :
  TypeElements(
    "CapabilityStatement.software",
    listOf("id", "extension", "modifierExtension", "name", "version", "releaseDate"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CapabilityStatement.Software
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "name" -> value.name
      "version" -> value.version
      "releaseDate" -> value.releaseDate
      else -> null
    }
  }
}

internal object CapabilityStatementImplementationElements :
  TypeElements(
    "CapabilityStatement.implementation",
    listOf("id", "extension", "modifierExtension", "description", "url", "custodian"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CapabilityStatement.Implementation
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "description" -> value.description
      "url" -> value.url
      "custodian" -> value.custodian
      else -> null
    }
  }
}

internal object CapabilityStatementRestElements :
  TypeElements(
    "CapabilityStatement.rest",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "mode",
      "documentation",
      "security",
      "resource",
      "interaction",
      "searchParam",
      "operation",
      "compartment",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CapabilityStatement.Rest
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "mode" -> value.mode
      "documentation" -> value.documentation
      "security" -> value.security
      "resource" -> value.resource
      "interaction" -> value.interaction
      "searchParam" -> value.searchParam
      "operation" -> value.operation
      "compartment" -> value.compartment
      else -> null
    }
  }
}

internal object CapabilityStatementRestSecurityElements :
  TypeElements(
    "CapabilityStatement.rest.security",
    listOf("id", "extension", "modifierExtension", "cors", "service", "description"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CapabilityStatement.Rest.Security
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "cors" -> value.cors
      "service" -> value.service
      "description" -> value.description
      else -> null
    }
  }
}

internal object CapabilityStatementRestResourceElements :
  TypeElements(
    "CapabilityStatement.rest.resource",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "type",
      "profile",
      "supportedProfile",
      "documentation",
      "interaction",
      "versioning",
      "readHistory",
      "updateCreate",
      "conditionalCreate",
      "conditionalRead",
      "conditionalUpdate",
      "conditionalPatch",
      "conditionalDelete",
      "referencePolicy",
      "searchInclude",
      "searchRevInclude",
      "searchParam",
      "operation",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CapabilityStatement.Rest.Resource
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "profile" -> value.profile
      "supportedProfile" -> value.supportedProfile
      "documentation" -> value.documentation
      "interaction" -> value.interaction
      "versioning" -> value.versioning
      "readHistory" -> value.readHistory
      "updateCreate" -> value.updateCreate
      "conditionalCreate" -> value.conditionalCreate
      "conditionalRead" -> value.conditionalRead
      "conditionalUpdate" -> value.conditionalUpdate
      "conditionalPatch" -> value.conditionalPatch
      "conditionalDelete" -> value.conditionalDelete
      "referencePolicy" -> value.referencePolicy
      "searchInclude" -> value.searchInclude
      "searchRevInclude" -> value.searchRevInclude
      "searchParam" -> value.searchParam
      "operation" -> value.operation
      else -> null
    }
  }
}

internal object CapabilityStatementRestResourceInteractionElements :
  TypeElements(
    "CapabilityStatement.rest.resource.interaction",
    listOf("id", "extension", "modifierExtension", "code", "documentation"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CapabilityStatement.Rest.Resource.Interaction
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "documentation" -> value.documentation
      else -> null
    }
  }
}

internal object CapabilityStatementRestResourceSearchParamElements :
  TypeElements(
    "CapabilityStatement.rest.resource.searchParam",
    listOf("id", "extension", "modifierExtension", "name", "definition", "type", "documentation"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CapabilityStatement.Rest.Resource.SearchParam
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "name" -> value.name
      "definition" -> value.definition
      "type" -> value.type
      "documentation" -> value.documentation
      else -> null
    }
  }
}

internal object CapabilityStatementRestResourceOperationElements :
  TypeElements(
    "CapabilityStatement.rest.resource.operation",
    listOf("id", "extension", "modifierExtension", "name", "definition", "documentation"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CapabilityStatement.Rest.Resource.Operation
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "name" -> value.name
      "definition" -> value.definition
      "documentation" -> value.documentation
      else -> null
    }
  }
}

internal object CapabilityStatementRestInteractionElements :
  TypeElements(
    "CapabilityStatement.rest.interaction",
    listOf("id", "extension", "modifierExtension", "code", "documentation"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CapabilityStatement.Rest.Interaction
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "documentation" -> value.documentation
      else -> null
    }
  }
}

internal object CapabilityStatementMessagingElements :
  TypeElements(
    "CapabilityStatement.messaging",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "endpoint",
      "reliableCache",
      "documentation",
      "supportedMessage",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CapabilityStatement.Messaging
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "endpoint" -> value.endpoint
      "reliableCache" -> value.reliableCache
      "documentation" -> value.documentation
      "supportedMessage" -> value.supportedMessage
      else -> null
    }
  }
}

internal object CapabilityStatementMessagingEndpointElements :
  TypeElements(
    "CapabilityStatement.messaging.endpoint",
    listOf("id", "extension", "modifierExtension", "protocol", "address"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CapabilityStatement.Messaging.Endpoint
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "protocol" -> value.protocol
      "address" -> value.address
      else -> null
    }
  }
}

internal object CapabilityStatementMessagingSupportedMessageElements :
  TypeElements(
    "CapabilityStatement.messaging.supportedMessage",
    listOf("id", "extension", "modifierExtension", "mode", "definition"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CapabilityStatement.Messaging.SupportedMessage
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "mode" -> value.mode
      "definition" -> value.definition
      else -> null
    }
  }
}

internal object CapabilityStatementDocumentElements :
  TypeElements(
    "CapabilityStatement.document",
    listOf("id", "extension", "modifierExtension", "mode", "documentation", "profile"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as CapabilityStatement.Document
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "mode" -> value.mode
      "documentation" -> value.documentation
      "profile" -> value.profile
      else -> null
    }
  }
}
