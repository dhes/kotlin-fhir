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

import dev.ohs.fhir.model.r5.AdministrableProductDefinition
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object AdministrableProductDefinitionElements :
  TypeElements(
    "AdministrableProductDefinition",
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
      "status",
      "formOf",
      "administrableDoseForm",
      "unitOfPresentation",
      "producedFrom",
      "ingredient",
      "device",
      "description",
      "property",
      "routeOfAdministration",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as AdministrableProductDefinition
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
      "status" -> value.status
      "formOf" -> value.formOf
      "administrableDoseForm" -> value.administrableDoseForm
      "unitOfPresentation" -> value.unitOfPresentation
      "producedFrom" -> value.producedFrom
      "ingredient" -> value.ingredient
      "device" -> value.device
      "description" -> value.description
      "property" -> value.`property`
      "routeOfAdministration" -> value.routeOfAdministration
      else -> null
    }
  }
}

internal object AdministrableProductDefinitionPropertyElements :
  TypeElements(
    "AdministrableProductDefinition.property",
    listOf("id", "extension", "modifierExtension", "type", "value", "status"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as AdministrableProductDefinition.Property
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "value" -> value.`value`
      "status" -> value.status
      else -> null
    }
  }
}

internal object AdministrableProductDefinitionRouteOfAdministrationElements :
  TypeElements(
    "AdministrableProductDefinition.routeOfAdministration",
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
    value as AdministrableProductDefinition.RouteOfAdministration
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

internal object AdministrableProductDefinitionRouteOfAdministrationTargetSpeciesElements :
  TypeElements(
    "AdministrableProductDefinition.routeOfAdministration.targetSpecies",
    listOf("id", "extension", "modifierExtension", "code", "withdrawalPeriod"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as AdministrableProductDefinition.RouteOfAdministration.TargetSpecies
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

internal object AdministrableProductDefinitionRouteOfAdministrationTargetSpeciesWithdrawalPeriodElements :
  TypeElements(
    "AdministrableProductDefinition.routeOfAdministration.targetSpecies.withdrawalPeriod",
    listOf("id", "extension", "modifierExtension", "tissue", "value", "supportingInformation"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as AdministrableProductDefinition.RouteOfAdministration.TargetSpecies.WithdrawalPeriod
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
