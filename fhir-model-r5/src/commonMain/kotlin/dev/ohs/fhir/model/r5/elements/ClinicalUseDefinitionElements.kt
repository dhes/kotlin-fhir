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

import dev.ohs.fhir.model.r5.ClinicalUseDefinition
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object ClinicalUseDefinitionElements :
  TypeElements(
    "ClinicalUseDefinition",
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
      "category",
      "subject",
      "status",
      "contraindication",
      "indication",
      "interaction",
      "population",
      "library",
      "undesirableEffect",
      "warning",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ClinicalUseDefinition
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
      "category" -> value.category
      "subject" -> value.subject
      "status" -> value.status
      "contraindication" -> value.contraindication
      "indication" -> value.indication
      "interaction" -> value.interaction
      "population" -> value.population
      "library" -> value.library
      "undesirableEffect" -> value.undesirableEffect
      "warning" -> value.warning
      else -> null
    }
  }
}

internal object ClinicalUseDefinitionContraindicationElements :
  TypeElements(
    "ClinicalUseDefinition.contraindication",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "diseaseSymptomProcedure",
      "diseaseStatus",
      "comorbidity",
      "indication",
      "applicability",
      "otherTherapy",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ClinicalUseDefinition.Contraindication
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "diseaseSymptomProcedure" -> value.diseaseSymptomProcedure
      "diseaseStatus" -> value.diseaseStatus
      "comorbidity" -> value.comorbidity
      "indication" -> value.indication
      "applicability" -> value.applicability
      "otherTherapy" -> value.otherTherapy
      else -> null
    }
  }
}

internal object ClinicalUseDefinitionContraindicationOtherTherapyElements :
  TypeElements(
    "ClinicalUseDefinition.contraindication.otherTherapy",
    listOf("id", "extension", "modifierExtension", "relationshipType", "treatment"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ClinicalUseDefinition.Contraindication.OtherTherapy
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "relationshipType" -> value.relationshipType
      "treatment" -> value.treatment
      else -> null
    }
  }
}

internal object ClinicalUseDefinitionIndicationElements :
  TypeElements(
    "ClinicalUseDefinition.indication",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "diseaseSymptomProcedure",
      "diseaseStatus",
      "comorbidity",
      "intendedEffect",
      "duration",
      "undesirableEffect",
      "applicability",
      "otherTherapy",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ClinicalUseDefinition.Indication
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "diseaseSymptomProcedure" -> value.diseaseSymptomProcedure
      "diseaseStatus" -> value.diseaseStatus
      "comorbidity" -> value.comorbidity
      "intendedEffect" -> value.intendedEffect
      "duration" -> value.duration
      "undesirableEffect" -> value.undesirableEffect
      "applicability" -> value.applicability
      "otherTherapy" -> value.otherTherapy
      else -> null
    }
  }
}

internal object ClinicalUseDefinitionInteractionElements :
  TypeElements(
    "ClinicalUseDefinition.interaction",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "interactant",
      "type",
      "effect",
      "incidence",
      "management",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ClinicalUseDefinition.Interaction
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "interactant" -> value.interactant
      "type" -> value.type
      "effect" -> value.effect
      "incidence" -> value.incidence
      "management" -> value.management
      else -> null
    }
  }
}

internal object ClinicalUseDefinitionInteractionInteractantElements :
  TypeElements(
    "ClinicalUseDefinition.interaction.interactant",
    listOf("id", "extension", "modifierExtension", "item"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ClinicalUseDefinition.Interaction.Interactant
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "item" -> value.item
      else -> null
    }
  }
}

internal object ClinicalUseDefinitionUndesirableEffectElements :
  TypeElements(
    "ClinicalUseDefinition.undesirableEffect",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "symptomConditionEffect",
      "classification",
      "frequencyOfOccurrence",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ClinicalUseDefinition.UndesirableEffect
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "symptomConditionEffect" -> value.symptomConditionEffect
      "classification" -> value.classification
      "frequencyOfOccurrence" -> value.frequencyOfOccurrence
      else -> null
    }
  }
}

internal object ClinicalUseDefinitionWarningElements :
  TypeElements(
    "ClinicalUseDefinition.warning",
    listOf("id", "extension", "modifierExtension", "description", "code"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ClinicalUseDefinition.Warning
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "description" -> value.description
      "code" -> value.code
      else -> null
    }
  }
}
