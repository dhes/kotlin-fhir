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

import dev.ohs.fhir.model.r5.SubscriptionTopic
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object SubscriptionTopicElements :
  TypeElements(
    "SubscriptionTopic",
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
      "resourceTrigger",
      "eventTrigger",
      "canFilterBy",
      "notificationShape",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubscriptionTopic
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
      "resourceTrigger" -> value.resourceTrigger
      "eventTrigger" -> value.eventTrigger
      "canFilterBy" -> value.canFilterBy
      "notificationShape" -> value.notificationShape
      else -> null
    }
  }
}

internal object SubscriptionTopicResourceTriggerElements :
  TypeElements(
    "SubscriptionTopic.resourceTrigger",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "description",
      "resource",
      "supportedInteraction",
      "queryCriteria",
      "fhirPathCriteria",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubscriptionTopic.ResourceTrigger
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "description" -> value.description
      "resource" -> value.resource
      "supportedInteraction" -> value.supportedInteraction
      "queryCriteria" -> value.queryCriteria
      "fhirPathCriteria" -> value.fhirPathCriteria
      else -> null
    }
  }
}

internal object SubscriptionTopicResourceTriggerQueryCriteriaElements :
  TypeElements(
    "SubscriptionTopic.resourceTrigger.queryCriteria",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "previous",
      "resultForCreate",
      "current",
      "resultForDelete",
      "requireBoth",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubscriptionTopic.ResourceTrigger.QueryCriteria
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "previous" -> value.previous
      "resultForCreate" -> value.resultForCreate
      "current" -> value.current
      "resultForDelete" -> value.resultForDelete
      "requireBoth" -> value.requireBoth
      else -> null
    }
  }
}

internal object SubscriptionTopicEventTriggerElements :
  TypeElements(
    "SubscriptionTopic.eventTrigger",
    listOf("id", "extension", "modifierExtension", "description", "event", "resource"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubscriptionTopic.EventTrigger
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "description" -> value.description
      "event" -> value.event
      "resource" -> value.resource
      else -> null
    }
  }
}

internal object SubscriptionTopicCanFilterByElements :
  TypeElements(
    "SubscriptionTopic.canFilterBy",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "description",
      "resource",
      "filterParameter",
      "filterDefinition",
      "comparator",
      "modifier",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubscriptionTopic.CanFilterBy
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "description" -> value.description
      "resource" -> value.resource
      "filterParameter" -> value.filterParameter
      "filterDefinition" -> value.filterDefinition
      "comparator" -> value.comparator
      "modifier" -> value.modifier
      else -> null
    }
  }
}

internal object SubscriptionTopicNotificationShapeElements :
  TypeElements(
    "SubscriptionTopic.notificationShape",
    listOf("id", "extension", "modifierExtension", "resource", "include", "revInclude"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubscriptionTopic.NotificationShape
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "resource" -> value.resource
      "include" -> value.include
      "revInclude" -> value.revInclude
      else -> null
    }
  }
}
