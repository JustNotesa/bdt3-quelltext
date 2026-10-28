package com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.DeviceIdentifier;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.IdentityDeviceIdentifier;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001:\u00018BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0002\u0010\u000fJ\u001a\u0010+\u001a\u00020,2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u001cJ\u001a\u0010.\u001a\u00020,2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\"0\u001cJ\u0006\u00100\u001a\u00020\u0000J\u0018\u00101\u001a\u00020,2\u0006\u00102\u001a\u00020\u00062\u0006\u00103\u001a\u00020\u0007H\u0002J\u0010\u00104\u001a\u00020,2\u0006\u0010!\u001a\u00020\"H\u0002J\b\u00105\u001a\u00020,H\u0002J\u0016\u00106\u001a\u00020,2\u0006\u00102\u001a\u00020\u00062\u0006\u00103\u001a\u00020\u0007J\b\u00107\u001a\u00020\tH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\n\u001a\u0004\u0018\u00010\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R \u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u001c0\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070 X\u0082\u0004\u00a2\u0006\u0002\n\u0000R$\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020\"@FX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R \u0010(\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\"0\u001c0\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010*\u00a8\u00069",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTestResult;",
         "",
         "actuatorTestId",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTestId;",
         "stepResults",
         "",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTestStepId;",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTestStepResult;",
         "note",
         "",
         "productName",
         "typeVariant",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "deviceId",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/DeviceIdentifier;",
         "(Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTestId;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/DeviceIdentifier;)V",
         "getActuatorTestId",
         "()Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTestId;",
         "getDeviceId",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/DeviceIdentifier;",
         "getNote",
         "()Ljava/lang/String;",
         "setNote",
         "(Ljava/lang/String;)V",
         "getProductName",
         "setProductName",
         "stepResultChangeListeners",
         "",
         "Ljava/util/function/BiConsumer;",
         "getStepResults",
         "()Ljava/util/Map;",
         "stepResultsMap",
         "",
         "newTestResult",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTestResult$TestResult;",
         "testResult",
         "getTestResult",
         "()Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTestResult$TestResult;",
         "setTestResult",
         "(Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTestResult$TestResult;)V",
         "testResultChangeListeners",
         "getTypeVariant",
         "()Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "addStepResultChangeListener",
         "",
         "stepResultChangeListener",
         "addTestResultChangeListener",
         "testResultChangeListener",
         "getDeepCopy",
         "notifyStepResultListeners",
         "stepId",
         "stepResult",
         "notifyTestResultListeners",
         "recomputeTestResult",
         "setStepResult",
         "toString",
         "TestResult",
         "bdp-domain"
   }
)
public final class ActuatorTestResult {
   @NotNull
   private final ActuatorTestId actuatorTestId;
   @Nullable
   private String note;
   @Nullable
   private String productName;
   @Nullable
   private final TYPE_VARIANT typeVariant;
   @Nullable
   private final DeviceIdentifier deviceId;
   @NotNull
   private final List<BiConsumer<ActuatorTestStepId, ActuatorTestStepResult>> stepResultChangeListeners;
   @NotNull
   private final List<BiConsumer<ActuatorTestId, ActuatorTestResult.TestResult>> testResultChangeListeners;
   @NotNull
   private final Map<ActuatorTestStepId, ActuatorTestStepResult> stepResultsMap;
   @NotNull
   private final Map<ActuatorTestStepId, ActuatorTestStepResult> stepResults;
   @NotNull
   private ActuatorTestResult.TestResult testResult;

   public ActuatorTestResult(
      @NotNull ActuatorTestId actuatorTestId,
      @NotNull Map<ActuatorTestStepId, ? extends ActuatorTestStepResult> stepResults,
      @Nullable String note,
      @Nullable String productName,
      @Nullable TYPE_VARIANT typeVariant,
      @Nullable DeviceIdentifier deviceId
   ) {
      super();
      Intrinsics.checkNotNullParameter(actuatorTestId, "actuatorTestId");
      Intrinsics.checkNotNullParameter(stepResults, "stepResults");
      this.actuatorTestId = actuatorTestId;
      this.note = note;
      this.productName = productName;
      this.typeVariant = typeVariant;
      this.deviceId = deviceId;
      this.stepResultChangeListeners = new ArrayList<>();
      this.testResultChangeListeners = new ArrayList<>();
      this.stepResultsMap = new LinkedHashMap<>();
      this.stepResults = this.stepResultsMap;
      this.testResult = ActuatorTestResult.TestResult.NOT_PERFORMED;
      this.stepResultsMap.putAll(stepResults);
      this.addStepResultChangeListener((x$0, x$1) -> ActuatorTestResult._init_$lambda$0(this, (ActuatorTestStepId)x$0, (ActuatorTestStepResult)x$1));
      this.recomputeTestResult();
   }

   public ActuatorTestResult(
      ActuatorTestId var1, Map var2, String var3, String var4, TYPE_VARIANT var5, DeviceIdentifier var6, int var7, DefaultConstructorMarker var8
   ) {
      this(var1, var2, var3, var4, ((var7 & 16) != 0 ? null : var5), ((var7 & 32) != 0 ? new IdentityDeviceIdentifier() : var6));
   }

   @NotNull
   public final ActuatorTestId getActuatorTestId() {
      return this.actuatorTestId;
   }

   @Nullable
   public final String getNote() {
      return this.note;
   }

   public final void setNote(@Nullable String $set$$$) {
      this.note = $set$$$;
   }

   @Nullable
   public final String getProductName() {
      return this.productName;
   }

   public final void setProductName(@Nullable String $set$$$) {
      this.productName = $set$$$;
   }

   @Nullable
   public final TYPE_VARIANT getTypeVariant() {
      return this.typeVariant;
   }

   @Nullable
   public final DeviceIdentifier getDeviceId() {
      return this.deviceId;
   }

   @NotNull
   public final Map<ActuatorTestStepId, ActuatorTestStepResult> getStepResults() {
      return this.stepResults;
   }

   @NotNull
   public final ActuatorTestResult.TestResult getTestResult() {
      return this.testResult;
   }

   public final void setTestResult(@NotNull ActuatorTestResult.TestResult newTestResult) {
      Intrinsics.checkNotNullParameter(newTestResult, "newTestResult");
      if (this.testResult != newTestResult) {
         this.testResult = newTestResult;
         this.notifyTestResultListeners(newTestResult);
      }
   }

   public final void addStepResultChangeListener(@NotNull BiConsumer<ActuatorTestStepId, ActuatorTestStepResult> stepResultChangeListener) {
      Intrinsics.checkNotNullParameter(stepResultChangeListener, "stepResultChangeListener");
      if (!this.stepResultChangeListeners.contains(stepResultChangeListener)) {
         this.stepResultChangeListeners.add(stepResultChangeListener);
      }
   }

   public final void addTestResultChangeListener(@NotNull BiConsumer<ActuatorTestId, ActuatorTestResult.TestResult> testResultChangeListener) {
      Intrinsics.checkNotNullParameter(testResultChangeListener, "testResultChangeListener");
      if (!this.testResultChangeListeners.contains(testResultChangeListener)) {
         this.testResultChangeListeners.add(testResultChangeListener);
      }
   }

   public final void setStepResult(@NotNull ActuatorTestStepId stepId, @NotNull ActuatorTestStepResult stepResult) {
      Intrinsics.checkNotNullParameter(stepId, "stepId");
      Intrinsics.checkNotNullParameter(stepResult, "stepResult");
      ActuatorTestStepResult currentResult = this.stepResults.get(stepId);
      if (currentResult != stepResult) {
         this.stepResultsMap.put(stepId, stepResult);
         this.notifyStepResultListeners(stepId, stepResult);
      }
   }

   @NotNull
   public final ActuatorTestResult getDeepCopy() {
      Map results = new LinkedHashMap();
      results.putAll(this.stepResults);
      return new ActuatorTestResult(this.actuatorTestId, results, this.note, this.productName, this.typeVariant, this.deviceId);
   }

   private final void notifyTestResultListeners(ActuatorTestResult.TestResult newTestResult) {
      Iterable $this$forEach$iv = this.testResultChangeListeners;
      int $i$f$forEach = 0;

      for (Object element$iv : $this$forEach$iv) {
         BiConsumer it = (BiConsumer)element$iv;
         int $i$a$$forEach$ActuatorTestResult$notifyTestResultListeners$1 = 0;
         it.accept(this.actuatorTestId, newTestResult);
      }
   }

   private final void notifyStepResultListeners(ActuatorTestStepId stepId, ActuatorTestStepResult stepResult) {
      Iterable $this$forEach$iv = this.stepResultChangeListeners;
      int $i$f$forEach = 0;

      for (Object element$iv : $this$forEach$iv) {
         BiConsumer it = (BiConsumer)element$iv;
         int $i$a$$forEach$ActuatorTestResult$notifyStepResultListeners$1 = 0;
         it.accept(stepId, stepResult);
      }
   }

   private final void recomputeTestResult() {
      ActuatorTestResult.TestResult result = ActuatorTestResult.TestResult.NOT_PERFORMED;
      if (this.stepResults.values().stream().anyMatch(ActuatorTestResult::recomputeTestResult$lambda$3)) {
         result = ActuatorTestResult.TestResult.FAILURE;
      } else if (!this.stepResults.values().isEmpty() && this.stepResults.values().stream().allMatch(ActuatorTestResult::recomputeTestResult$lambda$4)) {
         result = ActuatorTestResult.TestResult.SUCCESS;
      } else if (this.stepResults.values().stream().anyMatch(ActuatorTestResult::recomputeTestResult$lambda$5)) {
         result = ActuatorTestResult.TestResult.SUCCESS_INCOMPLETE;
      }

      this.setTestResult(result);
   }

   @NotNull
   @Override
   public String toString() {
      return "(" + this.actuatorTestId + ", " + this.stepResults.size() + " StepResults)";
   }

   private static final void _init_$lambda$0(ActuatorTestResult this$0, ActuatorTestStepId var1, ActuatorTestStepResult var2) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(var1, "<anonymous parameter 0>");
      Intrinsics.checkNotNullParameter(var2, "<anonymous parameter 1>");
      this$0.recomputeTestResult();
   }

   private static final boolean recomputeTestResult$lambda$3(ActuatorTestStepResult it) {
      return it == ActuatorTestStepResult.FAILURE;
   }

   private static final boolean recomputeTestResult$lambda$4(ActuatorTestStepResult it) {
      return it == ActuatorTestStepResult.SUCCESS;
   }

   private static final boolean recomputeTestResult$lambda$5(ActuatorTestStepResult it) {
      return it == ActuatorTestStepResult.SUCCESS;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTestResult$TestResult;",
            "",
            "(Ljava/lang/String;I)V",
            "NOT_PERFORMED",
            "SUCCESS_INCOMPLETE",
            "SUCCESS",
            "FAILURE",
            "bdp-domain"
      }
   )
   public enum TestResult {
      NOT_PERFORMED,
      SUCCESS_INCOMPLETE,
      SUCCESS,
      FAILURE;

      private static final ActuatorTestResult.TestResult[] $VALUES = $values();

      private static final ActuatorTestResult.TestResult[] $values() {
         return new ActuatorTestResult.TestResult[]{NOT_PERFORMED, SUCCESS_INCOMPLETE, SUCCESS, FAILURE};
      }
   }
}
