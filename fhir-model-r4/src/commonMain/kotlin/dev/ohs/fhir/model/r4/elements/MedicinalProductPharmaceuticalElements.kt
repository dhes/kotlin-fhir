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

import dev.ohs.fhir.model.r4.MedicinalProductPharmaceutical
import dev.ohs.fhir.model.r4.TypeElements
import kotlin.Any
import kotlin.String

internal object MedicinalProductPharmaceuticalElements :
  TypeElements(
    "MedicinalProductPharmaceutical",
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
      "administrableDoseForm",
      "unitOfPresentation",
      "ingredient",
      "device",
      "characteristics",
      "routeOfAdministration",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicinalProductPharmaceutical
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
      "administrableDoseForm" -> value.administrableDoseForm
      "unitOfPresentation" -> value.unitOfPresentation
      "ingredient" -> value.ingredient
      "device" -> value.device
      "characteristics" -> value.characteristics
      "routeOfAdministration" -> value.routeOfAdministration
      else -> null
    }
  }
}

internal object MedicinalProductPharmaceuticalCharacteristicsElements :
  TypeElements(
    "MedicinalProductPharmaceutical.characteristics",
    listOf("id", "extension", "modifierExtension", "code", "status"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicinalProductPharmaceutical.Characteristics
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "status" -> value.status
      else -> null
    }
  }
}

internal object MedicinalProductPharmaceuticalRouteOfAdministrationElements :
  TypeElements(
    "MedicinalProductPharmaceutical.routeOfAdministration",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "code",
      "firstDose",
      "maxSingleDose",
      "maxDosePerDay",
      "maxDosePerTreatmentPeriod",
      "maxTreatmentPeriod",
      "targetSpecies",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicinalProductPharmaceutical.RouteOfAdministration
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "firstDose" -> value.firstDose
      "maxSingleDose" -> value.maxSingleDose
      "maxDosePerDay" -> value.maxDosePerDay
      "maxDosePerTreatmentPeriod" -> value.maxDosePerTreatmentPeriod
      "maxTreatmentPeriod" -> value.maxTreatmentPeriod
      "targetSpecies" -> value.targetSpecies
      else -> null
    }
  }
}

internal object MedicinalProductPharmaceuticalRouteOfAdministrationTargetSpeciesElements :
  TypeElements(
    "MedicinalProductPharmaceutical.routeOfAdministration.targetSpecies",
    listOf("id", "extension", "modifierExtension", "code", "withdrawalPeriod"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicinalProductPharmaceutical.RouteOfAdministration.TargetSpecies
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "withdrawalPeriod" -> value.withdrawalPeriod
      else -> null
    }
  }
}

internal object MedicinalProductPharmaceuticalRouteOfAdministrationTargetSpeciesWithdrawalPeriodElements :
  TypeElements(
    "MedicinalProductPharmaceutical.routeOfAdministration.targetSpecies.withdrawalPeriod",
    listOf("id", "extension", "modifierExtension", "tissue", "value", "supportingInformation"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MedicinalProductPharmaceutical.RouteOfAdministration.TargetSpecies.WithdrawalPeriod
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "tissue" -> value.tissue
      "value" -> value.`value`
      "supportingInformation" -> value.supportingInformation
      else -> null
    }
  }
}
