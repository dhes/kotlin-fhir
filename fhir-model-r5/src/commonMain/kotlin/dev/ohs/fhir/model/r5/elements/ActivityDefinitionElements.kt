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

import dev.ohs.fhir.model.r5.ActivityDefinition
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object ActivityDefinitionElements :
  TypeElements(
    "ActivityDefinition",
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
      "subtitle",
      "status",
      "experimental",
      "subject",
      "date",
      "publisher",
      "contact",
      "description",
      "useContext",
      "jurisdiction",
      "purpose",
      "usage",
      "copyright",
      "copyrightLabel",
      "approvalDate",
      "lastReviewDate",
      "effectivePeriod",
      "topic",
      "author",
      "editor",
      "reviewer",
      "endorser",
      "relatedArtifact",
      "library",
      "kind",
      "profile",
      "code",
      "intent",
      "priority",
      "doNotPerform",
      "timing",
      "asNeeded",
      "location",
      "participant",
      "product",
      "quantity",
      "dosage",
      "bodySite",
      "specimenRequirement",
      "observationRequirement",
      "observationResultRequirement",
      "transform",
      "dynamicValue",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ActivityDefinition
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
      "subtitle" -> value.subtitle
      "status" -> value.status
      "experimental" -> value.experimental
      "subject" -> value.subject
      "date" -> value.date
      "publisher" -> value.publisher
      "contact" -> value.contact
      "description" -> value.description
      "useContext" -> value.useContext
      "jurisdiction" -> value.jurisdiction
      "purpose" -> value.purpose
      "usage" -> value.usage
      "copyright" -> value.copyright
      "copyrightLabel" -> value.copyrightLabel
      "approvalDate" -> value.approvalDate
      "lastReviewDate" -> value.lastReviewDate
      "effectivePeriod" -> value.effectivePeriod
      "topic" -> value.topic
      "author" -> value.author
      "editor" -> value.editor
      "reviewer" -> value.reviewer
      "endorser" -> value.endorser
      "relatedArtifact" -> value.relatedArtifact
      "library" -> value.library
      "kind" -> value.kind
      "profile" -> value.profile
      "code" -> value.code
      "intent" -> value.intent
      "priority" -> value.priority
      "doNotPerform" -> value.doNotPerform
      "timing" -> value.timing
      "asNeeded" -> value.asNeeded
      "location" -> value.location
      "participant" -> value.participant
      "product" -> value.product
      "quantity" -> value.quantity
      "dosage" -> value.dosage
      "bodySite" -> value.bodySite
      "specimenRequirement" -> value.specimenRequirement
      "observationRequirement" -> value.observationRequirement
      "observationResultRequirement" -> value.observationResultRequirement
      "transform" -> value.transform
      "dynamicValue" -> value.dynamicValue
      else -> null
    }
  }
}

internal object ActivityDefinitionParticipantElements :
  TypeElements(
    "ActivityDefinition.participant",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "type",
      "typeCanonical",
      "typeReference",
      "role",
      "function",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ActivityDefinition.Participant
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "typeCanonical" -> value.typeCanonical
      "typeReference" -> value.typeReference
      "role" -> value.role
      "function" -> value.function
      else -> null
    }
  }
}

internal object ActivityDefinitionDynamicValueElements :
  TypeElements(
    "ActivityDefinition.dynamicValue",
    listOf("id", "extension", "modifierExtension", "path", "expression"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ActivityDefinition.DynamicValue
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
