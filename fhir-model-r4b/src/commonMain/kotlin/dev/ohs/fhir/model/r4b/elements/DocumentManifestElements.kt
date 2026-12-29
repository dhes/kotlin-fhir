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

import dev.ohs.fhir.model.r4b.DocumentManifest
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object DocumentManifestElements :
  TypeElements(
    "DocumentManifest",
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
      "type",
      "subject",
      "created",
      "author",
      "recipient",
      "source",
      "description",
      "content",
      "related",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DocumentManifest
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
      "type" -> value.type
      "subject" -> value.subject
      "created" -> value.created
      "author" -> value.author
      "recipient" -> value.recipient
      "source" -> value.source
      "description" -> value.description
      "content" -> value.content
      "related" -> value.related
      else -> null
    }
  }
}

internal object DocumentManifestRelatedElements :
  TypeElements(
    "DocumentManifest.related",
    listOf("id", "extension", "modifierExtension", "identifier", "ref"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as DocumentManifest.Related
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "identifier" -> value.identifier
      "ref" -> value.ref
      else -> null
    }
  }
}
