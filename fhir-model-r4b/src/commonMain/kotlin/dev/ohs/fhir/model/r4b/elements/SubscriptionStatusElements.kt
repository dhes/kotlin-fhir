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

import dev.ohs.fhir.model.r4b.SubscriptionStatus
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object SubscriptionStatusElements :
  TypeElements(
    "SubscriptionStatus",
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
      "type",
      "eventsSinceSubscriptionStart",
      "notificationEvent",
      "subscription",
      "topic",
      "error",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubscriptionStatus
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
      "type" -> value.type
      "eventsSinceSubscriptionStart" -> value.eventsSinceSubscriptionStart
      "notificationEvent" -> value.notificationEvent
      "subscription" -> value.subscription
      "topic" -> value.topic
      "error" -> value.error
      else -> null
    }
  }
}

internal object SubscriptionStatusNotificationEventElements :
  TypeElements(
    "SubscriptionStatus.notificationEvent",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "eventNumber",
      "timestamp",
      "focus",
      "additionalContext",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubscriptionStatus.NotificationEvent
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "eventNumber" -> value.eventNumber
      "timestamp" -> value.timestamp
      "focus" -> value.focus
      "additionalContext" -> value.additionalContext
      else -> null
    }
  }
}
