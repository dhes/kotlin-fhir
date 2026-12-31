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

import dev.ohs.fhir.model.r4b.elements.AccountCoverageElements
import dev.ohs.fhir.model.r4b.elements.AccountElements
import dev.ohs.fhir.model.r4b.elements.AccountGuarantorElements
import dev.ohs.fhir.model.r4b.elements.ActivityDefinitionDynamicValueElements
import dev.ohs.fhir.model.r4b.elements.ActivityDefinitionElements
import dev.ohs.fhir.model.r4b.elements.ActivityDefinitionParticipantElements
import dev.ohs.fhir.model.r4b.elements.AddressElements
import dev.ohs.fhir.model.r4b.elements.AdministrableProductDefinitionElements
import dev.ohs.fhir.model.r4b.elements.AdministrableProductDefinitionPropertyElements
import dev.ohs.fhir.model.r4b.elements.AdministrableProductDefinitionRouteOfAdministrationElements
import dev.ohs.fhir.model.r4b.elements.AdministrableProductDefinitionRouteOfAdministrationTargetSpeciesElements
import dev.ohs.fhir.model.r4b.elements.AdministrableProductDefinitionRouteOfAdministrationTargetSpeciesWithdrawalPeriodElements
import dev.ohs.fhir.model.r4b.elements.AdverseEventElements
import dev.ohs.fhir.model.r4b.elements.AdverseEventSuspectEntityCausalityElements
import dev.ohs.fhir.model.r4b.elements.AdverseEventSuspectEntityElements
import dev.ohs.fhir.model.r4b.elements.AgeElements
import dev.ohs.fhir.model.r4b.elements.AllergyIntoleranceElements
import dev.ohs.fhir.model.r4b.elements.AllergyIntoleranceReactionElements
import dev.ohs.fhir.model.r4b.elements.AnnotationElements
import dev.ohs.fhir.model.r4b.elements.AppointmentElements
import dev.ohs.fhir.model.r4b.elements.AppointmentParticipantElements
import dev.ohs.fhir.model.r4b.elements.AppointmentResponseElements
import dev.ohs.fhir.model.r4b.elements.AttachmentElements
import dev.ohs.fhir.model.r4b.elements.AuditEventAgentElements
import dev.ohs.fhir.model.r4b.elements.AuditEventAgentNetworkElements
import dev.ohs.fhir.model.r4b.elements.AuditEventElements
import dev.ohs.fhir.model.r4b.elements.AuditEventEntityDetailElements
import dev.ohs.fhir.model.r4b.elements.AuditEventEntityElements
import dev.ohs.fhir.model.r4b.elements.AuditEventSourceElements
import dev.ohs.fhir.model.r4b.elements.BackboneElementElements
import dev.ohs.fhir.model.r4b.elements.Base64BinaryElements
import dev.ohs.fhir.model.r4b.elements.BasicElements
import dev.ohs.fhir.model.r4b.elements.BinaryElements
import dev.ohs.fhir.model.r4b.elements.BiologicallyDerivedProductCollectionElements
import dev.ohs.fhir.model.r4b.elements.BiologicallyDerivedProductElements
import dev.ohs.fhir.model.r4b.elements.BiologicallyDerivedProductManipulationElements
import dev.ohs.fhir.model.r4b.elements.BiologicallyDerivedProductProcessingElements
import dev.ohs.fhir.model.r4b.elements.BiologicallyDerivedProductStorageElements
import dev.ohs.fhir.model.r4b.elements.BodyStructureElements
import dev.ohs.fhir.model.r4b.elements.BooleanElements
import dev.ohs.fhir.model.r4b.elements.BundleElements
import dev.ohs.fhir.model.r4b.elements.BundleEntryElements
import dev.ohs.fhir.model.r4b.elements.BundleEntryRequestElements
import dev.ohs.fhir.model.r4b.elements.BundleEntryResponseElements
import dev.ohs.fhir.model.r4b.elements.BundleEntrySearchElements
import dev.ohs.fhir.model.r4b.elements.BundleLinkElements
import dev.ohs.fhir.model.r4b.elements.CanonicalElements
import dev.ohs.fhir.model.r4b.elements.CapabilityStatementDocumentElements
import dev.ohs.fhir.model.r4b.elements.CapabilityStatementElements
import dev.ohs.fhir.model.r4b.elements.CapabilityStatementImplementationElements
import dev.ohs.fhir.model.r4b.elements.CapabilityStatementMessagingElements
import dev.ohs.fhir.model.r4b.elements.CapabilityStatementMessagingEndpointElements
import dev.ohs.fhir.model.r4b.elements.CapabilityStatementMessagingSupportedMessageElements
import dev.ohs.fhir.model.r4b.elements.CapabilityStatementRestElements
import dev.ohs.fhir.model.r4b.elements.CapabilityStatementRestInteractionElements
import dev.ohs.fhir.model.r4b.elements.CapabilityStatementRestResourceElements
import dev.ohs.fhir.model.r4b.elements.CapabilityStatementRestResourceInteractionElements
import dev.ohs.fhir.model.r4b.elements.CapabilityStatementRestResourceOperationElements
import dev.ohs.fhir.model.r4b.elements.CapabilityStatementRestResourceSearchParamElements
import dev.ohs.fhir.model.r4b.elements.CapabilityStatementRestSecurityElements
import dev.ohs.fhir.model.r4b.elements.CapabilityStatementSoftwareElements
import dev.ohs.fhir.model.r4b.elements.CarePlanActivityDetailElements
import dev.ohs.fhir.model.r4b.elements.CarePlanActivityElements
import dev.ohs.fhir.model.r4b.elements.CarePlanElements
import dev.ohs.fhir.model.r4b.elements.CareTeamElements
import dev.ohs.fhir.model.r4b.elements.CareTeamParticipantElements
import dev.ohs.fhir.model.r4b.elements.CatalogEntryElements
import dev.ohs.fhir.model.r4b.elements.CatalogEntryRelatedEntryElements
import dev.ohs.fhir.model.r4b.elements.ChargeItemDefinitionApplicabilityElements
import dev.ohs.fhir.model.r4b.elements.ChargeItemDefinitionElements
import dev.ohs.fhir.model.r4b.elements.ChargeItemDefinitionPropertyGroupElements
import dev.ohs.fhir.model.r4b.elements.ChargeItemDefinitionPropertyGroupPriceComponentElements
import dev.ohs.fhir.model.r4b.elements.ChargeItemElements
import dev.ohs.fhir.model.r4b.elements.ChargeItemPerformerElements
import dev.ohs.fhir.model.r4b.elements.CitationCitedArtifactAbstractElements
import dev.ohs.fhir.model.r4b.elements.CitationCitedArtifactClassificationElements
import dev.ohs.fhir.model.r4b.elements.CitationCitedArtifactClassificationWhoClassifiedElements
import dev.ohs.fhir.model.r4b.elements.CitationCitedArtifactContributorshipElements
import dev.ohs.fhir.model.r4b.elements.CitationCitedArtifactContributorshipEntryAffiliationInfoElements
import dev.ohs.fhir.model.r4b.elements.CitationCitedArtifactContributorshipEntryContributionInstanceElements
import dev.ohs.fhir.model.r4b.elements.CitationCitedArtifactContributorshipEntryElements
import dev.ohs.fhir.model.r4b.elements.CitationCitedArtifactContributorshipSummaryElements
import dev.ohs.fhir.model.r4b.elements.CitationCitedArtifactElements
import dev.ohs.fhir.model.r4b.elements.CitationCitedArtifactPartElements
import dev.ohs.fhir.model.r4b.elements.CitationCitedArtifactPublicationFormElements
import dev.ohs.fhir.model.r4b.elements.CitationCitedArtifactPublicationFormPeriodicReleaseDateOfPublicationElements
import dev.ohs.fhir.model.r4b.elements.CitationCitedArtifactPublicationFormPeriodicReleaseElements
import dev.ohs.fhir.model.r4b.elements.CitationCitedArtifactPublicationFormPublishedInElements
import dev.ohs.fhir.model.r4b.elements.CitationCitedArtifactRelatesToElements
import dev.ohs.fhir.model.r4b.elements.CitationCitedArtifactStatusDateElements
import dev.ohs.fhir.model.r4b.elements.CitationCitedArtifactTitleElements
import dev.ohs.fhir.model.r4b.elements.CitationCitedArtifactVersionElements
import dev.ohs.fhir.model.r4b.elements.CitationCitedArtifactWebLocationElements
import dev.ohs.fhir.model.r4b.elements.CitationClassificationElements
import dev.ohs.fhir.model.r4b.elements.CitationElements
import dev.ohs.fhir.model.r4b.elements.CitationRelatesToElements
import dev.ohs.fhir.model.r4b.elements.CitationStatusDateElements
import dev.ohs.fhir.model.r4b.elements.CitationSummaryElements
import dev.ohs.fhir.model.r4b.elements.ClaimAccidentElements
import dev.ohs.fhir.model.r4b.elements.ClaimCareTeamElements
import dev.ohs.fhir.model.r4b.elements.ClaimDiagnosisElements
import dev.ohs.fhir.model.r4b.elements.ClaimElements
import dev.ohs.fhir.model.r4b.elements.ClaimInsuranceElements
import dev.ohs.fhir.model.r4b.elements.ClaimItemDetailElements
import dev.ohs.fhir.model.r4b.elements.ClaimItemDetailSubDetailElements
import dev.ohs.fhir.model.r4b.elements.ClaimItemElements
import dev.ohs.fhir.model.r4b.elements.ClaimPayeeElements
import dev.ohs.fhir.model.r4b.elements.ClaimProcedureElements
import dev.ohs.fhir.model.r4b.elements.ClaimRelatedElements
import dev.ohs.fhir.model.r4b.elements.ClaimResponseAddItemDetailElements
import dev.ohs.fhir.model.r4b.elements.ClaimResponseAddItemDetailSubDetailElements
import dev.ohs.fhir.model.r4b.elements.ClaimResponseAddItemElements
import dev.ohs.fhir.model.r4b.elements.ClaimResponseElements
import dev.ohs.fhir.model.r4b.elements.ClaimResponseErrorElements
import dev.ohs.fhir.model.r4b.elements.ClaimResponseInsuranceElements
import dev.ohs.fhir.model.r4b.elements.ClaimResponseItemAdjudicationElements
import dev.ohs.fhir.model.r4b.elements.ClaimResponseItemDetailElements
import dev.ohs.fhir.model.r4b.elements.ClaimResponseItemDetailSubDetailElements
import dev.ohs.fhir.model.r4b.elements.ClaimResponseItemElements
import dev.ohs.fhir.model.r4b.elements.ClaimResponsePaymentElements
import dev.ohs.fhir.model.r4b.elements.ClaimResponseProcessNoteElements
import dev.ohs.fhir.model.r4b.elements.ClaimResponseTotalElements
import dev.ohs.fhir.model.r4b.elements.ClaimSupportingInfoElements
import dev.ohs.fhir.model.r4b.elements.ClinicalImpressionElements
import dev.ohs.fhir.model.r4b.elements.ClinicalImpressionFindingElements
import dev.ohs.fhir.model.r4b.elements.ClinicalImpressionInvestigationElements
import dev.ohs.fhir.model.r4b.elements.ClinicalUseDefinitionContraindicationElements
import dev.ohs.fhir.model.r4b.elements.ClinicalUseDefinitionContraindicationOtherTherapyElements
import dev.ohs.fhir.model.r4b.elements.ClinicalUseDefinitionElements
import dev.ohs.fhir.model.r4b.elements.ClinicalUseDefinitionIndicationElements
import dev.ohs.fhir.model.r4b.elements.ClinicalUseDefinitionInteractionElements
import dev.ohs.fhir.model.r4b.elements.ClinicalUseDefinitionInteractionInteractantElements
import dev.ohs.fhir.model.r4b.elements.ClinicalUseDefinitionUndesirableEffectElements
import dev.ohs.fhir.model.r4b.elements.ClinicalUseDefinitionWarningElements
import dev.ohs.fhir.model.r4b.elements.CodeElements
import dev.ohs.fhir.model.r4b.elements.CodeSystemConceptDesignationElements
import dev.ohs.fhir.model.r4b.elements.CodeSystemConceptElements
import dev.ohs.fhir.model.r4b.elements.CodeSystemConceptPropertyElements
import dev.ohs.fhir.model.r4b.elements.CodeSystemElements
import dev.ohs.fhir.model.r4b.elements.CodeSystemFilterElements
import dev.ohs.fhir.model.r4b.elements.CodeSystemPropertyElements
import dev.ohs.fhir.model.r4b.elements.CodeableConceptElements
import dev.ohs.fhir.model.r4b.elements.CodeableReferenceElements
import dev.ohs.fhir.model.r4b.elements.CodingElements
import dev.ohs.fhir.model.r4b.elements.CommunicationElements
import dev.ohs.fhir.model.r4b.elements.CommunicationPayloadElements
import dev.ohs.fhir.model.r4b.elements.CommunicationRequestElements
import dev.ohs.fhir.model.r4b.elements.CommunicationRequestPayloadElements
import dev.ohs.fhir.model.r4b.elements.CompartmentDefinitionElements
import dev.ohs.fhir.model.r4b.elements.CompartmentDefinitionResourceElements
import dev.ohs.fhir.model.r4b.elements.CompositionAttesterElements
import dev.ohs.fhir.model.r4b.elements.CompositionElements
import dev.ohs.fhir.model.r4b.elements.CompositionEventElements
import dev.ohs.fhir.model.r4b.elements.CompositionRelatesToElements
import dev.ohs.fhir.model.r4b.elements.CompositionSectionElements
import dev.ohs.fhir.model.r4b.elements.ConceptMapElements
import dev.ohs.fhir.model.r4b.elements.ConceptMapGroupElementElements
import dev.ohs.fhir.model.r4b.elements.ConceptMapGroupElementTargetDependsOnElements
import dev.ohs.fhir.model.r4b.elements.ConceptMapGroupElementTargetElements
import dev.ohs.fhir.model.r4b.elements.ConceptMapGroupElements
import dev.ohs.fhir.model.r4b.elements.ConceptMapGroupUnmappedElements
import dev.ohs.fhir.model.r4b.elements.ConditionElements
import dev.ohs.fhir.model.r4b.elements.ConditionEvidenceElements
import dev.ohs.fhir.model.r4b.elements.ConditionStageElements
import dev.ohs.fhir.model.r4b.elements.ConsentElements
import dev.ohs.fhir.model.r4b.elements.ConsentPolicyElements
import dev.ohs.fhir.model.r4b.elements.ConsentProvisionActorElements
import dev.ohs.fhir.model.r4b.elements.ConsentProvisionDataElements
import dev.ohs.fhir.model.r4b.elements.ConsentProvisionElements
import dev.ohs.fhir.model.r4b.elements.ConsentVerificationElements
import dev.ohs.fhir.model.r4b.elements.ContactDetailElements
import dev.ohs.fhir.model.r4b.elements.ContactPointElements
import dev.ohs.fhir.model.r4b.elements.ContractContentDefinitionElements
import dev.ohs.fhir.model.r4b.elements.ContractElements
import dev.ohs.fhir.model.r4b.elements.ContractFriendlyElements
import dev.ohs.fhir.model.r4b.elements.ContractLegalElements
import dev.ohs.fhir.model.r4b.elements.ContractRuleElements
import dev.ohs.fhir.model.r4b.elements.ContractSignerElements
import dev.ohs.fhir.model.r4b.elements.ContractTermActionElements
import dev.ohs.fhir.model.r4b.elements.ContractTermActionSubjectElements
import dev.ohs.fhir.model.r4b.elements.ContractTermAssetContextElements
import dev.ohs.fhir.model.r4b.elements.ContractTermAssetElements
import dev.ohs.fhir.model.r4b.elements.ContractTermAssetValuedItemElements
import dev.ohs.fhir.model.r4b.elements.ContractTermElements
import dev.ohs.fhir.model.r4b.elements.ContractTermOfferAnswerElements
import dev.ohs.fhir.model.r4b.elements.ContractTermOfferElements
import dev.ohs.fhir.model.r4b.elements.ContractTermOfferPartyElements
import dev.ohs.fhir.model.r4b.elements.ContractTermSecurityLabelElements
import dev.ohs.fhir.model.r4b.elements.ContributorElements
import dev.ohs.fhir.model.r4b.elements.CountElements
import dev.ohs.fhir.model.r4b.elements.CoverageClassElements
import dev.ohs.fhir.model.r4b.elements.CoverageCostToBeneficiaryElements
import dev.ohs.fhir.model.r4b.elements.CoverageCostToBeneficiaryExceptionElements
import dev.ohs.fhir.model.r4b.elements.CoverageElements
import dev.ohs.fhir.model.r4b.elements.CoverageEligibilityRequestElements
import dev.ohs.fhir.model.r4b.elements.CoverageEligibilityRequestInsuranceElements
import dev.ohs.fhir.model.r4b.elements.CoverageEligibilityRequestItemDiagnosisElements
import dev.ohs.fhir.model.r4b.elements.CoverageEligibilityRequestItemElements
import dev.ohs.fhir.model.r4b.elements.CoverageEligibilityRequestSupportingInfoElements
import dev.ohs.fhir.model.r4b.elements.CoverageEligibilityResponseElements
import dev.ohs.fhir.model.r4b.elements.CoverageEligibilityResponseErrorElements
import dev.ohs.fhir.model.r4b.elements.CoverageEligibilityResponseInsuranceElements
import dev.ohs.fhir.model.r4b.elements.CoverageEligibilityResponseInsuranceItemBenefitElements
import dev.ohs.fhir.model.r4b.elements.CoverageEligibilityResponseInsuranceItemElements
import dev.ohs.fhir.model.r4b.elements.DataRequirementCodeFilterElements
import dev.ohs.fhir.model.r4b.elements.DataRequirementDateFilterElements
import dev.ohs.fhir.model.r4b.elements.DataRequirementElements
import dev.ohs.fhir.model.r4b.elements.DataRequirementSortElements
import dev.ohs.fhir.model.r4b.elements.DataTypeElements
import dev.ohs.fhir.model.r4b.elements.DateElements
import dev.ohs.fhir.model.r4b.elements.DateTimeElements
import dev.ohs.fhir.model.r4b.elements.DecimalElements
import dev.ohs.fhir.model.r4b.elements.DetectedIssueElements
import dev.ohs.fhir.model.r4b.elements.DetectedIssueEvidenceElements
import dev.ohs.fhir.model.r4b.elements.DetectedIssueMitigationElements
import dev.ohs.fhir.model.r4b.elements.DeviceDefinitionCapabilityElements
import dev.ohs.fhir.model.r4b.elements.DeviceDefinitionDeviceNameElements
import dev.ohs.fhir.model.r4b.elements.DeviceDefinitionElements
import dev.ohs.fhir.model.r4b.elements.DeviceDefinitionMaterialElements
import dev.ohs.fhir.model.r4b.elements.DeviceDefinitionPropertyElements
import dev.ohs.fhir.model.r4b.elements.DeviceDefinitionSpecializationElements
import dev.ohs.fhir.model.r4b.elements.DeviceDefinitionUdiDeviceIdentifierElements
import dev.ohs.fhir.model.r4b.elements.DeviceDeviceNameElements
import dev.ohs.fhir.model.r4b.elements.DeviceElements
import dev.ohs.fhir.model.r4b.elements.DeviceMetricCalibrationElements
import dev.ohs.fhir.model.r4b.elements.DeviceMetricElements
import dev.ohs.fhir.model.r4b.elements.DevicePropertyElements
import dev.ohs.fhir.model.r4b.elements.DeviceRequestElements
import dev.ohs.fhir.model.r4b.elements.DeviceRequestParameterElements
import dev.ohs.fhir.model.r4b.elements.DeviceSpecializationElements
import dev.ohs.fhir.model.r4b.elements.DeviceUdiCarrierElements
import dev.ohs.fhir.model.r4b.elements.DeviceUseStatementElements
import dev.ohs.fhir.model.r4b.elements.DeviceVersionElements
import dev.ohs.fhir.model.r4b.elements.DiagnosticReportElements
import dev.ohs.fhir.model.r4b.elements.DiagnosticReportMediaElements
import dev.ohs.fhir.model.r4b.elements.DistanceElements
import dev.ohs.fhir.model.r4b.elements.DocumentManifestElements
import dev.ohs.fhir.model.r4b.elements.DocumentManifestRelatedElements
import dev.ohs.fhir.model.r4b.elements.DocumentReferenceContentElements
import dev.ohs.fhir.model.r4b.elements.DocumentReferenceContextElements
import dev.ohs.fhir.model.r4b.elements.DocumentReferenceElements
import dev.ohs.fhir.model.r4b.elements.DocumentReferenceRelatesToElements
import dev.ohs.fhir.model.r4b.elements.DomainResourceElements
import dev.ohs.fhir.model.r4b.elements.DosageDoseAndRateElements
import dev.ohs.fhir.model.r4b.elements.DosageElements
import dev.ohs.fhir.model.r4b.elements.DurationElements
import dev.ohs.fhir.model.r4b.elements.ElementDefinitionBaseElements
import dev.ohs.fhir.model.r4b.elements.ElementDefinitionBindingElements
import dev.ohs.fhir.model.r4b.elements.ElementDefinitionConstraintElements
import dev.ohs.fhir.model.r4b.elements.ElementDefinitionElements
import dev.ohs.fhir.model.r4b.elements.ElementDefinitionExampleElements
import dev.ohs.fhir.model.r4b.elements.ElementDefinitionMappingElements
import dev.ohs.fhir.model.r4b.elements.ElementDefinitionSlicingDiscriminatorElements
import dev.ohs.fhir.model.r4b.elements.ElementDefinitionSlicingElements
import dev.ohs.fhir.model.r4b.elements.ElementDefinitionTypeElements
import dev.ohs.fhir.model.r4b.elements.ElementElements
import dev.ohs.fhir.model.r4b.elements.EncounterClassHistoryElements
import dev.ohs.fhir.model.r4b.elements.EncounterDiagnosisElements
import dev.ohs.fhir.model.r4b.elements.EncounterElements
import dev.ohs.fhir.model.r4b.elements.EncounterHospitalizationElements
import dev.ohs.fhir.model.r4b.elements.EncounterLocationElements
import dev.ohs.fhir.model.r4b.elements.EncounterParticipantElements
import dev.ohs.fhir.model.r4b.elements.EncounterStatusHistoryElements
import dev.ohs.fhir.model.r4b.elements.EndpointElements
import dev.ohs.fhir.model.r4b.elements.EnrollmentRequestElements
import dev.ohs.fhir.model.r4b.elements.EnrollmentResponseElements
import dev.ohs.fhir.model.r4b.elements.EpisodeOfCareDiagnosisElements
import dev.ohs.fhir.model.r4b.elements.EpisodeOfCareElements
import dev.ohs.fhir.model.r4b.elements.EpisodeOfCareStatusHistoryElements
import dev.ohs.fhir.model.r4b.elements.EventDefinitionElements
import dev.ohs.fhir.model.r4b.elements.EvidenceCertaintyElements
import dev.ohs.fhir.model.r4b.elements.EvidenceElements
import dev.ohs.fhir.model.r4b.elements.EvidenceReportElements
import dev.ohs.fhir.model.r4b.elements.EvidenceReportRelatesToElements
import dev.ohs.fhir.model.r4b.elements.EvidenceReportSectionElements
import dev.ohs.fhir.model.r4b.elements.EvidenceReportSubjectCharacteristicElements
import dev.ohs.fhir.model.r4b.elements.EvidenceReportSubjectElements
import dev.ohs.fhir.model.r4b.elements.EvidenceStatisticAttributeEstimateElements
import dev.ohs.fhir.model.r4b.elements.EvidenceStatisticElements
import dev.ohs.fhir.model.r4b.elements.EvidenceStatisticModelCharacteristicElements
import dev.ohs.fhir.model.r4b.elements.EvidenceStatisticModelCharacteristicVariableElements
import dev.ohs.fhir.model.r4b.elements.EvidenceStatisticSampleSizeElements
import dev.ohs.fhir.model.r4b.elements.EvidenceVariableCategoryElements
import dev.ohs.fhir.model.r4b.elements.EvidenceVariableCharacteristicElements
import dev.ohs.fhir.model.r4b.elements.EvidenceVariableCharacteristicTimeFromStartElements
import dev.ohs.fhir.model.r4b.elements.EvidenceVariableDefinitionElements
import dev.ohs.fhir.model.r4b.elements.EvidenceVariableElements
import dev.ohs.fhir.model.r4b.elements.ExampleScenarioActorElements
import dev.ohs.fhir.model.r4b.elements.ExampleScenarioElements
import dev.ohs.fhir.model.r4b.elements.ExampleScenarioInstanceContainedInstanceElements
import dev.ohs.fhir.model.r4b.elements.ExampleScenarioInstanceElements
import dev.ohs.fhir.model.r4b.elements.ExampleScenarioInstanceVersionElements
import dev.ohs.fhir.model.r4b.elements.ExampleScenarioProcessElements
import dev.ohs.fhir.model.r4b.elements.ExampleScenarioProcessStepAlternativeElements
import dev.ohs.fhir.model.r4b.elements.ExampleScenarioProcessStepElements
import dev.ohs.fhir.model.r4b.elements.ExampleScenarioProcessStepOperationElements
import dev.ohs.fhir.model.r4b.elements.ExplanationOfBenefitAccidentElements
import dev.ohs.fhir.model.r4b.elements.ExplanationOfBenefitAddItemDetailElements
import dev.ohs.fhir.model.r4b.elements.ExplanationOfBenefitAddItemDetailSubDetailElements
import dev.ohs.fhir.model.r4b.elements.ExplanationOfBenefitAddItemElements
import dev.ohs.fhir.model.r4b.elements.ExplanationOfBenefitBenefitBalanceElements
import dev.ohs.fhir.model.r4b.elements.ExplanationOfBenefitBenefitBalanceFinancialElements
import dev.ohs.fhir.model.r4b.elements.ExplanationOfBenefitCareTeamElements
import dev.ohs.fhir.model.r4b.elements.ExplanationOfBenefitDiagnosisElements
import dev.ohs.fhir.model.r4b.elements.ExplanationOfBenefitElements
import dev.ohs.fhir.model.r4b.elements.ExplanationOfBenefitInsuranceElements
import dev.ohs.fhir.model.r4b.elements.ExplanationOfBenefitItemAdjudicationElements
import dev.ohs.fhir.model.r4b.elements.ExplanationOfBenefitItemDetailElements
import dev.ohs.fhir.model.r4b.elements.ExplanationOfBenefitItemDetailSubDetailElements
import dev.ohs.fhir.model.r4b.elements.ExplanationOfBenefitItemElements
import dev.ohs.fhir.model.r4b.elements.ExplanationOfBenefitPayeeElements
import dev.ohs.fhir.model.r4b.elements.ExplanationOfBenefitPaymentElements
import dev.ohs.fhir.model.r4b.elements.ExplanationOfBenefitProcedureElements
import dev.ohs.fhir.model.r4b.elements.ExplanationOfBenefitProcessNoteElements
import dev.ohs.fhir.model.r4b.elements.ExplanationOfBenefitRelatedElements
import dev.ohs.fhir.model.r4b.elements.ExplanationOfBenefitSupportingInfoElements
import dev.ohs.fhir.model.r4b.elements.ExplanationOfBenefitTotalElements
import dev.ohs.fhir.model.r4b.elements.ExpressionElements
import dev.ohs.fhir.model.r4b.elements.ExtensionElements
import dev.ohs.fhir.model.r4b.elements.FamilyMemberHistoryConditionElements
import dev.ohs.fhir.model.r4b.elements.FamilyMemberHistoryElements
import dev.ohs.fhir.model.r4b.elements.FlagElements
import dev.ohs.fhir.model.r4b.elements.GoalElements
import dev.ohs.fhir.model.r4b.elements.GoalTargetElements
import dev.ohs.fhir.model.r4b.elements.GraphDefinitionElements
import dev.ohs.fhir.model.r4b.elements.GraphDefinitionLinkElements
import dev.ohs.fhir.model.r4b.elements.GraphDefinitionLinkTargetCompartmentElements
import dev.ohs.fhir.model.r4b.elements.GraphDefinitionLinkTargetElements
import dev.ohs.fhir.model.r4b.elements.GroupCharacteristicElements
import dev.ohs.fhir.model.r4b.elements.GroupElements
import dev.ohs.fhir.model.r4b.elements.GroupMemberElements
import dev.ohs.fhir.model.r4b.elements.GuidanceResponseElements
import dev.ohs.fhir.model.r4b.elements.HealthcareServiceAvailableTimeElements
import dev.ohs.fhir.model.r4b.elements.HealthcareServiceElements
import dev.ohs.fhir.model.r4b.elements.HealthcareServiceEligibilityElements
import dev.ohs.fhir.model.r4b.elements.HealthcareServiceNotAvailableElements
import dev.ohs.fhir.model.r4b.elements.HumanNameElements
import dev.ohs.fhir.model.r4b.elements.IdElements
import dev.ohs.fhir.model.r4b.elements.IdentifierElements
import dev.ohs.fhir.model.r4b.elements.ImagingStudyElements
import dev.ohs.fhir.model.r4b.elements.ImagingStudySeriesElements
import dev.ohs.fhir.model.r4b.elements.ImagingStudySeriesInstanceElements
import dev.ohs.fhir.model.r4b.elements.ImagingStudySeriesPerformerElements
import dev.ohs.fhir.model.r4b.elements.ImmunizationEducationElements
import dev.ohs.fhir.model.r4b.elements.ImmunizationElements
import dev.ohs.fhir.model.r4b.elements.ImmunizationEvaluationElements
import dev.ohs.fhir.model.r4b.elements.ImmunizationPerformerElements
import dev.ohs.fhir.model.r4b.elements.ImmunizationProtocolAppliedElements
import dev.ohs.fhir.model.r4b.elements.ImmunizationReactionElements
import dev.ohs.fhir.model.r4b.elements.ImmunizationRecommendationElements
import dev.ohs.fhir.model.r4b.elements.ImmunizationRecommendationRecommendationDateCriterionElements
import dev.ohs.fhir.model.r4b.elements.ImmunizationRecommendationRecommendationElements
import dev.ohs.fhir.model.r4b.elements.ImplementationGuideDefinitionElements
import dev.ohs.fhir.model.r4b.elements.ImplementationGuideDefinitionGroupingElements
import dev.ohs.fhir.model.r4b.elements.ImplementationGuideDefinitionPageElements
import dev.ohs.fhir.model.r4b.elements.ImplementationGuideDefinitionParameterElements
import dev.ohs.fhir.model.r4b.elements.ImplementationGuideDefinitionResourceElements
import dev.ohs.fhir.model.r4b.elements.ImplementationGuideDefinitionTemplateElements
import dev.ohs.fhir.model.r4b.elements.ImplementationGuideDependsOnElements
import dev.ohs.fhir.model.r4b.elements.ImplementationGuideElements
import dev.ohs.fhir.model.r4b.elements.ImplementationGuideGlobalElements
import dev.ohs.fhir.model.r4b.elements.ImplementationGuideManifestElements
import dev.ohs.fhir.model.r4b.elements.ImplementationGuideManifestPageElements
import dev.ohs.fhir.model.r4b.elements.ImplementationGuideManifestResourceElements
import dev.ohs.fhir.model.r4b.elements.IngredientElements
import dev.ohs.fhir.model.r4b.elements.IngredientManufacturerElements
import dev.ohs.fhir.model.r4b.elements.IngredientSubstanceElements
import dev.ohs.fhir.model.r4b.elements.IngredientSubstanceStrengthElements
import dev.ohs.fhir.model.r4b.elements.IngredientSubstanceStrengthReferenceStrengthElements
import dev.ohs.fhir.model.r4b.elements.InstantElements
import dev.ohs.fhir.model.r4b.elements.InsurancePlanContactElements
import dev.ohs.fhir.model.r4b.elements.InsurancePlanCoverageBenefitElements
import dev.ohs.fhir.model.r4b.elements.InsurancePlanCoverageBenefitLimitElements
import dev.ohs.fhir.model.r4b.elements.InsurancePlanCoverageElements
import dev.ohs.fhir.model.r4b.elements.InsurancePlanElements
import dev.ohs.fhir.model.r4b.elements.InsurancePlanPlanElements
import dev.ohs.fhir.model.r4b.elements.InsurancePlanPlanGeneralCostElements
import dev.ohs.fhir.model.r4b.elements.InsurancePlanPlanSpecificCostBenefitCostElements
import dev.ohs.fhir.model.r4b.elements.InsurancePlanPlanSpecificCostBenefitElements
import dev.ohs.fhir.model.r4b.elements.InsurancePlanPlanSpecificCostElements
import dev.ohs.fhir.model.r4b.elements.IntegerElements
import dev.ohs.fhir.model.r4b.elements.InvoiceElements
import dev.ohs.fhir.model.r4b.elements.InvoiceLineItemElements
import dev.ohs.fhir.model.r4b.elements.InvoiceLineItemPriceComponentElements
import dev.ohs.fhir.model.r4b.elements.InvoiceParticipantElements
import dev.ohs.fhir.model.r4b.elements.LibraryElements
import dev.ohs.fhir.model.r4b.elements.LinkageElements
import dev.ohs.fhir.model.r4b.elements.LinkageItemElements
import dev.ohs.fhir.model.r4b.elements.ListElements
import dev.ohs.fhir.model.r4b.elements.ListEntryElements
import dev.ohs.fhir.model.r4b.elements.LocationElements
import dev.ohs.fhir.model.r4b.elements.LocationHoursOfOperationElements
import dev.ohs.fhir.model.r4b.elements.LocationPositionElements
import dev.ohs.fhir.model.r4b.elements.ManufacturedItemDefinitionElements
import dev.ohs.fhir.model.r4b.elements.ManufacturedItemDefinitionPropertyElements
import dev.ohs.fhir.model.r4b.elements.MarkdownElements
import dev.ohs.fhir.model.r4b.elements.MarketingStatusElements
import dev.ohs.fhir.model.r4b.elements.MeasureElements
import dev.ohs.fhir.model.r4b.elements.MeasureGroupElements
import dev.ohs.fhir.model.r4b.elements.MeasureGroupPopulationElements
import dev.ohs.fhir.model.r4b.elements.MeasureGroupStratifierComponentElements
import dev.ohs.fhir.model.r4b.elements.MeasureGroupStratifierElements
import dev.ohs.fhir.model.r4b.elements.MeasureReportElements
import dev.ohs.fhir.model.r4b.elements.MeasureReportGroupElements
import dev.ohs.fhir.model.r4b.elements.MeasureReportGroupPopulationElements
import dev.ohs.fhir.model.r4b.elements.MeasureReportGroupStratifierElements
import dev.ohs.fhir.model.r4b.elements.MeasureReportGroupStratifierStratumComponentElements
import dev.ohs.fhir.model.r4b.elements.MeasureReportGroupStratifierStratumElements
import dev.ohs.fhir.model.r4b.elements.MeasureReportGroupStratifierStratumPopulationElements
import dev.ohs.fhir.model.r4b.elements.MeasureSupplementalDataElements
import dev.ohs.fhir.model.r4b.elements.MediaElements
import dev.ohs.fhir.model.r4b.elements.MedicationAdministrationDosageElements
import dev.ohs.fhir.model.r4b.elements.MedicationAdministrationElements
import dev.ohs.fhir.model.r4b.elements.MedicationAdministrationPerformerElements
import dev.ohs.fhir.model.r4b.elements.MedicationBatchElements
import dev.ohs.fhir.model.r4b.elements.MedicationDispenseElements
import dev.ohs.fhir.model.r4b.elements.MedicationDispensePerformerElements
import dev.ohs.fhir.model.r4b.elements.MedicationDispenseSubstitutionElements
import dev.ohs.fhir.model.r4b.elements.MedicationElements
import dev.ohs.fhir.model.r4b.elements.MedicationIngredientElements
import dev.ohs.fhir.model.r4b.elements.MedicationKnowledgeAdministrationGuidelinesDosageElements
import dev.ohs.fhir.model.r4b.elements.MedicationKnowledgeAdministrationGuidelinesElements
import dev.ohs.fhir.model.r4b.elements.MedicationKnowledgeAdministrationGuidelinesPatientCharacteristicsElements
import dev.ohs.fhir.model.r4b.elements.MedicationKnowledgeCostElements
import dev.ohs.fhir.model.r4b.elements.MedicationKnowledgeDrugCharacteristicElements
import dev.ohs.fhir.model.r4b.elements.MedicationKnowledgeElements
import dev.ohs.fhir.model.r4b.elements.MedicationKnowledgeIngredientElements
import dev.ohs.fhir.model.r4b.elements.MedicationKnowledgeKineticsElements
import dev.ohs.fhir.model.r4b.elements.MedicationKnowledgeMedicineClassificationElements
import dev.ohs.fhir.model.r4b.elements.MedicationKnowledgeMonitoringProgramElements
import dev.ohs.fhir.model.r4b.elements.MedicationKnowledgeMonographElements
import dev.ohs.fhir.model.r4b.elements.MedicationKnowledgePackagingElements
import dev.ohs.fhir.model.r4b.elements.MedicationKnowledgeRegulatoryElements
import dev.ohs.fhir.model.r4b.elements.MedicationKnowledgeRegulatoryMaxDispenseElements
import dev.ohs.fhir.model.r4b.elements.MedicationKnowledgeRegulatoryScheduleElements
import dev.ohs.fhir.model.r4b.elements.MedicationKnowledgeRegulatorySubstitutionElements
import dev.ohs.fhir.model.r4b.elements.MedicationKnowledgeRelatedMedicationKnowledgeElements
import dev.ohs.fhir.model.r4b.elements.MedicationRequestDispenseRequestElements
import dev.ohs.fhir.model.r4b.elements.MedicationRequestDispenseRequestInitialFillElements
import dev.ohs.fhir.model.r4b.elements.MedicationRequestElements
import dev.ohs.fhir.model.r4b.elements.MedicationRequestSubstitutionElements
import dev.ohs.fhir.model.r4b.elements.MedicationStatementElements
import dev.ohs.fhir.model.r4b.elements.MedicinalProductDefinitionCharacteristicElements
import dev.ohs.fhir.model.r4b.elements.MedicinalProductDefinitionContactElements
import dev.ohs.fhir.model.r4b.elements.MedicinalProductDefinitionCrossReferenceElements
import dev.ohs.fhir.model.r4b.elements.MedicinalProductDefinitionElements
import dev.ohs.fhir.model.r4b.elements.MedicinalProductDefinitionNameCountryLanguageElements
import dev.ohs.fhir.model.r4b.elements.MedicinalProductDefinitionNameElements
import dev.ohs.fhir.model.r4b.elements.MedicinalProductDefinitionNameNamePartElements
import dev.ohs.fhir.model.r4b.elements.MedicinalProductDefinitionOperationElements
import dev.ohs.fhir.model.r4b.elements.MessageDefinitionAllowedResponseElements
import dev.ohs.fhir.model.r4b.elements.MessageDefinitionElements
import dev.ohs.fhir.model.r4b.elements.MessageDefinitionFocusElements
import dev.ohs.fhir.model.r4b.elements.MessageHeaderDestinationElements
import dev.ohs.fhir.model.r4b.elements.MessageHeaderElements
import dev.ohs.fhir.model.r4b.elements.MessageHeaderResponseElements
import dev.ohs.fhir.model.r4b.elements.MessageHeaderSourceElements
import dev.ohs.fhir.model.r4b.elements.MetaElements
import dev.ohs.fhir.model.r4b.elements.MolecularSequenceElements
import dev.ohs.fhir.model.r4b.elements.MolecularSequenceQualityElements
import dev.ohs.fhir.model.r4b.elements.MolecularSequenceQualityRocElements
import dev.ohs.fhir.model.r4b.elements.MolecularSequenceReferenceSeqElements
import dev.ohs.fhir.model.r4b.elements.MolecularSequenceRepositoryElements
import dev.ohs.fhir.model.r4b.elements.MolecularSequenceStructureVariantElements
import dev.ohs.fhir.model.r4b.elements.MolecularSequenceStructureVariantInnerElements
import dev.ohs.fhir.model.r4b.elements.MolecularSequenceStructureVariantOuterElements
import dev.ohs.fhir.model.r4b.elements.MolecularSequenceVariantElements
import dev.ohs.fhir.model.r4b.elements.MoneyElements
import dev.ohs.fhir.model.r4b.elements.NamingSystemElements
import dev.ohs.fhir.model.r4b.elements.NamingSystemUniqueIdElements
import dev.ohs.fhir.model.r4b.elements.NarrativeElements
import dev.ohs.fhir.model.r4b.elements.NutritionOrderElements
import dev.ohs.fhir.model.r4b.elements.NutritionOrderEnteralFormulaAdministrationElements
import dev.ohs.fhir.model.r4b.elements.NutritionOrderEnteralFormulaElements
import dev.ohs.fhir.model.r4b.elements.NutritionOrderOralDietElements
import dev.ohs.fhir.model.r4b.elements.NutritionOrderOralDietNutrientElements
import dev.ohs.fhir.model.r4b.elements.NutritionOrderOralDietTextureElements
import dev.ohs.fhir.model.r4b.elements.NutritionOrderSupplementElements
import dev.ohs.fhir.model.r4b.elements.NutritionProductElements
import dev.ohs.fhir.model.r4b.elements.NutritionProductIngredientElements
import dev.ohs.fhir.model.r4b.elements.NutritionProductInstanceElements
import dev.ohs.fhir.model.r4b.elements.NutritionProductNutrientElements
import dev.ohs.fhir.model.r4b.elements.NutritionProductProductCharacteristicElements
import dev.ohs.fhir.model.r4b.elements.ObservationComponentElements
import dev.ohs.fhir.model.r4b.elements.ObservationDefinitionElements
import dev.ohs.fhir.model.r4b.elements.ObservationDefinitionQualifiedIntervalElements
import dev.ohs.fhir.model.r4b.elements.ObservationDefinitionQuantitativeDetailsElements
import dev.ohs.fhir.model.r4b.elements.ObservationElements
import dev.ohs.fhir.model.r4b.elements.ObservationReferenceRangeElements
import dev.ohs.fhir.model.r4b.elements.OidElements
import dev.ohs.fhir.model.r4b.elements.OperationDefinitionElements
import dev.ohs.fhir.model.r4b.elements.OperationDefinitionOverloadElements
import dev.ohs.fhir.model.r4b.elements.OperationDefinitionParameterBindingElements
import dev.ohs.fhir.model.r4b.elements.OperationDefinitionParameterElements
import dev.ohs.fhir.model.r4b.elements.OperationDefinitionParameterReferencedFromElements
import dev.ohs.fhir.model.r4b.elements.OperationOutcomeElements
import dev.ohs.fhir.model.r4b.elements.OperationOutcomeIssueElements
import dev.ohs.fhir.model.r4b.elements.OrganizationAffiliationElements
import dev.ohs.fhir.model.r4b.elements.OrganizationContactElements
import dev.ohs.fhir.model.r4b.elements.OrganizationElements
import dev.ohs.fhir.model.r4b.elements.PackagedProductDefinitionElements
import dev.ohs.fhir.model.r4b.elements.PackagedProductDefinitionLegalStatusOfSupplyElements
import dev.ohs.fhir.model.r4b.elements.PackagedProductDefinitionPackageContainedItemElements
import dev.ohs.fhir.model.r4b.elements.PackagedProductDefinitionPackageElements
import dev.ohs.fhir.model.r4b.elements.PackagedProductDefinitionPackagePropertyElements
import dev.ohs.fhir.model.r4b.elements.PackagedProductDefinitionPackageShelfLifeStorageElements
import dev.ohs.fhir.model.r4b.elements.ParameterDefinitionElements
import dev.ohs.fhir.model.r4b.elements.ParametersElements
import dev.ohs.fhir.model.r4b.elements.ParametersParameterElements
import dev.ohs.fhir.model.r4b.elements.PatientCommunicationElements
import dev.ohs.fhir.model.r4b.elements.PatientContactElements
import dev.ohs.fhir.model.r4b.elements.PatientElements
import dev.ohs.fhir.model.r4b.elements.PatientLinkElements
import dev.ohs.fhir.model.r4b.elements.PaymentNoticeElements
import dev.ohs.fhir.model.r4b.elements.PaymentReconciliationDetailElements
import dev.ohs.fhir.model.r4b.elements.PaymentReconciliationElements
import dev.ohs.fhir.model.r4b.elements.PaymentReconciliationProcessNoteElements
import dev.ohs.fhir.model.r4b.elements.PeriodElements
import dev.ohs.fhir.model.r4b.elements.PersonElements
import dev.ohs.fhir.model.r4b.elements.PersonLinkElements
import dev.ohs.fhir.model.r4b.elements.PlanDefinitionActionConditionElements
import dev.ohs.fhir.model.r4b.elements.PlanDefinitionActionDynamicValueElements
import dev.ohs.fhir.model.r4b.elements.PlanDefinitionActionElements
import dev.ohs.fhir.model.r4b.elements.PlanDefinitionActionParticipantElements
import dev.ohs.fhir.model.r4b.elements.PlanDefinitionActionRelatedActionElements
import dev.ohs.fhir.model.r4b.elements.PlanDefinitionElements
import dev.ohs.fhir.model.r4b.elements.PlanDefinitionGoalElements
import dev.ohs.fhir.model.r4b.elements.PlanDefinitionGoalTargetElements
import dev.ohs.fhir.model.r4b.elements.PopulationElements
import dev.ohs.fhir.model.r4b.elements.PositiveIntElements
import dev.ohs.fhir.model.r4b.elements.PractitionerElements
import dev.ohs.fhir.model.r4b.elements.PractitionerQualificationElements
import dev.ohs.fhir.model.r4b.elements.PractitionerRoleAvailableTimeElements
import dev.ohs.fhir.model.r4b.elements.PractitionerRoleElements
import dev.ohs.fhir.model.r4b.elements.PractitionerRoleNotAvailableElements
import dev.ohs.fhir.model.r4b.elements.ProcedureElements
import dev.ohs.fhir.model.r4b.elements.ProcedureFocalDeviceElements
import dev.ohs.fhir.model.r4b.elements.ProcedurePerformerElements
import dev.ohs.fhir.model.r4b.elements.ProdCharacteristicElements
import dev.ohs.fhir.model.r4b.elements.ProductShelfLifeElements
import dev.ohs.fhir.model.r4b.elements.ProvenanceAgentElements
import dev.ohs.fhir.model.r4b.elements.ProvenanceElements
import dev.ohs.fhir.model.r4b.elements.ProvenanceEntityElements
import dev.ohs.fhir.model.r4b.elements.QuantityElements
import dev.ohs.fhir.model.r4b.elements.QuestionnaireElements
import dev.ohs.fhir.model.r4b.elements.QuestionnaireItemAnswerOptionElements
import dev.ohs.fhir.model.r4b.elements.QuestionnaireItemElements
import dev.ohs.fhir.model.r4b.elements.QuestionnaireItemEnableWhenElements
import dev.ohs.fhir.model.r4b.elements.QuestionnaireItemInitialElements
import dev.ohs.fhir.model.r4b.elements.QuestionnaireResponseElements
import dev.ohs.fhir.model.r4b.elements.QuestionnaireResponseItemAnswerElements
import dev.ohs.fhir.model.r4b.elements.QuestionnaireResponseItemElements
import dev.ohs.fhir.model.r4b.elements.RangeElements
import dev.ohs.fhir.model.r4b.elements.RatioElements
import dev.ohs.fhir.model.r4b.elements.RatioRangeElements
import dev.ohs.fhir.model.r4b.elements.ReferenceElements
import dev.ohs.fhir.model.r4b.elements.RegulatedAuthorizationCaseElements
import dev.ohs.fhir.model.r4b.elements.RegulatedAuthorizationElements
import dev.ohs.fhir.model.r4b.elements.RelatedArtifactElements
import dev.ohs.fhir.model.r4b.elements.RelatedPersonCommunicationElements
import dev.ohs.fhir.model.r4b.elements.RelatedPersonElements
import dev.ohs.fhir.model.r4b.elements.RequestGroupActionConditionElements
import dev.ohs.fhir.model.r4b.elements.RequestGroupActionElements
import dev.ohs.fhir.model.r4b.elements.RequestGroupActionRelatedActionElements
import dev.ohs.fhir.model.r4b.elements.RequestGroupElements
import dev.ohs.fhir.model.r4b.elements.ResearchDefinitionElements
import dev.ohs.fhir.model.r4b.elements.ResearchElementDefinitionCharacteristicElements
import dev.ohs.fhir.model.r4b.elements.ResearchElementDefinitionElements
import dev.ohs.fhir.model.r4b.elements.ResearchStudyArmElements
import dev.ohs.fhir.model.r4b.elements.ResearchStudyElements
import dev.ohs.fhir.model.r4b.elements.ResearchStudyObjectiveElements
import dev.ohs.fhir.model.r4b.elements.ResearchSubjectElements
import dev.ohs.fhir.model.r4b.elements.ResourceElements
import dev.ohs.fhir.model.r4b.elements.RiskAssessmentElements
import dev.ohs.fhir.model.r4b.elements.RiskAssessmentPredictionElements
import dev.ohs.fhir.model.r4b.elements.SampledDataElements
import dev.ohs.fhir.model.r4b.elements.ScheduleElements
import dev.ohs.fhir.model.r4b.elements.SearchParameterComponentElements
import dev.ohs.fhir.model.r4b.elements.SearchParameterElements
import dev.ohs.fhir.model.r4b.elements.ServiceRequestElements
import dev.ohs.fhir.model.r4b.elements.SignatureElements
import dev.ohs.fhir.model.r4b.elements.SlotElements
import dev.ohs.fhir.model.r4b.elements.SpecimenCollectionElements
import dev.ohs.fhir.model.r4b.elements.SpecimenContainerElements
import dev.ohs.fhir.model.r4b.elements.SpecimenDefinitionElements
import dev.ohs.fhir.model.r4b.elements.SpecimenDefinitionTypeTestedContainerAdditiveElements
import dev.ohs.fhir.model.r4b.elements.SpecimenDefinitionTypeTestedContainerElements
import dev.ohs.fhir.model.r4b.elements.SpecimenDefinitionTypeTestedElements
import dev.ohs.fhir.model.r4b.elements.SpecimenDefinitionTypeTestedHandlingElements
import dev.ohs.fhir.model.r4b.elements.SpecimenElements
import dev.ohs.fhir.model.r4b.elements.SpecimenProcessingElements
import dev.ohs.fhir.model.r4b.elements.StringElements
import dev.ohs.fhir.model.r4b.elements.StructureDefinitionContextElements
import dev.ohs.fhir.model.r4b.elements.StructureDefinitionDifferentialElements
import dev.ohs.fhir.model.r4b.elements.StructureDefinitionElements
import dev.ohs.fhir.model.r4b.elements.StructureDefinitionMappingElements
import dev.ohs.fhir.model.r4b.elements.StructureDefinitionSnapshotElements
import dev.ohs.fhir.model.r4b.elements.StructureMapElements
import dev.ohs.fhir.model.r4b.elements.StructureMapGroupElements
import dev.ohs.fhir.model.r4b.elements.StructureMapGroupInputElements
import dev.ohs.fhir.model.r4b.elements.StructureMapGroupRuleDependentElements
import dev.ohs.fhir.model.r4b.elements.StructureMapGroupRuleElements
import dev.ohs.fhir.model.r4b.elements.StructureMapGroupRuleSourceElements
import dev.ohs.fhir.model.r4b.elements.StructureMapGroupRuleTargetElements
import dev.ohs.fhir.model.r4b.elements.StructureMapGroupRuleTargetParameterElements
import dev.ohs.fhir.model.r4b.elements.StructureMapStructureElements
import dev.ohs.fhir.model.r4b.elements.SubscriptionChannelElements
import dev.ohs.fhir.model.r4b.elements.SubscriptionElements
import dev.ohs.fhir.model.r4b.elements.SubscriptionStatusElements
import dev.ohs.fhir.model.r4b.elements.SubscriptionStatusNotificationEventElements
import dev.ohs.fhir.model.r4b.elements.SubscriptionTopicCanFilterByElements
import dev.ohs.fhir.model.r4b.elements.SubscriptionTopicElements
import dev.ohs.fhir.model.r4b.elements.SubscriptionTopicEventTriggerElements
import dev.ohs.fhir.model.r4b.elements.SubscriptionTopicNotificationShapeElements
import dev.ohs.fhir.model.r4b.elements.SubscriptionTopicResourceTriggerElements
import dev.ohs.fhir.model.r4b.elements.SubscriptionTopicResourceTriggerQueryCriteriaElements
import dev.ohs.fhir.model.r4b.elements.SubstanceDefinitionCodeElements
import dev.ohs.fhir.model.r4b.elements.SubstanceDefinitionElements
import dev.ohs.fhir.model.r4b.elements.SubstanceDefinitionMoietyElements
import dev.ohs.fhir.model.r4b.elements.SubstanceDefinitionMolecularWeightElements
import dev.ohs.fhir.model.r4b.elements.SubstanceDefinitionNameElements
import dev.ohs.fhir.model.r4b.elements.SubstanceDefinitionNameOfficialElements
import dev.ohs.fhir.model.r4b.elements.SubstanceDefinitionPropertyElements
import dev.ohs.fhir.model.r4b.elements.SubstanceDefinitionRelationshipElements
import dev.ohs.fhir.model.r4b.elements.SubstanceDefinitionSourceMaterialElements
import dev.ohs.fhir.model.r4b.elements.SubstanceDefinitionStructureElements
import dev.ohs.fhir.model.r4b.elements.SubstanceDefinitionStructureRepresentationElements
import dev.ohs.fhir.model.r4b.elements.SubstanceElements
import dev.ohs.fhir.model.r4b.elements.SubstanceIngredientElements
import dev.ohs.fhir.model.r4b.elements.SubstanceInstanceElements
import dev.ohs.fhir.model.r4b.elements.SupplyDeliveryElements
import dev.ohs.fhir.model.r4b.elements.SupplyDeliverySuppliedItemElements
import dev.ohs.fhir.model.r4b.elements.SupplyRequestElements
import dev.ohs.fhir.model.r4b.elements.SupplyRequestParameterElements
import dev.ohs.fhir.model.r4b.elements.TaskElements
import dev.ohs.fhir.model.r4b.elements.TaskInputElements
import dev.ohs.fhir.model.r4b.elements.TaskOutputElements
import dev.ohs.fhir.model.r4b.elements.TaskRestrictionElements
import dev.ohs.fhir.model.r4b.elements.TerminologyCapabilitiesClosureElements
import dev.ohs.fhir.model.r4b.elements.TerminologyCapabilitiesCodeSystemElements
import dev.ohs.fhir.model.r4b.elements.TerminologyCapabilitiesCodeSystemVersionElements
import dev.ohs.fhir.model.r4b.elements.TerminologyCapabilitiesCodeSystemVersionFilterElements
import dev.ohs.fhir.model.r4b.elements.TerminologyCapabilitiesElements
import dev.ohs.fhir.model.r4b.elements.TerminologyCapabilitiesExpansionElements
import dev.ohs.fhir.model.r4b.elements.TerminologyCapabilitiesExpansionParameterElements
import dev.ohs.fhir.model.r4b.elements.TerminologyCapabilitiesImplementationElements
import dev.ohs.fhir.model.r4b.elements.TerminologyCapabilitiesSoftwareElements
import dev.ohs.fhir.model.r4b.elements.TerminologyCapabilitiesTranslationElements
import dev.ohs.fhir.model.r4b.elements.TerminologyCapabilitiesValidateCodeElements
import dev.ohs.fhir.model.r4b.elements.TestReportElements
import dev.ohs.fhir.model.r4b.elements.TestReportParticipantElements
import dev.ohs.fhir.model.r4b.elements.TestReportSetupActionAssertElements
import dev.ohs.fhir.model.r4b.elements.TestReportSetupActionElements
import dev.ohs.fhir.model.r4b.elements.TestReportSetupActionOperationElements
import dev.ohs.fhir.model.r4b.elements.TestReportSetupElements
import dev.ohs.fhir.model.r4b.elements.TestReportTeardownActionElements
import dev.ohs.fhir.model.r4b.elements.TestReportTeardownElements
import dev.ohs.fhir.model.r4b.elements.TestReportTestActionElements
import dev.ohs.fhir.model.r4b.elements.TestReportTestElements
import dev.ohs.fhir.model.r4b.elements.TestScriptDestinationElements
import dev.ohs.fhir.model.r4b.elements.TestScriptElements
import dev.ohs.fhir.model.r4b.elements.TestScriptFixtureElements
import dev.ohs.fhir.model.r4b.elements.TestScriptMetadataCapabilityElements
import dev.ohs.fhir.model.r4b.elements.TestScriptMetadataElements
import dev.ohs.fhir.model.r4b.elements.TestScriptMetadataLinkElements
import dev.ohs.fhir.model.r4b.elements.TestScriptOriginElements
import dev.ohs.fhir.model.r4b.elements.TestScriptSetupActionAssertElements
import dev.ohs.fhir.model.r4b.elements.TestScriptSetupActionElements
import dev.ohs.fhir.model.r4b.elements.TestScriptSetupActionOperationElements
import dev.ohs.fhir.model.r4b.elements.TestScriptSetupActionOperationRequestHeaderElements
import dev.ohs.fhir.model.r4b.elements.TestScriptSetupElements
import dev.ohs.fhir.model.r4b.elements.TestScriptTeardownActionElements
import dev.ohs.fhir.model.r4b.elements.TestScriptTeardownElements
import dev.ohs.fhir.model.r4b.elements.TestScriptTestActionElements
import dev.ohs.fhir.model.r4b.elements.TestScriptTestElements
import dev.ohs.fhir.model.r4b.elements.TestScriptVariableElements
import dev.ohs.fhir.model.r4b.elements.TimeElements
import dev.ohs.fhir.model.r4b.elements.TimingElements
import dev.ohs.fhir.model.r4b.elements.TimingRepeatElements
import dev.ohs.fhir.model.r4b.elements.TriggerDefinitionElements
import dev.ohs.fhir.model.r4b.elements.UnsignedIntElements
import dev.ohs.fhir.model.r4b.elements.UriElements
import dev.ohs.fhir.model.r4b.elements.UrlElements
import dev.ohs.fhir.model.r4b.elements.UsageContextElements
import dev.ohs.fhir.model.r4b.elements.UuidElements
import dev.ohs.fhir.model.r4b.elements.ValueSetComposeElements
import dev.ohs.fhir.model.r4b.elements.ValueSetComposeIncludeConceptDesignationElements
import dev.ohs.fhir.model.r4b.elements.ValueSetComposeIncludeConceptElements
import dev.ohs.fhir.model.r4b.elements.ValueSetComposeIncludeElements
import dev.ohs.fhir.model.r4b.elements.ValueSetComposeIncludeFilterElements
import dev.ohs.fhir.model.r4b.elements.ValueSetElements
import dev.ohs.fhir.model.r4b.elements.ValueSetExpansionContainsElements
import dev.ohs.fhir.model.r4b.elements.ValueSetExpansionElements
import dev.ohs.fhir.model.r4b.elements.ValueSetExpansionParameterElements
import dev.ohs.fhir.model.r4b.elements.VerificationResultAttestationElements
import dev.ohs.fhir.model.r4b.elements.VerificationResultElements
import dev.ohs.fhir.model.r4b.elements.VerificationResultPrimarySourceElements
import dev.ohs.fhir.model.r4b.elements.VerificationResultValidatorElements
import dev.ohs.fhir.model.r4b.elements.VisionPrescriptionElements
import dev.ohs.fhir.model.r4b.elements.VisionPrescriptionLensSpecificationElements
import dev.ohs.fhir.model.r4b.elements.VisionPrescriptionLensSpecificationPrismElements
import dev.ohs.fhir.model.r4b.elements.XhtmlElements
import kotlin.Any

/** Gives the elements of the objects of one FHIR type by name. */
public abstract class TypeElements
internal constructor(
  /**
   * The name of the type, such as `Patient`, or the path of a BackboneElement, such as
   * `Patient.contact`.
   */
  public val type: kotlin.String,
  /**
   * The names of the type's elements in the order of its StructureDefinition; a choice element is
   * named without `[x]`.
   */
  public val names: kotlin.collections.List<kotlin.String>,
) {
  /**
   * Returns what [value], an object of this type, holds for the element [name]; null if it holds
   * nothing or the type has no such element.
   */
  public abstract fun `get`(`value`: Any, name: kotlin.String): Any?
}

private fun typeElementsOf0(`value`: Any): TypeElements? =
  when (value) {
    is Account.Coverage -> AccountCoverageElements
    is Account.Guarantor -> AccountGuarantorElements
    is ActivityDefinition.DynamicValue -> ActivityDefinitionDynamicValueElements
    is ActivityDefinition.Participant -> ActivityDefinitionParticipantElements
    is AdministrableProductDefinition.Property -> AdministrableProductDefinitionPropertyElements
    is AdministrableProductDefinition.RouteOfAdministration ->
      AdministrableProductDefinitionRouteOfAdministrationElements
    is AdministrableProductDefinition.RouteOfAdministration.TargetSpecies ->
      AdministrableProductDefinitionRouteOfAdministrationTargetSpeciesElements
    is AdministrableProductDefinition.RouteOfAdministration.TargetSpecies.WithdrawalPeriod ->
      AdministrableProductDefinitionRouteOfAdministrationTargetSpeciesWithdrawalPeriodElements
    is AdverseEvent.SuspectEntity -> AdverseEventSuspectEntityElements
    is AdverseEvent.SuspectEntity.Causality -> AdverseEventSuspectEntityCausalityElements
    is AllergyIntolerance.Reaction -> AllergyIntoleranceReactionElements
    is Appointment.Participant -> AppointmentParticipantElements
    is AuditEvent.Agent -> AuditEventAgentElements
    is AuditEvent.Agent.Network -> AuditEventAgentNetworkElements
    is AuditEvent.Entity -> AuditEventEntityElements
    is AuditEvent.Entity.Detail -> AuditEventEntityDetailElements
    is AuditEvent.Source -> AuditEventSourceElements
    is BiologicallyDerivedProduct.Collection -> BiologicallyDerivedProductCollectionElements
    is BiologicallyDerivedProduct.Manipulation -> BiologicallyDerivedProductManipulationElements
    is BiologicallyDerivedProduct.Processing -> BiologicallyDerivedProductProcessingElements
    is BiologicallyDerivedProduct.Storage -> BiologicallyDerivedProductStorageElements
    is Bundle.Entry -> BundleEntryElements
    is Bundle.Entry.Request -> BundleEntryRequestElements
    is Bundle.Entry.Response -> BundleEntryResponseElements
    is Bundle.Entry.Search -> BundleEntrySearchElements
    is Bundle.Link -> BundleLinkElements
    is CapabilityStatement.Document -> CapabilityStatementDocumentElements
    is CapabilityStatement.Implementation -> CapabilityStatementImplementationElements
    is CapabilityStatement.Messaging -> CapabilityStatementMessagingElements
    is CapabilityStatement.Messaging.Endpoint -> CapabilityStatementMessagingEndpointElements
    is CapabilityStatement.Messaging.SupportedMessage ->
      CapabilityStatementMessagingSupportedMessageElements
    is CapabilityStatement.Rest -> CapabilityStatementRestElements
    is CapabilityStatement.Rest.Interaction -> CapabilityStatementRestInteractionElements
    is CapabilityStatement.Rest.Resource -> CapabilityStatementRestResourceElements
    is CapabilityStatement.Rest.Resource.Interaction ->
      CapabilityStatementRestResourceInteractionElements
    is CapabilityStatement.Rest.Resource.Operation ->
      CapabilityStatementRestResourceOperationElements
    is CapabilityStatement.Rest.Resource.SearchParam ->
      CapabilityStatementRestResourceSearchParamElements
    is CapabilityStatement.Rest.Security -> CapabilityStatementRestSecurityElements
    is CapabilityStatement.Software -> CapabilityStatementSoftwareElements
    is CarePlan.Activity -> CarePlanActivityElements
    is CarePlan.Activity.Detail -> CarePlanActivityDetailElements
    is CareTeam.Participant -> CareTeamParticipantElements
    is CatalogEntry.RelatedEntry -> CatalogEntryRelatedEntryElements
    is ChargeItem.Performer -> ChargeItemPerformerElements
    is ChargeItemDefinition.Applicability -> ChargeItemDefinitionApplicabilityElements
    is ChargeItemDefinition.PropertyGroup -> ChargeItemDefinitionPropertyGroupElements
    is ChargeItemDefinition.PropertyGroup.PriceComponent ->
      ChargeItemDefinitionPropertyGroupPriceComponentElements
    is Citation.CitedArtifact -> CitationCitedArtifactElements
    is Citation.CitedArtifact.Abstract -> CitationCitedArtifactAbstractElements
    is Citation.CitedArtifact.Classification -> CitationCitedArtifactClassificationElements
    is Citation.CitedArtifact.Classification.WhoClassified ->
      CitationCitedArtifactClassificationWhoClassifiedElements
    is Citation.CitedArtifact.Contributorship -> CitationCitedArtifactContributorshipElements
    is Citation.CitedArtifact.Contributorship.Entry ->
      CitationCitedArtifactContributorshipEntryElements
    is Citation.CitedArtifact.Contributorship.Entry.AffiliationInfo ->
      CitationCitedArtifactContributorshipEntryAffiliationInfoElements
    is Citation.CitedArtifact.Contributorship.Entry.ContributionInstance ->
      CitationCitedArtifactContributorshipEntryContributionInstanceElements
    is Citation.CitedArtifact.Contributorship.Summary ->
      CitationCitedArtifactContributorshipSummaryElements
    is Citation.CitedArtifact.Part -> CitationCitedArtifactPartElements
    is Citation.CitedArtifact.PublicationForm -> CitationCitedArtifactPublicationFormElements
    is Citation.CitedArtifact.PublicationForm.PeriodicRelease ->
      CitationCitedArtifactPublicationFormPeriodicReleaseElements
    is Citation.CitedArtifact.PublicationForm.PeriodicRelease.DateOfPublication ->
      CitationCitedArtifactPublicationFormPeriodicReleaseDateOfPublicationElements
    is Citation.CitedArtifact.PublicationForm.PublishedIn ->
      CitationCitedArtifactPublicationFormPublishedInElements
    is Citation.CitedArtifact.RelatesTo -> CitationCitedArtifactRelatesToElements
    is Citation.CitedArtifact.StatusDate -> CitationCitedArtifactStatusDateElements
    is Citation.CitedArtifact.Title -> CitationCitedArtifactTitleElements
    is Citation.CitedArtifact.Version -> CitationCitedArtifactVersionElements
    is Citation.CitedArtifact.WebLocation -> CitationCitedArtifactWebLocationElements
    is Citation.Classification -> CitationClassificationElements
    is Citation.RelatesTo -> CitationRelatesToElements
    is Citation.StatusDate -> CitationStatusDateElements
    is Citation.Summary -> CitationSummaryElements
    is Claim.Accident -> ClaimAccidentElements
    is Claim.CareTeam -> ClaimCareTeamElements
    is Claim.Diagnosis -> ClaimDiagnosisElements
    is Claim.Insurance -> ClaimInsuranceElements
    is Claim.Item -> ClaimItemElements
    is Claim.Item.Detail -> ClaimItemDetailElements
    is Claim.Item.Detail.SubDetail -> ClaimItemDetailSubDetailElements
    is Claim.Payee -> ClaimPayeeElements
    is Claim.Procedure -> ClaimProcedureElements
    is Claim.Related -> ClaimRelatedElements
    is Claim.SupportingInfo -> ClaimSupportingInfoElements
    is ClaimResponse.AddItem -> ClaimResponseAddItemElements
    is ClaimResponse.AddItem.Detail -> ClaimResponseAddItemDetailElements
    is ClaimResponse.AddItem.Detail.SubDetail -> ClaimResponseAddItemDetailSubDetailElements
    is ClaimResponse.Error -> ClaimResponseErrorElements
    is ClaimResponse.Insurance -> ClaimResponseInsuranceElements
    is ClaimResponse.Item -> ClaimResponseItemElements
    is ClaimResponse.Item.Adjudication -> ClaimResponseItemAdjudicationElements
    is ClaimResponse.Item.Detail -> ClaimResponseItemDetailElements
    is ClaimResponse.Item.Detail.SubDetail -> ClaimResponseItemDetailSubDetailElements
    is ClaimResponse.Payment -> ClaimResponsePaymentElements
    is ClaimResponse.ProcessNote -> ClaimResponseProcessNoteElements
    is ClaimResponse.Total -> ClaimResponseTotalElements
    is ClinicalImpression.Finding -> ClinicalImpressionFindingElements
    is ClinicalImpression.Investigation -> ClinicalImpressionInvestigationElements
    is ClinicalUseDefinition.Contraindication -> ClinicalUseDefinitionContraindicationElements
    is ClinicalUseDefinition.Contraindication.OtherTherapy ->
      ClinicalUseDefinitionContraindicationOtherTherapyElements
    is ClinicalUseDefinition.Indication -> ClinicalUseDefinitionIndicationElements
    is ClinicalUseDefinition.Interaction -> ClinicalUseDefinitionInteractionElements
    is ClinicalUseDefinition.Interaction.Interactant ->
      ClinicalUseDefinitionInteractionInteractantElements
    is ClinicalUseDefinition.UndesirableEffect -> ClinicalUseDefinitionUndesirableEffectElements
    is ClinicalUseDefinition.Warning -> ClinicalUseDefinitionWarningElements
    is CodeSystem.Concept -> CodeSystemConceptElements
    is CodeSystem.Concept.Designation -> CodeSystemConceptDesignationElements
    is CodeSystem.Concept.Property -> CodeSystemConceptPropertyElements
    is CodeSystem.Filter -> CodeSystemFilterElements
    is CodeSystem.Property -> CodeSystemPropertyElements
    is Communication.Payload -> CommunicationPayloadElements
    is CommunicationRequest.Payload -> CommunicationRequestPayloadElements
    is CompartmentDefinition.Resource -> CompartmentDefinitionResourceElements
    is Composition.Attester -> CompositionAttesterElements
    is Composition.Event -> CompositionEventElements
    is Composition.RelatesTo -> CompositionRelatesToElements
    is Composition.Section -> CompositionSectionElements
    is ConceptMap.Group -> ConceptMapGroupElements
    is ConceptMap.Group.Element -> ConceptMapGroupElementElements
    is ConceptMap.Group.Element.Target -> ConceptMapGroupElementTargetElements
    is ConceptMap.Group.Element.Target.DependsOn -> ConceptMapGroupElementTargetDependsOnElements
    is ConceptMap.Group.Unmapped -> ConceptMapGroupUnmappedElements
    is Condition.Evidence -> ConditionEvidenceElements
    is Condition.Stage -> ConditionStageElements
    is Consent.Policy -> ConsentPolicyElements
    is Consent.Provision -> ConsentProvisionElements
    is Consent.Provision.Actor -> ConsentProvisionActorElements
    is Consent.Provision.Data -> ConsentProvisionDataElements
    is Consent.Verification -> ConsentVerificationElements
    is Contract.ContentDefinition -> ContractContentDefinitionElements
    is Contract.Friendly -> ContractFriendlyElements
    is Contract.Legal -> ContractLegalElements
    is Contract.Rule -> ContractRuleElements
    is Contract.Signer -> ContractSignerElements
    is Contract.Term -> ContractTermElements
    is Contract.Term.Action -> ContractTermActionElements
    is Contract.Term.Action.Subject -> ContractTermActionSubjectElements
    is Contract.Term.Asset -> ContractTermAssetElements
    is Contract.Term.Asset.Context -> ContractTermAssetContextElements
    is Contract.Term.Asset.ValuedItem -> ContractTermAssetValuedItemElements
    is Contract.Term.Offer -> ContractTermOfferElements
    is Contract.Term.Offer.Answer -> ContractTermOfferAnswerElements
    is Contract.Term.Offer.Party -> ContractTermOfferPartyElements
    is Contract.Term.SecurityLabel -> ContractTermSecurityLabelElements
    is Coverage.Class -> CoverageClassElements
    is Coverage.CostToBeneficiary -> CoverageCostToBeneficiaryElements
    is Coverage.CostToBeneficiary.Exception -> CoverageCostToBeneficiaryExceptionElements
    is CoverageEligibilityRequest.Insurance -> CoverageEligibilityRequestInsuranceElements
    is CoverageEligibilityRequest.Item -> CoverageEligibilityRequestItemElements
    is CoverageEligibilityRequest.Item.Diagnosis -> CoverageEligibilityRequestItemDiagnosisElements
    is CoverageEligibilityRequest.SupportingInfo -> CoverageEligibilityRequestSupportingInfoElements
    is CoverageEligibilityResponse.Error -> CoverageEligibilityResponseErrorElements
    is CoverageEligibilityResponse.Insurance -> CoverageEligibilityResponseInsuranceElements
    else -> null
  }

private fun typeElementsOf1(`value`: Any): TypeElements? =
  when (value) {
    is CoverageEligibilityResponse.Insurance.Item ->
      CoverageEligibilityResponseInsuranceItemElements
    is CoverageEligibilityResponse.Insurance.Item.Benefit ->
      CoverageEligibilityResponseInsuranceItemBenefitElements
    is DataRequirement.CodeFilter -> DataRequirementCodeFilterElements
    is DataRequirement.DateFilter -> DataRequirementDateFilterElements
    is DataRequirement.Sort -> DataRequirementSortElements
    is DetectedIssue.Evidence -> DetectedIssueEvidenceElements
    is DetectedIssue.Mitigation -> DetectedIssueMitigationElements
    is Device.DeviceName -> DeviceDeviceNameElements
    is Device.Property -> DevicePropertyElements
    is Device.Specialization -> DeviceSpecializationElements
    is Device.UdiCarrier -> DeviceUdiCarrierElements
    is Device.Version -> DeviceVersionElements
    is DeviceDefinition.Capability -> DeviceDefinitionCapabilityElements
    is DeviceDefinition.DeviceName -> DeviceDefinitionDeviceNameElements
    is DeviceDefinition.Material -> DeviceDefinitionMaterialElements
    is DeviceDefinition.Property -> DeviceDefinitionPropertyElements
    is DeviceDefinition.Specialization -> DeviceDefinitionSpecializationElements
    is DeviceDefinition.UdiDeviceIdentifier -> DeviceDefinitionUdiDeviceIdentifierElements
    is DeviceMetric.Calibration -> DeviceMetricCalibrationElements
    is DeviceRequest.Parameter -> DeviceRequestParameterElements
    is DiagnosticReport.Media -> DiagnosticReportMediaElements
    is DocumentManifest.Related -> DocumentManifestRelatedElements
    is DocumentReference.Content -> DocumentReferenceContentElements
    is DocumentReference.Context -> DocumentReferenceContextElements
    is DocumentReference.RelatesTo -> DocumentReferenceRelatesToElements
    is Dosage.DoseAndRate -> DosageDoseAndRateElements
    is ElementDefinition.Base -> ElementDefinitionBaseElements
    is ElementDefinition.Binding -> ElementDefinitionBindingElements
    is ElementDefinition.Constraint -> ElementDefinitionConstraintElements
    is ElementDefinition.Example -> ElementDefinitionExampleElements
    is ElementDefinition.Mapping -> ElementDefinitionMappingElements
    is ElementDefinition.Slicing -> ElementDefinitionSlicingElements
    is ElementDefinition.Slicing.Discriminator -> ElementDefinitionSlicingDiscriminatorElements
    is ElementDefinition.Type -> ElementDefinitionTypeElements
    is Encounter.ClassHistory -> EncounterClassHistoryElements
    is Encounter.Diagnosis -> EncounterDiagnosisElements
    is Encounter.Hospitalization -> EncounterHospitalizationElements
    is Encounter.Location -> EncounterLocationElements
    is Encounter.Participant -> EncounterParticipantElements
    is Encounter.StatusHistory -> EncounterStatusHistoryElements
    is EpisodeOfCare.Diagnosis -> EpisodeOfCareDiagnosisElements
    is EpisodeOfCare.StatusHistory -> EpisodeOfCareStatusHistoryElements
    is Evidence.Certainty -> EvidenceCertaintyElements
    is Evidence.Statistic -> EvidenceStatisticElements
    is Evidence.Statistic.AttributeEstimate -> EvidenceStatisticAttributeEstimateElements
    is Evidence.Statistic.ModelCharacteristic -> EvidenceStatisticModelCharacteristicElements
    is Evidence.Statistic.ModelCharacteristic.Variable ->
      EvidenceStatisticModelCharacteristicVariableElements
    is Evidence.Statistic.SampleSize -> EvidenceStatisticSampleSizeElements
    is Evidence.VariableDefinition -> EvidenceVariableDefinitionElements
    is EvidenceReport.RelatesTo -> EvidenceReportRelatesToElements
    is EvidenceReport.Section -> EvidenceReportSectionElements
    is EvidenceReport.Subject -> EvidenceReportSubjectElements
    is EvidenceReport.Subject.Characteristic -> EvidenceReportSubjectCharacteristicElements
    is EvidenceVariable.Category -> EvidenceVariableCategoryElements
    is EvidenceVariable.Characteristic -> EvidenceVariableCharacteristicElements
    is EvidenceVariable.Characteristic.TimeFromStart ->
      EvidenceVariableCharacteristicTimeFromStartElements
    is ExampleScenario.Actor -> ExampleScenarioActorElements
    is ExampleScenario.Instance -> ExampleScenarioInstanceElements
    is ExampleScenario.Instance.ContainedInstance ->
      ExampleScenarioInstanceContainedInstanceElements
    is ExampleScenario.Instance.Version -> ExampleScenarioInstanceVersionElements
    is ExampleScenario.Process -> ExampleScenarioProcessElements
    is ExampleScenario.Process.Step -> ExampleScenarioProcessStepElements
    is ExampleScenario.Process.Step.Alternative -> ExampleScenarioProcessStepAlternativeElements
    is ExampleScenario.Process.Step.Operation -> ExampleScenarioProcessStepOperationElements
    is ExplanationOfBenefit.Accident -> ExplanationOfBenefitAccidentElements
    is ExplanationOfBenefit.AddItem -> ExplanationOfBenefitAddItemElements
    is ExplanationOfBenefit.AddItem.Detail -> ExplanationOfBenefitAddItemDetailElements
    is ExplanationOfBenefit.AddItem.Detail.SubDetail ->
      ExplanationOfBenefitAddItemDetailSubDetailElements
    is ExplanationOfBenefit.BenefitBalance -> ExplanationOfBenefitBenefitBalanceElements
    is ExplanationOfBenefit.BenefitBalance.Financial ->
      ExplanationOfBenefitBenefitBalanceFinancialElements
    is ExplanationOfBenefit.CareTeam -> ExplanationOfBenefitCareTeamElements
    is ExplanationOfBenefit.Diagnosis -> ExplanationOfBenefitDiagnosisElements
    is ExplanationOfBenefit.Insurance -> ExplanationOfBenefitInsuranceElements
    is ExplanationOfBenefit.Item -> ExplanationOfBenefitItemElements
    is ExplanationOfBenefit.Item.Adjudication -> ExplanationOfBenefitItemAdjudicationElements
    is ExplanationOfBenefit.Item.Detail -> ExplanationOfBenefitItemDetailElements
    is ExplanationOfBenefit.Item.Detail.SubDetail -> ExplanationOfBenefitItemDetailSubDetailElements
    is ExplanationOfBenefit.Payee -> ExplanationOfBenefitPayeeElements
    is ExplanationOfBenefit.Payment -> ExplanationOfBenefitPaymentElements
    is ExplanationOfBenefit.Procedure -> ExplanationOfBenefitProcedureElements
    is ExplanationOfBenefit.ProcessNote -> ExplanationOfBenefitProcessNoteElements
    is ExplanationOfBenefit.Related -> ExplanationOfBenefitRelatedElements
    is ExplanationOfBenefit.SupportingInfo -> ExplanationOfBenefitSupportingInfoElements
    is ExplanationOfBenefit.Total -> ExplanationOfBenefitTotalElements
    is FamilyMemberHistory.Condition -> FamilyMemberHistoryConditionElements
    is Goal.Target -> GoalTargetElements
    is GraphDefinition.Link -> GraphDefinitionLinkElements
    is GraphDefinition.Link.Target -> GraphDefinitionLinkTargetElements
    is GraphDefinition.Link.Target.Compartment -> GraphDefinitionLinkTargetCompartmentElements
    is Group.Characteristic -> GroupCharacteristicElements
    is Group.Member -> GroupMemberElements
    is HealthcareService.AvailableTime -> HealthcareServiceAvailableTimeElements
    is HealthcareService.Eligibility -> HealthcareServiceEligibilityElements
    is HealthcareService.NotAvailable -> HealthcareServiceNotAvailableElements
    is ImagingStudy.Series -> ImagingStudySeriesElements
    is ImagingStudy.Series.Instance -> ImagingStudySeriesInstanceElements
    is ImagingStudy.Series.Performer -> ImagingStudySeriesPerformerElements
    is Immunization.Education -> ImmunizationEducationElements
    is Immunization.Performer -> ImmunizationPerformerElements
    is Immunization.ProtocolApplied -> ImmunizationProtocolAppliedElements
    is Immunization.Reaction -> ImmunizationReactionElements
    is ImmunizationRecommendation.Recommendation -> ImmunizationRecommendationRecommendationElements
    is ImmunizationRecommendation.Recommendation.DateCriterion ->
      ImmunizationRecommendationRecommendationDateCriterionElements
    is ImplementationGuide.Definition -> ImplementationGuideDefinitionElements
    is ImplementationGuide.Definition.Grouping -> ImplementationGuideDefinitionGroupingElements
    is ImplementationGuide.Definition.Page -> ImplementationGuideDefinitionPageElements
    is ImplementationGuide.Definition.Parameter -> ImplementationGuideDefinitionParameterElements
    is ImplementationGuide.Definition.Resource -> ImplementationGuideDefinitionResourceElements
    is ImplementationGuide.Definition.Template -> ImplementationGuideDefinitionTemplateElements
    is ImplementationGuide.DependsOn -> ImplementationGuideDependsOnElements
    is ImplementationGuide.Global -> ImplementationGuideGlobalElements
    is ImplementationGuide.Manifest -> ImplementationGuideManifestElements
    is ImplementationGuide.Manifest.Page -> ImplementationGuideManifestPageElements
    is ImplementationGuide.Manifest.Resource -> ImplementationGuideManifestResourceElements
    is Ingredient.Manufacturer -> IngredientManufacturerElements
    is Ingredient.Substance -> IngredientSubstanceElements
    is Ingredient.Substance.Strength -> IngredientSubstanceStrengthElements
    is Ingredient.Substance.Strength.ReferenceStrength ->
      IngredientSubstanceStrengthReferenceStrengthElements
    is InsurancePlan.Contact -> InsurancePlanContactElements
    is InsurancePlan.Coverage -> InsurancePlanCoverageElements
    is InsurancePlan.Coverage.Benefit -> InsurancePlanCoverageBenefitElements
    is InsurancePlan.Coverage.Benefit.Limit -> InsurancePlanCoverageBenefitLimitElements
    is InsurancePlan.Plan -> InsurancePlanPlanElements
    is InsurancePlan.Plan.GeneralCost -> InsurancePlanPlanGeneralCostElements
    is InsurancePlan.Plan.SpecificCost -> InsurancePlanPlanSpecificCostElements
    is InsurancePlan.Plan.SpecificCost.Benefit -> InsurancePlanPlanSpecificCostBenefitElements
    is InsurancePlan.Plan.SpecificCost.Benefit.Cost ->
      InsurancePlanPlanSpecificCostBenefitCostElements
    is Invoice.LineItem -> InvoiceLineItemElements
    is Invoice.LineItem.PriceComponent -> InvoiceLineItemPriceComponentElements
    is Invoice.Participant -> InvoiceParticipantElements
    is Linkage.Item -> LinkageItemElements
    is List.Entry -> ListEntryElements
    is Location.HoursOfOperation -> LocationHoursOfOperationElements
    is Location.Position -> LocationPositionElements
    is ManufacturedItemDefinition.Property -> ManufacturedItemDefinitionPropertyElements
    is Measure.Group -> MeasureGroupElements
    is Measure.Group.Population -> MeasureGroupPopulationElements
    is Measure.Group.Stratifier -> MeasureGroupStratifierElements
    is Measure.Group.Stratifier.Component -> MeasureGroupStratifierComponentElements
    is Measure.SupplementalData -> MeasureSupplementalDataElements
    is MeasureReport.Group -> MeasureReportGroupElements
    is MeasureReport.Group.Population -> MeasureReportGroupPopulationElements
    is MeasureReport.Group.Stratifier -> MeasureReportGroupStratifierElements
    is MeasureReport.Group.Stratifier.Stratum -> MeasureReportGroupStratifierStratumElements
    is MeasureReport.Group.Stratifier.Stratum.Component ->
      MeasureReportGroupStratifierStratumComponentElements
    is MeasureReport.Group.Stratifier.Stratum.Population ->
      MeasureReportGroupStratifierStratumPopulationElements
    is Medication.Batch -> MedicationBatchElements
    is Medication.Ingredient -> MedicationIngredientElements
    is MedicationAdministration.Dosage -> MedicationAdministrationDosageElements
    is MedicationAdministration.Performer -> MedicationAdministrationPerformerElements
    else -> null
  }

private fun typeElementsOf2(`value`: Any): TypeElements? =
  when (value) {
    is MedicationDispense.Performer -> MedicationDispensePerformerElements
    is MedicationDispense.Substitution -> MedicationDispenseSubstitutionElements
    is MedicationKnowledge.AdministrationGuidelines ->
      MedicationKnowledgeAdministrationGuidelinesElements
    is MedicationKnowledge.AdministrationGuidelines.Dosage ->
      MedicationKnowledgeAdministrationGuidelinesDosageElements
    is MedicationKnowledge.AdministrationGuidelines.PatientCharacteristics ->
      MedicationKnowledgeAdministrationGuidelinesPatientCharacteristicsElements
    is MedicationKnowledge.Cost -> MedicationKnowledgeCostElements
    is MedicationKnowledge.DrugCharacteristic -> MedicationKnowledgeDrugCharacteristicElements
    is MedicationKnowledge.Ingredient -> MedicationKnowledgeIngredientElements
    is MedicationKnowledge.Kinetics -> MedicationKnowledgeKineticsElements
    is MedicationKnowledge.MedicineClassification ->
      MedicationKnowledgeMedicineClassificationElements
    is MedicationKnowledge.MonitoringProgram -> MedicationKnowledgeMonitoringProgramElements
    is MedicationKnowledge.Monograph -> MedicationKnowledgeMonographElements
    is MedicationKnowledge.Packaging -> MedicationKnowledgePackagingElements
    is MedicationKnowledge.Regulatory -> MedicationKnowledgeRegulatoryElements
    is MedicationKnowledge.Regulatory.MaxDispense ->
      MedicationKnowledgeRegulatoryMaxDispenseElements
    is MedicationKnowledge.Regulatory.Schedule -> MedicationKnowledgeRegulatoryScheduleElements
    is MedicationKnowledge.Regulatory.Substitution ->
      MedicationKnowledgeRegulatorySubstitutionElements
    is MedicationKnowledge.RelatedMedicationKnowledge ->
      MedicationKnowledgeRelatedMedicationKnowledgeElements
    is MedicationRequest.DispenseRequest -> MedicationRequestDispenseRequestElements
    is MedicationRequest.DispenseRequest.InitialFill ->
      MedicationRequestDispenseRequestInitialFillElements
    is MedicationRequest.Substitution -> MedicationRequestSubstitutionElements
    is MedicinalProductDefinition.Characteristic -> MedicinalProductDefinitionCharacteristicElements
    is MedicinalProductDefinition.Contact -> MedicinalProductDefinitionContactElements
    is MedicinalProductDefinition.CrossReference -> MedicinalProductDefinitionCrossReferenceElements
    is MedicinalProductDefinition.Name -> MedicinalProductDefinitionNameElements
    is MedicinalProductDefinition.Name.CountryLanguage ->
      MedicinalProductDefinitionNameCountryLanguageElements
    is MedicinalProductDefinition.Name.NamePart -> MedicinalProductDefinitionNameNamePartElements
    is MedicinalProductDefinition.Operation -> MedicinalProductDefinitionOperationElements
    is MessageDefinition.AllowedResponse -> MessageDefinitionAllowedResponseElements
    is MessageDefinition.Focus -> MessageDefinitionFocusElements
    is MessageHeader.Destination -> MessageHeaderDestinationElements
    is MessageHeader.Response -> MessageHeaderResponseElements
    is MessageHeader.Source -> MessageHeaderSourceElements
    is MolecularSequence.Quality -> MolecularSequenceQualityElements
    is MolecularSequence.Quality.Roc -> MolecularSequenceQualityRocElements
    is MolecularSequence.ReferenceSeq -> MolecularSequenceReferenceSeqElements
    is MolecularSequence.Repository -> MolecularSequenceRepositoryElements
    is MolecularSequence.StructureVariant -> MolecularSequenceStructureVariantElements
    is MolecularSequence.StructureVariant.Inner -> MolecularSequenceStructureVariantInnerElements
    is MolecularSequence.StructureVariant.Outer -> MolecularSequenceStructureVariantOuterElements
    is MolecularSequence.Variant -> MolecularSequenceVariantElements
    is NamingSystem.UniqueId -> NamingSystemUniqueIdElements
    is NutritionOrder.EnteralFormula -> NutritionOrderEnteralFormulaElements
    is NutritionOrder.EnteralFormula.Administration ->
      NutritionOrderEnteralFormulaAdministrationElements
    is NutritionOrder.OralDiet -> NutritionOrderOralDietElements
    is NutritionOrder.OralDiet.Nutrient -> NutritionOrderOralDietNutrientElements
    is NutritionOrder.OralDiet.Texture -> NutritionOrderOralDietTextureElements
    is NutritionOrder.Supplement -> NutritionOrderSupplementElements
    is NutritionProduct.Ingredient -> NutritionProductIngredientElements
    is NutritionProduct.Instance -> NutritionProductInstanceElements
    is NutritionProduct.Nutrient -> NutritionProductNutrientElements
    is NutritionProduct.ProductCharacteristic -> NutritionProductProductCharacteristicElements
    is Observation.Component -> ObservationComponentElements
    is Observation.ReferenceRange -> ObservationReferenceRangeElements
    is ObservationDefinition.QualifiedInterval -> ObservationDefinitionQualifiedIntervalElements
    is ObservationDefinition.QuantitativeDetails -> ObservationDefinitionQuantitativeDetailsElements
    is OperationDefinition.Overload -> OperationDefinitionOverloadElements
    is OperationDefinition.Parameter -> OperationDefinitionParameterElements
    is OperationDefinition.Parameter.Binding -> OperationDefinitionParameterBindingElements
    is OperationDefinition.Parameter.ReferencedFrom ->
      OperationDefinitionParameterReferencedFromElements
    is OperationOutcome.Issue -> OperationOutcomeIssueElements
    is Organization.Contact -> OrganizationContactElements
    is PackagedProductDefinition.LegalStatusOfSupply ->
      PackagedProductDefinitionLegalStatusOfSupplyElements
    is PackagedProductDefinition.Package -> PackagedProductDefinitionPackageElements
    is PackagedProductDefinition.Package.ContainedItem ->
      PackagedProductDefinitionPackageContainedItemElements
    is PackagedProductDefinition.Package.Property ->
      PackagedProductDefinitionPackagePropertyElements
    is PackagedProductDefinition.Package.ShelfLifeStorage ->
      PackagedProductDefinitionPackageShelfLifeStorageElements
    is Parameters.Parameter -> ParametersParameterElements
    is Patient.Communication -> PatientCommunicationElements
    is Patient.Contact -> PatientContactElements
    is Patient.Link -> PatientLinkElements
    is PaymentReconciliation.Detail -> PaymentReconciliationDetailElements
    is PaymentReconciliation.ProcessNote -> PaymentReconciliationProcessNoteElements
    is Person.Link -> PersonLinkElements
    is PlanDefinition.Action -> PlanDefinitionActionElements
    is PlanDefinition.Action.Condition -> PlanDefinitionActionConditionElements
    is PlanDefinition.Action.DynamicValue -> PlanDefinitionActionDynamicValueElements
    is PlanDefinition.Action.Participant -> PlanDefinitionActionParticipantElements
    is PlanDefinition.Action.RelatedAction -> PlanDefinitionActionRelatedActionElements
    is PlanDefinition.Goal -> PlanDefinitionGoalElements
    is PlanDefinition.Goal.Target -> PlanDefinitionGoalTargetElements
    is Practitioner.Qualification -> PractitionerQualificationElements
    is PractitionerRole.AvailableTime -> PractitionerRoleAvailableTimeElements
    is PractitionerRole.NotAvailable -> PractitionerRoleNotAvailableElements
    is Procedure.FocalDevice -> ProcedureFocalDeviceElements
    is Procedure.Performer -> ProcedurePerformerElements
    is Provenance.Agent -> ProvenanceAgentElements
    is Provenance.Entity -> ProvenanceEntityElements
    is Questionnaire.Item -> QuestionnaireItemElements
    is Questionnaire.Item.AnswerOption -> QuestionnaireItemAnswerOptionElements
    is Questionnaire.Item.EnableWhen -> QuestionnaireItemEnableWhenElements
    is Questionnaire.Item.Initial -> QuestionnaireItemInitialElements
    is QuestionnaireResponse.Item -> QuestionnaireResponseItemElements
    is QuestionnaireResponse.Item.Answer -> QuestionnaireResponseItemAnswerElements
    is RegulatedAuthorization.Case -> RegulatedAuthorizationCaseElements
    is RelatedPerson.Communication -> RelatedPersonCommunicationElements
    is RequestGroup.Action -> RequestGroupActionElements
    is RequestGroup.Action.Condition -> RequestGroupActionConditionElements
    is RequestGroup.Action.RelatedAction -> RequestGroupActionRelatedActionElements
    is ResearchElementDefinition.Characteristic -> ResearchElementDefinitionCharacteristicElements
    is ResearchStudy.Arm -> ResearchStudyArmElements
    is ResearchStudy.Objective -> ResearchStudyObjectiveElements
    is RiskAssessment.Prediction -> RiskAssessmentPredictionElements
    is SearchParameter.Component -> SearchParameterComponentElements
    is Specimen.Collection -> SpecimenCollectionElements
    is Specimen.Container -> SpecimenContainerElements
    is Specimen.Processing -> SpecimenProcessingElements
    is SpecimenDefinition.TypeTested -> SpecimenDefinitionTypeTestedElements
    is SpecimenDefinition.TypeTested.Container -> SpecimenDefinitionTypeTestedContainerElements
    is SpecimenDefinition.TypeTested.Container.Additive ->
      SpecimenDefinitionTypeTestedContainerAdditiveElements
    is SpecimenDefinition.TypeTested.Handling -> SpecimenDefinitionTypeTestedHandlingElements
    is StructureDefinition.Context -> StructureDefinitionContextElements
    is StructureDefinition.Differential -> StructureDefinitionDifferentialElements
    is StructureDefinition.Mapping -> StructureDefinitionMappingElements
    is StructureDefinition.Snapshot -> StructureDefinitionSnapshotElements
    is StructureMap.Group -> StructureMapGroupElements
    is StructureMap.Group.Input -> StructureMapGroupInputElements
    is StructureMap.Group.Rule -> StructureMapGroupRuleElements
    is StructureMap.Group.Rule.Dependent -> StructureMapGroupRuleDependentElements
    is StructureMap.Group.Rule.Source -> StructureMapGroupRuleSourceElements
    is StructureMap.Group.Rule.Target -> StructureMapGroupRuleTargetElements
    is StructureMap.Group.Rule.Target.Parameter -> StructureMapGroupRuleTargetParameterElements
    is StructureMap.Structure -> StructureMapStructureElements
    is Subscription.Channel -> SubscriptionChannelElements
    is SubscriptionStatus.NotificationEvent -> SubscriptionStatusNotificationEventElements
    is SubscriptionTopic.CanFilterBy -> SubscriptionTopicCanFilterByElements
    is SubscriptionTopic.EventTrigger -> SubscriptionTopicEventTriggerElements
    is SubscriptionTopic.NotificationShape -> SubscriptionTopicNotificationShapeElements
    is SubscriptionTopic.ResourceTrigger -> SubscriptionTopicResourceTriggerElements
    is SubscriptionTopic.ResourceTrigger.QueryCriteria ->
      SubscriptionTopicResourceTriggerQueryCriteriaElements
    is Substance.Ingredient -> SubstanceIngredientElements
    is Substance.Instance -> SubstanceInstanceElements
    is SubstanceDefinition.Code -> SubstanceDefinitionCodeElements
    is SubstanceDefinition.Moiety -> SubstanceDefinitionMoietyElements
    is SubstanceDefinition.MolecularWeight -> SubstanceDefinitionMolecularWeightElements
    is SubstanceDefinition.Name -> SubstanceDefinitionNameElements
    is SubstanceDefinition.Name.Official -> SubstanceDefinitionNameOfficialElements
    is SubstanceDefinition.Property -> SubstanceDefinitionPropertyElements
    is SubstanceDefinition.Relationship -> SubstanceDefinitionRelationshipElements
    is SubstanceDefinition.SourceMaterial -> SubstanceDefinitionSourceMaterialElements
    is SubstanceDefinition.Structure -> SubstanceDefinitionStructureElements
    is SubstanceDefinition.Structure.Representation ->
      SubstanceDefinitionStructureRepresentationElements
    is SupplyDelivery.SuppliedItem -> SupplyDeliverySuppliedItemElements
    is SupplyRequest.Parameter -> SupplyRequestParameterElements
    is Task.Input -> TaskInputElements
    is Task.Output -> TaskOutputElements
    is Task.Restriction -> TaskRestrictionElements
    is TerminologyCapabilities.Closure -> TerminologyCapabilitiesClosureElements
    is TerminologyCapabilities.CodeSystem -> TerminologyCapabilitiesCodeSystemElements
    is TerminologyCapabilities.CodeSystem.Version ->
      TerminologyCapabilitiesCodeSystemVersionElements
    else -> null
  }

private fun typeElementsOf3(`value`: Any): TypeElements? =
  when (value) {
    is TerminologyCapabilities.CodeSystem.Version.Filter ->
      TerminologyCapabilitiesCodeSystemVersionFilterElements
    is TerminologyCapabilities.Expansion -> TerminologyCapabilitiesExpansionElements
    is TerminologyCapabilities.Expansion.Parameter ->
      TerminologyCapabilitiesExpansionParameterElements
    is TerminologyCapabilities.Implementation -> TerminologyCapabilitiesImplementationElements
    is TerminologyCapabilities.Software -> TerminologyCapabilitiesSoftwareElements
    is TerminologyCapabilities.Translation -> TerminologyCapabilitiesTranslationElements
    is TerminologyCapabilities.ValidateCode -> TerminologyCapabilitiesValidateCodeElements
    is TestReport.Participant -> TestReportParticipantElements
    is TestReport.Setup -> TestReportSetupElements
    is TestReport.Setup.Action -> TestReportSetupActionElements
    is TestReport.Setup.Action.Assert -> TestReportSetupActionAssertElements
    is TestReport.Setup.Action.Operation -> TestReportSetupActionOperationElements
    is TestReport.Teardown -> TestReportTeardownElements
    is TestReport.Teardown.Action -> TestReportTeardownActionElements
    is TestReport.Test -> TestReportTestElements
    is TestReport.Test.Action -> TestReportTestActionElements
    is TestScript.Destination -> TestScriptDestinationElements
    is TestScript.Fixture -> TestScriptFixtureElements
    is TestScript.Metadata -> TestScriptMetadataElements
    is TestScript.Metadata.Capability -> TestScriptMetadataCapabilityElements
    is TestScript.Metadata.Link -> TestScriptMetadataLinkElements
    is TestScript.Origin -> TestScriptOriginElements
    is TestScript.Setup -> TestScriptSetupElements
    is TestScript.Setup.Action -> TestScriptSetupActionElements
    is TestScript.Setup.Action.Assert -> TestScriptSetupActionAssertElements
    is TestScript.Setup.Action.Operation -> TestScriptSetupActionOperationElements
    is TestScript.Setup.Action.Operation.RequestHeader ->
      TestScriptSetupActionOperationRequestHeaderElements
    is TestScript.Teardown -> TestScriptTeardownElements
    is TestScript.Teardown.Action -> TestScriptTeardownActionElements
    is TestScript.Test -> TestScriptTestElements
    is TestScript.Test.Action -> TestScriptTestActionElements
    is TestScript.Variable -> TestScriptVariableElements
    is Timing.Repeat -> TimingRepeatElements
    is ValueSet.Compose -> ValueSetComposeElements
    is ValueSet.Compose.Include -> ValueSetComposeIncludeElements
    is ValueSet.Compose.Include.Concept -> ValueSetComposeIncludeConceptElements
    is ValueSet.Compose.Include.Concept.Designation ->
      ValueSetComposeIncludeConceptDesignationElements
    is ValueSet.Compose.Include.Filter -> ValueSetComposeIncludeFilterElements
    is ValueSet.Expansion -> ValueSetExpansionElements
    is ValueSet.Expansion.Contains -> ValueSetExpansionContainsElements
    is ValueSet.Expansion.Parameter -> ValueSetExpansionParameterElements
    is VerificationResult.Attestation -> VerificationResultAttestationElements
    is VerificationResult.PrimarySource -> VerificationResultPrimarySourceElements
    is VerificationResult.Validator -> VerificationResultValidatorElements
    is VisionPrescription.LensSpecification -> VisionPrescriptionLensSpecificationElements
    is VisionPrescription.LensSpecification.Prism ->
      VisionPrescriptionLensSpecificationPrismElements
    is Account -> AccountElements
    is ActivityDefinition -> ActivityDefinitionElements
    is AdministrableProductDefinition -> AdministrableProductDefinitionElements
    is AdverseEvent -> AdverseEventElements
    is Age -> AgeElements
    is AllergyIntolerance -> AllergyIntoleranceElements
    is Appointment -> AppointmentElements
    is AppointmentResponse -> AppointmentResponseElements
    is AuditEvent -> AuditEventElements
    is Basic -> BasicElements
    is BiologicallyDerivedProduct -> BiologicallyDerivedProductElements
    is BodyStructure -> BodyStructureElements
    is CapabilityStatement -> CapabilityStatementElements
    is CarePlan -> CarePlanElements
    is CareTeam -> CareTeamElements
    is CatalogEntry -> CatalogEntryElements
    is ChargeItem -> ChargeItemElements
    is ChargeItemDefinition -> ChargeItemDefinitionElements
    is Citation -> CitationElements
    is Claim -> ClaimElements
    is ClaimResponse -> ClaimResponseElements
    is ClinicalImpression -> ClinicalImpressionElements
    is ClinicalUseDefinition -> ClinicalUseDefinitionElements
    is CodeSystem -> CodeSystemElements
    is Communication -> CommunicationElements
    is CommunicationRequest -> CommunicationRequestElements
    is CompartmentDefinition -> CompartmentDefinitionElements
    is Composition -> CompositionElements
    is ConceptMap -> ConceptMapElements
    is Condition -> ConditionElements
    is Consent -> ConsentElements
    is Contract -> ContractElements
    is Count -> CountElements
    is Coverage -> CoverageElements
    is CoverageEligibilityRequest -> CoverageEligibilityRequestElements
    is CoverageEligibilityResponse -> CoverageEligibilityResponseElements
    is DetectedIssue -> DetectedIssueElements
    is Device -> DeviceElements
    is DeviceDefinition -> DeviceDefinitionElements
    is DeviceMetric -> DeviceMetricElements
    is DeviceRequest -> DeviceRequestElements
    is DeviceUseStatement -> DeviceUseStatementElements
    is DiagnosticReport -> DiagnosticReportElements
    is Distance -> DistanceElements
    is DocumentManifest -> DocumentManifestElements
    is DocumentReference -> DocumentReferenceElements
    is Dosage -> DosageElements
    is Duration -> DurationElements
    is ElementDefinition -> ElementDefinitionElements
    is Encounter -> EncounterElements
    is Endpoint -> EndpointElements
    is EnrollmentRequest -> EnrollmentRequestElements
    is EnrollmentResponse -> EnrollmentResponseElements
    is EpisodeOfCare -> EpisodeOfCareElements
    is EventDefinition -> EventDefinitionElements
    is Evidence -> EvidenceElements
    is EvidenceReport -> EvidenceReportElements
    is EvidenceVariable -> EvidenceVariableElements
    is ExampleScenario -> ExampleScenarioElements
    is ExplanationOfBenefit -> ExplanationOfBenefitElements
    is FamilyMemberHistory -> FamilyMemberHistoryElements
    is Flag -> FlagElements
    is Goal -> GoalElements
    is GraphDefinition -> GraphDefinitionElements
    is Group -> GroupElements
    is GuidanceResponse -> GuidanceResponseElements
    is HealthcareService -> HealthcareServiceElements
    is ImagingStudy -> ImagingStudyElements
    is Immunization -> ImmunizationElements
    is ImmunizationEvaluation -> ImmunizationEvaluationElements
    is ImmunizationRecommendation -> ImmunizationRecommendationElements
    is ImplementationGuide -> ImplementationGuideElements
    is Ingredient -> IngredientElements
    is InsurancePlan -> InsurancePlanElements
    is Invoice -> InvoiceElements
    is Library -> LibraryElements
    is Linkage -> LinkageElements
    is List -> ListElements
    is Location -> LocationElements
    is ManufacturedItemDefinition -> ManufacturedItemDefinitionElements
    is MarketingStatus -> MarketingStatusElements
    is Measure -> MeasureElements
    is MeasureReport -> MeasureReportElements
    is Media -> MediaElements
    is Medication -> MedicationElements
    is MedicationAdministration -> MedicationAdministrationElements
    is MedicationDispense -> MedicationDispenseElements
    is MedicationKnowledge -> MedicationKnowledgeElements
    is MedicationRequest -> MedicationRequestElements
    is MedicationStatement -> MedicationStatementElements
    is MedicinalProductDefinition -> MedicinalProductDefinitionElements
    is MessageDefinition -> MessageDefinitionElements
    is MessageHeader -> MessageHeaderElements
    is MolecularSequence -> MolecularSequenceElements
    is NamingSystem -> NamingSystemElements
    is NutritionOrder -> NutritionOrderElements
    is NutritionProduct -> NutritionProductElements
    is Observation -> ObservationElements
    is ObservationDefinition -> ObservationDefinitionElements
    is OperationDefinition -> OperationDefinitionElements
    is OperationOutcome -> OperationOutcomeElements
    is Organization -> OrganizationElements
    is OrganizationAffiliation -> OrganizationAffiliationElements
    is PackagedProductDefinition -> PackagedProductDefinitionElements
    else -> null
  }

private fun typeElementsOf4(`value`: Any): TypeElements? =
  when (value) {
    is Patient -> PatientElements
    is PaymentNotice -> PaymentNoticeElements
    is PaymentReconciliation -> PaymentReconciliationElements
    is Person -> PersonElements
    is PlanDefinition -> PlanDefinitionElements
    is Population -> PopulationElements
    is Practitioner -> PractitionerElements
    is PractitionerRole -> PractitionerRoleElements
    is Procedure -> ProcedureElements
    is ProdCharacteristic -> ProdCharacteristicElements
    is ProductShelfLife -> ProductShelfLifeElements
    is Provenance -> ProvenanceElements
    is Questionnaire -> QuestionnaireElements
    is QuestionnaireResponse -> QuestionnaireResponseElements
    is RegulatedAuthorization -> RegulatedAuthorizationElements
    is RelatedPerson -> RelatedPersonElements
    is RequestGroup -> RequestGroupElements
    is ResearchDefinition -> ResearchDefinitionElements
    is ResearchElementDefinition -> ResearchElementDefinitionElements
    is ResearchStudy -> ResearchStudyElements
    is ResearchSubject -> ResearchSubjectElements
    is RiskAssessment -> RiskAssessmentElements
    is Schedule -> ScheduleElements
    is SearchParameter -> SearchParameterElements
    is ServiceRequest -> ServiceRequestElements
    is Slot -> SlotElements
    is Specimen -> SpecimenElements
    is SpecimenDefinition -> SpecimenDefinitionElements
    is StructureDefinition -> StructureDefinitionElements
    is StructureMap -> StructureMapElements
    is Subscription -> SubscriptionElements
    is SubscriptionStatus -> SubscriptionStatusElements
    is SubscriptionTopic -> SubscriptionTopicElements
    is Substance -> SubstanceElements
    is SubstanceDefinition -> SubstanceDefinitionElements
    is SupplyDelivery -> SupplyDeliveryElements
    is SupplyRequest -> SupplyRequestElements
    is Task -> TaskElements
    is TerminologyCapabilities -> TerminologyCapabilitiesElements
    is TestReport -> TestReportElements
    is TestScript -> TestScriptElements
    is Timing -> TimingElements
    is ValueSet -> ValueSetElements
    is VerificationResult -> VerificationResultElements
    is VisionPrescription -> VisionPrescriptionElements
    is Canonical -> CanonicalElements
    is Code -> CodeElements
    is Id -> IdElements
    is Markdown -> MarkdownElements
    is Oid -> OidElements
    is PositiveInt -> PositiveIntElements
    is UnsignedInt -> UnsignedIntElements
    is Url -> UrlElements
    is Uuid -> UuidElements
    is Address -> AddressElements
    is Annotation -> AnnotationElements
    is Attachment -> AttachmentElements
    is BackboneElement -> BackboneElementElements
    is Binary -> BinaryElements
    is Bundle -> BundleElements
    is CodeableConcept -> CodeableConceptElements
    is CodeableReference -> CodeableReferenceElements
    is Coding -> CodingElements
    is ContactDetail -> ContactDetailElements
    is ContactPoint -> ContactPointElements
    is Contributor -> ContributorElements
    is DataRequirement -> DataRequirementElements
    is DataType -> DataTypeElements
    is DomainResource -> DomainResourceElements
    is Expression -> ExpressionElements
    is Extension -> ExtensionElements
    is HumanName -> HumanNameElements
    is Identifier -> IdentifierElements
    is Meta -> MetaElements
    is Money -> MoneyElements
    is Narrative -> NarrativeElements
    is ParameterDefinition -> ParameterDefinitionElements
    is Parameters -> ParametersElements
    is Period -> PeriodElements
    is Quantity -> QuantityElements
    is Range -> RangeElements
    is Ratio -> RatioElements
    is RatioRange -> RatioRangeElements
    is Reference -> ReferenceElements
    is RelatedArtifact -> RelatedArtifactElements
    is SampledData -> SampledDataElements
    is Signature -> SignatureElements
    is TriggerDefinition -> TriggerDefinitionElements
    is UsageContext -> UsageContextElements
    is Base64Binary -> Base64BinaryElements
    is Boolean -> BooleanElements
    is Date -> DateElements
    is DateTime -> DateTimeElements
    is Decimal -> DecimalElements
    is Instant -> InstantElements
    is Integer -> IntegerElements
    is String -> StringElements
    is Time -> TimeElements
    is Uri -> UriElements
    is Xhtml -> XhtmlElements
    is Element -> ElementElements
    is Resource -> ResourceElements
    else -> null
  }

/**
 * Returns the elements of the FHIR type of [value], or null if [value] is not an object of a FHIR
 * type in `dev.ohs.fhir.model.r4b`.
 */
public fun typeElementsOf(`value`: Any): TypeElements? =
  typeElementsOf0(value)
    ?: typeElementsOf1(value)
    ?: typeElementsOf2(value)
    ?: typeElementsOf3(value)
    ?: typeElementsOf4(value)
