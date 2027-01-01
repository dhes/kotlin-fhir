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

package dev.ohs.fhir.model.r5

import dev.ohs.fhir.model.r5.elements.AccountBalanceElements
import dev.ohs.fhir.model.r5.elements.AccountCoverageElements
import dev.ohs.fhir.model.r5.elements.AccountDiagnosisElements
import dev.ohs.fhir.model.r5.elements.AccountElements
import dev.ohs.fhir.model.r5.elements.AccountGuarantorElements
import dev.ohs.fhir.model.r5.elements.AccountProcedureElements
import dev.ohs.fhir.model.r5.elements.AccountRelatedAccountElements
import dev.ohs.fhir.model.r5.elements.ActivityDefinitionDynamicValueElements
import dev.ohs.fhir.model.r5.elements.ActivityDefinitionElements
import dev.ohs.fhir.model.r5.elements.ActivityDefinitionParticipantElements
import dev.ohs.fhir.model.r5.elements.ActorDefinitionElements
import dev.ohs.fhir.model.r5.elements.AddressElements
import dev.ohs.fhir.model.r5.elements.AdministrableProductDefinitionElements
import dev.ohs.fhir.model.r5.elements.AdministrableProductDefinitionPropertyElements
import dev.ohs.fhir.model.r5.elements.AdministrableProductDefinitionRouteOfAdministrationElements
import dev.ohs.fhir.model.r5.elements.AdministrableProductDefinitionRouteOfAdministrationTargetSpeciesElements
import dev.ohs.fhir.model.r5.elements.AdministrableProductDefinitionRouteOfAdministrationTargetSpeciesWithdrawalPeriodElements
import dev.ohs.fhir.model.r5.elements.AdverseEventContributingFactorElements
import dev.ohs.fhir.model.r5.elements.AdverseEventElements
import dev.ohs.fhir.model.r5.elements.AdverseEventMitigatingActionElements
import dev.ohs.fhir.model.r5.elements.AdverseEventParticipantElements
import dev.ohs.fhir.model.r5.elements.AdverseEventPreventiveActionElements
import dev.ohs.fhir.model.r5.elements.AdverseEventSupportingInfoElements
import dev.ohs.fhir.model.r5.elements.AdverseEventSuspectEntityCausalityElements
import dev.ohs.fhir.model.r5.elements.AdverseEventSuspectEntityElements
import dev.ohs.fhir.model.r5.elements.AgeElements
import dev.ohs.fhir.model.r5.elements.AllergyIntoleranceElements
import dev.ohs.fhir.model.r5.elements.AllergyIntoleranceParticipantElements
import dev.ohs.fhir.model.r5.elements.AllergyIntoleranceReactionElements
import dev.ohs.fhir.model.r5.elements.AnnotationElements
import dev.ohs.fhir.model.r5.elements.AppointmentElements
import dev.ohs.fhir.model.r5.elements.AppointmentParticipantElements
import dev.ohs.fhir.model.r5.elements.AppointmentRecurrenceTemplateElements
import dev.ohs.fhir.model.r5.elements.AppointmentRecurrenceTemplateMonthlyTemplateElements
import dev.ohs.fhir.model.r5.elements.AppointmentRecurrenceTemplateWeeklyTemplateElements
import dev.ohs.fhir.model.r5.elements.AppointmentRecurrenceTemplateYearlyTemplateElements
import dev.ohs.fhir.model.r5.elements.AppointmentResponseElements
import dev.ohs.fhir.model.r5.elements.ArtifactAssessmentContentElements
import dev.ohs.fhir.model.r5.elements.ArtifactAssessmentElements
import dev.ohs.fhir.model.r5.elements.AttachmentElements
import dev.ohs.fhir.model.r5.elements.AuditEventAgentElements
import dev.ohs.fhir.model.r5.elements.AuditEventElements
import dev.ohs.fhir.model.r5.elements.AuditEventEntityDetailElements
import dev.ohs.fhir.model.r5.elements.AuditEventEntityElements
import dev.ohs.fhir.model.r5.elements.AuditEventOutcomeElements
import dev.ohs.fhir.model.r5.elements.AuditEventSourceElements
import dev.ohs.fhir.model.r5.elements.AvailabilityAvailableTimeElements
import dev.ohs.fhir.model.r5.elements.AvailabilityElements
import dev.ohs.fhir.model.r5.elements.AvailabilityNotAvailableTimeElements
import dev.ohs.fhir.model.r5.elements.BackboneElementElements
import dev.ohs.fhir.model.r5.elements.BackboneTypeElements
import dev.ohs.fhir.model.r5.elements.Base64BinaryElements
import dev.ohs.fhir.model.r5.elements.BaseElements
import dev.ohs.fhir.model.r5.elements.BasicElements
import dev.ohs.fhir.model.r5.elements.BinaryElements
import dev.ohs.fhir.model.r5.elements.BiologicallyDerivedProductCollectionElements
import dev.ohs.fhir.model.r5.elements.BiologicallyDerivedProductDispenseElements
import dev.ohs.fhir.model.r5.elements.BiologicallyDerivedProductDispensePerformerElements
import dev.ohs.fhir.model.r5.elements.BiologicallyDerivedProductElements
import dev.ohs.fhir.model.r5.elements.BiologicallyDerivedProductPropertyElements
import dev.ohs.fhir.model.r5.elements.BodyStructureElements
import dev.ohs.fhir.model.r5.elements.BodyStructureIncludedStructureBodyLandmarkOrientationDistanceFromLandmarkElements
import dev.ohs.fhir.model.r5.elements.BodyStructureIncludedStructureBodyLandmarkOrientationElements
import dev.ohs.fhir.model.r5.elements.BodyStructureIncludedStructureElements
import dev.ohs.fhir.model.r5.elements.BooleanElements
import dev.ohs.fhir.model.r5.elements.BundleElements
import dev.ohs.fhir.model.r5.elements.BundleEntryElements
import dev.ohs.fhir.model.r5.elements.BundleEntryRequestElements
import dev.ohs.fhir.model.r5.elements.BundleEntryResponseElements
import dev.ohs.fhir.model.r5.elements.BundleEntrySearchElements
import dev.ohs.fhir.model.r5.elements.BundleLinkElements
import dev.ohs.fhir.model.r5.elements.CanonicalElements
import dev.ohs.fhir.model.r5.elements.CapabilityStatementDocumentElements
import dev.ohs.fhir.model.r5.elements.CapabilityStatementElements
import dev.ohs.fhir.model.r5.elements.CapabilityStatementImplementationElements
import dev.ohs.fhir.model.r5.elements.CapabilityStatementMessagingElements
import dev.ohs.fhir.model.r5.elements.CapabilityStatementMessagingEndpointElements
import dev.ohs.fhir.model.r5.elements.CapabilityStatementMessagingSupportedMessageElements
import dev.ohs.fhir.model.r5.elements.CapabilityStatementRestElements
import dev.ohs.fhir.model.r5.elements.CapabilityStatementRestInteractionElements
import dev.ohs.fhir.model.r5.elements.CapabilityStatementRestResourceElements
import dev.ohs.fhir.model.r5.elements.CapabilityStatementRestResourceInteractionElements
import dev.ohs.fhir.model.r5.elements.CapabilityStatementRestResourceOperationElements
import dev.ohs.fhir.model.r5.elements.CapabilityStatementRestResourceSearchParamElements
import dev.ohs.fhir.model.r5.elements.CapabilityStatementRestSecurityElements
import dev.ohs.fhir.model.r5.elements.CapabilityStatementSoftwareElements
import dev.ohs.fhir.model.r5.elements.CarePlanActivityElements
import dev.ohs.fhir.model.r5.elements.CarePlanElements
import dev.ohs.fhir.model.r5.elements.CareTeamElements
import dev.ohs.fhir.model.r5.elements.CareTeamParticipantElements
import dev.ohs.fhir.model.r5.elements.ChargeItemDefinitionApplicabilityElements
import dev.ohs.fhir.model.r5.elements.ChargeItemDefinitionElements
import dev.ohs.fhir.model.r5.elements.ChargeItemDefinitionPropertyGroupElements
import dev.ohs.fhir.model.r5.elements.ChargeItemElements
import dev.ohs.fhir.model.r5.elements.ChargeItemPerformerElements
import dev.ohs.fhir.model.r5.elements.CitationCitedArtifactAbstractElements
import dev.ohs.fhir.model.r5.elements.CitationCitedArtifactClassificationElements
import dev.ohs.fhir.model.r5.elements.CitationCitedArtifactContributorshipElements
import dev.ohs.fhir.model.r5.elements.CitationCitedArtifactContributorshipEntryContributionInstanceElements
import dev.ohs.fhir.model.r5.elements.CitationCitedArtifactContributorshipEntryElements
import dev.ohs.fhir.model.r5.elements.CitationCitedArtifactContributorshipSummaryElements
import dev.ohs.fhir.model.r5.elements.CitationCitedArtifactElements
import dev.ohs.fhir.model.r5.elements.CitationCitedArtifactPartElements
import dev.ohs.fhir.model.r5.elements.CitationCitedArtifactPublicationFormElements
import dev.ohs.fhir.model.r5.elements.CitationCitedArtifactPublicationFormPublishedInElements
import dev.ohs.fhir.model.r5.elements.CitationCitedArtifactRelatesToElements
import dev.ohs.fhir.model.r5.elements.CitationCitedArtifactStatusDateElements
import dev.ohs.fhir.model.r5.elements.CitationCitedArtifactTitleElements
import dev.ohs.fhir.model.r5.elements.CitationCitedArtifactVersionElements
import dev.ohs.fhir.model.r5.elements.CitationCitedArtifactWebLocationElements
import dev.ohs.fhir.model.r5.elements.CitationClassificationElements
import dev.ohs.fhir.model.r5.elements.CitationElements
import dev.ohs.fhir.model.r5.elements.CitationStatusDateElements
import dev.ohs.fhir.model.r5.elements.CitationSummaryElements
import dev.ohs.fhir.model.r5.elements.ClaimAccidentElements
import dev.ohs.fhir.model.r5.elements.ClaimCareTeamElements
import dev.ohs.fhir.model.r5.elements.ClaimDiagnosisElements
import dev.ohs.fhir.model.r5.elements.ClaimElements
import dev.ohs.fhir.model.r5.elements.ClaimEventElements
import dev.ohs.fhir.model.r5.elements.ClaimInsuranceElements
import dev.ohs.fhir.model.r5.elements.ClaimItemBodySiteElements
import dev.ohs.fhir.model.r5.elements.ClaimItemDetailElements
import dev.ohs.fhir.model.r5.elements.ClaimItemDetailSubDetailElements
import dev.ohs.fhir.model.r5.elements.ClaimItemElements
import dev.ohs.fhir.model.r5.elements.ClaimPayeeElements
import dev.ohs.fhir.model.r5.elements.ClaimProcedureElements
import dev.ohs.fhir.model.r5.elements.ClaimRelatedElements
import dev.ohs.fhir.model.r5.elements.ClaimResponseAddItemBodySiteElements
import dev.ohs.fhir.model.r5.elements.ClaimResponseAddItemDetailElements
import dev.ohs.fhir.model.r5.elements.ClaimResponseAddItemDetailSubDetailElements
import dev.ohs.fhir.model.r5.elements.ClaimResponseAddItemElements
import dev.ohs.fhir.model.r5.elements.ClaimResponseElements
import dev.ohs.fhir.model.r5.elements.ClaimResponseErrorElements
import dev.ohs.fhir.model.r5.elements.ClaimResponseEventElements
import dev.ohs.fhir.model.r5.elements.ClaimResponseInsuranceElements
import dev.ohs.fhir.model.r5.elements.ClaimResponseItemAdjudicationElements
import dev.ohs.fhir.model.r5.elements.ClaimResponseItemDetailElements
import dev.ohs.fhir.model.r5.elements.ClaimResponseItemDetailSubDetailElements
import dev.ohs.fhir.model.r5.elements.ClaimResponseItemElements
import dev.ohs.fhir.model.r5.elements.ClaimResponseItemReviewOutcomeElements
import dev.ohs.fhir.model.r5.elements.ClaimResponsePaymentElements
import dev.ohs.fhir.model.r5.elements.ClaimResponseProcessNoteElements
import dev.ohs.fhir.model.r5.elements.ClaimResponseTotalElements
import dev.ohs.fhir.model.r5.elements.ClaimSupportingInfoElements
import dev.ohs.fhir.model.r5.elements.ClinicalImpressionElements
import dev.ohs.fhir.model.r5.elements.ClinicalImpressionFindingElements
import dev.ohs.fhir.model.r5.elements.ClinicalUseDefinitionContraindicationElements
import dev.ohs.fhir.model.r5.elements.ClinicalUseDefinitionContraindicationOtherTherapyElements
import dev.ohs.fhir.model.r5.elements.ClinicalUseDefinitionElements
import dev.ohs.fhir.model.r5.elements.ClinicalUseDefinitionIndicationElements
import dev.ohs.fhir.model.r5.elements.ClinicalUseDefinitionInteractionElements
import dev.ohs.fhir.model.r5.elements.ClinicalUseDefinitionInteractionInteractantElements
import dev.ohs.fhir.model.r5.elements.ClinicalUseDefinitionUndesirableEffectElements
import dev.ohs.fhir.model.r5.elements.ClinicalUseDefinitionWarningElements
import dev.ohs.fhir.model.r5.elements.CodeElements
import dev.ohs.fhir.model.r5.elements.CodeSystemConceptDesignationElements
import dev.ohs.fhir.model.r5.elements.CodeSystemConceptElements
import dev.ohs.fhir.model.r5.elements.CodeSystemConceptPropertyElements
import dev.ohs.fhir.model.r5.elements.CodeSystemElements
import dev.ohs.fhir.model.r5.elements.CodeSystemFilterElements
import dev.ohs.fhir.model.r5.elements.CodeSystemPropertyElements
import dev.ohs.fhir.model.r5.elements.CodeableConceptElements
import dev.ohs.fhir.model.r5.elements.CodeableReferenceElements
import dev.ohs.fhir.model.r5.elements.CodingElements
import dev.ohs.fhir.model.r5.elements.CommunicationElements
import dev.ohs.fhir.model.r5.elements.CommunicationPayloadElements
import dev.ohs.fhir.model.r5.elements.CommunicationRequestElements
import dev.ohs.fhir.model.r5.elements.CommunicationRequestPayloadElements
import dev.ohs.fhir.model.r5.elements.CompartmentDefinitionElements
import dev.ohs.fhir.model.r5.elements.CompartmentDefinitionResourceElements
import dev.ohs.fhir.model.r5.elements.CompositionAttesterElements
import dev.ohs.fhir.model.r5.elements.CompositionElements
import dev.ohs.fhir.model.r5.elements.CompositionEventElements
import dev.ohs.fhir.model.r5.elements.CompositionSectionElements
import dev.ohs.fhir.model.r5.elements.ConceptMapAdditionalAttributeElements
import dev.ohs.fhir.model.r5.elements.ConceptMapElements
import dev.ohs.fhir.model.r5.elements.ConceptMapGroupElementElements
import dev.ohs.fhir.model.r5.elements.ConceptMapGroupElementTargetDependsOnElements
import dev.ohs.fhir.model.r5.elements.ConceptMapGroupElementTargetElements
import dev.ohs.fhir.model.r5.elements.ConceptMapGroupElementTargetPropertyElements
import dev.ohs.fhir.model.r5.elements.ConceptMapGroupElements
import dev.ohs.fhir.model.r5.elements.ConceptMapGroupUnmappedElements
import dev.ohs.fhir.model.r5.elements.ConceptMapPropertyElements
import dev.ohs.fhir.model.r5.elements.ConditionDefinitionElements
import dev.ohs.fhir.model.r5.elements.ConditionDefinitionMedicationElements
import dev.ohs.fhir.model.r5.elements.ConditionDefinitionObservationElements
import dev.ohs.fhir.model.r5.elements.ConditionDefinitionPlanElements
import dev.ohs.fhir.model.r5.elements.ConditionDefinitionPreconditionElements
import dev.ohs.fhir.model.r5.elements.ConditionDefinitionQuestionnaireElements
import dev.ohs.fhir.model.r5.elements.ConditionElements
import dev.ohs.fhir.model.r5.elements.ConditionParticipantElements
import dev.ohs.fhir.model.r5.elements.ConditionStageElements
import dev.ohs.fhir.model.r5.elements.ConsentElements
import dev.ohs.fhir.model.r5.elements.ConsentPolicyBasisElements
import dev.ohs.fhir.model.r5.elements.ConsentProvisionActorElements
import dev.ohs.fhir.model.r5.elements.ConsentProvisionDataElements
import dev.ohs.fhir.model.r5.elements.ConsentProvisionElements
import dev.ohs.fhir.model.r5.elements.ConsentVerificationElements
import dev.ohs.fhir.model.r5.elements.ContactDetailElements
import dev.ohs.fhir.model.r5.elements.ContactPointElements
import dev.ohs.fhir.model.r5.elements.ContractContentDefinitionElements
import dev.ohs.fhir.model.r5.elements.ContractElements
import dev.ohs.fhir.model.r5.elements.ContractFriendlyElements
import dev.ohs.fhir.model.r5.elements.ContractLegalElements
import dev.ohs.fhir.model.r5.elements.ContractRuleElements
import dev.ohs.fhir.model.r5.elements.ContractSignerElements
import dev.ohs.fhir.model.r5.elements.ContractTermActionElements
import dev.ohs.fhir.model.r5.elements.ContractTermActionSubjectElements
import dev.ohs.fhir.model.r5.elements.ContractTermAssetContextElements
import dev.ohs.fhir.model.r5.elements.ContractTermAssetElements
import dev.ohs.fhir.model.r5.elements.ContractTermAssetValuedItemElements
import dev.ohs.fhir.model.r5.elements.ContractTermElements
import dev.ohs.fhir.model.r5.elements.ContractTermOfferAnswerElements
import dev.ohs.fhir.model.r5.elements.ContractTermOfferElements
import dev.ohs.fhir.model.r5.elements.ContractTermOfferPartyElements
import dev.ohs.fhir.model.r5.elements.ContractTermSecurityLabelElements
import dev.ohs.fhir.model.r5.elements.ContributorElements
import dev.ohs.fhir.model.r5.elements.CountElements
import dev.ohs.fhir.model.r5.elements.CoverageClassElements
import dev.ohs.fhir.model.r5.elements.CoverageCostToBeneficiaryElements
import dev.ohs.fhir.model.r5.elements.CoverageCostToBeneficiaryExceptionElements
import dev.ohs.fhir.model.r5.elements.CoverageElements
import dev.ohs.fhir.model.r5.elements.CoverageEligibilityRequestElements
import dev.ohs.fhir.model.r5.elements.CoverageEligibilityRequestEventElements
import dev.ohs.fhir.model.r5.elements.CoverageEligibilityRequestInsuranceElements
import dev.ohs.fhir.model.r5.elements.CoverageEligibilityRequestItemDiagnosisElements
import dev.ohs.fhir.model.r5.elements.CoverageEligibilityRequestItemElements
import dev.ohs.fhir.model.r5.elements.CoverageEligibilityRequestSupportingInfoElements
import dev.ohs.fhir.model.r5.elements.CoverageEligibilityResponseElements
import dev.ohs.fhir.model.r5.elements.CoverageEligibilityResponseErrorElements
import dev.ohs.fhir.model.r5.elements.CoverageEligibilityResponseEventElements
import dev.ohs.fhir.model.r5.elements.CoverageEligibilityResponseInsuranceElements
import dev.ohs.fhir.model.r5.elements.CoverageEligibilityResponseInsuranceItemBenefitElements
import dev.ohs.fhir.model.r5.elements.CoverageEligibilityResponseInsuranceItemElements
import dev.ohs.fhir.model.r5.elements.CoveragePaymentByElements
import dev.ohs.fhir.model.r5.elements.DataRequirementCodeFilterElements
import dev.ohs.fhir.model.r5.elements.DataRequirementDateFilterElements
import dev.ohs.fhir.model.r5.elements.DataRequirementElements
import dev.ohs.fhir.model.r5.elements.DataRequirementSortElements
import dev.ohs.fhir.model.r5.elements.DataRequirementValueFilterElements
import dev.ohs.fhir.model.r5.elements.DataTypeElements
import dev.ohs.fhir.model.r5.elements.DateElements
import dev.ohs.fhir.model.r5.elements.DateTimeElements
import dev.ohs.fhir.model.r5.elements.DecimalElements
import dev.ohs.fhir.model.r5.elements.DetectedIssueElements
import dev.ohs.fhir.model.r5.elements.DetectedIssueEvidenceElements
import dev.ohs.fhir.model.r5.elements.DetectedIssueMitigationElements
import dev.ohs.fhir.model.r5.elements.DeviceAssociationElements
import dev.ohs.fhir.model.r5.elements.DeviceAssociationOperationElements
import dev.ohs.fhir.model.r5.elements.DeviceConformsToElements
import dev.ohs.fhir.model.r5.elements.DeviceDefinitionChargeItemElements
import dev.ohs.fhir.model.r5.elements.DeviceDefinitionClassificationElements
import dev.ohs.fhir.model.r5.elements.DeviceDefinitionConformsToElements
import dev.ohs.fhir.model.r5.elements.DeviceDefinitionCorrectiveActionElements
import dev.ohs.fhir.model.r5.elements.DeviceDefinitionDeviceNameElements
import dev.ohs.fhir.model.r5.elements.DeviceDefinitionElements
import dev.ohs.fhir.model.r5.elements.DeviceDefinitionGuidelineElements
import dev.ohs.fhir.model.r5.elements.DeviceDefinitionHasPartElements
import dev.ohs.fhir.model.r5.elements.DeviceDefinitionLinkElements
import dev.ohs.fhir.model.r5.elements.DeviceDefinitionMaterialElements
import dev.ohs.fhir.model.r5.elements.DeviceDefinitionPackagingDistributorElements
import dev.ohs.fhir.model.r5.elements.DeviceDefinitionPackagingElements
import dev.ohs.fhir.model.r5.elements.DeviceDefinitionPropertyElements
import dev.ohs.fhir.model.r5.elements.DeviceDefinitionRegulatoryIdentifierElements
import dev.ohs.fhir.model.r5.elements.DeviceDefinitionUdiDeviceIdentifierElements
import dev.ohs.fhir.model.r5.elements.DeviceDefinitionUdiDeviceIdentifierMarketDistributionElements
import dev.ohs.fhir.model.r5.elements.DeviceDefinitionVersionElements
import dev.ohs.fhir.model.r5.elements.DeviceDispenseElements
import dev.ohs.fhir.model.r5.elements.DeviceDispensePerformerElements
import dev.ohs.fhir.model.r5.elements.DeviceElements
import dev.ohs.fhir.model.r5.elements.DeviceMetricCalibrationElements
import dev.ohs.fhir.model.r5.elements.DeviceMetricElements
import dev.ohs.fhir.model.r5.elements.DeviceNameElements
import dev.ohs.fhir.model.r5.elements.DevicePropertyElements
import dev.ohs.fhir.model.r5.elements.DeviceRequestElements
import dev.ohs.fhir.model.r5.elements.DeviceRequestParameterElements
import dev.ohs.fhir.model.r5.elements.DeviceUdiCarrierElements
import dev.ohs.fhir.model.r5.elements.DeviceUsageAdherenceElements
import dev.ohs.fhir.model.r5.elements.DeviceUsageElements
import dev.ohs.fhir.model.r5.elements.DeviceVersionElements
import dev.ohs.fhir.model.r5.elements.DiagnosticReportElements
import dev.ohs.fhir.model.r5.elements.DiagnosticReportMediaElements
import dev.ohs.fhir.model.r5.elements.DiagnosticReportSupportingInfoElements
import dev.ohs.fhir.model.r5.elements.DistanceElements
import dev.ohs.fhir.model.r5.elements.DocumentReferenceAttesterElements
import dev.ohs.fhir.model.r5.elements.DocumentReferenceContentElements
import dev.ohs.fhir.model.r5.elements.DocumentReferenceContentProfileElements
import dev.ohs.fhir.model.r5.elements.DocumentReferenceElements
import dev.ohs.fhir.model.r5.elements.DocumentReferenceRelatesToElements
import dev.ohs.fhir.model.r5.elements.DomainResourceElements
import dev.ohs.fhir.model.r5.elements.DosageDoseAndRateElements
import dev.ohs.fhir.model.r5.elements.DosageElements
import dev.ohs.fhir.model.r5.elements.DurationElements
import dev.ohs.fhir.model.r5.elements.ElementDefinitionBaseElements
import dev.ohs.fhir.model.r5.elements.ElementDefinitionBindingAdditionalElements
import dev.ohs.fhir.model.r5.elements.ElementDefinitionBindingElements
import dev.ohs.fhir.model.r5.elements.ElementDefinitionConstraintElements
import dev.ohs.fhir.model.r5.elements.ElementDefinitionElements
import dev.ohs.fhir.model.r5.elements.ElementDefinitionExampleElements
import dev.ohs.fhir.model.r5.elements.ElementDefinitionMappingElements
import dev.ohs.fhir.model.r5.elements.ElementDefinitionSlicingDiscriminatorElements
import dev.ohs.fhir.model.r5.elements.ElementDefinitionSlicingElements
import dev.ohs.fhir.model.r5.elements.ElementDefinitionTypeElements
import dev.ohs.fhir.model.r5.elements.ElementElements
import dev.ohs.fhir.model.r5.elements.EncounterAdmissionElements
import dev.ohs.fhir.model.r5.elements.EncounterDiagnosisElements
import dev.ohs.fhir.model.r5.elements.EncounterElements
import dev.ohs.fhir.model.r5.elements.EncounterHistoryElements
import dev.ohs.fhir.model.r5.elements.EncounterHistoryLocationElements
import dev.ohs.fhir.model.r5.elements.EncounterLocationElements
import dev.ohs.fhir.model.r5.elements.EncounterParticipantElements
import dev.ohs.fhir.model.r5.elements.EncounterReasonElements
import dev.ohs.fhir.model.r5.elements.EndpointElements
import dev.ohs.fhir.model.r5.elements.EndpointPayloadElements
import dev.ohs.fhir.model.r5.elements.EnrollmentRequestElements
import dev.ohs.fhir.model.r5.elements.EnrollmentResponseElements
import dev.ohs.fhir.model.r5.elements.EpisodeOfCareDiagnosisElements
import dev.ohs.fhir.model.r5.elements.EpisodeOfCareElements
import dev.ohs.fhir.model.r5.elements.EpisodeOfCareReasonElements
import dev.ohs.fhir.model.r5.elements.EpisodeOfCareStatusHistoryElements
import dev.ohs.fhir.model.r5.elements.EventDefinitionElements
import dev.ohs.fhir.model.r5.elements.EvidenceCertaintyElements
import dev.ohs.fhir.model.r5.elements.EvidenceElements
import dev.ohs.fhir.model.r5.elements.EvidenceReportElements
import dev.ohs.fhir.model.r5.elements.EvidenceReportRelatesToElements
import dev.ohs.fhir.model.r5.elements.EvidenceReportRelatesToTargetElements
import dev.ohs.fhir.model.r5.elements.EvidenceReportSectionElements
import dev.ohs.fhir.model.r5.elements.EvidenceReportSubjectCharacteristicElements
import dev.ohs.fhir.model.r5.elements.EvidenceReportSubjectElements
import dev.ohs.fhir.model.r5.elements.EvidenceStatisticAttributeEstimateElements
import dev.ohs.fhir.model.r5.elements.EvidenceStatisticElements
import dev.ohs.fhir.model.r5.elements.EvidenceStatisticModelCharacteristicElements
import dev.ohs.fhir.model.r5.elements.EvidenceStatisticModelCharacteristicVariableElements
import dev.ohs.fhir.model.r5.elements.EvidenceStatisticSampleSizeElements
import dev.ohs.fhir.model.r5.elements.EvidenceVariableCategoryElements
import dev.ohs.fhir.model.r5.elements.EvidenceVariableCharacteristicDefinitionByCombinationElements
import dev.ohs.fhir.model.r5.elements.EvidenceVariableCharacteristicDefinitionByTypeAndValueElements
import dev.ohs.fhir.model.r5.elements.EvidenceVariableCharacteristicElements
import dev.ohs.fhir.model.r5.elements.EvidenceVariableCharacteristicTimeFromEventElements
import dev.ohs.fhir.model.r5.elements.EvidenceVariableDefinitionElements
import dev.ohs.fhir.model.r5.elements.EvidenceVariableElements
import dev.ohs.fhir.model.r5.elements.ExampleScenarioActorElements
import dev.ohs.fhir.model.r5.elements.ExampleScenarioElements
import dev.ohs.fhir.model.r5.elements.ExampleScenarioInstanceContainedInstanceElements
import dev.ohs.fhir.model.r5.elements.ExampleScenarioInstanceElements
import dev.ohs.fhir.model.r5.elements.ExampleScenarioInstanceVersionElements
import dev.ohs.fhir.model.r5.elements.ExampleScenarioProcessElements
import dev.ohs.fhir.model.r5.elements.ExampleScenarioProcessStepAlternativeElements
import dev.ohs.fhir.model.r5.elements.ExampleScenarioProcessStepElements
import dev.ohs.fhir.model.r5.elements.ExampleScenarioProcessStepOperationElements
import dev.ohs.fhir.model.r5.elements.ExplanationOfBenefitAccidentElements
import dev.ohs.fhir.model.r5.elements.ExplanationOfBenefitAddItemBodySiteElements
import dev.ohs.fhir.model.r5.elements.ExplanationOfBenefitAddItemDetailElements
import dev.ohs.fhir.model.r5.elements.ExplanationOfBenefitAddItemDetailSubDetailElements
import dev.ohs.fhir.model.r5.elements.ExplanationOfBenefitAddItemElements
import dev.ohs.fhir.model.r5.elements.ExplanationOfBenefitBenefitBalanceElements
import dev.ohs.fhir.model.r5.elements.ExplanationOfBenefitBenefitBalanceFinancialElements
import dev.ohs.fhir.model.r5.elements.ExplanationOfBenefitCareTeamElements
import dev.ohs.fhir.model.r5.elements.ExplanationOfBenefitDiagnosisElements
import dev.ohs.fhir.model.r5.elements.ExplanationOfBenefitElements
import dev.ohs.fhir.model.r5.elements.ExplanationOfBenefitEventElements
import dev.ohs.fhir.model.r5.elements.ExplanationOfBenefitInsuranceElements
import dev.ohs.fhir.model.r5.elements.ExplanationOfBenefitItemAdjudicationElements
import dev.ohs.fhir.model.r5.elements.ExplanationOfBenefitItemBodySiteElements
import dev.ohs.fhir.model.r5.elements.ExplanationOfBenefitItemDetailElements
import dev.ohs.fhir.model.r5.elements.ExplanationOfBenefitItemDetailSubDetailElements
import dev.ohs.fhir.model.r5.elements.ExplanationOfBenefitItemElements
import dev.ohs.fhir.model.r5.elements.ExplanationOfBenefitItemReviewOutcomeElements
import dev.ohs.fhir.model.r5.elements.ExplanationOfBenefitPayeeElements
import dev.ohs.fhir.model.r5.elements.ExplanationOfBenefitPaymentElements
import dev.ohs.fhir.model.r5.elements.ExplanationOfBenefitProcedureElements
import dev.ohs.fhir.model.r5.elements.ExplanationOfBenefitProcessNoteElements
import dev.ohs.fhir.model.r5.elements.ExplanationOfBenefitRelatedElements
import dev.ohs.fhir.model.r5.elements.ExplanationOfBenefitSupportingInfoElements
import dev.ohs.fhir.model.r5.elements.ExplanationOfBenefitTotalElements
import dev.ohs.fhir.model.r5.elements.ExpressionElements
import dev.ohs.fhir.model.r5.elements.ExtendedContactDetailElements
import dev.ohs.fhir.model.r5.elements.ExtensionElements
import dev.ohs.fhir.model.r5.elements.FamilyMemberHistoryConditionElements
import dev.ohs.fhir.model.r5.elements.FamilyMemberHistoryElements
import dev.ohs.fhir.model.r5.elements.FamilyMemberHistoryParticipantElements
import dev.ohs.fhir.model.r5.elements.FamilyMemberHistoryProcedureElements
import dev.ohs.fhir.model.r5.elements.FlagElements
import dev.ohs.fhir.model.r5.elements.FormularyItemElements
import dev.ohs.fhir.model.r5.elements.GenomicStudyAnalysisDeviceElements
import dev.ohs.fhir.model.r5.elements.GenomicStudyAnalysisElements
import dev.ohs.fhir.model.r5.elements.GenomicStudyAnalysisInputElements
import dev.ohs.fhir.model.r5.elements.GenomicStudyAnalysisOutputElements
import dev.ohs.fhir.model.r5.elements.GenomicStudyAnalysisPerformerElements
import dev.ohs.fhir.model.r5.elements.GenomicStudyElements
import dev.ohs.fhir.model.r5.elements.GoalElements
import dev.ohs.fhir.model.r5.elements.GoalTargetElements
import dev.ohs.fhir.model.r5.elements.GraphDefinitionElements
import dev.ohs.fhir.model.r5.elements.GraphDefinitionLinkCompartmentElements
import dev.ohs.fhir.model.r5.elements.GraphDefinitionLinkElements
import dev.ohs.fhir.model.r5.elements.GraphDefinitionNodeElements
import dev.ohs.fhir.model.r5.elements.GroupCharacteristicElements
import dev.ohs.fhir.model.r5.elements.GroupElements
import dev.ohs.fhir.model.r5.elements.GroupMemberElements
import dev.ohs.fhir.model.r5.elements.GuidanceResponseElements
import dev.ohs.fhir.model.r5.elements.HealthcareServiceElements
import dev.ohs.fhir.model.r5.elements.HealthcareServiceEligibilityElements
import dev.ohs.fhir.model.r5.elements.HumanNameElements
import dev.ohs.fhir.model.r5.elements.IdElements
import dev.ohs.fhir.model.r5.elements.IdentifierElements
import dev.ohs.fhir.model.r5.elements.ImagingSelectionElements
import dev.ohs.fhir.model.r5.elements.ImagingSelectionInstanceElements
import dev.ohs.fhir.model.r5.elements.ImagingSelectionInstanceImageRegion2DElements
import dev.ohs.fhir.model.r5.elements.ImagingSelectionInstanceImageRegion3DElements
import dev.ohs.fhir.model.r5.elements.ImagingSelectionPerformerElements
import dev.ohs.fhir.model.r5.elements.ImagingStudyElements
import dev.ohs.fhir.model.r5.elements.ImagingStudySeriesElements
import dev.ohs.fhir.model.r5.elements.ImagingStudySeriesInstanceElements
import dev.ohs.fhir.model.r5.elements.ImagingStudySeriesPerformerElements
import dev.ohs.fhir.model.r5.elements.ImmunizationElements
import dev.ohs.fhir.model.r5.elements.ImmunizationEvaluationElements
import dev.ohs.fhir.model.r5.elements.ImmunizationPerformerElements
import dev.ohs.fhir.model.r5.elements.ImmunizationProgramEligibilityElements
import dev.ohs.fhir.model.r5.elements.ImmunizationProtocolAppliedElements
import dev.ohs.fhir.model.r5.elements.ImmunizationReactionElements
import dev.ohs.fhir.model.r5.elements.ImmunizationRecommendationElements
import dev.ohs.fhir.model.r5.elements.ImmunizationRecommendationRecommendationDateCriterionElements
import dev.ohs.fhir.model.r5.elements.ImmunizationRecommendationRecommendationElements
import dev.ohs.fhir.model.r5.elements.ImplementationGuideDefinitionElements
import dev.ohs.fhir.model.r5.elements.ImplementationGuideDefinitionGroupingElements
import dev.ohs.fhir.model.r5.elements.ImplementationGuideDefinitionPageElements
import dev.ohs.fhir.model.r5.elements.ImplementationGuideDefinitionParameterElements
import dev.ohs.fhir.model.r5.elements.ImplementationGuideDefinitionResourceElements
import dev.ohs.fhir.model.r5.elements.ImplementationGuideDefinitionTemplateElements
import dev.ohs.fhir.model.r5.elements.ImplementationGuideDependsOnElements
import dev.ohs.fhir.model.r5.elements.ImplementationGuideElements
import dev.ohs.fhir.model.r5.elements.ImplementationGuideGlobalElements
import dev.ohs.fhir.model.r5.elements.ImplementationGuideManifestElements
import dev.ohs.fhir.model.r5.elements.ImplementationGuideManifestPageElements
import dev.ohs.fhir.model.r5.elements.ImplementationGuideManifestResourceElements
import dev.ohs.fhir.model.r5.elements.IngredientElements
import dev.ohs.fhir.model.r5.elements.IngredientManufacturerElements
import dev.ohs.fhir.model.r5.elements.IngredientSubstanceElements
import dev.ohs.fhir.model.r5.elements.IngredientSubstanceStrengthElements
import dev.ohs.fhir.model.r5.elements.IngredientSubstanceStrengthReferenceStrengthElements
import dev.ohs.fhir.model.r5.elements.InstantElements
import dev.ohs.fhir.model.r5.elements.InsurancePlanCoverageBenefitElements
import dev.ohs.fhir.model.r5.elements.InsurancePlanCoverageBenefitLimitElements
import dev.ohs.fhir.model.r5.elements.InsurancePlanCoverageElements
import dev.ohs.fhir.model.r5.elements.InsurancePlanElements
import dev.ohs.fhir.model.r5.elements.InsurancePlanPlanElements
import dev.ohs.fhir.model.r5.elements.InsurancePlanPlanGeneralCostElements
import dev.ohs.fhir.model.r5.elements.InsurancePlanPlanSpecificCostBenefitCostElements
import dev.ohs.fhir.model.r5.elements.InsurancePlanPlanSpecificCostBenefitElements
import dev.ohs.fhir.model.r5.elements.InsurancePlanPlanSpecificCostElements
import dev.ohs.fhir.model.r5.elements.Integer64Elements
import dev.ohs.fhir.model.r5.elements.IntegerElements
import dev.ohs.fhir.model.r5.elements.InventoryItemAssociationElements
import dev.ohs.fhir.model.r5.elements.InventoryItemCharacteristicElements
import dev.ohs.fhir.model.r5.elements.InventoryItemDescriptionElements
import dev.ohs.fhir.model.r5.elements.InventoryItemElements
import dev.ohs.fhir.model.r5.elements.InventoryItemInstanceElements
import dev.ohs.fhir.model.r5.elements.InventoryItemNameElements
import dev.ohs.fhir.model.r5.elements.InventoryItemResponsibleOrganizationElements
import dev.ohs.fhir.model.r5.elements.InventoryReportElements
import dev.ohs.fhir.model.r5.elements.InventoryReportInventoryListingElements
import dev.ohs.fhir.model.r5.elements.InventoryReportInventoryListingItemElements
import dev.ohs.fhir.model.r5.elements.InvoiceElements
import dev.ohs.fhir.model.r5.elements.InvoiceLineItemElements
import dev.ohs.fhir.model.r5.elements.InvoiceParticipantElements
import dev.ohs.fhir.model.r5.elements.LibraryElements
import dev.ohs.fhir.model.r5.elements.LinkageElements
import dev.ohs.fhir.model.r5.elements.LinkageItemElements
import dev.ohs.fhir.model.r5.elements.ListElements
import dev.ohs.fhir.model.r5.elements.ListEntryElements
import dev.ohs.fhir.model.r5.elements.LocationElements
import dev.ohs.fhir.model.r5.elements.LocationPositionElements
import dev.ohs.fhir.model.r5.elements.ManufacturedItemDefinitionComponentConstituentElements
import dev.ohs.fhir.model.r5.elements.ManufacturedItemDefinitionComponentElements
import dev.ohs.fhir.model.r5.elements.ManufacturedItemDefinitionElements
import dev.ohs.fhir.model.r5.elements.ManufacturedItemDefinitionPropertyElements
import dev.ohs.fhir.model.r5.elements.MarkdownElements
import dev.ohs.fhir.model.r5.elements.MarketingStatusElements
import dev.ohs.fhir.model.r5.elements.MeasureElements
import dev.ohs.fhir.model.r5.elements.MeasureGroupElements
import dev.ohs.fhir.model.r5.elements.MeasureGroupPopulationElements
import dev.ohs.fhir.model.r5.elements.MeasureGroupStratifierComponentElements
import dev.ohs.fhir.model.r5.elements.MeasureGroupStratifierElements
import dev.ohs.fhir.model.r5.elements.MeasureReportElements
import dev.ohs.fhir.model.r5.elements.MeasureReportGroupElements
import dev.ohs.fhir.model.r5.elements.MeasureReportGroupPopulationElements
import dev.ohs.fhir.model.r5.elements.MeasureReportGroupStratifierElements
import dev.ohs.fhir.model.r5.elements.MeasureReportGroupStratifierStratumComponentElements
import dev.ohs.fhir.model.r5.elements.MeasureReportGroupStratifierStratumElements
import dev.ohs.fhir.model.r5.elements.MeasureReportGroupStratifierStratumPopulationElements
import dev.ohs.fhir.model.r5.elements.MeasureSupplementalDataElements
import dev.ohs.fhir.model.r5.elements.MeasureTermElements
import dev.ohs.fhir.model.r5.elements.MedicationAdministrationDosageElements
import dev.ohs.fhir.model.r5.elements.MedicationAdministrationElements
import dev.ohs.fhir.model.r5.elements.MedicationAdministrationPerformerElements
import dev.ohs.fhir.model.r5.elements.MedicationBatchElements
import dev.ohs.fhir.model.r5.elements.MedicationDispenseElements
import dev.ohs.fhir.model.r5.elements.MedicationDispensePerformerElements
import dev.ohs.fhir.model.r5.elements.MedicationDispenseSubstitutionElements
import dev.ohs.fhir.model.r5.elements.MedicationElements
import dev.ohs.fhir.model.r5.elements.MedicationIngredientElements
import dev.ohs.fhir.model.r5.elements.MedicationKnowledgeCostElements
import dev.ohs.fhir.model.r5.elements.MedicationKnowledgeDefinitionalDrugCharacteristicElements
import dev.ohs.fhir.model.r5.elements.MedicationKnowledgeDefinitionalElements
import dev.ohs.fhir.model.r5.elements.MedicationKnowledgeDefinitionalIngredientElements
import dev.ohs.fhir.model.r5.elements.MedicationKnowledgeElements
import dev.ohs.fhir.model.r5.elements.MedicationKnowledgeIndicationGuidelineDosingGuidelineDosageElements
import dev.ohs.fhir.model.r5.elements.MedicationKnowledgeIndicationGuidelineDosingGuidelineElements
import dev.ohs.fhir.model.r5.elements.MedicationKnowledgeIndicationGuidelineDosingGuidelinePatientCharacteristicElements
import dev.ohs.fhir.model.r5.elements.MedicationKnowledgeIndicationGuidelineElements
import dev.ohs.fhir.model.r5.elements.MedicationKnowledgeMedicineClassificationElements
import dev.ohs.fhir.model.r5.elements.MedicationKnowledgeMonitoringProgramElements
import dev.ohs.fhir.model.r5.elements.MedicationKnowledgeMonographElements
import dev.ohs.fhir.model.r5.elements.MedicationKnowledgePackagingElements
import dev.ohs.fhir.model.r5.elements.MedicationKnowledgeRegulatoryElements
import dev.ohs.fhir.model.r5.elements.MedicationKnowledgeRegulatoryMaxDispenseElements
import dev.ohs.fhir.model.r5.elements.MedicationKnowledgeRegulatorySubstitutionElements
import dev.ohs.fhir.model.r5.elements.MedicationKnowledgeRelatedMedicationKnowledgeElements
import dev.ohs.fhir.model.r5.elements.MedicationKnowledgeStorageGuidelineElements
import dev.ohs.fhir.model.r5.elements.MedicationKnowledgeStorageGuidelineEnvironmentalSettingElements
import dev.ohs.fhir.model.r5.elements.MedicationRequestDispenseRequestElements
import dev.ohs.fhir.model.r5.elements.MedicationRequestDispenseRequestInitialFillElements
import dev.ohs.fhir.model.r5.elements.MedicationRequestElements
import dev.ohs.fhir.model.r5.elements.MedicationRequestSubstitutionElements
import dev.ohs.fhir.model.r5.elements.MedicationStatementAdherenceElements
import dev.ohs.fhir.model.r5.elements.MedicationStatementElements
import dev.ohs.fhir.model.r5.elements.MedicinalProductDefinitionCharacteristicElements
import dev.ohs.fhir.model.r5.elements.MedicinalProductDefinitionContactElements
import dev.ohs.fhir.model.r5.elements.MedicinalProductDefinitionCrossReferenceElements
import dev.ohs.fhir.model.r5.elements.MedicinalProductDefinitionElements
import dev.ohs.fhir.model.r5.elements.MedicinalProductDefinitionNameElements
import dev.ohs.fhir.model.r5.elements.MedicinalProductDefinitionNamePartElements
import dev.ohs.fhir.model.r5.elements.MedicinalProductDefinitionNameUsageElements
import dev.ohs.fhir.model.r5.elements.MedicinalProductDefinitionOperationElements
import dev.ohs.fhir.model.r5.elements.MessageDefinitionAllowedResponseElements
import dev.ohs.fhir.model.r5.elements.MessageDefinitionElements
import dev.ohs.fhir.model.r5.elements.MessageDefinitionFocusElements
import dev.ohs.fhir.model.r5.elements.MessageHeaderDestinationElements
import dev.ohs.fhir.model.r5.elements.MessageHeaderElements
import dev.ohs.fhir.model.r5.elements.MessageHeaderResponseElements
import dev.ohs.fhir.model.r5.elements.MessageHeaderSourceElements
import dev.ohs.fhir.model.r5.elements.MetaElements
import dev.ohs.fhir.model.r5.elements.MolecularSequenceElements
import dev.ohs.fhir.model.r5.elements.MolecularSequenceRelativeEditElements
import dev.ohs.fhir.model.r5.elements.MolecularSequenceRelativeElements
import dev.ohs.fhir.model.r5.elements.MolecularSequenceRelativeStartingSequenceElements
import dev.ohs.fhir.model.r5.elements.MonetaryComponentElements
import dev.ohs.fhir.model.r5.elements.MoneyElements
import dev.ohs.fhir.model.r5.elements.NamingSystemElements
import dev.ohs.fhir.model.r5.elements.NamingSystemUniqueIdElements
import dev.ohs.fhir.model.r5.elements.NarrativeElements
import dev.ohs.fhir.model.r5.elements.NutritionIntakeConsumedItemElements
import dev.ohs.fhir.model.r5.elements.NutritionIntakeElements
import dev.ohs.fhir.model.r5.elements.NutritionIntakeIngredientLabelElements
import dev.ohs.fhir.model.r5.elements.NutritionIntakePerformerElements
import dev.ohs.fhir.model.r5.elements.NutritionOrderElements
import dev.ohs.fhir.model.r5.elements.NutritionOrderEnteralFormulaAdditiveElements
import dev.ohs.fhir.model.r5.elements.NutritionOrderEnteralFormulaAdministrationElements
import dev.ohs.fhir.model.r5.elements.NutritionOrderEnteralFormulaAdministrationScheduleElements
import dev.ohs.fhir.model.r5.elements.NutritionOrderEnteralFormulaElements
import dev.ohs.fhir.model.r5.elements.NutritionOrderOralDietElements
import dev.ohs.fhir.model.r5.elements.NutritionOrderOralDietNutrientElements
import dev.ohs.fhir.model.r5.elements.NutritionOrderOralDietScheduleElements
import dev.ohs.fhir.model.r5.elements.NutritionOrderOralDietTextureElements
import dev.ohs.fhir.model.r5.elements.NutritionOrderSupplementElements
import dev.ohs.fhir.model.r5.elements.NutritionOrderSupplementScheduleElements
import dev.ohs.fhir.model.r5.elements.NutritionProductCharacteristicElements
import dev.ohs.fhir.model.r5.elements.NutritionProductElements
import dev.ohs.fhir.model.r5.elements.NutritionProductIngredientElements
import dev.ohs.fhir.model.r5.elements.NutritionProductInstanceElements
import dev.ohs.fhir.model.r5.elements.NutritionProductNutrientElements
import dev.ohs.fhir.model.r5.elements.ObservationComponentElements
import dev.ohs.fhir.model.r5.elements.ObservationDefinitionComponentElements
import dev.ohs.fhir.model.r5.elements.ObservationDefinitionElements
import dev.ohs.fhir.model.r5.elements.ObservationDefinitionQualifiedValueElements
import dev.ohs.fhir.model.r5.elements.ObservationElements
import dev.ohs.fhir.model.r5.elements.ObservationReferenceRangeElements
import dev.ohs.fhir.model.r5.elements.ObservationTriggeredByElements
import dev.ohs.fhir.model.r5.elements.OidElements
import dev.ohs.fhir.model.r5.elements.OperationDefinitionElements
import dev.ohs.fhir.model.r5.elements.OperationDefinitionOverloadElements
import dev.ohs.fhir.model.r5.elements.OperationDefinitionParameterBindingElements
import dev.ohs.fhir.model.r5.elements.OperationDefinitionParameterElements
import dev.ohs.fhir.model.r5.elements.OperationDefinitionParameterReferencedFromElements
import dev.ohs.fhir.model.r5.elements.OperationOutcomeElements
import dev.ohs.fhir.model.r5.elements.OperationOutcomeIssueElements
import dev.ohs.fhir.model.r5.elements.OrganizationAffiliationElements
import dev.ohs.fhir.model.r5.elements.OrganizationElements
import dev.ohs.fhir.model.r5.elements.OrganizationQualificationElements
import dev.ohs.fhir.model.r5.elements.PackagedProductDefinitionElements
import dev.ohs.fhir.model.r5.elements.PackagedProductDefinitionLegalStatusOfSupplyElements
import dev.ohs.fhir.model.r5.elements.PackagedProductDefinitionPackagingContainedItemElements
import dev.ohs.fhir.model.r5.elements.PackagedProductDefinitionPackagingElements
import dev.ohs.fhir.model.r5.elements.PackagedProductDefinitionPackagingPropertyElements
import dev.ohs.fhir.model.r5.elements.ParameterDefinitionElements
import dev.ohs.fhir.model.r5.elements.ParametersElements
import dev.ohs.fhir.model.r5.elements.ParametersParameterElements
import dev.ohs.fhir.model.r5.elements.PatientCommunicationElements
import dev.ohs.fhir.model.r5.elements.PatientContactElements
import dev.ohs.fhir.model.r5.elements.PatientElements
import dev.ohs.fhir.model.r5.elements.PatientLinkElements
import dev.ohs.fhir.model.r5.elements.PaymentNoticeElements
import dev.ohs.fhir.model.r5.elements.PaymentReconciliationAllocationElements
import dev.ohs.fhir.model.r5.elements.PaymentReconciliationElements
import dev.ohs.fhir.model.r5.elements.PaymentReconciliationProcessNoteElements
import dev.ohs.fhir.model.r5.elements.PeriodElements
import dev.ohs.fhir.model.r5.elements.PermissionElements
import dev.ohs.fhir.model.r5.elements.PermissionJustificationElements
import dev.ohs.fhir.model.r5.elements.PermissionRuleActivityElements
import dev.ohs.fhir.model.r5.elements.PermissionRuleDataElements
import dev.ohs.fhir.model.r5.elements.PermissionRuleDataResourceElements
import dev.ohs.fhir.model.r5.elements.PermissionRuleElements
import dev.ohs.fhir.model.r5.elements.PersonCommunicationElements
import dev.ohs.fhir.model.r5.elements.PersonElements
import dev.ohs.fhir.model.r5.elements.PersonLinkElements
import dev.ohs.fhir.model.r5.elements.PlanDefinitionActionConditionElements
import dev.ohs.fhir.model.r5.elements.PlanDefinitionActionDynamicValueElements
import dev.ohs.fhir.model.r5.elements.PlanDefinitionActionElements
import dev.ohs.fhir.model.r5.elements.PlanDefinitionActionInputElements
import dev.ohs.fhir.model.r5.elements.PlanDefinitionActionOutputElements
import dev.ohs.fhir.model.r5.elements.PlanDefinitionActionParticipantElements
import dev.ohs.fhir.model.r5.elements.PlanDefinitionActionRelatedActionElements
import dev.ohs.fhir.model.r5.elements.PlanDefinitionActorElements
import dev.ohs.fhir.model.r5.elements.PlanDefinitionActorOptionElements
import dev.ohs.fhir.model.r5.elements.PlanDefinitionElements
import dev.ohs.fhir.model.r5.elements.PlanDefinitionGoalElements
import dev.ohs.fhir.model.r5.elements.PlanDefinitionGoalTargetElements
import dev.ohs.fhir.model.r5.elements.PositiveIntElements
import dev.ohs.fhir.model.r5.elements.PractitionerCommunicationElements
import dev.ohs.fhir.model.r5.elements.PractitionerElements
import dev.ohs.fhir.model.r5.elements.PractitionerQualificationElements
import dev.ohs.fhir.model.r5.elements.PractitionerRoleElements
import dev.ohs.fhir.model.r5.elements.PrimitiveTypeElements
import dev.ohs.fhir.model.r5.elements.ProcedureElements
import dev.ohs.fhir.model.r5.elements.ProcedureFocalDeviceElements
import dev.ohs.fhir.model.r5.elements.ProcedurePerformerElements
import dev.ohs.fhir.model.r5.elements.ProductShelfLifeElements
import dev.ohs.fhir.model.r5.elements.ProvenanceAgentElements
import dev.ohs.fhir.model.r5.elements.ProvenanceElements
import dev.ohs.fhir.model.r5.elements.ProvenanceEntityElements
import dev.ohs.fhir.model.r5.elements.QuantityElements
import dev.ohs.fhir.model.r5.elements.QuestionnaireElements
import dev.ohs.fhir.model.r5.elements.QuestionnaireItemAnswerOptionElements
import dev.ohs.fhir.model.r5.elements.QuestionnaireItemElements
import dev.ohs.fhir.model.r5.elements.QuestionnaireItemEnableWhenElements
import dev.ohs.fhir.model.r5.elements.QuestionnaireItemInitialElements
import dev.ohs.fhir.model.r5.elements.QuestionnaireResponseElements
import dev.ohs.fhir.model.r5.elements.QuestionnaireResponseItemAnswerElements
import dev.ohs.fhir.model.r5.elements.QuestionnaireResponseItemElements
import dev.ohs.fhir.model.r5.elements.RangeElements
import dev.ohs.fhir.model.r5.elements.RatioElements
import dev.ohs.fhir.model.r5.elements.RatioRangeElements
import dev.ohs.fhir.model.r5.elements.ReferenceElements
import dev.ohs.fhir.model.r5.elements.RegulatedAuthorizationCaseElements
import dev.ohs.fhir.model.r5.elements.RegulatedAuthorizationElements
import dev.ohs.fhir.model.r5.elements.RelatedArtifactElements
import dev.ohs.fhir.model.r5.elements.RelatedPersonCommunicationElements
import dev.ohs.fhir.model.r5.elements.RelatedPersonElements
import dev.ohs.fhir.model.r5.elements.RequestOrchestrationActionConditionElements
import dev.ohs.fhir.model.r5.elements.RequestOrchestrationActionDynamicValueElements
import dev.ohs.fhir.model.r5.elements.RequestOrchestrationActionElements
import dev.ohs.fhir.model.r5.elements.RequestOrchestrationActionInputElements
import dev.ohs.fhir.model.r5.elements.RequestOrchestrationActionOutputElements
import dev.ohs.fhir.model.r5.elements.RequestOrchestrationActionParticipantElements
import dev.ohs.fhir.model.r5.elements.RequestOrchestrationActionRelatedActionElements
import dev.ohs.fhir.model.r5.elements.RequestOrchestrationElements
import dev.ohs.fhir.model.r5.elements.RequirementsElements
import dev.ohs.fhir.model.r5.elements.RequirementsStatementElements
import dev.ohs.fhir.model.r5.elements.ResearchStudyAssociatedPartyElements
import dev.ohs.fhir.model.r5.elements.ResearchStudyComparisonGroupElements
import dev.ohs.fhir.model.r5.elements.ResearchStudyElements
import dev.ohs.fhir.model.r5.elements.ResearchStudyLabelElements
import dev.ohs.fhir.model.r5.elements.ResearchStudyObjectiveElements
import dev.ohs.fhir.model.r5.elements.ResearchStudyOutcomeMeasureElements
import dev.ohs.fhir.model.r5.elements.ResearchStudyProgressStatusElements
import dev.ohs.fhir.model.r5.elements.ResearchStudyRecruitmentElements
import dev.ohs.fhir.model.r5.elements.ResearchSubjectElements
import dev.ohs.fhir.model.r5.elements.ResearchSubjectProgressElements
import dev.ohs.fhir.model.r5.elements.ResourceElements
import dev.ohs.fhir.model.r5.elements.RiskAssessmentElements
import dev.ohs.fhir.model.r5.elements.RiskAssessmentPredictionElements
import dev.ohs.fhir.model.r5.elements.SampledDataElements
import dev.ohs.fhir.model.r5.elements.ScheduleElements
import dev.ohs.fhir.model.r5.elements.SearchParameterComponentElements
import dev.ohs.fhir.model.r5.elements.SearchParameterElements
import dev.ohs.fhir.model.r5.elements.ServiceRequestElements
import dev.ohs.fhir.model.r5.elements.ServiceRequestOrderDetailElements
import dev.ohs.fhir.model.r5.elements.ServiceRequestOrderDetailParameterElements
import dev.ohs.fhir.model.r5.elements.ServiceRequestPatientInstructionElements
import dev.ohs.fhir.model.r5.elements.SignatureElements
import dev.ohs.fhir.model.r5.elements.SlotElements
import dev.ohs.fhir.model.r5.elements.SpecimenCollectionElements
import dev.ohs.fhir.model.r5.elements.SpecimenContainerElements
import dev.ohs.fhir.model.r5.elements.SpecimenDefinitionElements
import dev.ohs.fhir.model.r5.elements.SpecimenDefinitionTypeTestedContainerAdditiveElements
import dev.ohs.fhir.model.r5.elements.SpecimenDefinitionTypeTestedContainerElements
import dev.ohs.fhir.model.r5.elements.SpecimenDefinitionTypeTestedElements
import dev.ohs.fhir.model.r5.elements.SpecimenDefinitionTypeTestedHandlingElements
import dev.ohs.fhir.model.r5.elements.SpecimenElements
import dev.ohs.fhir.model.r5.elements.SpecimenFeatureElements
import dev.ohs.fhir.model.r5.elements.SpecimenProcessingElements
import dev.ohs.fhir.model.r5.elements.StringElements
import dev.ohs.fhir.model.r5.elements.StructureDefinitionContextElements
import dev.ohs.fhir.model.r5.elements.StructureDefinitionDifferentialElements
import dev.ohs.fhir.model.r5.elements.StructureDefinitionElements
import dev.ohs.fhir.model.r5.elements.StructureDefinitionMappingElements
import dev.ohs.fhir.model.r5.elements.StructureDefinitionSnapshotElements
import dev.ohs.fhir.model.r5.elements.StructureMapConstElements
import dev.ohs.fhir.model.r5.elements.StructureMapElements
import dev.ohs.fhir.model.r5.elements.StructureMapGroupElements
import dev.ohs.fhir.model.r5.elements.StructureMapGroupInputElements
import dev.ohs.fhir.model.r5.elements.StructureMapGroupRuleDependentElements
import dev.ohs.fhir.model.r5.elements.StructureMapGroupRuleElements
import dev.ohs.fhir.model.r5.elements.StructureMapGroupRuleSourceElements
import dev.ohs.fhir.model.r5.elements.StructureMapGroupRuleTargetElements
import dev.ohs.fhir.model.r5.elements.StructureMapGroupRuleTargetParameterElements
import dev.ohs.fhir.model.r5.elements.StructureMapStructureElements
import dev.ohs.fhir.model.r5.elements.SubscriptionElements
import dev.ohs.fhir.model.r5.elements.SubscriptionFilterByElements
import dev.ohs.fhir.model.r5.elements.SubscriptionParameterElements
import dev.ohs.fhir.model.r5.elements.SubscriptionStatusElements
import dev.ohs.fhir.model.r5.elements.SubscriptionStatusNotificationEventElements
import dev.ohs.fhir.model.r5.elements.SubscriptionTopicCanFilterByElements
import dev.ohs.fhir.model.r5.elements.SubscriptionTopicElements
import dev.ohs.fhir.model.r5.elements.SubscriptionTopicEventTriggerElements
import dev.ohs.fhir.model.r5.elements.SubscriptionTopicNotificationShapeElements
import dev.ohs.fhir.model.r5.elements.SubscriptionTopicResourceTriggerElements
import dev.ohs.fhir.model.r5.elements.SubscriptionTopicResourceTriggerQueryCriteriaElements
import dev.ohs.fhir.model.r5.elements.SubstanceDefinitionCharacterizationElements
import dev.ohs.fhir.model.r5.elements.SubstanceDefinitionCodeElements
import dev.ohs.fhir.model.r5.elements.SubstanceDefinitionElements
import dev.ohs.fhir.model.r5.elements.SubstanceDefinitionMoietyElements
import dev.ohs.fhir.model.r5.elements.SubstanceDefinitionMolecularWeightElements
import dev.ohs.fhir.model.r5.elements.SubstanceDefinitionNameElements
import dev.ohs.fhir.model.r5.elements.SubstanceDefinitionNameOfficialElements
import dev.ohs.fhir.model.r5.elements.SubstanceDefinitionPropertyElements
import dev.ohs.fhir.model.r5.elements.SubstanceDefinitionRelationshipElements
import dev.ohs.fhir.model.r5.elements.SubstanceDefinitionSourceMaterialElements
import dev.ohs.fhir.model.r5.elements.SubstanceDefinitionStructureElements
import dev.ohs.fhir.model.r5.elements.SubstanceDefinitionStructureRepresentationElements
import dev.ohs.fhir.model.r5.elements.SubstanceElements
import dev.ohs.fhir.model.r5.elements.SubstanceIngredientElements
import dev.ohs.fhir.model.r5.elements.SubstanceNucleicAcidElements
import dev.ohs.fhir.model.r5.elements.SubstanceNucleicAcidSubunitElements
import dev.ohs.fhir.model.r5.elements.SubstanceNucleicAcidSubunitLinkageElements
import dev.ohs.fhir.model.r5.elements.SubstanceNucleicAcidSubunitSugarElements
import dev.ohs.fhir.model.r5.elements.SubstancePolymerElements
import dev.ohs.fhir.model.r5.elements.SubstancePolymerMonomerSetElements
import dev.ohs.fhir.model.r5.elements.SubstancePolymerMonomerSetStartingMaterialElements
import dev.ohs.fhir.model.r5.elements.SubstancePolymerRepeatElements
import dev.ohs.fhir.model.r5.elements.SubstancePolymerRepeatRepeatUnitDegreeOfPolymerisationElements
import dev.ohs.fhir.model.r5.elements.SubstancePolymerRepeatRepeatUnitElements
import dev.ohs.fhir.model.r5.elements.SubstancePolymerRepeatRepeatUnitStructuralRepresentationElements
import dev.ohs.fhir.model.r5.elements.SubstanceProteinElements
import dev.ohs.fhir.model.r5.elements.SubstanceProteinSubunitElements
import dev.ohs.fhir.model.r5.elements.SubstanceReferenceInformationElements
import dev.ohs.fhir.model.r5.elements.SubstanceReferenceInformationGeneElementElements
import dev.ohs.fhir.model.r5.elements.SubstanceReferenceInformationGeneElements
import dev.ohs.fhir.model.r5.elements.SubstanceReferenceInformationTargetElements
import dev.ohs.fhir.model.r5.elements.SubstanceSourceMaterialElements
import dev.ohs.fhir.model.r5.elements.SubstanceSourceMaterialFractionDescriptionElements
import dev.ohs.fhir.model.r5.elements.SubstanceSourceMaterialOrganismAuthorElements
import dev.ohs.fhir.model.r5.elements.SubstanceSourceMaterialOrganismElements
import dev.ohs.fhir.model.r5.elements.SubstanceSourceMaterialOrganismHybridElements
import dev.ohs.fhir.model.r5.elements.SubstanceSourceMaterialOrganismOrganismGeneralElements
import dev.ohs.fhir.model.r5.elements.SubstanceSourceMaterialPartDescriptionElements
import dev.ohs.fhir.model.r5.elements.SupplyDeliveryElements
import dev.ohs.fhir.model.r5.elements.SupplyDeliverySuppliedItemElements
import dev.ohs.fhir.model.r5.elements.SupplyRequestElements
import dev.ohs.fhir.model.r5.elements.SupplyRequestParameterElements
import dev.ohs.fhir.model.r5.elements.TaskElements
import dev.ohs.fhir.model.r5.elements.TaskInputElements
import dev.ohs.fhir.model.r5.elements.TaskOutputElements
import dev.ohs.fhir.model.r5.elements.TaskPerformerElements
import dev.ohs.fhir.model.r5.elements.TaskRestrictionElements
import dev.ohs.fhir.model.r5.elements.TerminologyCapabilitiesClosureElements
import dev.ohs.fhir.model.r5.elements.TerminologyCapabilitiesCodeSystemElements
import dev.ohs.fhir.model.r5.elements.TerminologyCapabilitiesCodeSystemVersionElements
import dev.ohs.fhir.model.r5.elements.TerminologyCapabilitiesCodeSystemVersionFilterElements
import dev.ohs.fhir.model.r5.elements.TerminologyCapabilitiesElements
import dev.ohs.fhir.model.r5.elements.TerminologyCapabilitiesExpansionElements
import dev.ohs.fhir.model.r5.elements.TerminologyCapabilitiesExpansionParameterElements
import dev.ohs.fhir.model.r5.elements.TerminologyCapabilitiesImplementationElements
import dev.ohs.fhir.model.r5.elements.TerminologyCapabilitiesSoftwareElements
import dev.ohs.fhir.model.r5.elements.TerminologyCapabilitiesTranslationElements
import dev.ohs.fhir.model.r5.elements.TerminologyCapabilitiesValidateCodeElements
import dev.ohs.fhir.model.r5.elements.TestPlanDependencyElements
import dev.ohs.fhir.model.r5.elements.TestPlanElements
import dev.ohs.fhir.model.r5.elements.TestPlanTestCaseAssertionElements
import dev.ohs.fhir.model.r5.elements.TestPlanTestCaseDependencyElements
import dev.ohs.fhir.model.r5.elements.TestPlanTestCaseElements
import dev.ohs.fhir.model.r5.elements.TestPlanTestCaseTestDataElements
import dev.ohs.fhir.model.r5.elements.TestPlanTestCaseTestRunElements
import dev.ohs.fhir.model.r5.elements.TestPlanTestCaseTestRunScriptElements
import dev.ohs.fhir.model.r5.elements.TestReportElements
import dev.ohs.fhir.model.r5.elements.TestReportParticipantElements
import dev.ohs.fhir.model.r5.elements.TestReportSetupActionAssertElements
import dev.ohs.fhir.model.r5.elements.TestReportSetupActionAssertRequirementElements
import dev.ohs.fhir.model.r5.elements.TestReportSetupActionElements
import dev.ohs.fhir.model.r5.elements.TestReportSetupActionOperationElements
import dev.ohs.fhir.model.r5.elements.TestReportSetupElements
import dev.ohs.fhir.model.r5.elements.TestReportTeardownActionElements
import dev.ohs.fhir.model.r5.elements.TestReportTeardownElements
import dev.ohs.fhir.model.r5.elements.TestReportTestActionElements
import dev.ohs.fhir.model.r5.elements.TestReportTestElements
import dev.ohs.fhir.model.r5.elements.TestScriptDestinationElements
import dev.ohs.fhir.model.r5.elements.TestScriptElements
import dev.ohs.fhir.model.r5.elements.TestScriptFixtureElements
import dev.ohs.fhir.model.r5.elements.TestScriptMetadataCapabilityElements
import dev.ohs.fhir.model.r5.elements.TestScriptMetadataElements
import dev.ohs.fhir.model.r5.elements.TestScriptMetadataLinkElements
import dev.ohs.fhir.model.r5.elements.TestScriptOriginElements
import dev.ohs.fhir.model.r5.elements.TestScriptScopeElements
import dev.ohs.fhir.model.r5.elements.TestScriptSetupActionAssertElements
import dev.ohs.fhir.model.r5.elements.TestScriptSetupActionAssertRequirementElements
import dev.ohs.fhir.model.r5.elements.TestScriptSetupActionElements
import dev.ohs.fhir.model.r5.elements.TestScriptSetupActionOperationElements
import dev.ohs.fhir.model.r5.elements.TestScriptSetupActionOperationRequestHeaderElements
import dev.ohs.fhir.model.r5.elements.TestScriptSetupElements
import dev.ohs.fhir.model.r5.elements.TestScriptTeardownActionElements
import dev.ohs.fhir.model.r5.elements.TestScriptTeardownElements
import dev.ohs.fhir.model.r5.elements.TestScriptTestActionElements
import dev.ohs.fhir.model.r5.elements.TestScriptTestElements
import dev.ohs.fhir.model.r5.elements.TestScriptVariableElements
import dev.ohs.fhir.model.r5.elements.TimeElements
import dev.ohs.fhir.model.r5.elements.TimingElements
import dev.ohs.fhir.model.r5.elements.TimingRepeatElements
import dev.ohs.fhir.model.r5.elements.TransportElements
import dev.ohs.fhir.model.r5.elements.TransportInputElements
import dev.ohs.fhir.model.r5.elements.TransportOutputElements
import dev.ohs.fhir.model.r5.elements.TransportRestrictionElements
import dev.ohs.fhir.model.r5.elements.TriggerDefinitionElements
import dev.ohs.fhir.model.r5.elements.UnsignedIntElements
import dev.ohs.fhir.model.r5.elements.UriElements
import dev.ohs.fhir.model.r5.elements.UrlElements
import dev.ohs.fhir.model.r5.elements.UsageContextElements
import dev.ohs.fhir.model.r5.elements.UuidElements
import dev.ohs.fhir.model.r5.elements.ValueSetComposeElements
import dev.ohs.fhir.model.r5.elements.ValueSetComposeIncludeConceptDesignationElements
import dev.ohs.fhir.model.r5.elements.ValueSetComposeIncludeConceptElements
import dev.ohs.fhir.model.r5.elements.ValueSetComposeIncludeElements
import dev.ohs.fhir.model.r5.elements.ValueSetComposeIncludeFilterElements
import dev.ohs.fhir.model.r5.elements.ValueSetElements
import dev.ohs.fhir.model.r5.elements.ValueSetExpansionContainsElements
import dev.ohs.fhir.model.r5.elements.ValueSetExpansionContainsPropertyElements
import dev.ohs.fhir.model.r5.elements.ValueSetExpansionContainsPropertySubPropertyElements
import dev.ohs.fhir.model.r5.elements.ValueSetExpansionElements
import dev.ohs.fhir.model.r5.elements.ValueSetExpansionParameterElements
import dev.ohs.fhir.model.r5.elements.ValueSetExpansionPropertyElements
import dev.ohs.fhir.model.r5.elements.ValueSetScopeElements
import dev.ohs.fhir.model.r5.elements.VerificationResultAttestationElements
import dev.ohs.fhir.model.r5.elements.VerificationResultElements
import dev.ohs.fhir.model.r5.elements.VerificationResultPrimarySourceElements
import dev.ohs.fhir.model.r5.elements.VerificationResultValidatorElements
import dev.ohs.fhir.model.r5.elements.VirtualServiceDetailElements
import dev.ohs.fhir.model.r5.elements.VisionPrescriptionElements
import dev.ohs.fhir.model.r5.elements.VisionPrescriptionLensSpecificationElements
import dev.ohs.fhir.model.r5.elements.VisionPrescriptionLensSpecificationPrismElements
import dev.ohs.fhir.model.r5.elements.XhtmlElements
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
  put(Account.Balance::class, AccountBalanceElements)
  put(Account.Coverage::class, AccountCoverageElements)
  put(Account.Diagnosis::class, AccountDiagnosisElements)
  put(Account.Guarantor::class, AccountGuarantorElements)
  put(Account.Procedure::class, AccountProcedureElements)
  put(Account.RelatedAccount::class, AccountRelatedAccountElements)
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
  put(AdverseEvent.ContributingFactor::class, AdverseEventContributingFactorElements)
  put(AdverseEvent.MitigatingAction::class, AdverseEventMitigatingActionElements)
  put(AdverseEvent.Participant::class, AdverseEventParticipantElements)
  put(AdverseEvent.PreventiveAction::class, AdverseEventPreventiveActionElements)
  put(AdverseEvent.SupportingInfo::class, AdverseEventSupportingInfoElements)
  put(AdverseEvent.SuspectEntity::class, AdverseEventSuspectEntityElements)
  put(AdverseEvent.SuspectEntity.Causality::class, AdverseEventSuspectEntityCausalityElements)
  put(AllergyIntolerance.Participant::class, AllergyIntoleranceParticipantElements)
  put(AllergyIntolerance.Reaction::class, AllergyIntoleranceReactionElements)
  put(Appointment.Participant::class, AppointmentParticipantElements)
  put(Appointment.RecurrenceTemplate::class, AppointmentRecurrenceTemplateElements)
  put(
    Appointment.RecurrenceTemplate.MonthlyTemplate::class,
    AppointmentRecurrenceTemplateMonthlyTemplateElements,
  )
  put(
    Appointment.RecurrenceTemplate.WeeklyTemplate::class,
    AppointmentRecurrenceTemplateWeeklyTemplateElements,
  )
  put(
    Appointment.RecurrenceTemplate.YearlyTemplate::class,
    AppointmentRecurrenceTemplateYearlyTemplateElements,
  )
  put(ArtifactAssessment.Content::class, ArtifactAssessmentContentElements)
  put(AuditEvent.Agent::class, AuditEventAgentElements)
  put(AuditEvent.Entity::class, AuditEventEntityElements)
  put(AuditEvent.Entity.Detail::class, AuditEventEntityDetailElements)
  put(AuditEvent.Outcome::class, AuditEventOutcomeElements)
  put(AuditEvent.Source::class, AuditEventSourceElements)
  put(Availability.AvailableTime::class, AvailabilityAvailableTimeElements)
  put(Availability.NotAvailableTime::class, AvailabilityNotAvailableTimeElements)
  put(BiologicallyDerivedProduct.Collection::class, BiologicallyDerivedProductCollectionElements)
  put(BiologicallyDerivedProduct.Property::class, BiologicallyDerivedProductPropertyElements)
  put(
    BiologicallyDerivedProductDispense.Performer::class,
    BiologicallyDerivedProductDispensePerformerElements,
  )
  put(BodyStructure.IncludedStructure::class, BodyStructureIncludedStructureElements)
  put(
    BodyStructure.IncludedStructure.BodyLandmarkOrientation::class,
    BodyStructureIncludedStructureBodyLandmarkOrientationElements,
  )
  put(
    BodyStructure.IncludedStructure.BodyLandmarkOrientation.DistanceFromLandmark::class,
    BodyStructureIncludedStructureBodyLandmarkOrientationDistanceFromLandmarkElements,
  )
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
  put(CareTeam.Participant::class, CareTeamParticipantElements)
  put(ChargeItem.Performer::class, ChargeItemPerformerElements)
  put(ChargeItemDefinition.Applicability::class, ChargeItemDefinitionApplicabilityElements)
  put(ChargeItemDefinition.PropertyGroup::class, ChargeItemDefinitionPropertyGroupElements)
  put(Citation.CitedArtifact::class, CitationCitedArtifactElements)
  put(Citation.CitedArtifact.Abstract::class, CitationCitedArtifactAbstractElements)
  put(Citation.CitedArtifact.Classification::class, CitationCitedArtifactClassificationElements)
  put(Citation.CitedArtifact.Contributorship::class, CitationCitedArtifactContributorshipElements)
  put(
    Citation.CitedArtifact.Contributorship.Entry::class,
    CitationCitedArtifactContributorshipEntryElements,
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
    Citation.CitedArtifact.PublicationForm.PublishedIn::class,
    CitationCitedArtifactPublicationFormPublishedInElements,
  )
  put(Citation.CitedArtifact.RelatesTo::class, CitationCitedArtifactRelatesToElements)
  put(Citation.CitedArtifact.StatusDate::class, CitationCitedArtifactStatusDateElements)
  put(Citation.CitedArtifact.Title::class, CitationCitedArtifactTitleElements)
  put(Citation.CitedArtifact.Version::class, CitationCitedArtifactVersionElements)
  put(Citation.CitedArtifact.WebLocation::class, CitationCitedArtifactWebLocationElements)
  put(Citation.Classification::class, CitationClassificationElements)
  put(Citation.StatusDate::class, CitationStatusDateElements)
  put(Citation.Summary::class, CitationSummaryElements)
  put(Claim.Accident::class, ClaimAccidentElements)
  put(Claim.CareTeam::class, ClaimCareTeamElements)
  put(Claim.Diagnosis::class, ClaimDiagnosisElements)
  put(Claim.Event::class, ClaimEventElements)
  put(Claim.Insurance::class, ClaimInsuranceElements)
  put(Claim.Item::class, ClaimItemElements)
  put(Claim.Item.BodySite::class, ClaimItemBodySiteElements)
  put(Claim.Item.Detail::class, ClaimItemDetailElements)
  put(Claim.Item.Detail.SubDetail::class, ClaimItemDetailSubDetailElements)
  put(Claim.Payee::class, ClaimPayeeElements)
  put(Claim.Procedure::class, ClaimProcedureElements)
  put(Claim.Related::class, ClaimRelatedElements)
  put(Claim.SupportingInfo::class, ClaimSupportingInfoElements)
  put(ClaimResponse.AddItem::class, ClaimResponseAddItemElements)
  put(ClaimResponse.AddItem.BodySite::class, ClaimResponseAddItemBodySiteElements)
  put(ClaimResponse.AddItem.Detail::class, ClaimResponseAddItemDetailElements)
  put(ClaimResponse.AddItem.Detail.SubDetail::class, ClaimResponseAddItemDetailSubDetailElements)
  put(ClaimResponse.Error::class, ClaimResponseErrorElements)
  put(ClaimResponse.Event::class, ClaimResponseEventElements)
  put(ClaimResponse.Insurance::class, ClaimResponseInsuranceElements)
  put(ClaimResponse.Item::class, ClaimResponseItemElements)
  put(ClaimResponse.Item.Adjudication::class, ClaimResponseItemAdjudicationElements)
  put(ClaimResponse.Item.Detail::class, ClaimResponseItemDetailElements)
  put(ClaimResponse.Item.Detail.SubDetail::class, ClaimResponseItemDetailSubDetailElements)
  put(ClaimResponse.Item.ReviewOutcome::class, ClaimResponseItemReviewOutcomeElements)
  put(ClaimResponse.Payment::class, ClaimResponsePaymentElements)
  put(ClaimResponse.ProcessNote::class, ClaimResponseProcessNoteElements)
  put(ClaimResponse.Total::class, ClaimResponseTotalElements)
  put(ClinicalImpression.Finding::class, ClinicalImpressionFindingElements)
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
  put(Composition.Section::class, CompositionSectionElements)
  put(ConceptMap.AdditionalAttribute::class, ConceptMapAdditionalAttributeElements)
  put(ConceptMap.Group::class, ConceptMapGroupElements)
  put(ConceptMap.Group.Element::class, ConceptMapGroupElementElements)
  put(ConceptMap.Group.Element.Target::class, ConceptMapGroupElementTargetElements)
  put(
    ConceptMap.Group.Element.Target.DependsOn::class,
    ConceptMapGroupElementTargetDependsOnElements,
  )
  put(ConceptMap.Group.Element.Target.Property::class, ConceptMapGroupElementTargetPropertyElements)
  put(ConceptMap.Group.Unmapped::class, ConceptMapGroupUnmappedElements)
  put(ConceptMap.Property::class, ConceptMapPropertyElements)
  put(Condition.Participant::class, ConditionParticipantElements)
  put(Condition.Stage::class, ConditionStageElements)
  put(ConditionDefinition.Medication::class, ConditionDefinitionMedicationElements)
  put(ConditionDefinition.Observation::class, ConditionDefinitionObservationElements)
  put(ConditionDefinition.Plan::class, ConditionDefinitionPlanElements)
  put(ConditionDefinition.Precondition::class, ConditionDefinitionPreconditionElements)
  put(ConditionDefinition.Questionnaire::class, ConditionDefinitionQuestionnaireElements)
  put(Consent.PolicyBasis::class, ConsentPolicyBasisElements)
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
  put(Coverage.PaymentBy::class, CoveragePaymentByElements)
  put(CoverageEligibilityRequest.Event::class, CoverageEligibilityRequestEventElements)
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
  put(CoverageEligibilityResponse.Event::class, CoverageEligibilityResponseEventElements)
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
  put(DataRequirement.ValueFilter::class, DataRequirementValueFilterElements)
  put(DetectedIssue.Evidence::class, DetectedIssueEvidenceElements)
  put(DetectedIssue.Mitigation::class, DetectedIssueMitigationElements)
  put(Device.ConformsTo::class, DeviceConformsToElements)
  put(Device.Name::class, DeviceNameElements)
  put(Device.Property::class, DevicePropertyElements)
  put(Device.UdiCarrier::class, DeviceUdiCarrierElements)
  put(Device.Version::class, DeviceVersionElements)
  put(DeviceAssociation.Operation::class, DeviceAssociationOperationElements)
  put(DeviceDefinition.ChargeItem::class, DeviceDefinitionChargeItemElements)
  put(DeviceDefinition.Classification::class, DeviceDefinitionClassificationElements)
  put(DeviceDefinition.ConformsTo::class, DeviceDefinitionConformsToElements)
  put(DeviceDefinition.CorrectiveAction::class, DeviceDefinitionCorrectiveActionElements)
  put(DeviceDefinition.DeviceName::class, DeviceDefinitionDeviceNameElements)
  put(DeviceDefinition.Guideline::class, DeviceDefinitionGuidelineElements)
  put(DeviceDefinition.HasPart::class, DeviceDefinitionHasPartElements)
  put(DeviceDefinition.Link::class, DeviceDefinitionLinkElements)
  put(DeviceDefinition.Material::class, DeviceDefinitionMaterialElements)
  put(DeviceDefinition.Packaging::class, DeviceDefinitionPackagingElements)
  put(DeviceDefinition.Packaging.Distributor::class, DeviceDefinitionPackagingDistributorElements)
  put(DeviceDefinition.Property::class, DeviceDefinitionPropertyElements)
  put(DeviceDefinition.RegulatoryIdentifier::class, DeviceDefinitionRegulatoryIdentifierElements)
  put(DeviceDefinition.UdiDeviceIdentifier::class, DeviceDefinitionUdiDeviceIdentifierElements)
  put(
    DeviceDefinition.UdiDeviceIdentifier.MarketDistribution::class,
    DeviceDefinitionUdiDeviceIdentifierMarketDistributionElements,
  )
  put(DeviceDefinition.Version::class, DeviceDefinitionVersionElements)
  put(DeviceDispense.Performer::class, DeviceDispensePerformerElements)
  put(DeviceMetric.Calibration::class, DeviceMetricCalibrationElements)
  put(DeviceRequest.Parameter::class, DeviceRequestParameterElements)
  put(DeviceUsage.Adherence::class, DeviceUsageAdherenceElements)
  put(DiagnosticReport.Media::class, DiagnosticReportMediaElements)
  put(DiagnosticReport.SupportingInfo::class, DiagnosticReportSupportingInfoElements)
  put(DocumentReference.Attester::class, DocumentReferenceAttesterElements)
  put(DocumentReference.Content::class, DocumentReferenceContentElements)
  put(DocumentReference.Content.Profile::class, DocumentReferenceContentProfileElements)
  put(DocumentReference.RelatesTo::class, DocumentReferenceRelatesToElements)
  put(Dosage.DoseAndRate::class, DosageDoseAndRateElements)
  put(ElementDefinition.Base::class, ElementDefinitionBaseElements)
  put(ElementDefinition.Binding::class, ElementDefinitionBindingElements)
  put(ElementDefinition.Binding.Additional::class, ElementDefinitionBindingAdditionalElements)
  put(ElementDefinition.Constraint::class, ElementDefinitionConstraintElements)
  put(ElementDefinition.Example::class, ElementDefinitionExampleElements)
  put(ElementDefinition.Mapping::class, ElementDefinitionMappingElements)
  put(ElementDefinition.Slicing::class, ElementDefinitionSlicingElements)
  put(ElementDefinition.Slicing.Discriminator::class, ElementDefinitionSlicingDiscriminatorElements)
  put(ElementDefinition.Type::class, ElementDefinitionTypeElements)
  put(Encounter.Admission::class, EncounterAdmissionElements)
  put(Encounter.Diagnosis::class, EncounterDiagnosisElements)
  put(Encounter.Location::class, EncounterLocationElements)
  put(Encounter.Participant::class, EncounterParticipantElements)
  put(Encounter.Reason::class, EncounterReasonElements)
  put(EncounterHistory.Location::class, EncounterHistoryLocationElements)
  put(Endpoint.Payload::class, EndpointPayloadElements)
  put(EpisodeOfCare.Diagnosis::class, EpisodeOfCareDiagnosisElements)
  put(EpisodeOfCare.Reason::class, EpisodeOfCareReasonElements)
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
  put(EvidenceReport.RelatesTo.Target::class, EvidenceReportRelatesToTargetElements)
  put(EvidenceReport.Section::class, EvidenceReportSectionElements)
  put(EvidenceReport.Subject::class, EvidenceReportSubjectElements)
  put(EvidenceReport.Subject.Characteristic::class, EvidenceReportSubjectCharacteristicElements)
  put(EvidenceVariable.Category::class, EvidenceVariableCategoryElements)
  put(EvidenceVariable.Characteristic::class, EvidenceVariableCharacteristicElements)
  put(
    EvidenceVariable.Characteristic.DefinitionByCombination::class,
    EvidenceVariableCharacteristicDefinitionByCombinationElements,
  )
  put(
    EvidenceVariable.Characteristic.DefinitionByTypeAndValue::class,
    EvidenceVariableCharacteristicDefinitionByTypeAndValueElements,
  )
  put(
    EvidenceVariable.Characteristic.TimeFromEvent::class,
    EvidenceVariableCharacteristicTimeFromEventElements,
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
  put(ExplanationOfBenefit.AddItem.BodySite::class, ExplanationOfBenefitAddItemBodySiteElements)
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
  put(ExplanationOfBenefit.Event::class, ExplanationOfBenefitEventElements)
  put(ExplanationOfBenefit.Insurance::class, ExplanationOfBenefitInsuranceElements)
  put(ExplanationOfBenefit.Item::class, ExplanationOfBenefitItemElements)
  put(ExplanationOfBenefit.Item.Adjudication::class, ExplanationOfBenefitItemAdjudicationElements)
  put(ExplanationOfBenefit.Item.BodySite::class, ExplanationOfBenefitItemBodySiteElements)
  put(ExplanationOfBenefit.Item.Detail::class, ExplanationOfBenefitItemDetailElements)
  put(
    ExplanationOfBenefit.Item.Detail.SubDetail::class,
    ExplanationOfBenefitItemDetailSubDetailElements,
  )
  put(ExplanationOfBenefit.Item.ReviewOutcome::class, ExplanationOfBenefitItemReviewOutcomeElements)
  put(ExplanationOfBenefit.Payee::class, ExplanationOfBenefitPayeeElements)
  put(ExplanationOfBenefit.Payment::class, ExplanationOfBenefitPaymentElements)
  put(ExplanationOfBenefit.Procedure::class, ExplanationOfBenefitProcedureElements)
  put(ExplanationOfBenefit.ProcessNote::class, ExplanationOfBenefitProcessNoteElements)
  put(ExplanationOfBenefit.Related::class, ExplanationOfBenefitRelatedElements)
  put(ExplanationOfBenefit.SupportingInfo::class, ExplanationOfBenefitSupportingInfoElements)
  put(ExplanationOfBenefit.Total::class, ExplanationOfBenefitTotalElements)
  put(FamilyMemberHistory.Condition::class, FamilyMemberHistoryConditionElements)
  put(FamilyMemberHistory.Participant::class, FamilyMemberHistoryParticipantElements)
  put(FamilyMemberHistory.Procedure::class, FamilyMemberHistoryProcedureElements)
  put(GenomicStudy.Analysis::class, GenomicStudyAnalysisElements)
  put(GenomicStudy.Analysis.Device::class, GenomicStudyAnalysisDeviceElements)
  put(GenomicStudy.Analysis.Input::class, GenomicStudyAnalysisInputElements)
  put(GenomicStudy.Analysis.Output::class, GenomicStudyAnalysisOutputElements)
  put(GenomicStudy.Analysis.Performer::class, GenomicStudyAnalysisPerformerElements)
  put(Goal.Target::class, GoalTargetElements)
  put(GraphDefinition.Link::class, GraphDefinitionLinkElements)
  put(GraphDefinition.Link.Compartment::class, GraphDefinitionLinkCompartmentElements)
  put(GraphDefinition.Node::class, GraphDefinitionNodeElements)
  put(Group.Characteristic::class, GroupCharacteristicElements)
  put(Group.Member::class, GroupMemberElements)
  put(HealthcareService.Eligibility::class, HealthcareServiceEligibilityElements)
  put(ImagingSelection.Instance::class, ImagingSelectionInstanceElements)
  put(ImagingSelection.Instance.ImageRegion2D::class, ImagingSelectionInstanceImageRegion2DElements)
  put(ImagingSelection.Instance.ImageRegion3D::class, ImagingSelectionInstanceImageRegion3DElements)
  put(ImagingSelection.Performer::class, ImagingSelectionPerformerElements)
  put(ImagingStudy.Series::class, ImagingStudySeriesElements)
  put(ImagingStudy.Series.Instance::class, ImagingStudySeriesInstanceElements)
  put(ImagingStudy.Series.Performer::class, ImagingStudySeriesPerformerElements)
  put(Immunization.Performer::class, ImmunizationPerformerElements)
  put(Immunization.ProgramEligibility::class, ImmunizationProgramEligibilityElements)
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
  put(InventoryItem.Association::class, InventoryItemAssociationElements)
  put(InventoryItem.Characteristic::class, InventoryItemCharacteristicElements)
  put(InventoryItem.Description::class, InventoryItemDescriptionElements)
  put(InventoryItem.Instance::class, InventoryItemInstanceElements)
  put(InventoryItem.Name::class, InventoryItemNameElements)
  put(InventoryItem.ResponsibleOrganization::class, InventoryItemResponsibleOrganizationElements)
  put(InventoryReport.InventoryListing::class, InventoryReportInventoryListingElements)
  put(InventoryReport.InventoryListing.Item::class, InventoryReportInventoryListingItemElements)
  put(Invoice.LineItem::class, InvoiceLineItemElements)
  put(Invoice.Participant::class, InvoiceParticipantElements)
  put(Linkage.Item::class, LinkageItemElements)
  put(List.Entry::class, ListEntryElements)
  put(Location.Position::class, LocationPositionElements)
  put(ManufacturedItemDefinition.Component::class, ManufacturedItemDefinitionComponentElements)
  put(
    ManufacturedItemDefinition.Component.Constituent::class,
    ManufacturedItemDefinitionComponentConstituentElements,
  )
  put(ManufacturedItemDefinition.Property::class, ManufacturedItemDefinitionPropertyElements)
  put(Measure.Group::class, MeasureGroupElements)
  put(Measure.Group.Population::class, MeasureGroupPopulationElements)
  put(Measure.Group.Stratifier::class, MeasureGroupStratifierElements)
  put(Measure.Group.Stratifier.Component::class, MeasureGroupStratifierComponentElements)
  put(Measure.SupplementalData::class, MeasureSupplementalDataElements)
  put(Measure.Term::class, MeasureTermElements)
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
  put(MedicationKnowledge.Cost::class, MedicationKnowledgeCostElements)
  put(MedicationKnowledge.Definitional::class, MedicationKnowledgeDefinitionalElements)
  put(
    MedicationKnowledge.Definitional.DrugCharacteristic::class,
    MedicationKnowledgeDefinitionalDrugCharacteristicElements,
  )
  put(
    MedicationKnowledge.Definitional.Ingredient::class,
    MedicationKnowledgeDefinitionalIngredientElements,
  )
  put(
    MedicationKnowledge.IndicationGuideline::class,
    MedicationKnowledgeIndicationGuidelineElements,
  )
  put(
    MedicationKnowledge.IndicationGuideline.DosingGuideline::class,
    MedicationKnowledgeIndicationGuidelineDosingGuidelineElements,
  )
  put(
    MedicationKnowledge.IndicationGuideline.DosingGuideline.Dosage::class,
    MedicationKnowledgeIndicationGuidelineDosingGuidelineDosageElements,
  )
  put(
    MedicationKnowledge.IndicationGuideline.DosingGuideline.PatientCharacteristic::class,
    MedicationKnowledgeIndicationGuidelineDosingGuidelinePatientCharacteristicElements,
  )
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
  put(
    MedicationKnowledge.Regulatory.Substitution::class,
    MedicationKnowledgeRegulatorySubstitutionElements,
  )
  put(
    MedicationKnowledge.RelatedMedicationKnowledge::class,
    MedicationKnowledgeRelatedMedicationKnowledgeElements,
  )
  put(MedicationKnowledge.StorageGuideline::class, MedicationKnowledgeStorageGuidelineElements)
  put(
    MedicationKnowledge.StorageGuideline.EnvironmentalSetting::class,
    MedicationKnowledgeStorageGuidelineEnvironmentalSettingElements,
  )
  put(MedicationRequest.DispenseRequest::class, MedicationRequestDispenseRequestElements)
  put(
    MedicationRequest.DispenseRequest.InitialFill::class,
    MedicationRequestDispenseRequestInitialFillElements,
  )
  put(MedicationRequest.Substitution::class, MedicationRequestSubstitutionElements)
  put(MedicationStatement.Adherence::class, MedicationStatementAdherenceElements)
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
  put(MedicinalProductDefinition.Name.Part::class, MedicinalProductDefinitionNamePartElements)
  put(MedicinalProductDefinition.Name.Usage::class, MedicinalProductDefinitionNameUsageElements)
  put(MedicinalProductDefinition.Operation::class, MedicinalProductDefinitionOperationElements)
  put(MessageDefinition.AllowedResponse::class, MessageDefinitionAllowedResponseElements)
  put(MessageDefinition.Focus::class, MessageDefinitionFocusElements)
  put(MessageHeader.Destination::class, MessageHeaderDestinationElements)
  put(MessageHeader.Response::class, MessageHeaderResponseElements)
  put(MessageHeader.Source::class, MessageHeaderSourceElements)
  put(MolecularSequence.Relative::class, MolecularSequenceRelativeElements)
  put(MolecularSequence.Relative.Edit::class, MolecularSequenceRelativeEditElements)
  put(
    MolecularSequence.Relative.StartingSequence::class,
    MolecularSequenceRelativeStartingSequenceElements,
  )
  put(NamingSystem.UniqueId::class, NamingSystemUniqueIdElements)
  put(NutritionIntake.ConsumedItem::class, NutritionIntakeConsumedItemElements)
  put(NutritionIntake.IngredientLabel::class, NutritionIntakeIngredientLabelElements)
  put(NutritionIntake.Performer::class, NutritionIntakePerformerElements)
  put(NutritionOrder.EnteralFormula::class, NutritionOrderEnteralFormulaElements)
  put(NutritionOrder.EnteralFormula.Additive::class, NutritionOrderEnteralFormulaAdditiveElements)
  put(
    NutritionOrder.EnteralFormula.Administration::class,
    NutritionOrderEnteralFormulaAdministrationElements,
  )
  put(
    NutritionOrder.EnteralFormula.Administration.Schedule::class,
    NutritionOrderEnteralFormulaAdministrationScheduleElements,
  )
  put(NutritionOrder.OralDiet::class, NutritionOrderOralDietElements)
  put(NutritionOrder.OralDiet.Nutrient::class, NutritionOrderOralDietNutrientElements)
  put(NutritionOrder.OralDiet.Schedule::class, NutritionOrderOralDietScheduleElements)
  put(NutritionOrder.OralDiet.Texture::class, NutritionOrderOralDietTextureElements)
  put(NutritionOrder.Supplement::class, NutritionOrderSupplementElements)
  put(NutritionOrder.Supplement.Schedule::class, NutritionOrderSupplementScheduleElements)
  put(NutritionProduct.Characteristic::class, NutritionProductCharacteristicElements)
  put(NutritionProduct.Ingredient::class, NutritionProductIngredientElements)
  put(NutritionProduct.Instance::class, NutritionProductInstanceElements)
  put(NutritionProduct.Nutrient::class, NutritionProductNutrientElements)
  put(Observation.Component::class, ObservationComponentElements)
  put(Observation.ReferenceRange::class, ObservationReferenceRangeElements)
  put(Observation.TriggeredBy::class, ObservationTriggeredByElements)
  put(ObservationDefinition.Component::class, ObservationDefinitionComponentElements)
  put(ObservationDefinition.QualifiedValue::class, ObservationDefinitionQualifiedValueElements)
  put(OperationDefinition.Overload::class, OperationDefinitionOverloadElements)
  put(OperationDefinition.Parameter::class, OperationDefinitionParameterElements)
  put(OperationDefinition.Parameter.Binding::class, OperationDefinitionParameterBindingElements)
  put(
    OperationDefinition.Parameter.ReferencedFrom::class,
    OperationDefinitionParameterReferencedFromElements,
  )
  put(OperationOutcome.Issue::class, OperationOutcomeIssueElements)
  put(Organization.Qualification::class, OrganizationQualificationElements)
  put(
    PackagedProductDefinition.LegalStatusOfSupply::class,
    PackagedProductDefinitionLegalStatusOfSupplyElements,
  )
  put(PackagedProductDefinition.Packaging::class, PackagedProductDefinitionPackagingElements)
  put(
    PackagedProductDefinition.Packaging.ContainedItem::class,
    PackagedProductDefinitionPackagingContainedItemElements,
  )
  put(
    PackagedProductDefinition.Packaging.Property::class,
    PackagedProductDefinitionPackagingPropertyElements,
  )
  put(Parameters.Parameter::class, ParametersParameterElements)
  put(Patient.Communication::class, PatientCommunicationElements)
  put(Patient.Contact::class, PatientContactElements)
  put(Patient.Link::class, PatientLinkElements)
  put(PaymentReconciliation.Allocation::class, PaymentReconciliationAllocationElements)
  put(PaymentReconciliation.ProcessNote::class, PaymentReconciliationProcessNoteElements)
  put(Permission.Justification::class, PermissionJustificationElements)
  put(Permission.Rule::class, PermissionRuleElements)
  put(Permission.Rule.Activity::class, PermissionRuleActivityElements)
  put(Permission.Rule.Data::class, PermissionRuleDataElements)
  put(Permission.Rule.Data.Resource::class, PermissionRuleDataResourceElements)
  put(Person.Communication::class, PersonCommunicationElements)
  put(Person.Link::class, PersonLinkElements)
  put(PlanDefinition.Action::class, PlanDefinitionActionElements)
  put(PlanDefinition.Action.Condition::class, PlanDefinitionActionConditionElements)
  put(PlanDefinition.Action.DynamicValue::class, PlanDefinitionActionDynamicValueElements)
  put(PlanDefinition.Action.Input::class, PlanDefinitionActionInputElements)
  put(PlanDefinition.Action.Output::class, PlanDefinitionActionOutputElements)
  put(PlanDefinition.Action.Participant::class, PlanDefinitionActionParticipantElements)
  put(PlanDefinition.Action.RelatedAction::class, PlanDefinitionActionRelatedActionElements)
  put(PlanDefinition.Actor::class, PlanDefinitionActorElements)
  put(PlanDefinition.Actor.Option::class, PlanDefinitionActorOptionElements)
  put(PlanDefinition.Goal::class, PlanDefinitionGoalElements)
  put(PlanDefinition.Goal.Target::class, PlanDefinitionGoalTargetElements)
  put(Practitioner.Communication::class, PractitionerCommunicationElements)
  put(Practitioner.Qualification::class, PractitionerQualificationElements)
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
  put(RequestOrchestration.Action::class, RequestOrchestrationActionElements)
  put(RequestOrchestration.Action.Condition::class, RequestOrchestrationActionConditionElements)
  put(
    RequestOrchestration.Action.DynamicValue::class,
    RequestOrchestrationActionDynamicValueElements,
  )
  put(RequestOrchestration.Action.Input::class, RequestOrchestrationActionInputElements)
  put(RequestOrchestration.Action.Output::class, RequestOrchestrationActionOutputElements)
  put(RequestOrchestration.Action.Participant::class, RequestOrchestrationActionParticipantElements)
  put(
    RequestOrchestration.Action.RelatedAction::class,
    RequestOrchestrationActionRelatedActionElements,
  )
  put(Requirements.Statement::class, RequirementsStatementElements)
  put(ResearchStudy.AssociatedParty::class, ResearchStudyAssociatedPartyElements)
  put(ResearchStudy.ComparisonGroup::class, ResearchStudyComparisonGroupElements)
  put(ResearchStudy.Label::class, ResearchStudyLabelElements)
  put(ResearchStudy.Objective::class, ResearchStudyObjectiveElements)
  put(ResearchStudy.OutcomeMeasure::class, ResearchStudyOutcomeMeasureElements)
  put(ResearchStudy.ProgressStatus::class, ResearchStudyProgressStatusElements)
  put(ResearchStudy.Recruitment::class, ResearchStudyRecruitmentElements)
  put(ResearchSubject.Progress::class, ResearchSubjectProgressElements)
  put(RiskAssessment.Prediction::class, RiskAssessmentPredictionElements)
  put(SearchParameter.Component::class, SearchParameterComponentElements)
  put(ServiceRequest.OrderDetail::class, ServiceRequestOrderDetailElements)
  put(ServiceRequest.OrderDetail.Parameter::class, ServiceRequestOrderDetailParameterElements)
  put(ServiceRequest.PatientInstruction::class, ServiceRequestPatientInstructionElements)
  put(Specimen.Collection::class, SpecimenCollectionElements)
  put(Specimen.Container::class, SpecimenContainerElements)
  put(Specimen.Feature::class, SpecimenFeatureElements)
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
  put(StructureMap.Const::class, StructureMapConstElements)
  put(StructureMap.Group::class, StructureMapGroupElements)
  put(StructureMap.Group.Input::class, StructureMapGroupInputElements)
  put(StructureMap.Group.Rule::class, StructureMapGroupRuleElements)
  put(StructureMap.Group.Rule.Dependent::class, StructureMapGroupRuleDependentElements)
  put(StructureMap.Group.Rule.Source::class, StructureMapGroupRuleSourceElements)
  put(StructureMap.Group.Rule.Target::class, StructureMapGroupRuleTargetElements)
  put(StructureMap.Group.Rule.Target.Parameter::class, StructureMapGroupRuleTargetParameterElements)
  put(StructureMap.Structure::class, StructureMapStructureElements)
  put(Subscription.FilterBy::class, SubscriptionFilterByElements)
  put(Subscription.Parameter::class, SubscriptionParameterElements)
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
  put(SubstanceDefinition.Characterization::class, SubstanceDefinitionCharacterizationElements)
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
  put(SupplyDelivery.SuppliedItem::class, SupplyDeliverySuppliedItemElements)
  put(SupplyRequest.Parameter::class, SupplyRequestParameterElements)
  put(Task.Input::class, TaskInputElements)
  put(Task.Output::class, TaskOutputElements)
  put(Task.Performer::class, TaskPerformerElements)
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
  put(TestPlan.Dependency::class, TestPlanDependencyElements)
  put(TestPlan.TestCase::class, TestPlanTestCaseElements)
  put(TestPlan.TestCase.Assertion::class, TestPlanTestCaseAssertionElements)
  put(TestPlan.TestCase.Dependency::class, TestPlanTestCaseDependencyElements)
  put(TestPlan.TestCase.TestData::class, TestPlanTestCaseTestDataElements)
  put(TestPlan.TestCase.TestRun::class, TestPlanTestCaseTestRunElements)
  put(TestPlan.TestCase.TestRun.Script::class, TestPlanTestCaseTestRunScriptElements)
  put(TestReport.Participant::class, TestReportParticipantElements)
  put(TestReport.Setup::class, TestReportSetupElements)
  put(TestReport.Setup.Action::class, TestReportSetupActionElements)
  put(TestReport.Setup.Action.Assert::class, TestReportSetupActionAssertElements)
  put(
    TestReport.Setup.Action.Assert.Requirement::class,
    TestReportSetupActionAssertRequirementElements,
  )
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
  put(TestScript.Scope::class, TestScriptScopeElements)
  put(TestScript.Setup::class, TestScriptSetupElements)
  put(TestScript.Setup.Action::class, TestScriptSetupActionElements)
  put(TestScript.Setup.Action.Assert::class, TestScriptSetupActionAssertElements)
  put(
    TestScript.Setup.Action.Assert.Requirement::class,
    TestScriptSetupActionAssertRequirementElements,
  )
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
  put(Transport.Input::class, TransportInputElements)
  put(Transport.Output::class, TransportOutputElements)
  put(Transport.Restriction::class, TransportRestrictionElements)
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
  put(ValueSet.Expansion.Contains.Property::class, ValueSetExpansionContainsPropertyElements)
  put(
    ValueSet.Expansion.Contains.Property.SubProperty::class,
    ValueSetExpansionContainsPropertySubPropertyElements,
  )
  put(ValueSet.Expansion.Parameter::class, ValueSetExpansionParameterElements)
  put(ValueSet.Expansion.Property::class, ValueSetExpansionPropertyElements)
  put(ValueSet.Scope::class, ValueSetScopeElements)
  put(VerificationResult.Attestation::class, VerificationResultAttestationElements)
  put(VerificationResult.PrimarySource::class, VerificationResultPrimarySourceElements)
  put(VerificationResult.Validator::class, VerificationResultValidatorElements)
  put(VisionPrescription.LensSpecification::class, VisionPrescriptionLensSpecificationElements)
  put(
    VisionPrescription.LensSpecification.Prism::class,
    VisionPrescriptionLensSpecificationPrismElements,
  )
  put(Canonical::class, CanonicalElements)
  put(Code::class, CodeElements)
  put(Id::class, IdElements)
  put(Markdown::class, MarkdownElements)
  put(Oid::class, OidElements)
  put(PositiveInt::class, PositiveIntElements)
  put(UnsignedInt::class, UnsignedIntElements)
  put(Url::class, UrlElements)
  put(Uuid::class, UuidElements)
  put(Age::class, AgeElements)
  put(Count::class, CountElements)
  put(Distance::class, DistanceElements)
  put(Dosage::class, DosageElements)
  put(Duration::class, DurationElements)
  put(ElementDefinition::class, ElementDefinitionElements)
  put(MarketingStatus::class, MarketingStatusElements)
  put(ProductShelfLife::class, ProductShelfLifeElements)
  put(Timing::class, TimingElements)
  put(Base64Binary::class, Base64BinaryElements)
  put(Boolean::class, BooleanElements)
  put(Date::class, DateElements)
  put(DateTime::class, DateTimeElements)
  put(Decimal::class, DecimalElements)
  put(Instant::class, InstantElements)
  put(Integer::class, IntegerElements)
  put(Integer64::class, Integer64Elements)
  put(String::class, StringElements)
  put(Time::class, TimeElements)
  put(Uri::class, UriElements)
  put(Account::class, AccountElements)
  put(ActivityDefinition::class, ActivityDefinitionElements)
  put(ActorDefinition::class, ActorDefinitionElements)
  put(Address::class, AddressElements)
  put(AdministrableProductDefinition::class, AdministrableProductDefinitionElements)
  put(AdverseEvent::class, AdverseEventElements)
  put(AllergyIntolerance::class, AllergyIntoleranceElements)
  put(Annotation::class, AnnotationElements)
  put(Appointment::class, AppointmentElements)
  put(AppointmentResponse::class, AppointmentResponseElements)
  put(ArtifactAssessment::class, ArtifactAssessmentElements)
  put(Attachment::class, AttachmentElements)
  put(AuditEvent::class, AuditEventElements)
  put(Availability::class, AvailabilityElements)
  put(BackboneType::class, BackboneTypeElements)
  put(Basic::class, BasicElements)
  put(BiologicallyDerivedProduct::class, BiologicallyDerivedProductElements)
  put(BiologicallyDerivedProductDispense::class, BiologicallyDerivedProductDispenseElements)
  put(BodyStructure::class, BodyStructureElements)
  put(CapabilityStatement::class, CapabilityStatementElements)
  put(CarePlan::class, CarePlanElements)
  put(CareTeam::class, CareTeamElements)
  put(ChargeItem::class, ChargeItemElements)
  put(ChargeItemDefinition::class, ChargeItemDefinitionElements)
  put(Citation::class, CitationElements)
  put(Claim::class, ClaimElements)
  put(ClaimResponse::class, ClaimResponseElements)
  put(ClinicalImpression::class, ClinicalImpressionElements)
  put(ClinicalUseDefinition::class, ClinicalUseDefinitionElements)
  put(CodeSystem::class, CodeSystemElements)
  put(CodeableConcept::class, CodeableConceptElements)
  put(CodeableReference::class, CodeableReferenceElements)
  put(Coding::class, CodingElements)
  put(Communication::class, CommunicationElements)
  put(CommunicationRequest::class, CommunicationRequestElements)
  put(CompartmentDefinition::class, CompartmentDefinitionElements)
  put(Composition::class, CompositionElements)
  put(ConceptMap::class, ConceptMapElements)
  put(Condition::class, ConditionElements)
  put(ConditionDefinition::class, ConditionDefinitionElements)
  put(Consent::class, ConsentElements)
  put(ContactDetail::class, ContactDetailElements)
  put(ContactPoint::class, ContactPointElements)
  put(Contract::class, ContractElements)
  put(Contributor::class, ContributorElements)
  put(Coverage::class, CoverageElements)
  put(CoverageEligibilityRequest::class, CoverageEligibilityRequestElements)
  put(CoverageEligibilityResponse::class, CoverageEligibilityResponseElements)
  put(DataRequirement::class, DataRequirementElements)
  put(DetectedIssue::class, DetectedIssueElements)
  put(Device::class, DeviceElements)
  put(DeviceAssociation::class, DeviceAssociationElements)
  put(DeviceDefinition::class, DeviceDefinitionElements)
  put(DeviceDispense::class, DeviceDispenseElements)
  put(DeviceMetric::class, DeviceMetricElements)
  put(DeviceRequest::class, DeviceRequestElements)
  put(DeviceUsage::class, DeviceUsageElements)
  put(DiagnosticReport::class, DiagnosticReportElements)
  put(DocumentReference::class, DocumentReferenceElements)
  put(Encounter::class, EncounterElements)
  put(EncounterHistory::class, EncounterHistoryElements)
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
  put(Expression::class, ExpressionElements)
  put(ExtendedContactDetail::class, ExtendedContactDetailElements)
  put(Extension::class, ExtensionElements)
  put(FamilyMemberHistory::class, FamilyMemberHistoryElements)
  put(Flag::class, FlagElements)
  put(FormularyItem::class, FormularyItemElements)
  put(GenomicStudy::class, GenomicStudyElements)
  put(Goal::class, GoalElements)
  put(GraphDefinition::class, GraphDefinitionElements)
  put(Group::class, GroupElements)
  put(GuidanceResponse::class, GuidanceResponseElements)
  put(HealthcareService::class, HealthcareServiceElements)
  put(HumanName::class, HumanNameElements)
  put(Identifier::class, IdentifierElements)
  put(ImagingSelection::class, ImagingSelectionElements)
  put(ImagingStudy::class, ImagingStudyElements)
  put(Immunization::class, ImmunizationElements)
  put(ImmunizationEvaluation::class, ImmunizationEvaluationElements)
  put(ImmunizationRecommendation::class, ImmunizationRecommendationElements)
  put(ImplementationGuide::class, ImplementationGuideElements)
  put(Ingredient::class, IngredientElements)
  put(InsurancePlan::class, InsurancePlanElements)
  put(InventoryItem::class, InventoryItemElements)
  put(InventoryReport::class, InventoryReportElements)
  put(Invoice::class, InvoiceElements)
  put(Library::class, LibraryElements)
  put(Linkage::class, LinkageElements)
  put(List::class, ListElements)
  put(Location::class, LocationElements)
  put(ManufacturedItemDefinition::class, ManufacturedItemDefinitionElements)
  put(Measure::class, MeasureElements)
  put(MeasureReport::class, MeasureReportElements)
  put(Medication::class, MedicationElements)
  put(MedicationAdministration::class, MedicationAdministrationElements)
  put(MedicationDispense::class, MedicationDispenseElements)
  put(MedicationKnowledge::class, MedicationKnowledgeElements)
  put(MedicationRequest::class, MedicationRequestElements)
  put(MedicationStatement::class, MedicationStatementElements)
  put(MedicinalProductDefinition::class, MedicinalProductDefinitionElements)
  put(MessageDefinition::class, MessageDefinitionElements)
  put(MessageHeader::class, MessageHeaderElements)
  put(Meta::class, MetaElements)
  put(MolecularSequence::class, MolecularSequenceElements)
  put(MonetaryComponent::class, MonetaryComponentElements)
  put(Money::class, MoneyElements)
  put(NamingSystem::class, NamingSystemElements)
  put(Narrative::class, NarrativeElements)
  put(NutritionIntake::class, NutritionIntakeElements)
  put(NutritionOrder::class, NutritionOrderElements)
  put(NutritionProduct::class, NutritionProductElements)
  put(Observation::class, ObservationElements)
  put(ObservationDefinition::class, ObservationDefinitionElements)
  put(OperationDefinition::class, OperationDefinitionElements)
  put(OperationOutcome::class, OperationOutcomeElements)
  put(Organization::class, OrganizationElements)
  put(OrganizationAffiliation::class, OrganizationAffiliationElements)
  put(PackagedProductDefinition::class, PackagedProductDefinitionElements)
  put(ParameterDefinition::class, ParameterDefinitionElements)
  put(Patient::class, PatientElements)
  put(PaymentNotice::class, PaymentNoticeElements)
  put(PaymentReconciliation::class, PaymentReconciliationElements)
  put(Period::class, PeriodElements)
  put(Permission::class, PermissionElements)
  put(Person::class, PersonElements)
  put(PlanDefinition::class, PlanDefinitionElements)
  put(Practitioner::class, PractitionerElements)
  put(PractitionerRole::class, PractitionerRoleElements)
  put(PrimitiveType::class, PrimitiveTypeElements)
  put(Procedure::class, ProcedureElements)
  put(Provenance::class, ProvenanceElements)
  put(Quantity::class, QuantityElements)
  put(Questionnaire::class, QuestionnaireElements)
  put(QuestionnaireResponse::class, QuestionnaireResponseElements)
  put(Range::class, RangeElements)
  put(Ratio::class, RatioElements)
  put(RatioRange::class, RatioRangeElements)
  put(Reference::class, ReferenceElements)
  put(RegulatedAuthorization::class, RegulatedAuthorizationElements)
  put(RelatedArtifact::class, RelatedArtifactElements)
  put(RelatedPerson::class, RelatedPersonElements)
  put(RequestOrchestration::class, RequestOrchestrationElements)
  put(Requirements::class, RequirementsElements)
  put(ResearchStudy::class, ResearchStudyElements)
  put(ResearchSubject::class, ResearchSubjectElements)
  put(RiskAssessment::class, RiskAssessmentElements)
  put(SampledData::class, SampledDataElements)
  put(Schedule::class, ScheduleElements)
  put(SearchParameter::class, SearchParameterElements)
  put(ServiceRequest::class, ServiceRequestElements)
  put(Signature::class, SignatureElements)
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
  put(SubstanceNucleicAcid::class, SubstanceNucleicAcidElements)
  put(SubstancePolymer::class, SubstancePolymerElements)
  put(SubstanceProtein::class, SubstanceProteinElements)
  put(SubstanceReferenceInformation::class, SubstanceReferenceInformationElements)
  put(SubstanceSourceMaterial::class, SubstanceSourceMaterialElements)
  put(SupplyDelivery::class, SupplyDeliveryElements)
  put(SupplyRequest::class, SupplyRequestElements)
  put(Task::class, TaskElements)
  put(TerminologyCapabilities::class, TerminologyCapabilitiesElements)
  put(TestPlan::class, TestPlanElements)
  put(TestReport::class, TestReportElements)
  put(TestScript::class, TestScriptElements)
  put(Transport::class, TransportElements)
  put(TriggerDefinition::class, TriggerDefinitionElements)
  put(UsageContext::class, UsageContextElements)
  put(ValueSet::class, ValueSetElements)
  put(VerificationResult::class, VerificationResultElements)
  put(VirtualServiceDetail::class, VirtualServiceDetailElements)
  put(VisionPrescription::class, VisionPrescriptionElements)
  put(BackboneElement::class, BackboneElementElements)
  put(Binary::class, BinaryElements)
  put(Bundle::class, BundleElements)
  put(DataType::class, DataTypeElements)
  put(DomainResource::class, DomainResourceElements)
  put(Parameters::class, ParametersElements)
  put(Xhtml::class, XhtmlElements)
  put(Element::class, ElementElements)
  put(Resource::class, ResourceElements)
  put(Base::class, BaseElements)
}

/**
 * Returns the elements of the FHIR type of [value], or null if [value] is not an object of a FHIR
 * type in `dev.ohs.fhir.model.r5`.
 */
public fun typeElementsOf(`value`: Any): TypeElements? = typeElementsByClass[value::class]
