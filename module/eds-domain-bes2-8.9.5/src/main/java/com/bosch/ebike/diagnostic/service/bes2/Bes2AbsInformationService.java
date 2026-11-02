package com.bosch.ebike.diagnostic.service.bes2;

import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.data.AbsWssTestStatus;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2AbsSpeedCounter;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2AbsSynchronizationStatus;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2AbsWssTestData;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BduAbsVariantData;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import com.google.inject.Singleton;
import com.vdurmont.semver4j.Semver;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.UByte;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinbruecke.KotlinBruecke;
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
   d1 = "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0002\u0010\u0004J\u0014\u0010%\u001a\u0004\u0018\u00010\u001a2\b\u0010&\u001a\u0004\u0018\u00010'H\u0014J\u0012\u0010(\u001a\u00020)2\b\u0010&\u001a\u0004\u0018\u00010'H\u0014J\b\u0010*\u001a\u00020+H\u0014R\u0016\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006X\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\n\u0000R\u0019\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006X\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000f8F\u00a2\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u000f8F\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u001c\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u000f8F\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011R\u000e\u0010\u0003\u001a\u00020\u0002X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u000f\u00f8\u0001\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0019\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011R\u0019\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0011R\u0019\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0011R\u0019\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000f8F\u00a2\u0006\u0006\u001a\u0004\b\"\u0010\u0011R\u0019\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000f8F\u00a2\u0006\u0006\u001a\u0004\b$\u0010\u0011\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006,",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2AbsInformationService;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ComponentInformationService;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BasAdapter;",
         "bas",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BasAdapter;)V",
         "_absSynchronizationStatus",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2AbsSynchronizationStatus;",
         "_absVariantChecksum",
         "Lkotlin/UByte;",
         "_absVariantId",
         "_wssTestStatusBack",
         "Lcom/bosch/ebike/diagnostic/data/AbsWssTestStatus;",
         "_wssTestStatusFront",
         "absSynchronizationStatus",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getAbsSynchronizationStatus",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "absVariantChecksum",
         "getAbsVariantChecksum",
         "absVariantId",
         "getAbsVariantId",
         "numberOfSoftwareUpdates",
         "Lkotlin/UShort;",
         "getNumberOfSoftwareUpdates",
         "partNumberHydraulicUnit",
         "",
         "getPartNumberHydraulicUnit",
         "partNumberKit",
         "getPartNumberKit",
         "speedEventCounter",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2AbsSpeedCounter;",
         "getSpeedEventCounter",
         "wssTestStatusBack",
         "getWssTestStatusBack",
         "wssTestStatusFront",
         "getWssTestStatusFront",
         "doCalculateProductName",
         "typ",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
         "doCalculateTypeVariant",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "doInit",
         "",
         "eds-domain-bes2"
   }
)
public final class Bes2AbsInformationService extends Bes2ComponentInformationService<Bes2BasAdapter> {
   @NotNull
   private final Bes2BasAdapter bas;
   @NotNull
   private final StateFlow<String> partNumberKit;
   @NotNull
   private final StateFlow<String> partNumberHydraulicUnit;
   @NotNull
   private final StateFlow<Bes2AbsSpeedCounter> speedEventCounter;
   @NotNull
   private final MutableStateFlow<Bes2AbsSynchronizationStatus> _absSynchronizationStatus;
   @NotNull
   private final StateFlow<UShort> numberOfSoftwareUpdates;
   @NotNull
   private final MutableStateFlow<UByte> _absVariantId;
   @NotNull
   private final MutableStateFlow<UByte> _absVariantChecksum;
   @NotNull
   private final MutableStateFlow<AbsWssTestStatus> _wssTestStatusFront;
   @NotNull
   private final MutableStateFlow<AbsWssTestStatus> _wssTestStatusBack;

   @Inject
   public Bes2AbsInformationService(@NotNull Bes2BasAdapter bas) {
      super(bas);
      Intrinsics.checkNotNullParameter(bas, "bas");
      this.bas = bas;
      this.partNumberKit = this.getAdapter().getPartNumberKit();
      this.partNumberHydraulicUnit = this.getAdapter().getPartNumberHydraulicUnit();
      this.speedEventCounter = this.getAdapter().getSpeedEventCounter();
      this._absSynchronizationStatus = AbstractService.Companion.state();
      this.numberOfSoftwareUpdates = this.getAdapter().getNumberOfSoftwareUpdates();
      this._absVariantId = AbstractService.Companion.state();
      this._absVariantChecksum = AbstractService.Companion.state();
      this._wssTestStatusFront = AbstractService.Companion.state();
      this._wssTestStatusBack = AbstractService.Companion.state();
   }

   @NotNull
   public final StateFlow<String> getPartNumberKit() {
      return this.partNumberKit;
   }

   @NotNull
   public final StateFlow<String> getPartNumberHydraulicUnit() {
      return this.partNumberHydraulicUnit;
   }

   @NotNull
   public final StateFlow<Bes2AbsSpeedCounter> getSpeedEventCounter() {
      return this.speedEventCounter;
   }

   @NotNull
   public final StateFlow<Bes2AbsSynchronizationStatus> getAbsSynchronizationStatus() {
      return FlowKt.asStateFlow(this._absSynchronizationStatus);
   }

   @NotNull
   public final StateFlow<UShort> getNumberOfSoftwareUpdates() {
      return this.numberOfSoftwareUpdates;
   }

   @NotNull
   public final StateFlow<UByte> getAbsVariantId() {
      return FlowKt.asStateFlow(this._absVariantId);
   }

   @NotNull
   public final StateFlow<UByte> getAbsVariantChecksum() {
      return FlowKt.asStateFlow(this._absVariantChecksum);
   }

   @NotNull
   public final StateFlow<AbsWssTestStatus> getWssTestStatusFront() {
      return FlowKt.asStateFlow(this._wssTestStatusFront);
   }

   @NotNull
   public final StateFlow<AbsWssTestStatus> getWssTestStatusBack() {
      return FlowKt.asStateFlow(this._wssTestStatusBack);
   }

   @Override
   protected void doInit() {
      super.doInit();
      FlowKt.launchIn(FlowKt.onEach(this.getAdapter().getSerialNumber(), new Bes2AbsInformationService.doInit$1(this, null)), this.getScope());
      FlowKt.launchIn(
         FlowKt.onEach(
            FlowKt.combine(
               this.getAdapter().getSoftwareVersion(),
               this.getAdapter().getSilaOffOccurred(),
               this.getAdapter().getWssMountingTestResult(),
               new Bes2AbsInformationService.doInit$2(null)
            ),
            new Bes2AbsInformationService.doInit$3(this, null)
         ),
         this.getScope()
      );
      FlowKt.launchIn(FlowKt.onEach(this.getAdapter().getAbsVariant(), new Bes2AbsInformationService.doInit$4(this, null)), this.getScope());
      FlowKt.launchIn(FlowKt.onEach(this.getAdapter().getWssTestStatus(), new Bes2AbsInformationService.doInit$5(this, null)), this.getScope());
   }

   @NotNull
   @Override
   protected TYPE_VARIANT doCalculateTypeVariant(@Nullable Bes2ComponentType typ) {
      return (typ == null ? -1 : Bes2AbsInformationService.WhenMappings.$EnumSwitchMapping$0[typ.ordinal()]) == 1
         ? TYPE_VARIANT.BES2_ANTI_LOCK_BRAKE_SYSTEM_BAS100
         : TYPE_VARIANT.BES2_ANTI_LOCK_BRAKE_SYSTEM_UNKNOWN;
   }

   @Nullable
   @Override
   protected String doCalculateProductName(@Nullable Bes2ComponentType typ) {
      return (typ == null ? -1 : Bes2AbsInformationService.WhenMappings.$EnumSwitchMapping$0[typ.ordinal()]) == 1 ? "ABS" : null;
   }

   public static final MutableStateFlow access$get_absSynchronizationStatus$p(Bes2AbsInformationService $this) {
      return $this._absSynchronizationStatus;
   }

   public static final MutableStateFlow access$get_absVariantId$p(Bes2AbsInformationService $this) {
      return $this._absVariantId;
   }

   public static final MutableStateFlow access$get_absVariantChecksum$p(Bes2AbsInformationService $this) {
      return $this._absVariantChecksum;
   }

   public static final MutableStateFlow access$get_wssTestStatusFront$p(Bes2AbsInformationService $this) {
      return $this._wssTestStatusFront;
   }

   public static final MutableStateFlow access$get_wssTestStatusBack$p(Bes2AbsInformationService $this) {
      return $this._wssTestStatusBack;
   }

   @DebugMetadata(
      f = "Bes2AbsInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2AbsInformationService$doInit$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$1 extends SuspendLambda implements Function2<byte[], Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final Bes2AbsInformationService this$0;

      doInit$1(Bes2AbsInformationService $receiver, Continuation $completion) {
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
               byte[] it = (byte[])this.L$0;
               MutableStateFlow serialNumberFlow = this.this$0.get_serialNumber();
               String serialNumberText;
               if (it != null) {
                  byte[] itx = it;
                  MutableStateFlow serialNumberFlowCopy = serialNumberFlow;
                  serialNumberText = new String(itx, Charsets.US_ASCII);
                  serialNumberFlow = serialNumberFlowCopy;
               } else {
                  serialNumberText = null;
               }

               serialNumberFlow.setValue(serialNumberText);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2AbsInformationService.doInit$1 continuation = new Bes2AbsInformationService.doInit$1(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable byte[] p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2AbsInformationService.doInit$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2AbsInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2AbsInformationService$doInit$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u008a@",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2AbsSynchronizationStatus;",
            "softwareVersion",
            "Lcom/vdurmont/semver4j/Semver;",
            "silaOffOccurred",
            "",
            "wssMountingTestResult"
      }
   )
   static final class doInit$2 extends SuspendLambda implements Function4<Semver, Boolean, Boolean, Continuation<? super Bes2AbsSynchronizationStatus>, Object> {
      int label;
      Object L$0;
      Object L$1;
      Object L$2;

      doInit$2(Continuation $completion) {
         super(4, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Semver softwareVersion = (Semver)this.L$0;
               Boolean silaOffOccurred = (Boolean)this.L$1;
               Boolean wssMountingTestResult = (Boolean)this.L$2;
               return softwareVersion != null && softwareVersion.compareTo(new Semver("1.0.0.0")) > 0
                  ? (
                     Boolean.TRUE.equals(silaOffOccurred) && Boolean.TRUE.equals(wssMountingTestResult)
                        ? Bes2AbsSynchronizationStatus.PASSED
                        : Bes2AbsSynchronizationStatus.NOT_PASSED
                  )
                  : (Boolean.TRUE.equals(silaOffOccurred) ? Bes2AbsSynchronizationStatus.PASSED : Bes2AbsSynchronizationStatus.NOT_PASSED);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(
         @Nullable Semver p1, @Nullable Boolean p2, @Nullable Boolean p3, @Nullable Continuation<? super Bes2AbsSynchronizationStatus> p4
      ) {
         Bes2AbsInformationService.doInit$2 continuation = new Bes2AbsInformationService.doInit$2(p4);
         continuation.L$0 = p1;
         continuation.L$1 = p2;
         continuation.L$2 = p3;
         return continuation.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2AbsInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2AbsInformationService$doInit$3"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2AbsSynchronizationStatus;"}
   )
   static final class doInit$3 extends SuspendLambda implements Function2<Bes2AbsSynchronizationStatus, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final Bes2AbsInformationService this$0;

      doInit$3(Bes2AbsInformationService $receiver, Continuation $completion) {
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
               Bes2AbsSynchronizationStatus it = (Bes2AbsSynchronizationStatus)this.L$0;
               Bes2AbsInformationService.access$get_absSynchronizationStatus$p(this.this$0).setValue(it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2AbsInformationService.doInit$3 continuation = new Bes2AbsInformationService.doInit$3(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull Bes2AbsSynchronizationStatus p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2AbsInformationService.doInit$3)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2AbsInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2AbsInformationService$doInit$4"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduAbsVariantData;"}
   )
   static final class doInit$4 extends SuspendLambda implements Function2<Bes2BduAbsVariantData, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final Bes2AbsInformationService this$0;

      doInit$4(Bes2AbsInformationService $receiver, Continuation $completion) {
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
               Bes2BduAbsVariantData it = (Bes2BduAbsVariantData)this.L$0;
               Bes2AbsInformationService.access$get_absVariantId$p(this.this$0)
                  .setValue(it != null ? KotlinBruecke.UByte_box$impl(it.getCode$w2LRezQ()) : null);
               Bes2AbsInformationService.access$get_absVariantChecksum$p(this.this$0)
                  .setValue(it != null ? KotlinBruecke.UByte_box$impl(it.getChecksum$w2LRezQ()) : null);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2AbsInformationService.doInit$4 continuation = new Bes2AbsInformationService.doInit$4(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Bes2BduAbsVariantData p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2AbsInformationService.doInit$4)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2AbsInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2AbsInformationService$doInit$5"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2AbsWssTestData;"}
   )
   static final class doInit$5 extends SuspendLambda implements Function2<Bes2AbsWssTestData, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final Bes2AbsInformationService this$0;

      doInit$5(Bes2AbsInformationService $receiver, Continuation $completion) {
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
               Bes2AbsWssTestData it = (Bes2AbsWssTestData)this.L$0;
               Bes2AbsInformationService.access$get_wssTestStatusFront$p(this.this$0).setValue(it != null ? it.getWssTestFront() : null);
               Bes2AbsInformationService.access$get_wssTestStatusBack$p(this.this$0).setValue(it != null ? it.getWssTestBack() : null);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2AbsInformationService.doInit$5 continuation = new Bes2AbsInformationService.doInit$5(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Bes2AbsWssTestData p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2AbsInformationService.doInit$5)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] mapping = new int[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.values().length];
         mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BBA100.ordinal()] = 1;
         $EnumSwitchMapping$0 = mapping;
      }
   }
}
