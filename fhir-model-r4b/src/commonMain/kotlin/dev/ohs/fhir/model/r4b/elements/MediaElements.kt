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

import dev.ohs.fhir.model.r4b.Media
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object MediaElements :
  TypeElements(
    "Media",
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
      "partOf",
      "status",
      "type",
      "modality",
      "view",
      "subject",
      "encounter",
      "created",
      "issued",
      "operator",
      "reasonCode",
      "bodySite",
      "deviceName",
      "device",
      "height",
      "width",
      "frames",
      "duration",
      "content",
      "note",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Media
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
      "partOf" -> value.partOf
      "status" -> value.status
      "type" -> value.type
      "modality" -> value.modality
      "view" -> value.view
      "subject" -> value.subject
      "encounter" -> value.encounter
      "created" -> value.created
      "issued" -> value.issued
      "operator" -> value.`operator`
      "reasonCode" -> value.reasonCode
      "bodySite" -> value.bodySite
      "deviceName" -> value.deviceName
      "device" -> value.device
      "height" -> value.height
      "width" -> value.width
      "frames" -> value.frames
      "duration" -> value.duration
      "content" -> value.content
      "note" -> value.note
      else -> null
    }
  }
}
