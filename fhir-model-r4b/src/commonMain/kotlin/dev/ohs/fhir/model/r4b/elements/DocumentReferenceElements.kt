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

import dev.ohs.fhir.model.r4b.DocumentReference
import dev.ohs.fhir.model.r4b.TypeElements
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
      "masterIdentifier",
      "identifier",
      "status",
      "docStatus",
      "type",
      "category",
      "subject",
      "date",
      "author",
      "authenticator",
      "custodian",
      "relatesTo",
      "description",
      "securityLabel",
      "content",
      "context",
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
      "masterIdentifier" -> value.masterIdentifier
      "identifier" -> value.identifier
      "status" -> value.status
      "docStatus" -> value.docStatus
      "type" -> value.type
      "category" -> value.category
      "subject" -> value.subject
      "date" -> value.date
      "author" -> value.author
      "authenticator" -> value.authenticator
      "custodian" -> value.custodian
      "relatesTo" -> value.relatesTo
      "description" -> value.description
      "securityLabel" -> value.securityLabel
      "content" -> value.content
      "context" -> value.context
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
    listOf("id", "extension", "modifierExtension", "attachment", "format"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DocumentReference.Content
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "attachment" -> value.attachment
      "format" -> value.format
      else -> null
    }
  }
}

internal object DocumentReferenceContextElements :
  TypeElements(
    "DocumentReference.context",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "encounter",
      "event",
      "period",
      "facilityType",
      "practiceSetting",
      "sourcePatientInfo",
      "related",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DocumentReference.Context
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "encounter" -> value.encounter
      "event" -> value.event
      "period" -> value.period
      "facilityType" -> value.facilityType
      "practiceSetting" -> value.practiceSetting
      "sourcePatientInfo" -> value.sourcePatientInfo
      "related" -> value.related
      else -> null
    }
  }
}
