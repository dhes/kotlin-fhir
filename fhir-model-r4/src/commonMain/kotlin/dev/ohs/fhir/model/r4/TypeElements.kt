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
  put(EffectEvidenceSynthesis.Certainty::class, EffectEvidenceSynthesisCertaintyElements)
  put(
    EffectEvidenceSynthesis.Certainty.CertaintySubcomponent::class,
    EffectEvidenceSynthesisCertaintyCertaintySubcomponentElements,
  )
  put(EffectEvidenceSynthesis.EffectEstimate::class, EffectEvidenceSynthesisEffectEstimateElements)
  put(
    EffectEvidenceSynthesis.EffectEstimate.PrecisionEstimate::class,
    EffectEvidenceSynthesisEffectEstimatePrecisionEstimateElements,
  )
  put(
    EffectEvidenceSynthesis.ResultsByExposure::class,
    EffectEvidenceSynthesisResultsByExposureElements,
  )
  put(EffectEvidenceSynthesis.SampleSize::class, EffectEvidenceSynthesisSampleSizeElements)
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
  put(EvidenceVariable.Characteristic::class, EvidenceVariableCharacteristicElements)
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
    MedicinalProduct.ManufacturingBusinessOperation::class,
    MedicinalProductManufacturingBusinessOperationElements,
  )
  put(MedicinalProduct.Name::class, MedicinalProductNameElements)
  put(MedicinalProduct.Name.CountryLanguage::class, MedicinalProductNameCountryLanguageElements)
  put(MedicinalProduct.Name.NamePart::class, MedicinalProductNameNamePartElements)
  put(MedicinalProduct.SpecialDesignation::class, MedicinalProductSpecialDesignationElements)
  put(
    MedicinalProductAuthorization.JurisdictionalAuthorization::class,
    MedicinalProductAuthorizationJurisdictionalAuthorizationElements,
  )
  put(
    MedicinalProductAuthorization.Procedure::class,
    MedicinalProductAuthorizationProcedureElements,
  )
  put(
    MedicinalProductContraindication.OtherTherapy::class,
    MedicinalProductContraindicationOtherTherapyElements,
  )
  put(
    MedicinalProductIndication.OtherTherapy::class,
    MedicinalProductIndicationOtherTherapyElements,
  )
  put(
    MedicinalProductIngredient.SpecifiedSubstance::class,
    MedicinalProductIngredientSpecifiedSubstanceElements,
  )
  put(
    MedicinalProductIngredient.SpecifiedSubstance.Strength::class,
    MedicinalProductIngredientSpecifiedSubstanceStrengthElements,
  )
  put(
    MedicinalProductIngredient.SpecifiedSubstance.Strength.ReferenceStrength::class,
    MedicinalProductIngredientSpecifiedSubstanceStrengthReferenceStrengthElements,
  )
  put(MedicinalProductIngredient.Substance::class, MedicinalProductIngredientSubstanceElements)
  put(
    MedicinalProductInteraction.Interactant::class,
    MedicinalProductInteractionInteractantElements,
  )
  put(
    MedicinalProductPackaged.BatchIdentifier::class,
    MedicinalProductPackagedBatchIdentifierElements,
  )
  put(MedicinalProductPackaged.PackageItem::class, MedicinalProductPackagedPackageItemElements)
  put(
    MedicinalProductPharmaceutical.Characteristics::class,
    MedicinalProductPharmaceuticalCharacteristicsElements,
  )
  put(
    MedicinalProductPharmaceutical.RouteOfAdministration::class,
    MedicinalProductPharmaceuticalRouteOfAdministrationElements,
  )
  put(
    MedicinalProductPharmaceutical.RouteOfAdministration.TargetSpecies::class,
    MedicinalProductPharmaceuticalRouteOfAdministrationTargetSpeciesElements,
  )
  put(
    MedicinalProductPharmaceutical.RouteOfAdministration.TargetSpecies.WithdrawalPeriod::class,
    MedicinalProductPharmaceuticalRouteOfAdministrationTargetSpeciesWithdrawalPeriodElements,
  )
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
  put(RiskEvidenceSynthesis.Certainty::class, RiskEvidenceSynthesisCertaintyElements)
  put(
    RiskEvidenceSynthesis.Certainty.CertaintySubcomponent::class,
    RiskEvidenceSynthesisCertaintyCertaintySubcomponentElements,
  )
  put(RiskEvidenceSynthesis.RiskEstimate::class, RiskEvidenceSynthesisRiskEstimateElements)
  put(
    RiskEvidenceSynthesis.RiskEstimate.PrecisionEstimate::class,
    RiskEvidenceSynthesisRiskEstimatePrecisionEstimateElements,
  )
  put(RiskEvidenceSynthesis.SampleSize::class, RiskEvidenceSynthesisSampleSizeElements)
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
  put(Substance.Ingredient::class, SubstanceIngredientElements)
  put(Substance.Instance::class, SubstanceInstanceElements)
  put(SubstanceAmount.ReferenceRange::class, SubstanceAmountReferenceRangeElements)
  put(SubstanceNucleicAcid.Subunit::class, SubstanceNucleicAcidSubunitElements)
  put(SubstanceNucleicAcid.Subunit.Linkage::class, SubstanceNucleicAcidSubunitLinkageElements)
  put(SubstanceNucleicAcid.Subunit.Sugar::class, SubstanceNucleicAcidSubunitSugarElements)
  put(SubstancePolymer.MonomerSet::class, SubstancePolymerMonomerSetElements)
  put(
    SubstancePolymer.MonomerSet.StartingMaterial::class,
    SubstancePolymerMonomerSetStartingMaterialElements,
  )
  put(SubstancePolymer.Repeat::class, SubstancePolymerRepeatElements)
  put(SubstancePolymer.Repeat.RepeatUnit::class, SubstancePolymerRepeatRepeatUnitElements)
  put(
    SubstancePolymer.Repeat.RepeatUnit.DegreeOfPolymerisation::class,
    SubstancePolymerRepeatRepeatUnitDegreeOfPolymerisationElements,
  )
  put(
    SubstancePolymer.Repeat.RepeatUnit.StructuralRepresentation::class,
    SubstancePolymerRepeatRepeatUnitStructuralRepresentationElements,
  )
  put(SubstanceProtein.Subunit::class, SubstanceProteinSubunitElements)
  put(
    SubstanceReferenceInformation.Classification::class,
    SubstanceReferenceInformationClassificationElements,
  )
  put(SubstanceReferenceInformation.Gene::class, SubstanceReferenceInformationGeneElements)
  put(
    SubstanceReferenceInformation.GeneElement::class,
    SubstanceReferenceInformationGeneElementElements,
  )
  put(SubstanceReferenceInformation.Target::class, SubstanceReferenceInformationTargetElements)
  put(
    SubstanceSourceMaterial.FractionDescription::class,
    SubstanceSourceMaterialFractionDescriptionElements,
  )
  put(SubstanceSourceMaterial.Organism::class, SubstanceSourceMaterialOrganismElements)
  put(SubstanceSourceMaterial.Organism.Author::class, SubstanceSourceMaterialOrganismAuthorElements)
  put(SubstanceSourceMaterial.Organism.Hybrid::class, SubstanceSourceMaterialOrganismHybridElements)
  put(
    SubstanceSourceMaterial.Organism.OrganismGeneral::class,
    SubstanceSourceMaterialOrganismOrganismGeneralElements,
  )
  put(
    SubstanceSourceMaterial.PartDescription::class,
    SubstanceSourceMaterialPartDescriptionElements,
  )
  put(SubstanceSpecification.Code::class, SubstanceSpecificationCodeElements)
  put(SubstanceSpecification.Moiety::class, SubstanceSpecificationMoietyElements)
  put(SubstanceSpecification.Name::class, SubstanceSpecificationNameElements)
  put(SubstanceSpecification.Name.Official::class, SubstanceSpecificationNameOfficialElements)
  put(SubstanceSpecification.Property::class, SubstanceSpecificationPropertyElements)
  put(SubstanceSpecification.Relationship::class, SubstanceSpecificationRelationshipElements)
  put(SubstanceSpecification.Structure::class, SubstanceSpecificationStructureElements)
  put(
    SubstanceSpecification.Structure.Isotope::class,
    SubstanceSpecificationStructureIsotopeElements,
  )
  put(
    SubstanceSpecification.Structure.Isotope.MolecularWeight::class,
    SubstanceSpecificationStructureIsotopeMolecularWeightElements,
  )
  put(
    SubstanceSpecification.Structure.Representation::class,
    SubstanceSpecificationStructureRepresentationElements,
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
  put(Claim::class, ClaimElements)
  put(ClaimResponse::class, ClaimResponseElements)
  put(ClinicalImpression::class, ClinicalImpressionElements)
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
  put(EffectEvidenceSynthesis::class, EffectEvidenceSynthesisElements)
  put(ElementDefinition::class, ElementDefinitionElements)
  put(Encounter::class, EncounterElements)
  put(Endpoint::class, EndpointElements)
  put(EnrollmentRequest::class, EnrollmentRequestElements)
  put(EnrollmentResponse::class, EnrollmentResponseElements)
  put(EpisodeOfCare::class, EpisodeOfCareElements)
  put(EventDefinition::class, EventDefinitionElements)
  put(Evidence::class, EvidenceElements)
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
  put(InsurancePlan::class, InsurancePlanElements)
  put(Invoice::class, InvoiceElements)
  put(Library::class, LibraryElements)
  put(Linkage::class, LinkageElements)
  put(List::class, ListElements)
  put(Location::class, LocationElements)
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
  put(MedicinalProduct::class, MedicinalProductElements)
  put(MedicinalProductAuthorization::class, MedicinalProductAuthorizationElements)
  put(MedicinalProductContraindication::class, MedicinalProductContraindicationElements)
  put(MedicinalProductIndication::class, MedicinalProductIndicationElements)
  put(MedicinalProductIngredient::class, MedicinalProductIngredientElements)
  put(MedicinalProductInteraction::class, MedicinalProductInteractionElements)
  put(MedicinalProductManufactured::class, MedicinalProductManufacturedElements)
  put(MedicinalProductPackaged::class, MedicinalProductPackagedElements)
  put(MedicinalProductPharmaceutical::class, MedicinalProductPharmaceuticalElements)
  put(MedicinalProductUndesirableEffect::class, MedicinalProductUndesirableEffectElements)
  put(MessageDefinition::class, MessageDefinitionElements)
  put(MessageHeader::class, MessageHeaderElements)
  put(MolecularSequence::class, MolecularSequenceElements)
  put(NamingSystem::class, NamingSystemElements)
  put(NutritionOrder::class, NutritionOrderElements)
  put(Observation::class, ObservationElements)
  put(ObservationDefinition::class, ObservationDefinitionElements)
  put(OperationDefinition::class, OperationDefinitionElements)
  put(OperationOutcome::class, OperationOutcomeElements)
  put(Organization::class, OrganizationElements)
  put(OrganizationAffiliation::class, OrganizationAffiliationElements)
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
  put(RelatedPerson::class, RelatedPersonElements)
  put(RequestGroup::class, RequestGroupElements)
  put(ResearchDefinition::class, ResearchDefinitionElements)
  put(ResearchElementDefinition::class, ResearchElementDefinitionElements)
  put(ResearchStudy::class, ResearchStudyElements)
  put(ResearchSubject::class, ResearchSubjectElements)
  put(RiskAssessment::class, RiskAssessmentElements)
  put(RiskEvidenceSynthesis::class, RiskEvidenceSynthesisElements)
  put(Schedule::class, ScheduleElements)
  put(SearchParameter::class, SearchParameterElements)
  put(ServiceRequest::class, ServiceRequestElements)
  put(Slot::class, SlotElements)
  put(Specimen::class, SpecimenElements)
  put(SpecimenDefinition::class, SpecimenDefinitionElements)
  put(StructureDefinition::class, StructureDefinitionElements)
  put(StructureMap::class, StructureMapElements)
  put(Subscription::class, SubscriptionElements)
  put(Substance::class, SubstanceElements)
  put(SubstanceAmount::class, SubstanceAmountElements)
  put(SubstanceNucleicAcid::class, SubstanceNucleicAcidElements)
  put(SubstancePolymer::class, SubstancePolymerElements)
  put(SubstanceProtein::class, SubstanceProteinElements)
  put(SubstanceReferenceInformation::class, SubstanceReferenceInformationElements)
  put(SubstanceSourceMaterial::class, SubstanceSourceMaterialElements)
  put(SubstanceSpecification::class, SubstanceSpecificationElements)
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
  put(Coding::class, CodingElements)
  put(ContactDetail::class, ContactDetailElements)
  put(ContactPoint::class, ContactPointElements)
  put(Contributor::class, ContributorElements)
  put(DataRequirement::class, DataRequirementElements)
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
 * type in `dev.ohs.fhir.model.r4`.
 */
public fun typeElementsOf(`value`: Any): TypeElements? = typeElementsByClass[value::class]
