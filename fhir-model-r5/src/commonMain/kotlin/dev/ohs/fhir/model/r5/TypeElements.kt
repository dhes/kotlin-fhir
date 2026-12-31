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
    is Account.Balance -> AccountBalanceElements
    is Account.Coverage -> AccountCoverageElements
    is Account.Diagnosis -> AccountDiagnosisElements
    is Account.Guarantor -> AccountGuarantorElements
    is Account.Procedure -> AccountProcedureElements
    is Account.RelatedAccount -> AccountRelatedAccountElements
    is ActivityDefinition.DynamicValue -> ActivityDefinitionDynamicValueElements
    is ActivityDefinition.Participant -> ActivityDefinitionParticipantElements
    is AdministrableProductDefinition.Property -> AdministrableProductDefinitionPropertyElements
    is AdministrableProductDefinition.RouteOfAdministration ->
      AdministrableProductDefinitionRouteOfAdministrationElements
    is AdministrableProductDefinition.RouteOfAdministration.TargetSpecies ->
      AdministrableProductDefinitionRouteOfAdministrationTargetSpeciesElements
    is AdministrableProductDefinition.RouteOfAdministration.TargetSpecies.WithdrawalPeriod ->
      AdministrableProductDefinitionRouteOfAdministrationTargetSpeciesWithdrawalPeriodElements
    is AdverseEvent.ContributingFactor -> AdverseEventContributingFactorElements
    is AdverseEvent.MitigatingAction -> AdverseEventMitigatingActionElements
    is AdverseEvent.Participant -> AdverseEventParticipantElements
    is AdverseEvent.PreventiveAction -> AdverseEventPreventiveActionElements
    is AdverseEvent.SupportingInfo -> AdverseEventSupportingInfoElements
    is AdverseEvent.SuspectEntity -> AdverseEventSuspectEntityElements
    is AdverseEvent.SuspectEntity.Causality -> AdverseEventSuspectEntityCausalityElements
    is AllergyIntolerance.Participant -> AllergyIntoleranceParticipantElements
    is AllergyIntolerance.Reaction -> AllergyIntoleranceReactionElements
    is Appointment.Participant -> AppointmentParticipantElements
    is Appointment.RecurrenceTemplate -> AppointmentRecurrenceTemplateElements
    is Appointment.RecurrenceTemplate.MonthlyTemplate ->
      AppointmentRecurrenceTemplateMonthlyTemplateElements
    is Appointment.RecurrenceTemplate.WeeklyTemplate ->
      AppointmentRecurrenceTemplateWeeklyTemplateElements
    is Appointment.RecurrenceTemplate.YearlyTemplate ->
      AppointmentRecurrenceTemplateYearlyTemplateElements
    is ArtifactAssessment.Content -> ArtifactAssessmentContentElements
    is AuditEvent.Agent -> AuditEventAgentElements
    is AuditEvent.Entity -> AuditEventEntityElements
    is AuditEvent.Entity.Detail -> AuditEventEntityDetailElements
    is AuditEvent.Outcome -> AuditEventOutcomeElements
    is AuditEvent.Source -> AuditEventSourceElements
    is Availability.AvailableTime -> AvailabilityAvailableTimeElements
    is Availability.NotAvailableTime -> AvailabilityNotAvailableTimeElements
    is BiologicallyDerivedProduct.Collection -> BiologicallyDerivedProductCollectionElements
    is BiologicallyDerivedProduct.Property -> BiologicallyDerivedProductPropertyElements
    is BiologicallyDerivedProductDispense.Performer ->
      BiologicallyDerivedProductDispensePerformerElements
    is BodyStructure.IncludedStructure -> BodyStructureIncludedStructureElements
    is BodyStructure.IncludedStructure.BodyLandmarkOrientation ->
      BodyStructureIncludedStructureBodyLandmarkOrientationElements
    is BodyStructure.IncludedStructure.BodyLandmarkOrientation.DistanceFromLandmark ->
      BodyStructureIncludedStructureBodyLandmarkOrientationDistanceFromLandmarkElements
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
    is CareTeam.Participant -> CareTeamParticipantElements
    is ChargeItem.Performer -> ChargeItemPerformerElements
    is ChargeItemDefinition.Applicability -> ChargeItemDefinitionApplicabilityElements
    is ChargeItemDefinition.PropertyGroup -> ChargeItemDefinitionPropertyGroupElements
    is Citation.CitedArtifact -> CitationCitedArtifactElements
    is Citation.CitedArtifact.Abstract -> CitationCitedArtifactAbstractElements
    is Citation.CitedArtifact.Classification -> CitationCitedArtifactClassificationElements
    is Citation.CitedArtifact.Contributorship -> CitationCitedArtifactContributorshipElements
    is Citation.CitedArtifact.Contributorship.Entry ->
      CitationCitedArtifactContributorshipEntryElements
    is Citation.CitedArtifact.Contributorship.Entry.ContributionInstance ->
      CitationCitedArtifactContributorshipEntryContributionInstanceElements
    is Citation.CitedArtifact.Contributorship.Summary ->
      CitationCitedArtifactContributorshipSummaryElements
    is Citation.CitedArtifact.Part -> CitationCitedArtifactPartElements
    is Citation.CitedArtifact.PublicationForm -> CitationCitedArtifactPublicationFormElements
    is Citation.CitedArtifact.PublicationForm.PublishedIn ->
      CitationCitedArtifactPublicationFormPublishedInElements
    is Citation.CitedArtifact.RelatesTo -> CitationCitedArtifactRelatesToElements
    is Citation.CitedArtifact.StatusDate -> CitationCitedArtifactStatusDateElements
    is Citation.CitedArtifact.Title -> CitationCitedArtifactTitleElements
    is Citation.CitedArtifact.Version -> CitationCitedArtifactVersionElements
    is Citation.CitedArtifact.WebLocation -> CitationCitedArtifactWebLocationElements
    is Citation.Classification -> CitationClassificationElements
    is Citation.StatusDate -> CitationStatusDateElements
    is Citation.Summary -> CitationSummaryElements
    is Claim.Accident -> ClaimAccidentElements
    is Claim.CareTeam -> ClaimCareTeamElements
    is Claim.Diagnosis -> ClaimDiagnosisElements
    is Claim.Event -> ClaimEventElements
    is Claim.Insurance -> ClaimInsuranceElements
    is Claim.Item -> ClaimItemElements
    is Claim.Item.BodySite -> ClaimItemBodySiteElements
    is Claim.Item.Detail -> ClaimItemDetailElements
    is Claim.Item.Detail.SubDetail -> ClaimItemDetailSubDetailElements
    is Claim.Payee -> ClaimPayeeElements
    is Claim.Procedure -> ClaimProcedureElements
    is Claim.Related -> ClaimRelatedElements
    is Claim.SupportingInfo -> ClaimSupportingInfoElements
    is ClaimResponse.AddItem -> ClaimResponseAddItemElements
    is ClaimResponse.AddItem.BodySite -> ClaimResponseAddItemBodySiteElements
    is ClaimResponse.AddItem.Detail -> ClaimResponseAddItemDetailElements
    is ClaimResponse.AddItem.Detail.SubDetail -> ClaimResponseAddItemDetailSubDetailElements
    is ClaimResponse.Error -> ClaimResponseErrorElements
    is ClaimResponse.Event -> ClaimResponseEventElements
    is ClaimResponse.Insurance -> ClaimResponseInsuranceElements
    is ClaimResponse.Item -> ClaimResponseItemElements
    is ClaimResponse.Item.Adjudication -> ClaimResponseItemAdjudicationElements
    is ClaimResponse.Item.Detail -> ClaimResponseItemDetailElements
    is ClaimResponse.Item.Detail.SubDetail -> ClaimResponseItemDetailSubDetailElements
    is ClaimResponse.Item.ReviewOutcome -> ClaimResponseItemReviewOutcomeElements
    is ClaimResponse.Payment -> ClaimResponsePaymentElements
    is ClaimResponse.ProcessNote -> ClaimResponseProcessNoteElements
    is ClaimResponse.Total -> ClaimResponseTotalElements
    is ClinicalImpression.Finding -> ClinicalImpressionFindingElements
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
    is Composition.Section -> CompositionSectionElements
    is ConceptMap.AdditionalAttribute -> ConceptMapAdditionalAttributeElements
    is ConceptMap.Group -> ConceptMapGroupElements
    is ConceptMap.Group.Element -> ConceptMapGroupElementElements
    is ConceptMap.Group.Element.Target -> ConceptMapGroupElementTargetElements
    is ConceptMap.Group.Element.Target.DependsOn -> ConceptMapGroupElementTargetDependsOnElements
    is ConceptMap.Group.Element.Target.Property -> ConceptMapGroupElementTargetPropertyElements
    is ConceptMap.Group.Unmapped -> ConceptMapGroupUnmappedElements
    is ConceptMap.Property -> ConceptMapPropertyElements
    is Condition.Participant -> ConditionParticipantElements
    is Condition.Stage -> ConditionStageElements
    is ConditionDefinition.Medication -> ConditionDefinitionMedicationElements
    is ConditionDefinition.Observation -> ConditionDefinitionObservationElements
    is ConditionDefinition.Plan -> ConditionDefinitionPlanElements
    is ConditionDefinition.Precondition -> ConditionDefinitionPreconditionElements
    is ConditionDefinition.Questionnaire -> ConditionDefinitionQuestionnaireElements
    is Consent.PolicyBasis -> ConsentPolicyBasisElements
    is Consent.Provision -> ConsentProvisionElements
    is Consent.Provision.Actor -> ConsentProvisionActorElements
    is Consent.Provision.Data -> ConsentProvisionDataElements
    is Consent.Verification -> ConsentVerificationElements
    is Contract.ContentDefinition -> ContractContentDefinitionElements
    is Contract.Friendly -> ContractFriendlyElements
    else -> null
  }

private fun typeElementsOf1(`value`: Any): TypeElements? =
  when (value) {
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
    is Coverage.PaymentBy -> CoveragePaymentByElements
    is CoverageEligibilityRequest.Event -> CoverageEligibilityRequestEventElements
    is CoverageEligibilityRequest.Insurance -> CoverageEligibilityRequestInsuranceElements
    is CoverageEligibilityRequest.Item -> CoverageEligibilityRequestItemElements
    is CoverageEligibilityRequest.Item.Diagnosis -> CoverageEligibilityRequestItemDiagnosisElements
    is CoverageEligibilityRequest.SupportingInfo -> CoverageEligibilityRequestSupportingInfoElements
    is CoverageEligibilityResponse.Error -> CoverageEligibilityResponseErrorElements
    is CoverageEligibilityResponse.Event -> CoverageEligibilityResponseEventElements
    is CoverageEligibilityResponse.Insurance -> CoverageEligibilityResponseInsuranceElements
    is CoverageEligibilityResponse.Insurance.Item ->
      CoverageEligibilityResponseInsuranceItemElements
    is CoverageEligibilityResponse.Insurance.Item.Benefit ->
      CoverageEligibilityResponseInsuranceItemBenefitElements
    is DataRequirement.CodeFilter -> DataRequirementCodeFilterElements
    is DataRequirement.DateFilter -> DataRequirementDateFilterElements
    is DataRequirement.Sort -> DataRequirementSortElements
    is DataRequirement.ValueFilter -> DataRequirementValueFilterElements
    is DetectedIssue.Evidence -> DetectedIssueEvidenceElements
    is DetectedIssue.Mitigation -> DetectedIssueMitigationElements
    is Device.ConformsTo -> DeviceConformsToElements
    is Device.Name -> DeviceNameElements
    is Device.Property -> DevicePropertyElements
    is Device.UdiCarrier -> DeviceUdiCarrierElements
    is Device.Version -> DeviceVersionElements
    is DeviceAssociation.Operation -> DeviceAssociationOperationElements
    is DeviceDefinition.ChargeItem -> DeviceDefinitionChargeItemElements
    is DeviceDefinition.Classification -> DeviceDefinitionClassificationElements
    is DeviceDefinition.ConformsTo -> DeviceDefinitionConformsToElements
    is DeviceDefinition.CorrectiveAction -> DeviceDefinitionCorrectiveActionElements
    is DeviceDefinition.DeviceName -> DeviceDefinitionDeviceNameElements
    is DeviceDefinition.Guideline -> DeviceDefinitionGuidelineElements
    is DeviceDefinition.HasPart -> DeviceDefinitionHasPartElements
    is DeviceDefinition.Link -> DeviceDefinitionLinkElements
    is DeviceDefinition.Material -> DeviceDefinitionMaterialElements
    is DeviceDefinition.Packaging -> DeviceDefinitionPackagingElements
    is DeviceDefinition.Packaging.Distributor -> DeviceDefinitionPackagingDistributorElements
    is DeviceDefinition.Property -> DeviceDefinitionPropertyElements
    is DeviceDefinition.RegulatoryIdentifier -> DeviceDefinitionRegulatoryIdentifierElements
    is DeviceDefinition.UdiDeviceIdentifier -> DeviceDefinitionUdiDeviceIdentifierElements
    is DeviceDefinition.UdiDeviceIdentifier.MarketDistribution ->
      DeviceDefinitionUdiDeviceIdentifierMarketDistributionElements
    is DeviceDefinition.Version -> DeviceDefinitionVersionElements
    is DeviceDispense.Performer -> DeviceDispensePerformerElements
    is DeviceMetric.Calibration -> DeviceMetricCalibrationElements
    is DeviceRequest.Parameter -> DeviceRequestParameterElements
    is DeviceUsage.Adherence -> DeviceUsageAdherenceElements
    is DiagnosticReport.Media -> DiagnosticReportMediaElements
    is DiagnosticReport.SupportingInfo -> DiagnosticReportSupportingInfoElements
    is DocumentReference.Attester -> DocumentReferenceAttesterElements
    is DocumentReference.Content -> DocumentReferenceContentElements
    is DocumentReference.Content.Profile -> DocumentReferenceContentProfileElements
    is DocumentReference.RelatesTo -> DocumentReferenceRelatesToElements
    is Dosage.DoseAndRate -> DosageDoseAndRateElements
    is ElementDefinition.Base -> ElementDefinitionBaseElements
    is ElementDefinition.Binding -> ElementDefinitionBindingElements
    is ElementDefinition.Binding.Additional -> ElementDefinitionBindingAdditionalElements
    is ElementDefinition.Constraint -> ElementDefinitionConstraintElements
    is ElementDefinition.Example -> ElementDefinitionExampleElements
    is ElementDefinition.Mapping -> ElementDefinitionMappingElements
    is ElementDefinition.Slicing -> ElementDefinitionSlicingElements
    is ElementDefinition.Slicing.Discriminator -> ElementDefinitionSlicingDiscriminatorElements
    is ElementDefinition.Type -> ElementDefinitionTypeElements
    is Encounter.Admission -> EncounterAdmissionElements
    is Encounter.Diagnosis -> EncounterDiagnosisElements
    is Encounter.Location -> EncounterLocationElements
    is Encounter.Participant -> EncounterParticipantElements
    is Encounter.Reason -> EncounterReasonElements
    is EncounterHistory.Location -> EncounterHistoryLocationElements
    is Endpoint.Payload -> EndpointPayloadElements
    is EpisodeOfCare.Diagnosis -> EpisodeOfCareDiagnosisElements
    is EpisodeOfCare.Reason -> EpisodeOfCareReasonElements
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
    is EvidenceReport.RelatesTo.Target -> EvidenceReportRelatesToTargetElements
    is EvidenceReport.Section -> EvidenceReportSectionElements
    is EvidenceReport.Subject -> EvidenceReportSubjectElements
    is EvidenceReport.Subject.Characteristic -> EvidenceReportSubjectCharacteristicElements
    is EvidenceVariable.Category -> EvidenceVariableCategoryElements
    is EvidenceVariable.Characteristic -> EvidenceVariableCharacteristicElements
    is EvidenceVariable.Characteristic.DefinitionByCombination ->
      EvidenceVariableCharacteristicDefinitionByCombinationElements
    is EvidenceVariable.Characteristic.DefinitionByTypeAndValue ->
      EvidenceVariableCharacteristicDefinitionByTypeAndValueElements
    is EvidenceVariable.Characteristic.TimeFromEvent ->
      EvidenceVariableCharacteristicTimeFromEventElements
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
    is ExplanationOfBenefit.AddItem.BodySite -> ExplanationOfBenefitAddItemBodySiteElements
    is ExplanationOfBenefit.AddItem.Detail -> ExplanationOfBenefitAddItemDetailElements
    is ExplanationOfBenefit.AddItem.Detail.SubDetail ->
      ExplanationOfBenefitAddItemDetailSubDetailElements
    is ExplanationOfBenefit.BenefitBalance -> ExplanationOfBenefitBenefitBalanceElements
    is ExplanationOfBenefit.BenefitBalance.Financial ->
      ExplanationOfBenefitBenefitBalanceFinancialElements
    is ExplanationOfBenefit.CareTeam -> ExplanationOfBenefitCareTeamElements
    is ExplanationOfBenefit.Diagnosis -> ExplanationOfBenefitDiagnosisElements
    is ExplanationOfBenefit.Event -> ExplanationOfBenefitEventElements
    is ExplanationOfBenefit.Insurance -> ExplanationOfBenefitInsuranceElements
    is ExplanationOfBenefit.Item -> ExplanationOfBenefitItemElements
    is ExplanationOfBenefit.Item.Adjudication -> ExplanationOfBenefitItemAdjudicationElements
    is ExplanationOfBenefit.Item.BodySite -> ExplanationOfBenefitItemBodySiteElements
    is ExplanationOfBenefit.Item.Detail -> ExplanationOfBenefitItemDetailElements
    is ExplanationOfBenefit.Item.Detail.SubDetail -> ExplanationOfBenefitItemDetailSubDetailElements
    is ExplanationOfBenefit.Item.ReviewOutcome -> ExplanationOfBenefitItemReviewOutcomeElements
    is ExplanationOfBenefit.Payee -> ExplanationOfBenefitPayeeElements
    is ExplanationOfBenefit.Payment -> ExplanationOfBenefitPaymentElements
    is ExplanationOfBenefit.Procedure -> ExplanationOfBenefitProcedureElements
    is ExplanationOfBenefit.ProcessNote -> ExplanationOfBenefitProcessNoteElements
    is ExplanationOfBenefit.Related -> ExplanationOfBenefitRelatedElements
    is ExplanationOfBenefit.SupportingInfo -> ExplanationOfBenefitSupportingInfoElements
    is ExplanationOfBenefit.Total -> ExplanationOfBenefitTotalElements
    is FamilyMemberHistory.Condition -> FamilyMemberHistoryConditionElements
    is FamilyMemberHistory.Participant -> FamilyMemberHistoryParticipantElements
    is FamilyMemberHistory.Procedure -> FamilyMemberHistoryProcedureElements
    is GenomicStudy.Analysis -> GenomicStudyAnalysisElements
    is GenomicStudy.Analysis.Device -> GenomicStudyAnalysisDeviceElements
    is GenomicStudy.Analysis.Input -> GenomicStudyAnalysisInputElements
    is GenomicStudy.Analysis.Output -> GenomicStudyAnalysisOutputElements
    is GenomicStudy.Analysis.Performer -> GenomicStudyAnalysisPerformerElements
    is Goal.Target -> GoalTargetElements
    is GraphDefinition.Link -> GraphDefinitionLinkElements
    is GraphDefinition.Link.Compartment -> GraphDefinitionLinkCompartmentElements
    is GraphDefinition.Node -> GraphDefinitionNodeElements
    is Group.Characteristic -> GroupCharacteristicElements
    is Group.Member -> GroupMemberElements
    is HealthcareService.Eligibility -> HealthcareServiceEligibilityElements
    is ImagingSelection.Instance -> ImagingSelectionInstanceElements
    else -> null
  }

private fun typeElementsOf2(`value`: Any): TypeElements? =
  when (value) {
    is ImagingSelection.Instance.ImageRegion2D -> ImagingSelectionInstanceImageRegion2DElements
    is ImagingSelection.Instance.ImageRegion3D -> ImagingSelectionInstanceImageRegion3DElements
    is ImagingSelection.Performer -> ImagingSelectionPerformerElements
    is ImagingStudy.Series -> ImagingStudySeriesElements
    is ImagingStudy.Series.Instance -> ImagingStudySeriesInstanceElements
    is ImagingStudy.Series.Performer -> ImagingStudySeriesPerformerElements
    is Immunization.Performer -> ImmunizationPerformerElements
    is Immunization.ProgramEligibility -> ImmunizationProgramEligibilityElements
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
    is InsurancePlan.Coverage -> InsurancePlanCoverageElements
    is InsurancePlan.Coverage.Benefit -> InsurancePlanCoverageBenefitElements
    is InsurancePlan.Coverage.Benefit.Limit -> InsurancePlanCoverageBenefitLimitElements
    is InsurancePlan.Plan -> InsurancePlanPlanElements
    is InsurancePlan.Plan.GeneralCost -> InsurancePlanPlanGeneralCostElements
    is InsurancePlan.Plan.SpecificCost -> InsurancePlanPlanSpecificCostElements
    is InsurancePlan.Plan.SpecificCost.Benefit -> InsurancePlanPlanSpecificCostBenefitElements
    is InsurancePlan.Plan.SpecificCost.Benefit.Cost ->
      InsurancePlanPlanSpecificCostBenefitCostElements
    is InventoryItem.Association -> InventoryItemAssociationElements
    is InventoryItem.Characteristic -> InventoryItemCharacteristicElements
    is InventoryItem.Description -> InventoryItemDescriptionElements
    is InventoryItem.Instance -> InventoryItemInstanceElements
    is InventoryItem.Name -> InventoryItemNameElements
    is InventoryItem.ResponsibleOrganization -> InventoryItemResponsibleOrganizationElements
    is InventoryReport.InventoryListing -> InventoryReportInventoryListingElements
    is InventoryReport.InventoryListing.Item -> InventoryReportInventoryListingItemElements
    is Invoice.LineItem -> InvoiceLineItemElements
    is Invoice.Participant -> InvoiceParticipantElements
    is Linkage.Item -> LinkageItemElements
    is List.Entry -> ListEntryElements
    is Location.Position -> LocationPositionElements
    is ManufacturedItemDefinition.Component -> ManufacturedItemDefinitionComponentElements
    is ManufacturedItemDefinition.Component.Constituent ->
      ManufacturedItemDefinitionComponentConstituentElements
    is ManufacturedItemDefinition.Property -> ManufacturedItemDefinitionPropertyElements
    is Measure.Group -> MeasureGroupElements
    is Measure.Group.Population -> MeasureGroupPopulationElements
    is Measure.Group.Stratifier -> MeasureGroupStratifierElements
    is Measure.Group.Stratifier.Component -> MeasureGroupStratifierComponentElements
    is Measure.SupplementalData -> MeasureSupplementalDataElements
    is Measure.Term -> MeasureTermElements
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
    is MedicationKnowledge.Cost -> MedicationKnowledgeCostElements
    is MedicationKnowledge.Definitional -> MedicationKnowledgeDefinitionalElements
    is MedicationKnowledge.Definitional.DrugCharacteristic ->
      MedicationKnowledgeDefinitionalDrugCharacteristicElements
    is MedicationKnowledge.Definitional.Ingredient ->
      MedicationKnowledgeDefinitionalIngredientElements
    is MedicationKnowledge.IndicationGuideline -> MedicationKnowledgeIndicationGuidelineElements
    is MedicationKnowledge.IndicationGuideline.DosingGuideline ->
      MedicationKnowledgeIndicationGuidelineDosingGuidelineElements
    is MedicationKnowledge.IndicationGuideline.DosingGuideline.Dosage ->
      MedicationKnowledgeIndicationGuidelineDosingGuidelineDosageElements
    is MedicationKnowledge.IndicationGuideline.DosingGuideline.PatientCharacteristic ->
      MedicationKnowledgeIndicationGuidelineDosingGuidelinePatientCharacteristicElements
    is MedicationKnowledge.MedicineClassification ->
      MedicationKnowledgeMedicineClassificationElements
    is MedicationKnowledge.MonitoringProgram -> MedicationKnowledgeMonitoringProgramElements
    is MedicationKnowledge.Monograph -> MedicationKnowledgeMonographElements
    is MedicationKnowledge.Packaging -> MedicationKnowledgePackagingElements
    is MedicationKnowledge.Regulatory -> MedicationKnowledgeRegulatoryElements
    is MedicationKnowledge.Regulatory.MaxDispense ->
      MedicationKnowledgeRegulatoryMaxDispenseElements
    is MedicationKnowledge.Regulatory.Substitution ->
      MedicationKnowledgeRegulatorySubstitutionElements
    is MedicationKnowledge.RelatedMedicationKnowledge ->
      MedicationKnowledgeRelatedMedicationKnowledgeElements
    is MedicationKnowledge.StorageGuideline -> MedicationKnowledgeStorageGuidelineElements
    is MedicationKnowledge.StorageGuideline.EnvironmentalSetting ->
      MedicationKnowledgeStorageGuidelineEnvironmentalSettingElements
    is MedicationRequest.DispenseRequest -> MedicationRequestDispenseRequestElements
    is MedicationRequest.DispenseRequest.InitialFill ->
      MedicationRequestDispenseRequestInitialFillElements
    is MedicationRequest.Substitution -> MedicationRequestSubstitutionElements
    is MedicationStatement.Adherence -> MedicationStatementAdherenceElements
    is MedicinalProductDefinition.Characteristic -> MedicinalProductDefinitionCharacteristicElements
    is MedicinalProductDefinition.Contact -> MedicinalProductDefinitionContactElements
    is MedicinalProductDefinition.CrossReference -> MedicinalProductDefinitionCrossReferenceElements
    is MedicinalProductDefinition.Name -> MedicinalProductDefinitionNameElements
    is MedicinalProductDefinition.Name.Part -> MedicinalProductDefinitionNamePartElements
    is MedicinalProductDefinition.Name.Usage -> MedicinalProductDefinitionNameUsageElements
    is MedicinalProductDefinition.Operation -> MedicinalProductDefinitionOperationElements
    is MessageDefinition.AllowedResponse -> MessageDefinitionAllowedResponseElements
    is MessageDefinition.Focus -> MessageDefinitionFocusElements
    is MessageHeader.Destination -> MessageHeaderDestinationElements
    is MessageHeader.Response -> MessageHeaderResponseElements
    is MessageHeader.Source -> MessageHeaderSourceElements
    is MolecularSequence.Relative -> MolecularSequenceRelativeElements
    is MolecularSequence.Relative.Edit -> MolecularSequenceRelativeEditElements
    is MolecularSequence.Relative.StartingSequence ->
      MolecularSequenceRelativeStartingSequenceElements
    is NamingSystem.UniqueId -> NamingSystemUniqueIdElements
    is NutritionIntake.ConsumedItem -> NutritionIntakeConsumedItemElements
    is NutritionIntake.IngredientLabel -> NutritionIntakeIngredientLabelElements
    is NutritionIntake.Performer -> NutritionIntakePerformerElements
    is NutritionOrder.EnteralFormula -> NutritionOrderEnteralFormulaElements
    is NutritionOrder.EnteralFormula.Additive -> NutritionOrderEnteralFormulaAdditiveElements
    is NutritionOrder.EnteralFormula.Administration ->
      NutritionOrderEnteralFormulaAdministrationElements
    is NutritionOrder.EnteralFormula.Administration.Schedule ->
      NutritionOrderEnteralFormulaAdministrationScheduleElements
    is NutritionOrder.OralDiet -> NutritionOrderOralDietElements
    is NutritionOrder.OralDiet.Nutrient -> NutritionOrderOralDietNutrientElements
    is NutritionOrder.OralDiet.Schedule -> NutritionOrderOralDietScheduleElements
    is NutritionOrder.OralDiet.Texture -> NutritionOrderOralDietTextureElements
    is NutritionOrder.Supplement -> NutritionOrderSupplementElements
    is NutritionOrder.Supplement.Schedule -> NutritionOrderSupplementScheduleElements
    is NutritionProduct.Characteristic -> NutritionProductCharacteristicElements
    is NutritionProduct.Ingredient -> NutritionProductIngredientElements
    is NutritionProduct.Instance -> NutritionProductInstanceElements
    is NutritionProduct.Nutrient -> NutritionProductNutrientElements
    is Observation.Component -> ObservationComponentElements
    is Observation.ReferenceRange -> ObservationReferenceRangeElements
    is Observation.TriggeredBy -> ObservationTriggeredByElements
    is ObservationDefinition.Component -> ObservationDefinitionComponentElements
    is ObservationDefinition.QualifiedValue -> ObservationDefinitionQualifiedValueElements
    is OperationDefinition.Overload -> OperationDefinitionOverloadElements
    is OperationDefinition.Parameter -> OperationDefinitionParameterElements
    is OperationDefinition.Parameter.Binding -> OperationDefinitionParameterBindingElements
    is OperationDefinition.Parameter.ReferencedFrom ->
      OperationDefinitionParameterReferencedFromElements
    is OperationOutcome.Issue -> OperationOutcomeIssueElements
    is Organization.Qualification -> OrganizationQualificationElements
    is PackagedProductDefinition.LegalStatusOfSupply ->
      PackagedProductDefinitionLegalStatusOfSupplyElements
    is PackagedProductDefinition.Packaging -> PackagedProductDefinitionPackagingElements
    is PackagedProductDefinition.Packaging.ContainedItem ->
      PackagedProductDefinitionPackagingContainedItemElements
    is PackagedProductDefinition.Packaging.Property ->
      PackagedProductDefinitionPackagingPropertyElements
    is Parameters.Parameter -> ParametersParameterElements
    is Patient.Communication -> PatientCommunicationElements
    is Patient.Contact -> PatientContactElements
    is Patient.Link -> PatientLinkElements
    is PaymentReconciliation.Allocation -> PaymentReconciliationAllocationElements
    is PaymentReconciliation.ProcessNote -> PaymentReconciliationProcessNoteElements
    is Permission.Justification -> PermissionJustificationElements
    is Permission.Rule -> PermissionRuleElements
    is Permission.Rule.Activity -> PermissionRuleActivityElements
    is Permission.Rule.Data -> PermissionRuleDataElements
    is Permission.Rule.Data.Resource -> PermissionRuleDataResourceElements
    else -> null
  }

private fun typeElementsOf3(`value`: Any): TypeElements? =
  when (value) {
    is Person.Communication -> PersonCommunicationElements
    is Person.Link -> PersonLinkElements
    is PlanDefinition.Action -> PlanDefinitionActionElements
    is PlanDefinition.Action.Condition -> PlanDefinitionActionConditionElements
    is PlanDefinition.Action.DynamicValue -> PlanDefinitionActionDynamicValueElements
    is PlanDefinition.Action.Input -> PlanDefinitionActionInputElements
    is PlanDefinition.Action.Output -> PlanDefinitionActionOutputElements
    is PlanDefinition.Action.Participant -> PlanDefinitionActionParticipantElements
    is PlanDefinition.Action.RelatedAction -> PlanDefinitionActionRelatedActionElements
    is PlanDefinition.Actor -> PlanDefinitionActorElements
    is PlanDefinition.Actor.Option -> PlanDefinitionActorOptionElements
    is PlanDefinition.Goal -> PlanDefinitionGoalElements
    is PlanDefinition.Goal.Target -> PlanDefinitionGoalTargetElements
    is Practitioner.Communication -> PractitionerCommunicationElements
    is Practitioner.Qualification -> PractitionerQualificationElements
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
    is RequestOrchestration.Action -> RequestOrchestrationActionElements
    is RequestOrchestration.Action.Condition -> RequestOrchestrationActionConditionElements
    is RequestOrchestration.Action.DynamicValue -> RequestOrchestrationActionDynamicValueElements
    is RequestOrchestration.Action.Input -> RequestOrchestrationActionInputElements
    is RequestOrchestration.Action.Output -> RequestOrchestrationActionOutputElements
    is RequestOrchestration.Action.Participant -> RequestOrchestrationActionParticipantElements
    is RequestOrchestration.Action.RelatedAction -> RequestOrchestrationActionRelatedActionElements
    is Requirements.Statement -> RequirementsStatementElements
    is ResearchStudy.AssociatedParty -> ResearchStudyAssociatedPartyElements
    is ResearchStudy.ComparisonGroup -> ResearchStudyComparisonGroupElements
    is ResearchStudy.Label -> ResearchStudyLabelElements
    is ResearchStudy.Objective -> ResearchStudyObjectiveElements
    is ResearchStudy.OutcomeMeasure -> ResearchStudyOutcomeMeasureElements
    is ResearchStudy.ProgressStatus -> ResearchStudyProgressStatusElements
    is ResearchStudy.Recruitment -> ResearchStudyRecruitmentElements
    is ResearchSubject.Progress -> ResearchSubjectProgressElements
    is RiskAssessment.Prediction -> RiskAssessmentPredictionElements
    is SearchParameter.Component -> SearchParameterComponentElements
    is ServiceRequest.OrderDetail -> ServiceRequestOrderDetailElements
    is ServiceRequest.OrderDetail.Parameter -> ServiceRequestOrderDetailParameterElements
    is ServiceRequest.PatientInstruction -> ServiceRequestPatientInstructionElements
    is Specimen.Collection -> SpecimenCollectionElements
    is Specimen.Container -> SpecimenContainerElements
    is Specimen.Feature -> SpecimenFeatureElements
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
    is StructureMap.Const -> StructureMapConstElements
    is StructureMap.Group -> StructureMapGroupElements
    is StructureMap.Group.Input -> StructureMapGroupInputElements
    is StructureMap.Group.Rule -> StructureMapGroupRuleElements
    is StructureMap.Group.Rule.Dependent -> StructureMapGroupRuleDependentElements
    is StructureMap.Group.Rule.Source -> StructureMapGroupRuleSourceElements
    is StructureMap.Group.Rule.Target -> StructureMapGroupRuleTargetElements
    is StructureMap.Group.Rule.Target.Parameter -> StructureMapGroupRuleTargetParameterElements
    is StructureMap.Structure -> StructureMapStructureElements
    is Subscription.FilterBy -> SubscriptionFilterByElements
    is Subscription.Parameter -> SubscriptionParameterElements
    is SubscriptionStatus.NotificationEvent -> SubscriptionStatusNotificationEventElements
    is SubscriptionTopic.CanFilterBy -> SubscriptionTopicCanFilterByElements
    is SubscriptionTopic.EventTrigger -> SubscriptionTopicEventTriggerElements
    is SubscriptionTopic.NotificationShape -> SubscriptionTopicNotificationShapeElements
    is SubscriptionTopic.ResourceTrigger -> SubscriptionTopicResourceTriggerElements
    is SubscriptionTopic.ResourceTrigger.QueryCriteria ->
      SubscriptionTopicResourceTriggerQueryCriteriaElements
    is Substance.Ingredient -> SubstanceIngredientElements
    is SubstanceDefinition.Characterization -> SubstanceDefinitionCharacterizationElements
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
    is SupplyDelivery.SuppliedItem -> SupplyDeliverySuppliedItemElements
    is SupplyRequest.Parameter -> SupplyRequestParameterElements
    is Task.Input -> TaskInputElements
    is Task.Output -> TaskOutputElements
    is Task.Performer -> TaskPerformerElements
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
    is TestPlan.Dependency -> TestPlanDependencyElements
    is TestPlan.TestCase -> TestPlanTestCaseElements
    is TestPlan.TestCase.Assertion -> TestPlanTestCaseAssertionElements
    is TestPlan.TestCase.Dependency -> TestPlanTestCaseDependencyElements
    is TestPlan.TestCase.TestData -> TestPlanTestCaseTestDataElements
    is TestPlan.TestCase.TestRun -> TestPlanTestCaseTestRunElements
    is TestPlan.TestCase.TestRun.Script -> TestPlanTestCaseTestRunScriptElements
    is TestReport.Participant -> TestReportParticipantElements
    is TestReport.Setup -> TestReportSetupElements
    is TestReport.Setup.Action -> TestReportSetupActionElements
    is TestReport.Setup.Action.Assert -> TestReportSetupActionAssertElements
    is TestReport.Setup.Action.Assert.Requirement -> TestReportSetupActionAssertRequirementElements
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
    is TestScript.Scope -> TestScriptScopeElements
    is TestScript.Setup -> TestScriptSetupElements
    is TestScript.Setup.Action -> TestScriptSetupActionElements
    else -> null
  }

private fun typeElementsOf4(`value`: Any): TypeElements? =
  when (value) {
    is TestScript.Setup.Action.Assert -> TestScriptSetupActionAssertElements
    is TestScript.Setup.Action.Assert.Requirement -> TestScriptSetupActionAssertRequirementElements
    is TestScript.Setup.Action.Operation -> TestScriptSetupActionOperationElements
    is TestScript.Setup.Action.Operation.RequestHeader ->
      TestScriptSetupActionOperationRequestHeaderElements
    is TestScript.Teardown -> TestScriptTeardownElements
    is TestScript.Teardown.Action -> TestScriptTeardownActionElements
    is TestScript.Test -> TestScriptTestElements
    is TestScript.Test.Action -> TestScriptTestActionElements
    is TestScript.Variable -> TestScriptVariableElements
    is Timing.Repeat -> TimingRepeatElements
    is Transport.Input -> TransportInputElements
    is Transport.Output -> TransportOutputElements
    is Transport.Restriction -> TransportRestrictionElements
    is ValueSet.Compose -> ValueSetComposeElements
    is ValueSet.Compose.Include -> ValueSetComposeIncludeElements
    is ValueSet.Compose.Include.Concept -> ValueSetComposeIncludeConceptElements
    is ValueSet.Compose.Include.Concept.Designation ->
      ValueSetComposeIncludeConceptDesignationElements
    is ValueSet.Compose.Include.Filter -> ValueSetComposeIncludeFilterElements
    is ValueSet.Expansion -> ValueSetExpansionElements
    is ValueSet.Expansion.Contains -> ValueSetExpansionContainsElements
    is ValueSet.Expansion.Contains.Property -> ValueSetExpansionContainsPropertyElements
    is ValueSet.Expansion.Contains.Property.SubProperty ->
      ValueSetExpansionContainsPropertySubPropertyElements
    is ValueSet.Expansion.Parameter -> ValueSetExpansionParameterElements
    is ValueSet.Expansion.Property -> ValueSetExpansionPropertyElements
    is ValueSet.Scope -> ValueSetScopeElements
    is VerificationResult.Attestation -> VerificationResultAttestationElements
    is VerificationResult.PrimarySource -> VerificationResultPrimarySourceElements
    is VerificationResult.Validator -> VerificationResultValidatorElements
    is VisionPrescription.LensSpecification -> VisionPrescriptionLensSpecificationElements
    is VisionPrescription.LensSpecification.Prism ->
      VisionPrescriptionLensSpecificationPrismElements
    is Canonical -> CanonicalElements
    is Code -> CodeElements
    is Id -> IdElements
    is Markdown -> MarkdownElements
    is Oid -> OidElements
    is PositiveInt -> PositiveIntElements
    is UnsignedInt -> UnsignedIntElements
    is Url -> UrlElements
    is Uuid -> UuidElements
    is Age -> AgeElements
    is Count -> CountElements
    is Distance -> DistanceElements
    is Dosage -> DosageElements
    is Duration -> DurationElements
    is ElementDefinition -> ElementDefinitionElements
    is MarketingStatus -> MarketingStatusElements
    is ProductShelfLife -> ProductShelfLifeElements
    is Timing -> TimingElements
    is Base64Binary -> Base64BinaryElements
    is Boolean -> BooleanElements
    is Date -> DateElements
    is DateTime -> DateTimeElements
    is Decimal -> DecimalElements
    is Instant -> InstantElements
    is Integer -> IntegerElements
    is Integer64 -> Integer64Elements
    is String -> StringElements
    is Time -> TimeElements
    is Uri -> UriElements
    is Account -> AccountElements
    is ActivityDefinition -> ActivityDefinitionElements
    is ActorDefinition -> ActorDefinitionElements
    is Address -> AddressElements
    is AdministrableProductDefinition -> AdministrableProductDefinitionElements
    is AdverseEvent -> AdverseEventElements
    is AllergyIntolerance -> AllergyIntoleranceElements
    is Annotation -> AnnotationElements
    is Appointment -> AppointmentElements
    is AppointmentResponse -> AppointmentResponseElements
    is ArtifactAssessment -> ArtifactAssessmentElements
    is Attachment -> AttachmentElements
    is AuditEvent -> AuditEventElements
    is Availability -> AvailabilityElements
    is BackboneType -> BackboneTypeElements
    is Basic -> BasicElements
    is BiologicallyDerivedProduct -> BiologicallyDerivedProductElements
    is BiologicallyDerivedProductDispense -> BiologicallyDerivedProductDispenseElements
    is BodyStructure -> BodyStructureElements
    is CapabilityStatement -> CapabilityStatementElements
    is CarePlan -> CarePlanElements
    is CareTeam -> CareTeamElements
    is ChargeItem -> ChargeItemElements
    is ChargeItemDefinition -> ChargeItemDefinitionElements
    is Citation -> CitationElements
    is Claim -> ClaimElements
    is ClaimResponse -> ClaimResponseElements
    is ClinicalImpression -> ClinicalImpressionElements
    is ClinicalUseDefinition -> ClinicalUseDefinitionElements
    is CodeSystem -> CodeSystemElements
    is CodeableConcept -> CodeableConceptElements
    is CodeableReference -> CodeableReferenceElements
    is Coding -> CodingElements
    is Communication -> CommunicationElements
    is CommunicationRequest -> CommunicationRequestElements
    is CompartmentDefinition -> CompartmentDefinitionElements
    is Composition -> CompositionElements
    is ConceptMap -> ConceptMapElements
    is Condition -> ConditionElements
    is ConditionDefinition -> ConditionDefinitionElements
    is Consent -> ConsentElements
    is ContactDetail -> ContactDetailElements
    is ContactPoint -> ContactPointElements
    is Contract -> ContractElements
    is Contributor -> ContributorElements
    is Coverage -> CoverageElements
    is CoverageEligibilityRequest -> CoverageEligibilityRequestElements
    is CoverageEligibilityResponse -> CoverageEligibilityResponseElements
    is DataRequirement -> DataRequirementElements
    is DetectedIssue -> DetectedIssueElements
    is Device -> DeviceElements
    is DeviceAssociation -> DeviceAssociationElements
    is DeviceDefinition -> DeviceDefinitionElements
    is DeviceDispense -> DeviceDispenseElements
    is DeviceMetric -> DeviceMetricElements
    is DeviceRequest -> DeviceRequestElements
    is DeviceUsage -> DeviceUsageElements
    is DiagnosticReport -> DiagnosticReportElements
    is DocumentReference -> DocumentReferenceElements
    is Encounter -> EncounterElements
    is EncounterHistory -> EncounterHistoryElements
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
    is Expression -> ExpressionElements
    is ExtendedContactDetail -> ExtendedContactDetailElements
    is Extension -> ExtensionElements
    is FamilyMemberHistory -> FamilyMemberHistoryElements
    is Flag -> FlagElements
    is FormularyItem -> FormularyItemElements
    is GenomicStudy -> GenomicStudyElements
    is Goal -> GoalElements
    is GraphDefinition -> GraphDefinitionElements
    is Group -> GroupElements
    is GuidanceResponse -> GuidanceResponseElements
    is HealthcareService -> HealthcareServiceElements
    is HumanName -> HumanNameElements
    is Identifier -> IdentifierElements
    is ImagingSelection -> ImagingSelectionElements
    is ImagingStudy -> ImagingStudyElements
    is Immunization -> ImmunizationElements
    is ImmunizationEvaluation -> ImmunizationEvaluationElements
    is ImmunizationRecommendation -> ImmunizationRecommendationElements
    is ImplementationGuide -> ImplementationGuideElements
    else -> null
  }

private fun typeElementsOf5(`value`: Any): TypeElements? =
  when (value) {
    is Ingredient -> IngredientElements
    is InsurancePlan -> InsurancePlanElements
    is InventoryItem -> InventoryItemElements
    is InventoryReport -> InventoryReportElements
    is Invoice -> InvoiceElements
    is Library -> LibraryElements
    is Linkage -> LinkageElements
    is List -> ListElements
    is Location -> LocationElements
    is ManufacturedItemDefinition -> ManufacturedItemDefinitionElements
    is Measure -> MeasureElements
    is MeasureReport -> MeasureReportElements
    is Medication -> MedicationElements
    is MedicationAdministration -> MedicationAdministrationElements
    is MedicationDispense -> MedicationDispenseElements
    is MedicationKnowledge -> MedicationKnowledgeElements
    is MedicationRequest -> MedicationRequestElements
    is MedicationStatement -> MedicationStatementElements
    is MedicinalProductDefinition -> MedicinalProductDefinitionElements
    is MessageDefinition -> MessageDefinitionElements
    is MessageHeader -> MessageHeaderElements
    is Meta -> MetaElements
    is MolecularSequence -> MolecularSequenceElements
    is MonetaryComponent -> MonetaryComponentElements
    is Money -> MoneyElements
    is NamingSystem -> NamingSystemElements
    is Narrative -> NarrativeElements
    is NutritionIntake -> NutritionIntakeElements
    is NutritionOrder -> NutritionOrderElements
    is NutritionProduct -> NutritionProductElements
    is Observation -> ObservationElements
    is ObservationDefinition -> ObservationDefinitionElements
    is OperationDefinition -> OperationDefinitionElements
    is OperationOutcome -> OperationOutcomeElements
    is Organization -> OrganizationElements
    is OrganizationAffiliation -> OrganizationAffiliationElements
    is PackagedProductDefinition -> PackagedProductDefinitionElements
    is ParameterDefinition -> ParameterDefinitionElements
    is Patient -> PatientElements
    is PaymentNotice -> PaymentNoticeElements
    is PaymentReconciliation -> PaymentReconciliationElements
    is Period -> PeriodElements
    is Permission -> PermissionElements
    is Person -> PersonElements
    is PlanDefinition -> PlanDefinitionElements
    is Practitioner -> PractitionerElements
    is PractitionerRole -> PractitionerRoleElements
    is PrimitiveType -> PrimitiveTypeElements
    is Procedure -> ProcedureElements
    is Provenance -> ProvenanceElements
    is Quantity -> QuantityElements
    is Questionnaire -> QuestionnaireElements
    is QuestionnaireResponse -> QuestionnaireResponseElements
    is Range -> RangeElements
    is Ratio -> RatioElements
    is RatioRange -> RatioRangeElements
    is Reference -> ReferenceElements
    is RegulatedAuthorization -> RegulatedAuthorizationElements
    is RelatedArtifact -> RelatedArtifactElements
    is RelatedPerson -> RelatedPersonElements
    is RequestOrchestration -> RequestOrchestrationElements
    is Requirements -> RequirementsElements
    is ResearchStudy -> ResearchStudyElements
    is ResearchSubject -> ResearchSubjectElements
    is RiskAssessment -> RiskAssessmentElements
    is SampledData -> SampledDataElements
    is Schedule -> ScheduleElements
    is SearchParameter -> SearchParameterElements
    is ServiceRequest -> ServiceRequestElements
    is Signature -> SignatureElements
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
    is SubstanceNucleicAcid -> SubstanceNucleicAcidElements
    is SubstancePolymer -> SubstancePolymerElements
    is SubstanceProtein -> SubstanceProteinElements
    is SubstanceReferenceInformation -> SubstanceReferenceInformationElements
    is SubstanceSourceMaterial -> SubstanceSourceMaterialElements
    is SupplyDelivery -> SupplyDeliveryElements
    is SupplyRequest -> SupplyRequestElements
    is Task -> TaskElements
    is TerminologyCapabilities -> TerminologyCapabilitiesElements
    is TestPlan -> TestPlanElements
    is TestReport -> TestReportElements
    is TestScript -> TestScriptElements
    is Transport -> TransportElements
    is TriggerDefinition -> TriggerDefinitionElements
    is UsageContext -> UsageContextElements
    is ValueSet -> ValueSetElements
    is VerificationResult -> VerificationResultElements
    is VirtualServiceDetail -> VirtualServiceDetailElements
    is VisionPrescription -> VisionPrescriptionElements
    is BackboneElement -> BackboneElementElements
    is Binary -> BinaryElements
    is Bundle -> BundleElements
    is DataType -> DataTypeElements
    is DomainResource -> DomainResourceElements
    is Parameters -> ParametersElements
    is Xhtml -> XhtmlElements
    is Element -> ElementElements
    is Resource -> ResourceElements
    is Base -> BaseElements
    else -> null
  }

/**
 * Returns the elements of the FHIR type of [value], or null if [value] is not an object of a FHIR
 * type in `dev.ohs.fhir.model.r5`.
 */
public fun typeElementsOf(`value`: Any): TypeElements? =
  typeElementsOf0(value)
    ?: typeElementsOf1(value)
    ?: typeElementsOf2(value)
    ?: typeElementsOf3(value)
    ?: typeElementsOf4(value)
    ?: typeElementsOf5(value)
