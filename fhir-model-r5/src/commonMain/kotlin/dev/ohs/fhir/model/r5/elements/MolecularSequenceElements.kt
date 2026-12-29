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

import dev.ohs.fhir.model.r5.MolecularSequence
import dev.ohs.fhir.model.r5.TypeElements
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
      "subject",
      "focus",
      "specimen",
      "device",
      "performer",
      "literal",
      "formatted",
      "relative",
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
      "subject" -> value.subject
      "focus" -> value.focus
      "specimen" -> value.specimen
      "device" -> value.device
      "performer" -> value.performer
      "literal" -> value.literal
      "formatted" -> value.formatted
      "relative" -> value.relative
      else -> null
    }
  }
}

internal object MolecularSequenceRelativeElements :
  TypeElements(
    "MolecularSequence.relative",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "coordinateSystem",
      "ordinalPosition",
      "sequenceRange",
      "startingSequence",
      "edit",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MolecularSequence.Relative
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "coordinateSystem" -> value.coordinateSystem
      "ordinalPosition" -> value.ordinalPosition
      "sequenceRange" -> value.sequenceRange
      "startingSequence" -> value.startingSequence
      "edit" -> value.edit
      else -> null
    }
  }
}

internal object MolecularSequenceRelativeStartingSequenceElements :
  TypeElements(
    "MolecularSequence.relative.startingSequence",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "genomeAssembly",
      "chromosome",
      "sequence",
      "windowStart",
      "windowEnd",
      "orientation",
      "strand",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MolecularSequence.Relative.StartingSequence
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "genomeAssembly" -> value.genomeAssembly
      "chromosome" -> value.chromosome
      "sequence" -> value.sequence
      "windowStart" -> value.windowStart
      "windowEnd" -> value.windowEnd
      "orientation" -> value.orientation
      "strand" -> value.strand
      else -> null
    }
  }
}

internal object MolecularSequenceRelativeEditElements :
  TypeElements(
    "MolecularSequence.relative.edit",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "start",
      "end",
      "replacementSequence",
      "replacedSequence",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as MolecularSequence.Relative.Edit
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "start" -> value.start
      "end" -> value.end
      "replacementSequence" -> value.replacementSequence
      "replacedSequence" -> value.replacedSequence
      else -> null
    }
  }
}
