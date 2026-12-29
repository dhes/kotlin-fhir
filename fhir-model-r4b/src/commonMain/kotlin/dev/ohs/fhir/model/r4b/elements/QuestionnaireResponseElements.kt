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

import dev.ohs.fhir.model.r4b.QuestionnaireResponse
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object QuestionnaireResponseElements :
  TypeElements(
    "QuestionnaireResponse",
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
      "questionnaire",
      "status",
      "subject",
      "encounter",
      "authored",
      "author",
      "source",
      "item",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as QuestionnaireResponse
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
      "questionnaire" -> value.questionnaire
      "status" -> value.status
      "subject" -> value.subject
      "encounter" -> value.encounter
      "authored" -> value.authored
      "author" -> value.author
      "source" -> value.source
      "item" -> value.item
      else -> null
    }
  }
}

internal object QuestionnaireResponseItemElements :
  TypeElements(
    "QuestionnaireResponse.item",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "linkId",
      "definition",
      "text",
      "answer",
      "item",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as QuestionnaireResponse.Item
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "linkId" -> value.linkId
      "definition" -> value.definition
      "text" -> value.text
      "answer" -> value.answer
      "item" -> value.item
      else -> null
    }
  }
}

internal object QuestionnaireResponseItemAnswerElements :
  TypeElements(
    "QuestionnaireResponse.item.answer",
    listOf("id", "extension", "modifierExtension", "value", "item"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as QuestionnaireResponse.Item.Answer
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "value" -> value.`value`
      "item" -> value.item
      else -> null
    }
  }
}
