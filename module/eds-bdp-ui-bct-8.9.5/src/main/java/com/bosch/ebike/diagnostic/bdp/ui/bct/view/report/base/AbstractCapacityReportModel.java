package com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base;

import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctMeasurementModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.service.UiFlowUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import com.bosch.ebike.diagnostic.common.common.language.BdLanguage;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.settings.data.UnitSystem;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.DataPoints.Status;
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctStatusInfo;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails;
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus;
import com.google.inject.Inject;
import java.util.function.Consumer;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.value.ObservableValue;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b&\u0018\u0000 6*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003:\u00016B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\b\u00102\u001a\u0004\u0018\u000103J\b\u00104\u001a\u00020&H\u0016J\b\u00105\u001a\u00020&H\u0016R\"\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000eX\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\"\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u000eX\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0011\"\u0004\b\u001c\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u0005X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R \u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u000eX\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0011\"\u0004\b$\u0010\u0013R \u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u000eX\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0011\"\u0004\b(\u0010\u0013R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010)\u001a\u00020*\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.X\u0082.\u00a2\u0006\u0002\n\u0000R\u0014\u00100\u001a\b\u0012\u0004\u0012\u00020/01X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00067",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/AbstractCapacityReportModel;",
         "DATA",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/AbstractCapacityReportCumulatedData;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/BdModel;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "languageWrapper",
         "Lcom/bosch/ebike/diagnostic/base/ui/style/LanguageWrapper;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "bctMeasurementModel",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/common/bct/BctMeasurementModel;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lcom/bosch/ebike/diagnostic/base/ui/style/LanguageWrapper;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;Lcom/bosch/ebike/diagnostic/bdp/ui/bct/common/bct/BctMeasurementModel;)V",
         "bbpDetailsFlow",
         "Lkotlinx/coroutines/flow/Flow;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;",
         "getBbpDetailsFlow",
         "()Lkotlinx/coroutines/flow/Flow;",
         "setBbpDetailsFlow",
         "(Lkotlinx/coroutines/flow/Flow;)V",
         "bctOperationStatusProperty",
         "Ljavafx/beans/property/ObjectProperty;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/status/BctOperationStatus;",
         "getBctOperationStatusProperty",
         "()Ljavafx/beans/property/ObjectProperty;",
         "bctStatusFlow",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;",
         "getBctStatusFlow",
         "setBctStatusFlow",
         "getBus",
         "()Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "capacityReportCumulatedDataProperty",
         "getCapacityReportCumulatedDataProperty",
         "capacityTestResultFlow",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/CapacityTestResultReportCumulatedData;",
         "getCapacityTestResultFlow",
         "setCapacityTestResultFlow",
         "languageOrUnitChanged",
         "",
         "getLanguageOrUnitChanged",
         "setLanguageOrUnitChanged",
         "recreateReportChangeProperty",
         "Ljavafx/beans/property/BooleanProperty;",
         "getRecreateReportChangeProperty",
         "()Ljavafx/beans/property/BooleanProperty;",
         "unitFlow",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/data/UnitSystem;",
         "unitSystemListener",
         "Ljava/util/function/Consumer;",
         "getBatterySerialNumber",
         "",
         "startSubscriptions",
         "stopSubscriptions",
         "Companion",
         "eds-bdp-ui-bct"
   }
)
public abstract class AbstractCapacityReportModel<DATA extends AbstractCapacityReportCumulatedData> extends BdModel {
   @NotNull
   public static final AbstractCapacityReportModel.Companion Companion = new AbstractCapacityReportModel.Companion(null);
   @NotNull
   private final Bus bus;
   @NotNull
   private final LanguageWrapper languageWrapper;
   @NotNull
   private final Settings settings;
   @NotNull
   private final BctMeasurementModel bctMeasurementModel;
   @NotNull
   private final BooleanProperty recreateReportChangeProperty;
   @NotNull
   private final ObjectProperty<BctOperationStatus> bctOperationStatusProperty;
   @NotNull
   private final ObjectProperty<DATA> capacityReportCumulatedDataProperty;
   public Flow<BbpDetails> bbpDetailsFlow;
   public Flow<CapacityTestResultReportCumulatedData> capacityTestResultFlow;
   public Flow<Unit> languageOrUnitChanged;
   public Flow<BctStatusInfo> bctStatusFlow;
   private MutableStateFlow<UnitSystem> unitFlow;
   @NotNull
   private final Consumer<UnitSystem> unitSystemListener;
   public static final long DEBOUNCE_MS = 50L;

   @Inject
   public AbstractCapacityReportModel(
      @NotNull Bus bus, @NotNull LanguageWrapper languageWrapper, @NotNull Settings settings, @NotNull BctMeasurementModel bctMeasurementModel
   ) {
      super();
      Intrinsics.checkNotNullParameter(bus, "bus");
      Intrinsics.checkNotNullParameter(languageWrapper, "languageWrapper");
      Intrinsics.checkNotNullParameter(settings, "settings");
      Intrinsics.checkNotNullParameter(bctMeasurementModel, "bctMeasurementModel");
      this.bus = bus;
      this.languageWrapper = languageWrapper;
      this.settings = settings;
      this.bctMeasurementModel = bctMeasurementModel;
      this.recreateReportChangeProperty = new SimpleBooleanProperty(false);
      this.bctOperationStatusProperty = new SimpleObjectProperty<>();
      this.capacityReportCumulatedDataProperty = new SimpleObjectProperty<>();
      this.unitSystemListener = it -> AbstractCapacityReportModel.unitSystemListener$lambda$0(this, it);
   }

   @NotNull
   protected final Bus getBus() {
      return this.bus;
   }

   @NotNull
   public final BooleanProperty getRecreateReportChangeProperty() {
      return this.recreateReportChangeProperty;
   }

   @NotNull
   public final ObjectProperty<BctOperationStatus> getBctOperationStatusProperty() {
      return this.bctOperationStatusProperty;
   }

   @NotNull
   public final ObjectProperty<DATA> getCapacityReportCumulatedDataProperty() {
      return this.capacityReportCumulatedDataProperty;
   }

   @NotNull
   public final Flow<BbpDetails> getBbpDetailsFlow() {
      if (this.bbpDetailsFlow != null) {
         return this.bbpDetailsFlow;
      }

      Intrinsics.throwUninitializedPropertyAccessException("bbpDetailsFlow");
      return null;
   }

   public final void setBbpDetailsFlow(@NotNull Flow<BbpDetails> $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.bbpDetailsFlow = $set$$$;
   }

   @NotNull
   public final Flow<CapacityTestResultReportCumulatedData> getCapacityTestResultFlow() {
      if (this.capacityTestResultFlow != null) {
         return this.capacityTestResultFlow;
      }

      Intrinsics.throwUninitializedPropertyAccessException("capacityTestResultFlow");
      return null;
   }

   public final void setCapacityTestResultFlow(@NotNull Flow<CapacityTestResultReportCumulatedData> $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.capacityTestResultFlow = $set$$$;
   }

   @NotNull
   public final Flow<Unit> getLanguageOrUnitChanged() {
      if (this.languageOrUnitChanged != null) {
         return this.languageOrUnitChanged;
      }

      Intrinsics.throwUninitializedPropertyAccessException("languageOrUnitChanged");
      return null;
   }

   public final void setLanguageOrUnitChanged(@NotNull Flow<Unit> $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.languageOrUnitChanged = $set$$$;
   }

   @NotNull
   public final Flow<BctStatusInfo> getBctStatusFlow() {
      if (this.bctStatusFlow != null) {
         return this.bctStatusFlow;
      }

      Intrinsics.throwUninitializedPropertyAccessException("bctStatusFlow");
      return null;
   }

   public final void setBctStatusFlow(@NotNull Flow<BctStatusInfo> $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.bctStatusFlow = $set$$$;
   }

   @Override
   public void startSubscriptions() {
      super.startSubscriptions();
      this.setBbpDetailsFlow(BusFlowKt.busFlow(this.bus, com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.DataPoints.BbpDetails.INSTANCE));
      this.setBctStatusFlow(FlowKt.distinctUntilChanged(BusFlowKt.busFlow(this.bus, Status.INSTANCE)));
      Flow measCapacityFlow = this.bctMeasurementModel.getCappedMeasuredCapacityFlow();
      Flow measuredRatioFlow = this.bctMeasurementModel.getMeasurementRatioFlow();
      this.setCapacityTestResultFlow(
         FlowKt.combine(
            this.getBbpDetailsFlow(), this.getBctStatusFlow(), measCapacityFlow, measuredRatioFlow, new AbstractCapacityReportModel.startSubscriptions$1(null)
         )
      );
      Object unitSystem = this.settings.get(Setting.UnitSystem);
      Intrinsics.checkNotNullExpressionValue(unitSystem, "settings[Setting.UnitSystem]");
      this.unitFlow = (MutableStateFlow)StateFlowKt.MutableStateFlow(unitSystem);
      this.settings.subscribe(Setting.UnitSystem, this.unitSystemListener);
      UiFlowUtils uiFlowUtils = UiFlowUtils.INSTANCE;
      ObservableValue selectedLanguageProperty = this.languageWrapper.selectedLanguageProperty();
      Intrinsics.checkNotNullExpressionValue(selectedLanguageProperty, "languageWrapper.selectedLanguageProperty()");
      Flow languageFlow = uiFlowUtils.asFlow(selectedLanguageProperty);
      MutableStateFlow unitFlowValue = this.unitFlow;
      if (this.unitFlow == null) {
         Intrinsics.throwUninitializedPropertyAccessException("unitFlow");
         unitFlowValue = null;
      }

      this.setLanguageOrUnitChanged(FlowKt.combine(unitFlowValue, languageFlow, new AbstractCapacityReportModel.startSubscriptions$2(null)));
      FlowKt.launchIn(FlowKt.onEach(this.getBctStatusFlow(), new AbstractCapacityReportModel.startSubscriptions$3(this, null)), this.getScope());
   }

   @Nullable
   public final String getBatterySerialNumber() {
      BbpDetails bbpDetails = this.bus.read(com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.DataPoints.BbpDetails.INSTANCE);
      return bbpDetails != null ? bbpDetails.getSerialNumber() : null;
   }

   @Override
   public void stopSubscriptions() {
      super.stopSubscriptions();
      this.settings.unsubscribe(Setting.UnitSystem, this.unitSystemListener);
   }

   private static final void unitSystemListener$lambda$0(AbstractCapacityReportModel this$0, UnitSystem it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      MutableStateFlow unitFlowValue = this$0.unitFlow;
      if (this$0.unitFlow == null) {
         Intrinsics.throwUninitializedPropertyAccessException("unitFlow");
         unitFlowValue = null;
      }

      Intrinsics.checkNotNullExpressionValue(it, "it");
      unitFlowValue.setValue(it);
   }

   public static final CoroutineDispatcher access$getJavaFx(AbstractCapacityReportModel $this) {
      return $this.getJavaFx();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005",
      d2 = {"Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/AbstractCapacityReportModel$Companion;", "", "()V", "DEBOUNCE_MS", "", "eds-bdp-ui-bct"}
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @DebugMetadata(
      f = "AbstractCapacityReportModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base.AbstractCapacityReportModel$startSubscriptions$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u008a@",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/CapacityTestResultReportCumulatedData;",
            "DATA",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/AbstractCapacityReportCumulatedData;",
            "bbpDetails",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;",
            "statusFlow",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;",
            "measCap",
            "",
            "measRatio",
            ""
      }
   )
   static final class startSubscriptions$1
      extends SuspendLambda
      implements Function5<BbpDetails, BctStatusInfo, Integer, Double, Continuation<? super CapacityTestResultReportCumulatedData>, Object> {
      int label;
      Object L$0;
      Object L$1;
      int I$0;
      double D$0;

      startSubscriptions$1(Continuation $completion) {
         super(5, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               BctStatusInfo statusFlow;
               int measCap;
               double measRatio;
               Integer fullChargeCycles;
               CapacityTestResultReportCumulatedData cumulatedData;
               Integer nominalCapacity;
               label28: {
                  ResultKt.throwOnFailure($result);
                  BbpDetails bbpDetails = (BbpDetails)this.L$0;
                  statusFlow = (BctStatusInfo)this.L$1;
                  measCap = this.I$0;
                  measRatio = this.D$0;

                  nominalCapacity = bbpDetails != null ? bbpDetails.getNominalCapacity() : null;
                  if (bbpDetails != null) {
                     Double fullChargeCyclesValue = bbpDetails.getFullChargeCycles();
                     if (fullChargeCyclesValue != null) {
                        fullChargeCycles = Boxing.boxInt((int)fullChargeCyclesValue.doubleValue());
                        break label28;
                     }
                  }

                  fullChargeCycles = null;
               }

               cumulatedData = new CapacityTestResultReportCumulatedData(
                  nominalCapacity,
                  fullChargeCycles,
                  Boxing.boxInt(measCap),
                  Boxing.boxInt((int)(measRatio * 100)),
                  (statusFlow != null ? statusFlow.getOperationStatus() : null) != BctOperationStatus.MEASUREMENT_FINISHED
               );
               return cumulatedData;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(
         @Nullable BbpDetails p1, @Nullable BctStatusInfo p2, int p3, double p4, @Nullable Continuation<? super CapacityTestResultReportCumulatedData> p5
      ) {
         AbstractCapacityReportModel.startSubscriptions$1 continuation = new AbstractCapacityReportModel.startSubscriptions$1(p5);
         continuation.L$0 = p1;
         continuation.L$1 = p2;
         continuation.I$0 = p3;
         continuation.D$0 = p4;
         return continuation.invokeSuspend(Unit.INSTANCE);
      }

      // Bruecke wie im Bytecode (invoke(Object…) entpackt primitive Argumente)
      @Override
      public Object invoke(BbpDetails p1, BctStatusInfo p2, Integer p3, Double p4, Continuation<? super CapacityTestResultReportCumulatedData> p5) {
         return this.invoke(p1, p2, (int)p3, (double)p4, p5);
      }
   }

   @DebugMetadata(
      f = "AbstractCapacityReportModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base.AbstractCapacityReportModel$startSubscriptions$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007H\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "DATA",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/AbstractCapacityReportCumulatedData;",
            "<anonymous parameter 0>",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/data/UnitSystem;",
            "<anonymous parameter 1>",
            "Lcom/bosch/ebike/diagnostic/common/common/language/BdLanguage;",
            "kotlin.jvm.PlatformType"
      }
   )
   static final class startSubscriptions$2 extends SuspendLambda implements Function3<UnitSystem, BdLanguage, Continuation<? super Unit>, Object> {
      int label;

      startSubscriptions$2(Continuation $completion) {
         super(3, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(@NotNull UnitSystem p1, BdLanguage p2, @Nullable Continuation<? super Unit> p3) {
         return new AbstractCapacityReportModel.startSubscriptions$2(p3).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "AbstractCapacityReportModel.kt",
      l = 85,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base.AbstractCapacityReportModel$startSubscriptions$3"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "DATA",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/AbstractCapacityReportCumulatedData;",
            "it",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;"
      }
   )
   static final class startSubscriptions$3<DATA extends AbstractCapacityReportCumulatedData>
      extends SuspendLambda
      implements Function2<BctStatusInfo, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final AbstractCapacityReportModel<DATA> this$0;

      startSubscriptions$3(AbstractCapacityReportModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspendedResult = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               BctStatusInfo it = (BctStatusInfo)this.L$0;
               CoroutineContext javaFxContext = AbstractCapacityReportModel.access$getJavaFx(this.this$0);
               Function2 block = new AbstractCapacityReportModel.startSubscriptions$3.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, continuation) == suspendedResult) {
                  return suspendedResult;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         AbstractCapacityReportModel.startSubscriptions$3 continuation = new AbstractCapacityReportModel.startSubscriptions$3(this.this$0, $completion);
         continuation.L$0 = value;
         return continuation;
      }

      @Nullable
      public final Object invoke(@Nullable BctStatusInfo p1, @Nullable Continuation<? super Unit> p2) {
         return ((AbstractCapacityReportModel.startSubscriptions$3)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "AbstractCapacityReportModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.bct.view.report.base.AbstractCapacityReportModel$startSubscriptions$3$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u0004H\u008a@",
         d2 = {
               "<anonymous>",
               "",
               "DATA",
               "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/report/base/AbstractCapacityReportCumulatedData;",
               "Lkotlinx/coroutines/CoroutineScope;"
         }
      )
      static final class $1<DATA extends AbstractCapacityReportCumulatedData>
         extends SuspendLambda
         implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final AbstractCapacityReportModel<DATA> this$0;
         final BctStatusInfo $it;

         $1(AbstractCapacityReportModel $receiver, BctStatusInfo $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  this.this$0.getBctOperationStatusProperty().setValue(this.$it != null ? this.$it.getOperationStatus() : null);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return new AbstractCapacityReportModel.startSubscriptions$3.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((AbstractCapacityReportModel.startSubscriptions$3.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }
}
