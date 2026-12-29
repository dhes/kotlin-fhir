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

import dev.ohs.fhir.model.r5.Subscription
import dev.ohs.fhir.model.r5.TypeElements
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
      "identifier",
      "name",
      "status",
      "topic",
      "contact",
      "end",
      "managingEntity",
      "reason",
      "filterBy",
      "channelType",
      "endpoint",
      "parameter",
      "heartbeatPeriod",
      "timeout",
      "contentType",
      "content",
      "maxCount",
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
      "identifier" -> value.identifier
      "name" -> value.name
      "status" -> value.status
      "topic" -> value.topic
      "contact" -> value.contact
      "end" -> value.end
      "managingEntity" -> value.managingEntity
      "reason" -> value.reason
      "filterBy" -> value.filterBy
      "channelType" -> value.channelType
      "endpoint" -> value.endpoint
      "parameter" -> value.parameter
      "heartbeatPeriod" -> value.heartbeatPeriod
      "timeout" -> value.timeout
      "contentType" -> value.contentType
      "content" -> value.content
      "maxCount" -> value.maxCount
      else -> null
    }
  }
}

internal object SubscriptionFilterByElements :
  TypeElements(
    "Subscription.filterBy",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "resourceType",
      "filterParameter",
      "comparator",
      "modifier",
      "value",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Subscription.FilterBy
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "resourceType" -> value.resourceType
      "filterParameter" -> value.filterParameter
      "comparator" -> value.comparator
      "modifier" -> value.modifier
      "value" -> value.`value`
      else -> null
    }
  }
}

internal object SubscriptionParameterElements :
  TypeElements(
    "Subscription.parameter",
    listOf("id", "extension", "modifierExtension", "name", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Subscription.Parameter
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "name" -> value.name
      "value" -> value.`value`
      else -> null
    }
  }
}
