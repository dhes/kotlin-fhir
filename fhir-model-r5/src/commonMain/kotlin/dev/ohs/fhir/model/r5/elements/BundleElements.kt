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

import dev.ohs.fhir.model.r5.Bundle
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object BundleElements :
  TypeElements(
    "Bundle",
    listOf(
      "id",
      "meta",
      "implicitRules",
      "language",
      "identifier",
      "type",
      "timestamp",
      "total",
      "link",
      "entry",
      "signature",
      "issues",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Bundle
    return when (name) {
      "id" -> value.id
      "meta" -> value.meta
      "implicitRules" -> value.implicitRules
      "language" -> value.language
      "identifier" -> value.identifier
      "type" -> value.type
      "timestamp" -> value.timestamp
      "total" -> value.total
      "link" -> value.link
      "entry" -> value.entry
      "signature" -> value.signature
      "issues" -> value.issues
      else -> null
    }
  }
}

internal object BundleLinkElements :
  TypeElements("Bundle.link", listOf("id", "extension", "modifierExtension", "relation", "url")) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Bundle.Link
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "relation" -> value.relation
      "url" -> value.url
      else -> null
    }
  }
}

internal object BundleEntryElements :
  TypeElements(
    "Bundle.entry",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "link",
      "fullUrl",
      "resource",
      "search",
      "request",
      "response",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Bundle.Entry
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "link" -> value.link
      "fullUrl" -> value.fullUrl
      "resource" -> value.resource
      "search" -> value.search
      "request" -> value.request
      "response" -> value.response
      else -> null
    }
  }
}

internal object BundleEntrySearchElements :
  TypeElements(
    "Bundle.entry.search",
    listOf("id", "extension", "modifierExtension", "mode", "score"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Bundle.Entry.Search
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "mode" -> value.mode
      "score" -> value.score
      else -> null
    }
  }
}

internal object BundleEntryRequestElements :
  TypeElements(
    "Bundle.entry.request",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "method",
      "url",
      "ifNoneMatch",
      "ifModifiedSince",
      "ifMatch",
      "ifNoneExist",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Bundle.Entry.Request
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "method" -> value.method
      "url" -> value.url
      "ifNoneMatch" -> value.ifNoneMatch
      "ifModifiedSince" -> value.ifModifiedSince
      "ifMatch" -> value.ifMatch
      "ifNoneExist" -> value.ifNoneExist
      else -> null
    }
  }
}

internal object BundleEntryResponseElements :
  TypeElements(
    "Bundle.entry.response",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "status",
      "location",
      "etag",
      "lastModified",
      "outcome",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Bundle.Entry.Response
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "status" -> value.status
      "location" -> value.location
      "etag" -> value.etag
      "lastModified" -> value.lastModified
      "outcome" -> value.outcome
      else -> null
    }
  }
}
