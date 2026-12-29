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

import dev.ohs.fhir.model.r4b.ObservationDefinition
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object ObservationDefinitionElements :
  TypeElements(
    "ObservationDefinition",
    listOf(
      "id",
      "meta",
      "implicitRules",
      "language",
      "text",
      "contained",
      "extension",
      "modifierExtension",
      "category",
      "code",
      "identifier",
      "permittedDataType",
      "multipleResultsAllowed",
      "method",
      "preferredReportName",
      "quantitativeDetails",
      "qualifiedInterval",
      "validCodedValueSet",
      "normalCodedValueSet",
      "abnormalCodedValueSet",
      "criticalCodedValueSet",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ObservationDefinition
    return when (name) {
      "id" -> value.id
      "meta" -> value.meta
      "implicitRules" -> value.implicitRules
      "language" -> value.language
      "text" -> value.text
      "contained" -> value.contained
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "category" -> value.category
      "code" -> value.code
      "identifier" -> value.identifier
      "permittedDataType" -> value.permittedDataType
      "multipleResultsAllowed" -> value.multipleResultsAllowed
      "method" -> value.method
      "preferredReportName" -> value.preferredReportName
      "quantitativeDetails" -> value.quantitativeDetails
      "qualifiedInterval" -> value.qualifiedInterval
      "validCodedValueSet" -> value.validCodedValueSet
      "normalCodedValueSet" -> value.normalCodedValueSet
      "abnormalCodedValueSet" -> value.abnormalCodedValueSet
      "criticalCodedValueSet" -> value.criticalCodedValueSet
      else -> null
    }
  }
}

internal object ObservationDefinitionQuantitativeDetailsElements :
  TypeElements(
    "ObservationDefinition.quantitativeDetails",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "customaryUnit",
      "unit",
      "conversionFactor",
      "decimalPrecision",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ObservationDefinition.QuantitativeDetails
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "customaryUnit" -> value.customaryUnit
      "unit" -> value.unit
      "conversionFactor" -> value.conversionFactor
      "decimalPrecision" -> value.decimalPrecision
      else -> null
    }
  }
}

internal object ObservationDefinitionQualifiedIntervalElements :
  TypeElements(
    "ObservationDefinition.qualifiedInterval",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "category",
      "range",
      "context",
      "appliesTo",
      "gender",
      "age",
      "gestationalAge",
      "condition",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ObservationDefinition.QualifiedInterval
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "category" -> value.category
      "range" -> value.range
      "context" -> value.context
      "appliesTo" -> value.appliesTo
      "gender" -> value.gender
      "age" -> value.age
      "gestationalAge" -> value.gestationalAge
      "condition" -> value.condition
      else -> null
    }
  }
}
