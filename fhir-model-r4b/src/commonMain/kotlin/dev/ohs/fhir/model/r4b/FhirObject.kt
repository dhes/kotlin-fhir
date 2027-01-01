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

package dev.ohs.fhir.model.r4b

import kotlin.Any
import kotlin.String
import kotlin.collections.List

/** An object of a FHIR type, which gives its elements by name. */
public interface FhirObject {
  /**
   * Returns the name of the type, such as `Patient`, or the path of a BackboneElement, such as
   * `Patient.contact`.
   */
  public fun fhirType(): String

  /**
   * Returns the names of the type's elements in the order of its StructureDefinition; a choice
   * element is named without `[x]`.
   */
  public fun elementNames(): List<String>

  /**
   * Returns what this object holds for the element [name]; null if it holds nothing or the type has
   * no such element.
   */
  public fun getElement(name: String): Any?
}
