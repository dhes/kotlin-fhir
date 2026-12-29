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

import dev.ohs.fhir.model.r5.ImplementationGuide
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object ImplementationGuideElements :
  TypeElements(
    "ImplementationGuide",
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
      "packageId",
      "license",
      "fhirVersion",
      "dependsOn",
      "global",
      "definition",
      "manifest",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ImplementationGuide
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
      "packageId" -> value.packageId
      "license" -> value.license
      "fhirVersion" -> value.fhirVersion
      "dependsOn" -> value.dependsOn
      "global" -> value.global
      "definition" -> value.definition
      "manifest" -> value.manifest
      else -> null
    }
  }
}

internal object ImplementationGuideDependsOnElements :
  TypeElements(
    "ImplementationGuide.dependsOn",
    listOf("id", "extension", "modifierExtension", "uri", "packageId", "version", "reason"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ImplementationGuide.DependsOn
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "uri" -> value.uri
      "packageId" -> value.packageId
      "version" -> value.version
      "reason" -> value.reason
      else -> null
    }
  }
}

internal object ImplementationGuideGlobalElements :
  TypeElements(
    "ImplementationGuide.global",
    listOf("id", "extension", "modifierExtension", "type", "profile"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ImplementationGuide.Global
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "profile" -> value.profile
      else -> null
    }
  }
}

internal object ImplementationGuideDefinitionElements :
  TypeElements(
    "ImplementationGuide.definition",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "grouping",
      "resource",
      "page",
      "parameter",
      "template",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ImplementationGuide.Definition
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "grouping" -> value.grouping
      "resource" -> value.resource
      "page" -> value.page
      "parameter" -> value.parameter
      "template" -> value.template
      else -> null
    }
  }
}

internal object ImplementationGuideDefinitionGroupingElements :
  TypeElements(
    "ImplementationGuide.definition.grouping",
    listOf("id", "extension", "modifierExtension", "name", "description"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ImplementationGuide.Definition.Grouping
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "name" -> value.name
      "description" -> value.description
      else -> null
    }
  }
}

internal object ImplementationGuideDefinitionResourceElements :
  TypeElements(
    "ImplementationGuide.definition.resource",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "reference",
      "fhirVersion",
      "name",
      "description",
      "isExample",
      "profile",
      "groupingId",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ImplementationGuide.Definition.Resource
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "reference" -> value.reference
      "fhirVersion" -> value.fhirVersion
      "name" -> value.name
      "description" -> value.description
      "isExample" -> value.isExample
      "profile" -> value.profile
      "groupingId" -> value.groupingId
      else -> null
    }
  }
}

internal object ImplementationGuideDefinitionPageElements :
  TypeElements(
    "ImplementationGuide.definition.page",
    listOf("id", "extension", "modifierExtension", "source", "name", "title", "generation", "page"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ImplementationGuide.Definition.Page
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "source" -> value.source
      "name" -> value.name
      "title" -> value.title
      "generation" -> value.generation
      "page" -> value.page
      else -> null
    }
  }
}

internal object ImplementationGuideDefinitionParameterElements :
  TypeElements(
    "ImplementationGuide.definition.parameter",
    listOf("id", "extension", "modifierExtension", "code", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ImplementationGuide.Definition.Parameter
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "value" -> value.`value`
      else -> null
    }
  }
}

internal object ImplementationGuideDefinitionTemplateElements :
  TypeElements(
    "ImplementationGuide.definition.template",
    listOf("id", "extension", "modifierExtension", "code", "source", "scope"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ImplementationGuide.Definition.Template
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "source" -> value.source
      "scope" -> value.scope
      else -> null
    }
  }
}

internal object ImplementationGuideManifestElements :
  TypeElements(
    "ImplementationGuide.manifest",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "rendering",
      "resource",
      "page",
      "image",
      "other",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ImplementationGuide.Manifest
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "rendering" -> value.rendering
      "resource" -> value.resource
      "page" -> value.page
      "image" -> value.image
      "other" -> value.other
      else -> null
    }
  }
}

internal object ImplementationGuideManifestResourceElements :
  TypeElements(
    "ImplementationGuide.manifest.resource",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "reference",
      "isExample",
      "profile",
      "relativePath",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ImplementationGuide.Manifest.Resource
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "reference" -> value.reference
      "isExample" -> value.isExample
      "profile" -> value.profile
      "relativePath" -> value.relativePath
      else -> null
    }
  }
}

internal object ImplementationGuideManifestPageElements :
  TypeElements(
    "ImplementationGuide.manifest.page",
    listOf("id", "extension", "modifierExtension", "name", "title", "anchor"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ImplementationGuide.Manifest.Page
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "name" -> value.name
      "title" -> value.title
      "anchor" -> value.anchor
      else -> null
    }
  }
}
