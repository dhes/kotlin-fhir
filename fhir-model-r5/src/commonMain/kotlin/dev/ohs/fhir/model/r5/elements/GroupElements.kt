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

import dev.ohs.fhir.model.r5.Group
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object GroupElements :
  TypeElements(
    "Group",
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
      "active",
      "type",
      "membership",
      "code",
      "name",
      "description",
      "quantity",
      "managingEntity",
      "characteristic",
      "member",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Group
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
      "active" -> value.active
      "type" -> value.type
      "membership" -> value.membership
      "code" -> value.code
      "name" -> value.name
      "description" -> value.description
      "quantity" -> value.quantity
      "managingEntity" -> value.managingEntity
      "characteristic" -> value.characteristic
      "member" -> value.member
      else -> null
    }
  }
}

internal object GroupCharacteristicElements :
  TypeElements(
    "Group.characteristic",
    listOf("id", "extension", "modifierExtension", "code", "value", "exclude", "period"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Group.Characteristic
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "value" -> value.`value`
      "exclude" -> value.exclude
      "period" -> value.period
      else -> null
    }
  }
}

internal object GroupMemberElements :
  TypeElements(
    "Group.member",
    listOf("id", "extension", "modifierExtension", "entity", "period", "inactive"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Group.Member
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "entity" -> value.entity
      "period" -> value.period
      "inactive" -> value.inactive
      else -> null
    }
  }
}
