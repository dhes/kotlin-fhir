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

import dev.ohs.fhir.model.r5.Permission
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object PermissionElements :
  TypeElements(
    "Permission",
    listOf(
      "id",
      "meta",
      "implicitRules",
      "language",
      "text",
      "contained",
      "extension",
      "modifierExtension",
      "status",
      "asserter",
      "date",
      "validity",
      "justification",
      "combining",
      "rule",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Permission
    return when (name) {
      "id" -> value.id
      "meta" -> value.meta
      "implicitRules" -> value.implicitRules
      "language" -> value.language
      "text" -> value.text
      "contained" -> value.contained
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "status" -> value.status
      "asserter" -> value.asserter
      "date" -> value.date
      "validity" -> value.validity
      "justification" -> value.justification
      "combining" -> value.combining
      "rule" -> value.rule
      else -> null
    }
  }
}

internal object PermissionJustificationElements :
  TypeElements(
    "Permission.justification",
    listOf("id", "extension", "modifierExtension", "basis", "evidence"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Permission.Justification
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "basis" -> value.basis
      "evidence" -> value.evidence
      else -> null
    }
  }
}

internal object PermissionRuleElements :
  TypeElements(
    "Permission.rule",
    listOf("id", "extension", "modifierExtension", "type", "data", "activity", "limit"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Permission.Rule
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "data" -> value.`data`
      "activity" -> value.activity
      "limit" -> value.limit
      else -> null
    }
  }
}

internal object PermissionRuleDataElements :
  TypeElements(
    "Permission.rule.data",
    listOf("id", "extension", "modifierExtension", "resource", "security", "period", "expression"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Permission.Rule.Data
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "resource" -> value.resource
      "security" -> value.security
      "period" -> value.period
      "expression" -> value.expression
      else -> null
    }
  }
}

internal object PermissionRuleDataResourceElements :
  TypeElements(
    "Permission.rule.data.resource",
    listOf("id", "extension", "modifierExtension", "meaning", "reference"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Permission.Rule.Data.Resource
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "meaning" -> value.meaning
      "reference" -> value.reference
      else -> null
    }
  }
}

internal object PermissionRuleActivityElements :
  TypeElements(
    "Permission.rule.activity",
    listOf("id", "extension", "modifierExtension", "actor", "action", "purpose"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Permission.Rule.Activity
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "actor" -> value.actor
      "action" -> value.action
      "purpose" -> value.purpose
      else -> null
    }
  }
}
