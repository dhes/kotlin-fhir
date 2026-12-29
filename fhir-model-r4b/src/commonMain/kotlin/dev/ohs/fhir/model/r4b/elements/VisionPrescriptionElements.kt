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

import dev.ohs.fhir.model.r4b.TypeElements
import dev.ohs.fhir.model.r4b.VisionPrescription
import kotlin.Any
import kotlin.String

internal object VisionPrescriptionElements :
  TypeElements(
    "VisionPrescription",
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
      "created",
      "patient",
      "encounter",
      "dateWritten",
      "prescriber",
      "lensSpecification",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as VisionPrescription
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
      "created" -> value.created
      "patient" -> value.patient
      "encounter" -> value.encounter
      "dateWritten" -> value.dateWritten
      "prescriber" -> value.prescriber
      "lensSpecification" -> value.lensSpecification
      else -> null
    }
  }
}

internal object VisionPrescriptionLensSpecificationElements :
  TypeElements(
    "VisionPrescription.lensSpecification",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "product",
      "eye",
      "sphere",
      "cylinder",
      "axis",
      "prism",
      "add",
      "power",
      "backCurve",
      "diameter",
      "duration",
      "color",
      "brand",
      "note",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as VisionPrescription.LensSpecification
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "product" -> value.product
      "eye" -> value.eye
      "sphere" -> value.sphere
      "cylinder" -> value.cylinder
      "axis" -> value.axis
      "prism" -> value.prism
      "add" -> value.add
      "power" -> value.power
      "backCurve" -> value.backCurve
      "diameter" -> value.diameter
      "duration" -> value.duration
      "color" -> value.color
      "brand" -> value.brand
      "note" -> value.note
      else -> null
    }
  }
}

internal object VisionPrescriptionLensSpecificationPrismElements :
  TypeElements(
    "VisionPrescription.lensSpecification.prism",
    listOf("id", "extension", "modifierExtension", "amount", "base"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as VisionPrescription.LensSpecification.Prism
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "amount" -> value.amount
      "base" -> value.base
      else -> null
    }
  }
}
