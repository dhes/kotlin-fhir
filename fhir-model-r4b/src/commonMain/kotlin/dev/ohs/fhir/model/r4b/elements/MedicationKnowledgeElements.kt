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

import dev.ohs.fhir.model.r4b.MedicationKnowledge
import dev.ohs.fhir.model.r4b.TypeElements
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
      "code",
      "status",
      "manufacturer",
      "doseForm",
      "amount",
      "synonym",
      "relatedMedicationKnowledge",
      "associatedMedication",
      "productType",
      "monograph",
      "ingredient",
      "preparationInstruction",
      "intendedRoute",
      "cost",
      "monitoringProgram",
      "administrationGuidelines",
      "medicineClassification",
      "packaging",
      "drugCharacteristic",
      "contraindication",
      "regulatory",
      "kinetics",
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
      "code" -> value.code
      "status" -> value.status
      "manufacturer" -> value.manufacturer
      "doseForm" -> value.doseForm
      "amount" -> value.amount
      "synonym" -> value.synonym
      "relatedMedicationKnowledge" -> value.relatedMedicationKnowledge
      "associatedMedication" -> value.associatedMedication
      "productType" -> value.productType
      "monograph" -> value.monograph
      "ingredient" -> value.ingredient
      "preparationInstruction" -> value.preparationInstruction
      "intendedRoute" -> value.intendedRoute
      "cost" -> value.cost
      "monitoringProgram" -> value.monitoringProgram
      "administrationGuidelines" -> value.administrationGuidelines
      "medicineClassification" -> value.medicineClassification
      "packaging" -> value.packaging
      "drugCharacteristic" -> value.drugCharacteristic
      "contraindication" -> value.contraindication
      "regulatory" -> value.regulatory
      "kinetics" -> value.kinetics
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

internal object MedicationKnowledgeIngredientElements :
  TypeElements(
    "MedicationKnowledge.ingredient",
    listOf("id", "extension", "modifierExtension", "item", "isActive", "strength"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationKnowledge.Ingredient
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "item" -> value.item
      "isActive" -> value.isActive
      "strength" -> value.strength
      else -> null
    }
  }
}

internal object MedicationKnowledgeCostElements :
  TypeElements(
    "MedicationKnowledge.cost",
    listOf("id", "extension", "modifierExtension", "type", "source", "cost"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationKnowledge.Cost
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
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

internal object MedicationKnowledgeAdministrationGuidelinesElements :
  TypeElements(
    "MedicationKnowledge.administrationGuidelines",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "dosage",
      "indication",
      "patientCharacteristics",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationKnowledge.AdministrationGuidelines
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "dosage" -> value.dosage
      "indication" -> value.indication
      "patientCharacteristics" -> value.patientCharacteristics
      else -> null
    }
  }
}

internal object MedicationKnowledgeAdministrationGuidelinesDosageElements :
  TypeElements(
    "MedicationKnowledge.administrationGuidelines.dosage",
    listOf("id", "extension", "modifierExtension", "type", "dosage"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationKnowledge.AdministrationGuidelines.Dosage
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

internal object MedicationKnowledgeAdministrationGuidelinesPatientCharacteristicsElements :
  TypeElements(
    "MedicationKnowledge.administrationGuidelines.patientCharacteristics",
    listOf("id", "extension", "modifierExtension", "characteristic", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationKnowledge.AdministrationGuidelines.PatientCharacteristics
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "characteristic" -> value.characteristic
      "value" -> value.`value`
      else -> null
    }
  }
}

internal object MedicationKnowledgeMedicineClassificationElements :
  TypeElements(
    "MedicationKnowledge.medicineClassification",
    listOf("id", "extension", "modifierExtension", "type", "classification"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationKnowledge.MedicineClassification
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "classification" -> value.classification
      else -> null
    }
  }
}

internal object MedicationKnowledgePackagingElements :
  TypeElements(
    "MedicationKnowledge.packaging",
    listOf("id", "extension", "modifierExtension", "type", "quantity"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationKnowledge.Packaging
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "quantity" -> value.quantity
      else -> null
    }
  }
}

internal object MedicationKnowledgeDrugCharacteristicElements :
  TypeElements(
    "MedicationKnowledge.drugCharacteristic",
    listOf("id", "extension", "modifierExtension", "type", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationKnowledge.DrugCharacteristic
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

internal object MedicationKnowledgeRegulatoryScheduleElements :
  TypeElements(
    "MedicationKnowledge.regulatory.schedule",
    listOf("id", "extension", "modifierExtension", "schedule"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationKnowledge.Regulatory.Schedule
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "schedule" -> value.schedule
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

internal object MedicationKnowledgeKineticsElements :
  TypeElements(
    "MedicationKnowledge.kinetics",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "areaUnderCurve",
      "lethalDose50",
      "halfLifePeriod",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicationKnowledge.Kinetics
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "areaUnderCurve" -> value.areaUnderCurve
      "lethalDose50" -> value.lethalDose50
      "halfLifePeriod" -> value.halfLifePeriod
      else -> null
    }
  }
}
