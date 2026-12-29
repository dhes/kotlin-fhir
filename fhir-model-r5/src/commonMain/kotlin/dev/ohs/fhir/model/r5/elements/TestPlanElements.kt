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

import dev.ohs.fhir.model.r5.TestPlan
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object TestPlanElements :
  TypeElements(
    "TestPlan",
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
      "category",
      "scope",
      "testTools",
      "dependency",
      "exitCriteria",
      "testCase",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TestPlan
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
      "category" -> value.category
      "scope" -> value.scope
      "testTools" -> value.testTools
      "dependency" -> value.dependency
      "exitCriteria" -> value.exitCriteria
      "testCase" -> value.testCase
      else -> null
    }
  }
}

internal object TestPlanDependencyElements :
  TypeElements(
    "TestPlan.dependency",
    listOf("id", "extension", "modifierExtension", "description", "predecessor"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TestPlan.Dependency
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "description" -> value.description
      "predecessor" -> value.predecessor
      else -> null
    }
  }
}

internal object TestPlanTestCaseElements :
  TypeElements(
    "TestPlan.testCase",
    listOf(
      "id",
      "extension",
      "modifierExtension",
      "sequence",
      "scope",
      "dependency",
      "testRun",
      "testData",
      "assertion",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TestPlan.TestCase
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "sequence" -> value.sequence
      "scope" -> value.scope
      "dependency" -> value.dependency
      "testRun" -> value.testRun
      "testData" -> value.testData
      "assertion" -> value.assertion
      else -> null
    }
  }
}

internal object TestPlanTestCaseDependencyElements :
  TypeElements(
    "TestPlan.testCase.dependency",
    listOf("id", "extension", "modifierExtension", "description", "predecessor"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TestPlan.TestCase.Dependency
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "description" -> value.description
      "predecessor" -> value.predecessor
      else -> null
    }
  }
}

internal object TestPlanTestCaseTestRunElements :
  TypeElements(
    "TestPlan.testCase.testRun",
    listOf("id", "extension", "modifierExtension", "narrative", "script"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TestPlan.TestCase.TestRun
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "narrative" -> value.narrative
      "script" -> value.script
      else -> null
    }
  }
}

internal object TestPlanTestCaseTestRunScriptElements :
  TypeElements(
    "TestPlan.testCase.testRun.script",
    listOf("id", "extension", "modifierExtension", "language", "source"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TestPlan.TestCase.TestRun.Script
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "language" -> value.language
      "source" -> value.source
      else -> null
    }
  }
}

internal object TestPlanTestCaseTestDataElements :
  TypeElements(
    "TestPlan.testCase.testData",
    listOf("id", "extension", "modifierExtension", "type", "content", "source"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TestPlan.TestCase.TestData
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "content" -> value.content
      "source" -> value.source
      else -> null
    }
  }
}

internal object TestPlanTestCaseAssertionElements :
  TypeElements(
    "TestPlan.testCase.assertion",
    listOf("id", "extension", "modifierExtension", "type", "object", "result"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as TestPlan.TestCase.Assertion
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "type" -> value.type
      "object" -> value.`object`
      "result" -> value.result
      else -> null
    }
  }
}
