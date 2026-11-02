package com.bosch.ebike.diagnostic.bdp.domain.service.servicebook;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.Methods.GetCurrentBdpVersion;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ProfileAddress.DataPoints.Profile;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.UserProfileData;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.SoftwareUpdateResult;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ActuatorTestResult;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ActuatorTestStepResult;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ComponentTestResult;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ComponentTestResultList;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ComponentTestsServiceAddress;
import com.bosch.ebike.diagnostic.bdp.domain.service.bikeidchange.BikeIdChangeInformation;
import com.bosch.ebike.diagnostic.bdp.domain.service.bikeidchange.BikeIdChangeResult;
import com.bosch.ebike.diagnostic.common.bus.AbstractParticipant;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage.IbdUserProfileDto;
import com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage.IbdUserProfileShopDto;
import com.bosch.ebike.diagnostic.data.serviceinspection.ServiceAction;
import com.bosch.ebike.diagnostic.data.serviceinspection.ServiceActionResult;
import com.bosch.ebike.diagnostic.data.serviceinspection.ServiceInspectionResult;
import com.bosch.ebike.diagnostic.data.softwareupdate.SoftwareUpdateBikeInfo;
import com.bosch.ebike.diagnostic.feature.releaseset.ISoftwareUpdateResultService;
import com.bosch.ebike.diagnostic.service.bes3.bikesession.BikeSession;
import com.bosch.ebike.diagnostic.service.bes3.bikesession.BikeSessionService;
import com.bosch.ebike.diagnostic.service.spec.IServiceInspectionService;
import com.google.inject.Inject;
import com.google.inject.name.Named;
import com.vdurmont.semver4j.Semver;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00a0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 Q2\u00020\u0001:\u0001QB1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0001\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ&\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J\u0014\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0002J\u0014\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0002J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0014\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001c0\u000eH\u0002J\u0014\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0002J\u001c\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\u001f\u001a\u00020 H\u0002J\"\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0#H\u0002J\b\u0010$\u001a\u00020\u0010H\u0014J\b\u0010%\u001a\u00020\u0010H\u0002J\b\u0010&\u001a\u00020\u0014H\u0002J&\u0010'\u001a\u00020(2\b\b\u0002\u0010)\u001a\u00020*2\b\b\u0002\u0010+\u001a\u00020*2\b\b\u0002\u0010,\u001a\u00020*H\u0002J\u000f\u0010-\u001a\u0004\u0018\u00010.H\u0002\u00a2\u0006\u0002\u0010/J\b\u00100\u001a\u00020*H\u0002J\u0018\u00101\u001a\b\u0012\u0004\u0012\u00020 0#2\b\u00102\u001a\u0004\u0018\u000103H\u0002J\u0014\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0002J\u0010\u00105\u001a\u00020\u00182\b\u00106\u001a\u0004\u0018\u000107J\u0012\u00108\u001a\u00020\u00182\b\u00102\u001a\u0004\u0018\u000103H\u0002J\u0012\u00109\u001a\u00020\u00102\b\u00106\u001a\u0004\u0018\u000107H\u0002J\r\u0010:\u001a\u00020\u0010H\u0000\u00a2\u0006\u0002\b;J\u0012\u0010<\u001a\u00020\u00102\b\u0010=\u001a\u0004\u0018\u00010>H\u0002J\u0012\u0010?\u001a\u00020\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0002J\b\u0010@\u001a\u00020\u0010H\u0002J\b\u0010A\u001a\u00020\u0010H\u0002J\b\u0010B\u001a\u00020\u0010H\u0002J\b\u0010C\u001a\u00020\u0010H\u0002J\b\u0010D\u001a\u00020\u0010H\u0016J\b\u0010E\u001a\u00020\u0010H\u0002J\b\u0010F\u001a\u00020\u0010H\u0002J\b\u0010G\u001a\u00020\u0010H\u0002J\b\u0010H\u001a\u00020\u0010H\u0002J\b\u0010I\u001a\u00020\u0010H\u0002J\b\u0010J\u001a\u00020\u0010H\u0002J\u0014\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0002J\b\u0010L\u001a\u00020\u0010H\u0002J\b\u0010M\u001a\u00020\u0010H\u0002J\u0016\u0010N\u001a\u00020O2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020 0#H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006R",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookParticipant;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AbstractParticipant;",
         "serviceBookService",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookService;",
         "bikeSessionService",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSessionService;",
         "serviceInspectionService",
         "Lcom/bosch/ebike/diagnostic/service/spec/IServiceInspectionService;",
         "softwareUpdateResultService",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/ISoftwareUpdateResultService;",
         "scope",
         "Lkotlinx/coroutines/CoroutineScope;",
         "(Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookService;Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSessionService;Lcom/bosch/ebike/diagnostic/service/spec/IServiceInspectionService;Lcom/bosch/ebike/diagnostic/feature/releaseset/ISoftwareUpdateResultService;Lkotlinx/coroutines/CoroutineScope;)V",
         "addUnsavedCustomerReportEntry",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "entryDetails",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetail$CustomerReportDetails;",
         "modifiedDealerInfo",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/DealerInformation;",
         "clearUnsavedComponentTest",
         "clearUnsavedServiceInspection",
         "containsExecutedTests",
         "",
         "componentTestResultList",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestResultList;",
         "createBikeIdChangeInformation",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/bikeidchange/BikeIdChangeInformation;",
         "deleteAllEntriesOfCurrentBikeFromCloud",
         "deleteEntryFromCloud",
         "entry",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;",
         "discardUnsavedEntries",
         "entriesToBeDiscarded",
         "",
         "doInit",
         "fetchEntriesForCurrentBikeFromCloud",
         "getDealerInformation",
         "getEBikeInformation",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EBikeInformation;",
         "defaultOemBikeId",
         "",
         "defaultBrandName",
         "defaultSystemId",
         "getOdometer",
         "",
         "()Ljava/lang/Long;",
         "getToolVersion",
         "getUnsavedEntriesSnapshot",
         "systemId",
         "Ljava/util/UUID;",
         "grantConsentForCurrentBike",
         "hasInspectionChecked",
         "inspectionResult",
         "Lcom/bosch/ebike/diagnostic/data/serviceinspection/ServiceInspectionResult;",
         "isServiceBookNonEmptyForId",
         "onServiceInspectionChanged",
         "onServiceStateChange",
         "onServiceStateChange$bdp_domain",
         "onSoftwareUpdateChanged",
         "softwareUpdateResult",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/SoftwareUpdateResult;",
         "onTestResultsChanged",
         "registerDataPoints",
         "registerMethods",
         "registerServiceCallback",
         "registerSubscriptions",
         "shutdown",
         "updateConsentGrantedForCurrentBikeDataPoint",
         "updateDeactivatedEntriesOfCurrentBikeDataPoint",
         "updateIdConflictForCurrentBikeDataPoint",
         "updateIdsOfMissingSystemsWithUnsavedEntries",
         "updateSavedEntriesOfCurrentBikeDataPoint",
         "updateSavedEntriesOfCurrentBikeLoadingStateDataPoint",
         "updateSystemId",
         "updateUnsavedEntriesOfCurrentBikeDataPoint",
         "updateUnsavedEntriesOfLastMissingBikeDataPoint",
         "uploadEntriesToCloud",
         "Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;",
         "entriesToBeUploaded",
         "Companion",
         "bdp-domain"
   }
)
@ExperimentalUnsignedTypes
public final class ServiceBookParticipant extends AbstractParticipant {
   @NotNull
   public static final ServiceBookParticipant.Companion Companion = new ServiceBookParticipant.Companion(null);
   @NotNull
   private final ServiceBookService serviceBookService;
   @NotNull
   private final BikeSessionService bikeSessionService;
   @NotNull
   private final IServiceInspectionService serviceInspectionService;
   @NotNull
   private final ISoftwareUpdateResultService softwareUpdateResultService;
   @NotNull
   private final CoroutineScope scope;
   @JvmField
   @NotNull
   public static final Logger LOGGER;

   @Inject
   public ServiceBookParticipant(
      @NotNull ServiceBookService serviceBookService,
      @NotNull BikeSessionService bikeSessionService,
      @NotNull IServiceInspectionService serviceInspectionService,
      @NotNull ISoftwareUpdateResultService softwareUpdateResultService,
      @Named("CoroutineScope_DefaultScope") @NotNull CoroutineScope scope
   ) {
      super(ServiceBookAddress.INSTANCE, CollectionsKt.emptyList());
      Intrinsics.checkNotNullParameter(serviceBookService, "serviceBookService");
      Intrinsics.checkNotNullParameter(bikeSessionService, "bikeSessionService");
      Intrinsics.checkNotNullParameter(serviceInspectionService, "serviceInspectionService");
      Intrinsics.checkNotNullParameter(softwareUpdateResultService, "softwareUpdateResultService");
      Intrinsics.checkNotNullParameter(scope, "scope");
      this.serviceBookService = serviceBookService;
      this.bikeSessionService = bikeSessionService;
      this.serviceInspectionService = serviceInspectionService;
      this.softwareUpdateResultService = softwareUpdateResultService;
      this.scope = scope;
   }

   @Override
   protected void doInit() {
      this.registerServiceCallback();
      this.registerSubscriptions();
      this.registerDataPoints();
      this.registerMethods();
   }

   @Override
   public void shutdown() {
      super.shutdown();
      KotlinBruecke.CoroutineScopeKt_cancel$default(this.scope, null, 1, null);
   }

   private final void registerServiceCallback() {
      this.serviceBookService.setParticipantCallback(new ServiceBookParticipant.registerServiceCallback$1(this));
   }

   private final void registerSubscriptions() {
      this.subscribeToDataPoint(ComponentTestsServiceAddress.DataPoints.ComponentTestResults.INSTANCE, new ServiceBookParticipant.registerSubscriptions$1(this));
      FlowKt.launchIn(
         FlowKt.onEach(this.serviceInspectionService.getLastInspectionResult(), new ServiceBookParticipant.registerSubscriptions$2(this, null)), this.scope
      );
      FlowKt.launchIn(FlowKt.onEach(this.bikeSessionService.getBikeSessionFlow(), new ServiceBookParticipant.registerSubscriptions$3(this, null)), this.scope);
      FlowKt.launchIn(
         FlowKt.onEach(this.softwareUpdateResultService.getLastSoftwareUpdateResult(), new ServiceBookParticipant.registerSubscriptions$4(this)), this.scope
      );
      this.subscribe(ComponentTestsServiceAddress.Events.ComponentTestsHaveBeenReset.INSTANCE, new ServiceBookParticipant.registerSubscriptions$5(this));
   }

   private final void registerDataPoints() {
      this.registerDataPoint(ServiceBookAddress.DataPoints.IdConflict.INSTANCE, this.serviceBookService.getBikeSession().hasIdConflict());
      this.registerDataPoint(
         ServiceBookAddress.DataPoints.IdsOfMissingSystemsWithUnsavedServices.INSTANCE, this.serviceBookService.evaluateIdsOfMissingSystemsWithUnsavedEntries()
      );
      this.registerDataPoint(
         ServiceBookAddress.DataPoints.UnsavedEntriesOfLastMissingBike.INSTANCE,
         this.serviceBookService.getUnsavedEntriesSnapshot(this.serviceBookService.evaluateIdOfLastMissingSystemWithUnsavedEntries())
      );
      this.registerDataPoint(
         ServiceBookAddress.DataPoints.UnsavedEntriesOfCurrentBike.INSTANCE,
         this.serviceBookService.getUnsavedEntriesSnapshot(this.serviceBookService.getBikeSession().getBikeId())
      );
      this.registerDataPoint(ServiceBookAddress.DataPoints.SavedEntriesOfCurrentBike.INSTANCE, this.serviceBookService.getSavedEntriesSnapshotOfCurrentBike());
      this.registerDataPoint(
         ServiceBookAddress.DataPoints.DeactivatedEntriesOfCurrentBike.INSTANCE, this.serviceBookService.getDeactivatedEntriesOfCurrentBike()
      );
      this.registerDataPoint(
         ServiceBookAddress.DataPoints.ConsentGrantedForCurrentBike.INSTANCE,
         this.serviceBookService.isConsentGranted(this.serviceBookService.getBikeSession().getBikeId())
      );
      this.registerDataPoint(ServiceBookAddress.DataPoints.SavedEntriesOfCurrentBikeLoadingState.INSTANCE, this.serviceBookService.getLoadingState());
   }

   private final void onTestResultsChanged(ComponentTestResultList componentTestResultList) {
      if (componentTestResultList != null) {
         if (this.containsExecutedTests(componentTestResultList)) {
            EntryDetail.ActuatorTestDetails details = new EntryDetail.ActuatorTestDetails(componentTestResultList);
            ServiceBookEntry newServiceBookEntry = new ServiceBookEntry(
               EntryType.COMPONENT_TEST,
               ZonedDateTime.now(),
               this.getOdometer(),
               this.getDealerInformation(),
               getEBikeInformation$default(this, null, null, null, 7, null),
               this.getToolVersion(),
               details,
               null
            );
            this.serviceBookService.addOrReplaceUnsavedEntry(newServiceBookEntry);
         }
      }
   }

   private final boolean containsExecutedTests(ComponentTestResultList componentTestResultList) {
      for (ComponentTestResult componentTestResult : componentTestResultList.getAllResults()) {
         for (ActuatorTestResult actuatorTestResult : componentTestResult.getActuatorTestResults()) {
            for (ActuatorTestStepResult testStepResult : actuatorTestResult.getStepResults().values()) {
               if (!testStepResult.equals(ActuatorTestStepResult.NOT_TESTED)) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   private final void onServiceInspectionChanged(ServiceInspectionResult inspectionResult) {
      if (inspectionResult == null) {
         this.clearUnsavedServiceInspection();
      } else if (this.hasInspectionChecked(inspectionResult)) {
         EntryDetail.ServiceInspectionDetails details = new EntryDetail.ServiceInspectionDetails(inspectionResult);
         ServiceBookEntry newServiceBookEntry = new ServiceBookEntry(
            EntryType.SERVICE_INSPECTION,
            ZonedDateTime.now(),
            this.getOdometer(),
            this.getDealerInformation(),
            getEBikeInformation$default(this, null, null, null, 7, null),
            this.getToolVersion(),
            details,
            null
         );
         this.serviceBookService.addOrReplaceUnsavedEntry(newServiceBookEntry);
      }
   }

   public final boolean hasInspectionChecked(@Nullable ServiceInspectionResult inspectionResult) {
      boolean hasCheckedInspection = false;
      if (inspectionResult != null) {
         for (Map<ServiceAction, ServiceActionResult> inspection : inspectionResult.getInspections().values()) {
            for (ServiceActionResult result : inspection.values()) {
               if (result != ServiceActionResult.NOT_CHECKED) {
                  hasCheckedInspection = true;
                  break;
               }
            }
         }
      }

      return hasCheckedInspection;
   }

   private final void onSoftwareUpdateChanged(SoftwareUpdateResult softwareUpdateResult) {
      if (softwareUpdateResult != null) {
         EntryDetail.SoftwareUpdateDetails details = new EntryDetail.SoftwareUpdateDetails(softwareUpdateResult);
         SoftwareUpdateBikeInfo generalInfo = softwareUpdateResult.getSoftwareUpdateGeneralInfo().getBikeInfo();
         EBikeInformation ebikeInformation = new EBikeInformation(generalInfo.getOemBikeId(), generalInfo.getBrand(), String.valueOf(generalInfo.getSystemId()));
         ServiceBookEntry newServiceBookEntry = new ServiceBookEntry(
            EntryType.SOFTWARE_UPDATE,
            ZonedDateTime.now(),
            generalInfo.getOdometer(),
            this.getDealerInformation(),
            ebikeInformation,
            this.getToolVersion(),
            details,
            null
         );
         this.serviceBookService.addOrReplaceUnsavedEntry(newServiceBookEntry);
      }
   }

   private final Either<ErrorResult, Unit> addUnsavedCustomerReportEntry(EntryDetail.CustomerReportDetails entryDetails, DealerInformation modifiedDealerInfo) {
      LOGGER.debug("Creating new service book entry of type customer report: {}", entryDetails.getReportData());
      ServiceBookEntry newServiceBookEntryRaw;
      EntryType entryType = EntryType.CUSTOMER_REPORT;
      ZonedDateTime entryDate = ZonedDateTime.now();
      Long odometer = this.getOdometer();
      DealerInformation dealerInformation = modifiedDealerInfo;
      if (modifiedDealerInfo == null) {
         dealerInformation = this.getDealerInformation();
      }

      newServiceBookEntryRaw = new ServiceBookEntry(
         entryType, entryDate, odometer, dealerInformation, getEBikeInformation$default(this, null, null, null, 7, null), this.getToolVersion(), entryDetails, null
      );
      ServiceBookEntry newServiceBookEntry = newServiceBookEntryRaw;
      return this.serviceBookService.addOrReplaceUnsavedEntry(newServiceBookEntry);
   }

   private final Either<ErrorResult, Unit> updateSystemId() {
      LOGGER.debug("Requesting System ID change in OBC.");
      Either bikeIdChangeInformation = this.createBikeIdChangeInformation();
      Either result;
      if (bikeIdChangeInformation.isLeft()) {
         result = Either.left(bikeIdChangeInformation.getLeft());
         Intrinsics.checkNotNullExpressionValue(result, "{\n      Either.left(bike\u2026geInformation.left)\n    }");
      } else {
         ServiceBookService serviceBookServiceLocal = this.serviceBookService;
         Object bikeIdChangeInformationRight = bikeIdChangeInformation.getRight();
         Intrinsics.checkNotNullExpressionValue(bikeIdChangeInformationRight, "bikeIdChangeInformation.right");
         result = serviceBookServiceLocal.updateBikeIdInCloudSync((BikeIdChangeInformation)bikeIdChangeInformationRight);
      }

      return result;
   }

   private final Either<ErrorResult, BikeIdChangeInformation> createBikeIdChangeInformation() {
      UUID bduBikeId = this.getBus().read(DriveUnit.INSTANCE.getDataPoints().getBikeId());
      UUID brcBikeId = this.getBus().read(RemoteControl.INSTANCE.getDataPoints().getBikeId());
      TYPE_VARIANT brcTypeVariant = this.getBus().read(RemoteControl.INSTANCE.getDataPoints().getTypeVariant());
      if (brcTypeVariant == null) {
         brcTypeVariant = TYPE_VARIANT.REMOTE_CONTROL_UNKNOWN;
      }

      String oemBikeId = this.getBus().read(DriveUnit.INSTANCE.getDataPoints().getOemBikeId());
      String brandId = this.getBus().read(DriveUnit.INSTANCE.getDataPoints().getOemBrandIdentifier());
      Long odometer = this.getOdometer();
      if (bduBikeId != null && odometer != null) {
         BikeIdChangeResult bikeIdChangeResult = new BikeIdChangeResult(brcBikeId, bduBikeId, brcTypeVariant);
         Either rightResult = Either.right(
            new BikeIdChangeInformation(bikeIdChangeResult, odometer, this.getDealerInformation(), oemBikeId, brandId, this.getToolVersion())
         );
         Intrinsics.checkNotNullExpressionValue(rightResult, "right(\n      BikeIdChang\u2026       getToolVersion()))");
         return rightResult;
      } else {
         Either leftResult = Either.left(new ErrorMessage("Couldn't read all necessary information needed for bike Id change request in OBC."));
         Intrinsics.checkNotNullExpressionValue(leftResult, "left(\n        ErrorResul\u2026change request in OBC.\"))");
         return leftResult;
      }
   }

   private final void registerMethods() {
      this.registerMethodWrapped(ServiceBookAddress.Methods.UnsavedEntries.INSTANCE, new ServiceBookParticipant.registerMethods$1(this));
      this.registerMethodWrapped(ServiceBookAddress.Methods.FetchEntriesForCurrentBikeFromCloud.INSTANCE, new ServiceBookParticipant.registerMethods$2(this));
      this.registerMethodWrapped(ServiceBookAddress.Methods.IsServiceBookNonEmptyForId.INSTANCE, new ServiceBookParticipant.registerMethods$3(this));
      this.registerMethodWrapped(ServiceBookAddress.Methods.UploadEntriesToCloud.INSTANCE, new ServiceBookParticipant.registerMethods$4(this));
      this.registerMethodWrapped(ServiceBookAddress.Methods.GrantConsentForCurrentBike.INSTANCE, new ServiceBookParticipant.registerMethods$5(this));
      this.registerMethodWrapped(ServiceBookAddress.Methods.DiscardUnsavedEntries.INSTANCE, new ServiceBookParticipant.registerMethods$6(this));
      this.registerMethod(ServiceBookAddress.Methods.DeleteEntryFromCloud.INSTANCE, new ServiceBookParticipant.registerMethods$7(this));
      this.registerMethodWrapped(ServiceBookAddress.Methods.DeleteAllEntriesOfCurrentBikeFromCloud.INSTANCE, new ServiceBookParticipant.registerMethods$8(this));
      this.registerMethod(ServiceBookAddress.Methods.AddUnsavedCustomerReportEntry.INSTANCE, new ServiceBookParticipant.registerMethods$9(this));
      this.registerMethodWrapped(ServiceBookAddress.Methods.UpdateSystemIdInCloud.INSTANCE, new ServiceBookParticipant.registerMethods$10(this));
   }

   private final boolean isServiceBookNonEmptyForId(UUID systemId) {
      return systemId != null && this.serviceBookService.isServiceBookNonEmptyForIdSync(systemId);
   }

   private final List<ServiceBookEntry> getUnsavedEntriesSnapshot(UUID systemId) {
      return this.serviceBookService.getUnsavedEntriesSnapshot(systemId);
   }

   private final Either<ErrorResult, Unit> clearUnsavedComponentTest() {
      List currentEntries = this.serviceBookService.getUnsavedEntriesSnapshotOfCurrentBike();
      Iterable $this$filter$iv = currentEntries;
      Iterable $this$filterTo$iv$iv = $this$filter$iv;
      var destination$iv$iv = new ArrayList();

      for (Object element$iv$iv : $this$filterTo$iv$iv) {
         ServiceBookEntry it = (ServiceBookEntry)element$iv$iv;
         if (it.getEntryType() == EntryType.COMPONENT_TEST) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      List entriesToBeRemoved = (List)destination$iv$iv;
      return this.serviceBookService.removeUnsavedEntries(entriesToBeRemoved);
   }

   private final Either<ErrorResult, Unit> clearUnsavedServiceInspection() {
      List currentEntries = this.serviceBookService.getUnsavedEntriesSnapshotOfCurrentBike();
      Iterable $this$filter$iv = currentEntries;
      Iterable $this$filterTo$iv$iv = $this$filter$iv;
      var destination$iv$iv = new ArrayList();

      for (Object element$iv$iv : $this$filterTo$iv$iv) {
         ServiceBookEntry it = (ServiceBookEntry)element$iv$iv;
         if (it.getEntryType() == EntryType.SERVICE_INSPECTION) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      List entriesToBeRemoved = (List)destination$iv$iv;
      return this.serviceBookService.removeUnsavedEntries(entriesToBeRemoved);
   }

   private final Either<ErrorResult, Unit> discardUnsavedEntries(List<ServiceBookEntry> entriesToBeDiscarded) {
      return this.serviceBookService.removeUnsavedEntries(entriesToBeDiscarded);
   }

   private final SubscribableProgress uploadEntriesToCloud(List<ServiceBookEntry> entriesToBeUploaded) {
      return this.serviceBookService.uploadEntriesToCloud(entriesToBeUploaded);
   }

   private final void fetchEntriesForCurrentBikeFromCloud() {
      this.serviceBookService.fetchEntriesForCurrentBikeFromCloudAsync();
   }

   private final Either<ErrorResult, Unit> deleteEntryFromCloud(ServiceBookEntry entry) {
      return this.serviceBookService.deleteEntryFromCloudSync(entry);
   }

   private final Either<ErrorResult, Unit> deleteAllEntriesOfCurrentBikeFromCloud() {
      return this.serviceBookService.deleteAllEntriesOfCurrentBikeFromCloudSync();
   }

   public final void onServiceStateChange$bdp_domain() {
      this.updateUnsavedEntriesOfCurrentBikeDataPoint();
      this.updateUnsavedEntriesOfLastMissingBikeDataPoint();
      this.updateSavedEntriesOfCurrentBikeDataPoint();
      this.updateSavedEntriesOfCurrentBikeLoadingStateDataPoint();
      this.updateDeactivatedEntriesOfCurrentBikeDataPoint();
      this.updateIdConflictForCurrentBikeDataPoint();
      this.updateConsentGrantedForCurrentBikeDataPoint();
      this.updateIdsOfMissingSystemsWithUnsavedEntries();
   }

   private final void updateUnsavedEntriesOfCurrentBikeDataPoint() {
      List oldValue = this.readOwn(ServiceBookAddress.DataPoints.UnsavedEntriesOfCurrentBike.INSTANCE);
      List newValue = this.serviceBookService.getUnsavedEntriesSnapshot(this.serviceBookService.getBikeSession().getBikeId());
      if (!Intrinsics.areEqual(newValue, oldValue)) {
         this.update(ServiceBookAddress.DataPoints.UnsavedEntriesOfCurrentBike.INSTANCE, newValue);
      }
   }

   private final void updateUnsavedEntriesOfLastMissingBikeDataPoint() {
      List oldValue = this.readOwn(ServiceBookAddress.DataPoints.UnsavedEntriesOfLastMissingBike.INSTANCE);
      List newValue = this.serviceBookService.getUnsavedEntriesSnapshot(this.serviceBookService.evaluateIdOfLastMissingSystemWithUnsavedEntries());
      if (!Intrinsics.areEqual(newValue, oldValue)) {
         this.update(ServiceBookAddress.DataPoints.UnsavedEntriesOfLastMissingBike.INSTANCE, newValue);
      }
   }

   private final void updateSavedEntriesOfCurrentBikeLoadingStateDataPoint() {
      LoadingState oldValue = this.readOwn(ServiceBookAddress.DataPoints.SavedEntriesOfCurrentBikeLoadingState.INSTANCE);
      LoadingState newValue = this.serviceBookService.getLoadingState();
      if (newValue != oldValue) {
         this.update(ServiceBookAddress.DataPoints.SavedEntriesOfCurrentBikeLoadingState.INSTANCE, newValue);
      }
   }

   private final void updateSavedEntriesOfCurrentBikeDataPoint() {
      List oldValue = this.readOwn(ServiceBookAddress.DataPoints.SavedEntriesOfCurrentBike.INSTANCE);
      List newValue = this.serviceBookService.getSavedEntriesSnapshotOfCurrentBike();
      if (!Intrinsics.areEqual(newValue, oldValue)) {
         this.update(ServiceBookAddress.DataPoints.SavedEntriesOfCurrentBike.INSTANCE, newValue);
      }
   }

   private final void updateDeactivatedEntriesOfCurrentBikeDataPoint() {
      DeactivatedServiceBookEntries oldValue = this.readOwn(ServiceBookAddress.DataPoints.DeactivatedEntriesOfCurrentBike.INSTANCE);
      DeactivatedServiceBookEntries newValue = this.serviceBookService.getDeactivatedEntriesOfCurrentBike();
      if (!Intrinsics.areEqual(newValue, oldValue)) {
         this.update(ServiceBookAddress.DataPoints.DeactivatedEntriesOfCurrentBike.INSTANCE, newValue);
      }
   }

   private final Either<ErrorResult, Unit> grantConsentForCurrentBike() {
      return this.serviceBookService.grantConsentForCurrentBike();
   }

   private final void updateConsentGrantedForCurrentBikeDataPoint() {
      boolean newValue = this.serviceBookService.isConsentGranted(this.serviceBookService.getBikeSession().getBikeId());
      Boolean oldValue = this.getBus().read(ServiceBookAddress.DataPoints.ConsentGrantedForCurrentBike.INSTANCE);
      if (!Intrinsics.areEqual(oldValue, newValue)) {
         this.update(ServiceBookAddress.DataPoints.ConsentGrantedForCurrentBike.INSTANCE, newValue);
      }
   }

   private final void updateIdConflictForCurrentBikeDataPoint() {
      boolean newValue = this.serviceBookService.getBikeSession().hasIdConflict();
      Boolean oldValue = this.getBus().read(ServiceBookAddress.DataPoints.IdConflict.INSTANCE);
      if (!Intrinsics.areEqual(oldValue, newValue)) {
         this.update(ServiceBookAddress.DataPoints.IdConflict.INSTANCE, newValue);
      }
   }

   private final void updateIdsOfMissingSystemsWithUnsavedEntries() {
      LinkedList newValue = this.serviceBookService.evaluateIdsOfMissingSystemsWithUnsavedEntries();
      List oldValue = this.getBus().read(ServiceBookAddress.DataPoints.IdsOfMissingSystemsWithUnsavedServices.INSTANCE);
      if (!Intrinsics.areEqual(oldValue, newValue)) {
         this.update(ServiceBookAddress.DataPoints.IdsOfMissingSystemsWithUnsavedServices.INSTANCE, newValue);
      }
   }

   private final Long getOdometer() {
      return this.getBus().read(DriveUnit.INSTANCE.getDataPoints().getOdometer());
   }

   private final DealerInformation getDealerInformation() {
      UserProfileData userProfile;
      String shopValue;
      label51: {
         userProfile = this.getBus().read(Profile.INSTANCE);
         if (userProfile != null) {
            IbdUserProfileDto nameIbdProfile = userProfile.getIbd();
            if (nameIbdProfile != null) {
               IbdUserProfileShopDto nameShop = nameIbdProfile.getShop();
               if (nameShop != null) {
                  shopValue = nameShop.getName();
                  if (shopValue != null) {
                     break label51;
                  }
               }
            }
         }

         shopValue = "";
      }

      String name;
      label44: {
         name = shopValue;
         if (userProfile != null) {
            IbdUserProfileDto streetIbdProfile = userProfile.getIbd();
            if (streetIbdProfile != null) {
               IbdUserProfileShopDto streetShop = streetIbdProfile.getShop();
               if (streetShop != null) {
                  shopValue = streetShop.getStreet();
                  if (shopValue != null) {
                     break label44;
                  }
               }
            }
         }

         shopValue = "";
      }

      String street;
      label37: {
         street = shopValue;
         if (userProfile != null) {
            IbdUserProfileDto postalCodeIbdProfile = userProfile.getIbd();
            if (postalCodeIbdProfile != null) {
               IbdUserProfileShopDto postalCodeShop = postalCodeIbdProfile.getShop();
               if (postalCodeShop != null) {
                  shopValue = postalCodeShop.getPostalCode();
                  if (shopValue != null) {
                     break label37;
                  }
               }
            }
         }

         shopValue = "";
      }

      String cityName;
      label30: {
         if (userProfile != null) {
            IbdUserProfileDto cityIbdProfile = userProfile.getIbd();
            if (cityIbdProfile != null) {
               IbdUserProfileShopDto cityShop = cityIbdProfile.getShop();
               if (cityShop != null) {
                  cityName = cityShop.getCity();
                  if (cityName != null) {
                     break label30;
                  }
               }
            }
         }

         cityName = "";
      }

      String city = shopValue + " " + cityName;
      return new DealerInformation(name, street, city);
   }

   private final EBikeInformation getEBikeInformation(String defaultOemBikeId, String defaultBrandName, String defaultSystemId) {
      String ebikeValue = this.getBus().read(DriveUnit.INSTANCE.getDataPoints().getOemBikeId());
      if (ebikeValue == null) {
         ebikeValue = defaultOemBikeId;
      }

      String oemBikeId = ebikeValue;
      ebikeValue = this.getBus().read(DriveUnit.INSTANCE.getDataPoints().getOemBrandName());
      if (ebikeValue == null) {
         ebikeValue = defaultBrandName;
      }

      String brandName;
      label16: {
         brandName = ebikeValue;
         UUID bikeId = this.serviceBookService.getBikeSession().getBikeId();
         if (bikeId != null) {
            ebikeValue = bikeId.toString();
            if (ebikeValue != null) {
               break label16;
            }
         }

         ebikeValue = defaultSystemId;
      }

      Intrinsics.checkNotNullExpressionValue(ebikeValue, "serviceBookService.bikeS\u2026ring() ?: defaultSystemId");
      String systemId = ebikeValue;
      return new EBikeInformation(oemBikeId, brandName, systemId);
   }

   static EBikeInformation getEBikeInformation$default(
      ServiceBookParticipant this$0,
      String defaultOemBikeId,
      String defaultBrandName,
      String defaultSystemId,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         defaultOemBikeId = "";
      }

      if ((mask & 2) != 0) {
         defaultBrandName = "";
      }

      if ((mask & 4) != 0) {
         defaultSystemId = "";
      }

      return this$0.getEBikeInformation(defaultOemBikeId, defaultBrandName, defaultSystemId);
   }

   private final String getToolVersion() {
      Either toolVersion = this.getBus().rpcSync(GetCurrentBdpVersion.INSTANCE);
      String toolVersionString = toolVersion.orElse(new Semver("0.0.0")).toString();
      Intrinsics.checkNotNullExpressionValue(toolVersionString, "toolVersion.orElse(Semver(\"0.0.0\")).toString()");
      return toolVersionString;
   }

   private static final Object registerSubscriptions$onSoftwareUpdateChanged(
      ServiceBookParticipant $this$registerSubscriptions_u24onSoftwareUpdateChanged, SoftwareUpdateResult p0, Continuation $completion
   ) {
      $this$registerSubscriptions_u24onSoftwareUpdateChanged.onSoftwareUpdateChanged(p0);
      return Unit.INSTANCE;
   }

   public static final void access$onTestResultsChanged(ServiceBookParticipant $this, ComponentTestResultList componentTestResultList) {
      $this.onTestResultsChanged(componentTestResultList);
   }

   public static final void access$onServiceInspectionChanged(ServiceBookParticipant $this, ServiceInspectionResult inspectionResult) {
      $this.onServiceInspectionChanged(inspectionResult);
   }

   public static final ServiceBookService access$getServiceBookService$p(ServiceBookParticipant $this) {
      return $this.serviceBookService;
   }

   public static final Object access$registerSubscriptions$onSoftwareUpdateChanged(
      ServiceBookParticipant $receiver, SoftwareUpdateResult p0, Continuation $completion
   ) {
      return registerSubscriptions$onSoftwareUpdateChanged($receiver, p0, $completion);
   }

   public static final Either access$clearUnsavedComponentTest(ServiceBookParticipant $this) {
      return $this.clearUnsavedComponentTest();
   }

   public static final List access$getUnsavedEntriesSnapshot(ServiceBookParticipant $this, UUID systemId) {
      return $this.getUnsavedEntriesSnapshot(systemId);
   }

   public static final void access$fetchEntriesForCurrentBikeFromCloud(ServiceBookParticipant $this) {
      $this.fetchEntriesForCurrentBikeFromCloud();
   }

   public static final boolean access$isServiceBookNonEmptyForId(ServiceBookParticipant $this, UUID systemId) {
      return $this.isServiceBookNonEmptyForId(systemId);
   }

   public static final SubscribableProgress access$uploadEntriesToCloud(ServiceBookParticipant $this, List entriesToBeUploaded) {
      return $this.uploadEntriesToCloud(entriesToBeUploaded);
   }

   public static final Either access$grantConsentForCurrentBike(ServiceBookParticipant $this) {
      return $this.grantConsentForCurrentBike();
   }

   public static final Either access$discardUnsavedEntries(ServiceBookParticipant $this, List entriesToBeDiscarded) {
      return $this.discardUnsavedEntries(entriesToBeDiscarded);
   }

   public static final Either access$deleteEntryFromCloud(ServiceBookParticipant $this, ServiceBookEntry entry) {
      return $this.deleteEntryFromCloud(entry);
   }

   public static final Either access$deleteAllEntriesOfCurrentBikeFromCloud(ServiceBookParticipant $this) {
      return $this.deleteAllEntriesOfCurrentBikeFromCloud();
   }

   public static final Either access$addUnsavedCustomerReportEntry(
      ServiceBookParticipant $this, EntryDetail.CustomerReportDetails entryDetails, DealerInformation modifiedDealerInfo
   ) {
      return $this.addUnsavedCustomerReportEntry(entryDetails, modifiedDealerInfo);
   }

   public static final Either access$updateSystemId(ServiceBookParticipant $this) {
      return $this.updateSystemId();
   }

   static {
      Logger logger = LoggerFactory.getLogger(ServiceBookParticipant.class);
      Intrinsics.checkNotNullExpressionValue(logger, "getLogger(ServiceBookParticipant::class.java)");
      LOGGER = logger;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookParticipant$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "bdp-domain"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n\u00a2\u0006\u0002\b\u0005",
      d2 = {"<anonymous>", "", "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;", "it", "Ljava/util/UUID;", "invoke"}
   )
   static final class registerMethods$1 extends Lambda<List<? extends ServiceBookEntry>> implements Function1<UUID, List<? extends ServiceBookEntry>> {
      final ServiceBookParticipant this$0;

      registerMethods$1(ServiceBookParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final List<ServiceBookEntry> invoke(@NotNull UUID it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return ServiceBookParticipant.access$getUnsavedEntriesSnapshot(this.this$0, it);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004",
      d2 = {"<anonymous>", "", "it", "invoke", "(Lkotlin/Unit;)V"}
   )
   static final class registerMethods$10 extends Lambda implements Function1 {
      final ServiceBookParticipant this$0;

      registerMethods$10(ServiceBookParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      public final void invoke(@NotNull Unit it) {
         Intrinsics.checkNotNullParameter(it, "it");
         ServiceBookParticipant.access$updateSystemId(this.this$0);
      }

      // Brückenmethode wie im Kotlin-Bytecode (FunctionN roh implementiert)
      public Object invoke(Object p1) {
         this.invoke((Unit)p1);
         return Unit.INSTANCE;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004",
      d2 = {"<anonymous>", "", "it", "invoke", "(Lkotlin/Unit;)V"}
   )
   static final class registerMethods$2 extends Lambda implements Function1 {
      final ServiceBookParticipant this$0;

      registerMethods$2(ServiceBookParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      public final void invoke(@NotNull Unit it) {
         Intrinsics.checkNotNullParameter(it, "it");
         ServiceBookParticipant.access$fetchEntriesForCurrentBikeFromCloud(this.this$0);
      }

      // Brückenmethode wie im Kotlin-Bytecode (FunctionN roh implementiert)
      public Object invoke(Object p1) {
         this.invoke((Unit)p1);
         return Unit.INSTANCE;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {"<anonymous>", "", "it", "Ljava/util/UUID;", "invoke", "(Ljava/util/UUID;)Ljava/lang/Boolean;"}
   )
   static final class registerMethods$3 extends Lambda<Boolean> implements Function1<UUID, Boolean> {
      final ServiceBookParticipant this$0;

      registerMethods$3(ServiceBookParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Boolean invoke(@NotNull UUID it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return ServiceBookParticipant.access$isServiceBookNonEmptyForId(this.this$0, it);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n\u00a2\u0006\u0002\b\u0005",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;",
            "it",
            "",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;",
            "invoke"
      }
   )
   static final class registerMethods$4 extends Lambda implements Function1 {
      final ServiceBookParticipant this$0;

      registerMethods$4(ServiceBookParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final SubscribableProgress invoke(@NotNull List<ServiceBookEntry> it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return ServiceBookParticipant.access$uploadEntriesToCloud(this.this$0, it);
      }

      // Brückenmethode wie im Kotlin-Bytecode (FunctionN roh implementiert)
      public Object invoke(Object p1) {
         return this.invoke((List)p1);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "it",
            "invoke",
            "(Lkotlin/Unit;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;"
      }
   )
   static final class registerMethods$5 extends Lambda<Either<ErrorResult, Unit>> implements Function1<Unit, Either<ErrorResult, Unit>> {
      final ServiceBookParticipant this$0;

      registerMethods$5(ServiceBookParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, Unit> invoke(@NotNull Unit it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return ServiceBookParticipant.access$grantConsentForCurrentBike(this.this$0);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\n\u00a2\u0006\u0002\b\u0007",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "it",
            "",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;",
            "invoke"
      }
   )
   static final class registerMethods$6
      extends Lambda
      implements Function1 {
      final ServiceBookParticipant this$0;

      registerMethods$6(ServiceBookParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, Unit> invoke(@NotNull List<ServiceBookEntry> it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return ServiceBookParticipant.access$discardUnsavedEntries(this.this$0, it);
      }

      // Brückenmethode wie im Kotlin-Bytecode (FunctionN roh implementiert)
      public Object invoke(Object p1) {
         return this.invoke((List)p1);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "it",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;",
            "invoke"
      }
   )
   static final class registerMethods$7 extends Lambda<Either<ErrorResult, Unit>> implements Function1<ServiceBookEntry, Either<ErrorResult, Unit>> {
      final ServiceBookParticipant this$0;

      registerMethods$7(ServiceBookParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, Unit> invoke(@NotNull ServiceBookEntry it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return ServiceBookParticipant.access$deleteEntryFromCloud(this.this$0, it);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "it",
            "invoke",
            "(Lkotlin/Unit;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;"
      }
   )
   static final class registerMethods$8 extends Lambda<Either<ErrorResult, Unit>> implements Function1<Unit, Either<ErrorResult, Unit>> {
      final ServiceBookParticipant this$0;

      registerMethods$8(ServiceBookParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, Unit> invoke(@NotNull Unit it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return ServiceBookParticipant.access$deleteAllEntriesOfCurrentBikeFromCloud(this.this$0);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0005H\n\u00a2\u0006\u0002\b\b",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "it",
            "Lkotlin/Pair;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetail$CustomerReportDetails;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/DealerInformation;",
            "invoke"
      }
   )
   static final class registerMethods$9
      extends Lambda
      implements Function1 {
      final ServiceBookParticipant this$0;

      registerMethods$9(ServiceBookParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, Unit> invoke(@NotNull Pair<EntryDetail.CustomerReportDetails, DealerInformation> it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return ServiceBookParticipant.access$addUnsavedCustomerReportEntry(
            this.this$0, (EntryDetail.CustomerReportDetails)it.getFirst(), (DealerInformation)it.getSecond()
         );
      }

      // Brückenmethode wie im Kotlin-Bytecode (FunctionN roh implementiert)
      public Object invoke(Object p1) {
         return this.invoke((Pair)p1);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002",
      d2 = {"<anonymous>", "", "invoke"}
   )
   static final class registerServiceCallback$1 extends Lambda implements Function0 {
      final ServiceBookParticipant this$0;

      registerServiceCallback$1(ServiceBookParticipant $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      // Kotlin: 'void invoke()' + Brücke 'Object invoke()'; Java erlaubt nur eine -> Brücke mit Rumpf von invoke()V
      public final Object invoke() {
         this.this$0.onServiceStateChange$bdp_domain();
         return Unit.INSTANCE;
      }
   }

   @DebugMetadata(
      f = "ServiceBookParticipant.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookParticipant$registerSubscriptions$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/data/serviceinspection/ServiceInspectionResult;"}
   )
   static final class registerSubscriptions$2 extends SuspendLambda implements Function2<ServiceInspectionResult, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final ServiceBookParticipant this$0;

      registerSubscriptions$2(ServiceBookParticipant $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               ServiceInspectionResult it = (ServiceInspectionResult)this.L$0;
               ServiceBookParticipant.access$onServiceInspectionChanged(this.this$0, it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         ServiceBookParticipant.registerSubscriptions$2 continuation = new ServiceBookParticipant.registerSubscriptions$2(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable ServiceInspectionResult p1, @Nullable Continuation<? super Unit> p2) {
         return ((ServiceBookParticipant.registerSubscriptions$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "ServiceBookParticipant.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookParticipant$registerSubscriptions$3"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession;"}
   )
   static final class registerSubscriptions$3 extends SuspendLambda implements Function2<BikeSession, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final ServiceBookParticipant this$0;

      registerSubscriptions$3(ServiceBookParticipant $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               BikeSession it = (BikeSession)this.L$0;
               ServiceBookParticipant.access$getServiceBookService$p(this.this$0).updateBikeSession(it);
               if (it.isRelevantBikeConnected()) {
                  List unsavedEntries = this.this$0.readOwn(ServiceBookAddress.DataPoints.UnsavedEntriesOfCurrentBike.INSTANCE);
                  List unsavedEntriesOrEmpty = unsavedEntries;
                  if (unsavedEntries == null) {
                     unsavedEntriesOrEmpty = CollectionsKt.emptyList();
                  }

                  if (!unsavedEntriesOrEmpty.isEmpty()) {
                     this.this$0.getBus().publish(ServiceBookAddress.Events.BikeReconnectedWithExistingUnsavedEntries.INSTANCE);
                  }
               }

               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         ServiceBookParticipant.registerSubscriptions$3 continuation = new ServiceBookParticipant.registerSubscriptions$3(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull BikeSession p1, @Nullable Continuation<? super Unit> p2) {
         return ((ServiceBookParticipant.registerSubscriptions$3)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {"<anonymous>", "", "it", "", "invoke", "(Lkotlin/Unit;)Ljava/lang/Object;"}
   )
   static final class registerSubscriptions$5 extends Lambda<Object> implements Function1<Unit, Object> {
      final ServiceBookParticipant this$0;

      registerSubscriptions$5(ServiceBookParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @Nullable
      public final Object invoke(@Nullable Unit it) {
         return ServiceBookParticipant.access$clearUnsavedComponentTest(this.this$0);
      }
   }

   // REKONSTRUIERT aus Bytecode: synthetische Kotlin-Funktionsreferenz ServiceBookParticipant::onTestResultsChanged (fehlte im Decompilat)
   static final class registerSubscriptions$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 {
      registerSubscriptions$1(Object p0) {
         super(1, p0, com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookParticipant.class, "onTestResultsChanged", "onTestResultsChanged(Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestResultList;)V", 0);
      }

      public final void invoke(com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ComponentTestResultList p0) {
         com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookParticipant.access$onTestResultsChanged((com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookParticipant)this.receiver, p0);
      }

      // Brückenmethode wie im Kotlin-Bytecode
      public Object invoke(Object p1) {
         this.invoke((com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ComponentTestResultList)p1);
         return kotlin.Unit.INSTANCE;
      }
   }

   // REKONSTRUIERT aus Bytecode: synthetische Kotlin-Funktionsreferenz (suspend, adaptiert) ServiceBookParticipant::onSoftwareUpdateChanged
   static final class registerSubscriptions$4 extends kotlin.jvm.internal.AdaptedFunctionReference implements kotlin.jvm.functions.Function2, kotlin.coroutines.jvm.internal.SuspendFunction {
      registerSubscriptions$4(Object p0) {
         super(2, p0, com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookParticipant.class, "onSoftwareUpdateChanged", "onSoftwareUpdateChanged(Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/SoftwareUpdateResult;)V", 4);
      }

      public final Object invoke(com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.SoftwareUpdateResult p0, kotlin.coroutines.Continuation p1) {
         return com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookParticipant.access$registerSubscriptions$onSoftwareUpdateChanged((com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookParticipant)access$getReceiver$p(this), p0, p1);
      }

      // Brückenmethode wie im Kotlin-Bytecode
      public Object invoke(Object p1, Object p2) {
         return this.invoke((com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.SoftwareUpdateResult)p1, (kotlin.coroutines.Continuation)p2);
      }

      public static final Object access$getReceiver$p(registerSubscriptions$4 $this) {
         return $this.receiver;
      }
   }
}
