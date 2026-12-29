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

package dev.ohs.fhir.model.test

import dev.ohs.fhir.model.r4.Id as R4Id
import dev.ohs.fhir.model.r4.Patient as R4Patient
import dev.ohs.fhir.model.r4.Resource as R4Resource
import dev.ohs.fhir.model.r4.typeElementsOf as r4TypeElementsOf
import dev.ohs.fhir.model.r4b.Id as R4bId
import dev.ohs.fhir.model.r4b.Patient as R4bPatient
import dev.ohs.fhir.model.r4b.Resource as R4bResource
import dev.ohs.fhir.model.r4b.typeElementsOf as r4bTypeElementsOf
import dev.ohs.fhir.model.r5.Id as R5Id
import dev.ohs.fhir.model.r5.Patient as R5Patient
import dev.ohs.fhir.model.r5.Resource as R5Resource
import dev.ohs.fhir.model.r5.typeElementsOf as r5TypeElementsOf
import io.kotest.core.spec.style.FunSpec
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertSame

private const val PATIENT =
  """
  {
    "resourceType": "Patient",
    "id": "p1",
    "birthDate": "2024-03-01",
    "deceasedBoolean": false,
    "contact": [{"name": {"family": "Musa"}}]
  }
  """

class TypeElementsTest :
  FunSpec({
    context("R4") {
      val patient = testJson.decodeFromString<R4Resource>(PATIENT) as R4Patient

      test("gives the type and the element names of a resource") {
        val elements = r4TypeElementsOf(patient)!!
        assertEquals("Patient", elements.type)
        assertEquals(listOf("id", "meta", "implicitRules"), elements.names.take(3))
        assertEquals(
          listOf("birthDate", "deceased"),
          elements.names.filter { it == "birthDate" || it == "deceased" },
        )
      }

      test("gives what an object holds for an element") {
        val elements = r4TypeElementsOf(patient)!!
        assertSame(patient.birthDate, elements.get(patient, "birthDate"))
        assertSame(patient.deceased, elements.get(patient, "deceased"))
        assertSame(patient.contact, elements.get(patient, "contact"))
        assertNull(elements.get(patient, "maritalStatus"))
        assertNull(elements.get(patient, "noSuchElement"))
      }

      test("names a BackboneElement by its path") {
        assertEquals("Patient.contact", r4TypeElementsOf(patient.contact.single())!!.type)
      }

      test("gives the type of the object, not of the type it extends") {
        assertEquals("id", r4TypeElementsOf(R4Id(value = "a"))!!.type)
      }

      test("gives null for an object that is not of a FHIR type") {
        assertNull(r4TypeElementsOf("text"))
      }
    }

    context("R4B") {
      val patient = testJson.decodeFromString<R4bResource>(PATIENT) as R4bPatient

      test("gives the type and the element names of a resource") {
        val elements = r4bTypeElementsOf(patient)!!
        assertEquals("Patient", elements.type)
        assertEquals(listOf("id", "meta", "implicitRules"), elements.names.take(3))
        assertEquals(
          listOf("birthDate", "deceased"),
          elements.names.filter { it == "birthDate" || it == "deceased" },
        )
      }

      test("gives what an object holds for an element") {
        val elements = r4bTypeElementsOf(patient)!!
        assertSame(patient.birthDate, elements.get(patient, "birthDate"))
        assertSame(patient.deceased, elements.get(patient, "deceased"))
        assertSame(patient.contact, elements.get(patient, "contact"))
        assertNull(elements.get(patient, "maritalStatus"))
        assertNull(elements.get(patient, "noSuchElement"))
      }

      test("names a BackboneElement by its path") {
        assertEquals("Patient.contact", r4bTypeElementsOf(patient.contact.single())!!.type)
      }

      test("gives the type of the object, not of the type it extends") {
        assertEquals("id", r4bTypeElementsOf(R4bId(value = "a"))!!.type)
      }

      test("gives null for an object that is not of a FHIR type") {
        assertNull(r4bTypeElementsOf("text"))
      }
    }

    context("R5") {
      val patient = testJson.decodeFromString<R5Resource>(PATIENT) as R5Patient

      test("gives the type and the element names of a resource") {
        val elements = r5TypeElementsOf(patient)!!
        assertEquals("Patient", elements.type)
        assertEquals(listOf("id", "meta", "implicitRules"), elements.names.take(3))
        assertEquals(
          listOf("birthDate", "deceased"),
          elements.names.filter { it == "birthDate" || it == "deceased" },
        )
      }

      test("gives what an object holds for an element") {
        val elements = r5TypeElementsOf(patient)!!
        assertSame(patient.birthDate, elements.get(patient, "birthDate"))
        assertSame(patient.deceased, elements.get(patient, "deceased"))
        assertSame(patient.contact, elements.get(patient, "contact"))
        assertNull(elements.get(patient, "maritalStatus"))
        assertNull(elements.get(patient, "noSuchElement"))
      }

      test("names a BackboneElement by its path") {
        assertEquals("Patient.contact", r5TypeElementsOf(patient.contact.single())!!.type)
      }

      test("gives the type of the object, not of the type it extends") {
        assertEquals("id", r5TypeElementsOf(R5Id(value = "a"))!!.type)
      }

      test("gives null for an object that is not of a FHIR type") {
        assertNull(r5TypeElementsOf("text"))
      }
    }
  })
