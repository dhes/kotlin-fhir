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

import dev.ohs.fhir.model.r5.SubstancePolymer
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object SubstancePolymerElements :
  TypeElements(
    "SubstancePolymer",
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
      "class",
      "geometry",
      "copolymerConnectivity",
      "modification",
      "monomerSet",
      "repeat",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstancePolymer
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
      "class" -> value.`class`
      "geometry" -> value.geometry
      "copolymerConnectivity" -> value.copolymerConnectivity
      "modification" -> value.modification
      "monomerSet" -> value.monomerSet
      "repeat" -> value.repeat
      else -> null
    }
  }
}

internal object SubstancePolymerMonomerSetElements :
  TypeElements(
    "SubstancePolymer.monomerSet",
    listOf("id", "extension", "modifierExtension", "ratioType", "startingMaterial"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstancePolymer.MonomerSet
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "ratioType" -> value.ratioType
      "startingMaterial" -> value.startingMaterial
      else -> null
    }
  }
}

internal object SubstancePolymerMonomerSetStartingMaterialElements :
  TypeElements(
    "SubstancePolymer.monomerSet.startingMaterial",
    listOf("id", "extension", "modifierExtension", "code", "category", "isDefining", "amount"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstancePolymer.MonomerSet.StartingMaterial
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "category" -> value.category
      "isDefining" -> value.isDefining
      "amount" -> value.amount
      else -> null
    }
  }
}

internal object SubstancePolymerRepeatElements :
  TypeElements(
    "SubstancePolymer.repeat",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "averageMolecularFormula",
      "repeatUnitAmountType",
      "repeatUnit",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstancePolymer.Repeat
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "averageMolecularFormula" -> value.averageMolecularFormula
      "repeatUnitAmountType" -> value.repeatUnitAmountType
      "repeatUnit" -> value.repeatUnit
      else -> null
    }
  }
}

internal object SubstancePolymerRepeatRepeatUnitElements :
  TypeElements(
    "SubstancePolymer.repeat.repeatUnit",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "unit",
      "orientation",
      "amount",
      "degreeOfPolymerisation",
      "structuralRepresentation",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstancePolymer.Repeat.RepeatUnit
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "unit" -> value.unit
      "orientation" -> value.orientation
      "amount" -> value.amount
      "degreeOfPolymerisation" -> value.degreeOfPolymerisation
      "structuralRepresentation" -> value.structuralRepresentation
      else -> null
    }
  }
}

internal object SubstancePolymerRepeatRepeatUnitDegreeOfPolymerisationElements :
  TypeElements(
    "SubstancePolymer.repeat.repeatUnit.degreeOfPolymerisation",
    listOf("id", "extension", "modifierExtension", "type", "average", "low", "high"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstancePolymer.Repeat.RepeatUnit.DegreeOfPolymerisation
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "average" -> value.average
      "low" -> value.low
      "high" -> value.high
      else -> null
    }
  }
}

internal object SubstancePolymerRepeatRepeatUnitStructuralRepresentationElements :
  TypeElements(
    "SubstancePolymer.repeat.repeatUnit.structuralRepresentation",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "type",
      "representation",
      "format",
      "attachment",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstancePolymer.Repeat.RepeatUnit.StructuralRepresentation
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "representation" -> value.representation
      "format" -> value.format
      "attachment" -> value.attachment
      else -> null
    }
  }
}
