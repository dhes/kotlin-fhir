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

package dev.ohs.fhir.model.r4.elements

import dev.ohs.fhir.model.r4.SubstanceSourceMaterial
import dev.ohs.fhir.model.r4.TypeElements
import kotlin.Any
import kotlin.String

internal object SubstanceSourceMaterialElements :
  TypeElements(
    "SubstanceSourceMaterial",
    listOf(
      "id",
      "meta",
      "implicitRules",
      "language",
      "text",
      "contained",
      "extension",
      "modifierExtension",
      "sourceMaterialClass",
      "sourceMaterialType",
      "sourceMaterialState",
      "organismId",
      "organismName",
      "parentSubstanceId",
      "parentSubstanceName",
      "countryOfOrigin",
      "geographicalLocation",
      "developmentStage",
      "fractionDescription",
      "organism",
      "partDescription",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceSourceMaterial
    return when (name) {
      "id" -> value.id
      "meta" -> value.meta
      "implicitRules" -> value.implicitRules
      "language" -> value.language
      "text" -> value.text
      "contained" -> value.contained
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "sourceMaterialClass" -> value.sourceMaterialClass
      "sourceMaterialType" -> value.sourceMaterialType
      "sourceMaterialState" -> value.sourceMaterialState
      "organismId" -> value.organismId
      "organismName" -> value.organismName
      "parentSubstanceId" -> value.parentSubstanceId
      "parentSubstanceName" -> value.parentSubstanceName
      "countryOfOrigin" -> value.countryOfOrigin
      "geographicalLocation" -> value.geographicalLocation
      "developmentStage" -> value.developmentStage
      "fractionDescription" -> value.fractionDescription
      "organism" -> value.organism
      "partDescription" -> value.partDescription
      else -> null
    }
  }
}

internal object SubstanceSourceMaterialFractionDescriptionElements :
  TypeElements(
    "SubstanceSourceMaterial.fractionDescription",
    listOf("id", "extension", "modifierExtension", "fraction", "materialType"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceSourceMaterial.FractionDescription
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "fraction" -> value.fraction
      "materialType" -> value.materialType
      else -> null
    }
  }
}

internal object SubstanceSourceMaterialOrganismElements :
  TypeElements(
    "SubstanceSourceMaterial.organism",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "family",
      "genus",
      "species",
      "intraspecificType",
      "intraspecificDescription",
      "author",
      "hybrid",
      "organismGeneral",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceSourceMaterial.Organism
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "family" -> value.family
      "genus" -> value.genus
      "species" -> value.species
      "intraspecificType" -> value.intraspecificType
      "intraspecificDescription" -> value.intraspecificDescription
      "author" -> value.author
      "hybrid" -> value.hybrid
      "organismGeneral" -> value.organismGeneral
      else -> null
    }
  }
}

internal object SubstanceSourceMaterialOrganismAuthorElements :
  TypeElements(
    "SubstanceSourceMaterial.organism.author",
    listOf("id", "extension", "modifierExtension", "authorType", "authorDescription"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceSourceMaterial.Organism.Author
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "authorType" -> value.authorType
      "authorDescription" -> value.authorDescription
      else -> null
    }
  }
}

internal object SubstanceSourceMaterialOrganismHybridElements :
  TypeElements(
    "SubstanceSourceMaterial.organism.hybrid",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "maternalOrganismId",
      "maternalOrganismName",
      "paternalOrganismId",
      "paternalOrganismName",
      "hybridType",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceSourceMaterial.Organism.Hybrid
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "maternalOrganismId" -> value.maternalOrganismId
      "maternalOrganismName" -> value.maternalOrganismName
      "paternalOrganismId" -> value.paternalOrganismId
      "paternalOrganismName" -> value.paternalOrganismName
      "hybridType" -> value.hybridType
      else -> null
    }
  }
}

internal object SubstanceSourceMaterialOrganismOrganismGeneralElements :
  TypeElements(
    "SubstanceSourceMaterial.organism.organismGeneral",
    listOf("id", "extension", "modifierExtension", "kingdom", "phylum", "class", "order"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceSourceMaterial.Organism.OrganismGeneral
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "kingdom" -> value.kingdom
      "phylum" -> value.phylum
      "class" -> value.`class`
      "order" -> value.order
      else -> null
    }
  }
}

internal object SubstanceSourceMaterialPartDescriptionElements :
  TypeElements(
    "SubstanceSourceMaterial.partDescription",
    listOf("id", "extension", "modifierExtension", "part", "partLocation"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceSourceMaterial.PartDescription
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "part" -> value.part
      "partLocation" -> value.partLocation
      else -> null
    }
  }
}
