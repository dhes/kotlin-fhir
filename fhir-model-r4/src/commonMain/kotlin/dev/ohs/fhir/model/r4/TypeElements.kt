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

package dev.ohs.fhir.model.r4

import dev.ohs.fhir.model.r4.elements.AccountCoverageElements
import dev.ohs.fhir.model.r4.elements.AccountElements
import dev.ohs.fhir.model.r4.elements.AccountGuarantorElements
import dev.ohs.fhir.model.r4.elements.ActivityDefinitionDynamicValueElements
import dev.ohs.fhir.model.r4.elements.ActivityDefinitionElements
import dev.ohs.fhir.model.r4.elements.ActivityDefinitionParticipantElements
import dev.ohs.fhir.model.r4.elements.AddressElements
import dev.ohs.fhir.model.r4.elements.AdverseEventElements
import dev.ohs.fhir.model.r4.elements.AdverseEventSuspectEntityCausalityElements
import dev.ohs.fhir.model.r4.elements.AdverseEventSuspectEntityElements
import dev.ohs.fhir.model.r4.elements.AgeElements
import dev.ohs.fhir.model.r4.elements.AllergyIntoleranceElements
import dev.ohs.fhir.model.r4.elements.AllergyIntoleranceReactionElements
import dev.ohs.fhir.model.r4.elements.AnnotationElements
import dev.ohs.fhir.model.r4.elements.AppointmentElements
import dev.ohs.fhir.model.r4.elements.AppointmentParticipantElements
import dev.ohs.fhir.model.r4.elements.AppointmentResponseElements
import dev.ohs.fhir.model.r4.elements.AttachmentElements
import dev.ohs.fhir.model.r4.elements.AuditEventAgentElements
import dev.ohs.fhir.model.r4.elements.AuditEventAgentNetworkElements
import dev.ohs.fhir.model.r4.elements.AuditEventElements
import dev.ohs.fhir.model.r4.elements.AuditEventEntityDetailElements
import dev.ohs.fhir.model.r4.elements.AuditEventEntityElements
import dev.ohs.fhir.model.r4.elements.AuditEventSourceElements
import dev.ohs.fhir.model.r4.elements.BackboneElementElements
import dev.ohs.fhir.model.r4.elements.Base64BinaryElements
import dev.ohs.fhir.model.r4.elements.BasicElements
import dev.ohs.fhir.model.r4.elements.BinaryElements
import dev.ohs.fhir.model.r4.elements.BiologicallyDerivedProductCollectionElements
import dev.ohs.fhir.model.r4.elements.BiologicallyDerivedProductElements
import dev.ohs.fhir.model.r4.elements.BiologicallyDerivedProductManipulationElements
import dev.ohs.fhir.model.r4.elements.BiologicallyDerivedProductProcessingElements
import dev.ohs.fhir.model.r4.elements.BiologicallyDerivedProductStorageElements
import dev.ohs.fhir.model.r4.elements.BodyStructureElements
import dev.ohs.fhir.model.r4.elements.BooleanElements
import dev.ohs.fhir.model.r4.elements.BundleElements
import dev.ohs.fhir.model.r4.elements.BundleEntryElements
import dev.ohs.fhir.model.r4.elements.BundleEntryRequestElements
import dev.ohs.fhir.model.r4.elements.BundleEntryResponseElements
import dev.ohs.fhir.model.r4.elements.BundleEntrySearchElements
import dev.ohs.fhir.model.r4.elements.BundleLinkElements
import dev.ohs.fhir.model.r4.elements.CanonicalElements
import dev.ohs.fhir.model.r4.elements.CapabilityStatementDocumentElements
import dev.ohs.fhir.model.r4.elements.CapabilityStatementElements
import dev.ohs.fhir.model.r4.elements.CapabilityStatementImplementationElements
import dev.ohs.fhir.model.r4.elements.CapabilityStatementMessagingElements
import dev.ohs.fhir.model.r4.elements.CapabilityStatementMessagingEndpointElements
import dev.ohs.fhir.model.r4.elements.CapabilityStatementMessagingSupportedMessageElements
import dev.ohs.fhir.model.r4.elements.CapabilityStatementRestElements
import dev.ohs.fhir.model.r4.elements.CapabilityStatementRestInteractionElements
import dev.ohs.fhir.model.r4.elements.CapabilityStatementRestResourceElements
import dev.ohs.fhir.model.r4.elements.CapabilityStatementRestResourceInteractionElements
import dev.ohs.fhir.model.r4.elements.CapabilityStatementRestResourceOperationElements
import dev.ohs.fhir.model.r4.elements.CapabilityStatementRestResourceSearchParamElements
import dev.ohs.fhir.model.r4.elements.CapabilityStatementRestSecurityElements
import dev.ohs.fhir.model.r4.elements.CapabilityStatementSoftwareElements
import dev.ohs.fhir.model.r4.elements.CarePlanActivityDetailElements
import dev.ohs.fhir.model.r4.elements.CarePlanActivityElements
import dev.ohs.fhir.model.r4.elements.CarePlanElements
import dev.ohs.fhir.model.r4.elements.CareTeamElements
import dev.ohs.fhir.model.r4.elements.CareTeamParticipantElements
import dev.ohs.fhir.model.r4.elements.CatalogEntryElements
import dev.ohs.fhir.model.r4.elements.CatalogEntryRelatedEntryElements
import dev.ohs.fhir.model.r4.elements.ChargeItemDefinitionApplicabilityElements
import dev.ohs.fhir.model.r4.elements.ChargeItemDefinitionElements
import dev.ohs.fhir.model.r4.elements.ChargeItemDefinitionPropertyGroupElements
import dev.ohs.fhir.model.r4.elements.ChargeItemDefinitionPropertyGroupPriceComponentElements
import dev.ohs.fhir.model.r4.elements.ChargeItemElements
import dev.ohs.fhir.model.r4.elements.ChargeItemPerformerElements
import dev.ohs.fhir.model.r4.elements.ClaimAccidentElements
import dev.ohs.fhir.model.r4.elements.ClaimCareTeamElements
import dev.ohs.fhir.model.r4.elements.ClaimDiagnosisElements
import dev.ohs.fhir.model.r4.elements.ClaimElements
import dev.ohs.fhir.model.r4.elements.ClaimInsuranceElements
import dev.ohs.fhir.model.r4.elements.ClaimItemDetailElements
import dev.ohs.fhir.model.r4.elements.ClaimItemDetailSubDetailElements
import dev.ohs.fhir.model.r4.elements.ClaimItemElements
import dev.ohs.fhir.model.r4.elements.ClaimPayeeElements
import dev.ohs.fhir.model.r4.elements.ClaimProcedureElements
import dev.ohs.fhir.model.r4.elements.ClaimRelatedElements
import dev.ohs.fhir.model.r4.elements.ClaimResponseAddItemDetailElements
import dev.ohs.fhir.model.r4.elements.ClaimResponseAddItemDetailSubDetailElements
import dev.ohs.fhir.model.r4.elements.ClaimResponseAddItemElements
import dev.ohs.fhir.model.r4.elements.ClaimResponseElements
import dev.ohs.fhir.model.r4.elements.ClaimResponseErrorElements
import dev.ohs.fhir.model.r4.elements.ClaimResponseInsuranceElements
import dev.ohs.fhir.model.r4.elements.ClaimResponseItemAdjudicationElements
import dev.ohs.fhir.model.r4.elements.ClaimResponseItemDetailElements
import dev.ohs.fhir.model.r4.elements.ClaimResponseItemDetailSubDetailElements
import dev.ohs.fhir.model.r4.elements.ClaimResponseItemElements
import dev.ohs.fhir.model.r4.elements.ClaimResponsePaymentElements
import dev.ohs.fhir.model.r4.elements.ClaimResponseProcessNoteElements
import dev.ohs.fhir.model.r4.elements.ClaimResponseTotalElements
import dev.ohs.fhir.model.r4.elements.ClaimSupportingInfoElements
import dev.ohs.fhir.model.r4.elements.ClinicalImpressionElements
import dev.ohs.fhir.model.r4.elements.ClinicalImpressionFindingElements
import dev.ohs.fhir.model.r4.elements.ClinicalImpressionInvestigationElements
import dev.ohs.fhir.model.r4.elements.CodeElements
import dev.ohs.fhir.model.r4.elements.CodeSystemConceptDesignationElements
import dev.ohs.fhir.model.r4.elements.CodeSystemConceptElements
import dev.ohs.fhir.model.r4.elements.CodeSystemConceptPropertyElements
import dev.ohs.fhir.model.r4.elements.CodeSystemElements
import dev.ohs.fhir.model.r4.elements.CodeSystemFilterElements
import dev.ohs.fhir.model.r4.elements.CodeSystemPropertyElements
import dev.ohs.fhir.model.r4.elements.CodeableConceptElements
import dev.ohs.fhir.model.r4.elements.CodingElements
import dev.ohs.fhir.model.r4.elements.CommunicationElements
import dev.ohs.fhir.model.r4.elements.CommunicationPayloadElements
import dev.ohs.fhir.model.r4.elements.CommunicationRequestElements
import dev.ohs.fhir.model.r4.elements.CommunicationRequestPayloadElements
import dev.ohs.fhir.model.r4.elements.CompartmentDefinitionElements
import dev.ohs.fhir.model.r4.elements.CompartmentDefinitionResourceElements
import dev.ohs.fhir.model.r4.elements.CompositionAttesterElements
import dev.ohs.fhir.model.r4.elements.CompositionElements
import dev.ohs.fhir.model.r4.elements.CompositionEventElements
import dev.ohs.fhir.model.r4.elements.CompositionRelatesToElements
import dev.ohs.fhir.model.r4.elements.CompositionSectionElements
import dev.ohs.fhir.model.r4.elements.ConceptMapElements
import dev.ohs.fhir.model.r4.elements.ConceptMapGroupElementElements
import dev.ohs.fhir.model.r4.elements.ConceptMapGroupElementTargetDependsOnElements
import dev.ohs.fhir.model.r4.elements.ConceptMapGroupElementTargetElements
import dev.ohs.fhir.model.r4.elements.ConceptMapGroupElements
import dev.ohs.fhir.model.r4.elements.ConceptMapGroupUnmappedElements
import dev.ohs.fhir.model.r4.elements.ConditionElements
import dev.ohs.fhir.model.r4.elements.ConditionEvidenceElements
import dev.ohs.fhir.model.r4.elements.ConditionStageElements
import dev.ohs.fhir.model.r4.elements.ConsentElements
import dev.ohs.fhir.model.r4.elements.ConsentPolicyElements
import dev.ohs.fhir.model.r4.elements.ConsentProvisionActorElements
import dev.ohs.fhir.model.r4.elements.ConsentProvisionDataElements
import dev.ohs.fhir.model.r4.elements.ConsentProvisionElements
import dev.ohs.fhir.model.r4.elements.ConsentVerificationElements
import dev.ohs.fhir.model.r4.elements.ContactDetailElements
import dev.ohs.fhir.model.r4.elements.ContactPointElements
import dev.ohs.fhir.model.r4.elements.ContractContentDefinitionElements
import dev.ohs.fhir.model.r4.elements.ContractElements
import dev.ohs.fhir.model.r4.elements.ContractFriendlyElements
import dev.ohs.fhir.model.r4.elements.ContractLegalElements
import dev.ohs.fhir.model.r4.elements.ContractRuleElements
import dev.ohs.fhir.model.r4.elements.ContractSignerElements
import dev.ohs.fhir.model.r4.elements.ContractTermActionElements
import dev.ohs.fhir.model.r4.elements.ContractTermActionSubjectElements
import dev.ohs.fhir.model.r4.elements.ContractTermAssetContextElements
import dev.ohs.fhir.model.r4.elements.ContractTermAssetElements
import dev.ohs.fhir.model.r4.elements.ContractTermAssetValuedItemElements
import dev.ohs.fhir.model.r4.elements.ContractTermElements
import dev.ohs.fhir.model.r4.elements.ContractTermOfferAnswerElements
import dev.ohs.fhir.model.r4.elements.ContractTermOfferElements
import dev.ohs.fhir.model.r4.elements.ContractTermOfferPartyElements
import dev.ohs.fhir.model.r4.elements.ContractTermSecurityLabelElements
import dev.ohs.fhir.model.r4.elements.ContributorElements
import dev.ohs.fhir.model.r4.elements.CountElements
import dev.ohs.fhir.model.r4.elements.CoverageClassElements
import dev.ohs.fhir.model.r4.elements.CoverageCostToBeneficiaryElements
import dev.ohs.fhir.model.r4.elements.CoverageCostToBeneficiaryExceptionElements
import dev.ohs.fhir.model.r4.elements.CoverageElements
import dev.ohs.fhir.model.r4.elements.CoverageEligibilityRequestElements
import dev.ohs.fhir.model.r4.elements.CoverageEligibilityRequestInsuranceElements
import dev.ohs.fhir.model.r4.elements.CoverageEligibilityRequestItemDiagnosisElements
import dev.ohs.fhir.model.r4.elements.CoverageEligibilityRequestItemElements
import dev.ohs.fhir.model.r4.elements.CoverageEligibilityRequestSupportingInfoElements
import dev.ohs.fhir.model.r4.elements.CoverageEligibilityResponseElements
import dev.ohs.fhir.model.r4.elements.CoverageEligibilityResponseErrorElements
import dev.ohs.fhir.model.r4.elements.CoverageEligibilityResponseInsuranceElements
import dev.ohs.fhir.model.r4.elements.CoverageEligibilityResponseInsuranceItemBenefitElements
import dev.ohs.fhir.model.r4.elements.CoverageEligibilityResponseInsuranceItemElements
import dev.ohs.fhir.model.r4.elements.DataRequirementCodeFilterElements
import dev.ohs.fhir.model.r4.elements.DataRequirementDateFilterElements
import dev.ohs.fhir.model.r4.elements.DataRequirementElements
import dev.ohs.fhir.model.r4.elements.DataRequirementSortElements
import dev.ohs.fhir.model.r4.elements.DateElements
import dev.ohs.fhir.model.r4.elements.DateTimeElements
import dev.ohs.fhir.model.r4.elements.DecimalElements
import dev.ohs.fhir.model.r4.elements.DetectedIssueElements
import dev.ohs.fhir.model.r4.elements.DetectedIssueEvidenceElements
import dev.ohs.fhir.model.r4.elements.DetectedIssueMitigationElements
import dev.ohs.fhir.model.r4.elements.DeviceDefinitionCapabilityElements
import dev.ohs.fhir.model.r4.elements.DeviceDefinitionDeviceNameElements
import dev.ohs.fhir.model.r4.elements.DeviceDefinitionElements
import dev.ohs.fhir.model.r4.elements.DeviceDefinitionMaterialElements
import dev.ohs.fhir.model.r4.elements.DeviceDefinitionPropertyElements
import dev.ohs.fhir.model.r4.elements.DeviceDefinitionSpecializationElements
import dev.ohs.fhir.model.r4.elements.DeviceDefinitionUdiDeviceIdentifierElements
import dev.ohs.fhir.model.r4.elements.DeviceDeviceNameElements
import dev.ohs.fhir.model.r4.elements.DeviceElements
import dev.ohs.fhir.model.r4.elements.DeviceMetricCalibrationElements
import dev.ohs.fhir.model.r4.elements.DeviceMetricElements
import dev.ohs.fhir.model.r4.elements.DevicePropertyElements
import dev.ohs.fhir.model.r4.elements.DeviceRequestElements
import dev.ohs.fhir.model.r4.elements.DeviceRequestParameterElements
import dev.ohs.fhir.model.r4.elements.DeviceSpecializationElements
import dev.ohs.fhir.model.r4.elements.DeviceUdiCarrierElements
import dev.ohs.fhir.model.r4.elements.DeviceUseStatementElements
import dev.ohs.fhir.model.r4.elements.DeviceVersionElements
import dev.ohs.fhir.model.r4.elements.DiagnosticReportElements
import dev.ohs.fhir.model.r4.elements.DiagnosticReportMediaElements
import dev.ohs.fhir.model.r4.elements.DistanceElements
import dev.ohs.fhir.model.r4.elements.DocumentManifestElements
import dev.ohs.fhir.model.r4.elements.DocumentManifestRelatedElements
import dev.ohs.fhir.model.r4.elements.DocumentReferenceContentElements
import dev.ohs.fhir.model.r4.elements.DocumentReferenceContextElements
import dev.ohs.fhir.model.r4.elements.DocumentReferenceElements
import dev.ohs.fhir.model.r4.elements.DocumentReferenceRelatesToElements
import dev.ohs.fhir.model.r4.elements.DomainResourceElements
import dev.ohs.fhir.model.r4.elements.DosageDoseAndRateElements
import dev.ohs.fhir.model.r4.elements.DosageElements
import dev.ohs.fhir.model.r4.elements.DurationElements
import dev.ohs.fhir.model.r4.elements.EffectEvidenceSynthesisCertaintyCertaintySubcomponentElements
import dev.ohs.fhir.model.r4.elements.EffectEvidenceSynthesisCertaintyElements
import dev.ohs.fhir.model.r4.elements.EffectEvidenceSynthesisEffectEstimateElements
import dev.ohs.fhir.model.r4.elements.EffectEvidenceSynthesisEffectEstimatePrecisionEstimateElements
import dev.ohs.fhir.model.r4.elements.EffectEvidenceSynthesisElements
import dev.ohs.fhir.model.r4.elements.EffectEvidenceSynthesisResultsByExposureElements
import dev.ohs.fhir.model.r4.elements.EffectEvidenceSynthesisSampleSizeElements
import dev.ohs.fhir.model.r4.elements.ElementDefinitionBaseElements
import dev.ohs.fhir.model.r4.elements.ElementDefinitionBindingElements
import dev.ohs.fhir.model.r4.elements.ElementDefinitionConstraintElements
import dev.ohs.fhir.model.r4.elements.ElementDefinitionElements
import dev.ohs.fhir.model.r4.elements.ElementDefinitionExampleElements
import dev.ohs.fhir.model.r4.elements.ElementDefinitionMappingElements
import dev.ohs.fhir.model.r4.elements.ElementDefinitionSlicingDiscriminatorElements
import dev.ohs.fhir.model.r4.elements.ElementDefinitionSlicingElements
import dev.ohs.fhir.model.r4.elements.ElementDefinitionTypeElements
import dev.ohs.fhir.model.r4.elements.ElementElements
import dev.ohs.fhir.model.r4.elements.EncounterClassHistoryElements
import dev.ohs.fhir.model.r4.elements.EncounterDiagnosisElements
import dev.ohs.fhir.model.r4.elements.EncounterElements
import dev.ohs.fhir.model.r4.elements.EncounterHospitalizationElements
import dev.ohs.fhir.model.r4.elements.EncounterLocationElements
import dev.ohs.fhir.model.r4.elements.EncounterParticipantElements
import dev.ohs.fhir.model.r4.elements.EncounterStatusHistoryElements
import dev.ohs.fhir.model.r4.elements.EndpointElements
import dev.ohs.fhir.model.r4.elements.EnrollmentRequestElements
import dev.ohs.fhir.model.r4.elements.EnrollmentResponseElements
import dev.ohs.fhir.model.r4.elements.EpisodeOfCareDiagnosisElements
import dev.ohs.fhir.model.r4.elements.EpisodeOfCareElements
import dev.ohs.fhir.model.r4.elements.EpisodeOfCareStatusHistoryElements
import dev.ohs.fhir.model.r4.elements.EventDefinitionElements
import dev.ohs.fhir.model.r4.elements.EvidenceElements
import dev.ohs.fhir.model.r4.elements.EvidenceVariableCharacteristicElements
import dev.ohs.fhir.model.r4.elements.EvidenceVariableElements
import dev.ohs.fhir.model.r4.elements.ExampleScenarioActorElements
import dev.ohs.fhir.model.r4.elements.ExampleScenarioElements
import dev.ohs.fhir.model.r4.elements.ExampleScenarioInstanceContainedInstanceElements
import dev.ohs.fhir.model.r4.elements.ExampleScenarioInstanceElements
import dev.ohs.fhir.model.r4.elements.ExampleScenarioInstanceVersionElements
import dev.ohs.fhir.model.r4.elements.ExampleScenarioProcessElements
import dev.ohs.fhir.model.r4.elements.ExampleScenarioProcessStepAlternativeElements
import dev.ohs.fhir.model.r4.elements.ExampleScenarioProcessStepElements
import dev.ohs.fhir.model.r4.elements.ExampleScenarioProcessStepOperationElements
import dev.ohs.fhir.model.r4.elements.ExplanationOfBenefitAccidentElements
import dev.ohs.fhir.model.r4.elements.ExplanationOfBenefitAddItemDetailElements
import dev.ohs.fhir.model.r4.elements.ExplanationOfBenefitAddItemDetailSubDetailElements
import dev.ohs.fhir.model.r4.elements.ExplanationOfBenefitAddItemElements
import dev.ohs.fhir.model.r4.elements.ExplanationOfBenefitBenefitBalanceElements
import dev.ohs.fhir.model.r4.elements.ExplanationOfBenefitBenefitBalanceFinancialElements
import dev.ohs.fhir.model.r4.elements.ExplanationOfBenefitCareTeamElements
import dev.ohs.fhir.model.r4.elements.ExplanationOfBenefitDiagnosisElements
import dev.ohs.fhir.model.r4.elements.ExplanationOfBenefitElements
import dev.ohs.fhir.model.r4.elements.ExplanationOfBenefitInsuranceElements
import dev.ohs.fhir.model.r4.elements.ExplanationOfBenefitItemAdjudicationElements
import dev.ohs.fhir.model.r4.elements.ExplanationOfBenefitItemDetailElements
import dev.ohs.fhir.model.r4.elements.ExplanationOfBenefitItemDetailSubDetailElements
import dev.ohs.fhir.model.r4.elements.ExplanationOfBenefitItemElements
import dev.ohs.fhir.model.r4.elements.ExplanationOfBenefitPayeeElements
import dev.ohs.fhir.model.r4.elements.ExplanationOfBenefitPaymentElements
import dev.ohs.fhir.model.r4.elements.ExplanationOfBenefitProcedureElements
import dev.ohs.fhir.model.r4.elements.ExplanationOfBenefitProcessNoteElements
import dev.ohs.fhir.model.r4.elements.ExplanationOfBenefitRelatedElements
import dev.ohs.fhir.model.r4.elements.ExplanationOfBenefitSupportingInfoElements
import dev.ohs.fhir.model.r4.elements.ExplanationOfBenefitTotalElements
import dev.ohs.fhir.model.r4.elements.ExpressionElements
import dev.ohs.fhir.model.r4.elements.ExtensionElements
import dev.ohs.fhir.model.r4.elements.FamilyMemberHistoryConditionElements
import dev.ohs.fhir.model.r4.elements.FamilyMemberHistoryElements
import dev.ohs.fhir.model.r4.elements.FlagElements
import dev.ohs.fhir.model.r4.elements.GoalElements
import dev.ohs.fhir.model.r4.elements.GoalTargetElements
import dev.ohs.fhir.model.r4.elements.GraphDefinitionElements
import dev.ohs.fhir.model.r4.elements.GraphDefinitionLinkElements
import dev.ohs.fhir.model.r4.elements.GraphDefinitionLinkTargetCompartmentElements
import dev.ohs.fhir.model.r4.elements.GraphDefinitionLinkTargetElements
import dev.ohs.fhir.model.r4.elements.GroupCharacteristicElements
import dev.ohs.fhir.model.r4.elements.GroupElements
import dev.ohs.fhir.model.r4.elements.GroupMemberElements
import dev.ohs.fhir.model.r4.elements.GuidanceResponseElements
import dev.ohs.fhir.model.r4.elements.HealthcareServiceAvailableTimeElements
import dev.ohs.fhir.model.r4.elements.HealthcareServiceElements
import dev.ohs.fhir.model.r4.elements.HealthcareServiceEligibilityElements
import dev.ohs.fhir.model.r4.elements.HealthcareServiceNotAvailableElements
import dev.ohs.fhir.model.r4.elements.HumanNameElements
import dev.ohs.fhir.model.r4.elements.IdElements
import dev.ohs.fhir.model.r4.elements.IdentifierElements
import dev.ohs.fhir.model.r4.elements.ImagingStudyElements
import dev.ohs.fhir.model.r4.elements.ImagingStudySeriesElements
import dev.ohs.fhir.model.r4.elements.ImagingStudySeriesInstanceElements
import dev.ohs.fhir.model.r4.elements.ImagingStudySeriesPerformerElements
import dev.ohs.fhir.model.r4.elements.ImmunizationEducationElements
import dev.ohs.fhir.model.r4.elements.ImmunizationElements
import dev.ohs.fhir.model.r4.elements.ImmunizationEvaluationElements
import dev.ohs.fhir.model.r4.elements.ImmunizationPerformerElements
import dev.ohs.fhir.model.r4.elements.ImmunizationProtocolAppliedElements
import dev.ohs.fhir.model.r4.elements.ImmunizationReactionElements
import dev.ohs.fhir.model.r4.elements.ImmunizationRecommendationElements
import dev.ohs.fhir.model.r4.elements.ImmunizationRecommendationRecommendationDateCriterionElements
import dev.ohs.fhir.model.r4.elements.ImmunizationRecommendationRecommendationElements
import dev.ohs.fhir.model.r4.elements.ImplementationGuideDefinitionElements
import dev.ohs.fhir.model.r4.elements.ImplementationGuideDefinitionGroupingElements
import dev.ohs.fhir.model.r4.elements.ImplementationGuideDefinitionPageElements
import dev.ohs.fhir.model.r4.elements.ImplementationGuideDefinitionParameterElements
import dev.ohs.fhir.model.r4.elements.ImplementationGuideDefinitionResourceElements
import dev.ohs.fhir.model.r4.elements.ImplementationGuideDefinitionTemplateElements
import dev.ohs.fhir.model.r4.elements.ImplementationGuideDependsOnElements
import dev.ohs.fhir.model.r4.elements.ImplementationGuideElements
import dev.ohs.fhir.model.r4.elements.ImplementationGuideGlobalElements
import dev.ohs.fhir.model.r4.elements.ImplementationGuideManifestElements
import dev.ohs.fhir.model.r4.elements.ImplementationGuideManifestPageElements
import dev.ohs.fhir.model.r4.elements.ImplementationGuideManifestResourceElements
import dev.ohs.fhir.model.r4.elements.InstantElements
import dev.ohs.fhir.model.r4.elements.InsurancePlanContactElements
import dev.ohs.fhir.model.r4.elements.InsurancePlanCoverageBenefitElements
import dev.ohs.fhir.model.r4.elements.InsurancePlanCoverageBenefitLimitElements
import dev.ohs.fhir.model.r4.elements.InsurancePlanCoverageElements
import dev.ohs.fhir.model.r4.elements.InsurancePlanElements
import dev.ohs.fhir.model.r4.elements.InsurancePlanPlanElements
import dev.ohs.fhir.model.r4.elements.InsurancePlanPlanGeneralCostElements
import dev.ohs.fhir.model.r4.elements.InsurancePlanPlanSpecificCostBenefitCostElements
import dev.ohs.fhir.model.r4.elements.InsurancePlanPlanSpecificCostBenefitElements
import dev.ohs.fhir.model.r4.elements.InsurancePlanPlanSpecificCostElements
import dev.ohs.fhir.model.r4.elements.IntegerElements
import dev.ohs.fhir.model.r4.elements.InvoiceElements
import dev.ohs.fhir.model.r4.elements.InvoiceLineItemElements
import dev.ohs.fhir.model.r4.elements.InvoiceLineItemPriceComponentElements
import dev.ohs.fhir.model.r4.elements.InvoiceParticipantElements
import dev.ohs.fhir.model.r4.elements.LibraryElements
import dev.ohs.fhir.model.r4.elements.LinkageElements
import dev.ohs.fhir.model.r4.elements.LinkageItemElements
import dev.ohs.fhir.model.r4.elements.ListElements
import dev.ohs.fhir.model.r4.elements.ListEntryElements
import dev.ohs.fhir.model.r4.elements.LocationElements
import dev.ohs.fhir.model.r4.elements.LocationHoursOfOperationElements
import dev.ohs.fhir.model.r4.elements.LocationPositionElements
import dev.ohs.fhir.model.r4.elements.MarkdownElements
import dev.ohs.fhir.model.r4.elements.MarketingStatusElements
import dev.ohs.fhir.model.r4.elements.MeasureElements
import dev.ohs.fhir.model.r4.elements.MeasureGroupElements
import dev.ohs.fhir.model.r4.elements.MeasureGroupPopulationElements
import dev.ohs.fhir.model.r4.elements.MeasureGroupStratifierComponentElements
import dev.ohs.fhir.model.r4.elements.MeasureGroupStratifierElements
import dev.ohs.fhir.model.r4.elements.MeasureReportElements
import dev.ohs.fhir.model.r4.elements.MeasureReportGroupElements
import dev.ohs.fhir.model.r4.elements.MeasureReportGroupPopulationElements
import dev.ohs.fhir.model.r4.elements.MeasureReportGroupStratifierElements
import dev.ohs.fhir.model.r4.elements.MeasureReportGroupStratifierStratumComponentElements
import dev.ohs.fhir.model.r4.elements.MeasureReportGroupStratifierStratumElements
import dev.ohs.fhir.model.r4.elements.MeasureReportGroupStratifierStratumPopulationElements
import dev.ohs.fhir.model.r4.elements.MeasureSupplementalDataElements
import dev.ohs.fhir.model.r4.elements.MediaElements
import dev.ohs.fhir.model.r4.elements.MedicationAdministrationDosageElements
import dev.ohs.fhir.model.r4.elements.MedicationAdministrationElements
import dev.ohs.fhir.model.r4.elements.MedicationAdministrationPerformerElements
import dev.ohs.fhir.model.r4.elements.MedicationBatchElements
import dev.ohs.fhir.model.r4.elements.MedicationDispenseElements
import dev.ohs.fhir.model.r4.elements.MedicationDispensePerformerElements
import dev.ohs.fhir.model.r4.elements.MedicationDispenseSubstitutionElements
import dev.ohs.fhir.model.r4.elements.MedicationElements
import dev.ohs.fhir.model.r4.elements.MedicationIngredientElements
import dev.ohs.fhir.model.r4.elements.MedicationKnowledgeAdministrationGuidelinesDosageElements
import dev.ohs.fhir.model.r4.elements.MedicationKnowledgeAdministrationGuidelinesElements
import dev.ohs.fhir.model.r4.elements.MedicationKnowledgeAdministrationGuidelinesPatientCharacteristicsElements
import dev.ohs.fhir.model.r4.elements.MedicationKnowledgeCostElements
import dev.ohs.fhir.model.r4.elements.MedicationKnowledgeDrugCharacteristicElements
import dev.ohs.fhir.model.r4.elements.MedicationKnowledgeElements
import dev.ohs.fhir.model.r4.elements.MedicationKnowledgeIngredientElements
import dev.ohs.fhir.model.r4.elements.MedicationKnowledgeKineticsElements
import dev.ohs.fhir.model.r4.elements.MedicationKnowledgeMedicineClassificationElements
import dev.ohs.fhir.model.r4.elements.MedicationKnowledgeMonitoringProgramElements
import dev.ohs.fhir.model.r4.elements.MedicationKnowledgeMonographElements
import dev.ohs.fhir.model.r4.elements.MedicationKnowledgePackagingElements
import dev.ohs.fhir.model.r4.elements.MedicationKnowledgeRegulatoryElements
import dev.ohs.fhir.model.r4.elements.MedicationKnowledgeRegulatoryMaxDispenseElements
import dev.ohs.fhir.model.r4.elements.MedicationKnowledgeRegulatoryScheduleElements
import dev.ohs.fhir.model.r4.elements.MedicationKnowledgeRegulatorySubstitutionElements
import dev.ohs.fhir.model.r4.elements.MedicationKnowledgeRelatedMedicationKnowledgeElements
import dev.ohs.fhir.model.r4.elements.MedicationRequestDispenseRequestElements
import dev.ohs.fhir.model.r4.elements.MedicationRequestDispenseRequestInitialFillElements
import dev.ohs.fhir.model.r4.elements.MedicationRequestElements
import dev.ohs.fhir.model.r4.elements.MedicationRequestSubstitutionElements
import dev.ohs.fhir.model.r4.elements.MedicationStatementElements
import dev.ohs.fhir.model.r4.elements.MedicinalProductAuthorizationElements
import dev.ohs.fhir.model.r4.elements.MedicinalProductAuthorizationJurisdictionalAuthorizationElements
import dev.ohs.fhir.model.r4.elements.MedicinalProductAuthorizationProcedureElements
import dev.ohs.fhir.model.r4.elements.MedicinalProductContraindicationElements
import dev.ohs.fhir.model.r4.elements.MedicinalProductContraindicationOtherTherapyElements
import dev.ohs.fhir.model.r4.elements.MedicinalProductElements
import dev.ohs.fhir.model.r4.elements.MedicinalProductIndicationElements
import dev.ohs.fhir.model.r4.elements.MedicinalProductIndicationOtherTherapyElements
import dev.ohs.fhir.model.r4.elements.MedicinalProductIngredientElements
import dev.ohs.fhir.model.r4.elements.MedicinalProductIngredientSpecifiedSubstanceElements
import dev.ohs.fhir.model.r4.elements.MedicinalProductIngredientSpecifiedSubstanceStrengthElements
import dev.ohs.fhir.model.r4.elements.MedicinalProductIngredientSpecifiedSubstanceStrengthReferenceStrengthElements
import dev.ohs.fhir.model.r4.elements.MedicinalProductIngredientSubstanceElements
import dev.ohs.fhir.model.r4.elements.MedicinalProductInteractionElements
import dev.ohs.fhir.model.r4.elements.MedicinalProductInteractionInteractantElements
import dev.ohs.fhir.model.r4.elements.MedicinalProductManufacturedElements
import dev.ohs.fhir.model.r4.elements.MedicinalProductManufacturingBusinessOperationElements
import dev.ohs.fhir.model.r4.elements.MedicinalProductNameCountryLanguageElements
import dev.ohs.fhir.model.r4.elements.MedicinalProductNameElements
import dev.ohs.fhir.model.r4.elements.MedicinalProductNameNamePartElements
import dev.ohs.fhir.model.r4.elements.MedicinalProductPackagedBatchIdentifierElements
import dev.ohs.fhir.model.r4.elements.MedicinalProductPackagedElements
import dev.ohs.fhir.model.r4.elements.MedicinalProductPackagedPackageItemElements
import dev.ohs.fhir.model.r4.elements.MedicinalProductPharmaceuticalCharacteristicsElements
import dev.ohs.fhir.model.r4.elements.MedicinalProductPharmaceuticalElements
import dev.ohs.fhir.model.r4.elements.MedicinalProductPharmaceuticalRouteOfAdministrationElements
import dev.ohs.fhir.model.r4.elements.MedicinalProductPharmaceuticalRouteOfAdministrationTargetSpeciesElements
import dev.ohs.fhir.model.r4.elements.MedicinalProductPharmaceuticalRouteOfAdministrationTargetSpeciesWithdrawalPeriodElements
import dev.ohs.fhir.model.r4.elements.MedicinalProductSpecialDesignationElements
import dev.ohs.fhir.model.r4.elements.MedicinalProductUndesirableEffectElements
import dev.ohs.fhir.model.r4.elements.MessageDefinitionAllowedResponseElements
import dev.ohs.fhir.model.r4.elements.MessageDefinitionElements
import dev.ohs.fhir.model.r4.elements.MessageDefinitionFocusElements
import dev.ohs.fhir.model.r4.elements.MessageHeaderDestinationElements
import dev.ohs.fhir.model.r4.elements.MessageHeaderElements
import dev.ohs.fhir.model.r4.elements.MessageHeaderResponseElements
import dev.ohs.fhir.model.r4.elements.MessageHeaderSourceElements
import dev.ohs.fhir.model.r4.elements.MetaElements
import dev.ohs.fhir.model.r4.elements.MolecularSequenceElements
import dev.ohs.fhir.model.r4.elements.MolecularSequenceQualityElements
import dev.ohs.fhir.model.r4.elements.MolecularSequenceQualityRocElements
import dev.ohs.fhir.model.r4.elements.MolecularSequenceReferenceSeqElements
import dev.ohs.fhir.model.r4.elements.MolecularSequenceRepositoryElements
import dev.ohs.fhir.model.r4.elements.MolecularSequenceStructureVariantElements
import dev.ohs.fhir.model.r4.elements.MolecularSequenceStructureVariantInnerElements
import dev.ohs.fhir.model.r4.elements.MolecularSequenceStructureVariantOuterElements
import dev.ohs.fhir.model.r4.elements.MolecularSequenceVariantElements
import dev.ohs.fhir.model.r4.elements.MoneyElements
import dev.ohs.fhir.model.r4.elements.NamingSystemElements
import dev.ohs.fhir.model.r4.elements.NamingSystemUniqueIdElements
import dev.ohs.fhir.model.r4.elements.NarrativeElements
import dev.ohs.fhir.model.r4.elements.NutritionOrderElements
import dev.ohs.fhir.model.r4.elements.NutritionOrderEnteralFormulaAdministrationElements
import dev.ohs.fhir.model.r4.elements.NutritionOrderEnteralFormulaElements
import dev.ohs.fhir.model.r4.elements.NutritionOrderOralDietElements
import dev.ohs.fhir.model.r4.elements.NutritionOrderOralDietNutrientElements
import dev.ohs.fhir.model.r4.elements.NutritionOrderOralDietTextureElements
import dev.ohs.fhir.model.r4.elements.NutritionOrderSupplementElements
import dev.ohs.fhir.model.r4.elements.ObservationComponentElements
import dev.ohs.fhir.model.r4.elements.ObservationDefinitionElements
import dev.ohs.fhir.model.r4.elements.ObservationDefinitionQualifiedIntervalElements
import dev.ohs.fhir.model.r4.elements.ObservationDefinitionQuantitativeDetailsElements
import dev.ohs.fhir.model.r4.elements.ObservationElements
import dev.ohs.fhir.model.r4.elements.ObservationReferenceRangeElements
import dev.ohs.fhir.model.r4.elements.OidElements
import dev.ohs.fhir.model.r4.elements.OperationDefinitionElements
import dev.ohs.fhir.model.r4.elements.OperationDefinitionOverloadElements
import dev.ohs.fhir.model.r4.elements.OperationDefinitionParameterBindingElements
import dev.ohs.fhir.model.r4.elements.OperationDefinitionParameterElements
import dev.ohs.fhir.model.r4.elements.OperationDefinitionParameterReferencedFromElements
import dev.ohs.fhir.model.r4.elements.OperationOutcomeElements
import dev.ohs.fhir.model.r4.elements.OperationOutcomeIssueElements
import dev.ohs.fhir.model.r4.elements.OrganizationAffiliationElements
import dev.ohs.fhir.model.r4.elements.OrganizationContactElements
import dev.ohs.fhir.model.r4.elements.OrganizationElements
import dev.ohs.fhir.model.r4.elements.ParameterDefinitionElements
import dev.ohs.fhir.model.r4.elements.ParametersElements
import dev.ohs.fhir.model.r4.elements.ParametersParameterElements
import dev.ohs.fhir.model.r4.elements.PatientCommunicationElements
import dev.ohs.fhir.model.r4.elements.PatientContactElements
import dev.ohs.fhir.model.r4.elements.PatientElements
import dev.ohs.fhir.model.r4.elements.PatientLinkElements
import dev.ohs.fhir.model.r4.elements.PaymentNoticeElements
import dev.ohs.fhir.model.r4.elements.PaymentReconciliationDetailElements
import dev.ohs.fhir.model.r4.elements.PaymentReconciliationElements
import dev.ohs.fhir.model.r4.elements.PaymentReconciliationProcessNoteElements
import dev.ohs.fhir.model.r4.elements.PeriodElements
import dev.ohs.fhir.model.r4.elements.PersonElements
import dev.ohs.fhir.model.r4.elements.PersonLinkElements
import dev.ohs.fhir.model.r4.elements.PlanDefinitionActionConditionElements
import dev.ohs.fhir.model.r4.elements.PlanDefinitionActionDynamicValueElements
import dev.ohs.fhir.model.r4.elements.PlanDefinitionActionElements
import dev.ohs.fhir.model.r4.elements.PlanDefinitionActionParticipantElements
import dev.ohs.fhir.model.r4.elements.PlanDefinitionActionRelatedActionElements
import dev.ohs.fhir.model.r4.elements.PlanDefinitionElements
import dev.ohs.fhir.model.r4.elements.PlanDefinitionGoalElements
import dev.ohs.fhir.model.r4.elements.PlanDefinitionGoalTargetElements
import dev.ohs.fhir.model.r4.elements.PopulationElements
import dev.ohs.fhir.model.r4.elements.PositiveIntElements
import dev.ohs.fhir.model.r4.elements.PractitionerElements
import dev.ohs.fhir.model.r4.elements.PractitionerQualificationElements
import dev.ohs.fhir.model.r4.elements.PractitionerRoleAvailableTimeElements
import dev.ohs.fhir.model.r4.elements.PractitionerRoleElements
import dev.ohs.fhir.model.r4.elements.PractitionerRoleNotAvailableElements
import dev.ohs.fhir.model.r4.elements.ProcedureElements
import dev.ohs.fhir.model.r4.elements.ProcedureFocalDeviceElements
import dev.ohs.fhir.model.r4.elements.ProcedurePerformerElements
import dev.ohs.fhir.model.r4.elements.ProdCharacteristicElements
import dev.ohs.fhir.model.r4.elements.ProductShelfLifeElements
import dev.ohs.fhir.model.r4.elements.ProvenanceAgentElements
import dev.ohs.fhir.model.r4.elements.ProvenanceElements
import dev.ohs.fhir.model.r4.elements.ProvenanceEntityElements
import dev.ohs.fhir.model.r4.elements.QuantityElements
import dev.ohs.fhir.model.r4.elements.QuestionnaireElements
import dev.ohs.fhir.model.r4.elements.QuestionnaireItemAnswerOptionElements
import dev.ohs.fhir.model.r4.elements.QuestionnaireItemElements
import dev.ohs.fhir.model.r4.elements.QuestionnaireItemEnableWhenElements
import dev.ohs.fhir.model.r4.elements.QuestionnaireItemInitialElements
import dev.ohs.fhir.model.r4.elements.QuestionnaireResponseElements
import dev.ohs.fhir.model.r4.elements.QuestionnaireResponseItemAnswerElements
import dev.ohs.fhir.model.r4.elements.QuestionnaireResponseItemElements
import dev.ohs.fhir.model.r4.elements.RangeElements
import dev.ohs.fhir.model.r4.elements.RatioElements
import dev.ohs.fhir.model.r4.elements.ReferenceElements
import dev.ohs.fhir.model.r4.elements.RelatedArtifactElements
import dev.ohs.fhir.model.r4.elements.RelatedPersonCommunicationElements
import dev.ohs.fhir.model.r4.elements.RelatedPersonElements
import dev.ohs.fhir.model.r4.elements.RequestGroupActionConditionElements
import dev.ohs.fhir.model.r4.elements.RequestGroupActionElements
import dev.ohs.fhir.model.r4.elements.RequestGroupActionRelatedActionElements
import dev.ohs.fhir.model.r4.elements.RequestGroupElements
import dev.ohs.fhir.model.r4.elements.ResearchDefinitionElements
import dev.ohs.fhir.model.r4.elements.ResearchElementDefinitionCharacteristicElements
import dev.ohs.fhir.model.r4.elements.ResearchElementDefinitionElements
import dev.ohs.fhir.model.r4.elements.ResearchStudyArmElements
import dev.ohs.fhir.model.r4.elements.ResearchStudyElements
import dev.ohs.fhir.model.r4.elements.ResearchStudyObjectiveElements
import dev.ohs.fhir.model.r4.elements.ResearchSubjectElements
import dev.ohs.fhir.model.r4.elements.ResourceElements
import dev.ohs.fhir.model.r4.elements.RiskAssessmentElements
import dev.ohs.fhir.model.r4.elements.RiskAssessmentPredictionElements
import dev.ohs.fhir.model.r4.elements.RiskEvidenceSynthesisCertaintyCertaintySubcomponentElements
import dev.ohs.fhir.model.r4.elements.RiskEvidenceSynthesisCertaintyElements
import dev.ohs.fhir.model.r4.elements.RiskEvidenceSynthesisElements
import dev.ohs.fhir.model.r4.elements.RiskEvidenceSynthesisRiskEstimateElements
import dev.ohs.fhir.model.r4.elements.RiskEvidenceSynthesisRiskEstimatePrecisionEstimateElements
import dev.ohs.fhir.model.r4.elements.RiskEvidenceSynthesisSampleSizeElements
import dev.ohs.fhir.model.r4.elements.SampledDataElements
import dev.ohs.fhir.model.r4.elements.ScheduleElements
import dev.ohs.fhir.model.r4.elements.SearchParameterComponentElements
import dev.ohs.fhir.model.r4.elements.SearchParameterElements
import dev.ohs.fhir.model.r4.elements.ServiceRequestElements
import dev.ohs.fhir.model.r4.elements.SignatureElements
import dev.ohs.fhir.model.r4.elements.SlotElements
import dev.ohs.fhir.model.r4.elements.SpecimenCollectionElements
import dev.ohs.fhir.model.r4.elements.SpecimenContainerElements
import dev.ohs.fhir.model.r4.elements.SpecimenDefinitionElements
import dev.ohs.fhir.model.r4.elements.SpecimenDefinitionTypeTestedContainerAdditiveElements
import dev.ohs.fhir.model.r4.elements.SpecimenDefinitionTypeTestedContainerElements
import dev.ohs.fhir.model.r4.elements.SpecimenDefinitionTypeTestedElements
import dev.ohs.fhir.model.r4.elements.SpecimenDefinitionTypeTestedHandlingElements
import dev.ohs.fhir.model.r4.elements.SpecimenElements
import dev.ohs.fhir.model.r4.elements.SpecimenProcessingElements
import dev.ohs.fhir.model.r4.elements.StringElements
import dev.ohs.fhir.model.r4.elements.StructureDefinitionContextElements
import dev.ohs.fhir.model.r4.elements.StructureDefinitionDifferentialElements
import dev.ohs.fhir.model.r4.elements.StructureDefinitionElements
import dev.ohs.fhir.model.r4.elements.StructureDefinitionMappingElements
import dev.ohs.fhir.model.r4.elements.StructureDefinitionSnapshotElements
import dev.ohs.fhir.model.r4.elements.StructureMapElements
import dev.ohs.fhir.model.r4.elements.StructureMapGroupElements
import dev.ohs.fhir.model.r4.elements.StructureMapGroupInputElements
import dev.ohs.fhir.model.r4.elements.StructureMapGroupRuleDependentElements
import dev.ohs.fhir.model.r4.elements.StructureMapGroupRuleElements
import dev.ohs.fhir.model.r4.elements.StructureMapGroupRuleSourceElements
import dev.ohs.fhir.model.r4.elements.StructureMapGroupRuleTargetElements
import dev.ohs.fhir.model.r4.elements.StructureMapGroupRuleTargetParameterElements
import dev.ohs.fhir.model.r4.elements.StructureMapStructureElements
import dev.ohs.fhir.model.r4.elements.SubscriptionChannelElements
import dev.ohs.fhir.model.r4.elements.SubscriptionElements
import dev.ohs.fhir.model.r4.elements.SubstanceAmountElements
import dev.ohs.fhir.model.r4.elements.SubstanceAmountReferenceRangeElements
import dev.ohs.fhir.model.r4.elements.SubstanceElements
import dev.ohs.fhir.model.r4.elements.SubstanceIngredientElements
import dev.ohs.fhir.model.r4.elements.SubstanceInstanceElements
import dev.ohs.fhir.model.r4.elements.SubstanceNucleicAcidElements
import dev.ohs.fhir.model.r4.elements.SubstanceNucleicAcidSubunitElements
import dev.ohs.fhir.model.r4.elements.SubstanceNucleicAcidSubunitLinkageElements
import dev.ohs.fhir.model.r4.elements.SubstanceNucleicAcidSubunitSugarElements
import dev.ohs.fhir.model.r4.elements.SubstancePolymerElements
import dev.ohs.fhir.model.r4.elements.SubstancePolymerMonomerSetElements
import dev.ohs.fhir.model.r4.elements.SubstancePolymerMonomerSetStartingMaterialElements
import dev.ohs.fhir.model.r4.elements.SubstancePolymerRepeatElements
import dev.ohs.fhir.model.r4.elements.SubstancePolymerRepeatRepeatUnitDegreeOfPolymerisationElements
import dev.ohs.fhir.model.r4.elements.SubstancePolymerRepeatRepeatUnitElements
import dev.ohs.fhir.model.r4.elements.SubstancePolymerRepeatRepeatUnitStructuralRepresentationElements
import dev.ohs.fhir.model.r4.elements.SubstanceProteinElements
import dev.ohs.fhir.model.r4.elements.SubstanceProteinSubunitElements
import dev.ohs.fhir.model.r4.elements.SubstanceReferenceInformationClassificationElements
import dev.ohs.fhir.model.r4.elements.SubstanceReferenceInformationElements
import dev.ohs.fhir.model.r4.elements.SubstanceReferenceInformationGeneElementElements
import dev.ohs.fhir.model.r4.elements.SubstanceReferenceInformationGeneElements
import dev.ohs.fhir.model.r4.elements.SubstanceReferenceInformationTargetElements
import dev.ohs.fhir.model.r4.elements.SubstanceSourceMaterialElements
import dev.ohs.fhir.model.r4.elements.SubstanceSourceMaterialFractionDescriptionElements
import dev.ohs.fhir.model.r4.elements.SubstanceSourceMaterialOrganismAuthorElements
import dev.ohs.fhir.model.r4.elements.SubstanceSourceMaterialOrganismElements
import dev.ohs.fhir.model.r4.elements.SubstanceSourceMaterialOrganismHybridElements
import dev.ohs.fhir.model.r4.elements.SubstanceSourceMaterialOrganismOrganismGeneralElements
import dev.ohs.fhir.model.r4.elements.SubstanceSourceMaterialPartDescriptionElements
import dev.ohs.fhir.model.r4.elements.SubstanceSpecificationCodeElements
import dev.ohs.fhir.model.r4.elements.SubstanceSpecificationElements
import dev.ohs.fhir.model.r4.elements.SubstanceSpecificationMoietyElements
import dev.ohs.fhir.model.r4.elements.SubstanceSpecificationNameElements
import dev.ohs.fhir.model.r4.elements.SubstanceSpecificationNameOfficialElements
import dev.ohs.fhir.model.r4.elements.SubstanceSpecificationPropertyElements
import dev.ohs.fhir.model.r4.elements.SubstanceSpecificationRelationshipElements
import dev.ohs.fhir.model.r4.elements.SubstanceSpecificationStructureElements
import dev.ohs.fhir.model.r4.elements.SubstanceSpecificationStructureIsotopeElements
import dev.ohs.fhir.model.r4.elements.SubstanceSpecificationStructureIsotopeMolecularWeightElements
import dev.ohs.fhir.model.r4.elements.SubstanceSpecificationStructureRepresentationElements
import dev.ohs.fhir.model.r4.elements.SupplyDeliveryElements
import dev.ohs.fhir.model.r4.elements.SupplyDeliverySuppliedItemElements
import dev.ohs.fhir.model.r4.elements.SupplyRequestElements
import dev.ohs.fhir.model.r4.elements.SupplyRequestParameterElements
import dev.ohs.fhir.model.r4.elements.TaskElements
import dev.ohs.fhir.model.r4.elements.TaskInputElements
import dev.ohs.fhir.model.r4.elements.TaskOutputElements
import dev.ohs.fhir.model.r4.elements.TaskRestrictionElements
import dev.ohs.fhir.model.r4.elements.TerminologyCapabilitiesClosureElements
import dev.ohs.fhir.model.r4.elements.TerminologyCapabilitiesCodeSystemElements
import dev.ohs.fhir.model.r4.elements.TerminologyCapabilitiesCodeSystemVersionElements
import dev.ohs.fhir.model.r4.elements.TerminologyCapabilitiesCodeSystemVersionFilterElements
import dev.ohs.fhir.model.r4.elements.TerminologyCapabilitiesElements
import dev.ohs.fhir.model.r4.elements.TerminologyCapabilitiesExpansionElements
import dev.ohs.fhir.model.r4.elements.TerminologyCapabilitiesExpansionParameterElements
import dev.ohs.fhir.model.r4.elements.TerminologyCapabilitiesImplementationElements
import dev.ohs.fhir.model.r4.elements.TerminologyCapabilitiesSoftwareElements
import dev.ohs.fhir.model.r4.elements.TerminologyCapabilitiesTranslationElements
import dev.ohs.fhir.model.r4.elements.TerminologyCapabilitiesValidateCodeElements
import dev.ohs.fhir.model.r4.elements.TestReportElements
import dev.ohs.fhir.model.r4.elements.TestReportParticipantElements
import dev.ohs.fhir.model.r4.elements.TestReportSetupActionAssertElements
import dev.ohs.fhir.model.r4.elements.TestReportSetupActionElements
import dev.ohs.fhir.model.r4.elements.TestReportSetupActionOperationElements
import dev.ohs.fhir.model.r4.elements.TestReportSetupElements
import dev.ohs.fhir.model.r4.elements.TestReportTeardownActionElements
import dev.ohs.fhir.model.r4.elements.TestReportTeardownElements
import dev.ohs.fhir.model.r4.elements.TestReportTestActionElements
import dev.ohs.fhir.model.r4.elements.TestReportTestElements
import dev.ohs.fhir.model.r4.elements.TestScriptDestinationElements
import dev.ohs.fhir.model.r4.elements.TestScriptElements
import dev.ohs.fhir.model.r4.elements.TestScriptFixtureElements
import dev.ohs.fhir.model.r4.elements.TestScriptMetadataCapabilityElements
import dev.ohs.fhir.model.r4.elements.TestScriptMetadataElements
import dev.ohs.fhir.model.r4.elements.TestScriptMetadataLinkElements
import dev.ohs.fhir.model.r4.elements.TestScriptOriginElements
import dev.ohs.fhir.model.r4.elements.TestScriptSetupActionAssertElements
import dev.ohs.fhir.model.r4.elements.TestScriptSetupActionElements
import dev.ohs.fhir.model.r4.elements.TestScriptSetupActionOperationElements
import dev.ohs.fhir.model.r4.elements.TestScriptSetupActionOperationRequestHeaderElements
import dev.ohs.fhir.model.r4.elements.TestScriptSetupElements
import dev.ohs.fhir.model.r4.elements.TestScriptTeardownActionElements
import dev.ohs.fhir.model.r4.elements.TestScriptTeardownElements
import dev.ohs.fhir.model.r4.elements.TestScriptTestActionElements
import dev.ohs.fhir.model.r4.elements.TestScriptTestElements
import dev.ohs.fhir.model.r4.elements.TestScriptVariableElements
import dev.ohs.fhir.model.r4.elements.TimeElements
import dev.ohs.fhir.model.r4.elements.TimingElements
import dev.ohs.fhir.model.r4.elements.TimingRepeatElements
import dev.ohs.fhir.model.r4.elements.TriggerDefinitionElements
import dev.ohs.fhir.model.r4.elements.UnsignedIntElements
import dev.ohs.fhir.model.r4.elements.UriElements
import dev.ohs.fhir.model.r4.elements.UrlElements
import dev.ohs.fhir.model.r4.elements.UsageContextElements
import dev.ohs.fhir.model.r4.elements.UuidElements
import dev.ohs.fhir.model.r4.elements.ValueSetComposeElements
import dev.ohs.fhir.model.r4.elements.ValueSetComposeIncludeConceptDesignationElements
import dev.ohs.fhir.model.r4.elements.ValueSetComposeIncludeConceptElements
import dev.ohs.fhir.model.r4.elements.ValueSetComposeIncludeElements
import dev.ohs.fhir.model.r4.elements.ValueSetComposeIncludeFilterElements
import dev.ohs.fhir.model.r4.elements.ValueSetElements
import dev.ohs.fhir.model.r4.elements.ValueSetExpansionContainsElements
import dev.ohs.fhir.model.r4.elements.ValueSetExpansionElements
import dev.ohs.fhir.model.r4.elements.ValueSetExpansionParameterElements
import dev.ohs.fhir.model.r4.elements.VerificationResultAttestationElements
import dev.ohs.fhir.model.r4.elements.VerificationResultElements
import dev.ohs.fhir.model.r4.elements.VerificationResultPrimarySourceElements
import dev.ohs.fhir.model.r4.elements.VerificationResultValidatorElements
import dev.ohs.fhir.model.r4.elements.VisionPrescriptionElements
import dev.ohs.fhir.model.r4.elements.VisionPrescriptionLensSpecificationElements
import dev.ohs.fhir.model.r4.elements.VisionPrescriptionLensSpecificationPrismElements
import dev.ohs.fhir.model.r4.elements.XhtmlElements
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
    is EffectEvidenceSynthesis.Certainty -> EffectEvidenceSynthesisCertaintyElements
    is EffectEvidenceSynthesis.Certainty.CertaintySubcomponent ->
      EffectEvidenceSynthesisCertaintyCertaintySubcomponentElements
    is EffectEvidenceSynthesis.EffectEstimate -> EffectEvidenceSynthesisEffectEstimateElements
    is EffectEvidenceSynthesis.EffectEstimate.PrecisionEstimate ->
      EffectEvidenceSynthesisEffectEstimatePrecisionEstimateElements
    is EffectEvidenceSynthesis.ResultsByExposure -> EffectEvidenceSynthesisResultsByExposureElements
    is EffectEvidenceSynthesis.SampleSize -> EffectEvidenceSynthesisSampleSizeElements
    is ElementDefinition.Base -> ElementDefinitionBaseElements
    is ElementDefinition.Binding -> ElementDefinitionBindingElements
    else -> null
  }

private fun typeElementsOf1(`value`: Any): TypeElements? =
  when (value) {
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
    is EvidenceVariable.Characteristic -> EvidenceVariableCharacteristicElements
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
    is MedicinalProduct.ManufacturingBusinessOperation ->
      MedicinalProductManufacturingBusinessOperationElements
    is MedicinalProduct.Name -> MedicinalProductNameElements
    is MedicinalProduct.Name.CountryLanguage -> MedicinalProductNameCountryLanguageElements
    is MedicinalProduct.Name.NamePart -> MedicinalProductNameNamePartElements
    is MedicinalProduct.SpecialDesignation -> MedicinalProductSpecialDesignationElements
    is MedicinalProductAuthorization.JurisdictionalAuthorization ->
      MedicinalProductAuthorizationJurisdictionalAuthorizationElements
    is MedicinalProductAuthorization.Procedure -> MedicinalProductAuthorizationProcedureElements
    is MedicinalProductContraindication.OtherTherapy ->
      MedicinalProductContraindicationOtherTherapyElements
    is MedicinalProductIndication.OtherTherapy -> MedicinalProductIndicationOtherTherapyElements
    is MedicinalProductIngredient.SpecifiedSubstance ->
      MedicinalProductIngredientSpecifiedSubstanceElements
    is MedicinalProductIngredient.SpecifiedSubstance.Strength ->
      MedicinalProductIngredientSpecifiedSubstanceStrengthElements
    is MedicinalProductIngredient.SpecifiedSubstance.Strength.ReferenceStrength ->
      MedicinalProductIngredientSpecifiedSubstanceStrengthReferenceStrengthElements
    is MedicinalProductIngredient.Substance -> MedicinalProductIngredientSubstanceElements
    is MedicinalProductInteraction.Interactant -> MedicinalProductInteractionInteractantElements
    is MedicinalProductPackaged.BatchIdentifier -> MedicinalProductPackagedBatchIdentifierElements
    is MedicinalProductPackaged.PackageItem -> MedicinalProductPackagedPackageItemElements
    is MedicinalProductPharmaceutical.Characteristics ->
      MedicinalProductPharmaceuticalCharacteristicsElements
    is MedicinalProductPharmaceutical.RouteOfAdministration ->
      MedicinalProductPharmaceuticalRouteOfAdministrationElements
    is MedicinalProductPharmaceutical.RouteOfAdministration.TargetSpecies ->
      MedicinalProductPharmaceuticalRouteOfAdministrationTargetSpeciesElements
    is MedicinalProductPharmaceutical.RouteOfAdministration.TargetSpecies.WithdrawalPeriod ->
      MedicinalProductPharmaceuticalRouteOfAdministrationTargetSpeciesWithdrawalPeriodElements
    is MessageDefinition.AllowedResponse -> MessageDefinitionAllowedResponseElements
    is MessageDefinition.Focus -> MessageDefinitionFocusElements
    is MessageHeader.Destination -> MessageHeaderDestinationElements
    is MessageHeader.Response -> MessageHeaderResponseElements
    is MessageHeader.Source -> MessageHeaderSourceElements
    else -> null
  }

private fun typeElementsOf2(`value`: Any): TypeElements? =
  when (value) {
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
    is RelatedPerson.Communication -> RelatedPersonCommunicationElements
    is RequestGroup.Action -> RequestGroupActionElements
    is RequestGroup.Action.Condition -> RequestGroupActionConditionElements
    is RequestGroup.Action.RelatedAction -> RequestGroupActionRelatedActionElements
    is ResearchElementDefinition.Characteristic -> ResearchElementDefinitionCharacteristicElements
    is ResearchStudy.Arm -> ResearchStudyArmElements
    is ResearchStudy.Objective -> ResearchStudyObjectiveElements
    is RiskAssessment.Prediction -> RiskAssessmentPredictionElements
    is RiskEvidenceSynthesis.Certainty -> RiskEvidenceSynthesisCertaintyElements
    is RiskEvidenceSynthesis.Certainty.CertaintySubcomponent ->
      RiskEvidenceSynthesisCertaintyCertaintySubcomponentElements
    is RiskEvidenceSynthesis.RiskEstimate -> RiskEvidenceSynthesisRiskEstimateElements
    is RiskEvidenceSynthesis.RiskEstimate.PrecisionEstimate ->
      RiskEvidenceSynthesisRiskEstimatePrecisionEstimateElements
    is RiskEvidenceSynthesis.SampleSize -> RiskEvidenceSynthesisSampleSizeElements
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
    is Substance.Ingredient -> SubstanceIngredientElements
    is Substance.Instance -> SubstanceInstanceElements
    is SubstanceAmount.ReferenceRange -> SubstanceAmountReferenceRangeElements
    is SubstanceNucleicAcid.Subunit -> SubstanceNucleicAcidSubunitElements
    is SubstanceNucleicAcid.Subunit.Linkage -> SubstanceNucleicAcidSubunitLinkageElements
    is SubstanceNucleicAcid.Subunit.Sugar -> SubstanceNucleicAcidSubunitSugarElements
    is SubstancePolymer.MonomerSet -> SubstancePolymerMonomerSetElements
    is SubstancePolymer.MonomerSet.StartingMaterial ->
      SubstancePolymerMonomerSetStartingMaterialElements
    is SubstancePolymer.Repeat -> SubstancePolymerRepeatElements
    is SubstancePolymer.Repeat.RepeatUnit -> SubstancePolymerRepeatRepeatUnitElements
    is SubstancePolymer.Repeat.RepeatUnit.DegreeOfPolymerisation ->
      SubstancePolymerRepeatRepeatUnitDegreeOfPolymerisationElements
    is SubstancePolymer.Repeat.RepeatUnit.StructuralRepresentation ->
      SubstancePolymerRepeatRepeatUnitStructuralRepresentationElements
    is SubstanceProtein.Subunit -> SubstanceProteinSubunitElements
    is SubstanceReferenceInformation.Classification ->
      SubstanceReferenceInformationClassificationElements
    is SubstanceReferenceInformation.Gene -> SubstanceReferenceInformationGeneElements
    is SubstanceReferenceInformation.GeneElement -> SubstanceReferenceInformationGeneElementElements
    is SubstanceReferenceInformation.Target -> SubstanceReferenceInformationTargetElements
    is SubstanceSourceMaterial.FractionDescription ->
      SubstanceSourceMaterialFractionDescriptionElements
    is SubstanceSourceMaterial.Organism -> SubstanceSourceMaterialOrganismElements
    is SubstanceSourceMaterial.Organism.Author -> SubstanceSourceMaterialOrganismAuthorElements
    is SubstanceSourceMaterial.Organism.Hybrid -> SubstanceSourceMaterialOrganismHybridElements
    is SubstanceSourceMaterial.Organism.OrganismGeneral ->
      SubstanceSourceMaterialOrganismOrganismGeneralElements
    is SubstanceSourceMaterial.PartDescription -> SubstanceSourceMaterialPartDescriptionElements
    is SubstanceSpecification.Code -> SubstanceSpecificationCodeElements
    is SubstanceSpecification.Moiety -> SubstanceSpecificationMoietyElements
    is SubstanceSpecification.Name -> SubstanceSpecificationNameElements
    is SubstanceSpecification.Name.Official -> SubstanceSpecificationNameOfficialElements
    is SubstanceSpecification.Property -> SubstanceSpecificationPropertyElements
    is SubstanceSpecification.Relationship -> SubstanceSpecificationRelationshipElements
    is SubstanceSpecification.Structure -> SubstanceSpecificationStructureElements
    is SubstanceSpecification.Structure.Isotope -> SubstanceSpecificationStructureIsotopeElements
    is SubstanceSpecification.Structure.Isotope.MolecularWeight ->
      SubstanceSpecificationStructureIsotopeMolecularWeightElements
    is SubstanceSpecification.Structure.Representation ->
      SubstanceSpecificationStructureRepresentationElements
    is SupplyDelivery.SuppliedItem -> SupplyDeliverySuppliedItemElements
    is SupplyRequest.Parameter -> SupplyRequestParameterElements
    is Task.Input -> TaskInputElements
    is Task.Output -> TaskOutputElements
    is Task.Restriction -> TaskRestrictionElements
    is TerminologyCapabilities.Closure -> TerminologyCapabilitiesClosureElements
    is TerminologyCapabilities.CodeSystem -> TerminologyCapabilitiesCodeSystemElements
    is TerminologyCapabilities.CodeSystem.Version ->
      TerminologyCapabilitiesCodeSystemVersionElements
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
    else -> null
  }

private fun typeElementsOf3(`value`: Any): TypeElements? =
  when (value) {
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
    is Claim -> ClaimElements
    is ClaimResponse -> ClaimResponseElements
    is ClinicalImpression -> ClinicalImpressionElements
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
    is EffectEvidenceSynthesis -> EffectEvidenceSynthesisElements
    is ElementDefinition -> ElementDefinitionElements
    is Encounter -> EncounterElements
    is Endpoint -> EndpointElements
    is EnrollmentRequest -> EnrollmentRequestElements
    is EnrollmentResponse -> EnrollmentResponseElements
    is EpisodeOfCare -> EpisodeOfCareElements
    is EventDefinition -> EventDefinitionElements
    is Evidence -> EvidenceElements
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
    is InsurancePlan -> InsurancePlanElements
    is Invoice -> InvoiceElements
    is Library -> LibraryElements
    is Linkage -> LinkageElements
    is List -> ListElements
    is Location -> LocationElements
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
    is MedicinalProduct -> MedicinalProductElements
    is MedicinalProductAuthorization -> MedicinalProductAuthorizationElements
    is MedicinalProductContraindication -> MedicinalProductContraindicationElements
    is MedicinalProductIndication -> MedicinalProductIndicationElements
    is MedicinalProductIngredient -> MedicinalProductIngredientElements
    is MedicinalProductInteraction -> MedicinalProductInteractionElements
    is MedicinalProductManufactured -> MedicinalProductManufacturedElements
    is MedicinalProductPackaged -> MedicinalProductPackagedElements
    is MedicinalProductPharmaceutical -> MedicinalProductPharmaceuticalElements
    is MedicinalProductUndesirableEffect -> MedicinalProductUndesirableEffectElements
    is MessageDefinition -> MessageDefinitionElements
    is MessageHeader -> MessageHeaderElements
    is MolecularSequence -> MolecularSequenceElements
    is NamingSystem -> NamingSystemElements
    is NutritionOrder -> NutritionOrderElements
    is Observation -> ObservationElements
    is ObservationDefinition -> ObservationDefinitionElements
    is OperationDefinition -> OperationDefinitionElements
    is OperationOutcome -> OperationOutcomeElements
    is Organization -> OrganizationElements
    is OrganizationAffiliation -> OrganizationAffiliationElements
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
    is RelatedPerson -> RelatedPersonElements
    is RequestGroup -> RequestGroupElements
    is ResearchDefinition -> ResearchDefinitionElements
    is ResearchElementDefinition -> ResearchElementDefinitionElements
    is ResearchStudy -> ResearchStudyElements
    is ResearchSubject -> ResearchSubjectElements
    is RiskAssessment -> RiskAssessmentElements
    else -> null
  }

private fun typeElementsOf4(`value`: Any): TypeElements? =
  when (value) {
    is RiskEvidenceSynthesis -> RiskEvidenceSynthesisElements
    is Schedule -> ScheduleElements
    is SearchParameter -> SearchParameterElements
    is ServiceRequest -> ServiceRequestElements
    is Slot -> SlotElements
    is Specimen -> SpecimenElements
    is SpecimenDefinition -> SpecimenDefinitionElements
    is StructureDefinition -> StructureDefinitionElements
    is StructureMap -> StructureMapElements
    is Subscription -> SubscriptionElements
    is Substance -> SubstanceElements
    is SubstanceAmount -> SubstanceAmountElements
    is SubstanceNucleicAcid -> SubstanceNucleicAcidElements
    is SubstancePolymer -> SubstancePolymerElements
    is SubstanceProtein -> SubstanceProteinElements
    is SubstanceReferenceInformation -> SubstanceReferenceInformationElements
    is SubstanceSourceMaterial -> SubstanceSourceMaterialElements
    is SubstanceSpecification -> SubstanceSpecificationElements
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
    is Coding -> CodingElements
    is ContactDetail -> ContactDetailElements
    is ContactPoint -> ContactPointElements
    is Contributor -> ContributorElements
    is DataRequirement -> DataRequirementElements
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
 * type in `dev.ohs.fhir.model.r4`.
 */
public fun typeElementsOf(`value`: Any): TypeElements? =
  typeElementsOf0(value)
    ?: typeElementsOf1(value)
    ?: typeElementsOf2(value)
    ?: typeElementsOf3(value)
    ?: typeElementsOf4(value)
