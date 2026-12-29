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

import dev.ohs.fhir.model.r4b.Meta
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object MetaElements :
  TypeElements(
    "Meta",
    listOf("id", "extension", "versionId", "lastUpdated", "source", "profile", "security", "tag"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Meta
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "versionId" -> value.versionId
      "lastUpdated" -> value.lastUpdated
      "source" -> value.source
      "profile" -> value.profile
      "security" -> value.security
      "tag" -> value.tag
      else -> null
    }
  }
}
