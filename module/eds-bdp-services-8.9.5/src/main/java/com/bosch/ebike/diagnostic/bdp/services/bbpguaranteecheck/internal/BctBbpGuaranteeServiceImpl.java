package com.bosch.ebike.diagnostic.bdp.services.bbpguaranteecheck.internal;

import com.bosch.ebike.diagnostic.bdp.services.bbpguaranteecheck.api.BctBbpGuaranteeService;
import com.bosch.ebike.diagnostic.bdp.services.bbpguaranteecheck.api.TestResultAssessment;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctService;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.DataPoints.MeasuredCapacity;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.DataPoints.Status;
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctStatusInfo;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails;
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus;
import com.bosch.ebike.diagnostic.domain.common.bbpguaranteecheck.api.BatteryUsage;
import com.bosch.ebike.diagnostic.domain.common.bbpguaranteecheck.api.BbpGuaranteeDetails;
import com.bosch.ebike.diagnostic.domain.common.bbpguaranteecheck.api.BbpGuaranteeService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.FormatStyle;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\b\u0003\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ3\u0010\"\u001a\u0004\u0018\u00010\u000e2\u0006\u0010#\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\fH\u0002\u00a2\u0006\u0002\u0010$J\b\u0010%\u001a\u00020&H\u0014J\u0010\u0010\u0018\u001a\u00020&2\u0006\u0010'\u001a\u00020\u000eH\u0016J3\u0010!\u001a\u00020\u00132\b\u0010\u0019\u001a\u0004\u0018\u00010\u000e2\u0006\u0010#\u001a\u00020\u001b2\b\u0010(\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010+H\u0002\u00a2\u0006\u0002\u0010,J\u0010\u0010-\u001a\u00020&2\u0006\u0010.\u001a\u00020\u001bH\u0002J\u0012\u0010/\u001a\u00020&2\b\u0010\u0014\u001a\u0004\u0018\u00010\fH\u0016J\u0012\u00100\u001a\u00020&2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0010H\u0016R\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00158VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00158VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00158VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001d\u0010\u0017R\u001c\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00158VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001f\u0010\u0017R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00130\u00158VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b!\u0010\u0017\u00a8\u00061",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/services/bbpguaranteecheck/internal/BctBbpGuaranteeServiceImpl;",
         "Lcom/bosch/ebike/diagnostic/bdp/services/bbpguaranteecheck/api/BctBbpGuaranteeService;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "bctService",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctService;",
         "bbpGuaranteeService",
         "Lcom/bosch/ebike/diagnostic/domain/common/bbpguaranteecheck/api/BbpGuaranteeService;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "(Lcom/bosch/ebike/diagnostic/domain/bct/api/client/BctService;Lcom/bosch/ebike/diagnostic/domain/common/bbpguaranteecheck/api/BbpGuaranteeService;Lcom/bosch/ebike/diagnostic/common/bus/Bus;)V",
         "_batteryUsage",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "Lcom/bosch/ebike/diagnostic/domain/common/bbpguaranteecheck/api/BatteryUsage;",
         "_isInGuarantee",
         "",
         "_manufacturingDate",
         "Ljava/time/LocalDate;",
         "_purchasingDate",
         "_testResultAssessment",
         "Lcom/bosch/ebike/diagnostic/bdp/services/bbpguaranteecheck/api/TestResultAssessment;",
         "batteryUsage",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getBatteryUsage",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "forceInGuaranteeToNull",
         "isInGuarantee",
         "lastSeenBbpDetails",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;",
         "manufacturingDate",
         "getManufacturingDate",
         "purchasingDate",
         "getPurchasingDate",
         "testResultAssessment",
         "getTestResultAssessment",
         "calculateIsInGuarantee",
         "bbpDetails",
         "(Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;ZLjava/time/LocalDate;Lcom/bosch/ebike/diagnostic/domain/common/bbpguaranteecheck/api/BatteryUsage;)Ljava/lang/Boolean;",
         "doInit",
         "",
         "forced",
         "measuredCapacity",
         "",
         "status",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;",
         "(Ljava/lang/Boolean;Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;Ljava/lang/Integer;Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;)Lcom/bosch/ebike/diagnostic/bdp/services/bbpguaranteecheck/api/TestResultAssessment;",
         "resetPurchasingDateAndBatteryUsageIfBbpChanged",
         "newBbpDetails",
         "setBatteryUsage",
         "setPurchasingDate",
         "eds-bdp-services"
   }
)
public final class BctBbpGuaranteeServiceImpl extends AbstractService implements BctBbpGuaranteeService {
   @NotNull
   private final BctService bctService;
   @NotNull
   private final BbpGuaranteeService bbpGuaranteeService;
   @NotNull
   private final Bus bus;
   @NotNull
   private final MutableStateFlow<Boolean> _isInGuarantee;
   @NotNull
   private final MutableStateFlow<TestResultAssessment> _testResultAssessment;
   @NotNull
   private final MutableStateFlow<LocalDate> _purchasingDate;
   @NotNull
   private final MutableStateFlow<BatteryUsage> _batteryUsage;
   @NotNull
   private final MutableStateFlow<LocalDate> _manufacturingDate;
   @NotNull
   private final MutableStateFlow<Boolean> forceInGuaranteeToNull;
   @Nullable
   private BbpDetails lastSeenBbpDetails;

   @Inject
   private BctBbpGuaranteeServiceImpl(BctService bctService, BbpGuaranteeService bbpGuaranteeService, Bus bus) {
      super(CollectionsKt.listOf(bctService));
      this.bctService = bctService;
      this.bbpGuaranteeService = bbpGuaranteeService;
      this.bus = bus;
      this._isInGuarantee = AbstractService.Companion.state();
      this._testResultAssessment = AbstractService.Companion.state(TestResultAssessment.INCOMPLETE_BBP_DATA_AND_NO_CAPACITY_TEST);
      this._purchasingDate = AbstractService.Companion.state();
      this._batteryUsage = AbstractService.Companion.state();
      this._manufacturingDate = AbstractService.Companion.state();
      this.forceInGuaranteeToNull = AbstractService.Companion.state(false);
   }

   @Override
   protected void doInit() {
      FlowKt.launchIn(
         FlowKt.combine(
            this.bctService.getBbpDetails(),
            this.forceInGuaranteeToNull,
            this._purchasingDate,
            this._batteryUsage,
            new BctBbpGuaranteeServiceImpl.doInit$1(this, null)
         ),
         this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.combine(
            this._isInGuarantee,
            this.bctService.getBbpDetails(),
            BusFlowKt.busFlow(this.bus, MeasuredCapacity.INSTANCE),
            BusFlowKt.busFlow(this.bus, Status.INSTANCE),
            new BctBbpGuaranteeServiceImpl.doInit$2(this, null)
         ),
         this.getScope()
      );
   }

   @NotNull
   @Override
   public StateFlow<Boolean> isInGuarantee() {
      return FlowKt.asStateFlow(this._isInGuarantee);
   }

   @NotNull
   @Override
   public StateFlow<LocalDate> getPurchasingDate() {
      return FlowKt.asStateFlow(this._purchasingDate);
   }

   @NotNull
   @Override
   public StateFlow<LocalDate> getManufacturingDate() {
      return FlowKt.asStateFlow(this._manufacturingDate);
   }

   @NotNull
   @Override
   public StateFlow<BatteryUsage> getBatteryUsage() {
      return FlowKt.asStateFlow(this._batteryUsage);
   }

   @NotNull
   @Override
   public StateFlow<TestResultAssessment> getTestResultAssessment() {
      return FlowKt.asStateFlow(this._testResultAssessment);
   }

   @Override
   public void forceInGuaranteeToNull(boolean forced) {
      this.forceInGuaranteeToNull.setValue(forced);
   }

   @Override
   public void setPurchasingDate(@Nullable LocalDate purchasingDate) {
      this._purchasingDate.setValue(purchasingDate);
   }

   @Override
   public void setBatteryUsage(@Nullable BatteryUsage batteryUsage) {
      this._batteryUsage.setValue(batteryUsage);
   }

   private final Boolean calculateIsInGuarantee(BbpDetails bbpDetails, boolean forceInGuaranteeToNull, LocalDate purchasingDate, BatteryUsage batteryUsage) {
      LocalDate chargeCycles;
      try {
         String manufacturingDateString = bbpDetails.getManufacturingDate();
         LocalDate parsedManufacturingDate;
         if (manufacturingDateString != null) {
            String it = manufacturingDateString;
            parsedManufacturingDate = LocalDate.parse(it, DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM).withLocale(Locale.GERMAN));
         } else {
            parsedManufacturingDate = null;
         }

         chargeCycles = parsedManufacturingDate;
      } catch (DateTimeParseException e) {
         AbstractService.Companion.getLOGGER().warn(e.toString());
         chargeCycles = (LocalDate)null;
      }

      LocalDate manufacturingDate = chargeCycles;
      Double chargeCyclesx = bbpDetails.getFullChargeCycles();
      this._manufacturingDate.setValue(manufacturingDate);
      // Beide Zweige boxed halten: sonst nimmt der Conditional den Typ boolean an und entpackt den null-Zweig (NPE).
      // Bytecode (vorbereitet/eds-bdp-services-8.9.5.jar, Offset 112-116/145): null bzw. Boolean.valueOf(Z).
      return !forceInGuaranteeToNull && manufacturingDate != null && chargeCyclesx != null && purchasingDate != null && batteryUsage != null
         ? Boolean.valueOf(this.bbpGuaranteeService.isInGuarantee(new BbpGuaranteeDetails(manufacturingDate, purchasingDate, chargeCyclesx, batteryUsage)))
         : (Boolean)null;
   }

   private final TestResultAssessment getTestResultAssessment(Boolean isInGuarantee, BbpDetails bbpDetails, Integer measuredCapacity, BctStatusInfo status) {
      Integer nominalCapacity = bbpDetails.getNominalCapacity();
      boolean testSuccessful = BctOperationStatus.MEASUREMENT_FINISHED == (status != null ? status.getOperationStatus() : null);
      boolean testFailed = BctOperationStatus.MEASUREMENT_ERROR == (status != null ? status.getOperationStatus() : null);
      return testFailed
         ? TestResultAssessment.CAPACITY_TEST_FAILED
         : (
            Boolean.FALSE.equals(isInGuarantee)
               ? TestResultAssessment.OUTSIDE_GUARANTEE
               : (
                  isInGuarantee == null && !testSuccessful
                     ? TestResultAssessment.INCOMPLETE_BBP_DATA_AND_NO_CAPACITY_TEST
                     : (
                        !testSuccessful || measuredCapacity == null || measuredCapacity < 0
                           ? TestResultAssessment.NO_CAPACITY_TEST
                           : (
                              isInGuarantee != null && nominalCapacity != null && nominalCapacity > 0
                                 ? (
                                    this.bbpGuaranteeService.isWithinSpec(nominalCapacity, measuredCapacity)
                                       ? TestResultAssessment.WITHIN_GUARANTEE_WITHIN_SPEC
                                       : TestResultAssessment.WITHIN_GUARANTEE_OUTSIDE_SPEC
                                 )
                                 : TestResultAssessment.INCOMPLETE_BBP_DATA
                           )
                     )
               )
         );
   }

   private final void resetPurchasingDateAndBatteryUsageIfBbpChanged(BbpDetails newBbpDetails) {
      String lastSerialNumber = this.lastSeenBbpDetails != null ? this.lastSeenBbpDetails.getSerialNumber() : null;
      String lastPartNumber = this.lastSeenBbpDetails != null ? this.lastSeenBbpDetails.getPartNumber() : null;
      String currentSerialNumber = newBbpDetails.getSerialNumber();
      String currentPartNumber = newBbpDetails.getPartNumber();
      boolean serialNumberChanged = lastSerialNumber != null && currentSerialNumber != null && !Intrinsics.areEqual(currentSerialNumber, lastSerialNumber);
      boolean partNumberChanged = lastPartNumber != null && currentPartNumber != null && !Intrinsics.areEqual(currentPartNumber, lastPartNumber);
      if (serialNumberChanged || partNumberChanged) {
         this._purchasingDate.setValue(null);
         this._batteryUsage.setValue(null);
      }

      if (currentPartNumber != null && currentSerialNumber != null) {
         this.lastSeenBbpDetails = newBbpDetails;
      }
   }

   public static final MutableStateFlow access$get_isInGuarantee$p(BctBbpGuaranteeServiceImpl $this) {
      return $this._isInGuarantee;
   }

   public static final Boolean access$calculateIsInGuarantee(
      BctBbpGuaranteeServiceImpl $this, BbpDetails bbpDetails, boolean forceInGuaranteeToNull, LocalDate purchasingDate, BatteryUsage batteryUsage
   ) {
      return $this.calculateIsInGuarantee(bbpDetails, forceInGuaranteeToNull, purchasingDate, batteryUsage);
   }

   public static final void access$resetPurchasingDateAndBatteryUsageIfBbpChanged(BctBbpGuaranteeServiceImpl $this, BbpDetails newBbpDetails) {
      $this.resetPurchasingDateAndBatteryUsageIfBbpChanged(newBbpDetails);
   }

   public static final MutableStateFlow access$get_testResultAssessment$p(BctBbpGuaranteeServiceImpl $this) {
      return $this._testResultAssessment;
   }

   public static final TestResultAssessment access$getTestResultAssessment(
      BctBbpGuaranteeServiceImpl $this, Boolean isInGuarantee, BbpDetails bbpDetails, Integer measuredCapacity, BctStatusInfo status
   ) {
      return $this.getTestResultAssessment(isInGuarantee, bbpDetails, measuredCapacity, status);
   }

   @DebugMetadata(
      f = "BctBbpGuaranteeServiceImpl.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.services.bbpguaranteecheck.internal.BctBbpGuaranteeServiceImpl$doInit$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "bbpDetails",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;",
            "forceInGuaranteeToNull",
            "",
            "purchasingDate",
            "Ljava/time/LocalDate;",
            "batteryUsage",
            "Lcom/bosch/ebike/diagnostic/domain/common/bbpguaranteecheck/api/BatteryUsage;"
      }
   )
   static final class doInit$1 extends SuspendLambda implements Function5<BbpDetails, Boolean, LocalDate, BatteryUsage, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      boolean Z$0;
      Object L$1;
      Object L$2;
      final BctBbpGuaranteeServiceImpl this$0;

      doInit$1(BctBbpGuaranteeServiceImpl $receiver, Continuation $completion) {
         super(5, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               BbpDetails bbpDetails = (BbpDetails)this.L$0;
               boolean forceInGuaranteeToNull = this.Z$0;
               LocalDate purchasingDate = (LocalDate)this.L$1;
               BatteryUsage batteryUsage = (BatteryUsage)this.L$2;
               BctBbpGuaranteeServiceImpl.access$get_isInGuarantee$p(this.this$0)
                  .setValue(
                     BctBbpGuaranteeServiceImpl.access$calculateIsInGuarantee(this.this$0, bbpDetails, forceInGuaranteeToNull, purchasingDate, batteryUsage)
                  );
               BctBbpGuaranteeServiceImpl.access$resetPurchasingDateAndBatteryUsageIfBbpChanged(this.this$0, bbpDetails);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(@NotNull BbpDetails p1, boolean p2, @Nullable LocalDate p3, @Nullable BatteryUsage p4, @Nullable Continuation<? super Unit> p5) {
         BctBbpGuaranteeServiceImpl.doInit$1 continuation = new BctBbpGuaranteeServiceImpl.doInit$1(this.this$0, p5);
         continuation.L$0 = p1;
         continuation.Z$0 = p2;
         continuation.L$1 = p3;
         continuation.L$2 = p4;
         return continuation.invokeSuspend(Unit.INSTANCE);
      }

      // Bruecke wie im Bytecode: invoke(Object…) -> entpackt Boolean
      @Override
      public Object invoke(BbpDetails p1, Boolean p2, LocalDate p3, BatteryUsage p4, Continuation<? super Unit> p5) {
         return this.invoke(p1, (boolean)p2, p3, p4, p5);
      }
   }

   @DebugMetadata(
      f = "BctBbpGuaranteeServiceImpl.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.services.bbpguaranteecheck.internal.BctBbpGuaranteeServiceImpl$doInit$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "isInGuarantee",
            "",
            "bbpDetails",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;",
            "measuredCapacity",
            "",
            "status",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;"
      }
   )
   static final class doInit$2 extends SuspendLambda implements Function5<Boolean, BbpDetails, Integer, BctStatusInfo, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      Object L$1;
      Object L$2;
      Object L$3;
      final BctBbpGuaranteeServiceImpl this$0;

      doInit$2(BctBbpGuaranteeServiceImpl $receiver, Continuation $completion) {
         super(5, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Boolean isInGuarantee = (Boolean)this.L$0;
               BbpDetails bbpDetails = (BbpDetails)this.L$1;
               Integer measuredCapacity = (Integer)this.L$2;
               BctStatusInfo status = (BctStatusInfo)this.L$3;
               BctBbpGuaranteeServiceImpl.access$get_testResultAssessment$p(this.this$0)
                  .setValue(BctBbpGuaranteeServiceImpl.access$getTestResultAssessment(this.this$0, isInGuarantee, bbpDetails, measuredCapacity, status));
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(
         @Nullable Boolean p1, @NotNull BbpDetails p2, @Nullable Integer p3, @Nullable BctStatusInfo p4, @Nullable Continuation<? super Unit> p5
      ) {
         BctBbpGuaranteeServiceImpl.doInit$2 continuation = new BctBbpGuaranteeServiceImpl.doInit$2(this.this$0, p5);
         continuation.L$0 = p1;
         continuation.L$1 = p2;
         continuation.L$2 = p3;
         continuation.L$3 = p4;
         return continuation.invokeSuspend(Unit.INSTANCE);
      }
   }
}
