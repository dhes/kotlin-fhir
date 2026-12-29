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

import dev.ohs.fhir.model.r5.ImagingSelection
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object ImagingSelectionElements :
  TypeElements(
    "ImagingSelection",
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
      "status",
      "subject",
      "issued",
      "performer",
      "basedOn",
      "category",
      "code",
      "studyUid",
      "derivedFrom",
      "endpoint",
      "seriesUid",
      "seriesNumber",
      "frameOfReferenceUid",
      "bodySite",
      "focus",
      "instance",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ImagingSelection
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
      "status" -> value.status
      "subject" -> value.subject
      "issued" -> value.issued
      "performer" -> value.performer
      "basedOn" -> value.basedOn
      "category" -> value.category
      "code" -> value.code
      "studyUid" -> value.studyUid
      "derivedFrom" -> value.derivedFrom
      "endpoint" -> value.endpoint
      "seriesUid" -> value.seriesUid
      "seriesNumber" -> value.seriesNumber
      "frameOfReferenceUid" -> value.frameOfReferenceUid
      "bodySite" -> value.bodySite
      "focus" -> value.focus
      "instance" -> value.instance
      else -> null
    }
  }
}

internal object ImagingSelectionPerformerElements :
  TypeElements(
    "ImagingSelection.performer",
    listOf("id", "extension", "modifierExtension", "function", "actor"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ImagingSelection.Performer
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "function" -> value.function
      "actor" -> value.actor
      else -> null
    }
  }
}

internal object ImagingSelectionInstanceElements :
  TypeElements(
    "ImagingSelection.instance",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "uid",
      "number",
      "sopClass",
      "subset",
      "imageRegion2D",
      "imageRegion3D",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ImagingSelection.Instance
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "uid" -> value.uid
      "number" -> value.number
      "sopClass" -> value.sopClass
      "subset" -> value.subset
      "imageRegion2D" -> value.imageRegion2D
      "imageRegion3D" -> value.imageRegion3D
      else -> null
    }
  }
}

internal object ImagingSelectionInstanceImageRegion2DElements :
  TypeElements(
    "ImagingSelection.instance.imageRegion2D",
    listOf("id", "extension", "modifierExtension", "regionType", "coordinate"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ImagingSelection.Instance.ImageRegion2D
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "regionType" -> value.regionType
      "coordinate" -> value.coordinate
      else -> null
    }
  }
}

internal object ImagingSelectionInstanceImageRegion3DElements :
  TypeElements(
    "ImagingSelection.instance.imageRegion3D",
    listOf("id", "extension", "modifierExtension", "regionType", "coordinate"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ImagingSelection.Instance.ImageRegion3D
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "regionType" -> value.regionType
      "coordinate" -> value.coordinate
      else -> null
    }
  }
}
