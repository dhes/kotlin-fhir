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
import kotlin.collections.Map
import kotlin.reflect.KClass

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

private val typeElementsByClass: Map<KClass<*>, TypeElements> = buildMap {
  put(Account.Coverage::class, AccountCoverageElements)
  put(Account.Guarantor::class, AccountGuarantorElements)
  put(ActivityDefinition.DynamicValue::class, ActivityDefinitionDynamicValueElements)
  put(ActivityDefinition.Participant::class, ActivityDefinitionParticipantElements)
  put(
    AdministrableProductDefinition.Property::class,
    AdministrableProductDefinitionPropertyElements,
  )
  put(
    AdministrableProductDefinition.RouteOfAdministration::class,
    AdministrableProductDefinitionRouteOfAdministrationElements,
  )
  put(
    AdministrableProductDefinition.RouteOfAdministration.TargetSpecies::class,
    AdministrableProductDefinitionRouteOfAdministrationTargetSpeciesElements,
  )
  put(
    AdministrableProductDefinition.RouteOfAdministration.TargetSpecies.WithdrawalPeriod::class,
    AdministrableProductDefinitionRouteOfAdministrationTargetSpeciesWithdrawalPeriodElements,
  )
  put(AdverseEvent.SuspectEntity::class, AdverseEventSuspectEntityElements)
  put(AdverseEvent.SuspectEntity.Causality::class, AdverseEventSuspectEntityCausalityElements)
  put(AllergyIntolerance.Reaction::class, AllergyIntoleranceReactionElements)
  put(Appointment.Participant::class, AppointmentParticipantElements)
  put(AuditEvent.Agent::class, AuditEventAgentElements)
  put(AuditEvent.Agent.Network::class, AuditEventAgentNetworkElements)
  put(AuditEvent.Entity::class, AuditEventEntityElements)
  put(AuditEvent.Entity.Detail::class, AuditEventEntityDetailElements)
  put(AuditEvent.Source::class, AuditEventSourceElements)
  put(BiologicallyDerivedProduct.Collection::class, BiologicallyDerivedProductCollectionElements)
  put(
    BiologicallyDerivedProduct.Manipulation::class,
    BiologicallyDerivedProductManipulationElements,
  )
  put(BiologicallyDerivedProduct.Processing::class, BiologicallyDerivedProductProcessingElements)
  put(BiologicallyDerivedProduct.Storage::class, BiologicallyDerivedProductStorageElements)
  put(Bundle.Entry::class, BundleEntryElements)
  put(Bundle.Entry.Request::class, BundleEntryRequestElements)
  put(Bundle.Entry.Response::class, BundleEntryResponseElements)
  put(Bundle.Entry.Search::class, BundleEntrySearchElements)
  put(Bundle.Link::class, BundleLinkElements)
  put(CapabilityStatement.Document::class, CapabilityStatementDocumentElements)
  put(CapabilityStatement.Implementation::class, CapabilityStatementImplementationElements)
  put(CapabilityStatement.Messaging::class, CapabilityStatementMessagingElements)
  put(CapabilityStatement.Messaging.Endpoint::class, CapabilityStatementMessagingEndpointElements)
  put(
    CapabilityStatement.Messaging.SupportedMessage::class,
    CapabilityStatementMessagingSupportedMessageElements,
  )
  put(CapabilityStatement.Rest::class, CapabilityStatementRestElements)
  put(CapabilityStatement.Rest.Interaction::class, CapabilityStatementRestInteractionElements)
  put(CapabilityStatement.Rest.Resource::class, CapabilityStatementRestResourceElements)
  put(
    CapabilityStatement.Rest.Resource.Interaction::class,
    CapabilityStatementRestResourceInteractionElements,
  )
  put(
    CapabilityStatement.Rest.Resource.Operation::class,
    CapabilityStatementRestResourceOperationElements,
  )
  put(
    CapabilityStatement.Rest.Resource.SearchParam::class,
    CapabilityStatementRestResourceSearchParamElements,
  )
  put(CapabilityStatement.Rest.Security::class, CapabilityStatementRestSecurityElements)
  put(CapabilityStatement.Software::class, CapabilityStatementSoftwareElements)
  put(CarePlan.Activity::class, CarePlanActivityElements)
  put(CarePlan.Activity.Detail::class, CarePlanActivityDetailElements)
  put(CareTeam.Participant::class, CareTeamParticipantElements)
  put(CatalogEntry.RelatedEntry::class, CatalogEntryRelatedEntryElements)
  put(ChargeItem.Performer::class, ChargeItemPerformerElements)
  put(ChargeItemDefinition.Applicability::class, ChargeItemDefinitionApplicabilityElements)
  put(ChargeItemDefinition.PropertyGroup::class, ChargeItemDefinitionPropertyGroupElements)
  put(
    ChargeItemDefinition.PropertyGroup.PriceComponent::class,
    ChargeItemDefinitionPropertyGroupPriceComponentElements,
  )
  put(Citation.CitedArtifact::class, CitationCitedArtifactElements)
  put(Citation.CitedArtifact.Abstract::class, CitationCitedArtifactAbstractElements)
  put(Citation.CitedArtifact.Classification::class, CitationCitedArtifactClassificationElements)
  put(
    Citation.CitedArtifact.Classification.WhoClassified::class,
    CitationCitedArtifactClassificationWhoClassifiedElements,
  )
  put(Citation.CitedArtifact.Contributorship::class, CitationCitedArtifactContributorshipElements)
  put(
    Citation.CitedArtifact.Contributorship.Entry::class,
    CitationCitedArtifactContributorshipEntryElements,
  )
  put(
    Citation.CitedArtifact.Contributorship.Entry.AffiliationInfo::class,
    CitationCitedArtifactContributorshipEntryAffiliationInfoElements,
  )
  put(
    Citation.CitedArtifact.Contributorship.Entry.ContributionInstance::class,
    CitationCitedArtifactContributorshipEntryContributionInstanceElements,
  )
  put(
    Citation.CitedArtifact.Contributorship.Summary::class,
    CitationCitedArtifactContributorshipSummaryElements,
  )
  put(Citation.CitedArtifact.Part::class, CitationCitedArtifactPartElements)
  put(Citation.CitedArtifact.PublicationForm::class, CitationCitedArtifactPublicationFormElements)
  put(
    Citation.CitedArtifact.PublicationForm.PeriodicRelease::class,
    CitationCitedArtifactPublicationFormPeriodicReleaseElements,
  )
  put(
    Citation.CitedArtifact.PublicationForm.PeriodicRelease.DateOfPublication::class,
    CitationCitedArtifactPublicationFormPeriodicReleaseDateOfPublicationElements,
  )
  put(
    Citation.CitedArtifact.PublicationForm.PublishedIn::class,
    CitationCitedArtifactPublicationFormPublishedInElements,
  )
  put(Citation.CitedArtifact.RelatesTo::class, CitationCitedArtifactRelatesToElements)
  put(Citation.CitedArtifact.StatusDate::class, CitationCitedArtifactStatusDateElements)
  put(Citation.CitedArtifact.Title::class, CitationCitedArtifactTitleElements)
  put(Citation.CitedArtifact.Version::class, CitationCitedArtifactVersionElements)
  put(Citation.CitedArtifact.WebLocation::class, CitationCitedArtifactWebLocationElements)
  put(Citation.Classification::class, CitationClassificationElements)
  put(Citation.RelatesTo::class, CitationRelatesToElements)
  put(Citation.StatusDate::class, CitationStatusDateElements)
  put(Citation.Summary::class, CitationSummaryElements)
  put(Claim.Accident::class, ClaimAccidentElements)
  put(Claim.CareTeam::class, ClaimCareTeamElements)
  put(Claim.Diagnosis::class, ClaimDiagnosisElements)
  put(Claim.Insurance::class, ClaimInsuranceElements)
  put(Claim.Item::class, ClaimItemElements)
  put(Claim.Item.Detail::class, ClaimItemDetailElements)
  put(Claim.Item.Detail.SubDetail::class, ClaimItemDetailSubDetailElements)
  put(Claim.Payee::class, ClaimPayeeElements)
  put(Claim.Procedure::class, ClaimProcedureElements)
  put(Claim.Related::class, ClaimRelatedElements)
  put(Claim.SupportingInfo::class, ClaimSupportingInfoElements)
  put(ClaimResponse.AddItem::class, ClaimResponseAddItemElements)
  put(ClaimResponse.AddItem.Detail::class, ClaimResponseAddItemDetailElements)
  put(ClaimResponse.AddItem.Detail.SubDetail::class, ClaimResponseAddItemDetailSubDetailElements)
  put(ClaimResponse.Error::class, ClaimResponseErrorElements)
  put(ClaimResponse.Insurance::class, ClaimResponseInsuranceElements)
  put(ClaimResponse.Item::class, ClaimResponseItemElements)
  put(ClaimResponse.Item.Adjudication::class, ClaimResponseItemAdjudicationElements)
  put(ClaimResponse.Item.Detail::class, ClaimResponseItemDetailElements)
  put(ClaimResponse.Item.Detail.SubDetail::class, ClaimResponseItemDetailSubDetailElements)
  put(ClaimResponse.Payment::class, ClaimResponsePaymentElements)
  put(ClaimResponse.ProcessNote::class, ClaimResponseProcessNoteElements)
  put(ClaimResponse.Total::class, ClaimResponseTotalElements)
  put(ClinicalImpression.Finding::class, ClinicalImpressionFindingElements)
  put(ClinicalImpression.Investigation::class, ClinicalImpressionInvestigationElements)
  put(ClinicalUseDefinition.Contraindication::class, ClinicalUseDefinitionContraindicationElements)
  put(
    ClinicalUseDefinition.Contraindication.OtherTherapy::class,
    ClinicalUseDefinitionContraindicationOtherTherapyElements,
  )
  put(ClinicalUseDefinition.Indication::class, ClinicalUseDefinitionIndicationElements)
  put(ClinicalUseDefinition.Interaction::class, ClinicalUseDefinitionInteractionElements)
  put(
    ClinicalUseDefinition.Interaction.Interactant::class,
    ClinicalUseDefinitionInteractionInteractantElements,
  )
  put(
    ClinicalUseDefinition.UndesirableEffect::class,
    ClinicalUseDefinitionUndesirableEffectElements,
  )
  put(ClinicalUseDefinition.Warning::class, ClinicalUseDefinitionWarningElements)
  put(CodeSystem.Concept::class, CodeSystemConceptElements)
  put(CodeSystem.Concept.Designation::class, CodeSystemConceptDesignationElements)
  put(CodeSystem.Concept.Property::class, CodeSystemConceptPropertyElements)
  put(CodeSystem.Filter::class, CodeSystemFilterElements)
  put(CodeSystem.Property::class, CodeSystemPropertyElements)
  put(Communication.Payload::class, CommunicationPayloadElements)
  put(CommunicationRequest.Payload::class, CommunicationRequestPayloadElements)
  put(CompartmentDefinition.Resource::class, CompartmentDefinitionResourceElements)
  put(Composition.Attester::class, CompositionAttesterElements)
  put(Composition.Event::class, CompositionEventElements)
  put(Composition.RelatesTo::class, CompositionRelatesToElements)
  put(Composition.Section::class, CompositionSectionElements)
  put(ConceptMap.Group::class, ConceptMapGroupElements)
  put(ConceptMap.Group.Element::class, ConceptMapGroupElementElements)
  put(ConceptMap.Group.Element.Target::class, ConceptMapGroupElementTargetElements)
  put(
    ConceptMap.Group.Element.Target.DependsOn::class,
    ConceptMapGroupElementTargetDependsOnElements,
  )
  put(ConceptMap.Group.Unmapped::class, ConceptMapGroupUnmappedElements)
  put(Condition.Evidence::class, ConditionEvidenceElements)
  put(Condition.Stage::class, ConditionStageElements)
  put(Consent.Policy::class, ConsentPolicyElements)
  put(Consent.Provision::class, ConsentProvisionElements)
  put(Consent.Provision.Actor::class, ConsentProvisionActorElements)
  put(Consent.Provision.Data::class, ConsentProvisionDataElements)
  put(Consent.Verification::class, ConsentVerificationElements)
  put(Contract.ContentDefinition::class, ContractContentDefinitionElements)
  put(Contract.Friendly::class, ContractFriendlyElements)
  put(Contract.Legal::class, ContractLegalElements)
  put(Contract.Rule::class, ContractRuleElements)
  put(Contract.Signer::class, ContractSignerElements)
  put(Contract.Term::class, ContractTermElements)
  put(Contract.Term.Action::class, ContractTermActionElements)
  put(Contract.Term.Action.Subject::class, ContractTermActionSubjectElements)
  put(Contract.Term.Asset::class, ContractTermAssetElements)
  put(Contract.Term.Asset.Context::class, ContractTermAssetContextElements)
  put(Contract.Term.Asset.ValuedItem::class, ContractTermAssetValuedItemElements)
  put(Contract.Term.Offer::class, ContractTermOfferElements)
  put(Contract.Term.Offer.Answer::class, ContractTermOfferAnswerElements)
  put(Contract.Term.Offer.Party::class, ContractTermOfferPartyElements)
  put(Contract.Term.SecurityLabel::class, ContractTermSecurityLabelElements)
  put(Coverage.Class::class, CoverageClassElements)
  put(Coverage.CostToBeneficiary::class, CoverageCostToBeneficiaryElements)
  put(Coverage.CostToBeneficiary.Exception::class, CoverageCostToBeneficiaryExceptionElements)
  put(CoverageEligibilityRequest.Insurance::class, CoverageEligibilityRequestInsuranceElements)
  put(CoverageEligibilityRequest.Item::class, CoverageEligibilityRequestItemElements)
  put(
    CoverageEligibilityRequest.Item.Diagnosis::class,
    CoverageEligibilityRequestItemDiagnosisElements,
  )
  put(
    CoverageEligibilityRequest.SupportingInfo::class,
    CoverageEligibilityRequestSupportingInfoElements,
  )
  put(CoverageEligibilityResponse.Error::class, CoverageEligibilityResponseErrorElements)
  put(CoverageEligibilityResponse.Insurance::class, CoverageEligibilityResponseInsuranceElements)
  put(
    CoverageEligibilityResponse.Insurance.Item::class,
    CoverageEligibilityResponseInsuranceItemElements,
  )
  put(
    CoverageEligibilityResponse.Insurance.Item.Benefit::class,
    CoverageEligibilityResponseInsuranceItemBenefitElements,
  )
  put(DataRequirement.CodeFilter::class, DataRequirementCodeFilterElements)
  put(DataRequirement.DateFilter::class, DataRequirementDateFilterElements)
  put(DataRequirement.Sort::class, DataRequirementSortElements)
  put(DetectedIssue.Evidence::class, DetectedIssueEvidenceElements)
  put(DetectedIssue.Mitigation::class, DetectedIssueMitigationElements)
  put(Device.DeviceName::class, DeviceDeviceNameElements)
  put(Device.Property::class, DevicePropertyElements)
  put(Device.Specialization::class, DeviceSpecializationElements)
  put(Device.UdiCarrier::class, DeviceUdiCarrierElements)
  put(Device.Version::class, DeviceVersionElements)
  put(DeviceDefinition.Capability::class, DeviceDefinitionCapabilityElements)
  put(DeviceDefinition.DeviceName::class, DeviceDefinitionDeviceNameElements)
  put(DeviceDefinition.Material::class, DeviceDefinitionMaterialElements)
  put(DeviceDefinition.Property::class, DeviceDefinitionPropertyElements)
  put(DeviceDefinition.Specialization::class, DeviceDefinitionSpecializationElements)
  put(DeviceDefinition.UdiDeviceIdentifier::class, DeviceDefinitionUdiDeviceIdentifierElements)
  put(DeviceMetric.Calibration::class, DeviceMetricCalibrationElements)
  put(DeviceRequest.Parameter::class, DeviceRequestParameterElements)
  put(DiagnosticReport.Media::class, DiagnosticReportMediaElements)
  put(DocumentManifest.Related::class, DocumentManifestRelatedElements)
  put(DocumentReference.Content::class, DocumentReferenceContentElements)
  put(DocumentReference.Context::class, DocumentReferenceContextElements)
  put(DocumentReference.RelatesTo::class, DocumentReferenceRelatesToElements)
  put(Dosage.DoseAndRate::class, DosageDoseAndRateElements)
  put(ElementDefinition.Base::class, ElementDefinitionBaseElements)
  put(ElementDefinition.Binding::class, ElementDefinitionBindingElements)
  put(ElementDefinition.Constraint::class, ElementDefinitionConstraintElements)
  put(ElementDefinition.Example::class, ElementDefinitionExampleElements)
  put(ElementDefinition.Mapping::class, ElementDefinitionMappingElements)
  put(ElementDefinition.Slicing::class, ElementDefinitionSlicingElements)
  put(ElementDefinition.Slicing.Discriminator::class, ElementDefinitionSlicingDiscriminatorElements)
  put(ElementDefinition.Type::class, ElementDefinitionTypeElements)
  put(Encounter.ClassHistory::class, EncounterClassHistoryElements)
  put(Encounter.Diagnosis::class, EncounterDiagnosisElements)
  put(Encounter.Hospitalization::class, EncounterHospitalizationElements)
  put(Encounter.Location::class, EncounterLocationElements)
  put(Encounter.Participant::class, EncounterParticipantElements)
  put(Encounter.StatusHistory::class, EncounterStatusHistoryElements)
  put(EpisodeOfCare.Diagnosis::class, EpisodeOfCareDiagnosisElements)
  put(EpisodeOfCare.StatusHistory::class, EpisodeOfCareStatusHistoryElements)
  put(Evidence.Certainty::class, EvidenceCertaintyElements)
  put(Evidence.Statistic::class, EvidenceStatisticElements)
  put(Evidence.Statistic.AttributeEstimate::class, EvidenceStatisticAttributeEstimateElements)
  put(Evidence.Statistic.ModelCharacteristic::class, EvidenceStatisticModelCharacteristicElements)
  put(
    Evidence.Statistic.ModelCharacteristic.Variable::class,
    EvidenceStatisticModelCharacteristicVariableElements,
  )
  put(Evidence.Statistic.SampleSize::class, EvidenceStatisticSampleSizeElements)
  put(Evidence.VariableDefinition::class, EvidenceVariableDefinitionElements)
  put(EvidenceReport.RelatesTo::class, EvidenceReportRelatesToElements)
  put(EvidenceReport.Section::class, EvidenceReportSectionElements)
  put(EvidenceReport.Subject::class, EvidenceReportSubjectElements)
  put(EvidenceReport.Subject.Characteristic::class, EvidenceReportSubjectCharacteristicElements)
  put(EvidenceVariable.Category::class, EvidenceVariableCategoryElements)
  put(EvidenceVariable.Characteristic::class, EvidenceVariableCharacteristicElements)
  put(
    EvidenceVariable.Characteristic.TimeFromStart::class,
    EvidenceVariableCharacteristicTimeFromStartElements,
  )
  put(ExampleScenario.Actor::class, ExampleScenarioActorElements)
  put(ExampleScenario.Instance::class, ExampleScenarioInstanceElements)
  put(
    ExampleScenario.Instance.ContainedInstance::class,
    ExampleScenarioInstanceContainedInstanceElements,
  )
  put(ExampleScenario.Instance.Version::class, ExampleScenarioInstanceVersionElements)
  put(ExampleScenario.Process::class, ExampleScenarioProcessElements)
  put(ExampleScenario.Process.Step::class, ExampleScenarioProcessStepElements)
  put(
    ExampleScenario.Process.Step.Alternative::class,
    ExampleScenarioProcessStepAlternativeElements,
  )
  put(ExampleScenario.Process.Step.Operation::class, ExampleScenarioProcessStepOperationElements)
  put(ExplanationOfBenefit.Accident::class, ExplanationOfBenefitAccidentElements)
  put(ExplanationOfBenefit.AddItem::class, ExplanationOfBenefitAddItemElements)
  put(ExplanationOfBenefit.AddItem.Detail::class, ExplanationOfBenefitAddItemDetailElements)
  put(
    ExplanationOfBenefit.AddItem.Detail.SubDetail::class,
    ExplanationOfBenefitAddItemDetailSubDetailElements,
  )
  put(ExplanationOfBenefit.BenefitBalance::class, ExplanationOfBenefitBenefitBalanceElements)
  put(
    ExplanationOfBenefit.BenefitBalance.Financial::class,
    ExplanationOfBenefitBenefitBalanceFinancialElements,
  )
  put(ExplanationOfBenefit.CareTeam::class, ExplanationOfBenefitCareTeamElements)
  put(ExplanationOfBenefit.Diagnosis::class, ExplanationOfBenefitDiagnosisElements)
  put(ExplanationOfBenefit.Insurance::class, ExplanationOfBenefitInsuranceElements)
  put(ExplanationOfBenefit.Item::class, ExplanationOfBenefitItemElements)
  put(ExplanationOfBenefit.Item.Adjudication::class, ExplanationOfBenefitItemAdjudicationElements)
  put(ExplanationOfBenefit.Item.Detail::class, ExplanationOfBenefitItemDetailElements)
  put(
    ExplanationOfBenefit.Item.Detail.SubDetail::class,
    ExplanationOfBenefitItemDetailSubDetailElements,
  )
  put(ExplanationOfBenefit.Payee::class, ExplanationOfBenefitPayeeElements)
  put(ExplanationOfBenefit.Payment::class, ExplanationOfBenefitPaymentElements)
  put(ExplanationOfBenefit.Procedure::class, ExplanationOfBenefitProcedureElements)
  put(ExplanationOfBenefit.ProcessNote::class, ExplanationOfBenefitProcessNoteElements)
  put(ExplanationOfBenefit.Related::class, ExplanationOfBenefitRelatedElements)
  put(ExplanationOfBenefit.SupportingInfo::class, ExplanationOfBenefitSupportingInfoElements)
  put(ExplanationOfBenefit.Total::class, ExplanationOfBenefitTotalElements)
  put(FamilyMemberHistory.Condition::class, FamilyMemberHistoryConditionElements)
  put(Goal.Target::class, GoalTargetElements)
  put(GraphDefinition.Link::class, GraphDefinitionLinkElements)
  put(GraphDefinition.Link.Target::class, GraphDefinitionLinkTargetElements)
  put(GraphDefinition.Link.Target.Compartment::class, GraphDefinitionLinkTargetCompartmentElements)
  put(Group.Characteristic::class, GroupCharacteristicElements)
  put(Group.Member::class, GroupMemberElements)
  put(HealthcareService.AvailableTime::class, HealthcareServiceAvailableTimeElements)
  put(HealthcareService.Eligibility::class, HealthcareServiceEligibilityElements)
  put(HealthcareService.NotAvailable::class, HealthcareServiceNotAvailableElements)
  put(ImagingStudy.Series::class, ImagingStudySeriesElements)
  put(ImagingStudy.Series.Instance::class, ImagingStudySeriesInstanceElements)
  put(ImagingStudy.Series.Performer::class, ImagingStudySeriesPerformerElements)
  put(Immunization.Education::class, ImmunizationEducationElements)
  put(Immunization.Performer::class, ImmunizationPerformerElements)
  put(Immunization.ProtocolApplied::class, ImmunizationProtocolAppliedElements)
  put(Immunization.Reaction::class, ImmunizationReactionElements)
  put(
    ImmunizationRecommendation.Recommendation::class,
    ImmunizationRecommendationRecommendationElements,
  )
  put(
    ImmunizationRecommendation.Recommendation.DateCriterion::class,
    ImmunizationRecommendationRecommendationDateCriterionElements,
  )
  put(ImplementationGuide.Definition::class, ImplementationGuideDefinitionElements)
  put(ImplementationGuide.Definition.Grouping::class, ImplementationGuideDefinitionGroupingElements)
  put(ImplementationGuide.Definition.Page::class, ImplementationGuideDefinitionPageElements)
  put(
    ImplementationGuide.Definition.Parameter::class,
    ImplementationGuideDefinitionParameterElements,
  )
  put(ImplementationGuide.Definition.Resource::class, ImplementationGuideDefinitionResourceElements)
  put(ImplementationGuide.Definition.Template::class, ImplementationGuideDefinitionTemplateElements)
  put(ImplementationGuide.DependsOn::class, ImplementationGuideDependsOnElements)
  put(ImplementationGuide.Global::class, ImplementationGuideGlobalElements)
  put(ImplementationGuide.Manifest::class, ImplementationGuideManifestElements)
  put(ImplementationGuide.Manifest.Page::class, ImplementationGuideManifestPageElements)
  put(ImplementationGuide.Manifest.Resource::class, ImplementationGuideManifestResourceElements)
  put(Ingredient.Manufacturer::class, IngredientManufacturerElements)
  put(Ingredient.Substance::class, IngredientSubstanceElements)
  put(Ingredient.Substance.Strength::class, IngredientSubstanceStrengthElements)
  put(
    Ingredient.Substance.Strength.ReferenceStrength::class,
    IngredientSubstanceStrengthReferenceStrengthElements,
  )
  put(InsurancePlan.Contact::class, InsurancePlanContactElements)
  put(InsurancePlan.Coverage::class, InsurancePlanCoverageElements)
  put(InsurancePlan.Coverage.Benefit::class, InsurancePlanCoverageBenefitElements)
  put(InsurancePlan.Coverage.Benefit.Limit::class, InsurancePlanCoverageBenefitLimitElements)
  put(InsurancePlan.Plan::class, InsurancePlanPlanElements)
  put(InsurancePlan.Plan.GeneralCost::class, InsurancePlanPlanGeneralCostElements)
  put(InsurancePlan.Plan.SpecificCost::class, InsurancePlanPlanSpecificCostElements)
  put(InsurancePlan.Plan.SpecificCost.Benefit::class, InsurancePlanPlanSpecificCostBenefitElements)
  put(
    InsurancePlan.Plan.SpecificCost.Benefit.Cost::class,
    InsurancePlanPlanSpecificCostBenefitCostElements,
  )
  put(Invoice.LineItem::class, InvoiceLineItemElements)
  put(Invoice.LineItem.PriceComponent::class, InvoiceLineItemPriceComponentElements)
  put(Invoice.Participant::class, InvoiceParticipantElements)
  put(Linkage.Item::class, LinkageItemElements)
  put(List.Entry::class, ListEntryElements)
  put(Location.HoursOfOperation::class, LocationHoursOfOperationElements)
  put(Location.Position::class, LocationPositionElements)
  put(ManufacturedItemDefinition.Property::class, ManufacturedItemDefinitionPropertyElements)
  put(Measure.Group::class, MeasureGroupElements)
  put(Measure.Group.Population::class, MeasureGroupPopulationElements)
  put(Measure.Group.Stratifier::class, MeasureGroupStratifierElements)
  put(Measure.Group.Stratifier.Component::class, MeasureGroupStratifierComponentElements)
  put(Measure.SupplementalData::class, MeasureSupplementalDataElements)
  put(MeasureReport.Group::class, MeasureReportGroupElements)
  put(MeasureReport.Group.Population::class, MeasureReportGroupPopulationElements)
  put(MeasureReport.Group.Stratifier::class, MeasureReportGroupStratifierElements)
  put(MeasureReport.Group.Stratifier.Stratum::class, MeasureReportGroupStratifierStratumElements)
  put(
    MeasureReport.Group.Stratifier.Stratum.Component::class,
    MeasureReportGroupStratifierStratumComponentElements,
  )
  put(
    MeasureReport.Group.Stratifier.Stratum.Population::class,
    MeasureReportGroupStratifierStratumPopulationElements,
  )
  put(Medication.Batch::class, MedicationBatchElements)
  put(Medication.Ingredient::class, MedicationIngredientElements)
  put(MedicationAdministration.Dosage::class, MedicationAdministrationDosageElements)
  put(MedicationAdministration.Performer::class, MedicationAdministrationPerformerElements)
  put(MedicationDispense.Performer::class, MedicationDispensePerformerElements)
  put(MedicationDispense.Substitution::class, MedicationDispenseSubstitutionElements)
  put(
    MedicationKnowledge.AdministrationGuidelines::class,
    MedicationKnowledgeAdministrationGuidelinesElements,
  )
  put(
    MedicationKnowledge.AdministrationGuidelines.Dosage::class,
    MedicationKnowledgeAdministrationGuidelinesDosageElements,
  )
  put(
    MedicationKnowledge.AdministrationGuidelines.PatientCharacteristics::class,
    MedicationKnowledgeAdministrationGuidelinesPatientCharacteristicsElements,
  )
  put(MedicationKnowledge.Cost::class, MedicationKnowledgeCostElements)
  put(MedicationKnowledge.DrugCharacteristic::class, MedicationKnowledgeDrugCharacteristicElements)
  put(MedicationKnowledge.Ingredient::class, MedicationKnowledgeIngredientElements)
  put(MedicationKnowledge.Kinetics::class, MedicationKnowledgeKineticsElements)
  put(
    MedicationKnowledge.MedicineClassification::class,
    MedicationKnowledgeMedicineClassificationElements,
  )
  put(MedicationKnowledge.MonitoringProgram::class, MedicationKnowledgeMonitoringProgramElements)
  put(MedicationKnowledge.Monograph::class, MedicationKnowledgeMonographElements)
  put(MedicationKnowledge.Packaging::class, MedicationKnowledgePackagingElements)
  put(MedicationKnowledge.Regulatory::class, MedicationKnowledgeRegulatoryElements)
  put(
    MedicationKnowledge.Regulatory.MaxDispense::class,
    MedicationKnowledgeRegulatoryMaxDispenseElements,
  )
  put(MedicationKnowledge.Regulatory.Schedule::class, MedicationKnowledgeRegulatoryScheduleElements)
  put(
    MedicationKnowledge.Regulatory.Substitution::class,
    MedicationKnowledgeRegulatorySubstitutionElements,
  )
  put(
    MedicationKnowledge.RelatedMedicationKnowledge::class,
    MedicationKnowledgeRelatedMedicationKnowledgeElements,
  )
  put(MedicationRequest.DispenseRequest::class, MedicationRequestDispenseRequestElements)
  put(
    MedicationRequest.DispenseRequest.InitialFill::class,
    MedicationRequestDispenseRequestInitialFillElements,
  )
  put(MedicationRequest.Substitution::class, MedicationRequestSubstitutionElements)
  put(
    MedicinalProductDefinition.Characteristic::class,
    MedicinalProductDefinitionCharacteristicElements,
  )
  put(MedicinalProductDefinition.Contact::class, MedicinalProductDefinitionContactElements)
  put(
    MedicinalProductDefinition.CrossReference::class,
    MedicinalProductDefinitionCrossReferenceElements,
  )
  put(MedicinalProductDefinition.Name::class, MedicinalProductDefinitionNameElements)
  put(
    MedicinalProductDefinition.Name.CountryLanguage::class,
    MedicinalProductDefinitionNameCountryLanguageElements,
  )
  put(
    MedicinalProductDefinition.Name.NamePart::class,
    MedicinalProductDefinitionNameNamePartElements,
  )
  put(MedicinalProductDefinition.Operation::class, MedicinalProductDefinitionOperationElements)
  put(MessageDefinition.AllowedResponse::class, MessageDefinitionAllowedResponseElements)
  put(MessageDefinition.Focus::class, MessageDefinitionFocusElements)
  put(MessageHeader.Destination::class, MessageHeaderDestinationElements)
  put(MessageHeader.Response::class, MessageHeaderResponseElements)
  put(MessageHeader.Source::class, MessageHeaderSourceElements)
  put(MolecularSequence.Quality::class, MolecularSequenceQualityElements)
  put(MolecularSequence.Quality.Roc::class, MolecularSequenceQualityRocElements)
  put(MolecularSequence.ReferenceSeq::class, MolecularSequenceReferenceSeqElements)
  put(MolecularSequence.Repository::class, MolecularSequenceRepositoryElements)
  put(MolecularSequence.StructureVariant::class, MolecularSequenceStructureVariantElements)
  put(
    MolecularSequence.StructureVariant.Inner::class,
    MolecularSequenceStructureVariantInnerElements,
  )
  put(
    MolecularSequence.StructureVariant.Outer::class,
    MolecularSequenceStructureVariantOuterElements,
  )
  put(MolecularSequence.Variant::class, MolecularSequenceVariantElements)
  put(NamingSystem.UniqueId::class, NamingSystemUniqueIdElements)
  put(NutritionOrder.EnteralFormula::class, NutritionOrderEnteralFormulaElements)
  put(
    NutritionOrder.EnteralFormula.Administration::class,
    NutritionOrderEnteralFormulaAdministrationElements,
  )
  put(NutritionOrder.OralDiet::class, NutritionOrderOralDietElements)
  put(NutritionOrder.OralDiet.Nutrient::class, NutritionOrderOralDietNutrientElements)
  put(NutritionOrder.OralDiet.Texture::class, NutritionOrderOralDietTextureElements)
  put(NutritionOrder.Supplement::class, NutritionOrderSupplementElements)
  put(NutritionProduct.Ingredient::class, NutritionProductIngredientElements)
  put(NutritionProduct.Instance::class, NutritionProductInstanceElements)
  put(NutritionProduct.Nutrient::class, NutritionProductNutrientElements)
  put(NutritionProduct.ProductCharacteristic::class, NutritionProductProductCharacteristicElements)
  put(Observation.Component::class, ObservationComponentElements)
  put(Observation.ReferenceRange::class, ObservationReferenceRangeElements)
  put(
    ObservationDefinition.QualifiedInterval::class,
    ObservationDefinitionQualifiedIntervalElements,
  )
  put(
    ObservationDefinition.QuantitativeDetails::class,
    ObservationDefinitionQuantitativeDetailsElements,
  )
  put(OperationDefinition.Overload::class, OperationDefinitionOverloadElements)
  put(OperationDefinition.Parameter::class, OperationDefinitionParameterElements)
  put(OperationDefinition.Parameter.Binding::class, OperationDefinitionParameterBindingElements)
  put(
    OperationDefinition.Parameter.ReferencedFrom::class,
    OperationDefinitionParameterReferencedFromElements,
  )
  put(OperationOutcome.Issue::class, OperationOutcomeIssueElements)
  put(Organization.Contact::class, OrganizationContactElements)
  put(
    PackagedProductDefinition.LegalStatusOfSupply::class,
    PackagedProductDefinitionLegalStatusOfSupplyElements,
  )
  put(PackagedProductDefinition.Package::class, PackagedProductDefinitionPackageElements)
  put(
    PackagedProductDefinition.Package.ContainedItem::class,
    PackagedProductDefinitionPackageContainedItemElements,
  )
  put(
    PackagedProductDefinition.Package.Property::class,
    PackagedProductDefinitionPackagePropertyElements,
  )
  put(
    PackagedProductDefinition.Package.ShelfLifeStorage::class,
    PackagedProductDefinitionPackageShelfLifeStorageElements,
  )
  put(Parameters.Parameter::class, ParametersParameterElements)
  put(Patient.Communication::class, PatientCommunicationElements)
  put(Patient.Contact::class, PatientContactElements)
  put(Patient.Link::class, PatientLinkElements)
  put(PaymentReconciliation.Detail::class, PaymentReconciliationDetailElements)
  put(PaymentReconciliation.ProcessNote::class, PaymentReconciliationProcessNoteElements)
  put(Person.Link::class, PersonLinkElements)
  put(PlanDefinition.Action::class, PlanDefinitionActionElements)
  put(PlanDefinition.Action.Condition::class, PlanDefinitionActionConditionElements)
  put(PlanDefinition.Action.DynamicValue::class, PlanDefinitionActionDynamicValueElements)
  put(PlanDefinition.Action.Participant::class, PlanDefinitionActionParticipantElements)
  put(PlanDefinition.Action.RelatedAction::class, PlanDefinitionActionRelatedActionElements)
  put(PlanDefinition.Goal::class, PlanDefinitionGoalElements)
  put(PlanDefinition.Goal.Target::class, PlanDefinitionGoalTargetElements)
  put(Practitioner.Qualification::class, PractitionerQualificationElements)
  put(PractitionerRole.AvailableTime::class, PractitionerRoleAvailableTimeElements)
  put(PractitionerRole.NotAvailable::class, PractitionerRoleNotAvailableElements)
  put(Procedure.FocalDevice::class, ProcedureFocalDeviceElements)
  put(Procedure.Performer::class, ProcedurePerformerElements)
  put(Provenance.Agent::class, ProvenanceAgentElements)
  put(Provenance.Entity::class, ProvenanceEntityElements)
  put(Questionnaire.Item::class, QuestionnaireItemElements)
  put(Questionnaire.Item.AnswerOption::class, QuestionnaireItemAnswerOptionElements)
  put(Questionnaire.Item.EnableWhen::class, QuestionnaireItemEnableWhenElements)
  put(Questionnaire.Item.Initial::class, QuestionnaireItemInitialElements)
  put(QuestionnaireResponse.Item::class, QuestionnaireResponseItemElements)
  put(QuestionnaireResponse.Item.Answer::class, QuestionnaireResponseItemAnswerElements)
  put(RegulatedAuthorization.Case::class, RegulatedAuthorizationCaseElements)
  put(RelatedPerson.Communication::class, RelatedPersonCommunicationElements)
  put(RequestGroup.Action::class, RequestGroupActionElements)
  put(RequestGroup.Action.Condition::class, RequestGroupActionConditionElements)
  put(RequestGroup.Action.RelatedAction::class, RequestGroupActionRelatedActionElements)
  put(
    ResearchElementDefinition.Characteristic::class,
    ResearchElementDefinitionCharacteristicElements,
  )
  put(ResearchStudy.Arm::class, ResearchStudyArmElements)
  put(ResearchStudy.Objective::class, ResearchStudyObjectiveElements)
  put(RiskAssessment.Prediction::class, RiskAssessmentPredictionElements)
  put(SearchParameter.Component::class, SearchParameterComponentElements)
  put(Specimen.Collection::class, SpecimenCollectionElements)
  put(Specimen.Container::class, SpecimenContainerElements)
  put(Specimen.Processing::class, SpecimenProcessingElements)
  put(SpecimenDefinition.TypeTested::class, SpecimenDefinitionTypeTestedElements)
  put(SpecimenDefinition.TypeTested.Container::class, SpecimenDefinitionTypeTestedContainerElements)
  put(
    SpecimenDefinition.TypeTested.Container.Additive::class,
    SpecimenDefinitionTypeTestedContainerAdditiveElements,
  )
  put(SpecimenDefinition.TypeTested.Handling::class, SpecimenDefinitionTypeTestedHandlingElements)
  put(StructureDefinition.Context::class, StructureDefinitionContextElements)
  put(StructureDefinition.Differential::class, StructureDefinitionDifferentialElements)
  put(StructureDefinition.Mapping::class, StructureDefinitionMappingElements)
  put(StructureDefinition.Snapshot::class, StructureDefinitionSnapshotElements)
  put(StructureMap.Group::class, StructureMapGroupElements)
  put(StructureMap.Group.Input::class, StructureMapGroupInputElements)
  put(StructureMap.Group.Rule::class, StructureMapGroupRuleElements)
  put(StructureMap.Group.Rule.Dependent::class, StructureMapGroupRuleDependentElements)
  put(StructureMap.Group.Rule.Source::class, StructureMapGroupRuleSourceElements)
  put(StructureMap.Group.Rule.Target::class, StructureMapGroupRuleTargetElements)
  put(StructureMap.Group.Rule.Target.Parameter::class, StructureMapGroupRuleTargetParameterElements)
  put(StructureMap.Structure::class, StructureMapStructureElements)
  put(Subscription.Channel::class, SubscriptionChannelElements)
  put(SubscriptionStatus.NotificationEvent::class, SubscriptionStatusNotificationEventElements)
  put(SubscriptionTopic.CanFilterBy::class, SubscriptionTopicCanFilterByElements)
  put(SubscriptionTopic.EventTrigger::class, SubscriptionTopicEventTriggerElements)
  put(SubscriptionTopic.NotificationShape::class, SubscriptionTopicNotificationShapeElements)
  put(SubscriptionTopic.ResourceTrigger::class, SubscriptionTopicResourceTriggerElements)
  put(
    SubscriptionTopic.ResourceTrigger.QueryCriteria::class,
    SubscriptionTopicResourceTriggerQueryCriteriaElements,
  )
  put(Substance.Ingredient::class, SubstanceIngredientElements)
  put(Substance.Instance::class, SubstanceInstanceElements)
  put(SubstanceDefinition.Code::class, SubstanceDefinitionCodeElements)
  put(SubstanceDefinition.Moiety::class, SubstanceDefinitionMoietyElements)
  put(SubstanceDefinition.MolecularWeight::class, SubstanceDefinitionMolecularWeightElements)
  put(SubstanceDefinition.Name::class, SubstanceDefinitionNameElements)
  put(SubstanceDefinition.Name.Official::class, SubstanceDefinitionNameOfficialElements)
  put(SubstanceDefinition.Property::class, SubstanceDefinitionPropertyElements)
  put(SubstanceDefinition.Relationship::class, SubstanceDefinitionRelationshipElements)
  put(SubstanceDefinition.SourceMaterial::class, SubstanceDefinitionSourceMaterialElements)
  put(SubstanceDefinition.Structure::class, SubstanceDefinitionStructureElements)
  put(
    SubstanceDefinition.Structure.Representation::class,
    SubstanceDefinitionStructureRepresentationElements,
  )
  put(SupplyDelivery.SuppliedItem::class, SupplyDeliverySuppliedItemElements)
  put(SupplyRequest.Parameter::class, SupplyRequestParameterElements)
  put(Task.Input::class, TaskInputElements)
  put(Task.Output::class, TaskOutputElements)
  put(Task.Restriction::class, TaskRestrictionElements)
  put(TerminologyCapabilities.Closure::class, TerminologyCapabilitiesClosureElements)
  put(TerminologyCapabilities.CodeSystem::class, TerminologyCapabilitiesCodeSystemElements)
  put(
    TerminologyCapabilities.CodeSystem.Version::class,
    TerminologyCapabilitiesCodeSystemVersionElements,
  )
  put(
    TerminologyCapabilities.CodeSystem.Version.Filter::class,
    TerminologyCapabilitiesCodeSystemVersionFilterElements,
  )
  put(TerminologyCapabilities.Expansion::class, TerminologyCapabilitiesExpansionElements)
  put(
    TerminologyCapabilities.Expansion.Parameter::class,
    TerminologyCapabilitiesExpansionParameterElements,
  )
  put(TerminologyCapabilities.Implementation::class, TerminologyCapabilitiesImplementationElements)
  put(TerminologyCapabilities.Software::class, TerminologyCapabilitiesSoftwareElements)
  put(TerminologyCapabilities.Translation::class, TerminologyCapabilitiesTranslationElements)
  put(TerminologyCapabilities.ValidateCode::class, TerminologyCapabilitiesValidateCodeElements)
  put(TestReport.Participant::class, TestReportParticipantElements)
  put(TestReport.Setup::class, TestReportSetupElements)
  put(TestReport.Setup.Action::class, TestReportSetupActionElements)
  put(TestReport.Setup.Action.Assert::class, TestReportSetupActionAssertElements)
  put(TestReport.Setup.Action.Operation::class, TestReportSetupActionOperationElements)
  put(TestReport.Teardown::class, TestReportTeardownElements)
  put(TestReport.Teardown.Action::class, TestReportTeardownActionElements)
  put(TestReport.Test::class, TestReportTestElements)
  put(TestReport.Test.Action::class, TestReportTestActionElements)
  put(TestScript.Destination::class, TestScriptDestinationElements)
  put(TestScript.Fixture::class, TestScriptFixtureElements)
  put(TestScript.Metadata::class, TestScriptMetadataElements)
  put(TestScript.Metadata.Capability::class, TestScriptMetadataCapabilityElements)
  put(TestScript.Metadata.Link::class, TestScriptMetadataLinkElements)
  put(TestScript.Origin::class, TestScriptOriginElements)
  put(TestScript.Setup::class, TestScriptSetupElements)
  put(TestScript.Setup.Action::class, TestScriptSetupActionElements)
  put(TestScript.Setup.Action.Assert::class, TestScriptSetupActionAssertElements)
  put(TestScript.Setup.Action.Operation::class, TestScriptSetupActionOperationElements)
  put(
    TestScript.Setup.Action.Operation.RequestHeader::class,
    TestScriptSetupActionOperationRequestHeaderElements,
  )
  put(TestScript.Teardown::class, TestScriptTeardownElements)
  put(TestScript.Teardown.Action::class, TestScriptTeardownActionElements)
  put(TestScript.Test::class, TestScriptTestElements)
  put(TestScript.Test.Action::class, TestScriptTestActionElements)
  put(TestScript.Variable::class, TestScriptVariableElements)
  put(Timing.Repeat::class, TimingRepeatElements)
  put(ValueSet.Compose::class, ValueSetComposeElements)
  put(ValueSet.Compose.Include::class, ValueSetComposeIncludeElements)
  put(ValueSet.Compose.Include.Concept::class, ValueSetComposeIncludeConceptElements)
  put(
    ValueSet.Compose.Include.Concept.Designation::class,
    ValueSetComposeIncludeConceptDesignationElements,
  )
  put(ValueSet.Compose.Include.Filter::class, ValueSetComposeIncludeFilterElements)
  put(ValueSet.Expansion::class, ValueSetExpansionElements)
  put(ValueSet.Expansion.Contains::class, ValueSetExpansionContainsElements)
  put(ValueSet.Expansion.Parameter::class, ValueSetExpansionParameterElements)
  put(VerificationResult.Attestation::class, VerificationResultAttestationElements)
  put(VerificationResult.PrimarySource::class, VerificationResultPrimarySourceElements)
  put(VerificationResult.Validator::class, VerificationResultValidatorElements)
  put(VisionPrescription.LensSpecification::class, VisionPrescriptionLensSpecificationElements)
  put(
    VisionPrescription.LensSpecification.Prism::class,
    VisionPrescriptionLensSpecificationPrismElements,
  )
  put(Account::class, AccountElements)
  put(ActivityDefinition::class, ActivityDefinitionElements)
  put(AdministrableProductDefinition::class, AdministrableProductDefinitionElements)
  put(AdverseEvent::class, AdverseEventElements)
  put(Age::class, AgeElements)
  put(AllergyIntolerance::class, AllergyIntoleranceElements)
  put(Appointment::class, AppointmentElements)
  put(AppointmentResponse::class, AppointmentResponseElements)
  put(AuditEvent::class, AuditEventElements)
  put(Basic::class, BasicElements)
  put(BiologicallyDerivedProduct::class, BiologicallyDerivedProductElements)
  put(BodyStructure::class, BodyStructureElements)
  put(CapabilityStatement::class, CapabilityStatementElements)
  put(CarePlan::class, CarePlanElements)
  put(CareTeam::class, CareTeamElements)
  put(CatalogEntry::class, CatalogEntryElements)
  put(ChargeItem::class, ChargeItemElements)
  put(ChargeItemDefinition::class, ChargeItemDefinitionElements)
  put(Citation::class, CitationElements)
  put(Claim::class, ClaimElements)
  put(ClaimResponse::class, ClaimResponseElements)
  put(ClinicalImpression::class, ClinicalImpressionElements)
  put(ClinicalUseDefinition::class, ClinicalUseDefinitionElements)
  put(CodeSystem::class, CodeSystemElements)
  put(Communication::class, CommunicationElements)
  put(CommunicationRequest::class, CommunicationRequestElements)
  put(CompartmentDefinition::class, CompartmentDefinitionElements)
  put(Composition::class, CompositionElements)
  put(ConceptMap::class, ConceptMapElements)
  put(Condition::class, ConditionElements)
  put(Consent::class, ConsentElements)
  put(Contract::class, ContractElements)
  put(Count::class, CountElements)
  put(Coverage::class, CoverageElements)
  put(CoverageEligibilityRequest::class, CoverageEligibilityRequestElements)
  put(CoverageEligibilityResponse::class, CoverageEligibilityResponseElements)
  put(DetectedIssue::class, DetectedIssueElements)
  put(Device::class, DeviceElements)
  put(DeviceDefinition::class, DeviceDefinitionElements)
  put(DeviceMetric::class, DeviceMetricElements)
  put(DeviceRequest::class, DeviceRequestElements)
  put(DeviceUseStatement::class, DeviceUseStatementElements)
  put(DiagnosticReport::class, DiagnosticReportElements)
  put(Distance::class, DistanceElements)
  put(DocumentManifest::class, DocumentManifestElements)
  put(DocumentReference::class, DocumentReferenceElements)
  put(Dosage::class, DosageElements)
  put(Duration::class, DurationElements)
  put(ElementDefinition::class, ElementDefinitionElements)
  put(Encounter::class, EncounterElements)
  put(Endpoint::class, EndpointElements)
  put(EnrollmentRequest::class, EnrollmentRequestElements)
  put(EnrollmentResponse::class, EnrollmentResponseElements)
  put(EpisodeOfCare::class, EpisodeOfCareElements)
  put(EventDefinition::class, EventDefinitionElements)
  put(Evidence::class, EvidenceElements)
  put(EvidenceReport::class, EvidenceReportElements)
  put(EvidenceVariable::class, EvidenceVariableElements)
  put(ExampleScenario::class, ExampleScenarioElements)
  put(ExplanationOfBenefit::class, ExplanationOfBenefitElements)
  put(FamilyMemberHistory::class, FamilyMemberHistoryElements)
  put(Flag::class, FlagElements)
  put(Goal::class, GoalElements)
  put(GraphDefinition::class, GraphDefinitionElements)
  put(Group::class, GroupElements)
  put(GuidanceResponse::class, GuidanceResponseElements)
  put(HealthcareService::class, HealthcareServiceElements)
  put(ImagingStudy::class, ImagingStudyElements)
  put(Immunization::class, ImmunizationElements)
  put(ImmunizationEvaluation::class, ImmunizationEvaluationElements)
  put(ImmunizationRecommendation::class, ImmunizationRecommendationElements)
  put(ImplementationGuide::class, ImplementationGuideElements)
  put(Ingredient::class, IngredientElements)
  put(InsurancePlan::class, InsurancePlanElements)
  put(Invoice::class, InvoiceElements)
  put(Library::class, LibraryElements)
  put(Linkage::class, LinkageElements)
  put(List::class, ListElements)
  put(Location::class, LocationElements)
  put(ManufacturedItemDefinition::class, ManufacturedItemDefinitionElements)
  put(MarketingStatus::class, MarketingStatusElements)
  put(Measure::class, MeasureElements)
  put(MeasureReport::class, MeasureReportElements)
  put(Media::class, MediaElements)
  put(Medication::class, MedicationElements)
  put(MedicationAdministration::class, MedicationAdministrationElements)
  put(MedicationDispense::class, MedicationDispenseElements)
  put(MedicationKnowledge::class, MedicationKnowledgeElements)
  put(MedicationRequest::class, MedicationRequestElements)
  put(MedicationStatement::class, MedicationStatementElements)
  put(MedicinalProductDefinition::class, MedicinalProductDefinitionElements)
  put(MessageDefinition::class, MessageDefinitionElements)
  put(MessageHeader::class, MessageHeaderElements)
  put(MolecularSequence::class, MolecularSequenceElements)
  put(NamingSystem::class, NamingSystemElements)
  put(NutritionOrder::class, NutritionOrderElements)
  put(NutritionProduct::class, NutritionProductElements)
  put(Observation::class, ObservationElements)
  put(ObservationDefinition::class, ObservationDefinitionElements)
  put(OperationDefinition::class, OperationDefinitionElements)
  put(OperationOutcome::class, OperationOutcomeElements)
  put(Organization::class, OrganizationElements)
  put(OrganizationAffiliation::class, OrganizationAffiliationElements)
  put(PackagedProductDefinition::class, PackagedProductDefinitionElements)
  put(Patient::class, PatientElements)
  put(PaymentNotice::class, PaymentNoticeElements)
  put(PaymentReconciliation::class, PaymentReconciliationElements)
  put(Person::class, PersonElements)
  put(PlanDefinition::class, PlanDefinitionElements)
  put(Population::class, PopulationElements)
  put(Practitioner::class, PractitionerElements)
  put(PractitionerRole::class, PractitionerRoleElements)
  put(Procedure::class, ProcedureElements)
  put(ProdCharacteristic::class, ProdCharacteristicElements)
  put(ProductShelfLife::class, ProductShelfLifeElements)
  put(Provenance::class, ProvenanceElements)
  put(Questionnaire::class, QuestionnaireElements)
  put(QuestionnaireResponse::class, QuestionnaireResponseElements)
  put(RegulatedAuthorization::class, RegulatedAuthorizationElements)
  put(RelatedPerson::class, RelatedPersonElements)
  put(RequestGroup::class, RequestGroupElements)
  put(ResearchDefinition::class, ResearchDefinitionElements)
  put(ResearchElementDefinition::class, ResearchElementDefinitionElements)
  put(ResearchStudy::class, ResearchStudyElements)
  put(ResearchSubject::class, ResearchSubjectElements)
  put(RiskAssessment::class, RiskAssessmentElements)
  put(Schedule::class, ScheduleElements)
  put(SearchParameter::class, SearchParameterElements)
  put(ServiceRequest::class, ServiceRequestElements)
  put(Slot::class, SlotElements)
  put(Specimen::class, SpecimenElements)
  put(SpecimenDefinition::class, SpecimenDefinitionElements)
  put(StructureDefinition::class, StructureDefinitionElements)
  put(StructureMap::class, StructureMapElements)
  put(Subscription::class, SubscriptionElements)
  put(SubscriptionStatus::class, SubscriptionStatusElements)
  put(SubscriptionTopic::class, SubscriptionTopicElements)
  put(Substance::class, SubstanceElements)
  put(SubstanceDefinition::class, SubstanceDefinitionElements)
  put(SupplyDelivery::class, SupplyDeliveryElements)
  put(SupplyRequest::class, SupplyRequestElements)
  put(Task::class, TaskElements)
  put(TerminologyCapabilities::class, TerminologyCapabilitiesElements)
  put(TestReport::class, TestReportElements)
  put(TestScript::class, TestScriptElements)
  put(Timing::class, TimingElements)
  put(ValueSet::class, ValueSetElements)
  put(VerificationResult::class, VerificationResultElements)
  put(VisionPrescription::class, VisionPrescriptionElements)
  put(Canonical::class, CanonicalElements)
  put(Code::class, CodeElements)
  put(Id::class, IdElements)
  put(Markdown::class, MarkdownElements)
  put(Oid::class, OidElements)
  put(PositiveInt::class, PositiveIntElements)
  put(UnsignedInt::class, UnsignedIntElements)
  put(Url::class, UrlElements)
  put(Uuid::class, UuidElements)
  put(Address::class, AddressElements)
  put(Annotation::class, AnnotationElements)
  put(Attachment::class, AttachmentElements)
  put(BackboneElement::class, BackboneElementElements)
  put(Binary::class, BinaryElements)
  put(Bundle::class, BundleElements)
  put(CodeableConcept::class, CodeableConceptElements)
  put(CodeableReference::class, CodeableReferenceElements)
  put(Coding::class, CodingElements)
  put(ContactDetail::class, ContactDetailElements)
  put(ContactPoint::class, ContactPointElements)
  put(Contributor::class, ContributorElements)
  put(DataRequirement::class, DataRequirementElements)
  put(DataType::class, DataTypeElements)
  put(DomainResource::class, DomainResourceElements)
  put(Expression::class, ExpressionElements)
  put(Extension::class, ExtensionElements)
  put(HumanName::class, HumanNameElements)
  put(Identifier::class, IdentifierElements)
  put(Meta::class, MetaElements)
  put(Money::class, MoneyElements)
  put(Narrative::class, NarrativeElements)
  put(ParameterDefinition::class, ParameterDefinitionElements)
  put(Parameters::class, ParametersElements)
  put(Period::class, PeriodElements)
  put(Quantity::class, QuantityElements)
  put(Range::class, RangeElements)
  put(Ratio::class, RatioElements)
  put(RatioRange::class, RatioRangeElements)
  put(Reference::class, ReferenceElements)
  put(RelatedArtifact::class, RelatedArtifactElements)
  put(SampledData::class, SampledDataElements)
  put(Signature::class, SignatureElements)
  put(TriggerDefinition::class, TriggerDefinitionElements)
  put(UsageContext::class, UsageContextElements)
  put(Base64Binary::class, Base64BinaryElements)
  put(Boolean::class, BooleanElements)
  put(Date::class, DateElements)
  put(DateTime::class, DateTimeElements)
  put(Decimal::class, DecimalElements)
  put(Instant::class, InstantElements)
  put(Integer::class, IntegerElements)
  put(String::class, StringElements)
  put(Time::class, TimeElements)
  put(Uri::class, UriElements)
  put(Xhtml::class, XhtmlElements)
  put(Element::class, ElementElements)
  put(Resource::class, ResourceElements)
}

/**
 * Returns the elements of the FHIR type of [value], or null if [value] is not an object of a FHIR
 * type in `dev.ohs.fhir.model.r4b`.
 */
public fun typeElementsOf(`value`: Any): TypeElements? = typeElementsByClass[value::class]
