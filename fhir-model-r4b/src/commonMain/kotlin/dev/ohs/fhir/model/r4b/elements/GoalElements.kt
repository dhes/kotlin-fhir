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

import dev.ohs.fhir.model.r4b.Goal
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object GoalElements :
  TypeElements(
    "Goal",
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
      "lifecycleStatus",
      "achievementStatus",
      "category",
      "priority",
      "description",
      "subject",
      "start",
      "target",
      "statusDate",
      "statusReason",
      "expressedBy",
      "addresses",
      "note",
      "outcomeCode",
      "outcomeReference",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Goal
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
      "lifecycleStatus" -> value.lifecycleStatus
      "achievementStatus" -> value.achievementStatus
      "category" -> value.category
      "priority" -> value.priority
      "description" -> value.description
      "subject" -> value.subject
      "start" -> value.start
      "target" -> value.target
      "statusDate" -> value.statusDate
      "statusReason" -> value.statusReason
      "expressedBy" -> value.expressedBy
      "addresses" -> value.addresses
      "note" -> value.note
      "outcomeCode" -> value.outcomeCode
      "outcomeReference" -> value.outcomeReference
      else -> null
    }
  }
}

internal object GoalTargetElements :
  TypeElements(
    "Goal.target",
    listOf("id", "extension", "modifierExtension", "measure", "detail", "due"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Goal.Target
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "measure" -> value.measure
      "detail" -> value.detail
      "due" -> value.due
      else -> null
    }
  }
}
