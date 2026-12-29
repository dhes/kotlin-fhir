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

import dev.ohs.fhir.model.r4.SubstanceSpecification
import dev.ohs.fhir.model.r4.TypeElements
import kotlin.Any
import kotlin.String

internal object SubstanceSpecificationElements :
  TypeElements(
    "SubstanceSpecification",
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
      "type",
      "status",
      "domain",
      "description",
      "source",
      "comment",
      "moiety",
      "property",
      "referenceInformation",
      "structure",
      "code",
      "name",
      "molecularWeight",
      "relationship",
      "nucleicAcid",
      "polymer",
      "protein",
      "sourceMaterial",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceSpecification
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
      "type" -> value.type
      "status" -> value.status
      "domain" -> value.domain
      "description" -> value.description
      "source" -> value.source
      "comment" -> value.comment
      "moiety" -> value.moiety
      "property" -> value.`property`
      "referenceInformation" -> value.referenceInformation
      "structure" -> value.structure
      "code" -> value.code
      "name" -> value.name
      "molecularWeight" -> value.molecularWeight
      "relationship" -> value.relationship
      "nucleicAcid" -> value.nucleicAcid
      "polymer" -> value.polymer
      "protein" -> value.protein
      "sourceMaterial" -> value.sourceMaterial
      else -> null
    }
  }
}

internal object SubstanceSpecificationMoietyElements :
  TypeElements(
    "SubstanceSpecification.moiety",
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
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceSpecification.Moiety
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
      else -> null
    }
  }
}

internal object SubstanceSpecificationPropertyElements :
  TypeElements(
    "SubstanceSpecification.property",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "category",
      "code",
      "parameters",
      "definingSubstance",
      "amount",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceSpecification.Property
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "category" -> value.category
      "code" -> value.code
      "parameters" -> value.parameters
      "definingSubstance" -> value.definingSubstance
      "amount" -> value.amount
      else -> null
    }
  }
}

internal object SubstanceSpecificationStructureElements :
  TypeElements(
    "SubstanceSpecification.structure",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "stereochemistry",
      "opticalActivity",
      "molecularFormula",
      "molecularFormulaByMoiety",
      "isotope",
      "molecularWeight",
      "source",
      "representation",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceSpecification.Structure
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "stereochemistry" -> value.stereochemistry
      "opticalActivity" -> value.opticalActivity
      "molecularFormula" -> value.molecularFormula
      "molecularFormulaByMoiety" -> value.molecularFormulaByMoiety
      "isotope" -> value.isotope
      "molecularWeight" -> value.molecularWeight
      "source" -> value.source
      "representation" -> value.representation
      else -> null
    }
  }
}

internal object SubstanceSpecificationStructureIsotopeElements :
  TypeElements(
    "SubstanceSpecification.structure.isotope",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "identifier",
      "name",
      "substitution",
      "halfLife",
      "molecularWeight",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceSpecification.Structure.Isotope
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "identifier" -> value.identifier
      "name" -> value.name
      "substitution" -> value.substitution
      "halfLife" -> value.halfLife
      "molecularWeight" -> value.molecularWeight
      else -> null
    }
  }
}

internal object SubstanceSpecificationStructureIsotopeMolecularWeightElements :
  TypeElements(
    "SubstanceSpecification.structure.isotope.molecularWeight",
    listOf("id", "extension", "modifierExtension", "method", "type", "amount"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceSpecification.Structure.Isotope.MolecularWeight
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

internal object SubstanceSpecificationStructureRepresentationElements :
  TypeElements(
    "SubstanceSpecification.structure.representation",
    listOf("id", "extension", "modifierExtension", "type", "representation", "attachment"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceSpecification.Structure.Representation
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "representation" -> value.representation
      "attachment" -> value.attachment
      else -> null
    }
  }
}

internal object SubstanceSpecificationCodeElements :
  TypeElements(
    "SubstanceSpecification.code",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "code",
      "status",
      "statusDate",
      "comment",
      "source",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceSpecification.Code
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "status" -> value.status
      "statusDate" -> value.statusDate
      "comment" -> value.comment
      "source" -> value.source
      else -> null
    }
  }
}

internal object SubstanceSpecificationNameElements :
  TypeElements(
    "SubstanceSpecification.name",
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
    value as SubstanceSpecification.Name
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

internal object SubstanceSpecificationNameOfficialElements :
  TypeElements(
    "SubstanceSpecification.name.official",
    listOf("id", "extension", "modifierExtension", "authority", "status", "date"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceSpecification.Name.Official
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

internal object SubstanceSpecificationRelationshipElements :
  TypeElements(
    "SubstanceSpecification.relationship",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "substance",
      "relationship",
      "isDefining",
      "amount",
      "amountRatioLowLimit",
      "amountType",
      "source",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceSpecification.Relationship
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "substance" -> value.substance
      "relationship" -> value.relationship
      "isDefining" -> value.isDefining
      "amount" -> value.amount
      "amountRatioLowLimit" -> value.amountRatioLowLimit
      "amountType" -> value.amountType
      "source" -> value.source
      else -> null
    }
  }
}
