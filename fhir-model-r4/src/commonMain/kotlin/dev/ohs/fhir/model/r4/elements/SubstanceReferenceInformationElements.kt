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

package dev.ohs.fhir.model.r4.elements

import dev.ohs.fhir.model.r4.SubstanceReferenceInformation
import dev.ohs.fhir.model.r4.TypeElements
import kotlin.Any
import kotlin.String

internal object SubstanceReferenceInformationElements :
  TypeElements(
    "SubstanceReferenceInformation",
    listOf(
      "id",
      "meta",
      "implicitRules",
      "language",
      "text",
      "contained",
      "extension",
      "modifierExtension",
      "comment",
      "gene",
      "geneElement",
      "classification",
      "target",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceReferenceInformation
    return when (name) {
      "id" -> value.id
      "meta" -> value.meta
      "implicitRules" -> value.implicitRules
      "language" -> value.language
      "text" -> value.text
      "contained" -> value.contained
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "comment" -> value.comment
      "gene" -> value.gene
      "geneElement" -> value.geneElement
      "classification" -> value.classification
      "target" -> value.target
      else -> null
    }
  }
}

internal object SubstanceReferenceInformationGeneElements :
  TypeElements(
    "SubstanceReferenceInformation.gene",
    listOf("id", "extension", "modifierExtension", "geneSequenceOrigin", "gene", "source"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceReferenceInformation.Gene
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "geneSequenceOrigin" -> value.geneSequenceOrigin
      "gene" -> value.gene
      "source" -> value.source
      else -> null
    }
  }
}

internal object SubstanceReferenceInformationGeneElementElements :
  TypeElements(
    "SubstanceReferenceInformation.geneElement",
    listOf("id", "extension", "modifierExtension", "type", "element", "source"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceReferenceInformation.GeneElement
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "element" -> value.element
      "source" -> value.source
      else -> null
    }
  }
}

internal object SubstanceReferenceInformationClassificationElements :
  TypeElements(
    "SubstanceReferenceInformation.classification",
    listOf("id", "extension", "modifierExtension", "domain", "classification", "subtype", "source"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceReferenceInformation.Classification
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "domain" -> value.domain
      "classification" -> value.classification
      "subtype" -> value.subtype
      "source" -> value.source
      else -> null
    }
  }
}

internal object SubstanceReferenceInformationTargetElements :
  TypeElements(
    "SubstanceReferenceInformation.target",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "target",
      "type",
      "interaction",
      "organism",
      "organismType",
      "amount",
      "amountType",
      "source",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as SubstanceReferenceInformation.Target
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "target" -> value.target
      "type" -> value.type
      "interaction" -> value.interaction
      "organism" -> value.organism
      "organismType" -> value.organismType
      "amount" -> value.amount
      "amountType" -> value.amountType
      "source" -> value.source
      else -> null
    }
  }
}
