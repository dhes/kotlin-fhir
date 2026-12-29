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

import dev.ohs.fhir.model.r5.Questionnaire
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object QuestionnaireElements :
  TypeElements(
    "Questionnaire",
    listOf(
      "id",
      "meta",
      "implicitRules",
      "language",
      "text",
      "contained",
      "extension",
      "modifierExtension",
      "url",
      "identifier",
      "version",
      "versionAlgorithm",
      "name",
      "title",
      "derivedFrom",
      "status",
      "experimental",
      "subjectType",
      "date",
      "publisher",
      "contact",
      "description",
      "useContext",
      "jurisdiction",
      "purpose",
      "copyright",
      "copyrightLabel",
      "approvalDate",
      "lastReviewDate",
      "effectivePeriod",
      "code",
      "item",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Questionnaire
    return when (name) {
      "id" -> value.id
      "meta" -> value.meta
      "implicitRules" -> value.implicitRules
      "language" -> value.language
      "text" -> value.text
      "contained" -> value.contained
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "url" -> value.url
      "identifier" -> value.identifier
      "version" -> value.version
      "versionAlgorithm" -> value.versionAlgorithm
      "name" -> value.name
      "title" -> value.title
      "derivedFrom" -> value.derivedFrom
      "status" -> value.status
      "experimental" -> value.experimental
      "subjectType" -> value.subjectType
      "date" -> value.date
      "publisher" -> value.publisher
      "contact" -> value.contact
      "description" -> value.description
      "useContext" -> value.useContext
      "jurisdiction" -> value.jurisdiction
      "purpose" -> value.purpose
      "copyright" -> value.copyright
      "copyrightLabel" -> value.copyrightLabel
      "approvalDate" -> value.approvalDate
      "lastReviewDate" -> value.lastReviewDate
      "effectivePeriod" -> value.effectivePeriod
      "code" -> value.code
      "item" -> value.item
      else -> null
    }
  }
}

internal object QuestionnaireItemElements :
  TypeElements(
    "Questionnaire.item",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "linkId",
      "definition",
      "code",
      "prefix",
      "text",
      "type",
      "enableWhen",
      "enableBehavior",
      "disabledDisplay",
      "required",
      "repeats",
      "readOnly",
      "maxLength",
      "answerConstraint",
      "answerValueSet",
      "answerOption",
      "initial",
      "item",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Questionnaire.Item
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "linkId" -> value.linkId
      "definition" -> value.definition
      "code" -> value.code
      "prefix" -> value.prefix
      "text" -> value.text
      "type" -> value.type
      "enableWhen" -> value.enableWhen
      "enableBehavior" -> value.enableBehavior
      "disabledDisplay" -> value.disabledDisplay
      "required" -> value.required
      "repeats" -> value.repeats
      "readOnly" -> value.readOnly
      "maxLength" -> value.maxLength
      "answerConstraint" -> value.answerConstraint
      "answerValueSet" -> value.answerValueSet
      "answerOption" -> value.answerOption
      "initial" -> value.initial
      "item" -> value.item
      else -> null
    }
  }
}

internal object QuestionnaireItemEnableWhenElements :
  TypeElements(
    "Questionnaire.item.enableWhen",
    listOf("id", "extension", "modifierExtension", "question", "operator", "answer"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Questionnaire.Item.EnableWhen
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "question" -> value.question
      "operator" -> value.`operator`
      "answer" -> value.answer
      else -> null
    }
  }
}

internal object QuestionnaireItemAnswerOptionElements :
  TypeElements(
    "Questionnaire.item.answerOption",
    listOf("id", "extension", "modifierExtension", "value", "initialSelected"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Questionnaire.Item.AnswerOption
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "value" -> value.`value`
      "initialSelected" -> value.initialSelected
      else -> null
    }
  }
}

internal object QuestionnaireItemInitialElements :
  TypeElements(
    "Questionnaire.item.initial",
    listOf("id", "extension", "modifierExtension", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Questionnaire.Item.Initial
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "value" -> value.`value`
      else -> null
    }
  }
}
