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

import dev.ohs.fhir.model.r4b.MedicinalProductDefinition
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object MedicinalProductDefinitionElements :
  TypeElements(
    "MedicinalProductDefinition",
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
      "version",
      "status",
      "statusDate",
      "description",
      "combinedPharmaceuticalDoseForm",
      "route",
      "indication",
      "legalStatusOfSupply",
      "additionalMonitoringIndicator",
      "specialMeasures",
      "pediatricUseIndicator",
      "classification",
      "marketingStatus",
      "packagedMedicinalProduct",
      "ingredient",
      "impurity",
      "attachedDocument",
      "masterFile",
      "contact",
      "clinicalTrial",
      "code",
      "name",
      "crossReference",
      "operation",
      "characteristic",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicinalProductDefinition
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
      "version" -> value.version
      "status" -> value.status
      "statusDate" -> value.statusDate
      "description" -> value.description
      "combinedPharmaceuticalDoseForm" -> value.combinedPharmaceuticalDoseForm
      "route" -> value.route
      "indication" -> value.indication
      "legalStatusOfSupply" -> value.legalStatusOfSupply
      "additionalMonitoringIndicator" -> value.additionalMonitoringIndicator
      "specialMeasures" -> value.specialMeasures
      "pediatricUseIndicator" -> value.pediatricUseIndicator
      "classification" -> value.classification
      "marketingStatus" -> value.marketingStatus
      "packagedMedicinalProduct" -> value.packagedMedicinalProduct
      "ingredient" -> value.ingredient
      "impurity" -> value.impurity
      "attachedDocument" -> value.attachedDocument
      "masterFile" -> value.masterFile
      "contact" -> value.contact
      "clinicalTrial" -> value.clinicalTrial
      "code" -> value.code
      "name" -> value.name
      "crossReference" -> value.crossReference
      "operation" -> value.operation
      "characteristic" -> value.characteristic
      else -> null
    }
  }
}

internal object MedicinalProductDefinitionContactElements :
  TypeElements(
    "MedicinalProductDefinition.contact",
    listOf("id", "extension", "modifierExtension", "type", "contact"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicinalProductDefinition.Contact
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "contact" -> value.contact
      else -> null
    }
  }
}

internal object MedicinalProductDefinitionNameElements :
  TypeElements(
    "MedicinalProductDefinition.name",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "productName",
      "type",
      "namePart",
      "countryLanguage",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicinalProductDefinition.Name
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "productName" -> value.productName
      "type" -> value.type
      "namePart" -> value.namePart
      "countryLanguage" -> value.countryLanguage
      else -> null
    }
  }
}

internal object MedicinalProductDefinitionNameNamePartElements :
  TypeElements(
    "MedicinalProductDefinition.name.namePart",
    listOf("id", "extension", "modifierExtension", "part", "type"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicinalProductDefinition.Name.NamePart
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

internal object MedicinalProductDefinitionNameCountryLanguageElements :
  TypeElements(
    "MedicinalProductDefinition.name.countryLanguage",
    listOf("id", "extension", "modifierExtension", "country", "jurisdiction", "language"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicinalProductDefinition.Name.CountryLanguage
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

internal object MedicinalProductDefinitionCrossReferenceElements :
  TypeElements(
    "MedicinalProductDefinition.crossReference",
    listOf("id", "extension", "modifierExtension", "product", "type"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicinalProductDefinition.CrossReference
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "product" -> value.product
      "type" -> value.type
      else -> null
    }
  }
}

internal object MedicinalProductDefinitionOperationElements :
  TypeElements(
    "MedicinalProductDefinition.operation",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "type",
      "effectiveDate",
      "organization",
      "confidentialityIndicator",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicinalProductDefinition.Operation
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "effectiveDate" -> value.effectiveDate
      "organization" -> value.organization
      "confidentialityIndicator" -> value.confidentialityIndicator
      else -> null
    }
  }
}

internal object MedicinalProductDefinitionCharacteristicElements :
  TypeElements(
    "MedicinalProductDefinition.characteristic",
    listOf("id", "extension", "modifierExtension", "type", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicinalProductDefinition.Characteristic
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
