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

import dev.ohs.fhir.model.r4b.Subscription
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object SubscriptionElements :
  TypeElements(
    "Subscription",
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
      "contact",
      "end",
      "reason",
      "criteria",
      "error",
      "channel",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Subscription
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
      "contact" -> value.contact
      "end" -> value.end
      "reason" -> value.reason
      "criteria" -> value.criteria
      "error" -> value.error
      "channel" -> value.channel
      else -> null
    }
  }
}

internal object SubscriptionChannelElements :
  TypeElements(
    "Subscription.channel",
    listOf("id", "extension", "modifierExtension", "type", "endpoint", "payload", "header"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Subscription.Channel
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "endpoint" -> value.endpoint
      "payload" -> value.payload
      "header" -> value.`header`
      else -> null
    }
  }
}
