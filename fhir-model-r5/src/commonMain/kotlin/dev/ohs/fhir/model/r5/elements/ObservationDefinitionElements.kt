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

import dev.ohs.fhir.model.r5.ObservationDefinition
import dev.ohs.fhir.model.r5.TypeElements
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
      "url",
      "identifier",
      "version",
      "versionAlgorithm",
      "name",
      "title",
      "status",
      "experimental",
      "date",
      "publisher",
      "contact",
      "description",
      "useContext",
      "jurisdiction",
      "purpose",
      "copyright",
      "copyrightLabel",
      "approvalDate",
      "lastReviewDate",
      "effectivePeriod",
      "derivedFromCanonical",
      "derivedFromUri",
      "subject",
      "performerType",
      "category",
      "code",
      "permittedDataType",
      "multipleResultsAllowed",
      "bodySite",
      "method",
      "specimen",
      "device",
      "preferredReportName",
      "permittedUnit",
      "qualifiedValue",
      "hasMember",
      "component",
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
      "url" -> value.url
      "identifier" -> value.identifier
      "version" -> value.version
      "versionAlgorithm" -> value.versionAlgorithm
      "name" -> value.name
      "title" -> value.title
      "status" -> value.status
      "experimental" -> value.experimental
      "date" -> value.date
      "publisher" -> value.publisher
      "contact" -> value.contact
      "description" -> value.description
      "useContext" -> value.useContext
      "jurisdiction" -> value.jurisdiction
      "purpose" -> value.purpose
      "copyright" -> value.copyright
      "copyrightLabel" -> value.copyrightLabel
      "approvalDate" -> value.approvalDate
      "lastReviewDate" -> value.lastReviewDate
      "effectivePeriod" -> value.effectivePeriod
      "derivedFromCanonical" -> value.derivedFromCanonical
      "derivedFromUri" -> value.derivedFromUri
      "subject" -> value.subject
      "performerType" -> value.performerType
      "category" -> value.category
      "code" -> value.code
      "permittedDataType" -> value.permittedDataType
      "multipleResultsAllowed" -> value.multipleResultsAllowed
      "bodySite" -> value.bodySite
      "method" -> value.method
      "specimen" -> value.specimen
      "device" -> value.device
      "preferredReportName" -> value.preferredReportName
      "permittedUnit" -> value.permittedUnit
      "qualifiedValue" -> value.qualifiedValue
      "hasMember" -> value.hasMember
      "component" -> value.component
      else -> null
    }
  }
}

internal object ObservationDefinitionQualifiedValueElements :
  TypeElements(
    "ObservationDefinition.qualifiedValue",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "context",
      "appliesTo",
      "gender",
      "age",
      "gestationalAge",
      "condition",
      "rangeCategory",
      "range",
      "validCodedValueSet",
      "normalCodedValueSet",
      "abnormalCodedValueSet",
      "criticalCodedValueSet",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ObservationDefinition.QualifiedValue
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "context" -> value.context
      "appliesTo" -> value.appliesTo
      "gender" -> value.gender
      "age" -> value.age
      "gestationalAge" -> value.gestationalAge
      "condition" -> value.condition
      "rangeCategory" -> value.rangeCategory
      "range" -> value.range
      "validCodedValueSet" -> value.validCodedValueSet
      "normalCodedValueSet" -> value.normalCodedValueSet
      "abnormalCodedValueSet" -> value.abnormalCodedValueSet
      "criticalCodedValueSet" -> value.criticalCodedValueSet
      else -> null
    }
  }
}

internal object ObservationDefinitionComponentElements :
  TypeElements(
    "ObservationDefinition.component",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "code",
      "permittedDataType",
      "permittedUnit",
      "qualifiedValue",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ObservationDefinition.Component
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "permittedDataType" -> value.permittedDataType
      "permittedUnit" -> value.permittedUnit
      "qualifiedValue" -> value.qualifiedValue
      else -> null
    }
  }
}
