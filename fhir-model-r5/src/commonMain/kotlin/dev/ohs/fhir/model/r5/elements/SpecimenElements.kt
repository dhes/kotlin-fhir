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

import dev.ohs.fhir.model.r5.Specimen
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object SpecimenElements :
  TypeElements(
    "Specimen",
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
      "accessionIdentifier",
      "status",
      "type",
      "subject",
      "receivedTime",
      "parent",
      "request",
      "combined",
      "role",
      "feature",
      "collection",
      "processing",
      "container",
      "condition",
      "note",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Specimen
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
      "accessionIdentifier" -> value.accessionIdentifier
      "status" -> value.status
      "type" -> value.type
      "subject" -> value.subject
      "receivedTime" -> value.receivedTime
      "parent" -> value.parent
      "request" -> value.request
      "combined" -> value.combined
      "role" -> value.role
      "feature" -> value.feature
      "collection" -> value.collection
      "processing" -> value.processing
      "container" -> value.container
      "condition" -> value.condition
      "note" -> value.note
      else -> null
    }
  }
}

internal object SpecimenFeatureElements :
  TypeElements(
    "Specimen.feature",
    listOf("id", "extension", "modifierExtension", "type", "description"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Specimen.Feature
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "description" -> value.description
      else -> null
    }
  }
}

internal object SpecimenCollectionElements :
  TypeElements(
    "Specimen.collection",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "collector",
      "collected",
      "duration",
      "quantity",
      "method",
      "device",
      "procedure",
      "bodySite",
      "fastingStatus",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Specimen.Collection
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "collector" -> value.collector
      "collected" -> value.collected
      "duration" -> value.duration
      "quantity" -> value.quantity
      "method" -> value.method
      "device" -> value.device
      "procedure" -> value.procedure
      "bodySite" -> value.bodySite
      "fastingStatus" -> value.fastingStatus
      else -> null
    }
  }
}

internal object SpecimenProcessingElements :
  TypeElements(
    "Specimen.processing",
    listOf("id", "extension", "modifierExtension", "description", "method", "additive", "time"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Specimen.Processing
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "description" -> value.description
      "method" -> value.method
      "additive" -> value.additive
      "time" -> value.time
      else -> null
    }
  }
}

internal object SpecimenContainerElements :
  TypeElements(
    "Specimen.container",
    listOf("id", "extension", "modifierExtension", "device", "location", "specimenQuantity"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Specimen.Container
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "device" -> value.device
      "location" -> value.location
      "specimenQuantity" -> value.specimenQuantity
      else -> null
    }
  }
}
