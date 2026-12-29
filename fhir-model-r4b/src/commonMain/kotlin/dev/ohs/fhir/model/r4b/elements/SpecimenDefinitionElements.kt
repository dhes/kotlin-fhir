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

import dev.ohs.fhir.model.r4b.SpecimenDefinition
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object SpecimenDefinitionElements :
  TypeElements(
    "SpecimenDefinition",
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
      "typeCollected",
      "patientPreparation",
      "timeAspect",
      "collection",
      "typeTested",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SpecimenDefinition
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
      "typeCollected" -> value.typeCollected
      "patientPreparation" -> value.patientPreparation
      "timeAspect" -> value.timeAspect
      "collection" -> value.collection
      "typeTested" -> value.typeTested
      else -> null
    }
  }
}

internal object SpecimenDefinitionTypeTestedElements :
  TypeElements(
    "SpecimenDefinition.typeTested",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "isDerived",
      "type",
      "preference",
      "container",
      "requirement",
      "retentionTime",
      "rejectionCriterion",
      "handling",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SpecimenDefinition.TypeTested
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "isDerived" -> value.isDerived
      "type" -> value.type
      "preference" -> value.preference
      "container" -> value.container
      "requirement" -> value.requirement
      "retentionTime" -> value.retentionTime
      "rejectionCriterion" -> value.rejectionCriterion
      "handling" -> value.handling
      else -> null
    }
  }
}

internal object SpecimenDefinitionTypeTestedContainerElements :
  TypeElements(
    "SpecimenDefinition.typeTested.container",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "material",
      "type",
      "cap",
      "description",
      "capacity",
      "minimumVolume",
      "additive",
      "preparation",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SpecimenDefinition.TypeTested.Container
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "material" -> value.material
      "type" -> value.type
      "cap" -> value.cap
      "description" -> value.description
      "capacity" -> value.capacity
      "minimumVolume" -> value.minimumVolume
      "additive" -> value.additive
      "preparation" -> value.preparation
      else -> null
    }
  }
}

internal object SpecimenDefinitionTypeTestedContainerAdditiveElements :
  TypeElements(
    "SpecimenDefinition.typeTested.container.additive",
    listOf("id", "extension", "modifierExtension", "additive"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SpecimenDefinition.TypeTested.Container.Additive
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "additive" -> value.additive
      else -> null
    }
  }
}

internal object SpecimenDefinitionTypeTestedHandlingElements :
  TypeElements(
    "SpecimenDefinition.typeTested.handling",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "temperatureQualifier",
      "temperatureRange",
      "maxDuration",
      "instruction",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SpecimenDefinition.TypeTested.Handling
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "temperatureQualifier" -> value.temperatureQualifier
      "temperatureRange" -> value.temperatureRange
      "maxDuration" -> value.maxDuration
      "instruction" -> value.instruction
      else -> null
    }
  }
}
