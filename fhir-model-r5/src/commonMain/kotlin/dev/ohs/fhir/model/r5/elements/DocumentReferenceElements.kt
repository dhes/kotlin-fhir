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

import dev.ohs.fhir.model.r5.DocumentReference
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object DocumentReferenceElements :
  TypeElements(
    "DocumentReference",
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
      "version",
      "basedOn",
      "status",
      "docStatus",
      "modality",
      "type",
      "category",
      "subject",
      "context",
      "event",
      "bodySite",
      "facilityType",
      "practiceSetting",
      "period",
      "date",
      "author",
      "attester",
      "custodian",
      "relatesTo",
      "description",
      "securityLabel",
      "content",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DocumentReference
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
      "version" -> value.version
      "basedOn" -> value.basedOn
      "status" -> value.status
      "docStatus" -> value.docStatus
      "modality" -> value.modality
      "type" -> value.type
      "category" -> value.category
      "subject" -> value.subject
      "context" -> value.context
      "event" -> value.event
      "bodySite" -> value.bodySite
      "facilityType" -> value.facilityType
      "practiceSetting" -> value.practiceSetting
      "period" -> value.period
      "date" -> value.date
      "author" -> value.author
      "attester" -> value.attester
      "custodian" -> value.custodian
      "relatesTo" -> value.relatesTo
      "description" -> value.description
      "securityLabel" -> value.securityLabel
      "content" -> value.content
      else -> null
    }
  }
}

internal object DocumentReferenceAttesterElements :
  TypeElements(
    "DocumentReference.attester",
    listOf("id", "extension", "modifierExtension", "mode", "time", "party"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DocumentReference.Attester
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "mode" -> value.mode
      "time" -> value.time
      "party" -> value.party
      else -> null
    }
  }
}

internal object DocumentReferenceRelatesToElements :
  TypeElements(
    "DocumentReference.relatesTo",
    listOf("id", "extension", "modifierExtension", "code", "target"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DocumentReference.RelatesTo
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "target" -> value.target
      else -> null
    }
  }
}

internal object DocumentReferenceContentElements :
  TypeElements(
    "DocumentReference.content",
    listOf("id", "extension", "modifierExtension", "attachment", "profile"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DocumentReference.Content
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "attachment" -> value.attachment
      "profile" -> value.profile
      else -> null
    }
  }
}

internal object DocumentReferenceContentProfileElements :
  TypeElements(
    "DocumentReference.content.profile",
    listOf("id", "extension", "modifierExtension", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DocumentReference.Content.Profile
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "value" -> value.`value`
      else -> null
    }
  }
}
