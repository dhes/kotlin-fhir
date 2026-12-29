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

import dev.ohs.fhir.model.r4b.Citation
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object CitationElements :
  TypeElements(
    "Citation",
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
      "name",
      "title",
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
      "approvalDate",
      "lastReviewDate",
      "effectivePeriod",
      "author",
      "editor",
      "reviewer",
      "endorser",
      "summary",
      "classification",
      "note",
      "currentState",
      "statusDate",
      "relatesTo",
      "citedArtifact",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Citation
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
      "name" -> value.name
      "title" -> value.title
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
      "approvalDate" -> value.approvalDate
      "lastReviewDate" -> value.lastReviewDate
      "effectivePeriod" -> value.effectivePeriod
      "author" -> value.author
      "editor" -> value.editor
      "reviewer" -> value.reviewer
      "endorser" -> value.endorser
      "summary" -> value.summary
      "classification" -> value.classification
      "note" -> value.note
      "currentState" -> value.currentState
      "statusDate" -> value.statusDate
      "relatesTo" -> value.relatesTo
      "citedArtifact" -> value.citedArtifact
      else -> null
    }
  }
}

internal object CitationSummaryElements :
  TypeElements(
    "Citation.summary",
    listOf("id", "extension", "modifierExtension", "style", "text"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Citation.Summary
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "style" -> value.style
      "text" -> value.text
      else -> null
    }
  }
}

internal object CitationClassificationElements :
  TypeElements(
    "Citation.classification",
    listOf("id", "extension", "modifierExtension", "type", "classifier"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Citation.Classification
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "classifier" -> value.classifier
      else -> null
    }
  }
}

internal object CitationStatusDateElements :
  TypeElements(
    "Citation.statusDate",
    listOf("id", "extension", "modifierExtension", "activity", "actual", "period"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Citation.StatusDate
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "activity" -> value.activity
      "actual" -> value.`actual`
      "period" -> value.period
      else -> null
    }
  }
}

internal object CitationRelatesToElements :
  TypeElements(
    "Citation.relatesTo",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "relationshipType",
      "targetClassifier",
      "target",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Citation.RelatesTo
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "relationshipType" -> value.relationshipType
      "targetClassifier" -> value.targetClassifier
      "target" -> value.target
      else -> null
    }
  }
}

internal object CitationCitedArtifactElements :
  TypeElements(
    "Citation.citedArtifact",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "identifier",
      "relatedIdentifier",
      "dateAccessed",
      "version",
      "currentState",
      "statusDate",
      "title",
      "abstract",
      "part",
      "relatesTo",
      "publicationForm",
      "webLocation",
      "classification",
      "contributorship",
      "note",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Citation.CitedArtifact
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "identifier" -> value.identifier
      "relatedIdentifier" -> value.relatedIdentifier
      "dateAccessed" -> value.dateAccessed
      "version" -> value.version
      "currentState" -> value.currentState
      "statusDate" -> value.statusDate
      "title" -> value.title
      "abstract" -> value.`abstract`
      "part" -> value.part
      "relatesTo" -> value.relatesTo
      "publicationForm" -> value.publicationForm
      "webLocation" -> value.webLocation
      "classification" -> value.classification
      "contributorship" -> value.contributorship
      "note" -> value.note
      else -> null
    }
  }
}

internal object CitationCitedArtifactVersionElements :
  TypeElements(
    "Citation.citedArtifact.version",
    listOf("id", "extension", "modifierExtension", "value", "baseCitation"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Citation.CitedArtifact.Version
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "value" -> value.`value`
      "baseCitation" -> value.baseCitation
      else -> null
    }
  }
}

internal object CitationCitedArtifactStatusDateElements :
  TypeElements(
    "Citation.citedArtifact.statusDate",
    listOf("id", "extension", "modifierExtension", "activity", "actual", "period"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Citation.CitedArtifact.StatusDate
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "activity" -> value.activity
      "actual" -> value.`actual`
      "period" -> value.period
      else -> null
    }
  }
}

internal object CitationCitedArtifactTitleElements :
  TypeElements(
    "Citation.citedArtifact.title",
    listOf("id", "extension", "modifierExtension", "type", "language", "text"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Citation.CitedArtifact.Title
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "language" -> value.language
      "text" -> value.text
      else -> null
    }
  }
}

internal object CitationCitedArtifactAbstractElements :
  TypeElements(
    "Citation.citedArtifact.abstract",
    listOf("id", "extension", "modifierExtension", "type", "language", "text", "copyright"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Citation.CitedArtifact.Abstract
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "language" -> value.language
      "text" -> value.text
      "copyright" -> value.copyright
      else -> null
    }
  }
}

internal object CitationCitedArtifactPartElements :
  TypeElements(
    "Citation.citedArtifact.part",
    listOf("id", "extension", "modifierExtension", "type", "value", "baseCitation"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Citation.CitedArtifact.Part
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "value" -> value.`value`
      "baseCitation" -> value.baseCitation
      else -> null
    }
  }
}

internal object CitationCitedArtifactRelatesToElements :
  TypeElements(
    "Citation.citedArtifact.relatesTo",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "relationshipType",
      "targetClassifier",
      "target",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Citation.CitedArtifact.RelatesTo
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "relationshipType" -> value.relationshipType
      "targetClassifier" -> value.targetClassifier
      "target" -> value.target
      else -> null
    }
  }
}

internal object CitationCitedArtifactPublicationFormElements :
  TypeElements(
    "Citation.citedArtifact.publicationForm",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "publishedIn",
      "periodicRelease",
      "articleDate",
      "lastRevisionDate",
      "language",
      "accessionNumber",
      "pageString",
      "firstPage",
      "lastPage",
      "pageCount",
      "copyright",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Citation.CitedArtifact.PublicationForm
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "publishedIn" -> value.publishedIn
      "periodicRelease" -> value.periodicRelease
      "articleDate" -> value.articleDate
      "lastRevisionDate" -> value.lastRevisionDate
      "language" -> value.language
      "accessionNumber" -> value.accessionNumber
      "pageString" -> value.pageString
      "firstPage" -> value.firstPage
      "lastPage" -> value.lastPage
      "pageCount" -> value.pageCount
      "copyright" -> value.copyright
      else -> null
    }
  }
}

internal object CitationCitedArtifactPublicationFormPublishedInElements :
  TypeElements(
    "Citation.citedArtifact.publicationForm.publishedIn",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "type",
      "identifier",
      "title",
      "publisher",
      "publisherLocation",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Citation.CitedArtifact.PublicationForm.PublishedIn
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "identifier" -> value.identifier
      "title" -> value.title
      "publisher" -> value.publisher
      "publisherLocation" -> value.publisherLocation
      else -> null
    }
  }
}

internal object CitationCitedArtifactPublicationFormPeriodicReleaseElements :
  TypeElements(
    "Citation.citedArtifact.publicationForm.periodicRelease",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "citedMedium",
      "volume",
      "issue",
      "dateOfPublication",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Citation.CitedArtifact.PublicationForm.PeriodicRelease
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "citedMedium" -> value.citedMedium
      "volume" -> value.volume
      "issue" -> value.issue
      "dateOfPublication" -> value.dateOfPublication
      else -> null
    }
  }
}

internal object CitationCitedArtifactPublicationFormPeriodicReleaseDateOfPublicationElements :
  TypeElements(
    "Citation.citedArtifact.publicationForm.periodicRelease.dateOfPublication",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "date",
      "year",
      "month",
      "day",
      "season",
      "text",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Citation.CitedArtifact.PublicationForm.PeriodicRelease.DateOfPublication
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "date" -> value.date
      "year" -> value.year
      "month" -> value.month
      "day" -> value.day
      "season" -> value.season
      "text" -> value.text
      else -> null
    }
  }
}

internal object CitationCitedArtifactWebLocationElements :
  TypeElements(
    "Citation.citedArtifact.webLocation",
    listOf("id", "extension", "modifierExtension", "type", "url"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Citation.CitedArtifact.WebLocation
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "url" -> value.url
      else -> null
    }
  }
}

internal object CitationCitedArtifactClassificationElements :
  TypeElements(
    "Citation.citedArtifact.classification",
    listOf("id", "extension", "modifierExtension", "type", "classifier", "whoClassified"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Citation.CitedArtifact.Classification
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "classifier" -> value.classifier
      "whoClassified" -> value.whoClassified
      else -> null
    }
  }
}

internal object CitationCitedArtifactClassificationWhoClassifiedElements :
  TypeElements(
    "Citation.citedArtifact.classification.whoClassified",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "person",
      "organization",
      "publisher",
      "classifierCopyright",
      "freeToShare",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Citation.CitedArtifact.Classification.WhoClassified
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "person" -> value.person
      "organization" -> value.organization
      "publisher" -> value.publisher
      "classifierCopyright" -> value.classifierCopyright
      "freeToShare" -> value.freeToShare
      else -> null
    }
  }
}

internal object CitationCitedArtifactContributorshipElements :
  TypeElements(
    "Citation.citedArtifact.contributorship",
    listOf("id", "extension", "modifierExtension", "complete", "entry", "summary"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Citation.CitedArtifact.Contributorship
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "complete" -> value.complete
      "entry" -> value.entry
      "summary" -> value.summary
      else -> null
    }
  }
}

internal object CitationCitedArtifactContributorshipEntryElements :
  TypeElements(
    "Citation.citedArtifact.contributorship.entry",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "name",
      "initials",
      "collectiveName",
      "identifier",
      "affiliationInfo",
      "address",
      "telecom",
      "contributionType",
      "role",
      "contributionInstance",
      "correspondingContact",
      "listOrder",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Citation.CitedArtifact.Contributorship.Entry
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "name" -> value.name
      "initials" -> value.initials
      "collectiveName" -> value.collectiveName
      "identifier" -> value.identifier
      "affiliationInfo" -> value.affiliationInfo
      "address" -> value.address
      "telecom" -> value.telecom
      "contributionType" -> value.contributionType
      "role" -> value.role
      "contributionInstance" -> value.contributionInstance
      "correspondingContact" -> value.correspondingContact
      "listOrder" -> value.listOrder
      else -> null
    }
  }
}

internal object CitationCitedArtifactContributorshipEntryAffiliationInfoElements :
  TypeElements(
    "Citation.citedArtifact.contributorship.entry.affiliationInfo",
    listOf("id", "extension", "modifierExtension", "affiliation", "role", "identifier"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Citation.CitedArtifact.Contributorship.Entry.AffiliationInfo
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "affiliation" -> value.affiliation
      "role" -> value.role
      "identifier" -> value.identifier
      else -> null
    }
  }
}

internal object CitationCitedArtifactContributorshipEntryContributionInstanceElements :
  TypeElements(
    "Citation.citedArtifact.contributorship.entry.contributionInstance",
    listOf("id", "extension", "modifierExtension", "type", "time"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Citation.CitedArtifact.Contributorship.Entry.ContributionInstance
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "time" -> value.time
      else -> null
    }
  }
}

internal object CitationCitedArtifactContributorshipSummaryElements :
  TypeElements(
    "Citation.citedArtifact.contributorship.summary",
    listOf("id", "extension", "modifierExtension", "type", "style", "source", "value"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Citation.CitedArtifact.Contributorship.Summary
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "style" -> value.style
      "source" -> value.source
      "value" -> value.`value`
      else -> null
    }
  }
}
