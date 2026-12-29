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

import dev.ohs.fhir.model.r4b.ChargeItemDefinition
import dev.ohs.fhir.model.r4b.TypeElements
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
      "copyright",
      "approvalDate",
      "lastReviewDate",
      "effectivePeriod",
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
      "copyright" -> value.copyright
      "approvalDate" -> value.approvalDate
      "lastReviewDate" -> value.lastReviewDate
      "effectivePeriod" -> value.effectivePeriod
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
    listOf("id", "extension", "modifierExtension", "description", "language", "expression"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ChargeItemDefinition.Applicability
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "description" -> value.description
      "language" -> value.language
      "expression" -> value.expression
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

internal object ChargeItemDefinitionPropertyGroupPriceComponentElements :
  TypeElements(
    "ChargeItemDefinition.propertyGroup.priceComponent",
    listOf("id", "extension", "modifierExtension", "type", "code", "factor", "amount"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ChargeItemDefinition.PropertyGroup.PriceComponent
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "code" -> value.code
      "factor" -> value.factor
      "amount" -> value.amount
      else -> null
    }
  }
}
