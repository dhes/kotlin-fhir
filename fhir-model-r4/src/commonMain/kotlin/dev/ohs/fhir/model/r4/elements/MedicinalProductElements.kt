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

import dev.ohs.fhir.model.r4.MedicinalProduct
import dev.ohs.fhir.model.r4.TypeElements
import kotlin.Any
import kotlin.String

internal object MedicinalProductElements :
  TypeElements(
    "MedicinalProduct",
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
      "domain",
      "combinedPharmaceuticalDoseForm",
      "legalStatusOfSupply",
      "additionalMonitoringIndicator",
      "specialMeasures",
      "paediatricUseIndicator",
      "productClassification",
      "marketingStatus",
      "pharmaceuticalProduct",
      "packagedMedicinalProduct",
      "attachedDocument",
      "masterFile",
      "contact",
      "clinicalTrial",
      "name",
      "crossReference",
      "manufacturingBusinessOperation",
      "specialDesignation",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicinalProduct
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
      "domain" -> value.domain
      "combinedPharmaceuticalDoseForm" -> value.combinedPharmaceuticalDoseForm
      "legalStatusOfSupply" -> value.legalStatusOfSupply
      "additionalMonitoringIndicator" -> value.additionalMonitoringIndicator
      "specialMeasures" -> value.specialMeasures
      "paediatricUseIndicator" -> value.paediatricUseIndicator
      "productClassification" -> value.productClassification
      "marketingStatus" -> value.marketingStatus
      "pharmaceuticalProduct" -> value.pharmaceuticalProduct
      "packagedMedicinalProduct" -> value.packagedMedicinalProduct
      "attachedDocument" -> value.attachedDocument
      "masterFile" -> value.masterFile
      "contact" -> value.contact
      "clinicalTrial" -> value.clinicalTrial
      "name" -> value.name
      "crossReference" -> value.crossReference
      "manufacturingBusinessOperation" -> value.manufacturingBusinessOperation
      "specialDesignation" -> value.specialDesignation
      else -> null
    }
  }
}

internal object MedicinalProductNameElements :
  TypeElements(
    "MedicinalProduct.name",
    listOf("id", "extension", "modifierExtension", "productName", "namePart", "countryLanguage"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicinalProduct.Name
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "productName" -> value.productName
      "namePart" -> value.namePart
      "countryLanguage" -> value.countryLanguage
      else -> null
    }
  }
}

internal object MedicinalProductNameNamePartElements :
  TypeElements(
    "MedicinalProduct.name.namePart",
    listOf("id", "extension", "modifierExtension", "part", "type"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicinalProduct.Name.NamePart
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "part" -> value.part
      "type" -> value.type
      else -> null
    }
  }
}

internal object MedicinalProductNameCountryLanguageElements :
  TypeElements(
    "MedicinalProduct.name.countryLanguage",
    listOf("id", "extension", "modifierExtension", "country", "jurisdiction", "language"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicinalProduct.Name.CountryLanguage
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "country" -> value.country
      "jurisdiction" -> value.jurisdiction
      "language" -> value.language
      else -> null
    }
  }
}

internal object MedicinalProductManufacturingBusinessOperationElements :
  TypeElements(
    "MedicinalProduct.manufacturingBusinessOperation",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "operationType",
      "authorisationReferenceNumber",
      "effectiveDate",
      "confidentialityIndicator",
      "manufacturer",
      "regulator",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicinalProduct.ManufacturingBusinessOperation
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "operationType" -> value.operationType
      "authorisationReferenceNumber" -> value.authorisationReferenceNumber
      "effectiveDate" -> value.effectiveDate
      "confidentialityIndicator" -> value.confidentialityIndicator
      "manufacturer" -> value.manufacturer
      "regulator" -> value.regulator
      else -> null
    }
  }
}

internal object MedicinalProductSpecialDesignationElements :
  TypeElements(
    "MedicinalProduct.specialDesignation",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "identifier",
      "type",
      "intendedUse",
      "indication",
      "status",
      "date",
      "species",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicinalProduct.SpecialDesignation
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "identifier" -> value.identifier
      "type" -> value.type
      "intendedUse" -> value.intendedUse
      "indication" -> value.indication
      "status" -> value.status
      "date" -> value.date
      "species" -> value.species
      else -> null
    }
  }
}
