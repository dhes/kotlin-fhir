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

import dev.ohs.fhir.model.r5.SubstanceNucleicAcid
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object SubstanceNucleicAcidElements :
  TypeElements(
    "SubstanceNucleicAcid",
    listOf(
      "id",
      "meta",
      "implicitRules",
      "language",
      "text",
      "contained",
      "extension",
      "modifierExtension",
      "sequenceType",
      "numberOfSubunits",
      "areaOfHybridisation",
      "oligoNucleotideType",
      "subunit",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceNucleicAcid
    return when (name) {
      "id" -> value.id
      "meta" -> value.meta
      "implicitRules" -> value.implicitRules
      "language" -> value.language
      "text" -> value.text
      "contained" -> value.contained
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "sequenceType" -> value.sequenceType
      "numberOfSubunits" -> value.numberOfSubunits
      "areaOfHybridisation" -> value.areaOfHybridisation
      "oligoNucleotideType" -> value.oligoNucleotideType
      "subunit" -> value.subunit
      else -> null
    }
  }
}

internal object SubstanceNucleicAcidSubunitElements :
  TypeElements(
    "SubstanceNucleicAcid.subunit",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "subunit",
      "sequence",
      "length",
      "sequenceAttachment",
      "fivePrime",
      "threePrime",
      "linkage",
      "sugar",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceNucleicAcid.Subunit
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "subunit" -> value.subunit
      "sequence" -> value.sequence
      "length" -> value.length
      "sequenceAttachment" -> value.sequenceAttachment
      "fivePrime" -> value.fivePrime
      "threePrime" -> value.threePrime
      "linkage" -> value.linkage
      "sugar" -> value.sugar
      else -> null
    }
  }
}

internal object SubstanceNucleicAcidSubunitLinkageElements :
  TypeElements(
    "SubstanceNucleicAcid.subunit.linkage",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "connectivity",
      "identifier",
      "name",
      "residueSite",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceNucleicAcid.Subunit.Linkage
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "connectivity" -> value.connectivity
      "identifier" -> value.identifier
      "name" -> value.name
      "residueSite" -> value.residueSite
      else -> null
    }
  }
}

internal object SubstanceNucleicAcidSubunitSugarElements :
  TypeElements(
    "SubstanceNucleicAcid.subunit.sugar",
    listOf("id", "extension", "modifierExtension", "identifier", "name", "residueSite"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceNucleicAcid.Subunit.Sugar
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "identifier" -> value.identifier
      "name" -> value.name
      "residueSite" -> value.residueSite
      else -> null
    }
  }
}
