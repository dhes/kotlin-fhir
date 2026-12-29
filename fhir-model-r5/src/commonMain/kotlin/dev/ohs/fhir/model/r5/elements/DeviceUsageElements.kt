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

import dev.ohs.fhir.model.r5.DeviceUsage
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object DeviceUsageElements :
  TypeElements(
    "DeviceUsage",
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
      "basedOn",
      "status",
      "category",
      "patient",
      "derivedFrom",
      "context",
      "timing",
      "dateAsserted",
      "usageStatus",
      "usageReason",
      "adherence",
      "informationSource",
      "device",
      "reason",
      "bodySite",
      "note",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DeviceUsage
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
      "basedOn" -> value.basedOn
      "status" -> value.status
      "category" -> value.category
      "patient" -> value.patient
      "derivedFrom" -> value.derivedFrom
      "context" -> value.context
      "timing" -> value.timing
      "dateAsserted" -> value.dateAsserted
      "usageStatus" -> value.usageStatus
      "usageReason" -> value.usageReason
      "adherence" -> value.adherence
      "informationSource" -> value.informationSource
      "device" -> value.device
      "reason" -> value.reason
      "bodySite" -> value.bodySite
      "note" -> value.note
      else -> null
    }
  }
}

internal object DeviceUsageAdherenceElements :
  TypeElements(
    "DeviceUsage.adherence",
    listOf("id", "extension", "modifierExtension", "code", "reason"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DeviceUsage.Adherence
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "reason" -> value.reason
      else -> null
    }
  }
}
