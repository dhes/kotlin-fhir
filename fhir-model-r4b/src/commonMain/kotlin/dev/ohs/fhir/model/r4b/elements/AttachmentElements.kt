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

import dev.ohs.fhir.model.r4b.Attachment
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object AttachmentElements :
  TypeElements(
    "Attachment",
    listOf(
      "id",
      "extension",
      "contentType",
      "language",
      "data",
      "url",
      "size",
      "hash",
      "title",
      "creation",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Attachment
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "contentType" -> value.contentType
      "language" -> value.language
      "data" -> value.`data`
      "url" -> value.url
      "size" -> value.size
      "hash" -> value.hash
      "title" -> value.title
      "creation" -> value.creation
      else -> null
    }
  }
}
