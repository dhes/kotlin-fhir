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

import dev.ohs.fhir.model.r5.SubstanceDefinition
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object SubstanceDefinitionElements :
  TypeElements(
    "SubstanceDefinition",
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
      "version",
      "status",
      "classification",
      "domain",
      "grade",
      "description",
      "informationSource",
      "note",
      "manufacturer",
      "supplier",
      "moiety",
      "characterization",
      "property",
      "referenceInformation",
      "molecularWeight",
      "structure",
      "code",
      "name",
      "relationship",
      "nucleicAcid",
      "polymer",
      "protein",
      "sourceMaterial",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceDefinition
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
      "version" -> value.version
      "status" -> value.status
      "classification" -> value.classification
      "domain" -> value.domain
      "grade" -> value.grade
      "description" -> value.description
      "informationSource" -> value.informationSource
      "note" -> value.note
      "manufacturer" -> value.manufacturer
      "supplier" -> value.supplier
      "moiety" -> value.moiety
      "characterization" -> value.characterization
      "property" -> value.`property`
      "referenceInformation" -> value.referenceInformation
      "molecularWeight" -> value.molecularWeight
      "structure" -> value.structure
      "code" -> value.code
      "name" -> value.name
      "relationship" -> value.relationship
      "nucleicAcid" -> value.nucleicAcid
      "polymer" -> value.polymer
      "protein" -> value.protein
      "sourceMaterial" -> value.sourceMaterial
      else -> null
    }
  }
}

internal object SubstanceDefinitionMoietyElements :
  TypeElements(
    "SubstanceDefinition.moiety",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "role",
      "identifier",
      "name",
      "stereochemistry",
      "opticalActivity",
      "molecularFormula",
      "amount",
      "measurementType",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceDefinition.Moiety
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "role" -> value.role
      "identifier" -> value.identifier
      "name" -> value.name
      "stereochemistry" -> value.stereochemistry
      "opticalActivity" -> value.opticalActivity
      "molecularFormula" -> value.molecularFormula
      "amount" -> value.amount
      "measurementType" -> value.measurementType
      else -> null
    }
  }
}

internal object SubstanceDefinitionCharacterizationElements :
  TypeElements(
    "SubstanceDefinition.characterization",
    listOf("id", "extension", "modifierExtension", "technique", "form", "description", "file"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceDefinition.Characterization
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "technique" -> value.technique
      "form" -> value.form
      "description" -> value.description
      "file" -> value.`file`
      else -> null
    }
  }
}

internal object SubstanceDefinitionPropertyElements :
  TypeElements(
    "SubstanceDefinition.property",
    listOf("id", "extension", "modifierExtension", "type", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceDefinition.Property
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "value" -> value.`value`
      else -> null
    }
  }
}

internal object SubstanceDefinitionMolecularWeightElements :
  TypeElements(
    "SubstanceDefinition.molecularWeight",
    listOf("id", "extension", "modifierExtension", "method", "type", "amount"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceDefinition.MolecularWeight
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "method" -> value.method
      "type" -> value.type
      "amount" -> value.amount
      else -> null
    }
  }
}

internal object SubstanceDefinitionStructureElements :
  TypeElements(
    "SubstanceDefinition.structure",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "stereochemistry",
      "opticalActivity",
      "molecularFormula",
      "molecularFormulaByMoiety",
      "molecularWeight",
      "technique",
      "sourceDocument",
      "representation",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceDefinition.Structure
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "stereochemistry" -> value.stereochemistry
      "opticalActivity" -> value.opticalActivity
      "molecularFormula" -> value.molecularFormula
      "molecularFormulaByMoiety" -> value.molecularFormulaByMoiety
      "molecularWeight" -> value.molecularWeight
      "technique" -> value.technique
      "sourceDocument" -> value.sourceDocument
      "representation" -> value.representation
      else -> null
    }
  }
}

internal object SubstanceDefinitionStructureRepresentationElements :
  TypeElements(
    "SubstanceDefinition.structure.representation",
    listOf("id", "extension", "modifierExtension", "type", "representation", "format", "document"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceDefinition.Structure.Representation
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "representation" -> value.representation
      "format" -> value.format
      "document" -> value.document
      else -> null
    }
  }
}

internal object SubstanceDefinitionCodeElements :
  TypeElements(
    "SubstanceDefinition.code",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "code",
      "status",
      "statusDate",
      "note",
      "source",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceDefinition.Code
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "status" -> value.status
      "statusDate" -> value.statusDate
      "note" -> value.note
      "source" -> value.source
      else -> null
    }
  }
}

internal object SubstanceDefinitionNameElements :
  TypeElements(
    "SubstanceDefinition.name",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "name",
      "type",
      "status",
      "preferred",
      "language",
      "domain",
      "jurisdiction",
      "synonym",
      "translation",
      "official",
      "source",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceDefinition.Name
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "name" -> value.name
      "type" -> value.type
      "status" -> value.status
      "preferred" -> value.preferred
      "language" -> value.language
      "domain" -> value.domain
      "jurisdiction" -> value.jurisdiction
      "synonym" -> value.synonym
      "translation" -> value.translation
      "official" -> value.official
      "source" -> value.source
      else -> null
    }
  }
}

internal object SubstanceDefinitionNameOfficialElements :
  TypeElements(
    "SubstanceDefinition.name.official",
    listOf("id", "extension", "modifierExtension", "authority", "status", "date"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceDefinition.Name.Official
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "authority" -> value.authority
      "status" -> value.status
      "date" -> value.date
      else -> null
    }
  }
}

internal object SubstanceDefinitionRelationshipElements :
  TypeElements(
    "SubstanceDefinition.relationship",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "substanceDefinition",
      "type",
      "isDefining",
      "amount",
      "ratioHighLimitAmount",
      "comparator",
      "source",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceDefinition.Relationship
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "substanceDefinition" -> value.substanceDefinition
      "type" -> value.type
      "isDefining" -> value.isDefining
      "amount" -> value.amount
      "ratioHighLimitAmount" -> value.ratioHighLimitAmount
      "comparator" -> value.comparator
      "source" -> value.source
      else -> null
    }
  }
}

internal object SubstanceDefinitionSourceMaterialElements :
  TypeElements(
    "SubstanceDefinition.sourceMaterial",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "type",
      "genus",
      "species",
      "part",
      "countryOfOrigin",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceDefinition.SourceMaterial
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "genus" -> value.genus
      "species" -> value.species
      "part" -> value.part
      "countryOfOrigin" -> value.countryOfOrigin
      else -> null
    }
  }
}
