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

import dev.ohs.fhir.model.r5.Location
import dev.ohs.fhir.model.r5.TypeElements
import kotlin.Any
import kotlin.String

internal object LocationElements :
  TypeElements(
    "Location",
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
      "status",
      "operationalStatus",
      "name",
      "alias",
      "description",
      "mode",
      "type",
      "contact",
      "address",
      "form",
      "position",
      "managingOrganization",
      "partOf",
      "characteristic",
      "hoursOfOperation",
      "virtualService",
      "endpoint",
    ),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Location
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
      "status" -> value.status
      "operationalStatus" -> value.operationalStatus
      "name" -> value.name
      "alias" -> value.alias
      "description" -> value.description
      "mode" -> value.mode
      "type" -> value.type
      "contact" -> value.contact
      "address" -> value.address
      "form" -> value.form
      "position" -> value.position
      "managingOrganization" -> value.managingOrganization
      "partOf" -> value.partOf
      "characteristic" -> value.characteristic
      "hoursOfOperation" -> value.hoursOfOperation
      "virtualService" -> value.virtualService
      "endpoint" -> value.endpoint
      else -> null
    }
  }
}

internal object LocationPositionElements :
  TypeElements(
    "Location.position",
    listOf("id", "extension", "modifierExtension", "longitude", "latitude", "altitude"),
  ) {
  override fun `get`(`value`: Any, name: String): Any? {
    value as Location.Position
    return when (name) {
      "id" -> value.id
      "extension" -> value.extension
      "modifierExtension" -> value.modifierExtension
      "longitude" -> value.longitude
      "latitude" -> value.latitude
      "altitude" -> value.altitude
      else -> null
    }
  }
}
