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

import dev.ohs.fhir.model.r4b.MolecularSequence
import dev.ohs.fhir.model.r4b.TypeElements
import kotlin.Any
import kotlin.String

internal object MolecularSequenceElements :
  TypeElements(
    "MolecularSequence",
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
      "type",
      "coordinateSystem",
      "patient",
      "specimen",
      "device",
      "performer",
      "quantity",
      "referenceSeq",
      "variant",
      "observedSeq",
      "quality",
      "readCoverage",
      "repository",
      "pointer",
      "structureVariant",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MolecularSequence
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
      "type" -> value.type
      "coordinateSystem" -> value.coordinateSystem
      "patient" -> value.patient
      "specimen" -> value.specimen
      "device" -> value.device
      "performer" -> value.performer
      "quantity" -> value.quantity
      "referenceSeq" -> value.referenceSeq
      "variant" -> value.variant
      "observedSeq" -> value.observedSeq
      "quality" -> value.quality
      "readCoverage" -> value.readCoverage
      "repository" -> value.repository
      "pointer" -> value.pointer
      "structureVariant" -> value.structureVariant
      else -> null
    }
  }
}

internal object MolecularSequenceReferenceSeqElements :
  TypeElements(
    "MolecularSequence.referenceSeq",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "chromosome",
      "genomeBuild",
      "orientation",
      "referenceSeqId",
      "referenceSeqPointer",
      "referenceSeqString",
      "strand",
      "windowStart",
      "windowEnd",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MolecularSequence.ReferenceSeq
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "chromosome" -> value.chromosome
      "genomeBuild" -> value.genomeBuild
      "orientation" -> value.orientation
      "referenceSeqId" -> value.referenceSeqId
      "referenceSeqPointer" -> value.referenceSeqPointer
      "referenceSeqString" -> value.referenceSeqString
      "strand" -> value.strand
      "windowStart" -> value.windowStart
      "windowEnd" -> value.windowEnd
      else -> null
    }
  }
}

internal object MolecularSequenceVariantElements :
  TypeElements(
    "MolecularSequence.variant",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "start",
      "end",
      "observedAllele",
      "referenceAllele",
      "cigar",
      "variantPointer",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MolecularSequence.Variant
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "start" -> value.start
      "end" -> value.end
      "observedAllele" -> value.observedAllele
      "referenceAllele" -> value.referenceAllele
      "cigar" -> value.cigar
      "variantPointer" -> value.variantPointer
      else -> null
    }
  }
}

internal object MolecularSequenceQualityElements :
  TypeElements(
    "MolecularSequence.quality",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "type",
      "standardSequence",
      "start",
      "end",
      "score",
      "method",
      "truthTP",
      "queryTP",
      "truthFN",
      "queryFP",
      "gtFP",
      "precision",
      "recall",
      "fScore",
      "roc",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MolecularSequence.Quality
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "standardSequence" -> value.standardSequence
      "start" -> value.start
      "end" -> value.end
      "score" -> value.score
      "method" -> value.method
      "truthTP" -> value.truthTP
      "queryTP" -> value.queryTP
      "truthFN" -> value.truthFN
      "queryFP" -> value.queryFP
      "gtFP" -> value.gtFP
      "precision" -> value.precision
      "recall" -> value.recall
      "fScore" -> value.fScore
      "roc" -> value.roc
      else -> null
    }
  }
}

internal object MolecularSequenceQualityRocElements :
  TypeElements(
    "MolecularSequence.quality.roc",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "score",
      "numTP",
      "numFP",
      "numFN",
      "precision",
      "sensitivity",
      "fMeasure",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MolecularSequence.Quality.Roc
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "score" -> value.score
      "numTP" -> value.numTP
      "numFP" -> value.numFP
      "numFN" -> value.numFN
      "precision" -> value.precision
      "sensitivity" -> value.sensitivity
      "fMeasure" -> value.fMeasure
      else -> null
    }
  }
}

internal object MolecularSequenceRepositoryElements :
  TypeElements(
    "MolecularSequence.repository",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "type",
      "url",
      "name",
      "datasetId",
      "variantsetId",
      "readsetId",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MolecularSequence.Repository
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "url" -> value.url
      "name" -> value.name
      "datasetId" -> value.datasetId
      "variantsetId" -> value.variantsetId
      "readsetId" -> value.readsetId
      else -> null
    }
  }
}

internal object MolecularSequenceStructureVariantElements :
  TypeElements(
    "MolecularSequence.structureVariant",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "variantType",
      "exact",
      "length",
      "outer",
      "inner",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MolecularSequence.StructureVariant
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "variantType" -> value.variantType
      "exact" -> value.exact
      "length" -> value.length
      "outer" -> value.outer
      "inner" -> value.`inner`
      else -> null
    }
  }
}

internal object MolecularSequenceStructureVariantOuterElements :
  TypeElements(
    "MolecularSequence.structureVariant.outer",
    listOf("id", "extension", "modifierExtension", "start", "end"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MolecularSequence.StructureVariant.Outer
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "start" -> value.start
      "end" -> value.end
      else -> null
    }
  }
}

internal object MolecularSequenceStructureVariantInnerElements :
  TypeElements(
    "MolecularSequence.structureVariant.inner",
    listOf("id", "extension", "modifierExtension", "start", "end"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MolecularSequence.StructureVariant.Inner
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "start" -> value.start
      "end" -> value.end
      else -> null
    }
  }
}
