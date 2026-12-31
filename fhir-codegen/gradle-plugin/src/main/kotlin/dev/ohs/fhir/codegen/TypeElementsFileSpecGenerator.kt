/*
 * Copyright 2025-2026 Open Health Stack Foundation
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

package dev.ohs.fhir.codegen

import com.squareup.kotlinpoet.ANY
import com.squareup.kotlinpoet.ClassName
import com.squareup.kotlinpoet.CodeBlock
import com.squareup.kotlinpoet.FileSpec
import com.squareup.kotlinpoet.FunSpec
import com.squareup.kotlinpoet.KModifier
import com.squareup.kotlinpoet.LIST
import com.squareup.kotlinpoet.ParameterizedTypeName.Companion.parameterizedBy
import com.squareup.kotlinpoet.PropertySpec
import com.squareup.kotlinpoet.STRING
import com.squareup.kotlinpoet.TypeSpec
import dev.ohs.fhir.codegen.schema.Element
import dev.ohs.fhir.codegen.schema.StructureDefinition
import dev.ohs.fhir.codegen.schema.backboneElements
import dev.ohs.fhir.codegen.schema.capitalized
import dev.ohs.fhir.codegen.schema.getElementName
import dev.ohs.fhir.codegen.schema.rootElements

/**
 * Emits `TypeElements.kt`, which gives the elements of a model object by name, and one file for
 * each StructureDefinition (e.g. `elements/PatientElements.kt`) with the elements of its class and
 * of the nested classes of its BackboneElements.
 */
object TypeElementsFileSpecGenerator {
  private class Type(
    val fhirName: String,
    val className: ClassName,
    val objectName: ClassName,
    val elements: List<Element>,
    val depth: Int,
  )

  fun generate(
    packageName: String,
    structureDefinitions: List<StructureDefinition>,
  ): List<FileSpec> {
    val elementsPackageName = "$packageName.elements"
    val typeElementsClassName = ClassName(packageName, "TypeElements")
    val byName = structureDefinitions.associateBy { it.name }

    fun depth(structureDefinition: StructureDefinition): Int {
      val base = byName[structureDefinition.baseDefinition?.substringAfterLast('/')] ?: return 0
      return depth(base) + 1
    }

    val typesByFile =
      structureDefinitions
        .sortedBy { it.name }
        .map { structureDefinition ->
          val className = ClassName(packageName, structureDefinition.name.capitalized())
          val nested =
            structureDefinition.backboneElements.map { (backboneElement, elements) ->
              val simpleNames = backboneElement.path.split(".").drop(1).map { it.capitalized() }
              Type(
                fhirName = backboneElement.path,
                className =
                  simpleNames.fold(className) { name, simpleName -> name.nestedClass(simpleName) },
                objectName =
                  ClassName(
                    elementsPackageName,
                    className.simpleName + simpleNames.joinToString("") + "Elements",
                  ),
                elements = elements,
                // Nested classes have no subclasses, so they can come before every other class.
                depth = Int.MAX_VALUE,
              )
            }
          listOf(
            Type(
              fhirName = structureDefinition.name,
              className = className,
              objectName = ClassName(elementsPackageName, className.simpleName + "Elements"),
              elements = structureDefinition.rootElements,
              depth = depth(structureDefinition),
            )
          ) + nested
        }

    val files = typesByFile.map { types ->
      FileSpec.builder(types.first().objectName)
        .apply { types.forEach { addType(typeElementsObject(it, typeElementsClassName)) } }
        .build()
    }

    // A subclass comes before its superclass, so that `is` picks the class of the object.
    val ordered = typesByFile.flatten().sortedWith(compareBy({ -it.depth }, { it.fhirName }))
    return files + typeElementsFile(packageName, typeElementsClassName, ordered)
  }

  private fun typeElementsObject(type: Type, typeElementsClassName: ClassName): TypeSpec {
    val names = type.elements.map { it.getElementName() }
    return TypeSpec.objectBuilder(type.objectName)
      .addModifiers(KModifier.INTERNAL)
      .superclass(typeElementsClassName)
      .addSuperclassConstructorParameter("%S", type.fhirName)
      .addSuperclassConstructorParameter(
        CodeBlock.builder()
          .add("listOf(")
          .apply { names.forEachIndexed { i, name -> add(if (i == 0) "%S" else ", %S", name) } }
          .add(")")
          .build()
      )
      .addFunction(
        FunSpec.builder("get")
          .addModifiers(KModifier.OVERRIDE)
          .addParameter("value", ANY)
          .addParameter("name", STRING)
          .returns(ANY.copy(nullable = true))
          .addStatement("value as %T", type.className)
          .beginControlFlow("return when (name)")
          .apply {
            names.forEach { addStatement("%S -> value.%N", it, it) }
            addStatement("else -> null")
          }
          .endControlFlow()
          .build()
      )
      .build()
  }

  private fun typeElementsFile(
    packageName: String,
    typeElementsClassName: ClassName,
    types: List<Type>,
  ): FileSpec =
    FileSpec.builder(typeElementsClassName)
      .addType(
        TypeSpec.classBuilder(typeElementsClassName)
          .addModifiers(KModifier.ABSTRACT)
          .addKdoc("Gives the elements of the objects of one FHIR type by name.")
          .primaryConstructor(
            FunSpec.constructorBuilder()
              .addModifiers(KModifier.INTERNAL)
              .addParameter("type", STRING)
              .addParameter("names", LIST.parameterizedBy(STRING))
              .build()
          )
          .addProperty(
            PropertySpec.builder("type", STRING)
              .initializer("type")
              .addKdoc(
                "The name of the type, such as `Patient`, or the path of a BackboneElement, such as `Patient.contact`."
              )
              .build()
          )
          .addProperty(
            PropertySpec.builder("names", LIST.parameterizedBy(STRING))
              .initializer("names")
              .addKdoc(
                "The names of the type's elements in the order of its StructureDefinition; a choice element is named without `[x]`."
              )
              .build()
          )
          .addFunction(
            FunSpec.builder("get")
              .addModifiers(KModifier.ABSTRACT)
              .addParameter("value", ANY)
              .addParameter("name", STRING)
              .returns(ANY.copy(nullable = true))
              .addKdoc(
                "Returns what [value], an object of this type, holds for the element [name]; null if it holds nothing or the type has no such element."
              )
              .build()
          )
          .build()
      )
      .apply {
        // A `when` with several hundred `is` branches compiles to JavaScript that fails with a
        // RangeError when it runs, so the branches are split over private functions of 150 each.
        types.chunked(150).forEachIndexed { index, chunk ->
          addFunction(
            FunSpec.builder("typeElementsOf$index")
              .addModifiers(KModifier.PRIVATE)
              .addParameter("value", ANY)
              .returns(typeElementsClassName.copy(nullable = true))
              .beginControlFlow("return when (value)")
              .apply {
                chunk.forEach { addStatement("is %T -> %T", it.className, it.objectName) }
                addStatement("else -> null")
              }
              .endControlFlow()
              .build()
          )
        }
      }
      .addFunction(
        FunSpec.builder("typeElementsOf")
          .addKdoc(
            "Returns the elements of the FHIR type of [value], or null if [value] is not an object of a FHIR type in `%L`.",
            packageName,
          )
          .addParameter("value", ANY)
          .returns(typeElementsClassName.copy(nullable = true))
          .addStatement(
            "return %L",
            types.chunked(150).indices.joinToString(" ?: ") { "typeElementsOf$it(value)" },
          )
          .build()
      )
      .build()
}
