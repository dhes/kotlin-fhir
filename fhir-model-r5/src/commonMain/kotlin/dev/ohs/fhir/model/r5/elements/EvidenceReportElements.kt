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

import dev.ohs.fhir.model.r5.EvidenceReport
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object EvidenceReportElements :
  TypeElements(
    "EvidenceReport",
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
      "status",
      "useContext",
      "identifier",
      "relatedIdentifier",
      "citeAs",
      "type",
      "note",
      "relatedArtifact",
      "subject",
      "publisher",
      "contact",
      "author",
      "editor",
      "reviewer",
      "endorser",
      "relatesTo",
      "section",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as EvidenceReport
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
      "status" -> value.status
      "useContext" -> value.useContext
      "identifier" -> value.identifier
      "relatedIdentifier" -> value.relatedIdentifier
      "citeAs" -> value.citeAs
      "type" -> value.type
      "note" -> value.note
      "relatedArtifact" -> value.relatedArtifact
      "subject" -> value.subject
      "publisher" -> value.publisher
      "contact" -> value.contact
      "author" -> value.author
      "editor" -> value.editor
      "reviewer" -> value.reviewer
      "endorser" -> value.endorser
      "relatesTo" -> value.relatesTo
      "section" -> value.section
      else -> null
    }
  }
}

internal object EvidenceReportSubjectElements :
  TypeElements(
    "EvidenceReport.subject",
    listOf("id", "extension", "modifierExtension", "characteristic", "note"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as EvidenceReport.Subject
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "characteristic" -> value.characteristic
      "note" -> value.note
      else -> null
    }
  }
}

internal object EvidenceReportSubjectCharacteristicElements :
  TypeElements(
    "EvidenceReport.subject.characteristic",
    listOf("id", "extension", "modifierExtension", "code", "value", "exclude", "period"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as EvidenceReport.Subject.Characteristic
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

internal object EvidenceReportRelatesToElements :
  TypeElements(
    "EvidenceReport.relatesTo",
    listOf("id", "extension", "modifierExtension", "code", "target"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as EvidenceReport.RelatesTo
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "code" -> value.code
      "target" -> value.target
      else -> null
    }
  }
}

internal object EvidenceReportRelatesToTargetElements :
  TypeElements(
    "EvidenceReport.relatesTo.target",
    listOf("id", "extension", "modifierExtension", "url", "identifier", "display", "resource"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as EvidenceReport.RelatesTo.Target
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "url" -> value.url
      "identifier" -> value.identifier
      "display" -> value.display
      "resource" -> value.resource
      else -> null
    }
  }
}

internal object EvidenceReportSectionElements :
  TypeElements(
    "EvidenceReport.section",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "title",
      "focus",
      "focusReference",
      "author",
      "text",
      "mode",
      "orderedBy",
      "entryClassifier",
      "entryReference",
      "entryQuantity",
      "emptyReason",
      "section",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as EvidenceReport.Section
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "title" -> value.title
      "focus" -> value.focus
      "focusReference" -> value.focusReference
      "author" -> value.author
      "text" -> value.text
      "mode" -> value.mode
      "orderedBy" -> value.orderedBy
      "entryClassifier" -> value.entryClassifier
      "entryReference" -> value.entryReference
      "entryQuantity" -> value.entryQuantity
      "emptyReason" -> value.emptyReason
      "section" -> value.section
      else -> null
    }
  }
}
