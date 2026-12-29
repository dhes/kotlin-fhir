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

import dev.ohs.fhir.model.r5.BodyStructure
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object BodyStructureElements :
  TypeElements(
    "BodyStructure",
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
      "active",
      "morphology",
      "includedStructure",
      "excludedStructure",
      "description",
      "image",
      "patient",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as BodyStructure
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
      "active" -> value.active
      "morphology" -> value.morphology
      "includedStructure" -> value.includedStructure
      "excludedStructure" -> value.excludedStructure
      "description" -> value.description
      "image" -> value.image
      "patient" -> value.patient
      else -> null
    }
  }
}

internal object BodyStructureIncludedStructureElements :
  TypeElements(
    "BodyStructure.includedStructure",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "structure",
      "laterality",
      "bodyLandmarkOrientation",
      "spatialReference",
      "qualifier",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as BodyStructure.IncludedStructure
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "structure" -> value.structure
      "laterality" -> value.laterality
      "bodyLandmarkOrientation" -> value.bodyLandmarkOrientation
      "spatialReference" -> value.spatialReference
      "qualifier" -> value.qualifier
      else -> null
    }
  }
}

internal object BodyStructureIncludedStructureBodyLandmarkOrientationElements :
  TypeElements(
    "BodyStructure.includedStructure.bodyLandmarkOrientation",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "landmarkDescription",
      "clockFacePosition",
      "distanceFromLandmark",
      "surfaceOrientation",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as BodyStructure.IncludedStructure.BodyLandmarkOrientation
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "landmarkDescription" -> value.landmarkDescription
      "clockFacePosition" -> value.clockFacePosition
      "distanceFromLandmark" -> value.distanceFromLandmark
      "surfaceOrientation" -> value.surfaceOrientation
      else -> null
    }
  }
}

internal object BodyStructureIncludedStructureBodyLandmarkOrientationDistanceFromLandmarkElements :
  TypeElements(
    "BodyStructure.includedStructure.bodyLandmarkOrientation.distanceFromLandmark",
    listOf("id", "extension", "modifierExtension", "device", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as BodyStructure.IncludedStructure.BodyLandmarkOrientation.DistanceFromLandmark
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "device" -> value.device
      "value" -> value.`value`
      else -> null
    }
  }
}
