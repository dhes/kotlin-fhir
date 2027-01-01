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

package dev.ohs.fhir.codegen.primitives

import com.squareup.kotlinpoet.ANY
import com.squareup.kotlinpoet.ClassName
import com.squareup.kotlinpoet.FileSpec
import com.squareup.kotlinpoet.FunSpec
import com.squareup.kotlinpoet.KModifier
import com.squareup.kotlinpoet.LIST
import com.squareup.kotlinpoet.ParameterizedTypeName.Companion.parameterizedBy
import com.squareup.kotlinpoet.STRING
import com.squareup.kotlinpoet.TypeSpec

/**
 * Generates a [FileSpec] for `FhirObject.kt` containing the `FhirObject` interface, which every
 * model class implements to give its elements by name.
 */
object FhirObjectFileSpecGenerator {
  fun generate(packageName: String): FileSpec {
    val fhirObjectClassName = ClassName(packageName, "FhirObject")
    return FileSpec.builder(fhirObjectClassName)
      .addType(
        TypeSpec.interfaceBuilder(fhirObjectClassName)
          .addModifiers(KModifier.PUBLIC)
          .addKdoc("An object of a FHIR type, which gives its elements by name.")
          .addFunction(
            FunSpec.builder("fhirType")
              .addModifiers(KModifier.ABSTRACT)
              .returns(STRING)
              .addKdoc(
                "Returns the name of the type, such as `Patient`, or the path of a BackboneElement, such as `Patient.contact`."
              )
              .build()
          )
          .addFunction(
            FunSpec.builder("elementNames")
              .addModifiers(KModifier.ABSTRACT)
              .returns(LIST.parameterizedBy(STRING))
              .addKdoc(
                "Returns the names of the type's elements in the order of its StructureDefinition; a choice element is named without `[x]`."
              )
              .build()
          )
          .addFunction(
            FunSpec.builder("getElement")
              .addModifiers(KModifier.ABSTRACT)
              .addParameter("name", STRING)
              .returns(ANY.copy(nullable = true))
              .addKdoc(
                "Returns what this object holds for the element [name]; null if it holds nothing or the type has no such element."
              )
              .build()
          )
          .build()
      )
      .build()
  }
}
