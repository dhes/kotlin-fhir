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

import dev.ohs.fhir.model.r5.ChargeItemDefinition
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object ChargeItemDefinitionElements :
  TypeElements(
    "ChargeItemDefinition",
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
      "derivedFromUri",
      "partOf",
      "replaces",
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
      "approvalDate",
      "lastReviewDate",
      "code",
      "instance",
      "applicability",
      "propertyGroup",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ChargeItemDefinition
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
      "derivedFromUri" -> value.derivedFromUri
      "partOf" -> value.partOf
      "replaces" -> value.replaces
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
      "approvalDate" -> value.approvalDate
      "lastReviewDate" -> value.lastReviewDate
      "code" -> value.code
      "instance" -> value.instance
      "applicability" -> value.applicability
      "propertyGroup" -> value.propertyGroup
      else -> null
    }
  }
}

internal object ChargeItemDefinitionApplicabilityElements :
  TypeElements(
    "ChargeItemDefinition.applicability",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "condition",
      "effectivePeriod",
      "relatedArtifact",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ChargeItemDefinition.Applicability
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "condition" -> value.condition
      "effectivePeriod" -> value.effectivePeriod
      "relatedArtifact" -> value.relatedArtifact
      else -> null
    }
  }
}

internal object ChargeItemDefinitionPropertyGroupElements :
  TypeElements(
    "ChargeItemDefinition.propertyGroup",
    listOf("id", "extension", "modifierExtension", "applicability", "priceComponent"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ChargeItemDefinition.PropertyGroup
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "applicability" -> value.applicability
      "priceComponent" -> value.priceComponent
      else -> null
    }
  }
}
