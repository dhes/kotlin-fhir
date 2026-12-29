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

import dev.ohs.fhir.model.r5.ElementDefinition
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object ElementDefinitionElements :
  TypeElements(
    "ElementDefinition",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "path",
      "representation",
      "sliceName",
      "sliceIsConstraining",
      "label",
      "code",
      "slicing",
      "short",
      "definition",
      "comment",
      "requirements",
      "alias",
      "min",
      "max",
      "base",
      "contentReference",
      "type",
      "defaultValue",
      "meaningWhenMissing",
      "orderMeaning",
      "fixed",
      "pattern",
      "example",
      "minValue",
      "maxValue",
      "maxLength",
      "condition",
      "constraint",
      "mustHaveValue",
      "valueAlternatives",
      "mustSupport",
      "isModifier",
      "isModifierReason",
      "isSummary",
      "binding",
      "mapping",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ElementDefinition
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "path" -> value.path
      "representation" -> value.representation
      "sliceName" -> value.sliceName
      "sliceIsConstraining" -> value.sliceIsConstraining
      "label" -> value.label
      "code" -> value.code
      "slicing" -> value.slicing
      "short" -> value.short
      "definition" -> value.definition
      "comment" -> value.comment
      "requirements" -> value.requirements
      "alias" -> value.alias
      "min" -> value.min
      "max" -> value.max
      "base" -> value.base
      "contentReference" -> value.contentReference
      "type" -> value.type
      "defaultValue" -> value.defaultValue
      "meaningWhenMissing" -> value.meaningWhenMissing
      "orderMeaning" -> value.orderMeaning
      "fixed" -> value.fixed
      "pattern" -> value.pattern
      "example" -> value.example
      "minValue" -> value.minValue
      "maxValue" -> value.maxValue
      "maxLength" -> value.maxLength
      "condition" -> value.condition
      "constraint" -> value.constraint
      "mustHaveValue" -> value.mustHaveValue
      "valueAlternatives" -> value.valueAlternatives
      "mustSupport" -> value.mustSupport
      "isModifier" -> value.isModifier
      "isModifierReason" -> value.isModifierReason
      "isSummary" -> value.isSummary
      "binding" -> value.binding
      "mapping" -> value.mapping
      else -> null
    }
  }
}

internal object ElementDefinitionSlicingElements :
  TypeElements(
    "ElementDefinition.slicing",
    listOf("id", "extension", "discriminator", "description", "ordered", "rules"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ElementDefinition.Slicing
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "discriminator" -> value.discriminator
      "description" -> value.description
      "ordered" -> value.ordered
      "rules" -> value.rules
      else -> null
    }
  }
}

internal object ElementDefinitionSlicingDiscriminatorElements :
  TypeElements(
    "ElementDefinition.slicing.discriminator",
    listOf("id", "extension", "type", "path"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ElementDefinition.Slicing.Discriminator
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "type" -> value.type
      "path" -> value.path
      else -> null
    }
  }
}

internal object ElementDefinitionBaseElements :
  TypeElements("ElementDefinition.base", listOf("id", "extension", "path", "min", "max")) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ElementDefinition.Base
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "path" -> value.path
      "min" -> value.min
      "max" -> value.max
      else -> null
    }
  }
}

internal object ElementDefinitionTypeElements :
  TypeElements(
    "ElementDefinition.type",
    listOf("id", "extension", "code", "profile", "targetProfile", "aggregation", "versioning"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ElementDefinition.Type
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "code" -> value.code
      "profile" -> value.profile
      "targetProfile" -> value.targetProfile
      "aggregation" -> value.aggregation
      "versioning" -> value.versioning
      else -> null
    }
  }
}

internal object ElementDefinitionExampleElements :
  TypeElements("ElementDefinition.example", listOf("id", "extension", "label", "value")) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ElementDefinition.Example
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "label" -> value.label
      "value" -> value.`value`
      else -> null
    }
  }
}

internal object ElementDefinitionConstraintElements :
  TypeElements(
    "ElementDefinition.constraint",
    listOf(
      "id",
      "extension",
      "key",
      "requirements",
      "severity",
      "suppress",
      "human",
      "expression",
      "source",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ElementDefinition.Constraint
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "key" -> value.key
      "requirements" -> value.requirements
      "severity" -> value.severity
      "suppress" -> value.suppress
      "human" -> value.human
      "expression" -> value.expression
      "source" -> value.source
      else -> null
    }
  }
}

internal object ElementDefinitionBindingElements :
  TypeElements(
    "ElementDefinition.binding",
    listOf("id", "extension", "strength", "description", "valueSet", "additional"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ElementDefinition.Binding
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "strength" -> value.strength
      "description" -> value.description
      "valueSet" -> value.valueSet
      "additional" -> value.additional
      else -> null
    }
  }
}

internal object ElementDefinitionBindingAdditionalElements :
  TypeElements(
    "ElementDefinition.binding.additional",
    listOf("id", "extension", "purpose", "valueSet", "documentation", "shortDoco", "usage", "any"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ElementDefinition.Binding.Additional
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "purpose" -> value.purpose
      "valueSet" -> value.valueSet
      "documentation" -> value.documentation
      "shortDoco" -> value.shortDoco
      "usage" -> value.usage
      "any" -> value.any
      else -> null
    }
  }
}

internal object ElementDefinitionMappingElements :
  TypeElements(
    "ElementDefinition.mapping",
    listOf("id", "extension", "identity", "language", "map", "comment"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as ElementDefinition.Mapping
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "identity" -> value.identity
      "language" -> value.language
      "map" -> value.map
      "comment" -> value.comment
      else -> null
    }
  }
}
