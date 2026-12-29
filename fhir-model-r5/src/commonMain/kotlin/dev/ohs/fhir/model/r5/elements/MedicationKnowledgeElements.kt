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

import dev.ohs.fhir.model.r5.MedicationKnowledge
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object MedicationKnowledgeElements :
  TypeElements(
    "MedicationKnowledge",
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
      "code",
      "status",
      "author",
      "intendedJurisdiction",
      "name",
      "relatedMedicationKnowledge",
      "associatedMedication",
      "productType",
      "monograph",
      "preparationInstruction",
      "cost",
      "monitoringProgram",
      "indicationGuideline",
      "medicineClassification",
      "packaging",
      "clinicalUseIssue",
      "storageGuideline",
      "regulatory",
      "definitional",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationKnowledge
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
      "code" -> value.code
      "status" -> value.status
      "author" -> value.author
      "intendedJurisdiction" -> value.intendedJurisdiction
      "name" -> value.name
      "relatedMedicationKnowledge" -> value.relatedMedicationKnowledge
      "associatedMedication" -> value.associatedMedication
      "productType" -> value.productType
      "monograph" -> value.monograph
      "preparationInstruction" -> value.preparationInstruction
      "cost" -> value.cost
      "monitoringProgram" -> value.monitoringProgram
      "indicationGuideline" -> value.indicationGuideline
      "medicineClassification" -> value.medicineClassification
      "packaging" -> value.packaging
      "clinicalUseIssue" -> value.clinicalUseIssue
      "storageGuideline" -> value.storageGuideline
      "regulatory" -> value.regulatory
      "definitional" -> value.definitional
      else -> null
    }
  }
}

internal object MedicationKnowledgeRelatedMedicationKnowledgeElements :
  TypeElements(
    "MedicationKnowledge.relatedMedicationKnowledge",
    listOf("id", "extension", "modifierExtension", "type", "reference"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationKnowledge.RelatedMedicationKnowledge
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "reference" -> value.reference
      else -> null
    }
  }
}

internal object MedicationKnowledgeMonographElements :
  TypeElements(
    "MedicationKnowledge.monograph",
    listOf("id", "extension", "modifierExtension", "type", "source"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationKnowledge.Monograph
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "source" -> value.source
      else -> null
    }
  }
}

internal object MedicationKnowledgeCostElements :
  TypeElements(
    "MedicationKnowledge.cost",
    listOf("id", "extension", "modifierExtension", "effectiveDate", "type", "source", "cost"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationKnowledge.Cost
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "effectiveDate" -> value.effectiveDate
      "type" -> value.type
      "source" -> value.source
      "cost" -> value.cost
      else -> null
    }
  }
}

internal object MedicationKnowledgeMonitoringProgramElements :
  TypeElements(
    "MedicationKnowledge.monitoringProgram",
    listOf("id", "extension", "modifierExtension", "type", "name"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationKnowledge.MonitoringProgram
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "name" -> value.name
      else -> null
    }
  }
}

internal object MedicationKnowledgeIndicationGuidelineElements :
  TypeElements(
    "MedicationKnowledge.indicationGuideline",
    listOf("id", "extension", "modifierExtension", "indication", "dosingGuideline"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationKnowledge.IndicationGuideline
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "indication" -> value.indication
      "dosingGuideline" -> value.dosingGuideline
      else -> null
    }
  }
}

internal object MedicationKnowledgeIndicationGuidelineDosingGuidelineElements :
  TypeElements(
    "MedicationKnowledge.indicationGuideline.dosingGuideline",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "treatmentIntent",
      "dosage",
      "administrationTreatment",
      "patientCharacteristic",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationKnowledge.IndicationGuideline.DosingGuideline
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "treatmentIntent" -> value.treatmentIntent
      "dosage" -> value.dosage
      "administrationTreatment" -> value.administrationTreatment
      "patientCharacteristic" -> value.patientCharacteristic
      else -> null
    }
  }
}

internal object MedicationKnowledgeIndicationGuidelineDosingGuidelineDosageElements :
  TypeElements(
    "MedicationKnowledge.indicationGuideline.dosingGuideline.dosage",
    listOf("id", "extension", "modifierExtension", "type", "dosage"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationKnowledge.IndicationGuideline.DosingGuideline.Dosage
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "dosage" -> value.dosage
      else -> null
    }
  }
}

internal object MedicationKnowledgeIndicationGuidelineDosingGuidelinePatientCharacteristicElements :
  TypeElements(
    "MedicationKnowledge.indicationGuideline.dosingGuideline.patientCharacteristic",
    listOf("id", "extension", "modifierExtension", "type", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationKnowledge.IndicationGuideline.DosingGuideline.PatientCharacteristic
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

internal object MedicationKnowledgeMedicineClassificationElements :
  TypeElements(
    "MedicationKnowledge.medicineClassification",
    listOf("id", "extension", "modifierExtension", "type", "source", "classification"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationKnowledge.MedicineClassification
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "source" -> value.source
      "classification" -> value.classification
      else -> null
    }
  }
}

internal object MedicationKnowledgePackagingElements :
  TypeElements(
    "MedicationKnowledge.packaging",
    listOf("id", "extension", "modifierExtension", "cost", "packagedProduct"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationKnowledge.Packaging
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "cost" -> value.cost
      "packagedProduct" -> value.packagedProduct
      else -> null
    }
  }
}

internal object MedicationKnowledgeStorageGuidelineElements :
  TypeElements(
    "MedicationKnowledge.storageGuideline",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "reference",
      "note",
      "stabilityDuration",
      "environmentalSetting",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationKnowledge.StorageGuideline
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "reference" -> value.reference
      "note" -> value.note
      "stabilityDuration" -> value.stabilityDuration
      "environmentalSetting" -> value.environmentalSetting
      else -> null
    }
  }
}

internal object MedicationKnowledgeStorageGuidelineEnvironmentalSettingElements :
  TypeElements(
    "MedicationKnowledge.storageGuideline.environmentalSetting",
    listOf("id", "extension", "modifierExtension", "type", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationKnowledge.StorageGuideline.EnvironmentalSetting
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

internal object MedicationKnowledgeRegulatoryElements :
  TypeElements(
    "MedicationKnowledge.regulatory",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "regulatoryAuthority",
      "substitution",
      "schedule",
      "maxDispense",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationKnowledge.Regulatory
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "regulatoryAuthority" -> value.regulatoryAuthority
      "substitution" -> value.substitution
      "schedule" -> value.schedule
      "maxDispense" -> value.maxDispense
      else -> null
    }
  }
}

internal object MedicationKnowledgeRegulatorySubstitutionElements :
  TypeElements(
    "MedicationKnowledge.regulatory.substitution",
    listOf("id", "extension", "modifierExtension", "type", "allowed"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationKnowledge.Regulatory.Substitution
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "allowed" -> value.allowed
      else -> null
    }
  }
}

internal object MedicationKnowledgeRegulatoryMaxDispenseElements :
  TypeElements(
    "MedicationKnowledge.regulatory.maxDispense",
    listOf("id", "extension", "modifierExtension", "quantity", "period"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationKnowledge.Regulatory.MaxDispense
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "quantity" -> value.quantity
      "period" -> value.period
      else -> null
    }
  }
}

internal object MedicationKnowledgeDefinitionalElements :
  TypeElements(
    "MedicationKnowledge.definitional",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "definition",
      "doseForm",
      "intendedRoute",
      "ingredient",
      "drugCharacteristic",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationKnowledge.Definitional
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "definition" -> value.definition
      "doseForm" -> value.doseForm
      "intendedRoute" -> value.intendedRoute
      "ingredient" -> value.ingredient
      "drugCharacteristic" -> value.drugCharacteristic
      else -> null
    }
  }
}

internal object MedicationKnowledgeDefinitionalIngredientElements :
  TypeElements(
    "MedicationKnowledge.definitional.ingredient",
    listOf("id", "extension", "modifierExtension", "item", "type", "strength"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationKnowledge.Definitional.Ingredient
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "item" -> value.item
      "type" -> value.type
      "strength" -> value.strength
      else -> null
    }
  }
}

internal object MedicationKnowledgeDefinitionalDrugCharacteristicElements :
  TypeElements(
    "MedicationKnowledge.definitional.drugCharacteristic",
    listOf("id", "extension", "modifierExtension", "type", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationKnowledge.Definitional.DrugCharacteristic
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
