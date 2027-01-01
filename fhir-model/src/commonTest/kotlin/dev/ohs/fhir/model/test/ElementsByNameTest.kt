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

import dev.ohs.fhir.model.r4.Age as R4Age
import dev.ohs.fhir.model.r4.Dosage as R4Dosage
import dev.ohs.fhir.model.r4.Element as R4Element
import dev.ohs.fhir.model.r4.ExtensibleEnumeration as R4ExtensibleEnumeration
import dev.ohs.fhir.model.r4.FhirObject as R4FhirObject
import dev.ohs.fhir.model.r4.Id as R4Id
import dev.ohs.fhir.model.r4.Patient as R4Patient
import dev.ohs.fhir.model.r4.Resource as R4Resource
import dev.ohs.fhir.model.r4b.Age as R4bAge
import dev.ohs.fhir.model.r4b.Dosage as R4bDosage
import dev.ohs.fhir.model.r4b.Element as R4bElement
import dev.ohs.fhir.model.r4b.ExtensibleEnumeration as R4bExtensibleEnumeration
import dev.ohs.fhir.model.r4b.FhirObject as R4bFhirObject
import dev.ohs.fhir.model.r4b.Id as R4bId
import dev.ohs.fhir.model.r4b.Patient as R4bPatient
import dev.ohs.fhir.model.r4b.Resource as R4bResource
import dev.ohs.fhir.model.r5.Age as R5Age
import dev.ohs.fhir.model.r5.Dosage as R5Dosage
import dev.ohs.fhir.model.r5.Element as R5Element
import dev.ohs.fhir.model.r5.ExtensibleEnumeration as R5ExtensibleEnumeration
import dev.ohs.fhir.model.r5.FhirObject as R5FhirObject
import dev.ohs.fhir.model.r5.Id as R5Id
import dev.ohs.fhir.model.r5.Patient as R5Patient
import dev.ohs.fhir.model.r5.Resource as R5Resource
import io.kotest.core.spec.style.FunSpec
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertSame
import kotlin.test.assertTrue

private const val PATIENT =
  """
  {
    "resourceType": "Patient",
    "id": "p1",
    "name": [{"family": "Musa"}],
    "gender": "female",
    "birthDate": "2024-03-01",
    "deceasedBoolean": false,
    "contact": [{"name": {"family": "Musa"}}]
  }
  """

class ElementsByNameTest :
  FunSpec({
    context("R4") {
      val patient = testJson.decodeFromString<R4Resource>(PATIENT) as R4Patient

      test("gives the type and the element names of a resource") {
        assertEquals("Patient", patient.fhirType())
        assertEquals(listOf("id", "meta", "implicitRules"), patient.elementNames().take(3))
        assertEquals(
          listOf("birthDate", "deceased"),
          patient.elementNames().filter { it == "birthDate" || it == "deceased" },
        )
      }

      test("gives what an object holds for an element") {
        assertSame(patient.birthDate, patient.getElement("birthDate"))
        assertSame(patient.deceased, patient.getElement("deceased"))
        assertSame(patient.contact, patient.getElement("contact"))
        assertSame(patient.name, patient.getElement("name"))
        assertNull(patient.getElement("maritalStatus"))
        assertNull(patient.getElement("noSuchElement"))
      }

      test("names a BackboneElement by its path") {
        assertEquals("Patient.contact", patient.contact.single().fhirType())
      }

      test("gives the elements of the class of the object, not of the class it extends") {
        assertEquals("id", R4Id(value = "a").fhirType())
        assertEquals("Age", R4Age().fhirType())
        assertTrue("comparator" in R4Age().elementNames())
        val dosage: R4Element = R4Dosage()
        assertEquals("Dosage", dosage.fhirType())
        assertTrue("doseAndRate" in dosage.elementNames())
        assertEquals(listOf("id", "extension"), R4Element().elementNames())
      }

      test("gives the elements of an enumeration") {
        val gender: R4FhirObject = patient.gender!!
        assertEquals("code", gender.fhirType())
        assertEquals(listOf("id", "extension", "value"), gender.elementNames())
        assertSame(patient.gender!!.value, gender.getElement("value"))
        assertEquals("x", R4ExtensibleEnumeration.Custom("x").getElement("value"))
      }
    }

    context("R4B") {
      val patient = testJson.decodeFromString<R4bResource>(PATIENT) as R4bPatient

      test("gives the type and the element names of a resource") {
        assertEquals("Patient", patient.fhirType())
        assertEquals(listOf("id", "meta", "implicitRules"), patient.elementNames().take(3))
        assertEquals(
          listOf("birthDate", "deceased"),
          patient.elementNames().filter { it == "birthDate" || it == "deceased" },
        )
      }

      test("gives what an object holds for an element") {
        assertSame(patient.birthDate, patient.getElement("birthDate"))
        assertSame(patient.deceased, patient.getElement("deceased"))
        assertSame(patient.contact, patient.getElement("contact"))
        assertSame(patient.name, patient.getElement("name"))
        assertNull(patient.getElement("maritalStatus"))
        assertNull(patient.getElement("noSuchElement"))
      }

      test("names a BackboneElement by its path") {
        assertEquals("Patient.contact", patient.contact.single().fhirType())
      }

      test("gives the elements of the class of the object, not of the class it extends") {
        assertEquals("id", R4bId(value = "a").fhirType())
        assertEquals("Age", R4bAge().fhirType())
        assertTrue("comparator" in R4bAge().elementNames())
        val dosage: R4bElement = R4bDosage()
        assertEquals("Dosage", dosage.fhirType())
        assertTrue("doseAndRate" in dosage.elementNames())
        assertEquals(listOf("id", "extension"), R4bElement().elementNames())
      }

      test("gives the elements of an enumeration") {
        val gender: R4bFhirObject = patient.gender!!
        assertEquals("code", gender.fhirType())
        assertEquals(listOf("id", "extension", "value"), gender.elementNames())
        assertSame(patient.gender!!.value, gender.getElement("value"))
        assertEquals("x", R4bExtensibleEnumeration.Custom("x").getElement("value"))
      }
    }

    context("R5") {
      val patient = testJson.decodeFromString<R5Resource>(PATIENT) as R5Patient

      test("gives the type and the element names of a resource") {
        assertEquals("Patient", patient.fhirType())
        assertEquals(listOf("id", "meta", "implicitRules"), patient.elementNames().take(3))
        assertEquals(
          listOf("birthDate", "deceased"),
          patient.elementNames().filter { it == "birthDate" || it == "deceased" },
        )
      }

      test("gives what an object holds for an element") {
        assertSame(patient.birthDate, patient.getElement("birthDate"))
        assertSame(patient.deceased, patient.getElement("deceased"))
        assertSame(patient.contact, patient.getElement("contact"))
        assertSame(patient.name, patient.getElement("name"))
        assertNull(patient.getElement("maritalStatus"))
        assertNull(patient.getElement("noSuchElement"))
      }

      test("names a BackboneElement by its path") {
        assertEquals("Patient.contact", patient.contact.single().fhirType())
      }

      test("gives the elements of the class of the object, not of the class it extends") {
        assertEquals("id", R5Id(value = "a").fhirType())
        assertEquals("Age", R5Age().fhirType())
        assertTrue("comparator" in R5Age().elementNames())
        val dosage: R5Element = R5Dosage()
        assertEquals("Dosage", dosage.fhirType())
        assertTrue("doseAndRate" in dosage.elementNames())
        assertEquals(listOf("id", "extension"), R5Element().elementNames())
      }

      test("gives the elements of an enumeration") {
        val gender: R5FhirObject = patient.gender!!
        assertEquals("code", gender.fhirType())
        assertEquals(listOf("id", "extension", "value"), gender.elementNames())
        assertSame(patient.gender!!.value, gender.getElement("value"))
        assertEquals("x", R5ExtensibleEnumeration.Custom("x").getElement("value"))
      }
    }
  })
