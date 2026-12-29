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

import dev.ohs.fhir.model.r5.ArtifactAssessment
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object ArtifactAssessmentElements :
  TypeElements(
    "ArtifactAssessment",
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
      "title",
      "citeAs",
      "date",
      "copyright",
      "approvalDate",
      "lastReviewDate",
      "artifact",
      "content",
      "workflowStatus",
      "disposition",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ArtifactAssessment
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
      "title" -> value.title
      "citeAs" -> value.citeAs
      "date" -> value.date
      "copyright" -> value.copyright
      "approvalDate" -> value.approvalDate
      "lastReviewDate" -> value.lastReviewDate
      "artifact" -> value.artifact
      "content" -> value.content
      "workflowStatus" -> value.workflowStatus
      "disposition" -> value.disposition
      else -> null
    }
  }
}

internal object ArtifactAssessmentContentElements :
  TypeElements(
    "ArtifactAssessment.content",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "informationType",
      "summary",
      "type",
      "classifier",
      "quantity",
      "author",
      "path",
      "relatedArtifact",
      "freeToShare",
      "component",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ArtifactAssessment.Content
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "informationType" -> value.informationType
      "summary" -> value.summary
      "type" -> value.type
      "classifier" -> value.classifier
      "quantity" -> value.quantity
      "author" -> value.author
      "path" -> value.path
      "relatedArtifact" -> value.relatedArtifact
      "freeToShare" -> value.freeToShare
      "component" -> value.component
      else -> null
    }
  }
}
