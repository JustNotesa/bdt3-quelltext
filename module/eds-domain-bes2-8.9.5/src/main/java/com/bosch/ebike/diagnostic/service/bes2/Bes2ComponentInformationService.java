package com.bosch.ebike.diagnostic.service.bes2;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BikeComponentIssue;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import com.vdurmont.semver4j.Semver;
import java.time.LocalDate;
import java.util.List;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineScope;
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
   d1 = "\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u00032\u00020\u0004B\r\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u00a2\u0006\u0002\u0010\u0006J\u001c\u0010<\u001a\u0004\u0018\u00010\u000b2\u0006\u0010=\u001a\u00020\u001f2\b\u0010>\u001a\u0004\u0018\u00010\u001cH\u0002J\u001c\u0010?\u001a\u0004\u0018\u00010\u00122\u0006\u0010=\u001a\u00020\u001f2\b\u0010>\u001a\u0004\u0018\u00010\u001cH\u0002J\u0014\u0010@\u001a\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020C0AH\u0016J\u0014\u0010D\u001a\u0004\u0018\u00010\u000b2\b\u0010>\u001a\u0004\u0018\u00010\u001cH$J\u0012\u0010E\u001a\u00020\u00122\b\u0010>\u001a\u0004\u0018\u00010\u001cH$J\b\u0010F\u001a\u00020CH\u0014J`\u0010G\u001a\u00020C\"\u0004\b\u0001\u0010H\"\u0004\b\u0002\u0010I\"\u0004\b\u0003\u0010J2\f\u0010K\u001a\b\u0012\u0004\u0012\u0002HH0\u00182\f\u0010L\u001a\b\u0012\u0004\u0012\u0002HI0\u00182\u000e\u0010M\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001HJ0\b2\u0018\u0010N\u001a\u0014\u0012\u0004\u0012\u0002HH\u0012\u0004\u0012\u0002HI\u0012\u0004\u0012\u0002HJ0OH\u0004Jd\u0010P\u001a\u00020C\"\u0004\b\u0001\u0010H\"\u0004\b\u0002\u0010I\"\u0004\b\u0003\u0010J2\u000e\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001HH0\u00182\u000e\u0010L\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001HI0\u00182\u000e\u0010M\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001HJ0\b2\u0018\u0010N\u001a\u0014\u0012\u0004\u0012\u0002HH\u0012\u0004\u0012\u0002HI\u0012\u0004\u0012\u0002HJ0OH\u0004JH\u0010P\u001a\u00020C\"\u0004\b\u0001\u0010Q\"\u0004\b\u0002\u0010J2\u000e\u0010R\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001HQ0\u00182\u000e\u0010M\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001HJ0\b2\u0012\u0010N\u001a\u000e\u0012\u0004\u0012\u0002HQ\u0012\u0004\u0012\u0002HJ0SH\u0004J\b\u0010T\u001a\u00020CH\u0002J\b\u0010U\u001a\u00020CH\u0002J\b\u0010V\u001a\u00020CH\u0016R\u0016\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\bX\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\bX\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u001c\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\bX\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0016\u0010\u0005\u001a\u00028\u0000X\u0084\u0004\u00a2\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\u00188VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u00188VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001d\u0010\u001aR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00188VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b \u0010\u001aR\u001c\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0\u00188VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b#\u0010\u001aR\u001c\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00188VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b$\u0010\u001aR\u001c\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00188VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b%\u0010\u001aR\"\u0010&\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020(\u0018\u00010'0\u00188VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b)\u0010\u001aR\u001c\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0\u00188VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b,\u0010\u001aR\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020.0\u00188VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b/\u0010\u001aR\u001c\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00188VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b1\u0010\u001aR\u001c\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00188VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b3\u0010\u001aR\u001c\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00188VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b5\u0010\u001aR\u001c\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00188VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b7\u0010\u001aR\u001c\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0\u00188VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b9\u0010\u001aR\u001c\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00188VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b;\u0010\u001a\u00a8\u0006W",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ComponentInformationService;",
         "T",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ComponentAdapter;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BasicComponentInformationService;",
         "adapter",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ComponentAdapter;)V",
         "_isSampleHardware",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "",
         "_productCode",
         "",
         "_productName",
         "get_productName",
         "()Lkotlinx/coroutines/flow/MutableStateFlow;",
         "_serialNumber",
         "get_serialNumber",
         "_typeVariant",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "get_typeVariant",
         "getAdapter",
         "()Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ComponentAdapter;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ComponentAdapter;",
         "componentConnectedAndReadOut",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getComponentConnectedAndReadOut",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "componentType",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
         "getComponentType",
         "connectedState",
         "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;",
         "getConnectedState",
         "hardwareVersion",
         "Lcom/vdurmont/semver4j/Semver;",
         "getHardwareVersion",
         "isSampleHardware",
         "isSampleSoftware",
         "issues",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/BikeComponentIssue;",
         "getIssues",
         "manufacturingDate",
         "Ljava/time/LocalDate;",
         "getManufacturingDate",
         "openRequestCount",
         "",
         "getOpenRequestCount",
         "partNumber",
         "getPartNumber",
         "productCode",
         "getProductCode",
         "productName",
         "getProductName",
         "serialNumber",
         "getSerialNumber",
         "softwareVersion",
         "getSoftwareVersion",
         "typeVariant",
         "getTypeVariant",
         "calculateProductName",
         "con",
         "typ",
         "calculateTypeVariant",
         "clearErrorMemory",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "doCalculateProductName",
         "doCalculateTypeVariant",
         "doInit",
         "ifConnectedMap",
         "K1",
         "K2",
         "L",
         "source1",
         "source2",
         "target",
         "f",
         "Lkotlin/Function2;",
         "ifConnectedMapNotNull",
         "K",
         "source",
         "Lkotlin/Function1;",
         "initProductCodeTrim",
         "initSampleHardwareDetection",
         "initTypeVariantAndProductNameCalculation",
         "eds-domain-bes2"
   }
)
public abstract class Bes2ComponentInformationService<T extends Bes2ComponentAdapter> extends AbstractService implements Bes2BasicComponentInformationService {
   @NotNull
   private final T adapter;
   @NotNull
   private final MutableStateFlow<String> _serialNumber;
   @NotNull
   private final MutableStateFlow<String> _productCode;
   @NotNull
   private final MutableStateFlow<TYPE_VARIANT> _typeVariant;
   @NotNull
   private final MutableStateFlow<String> _productName;
   @NotNull
   private final MutableStateFlow<Boolean> _isSampleHardware;

   public Bes2ComponentInformationService(@NotNull T adapter) {
      super(CollectionsKt.listOf(adapter));
      Intrinsics.checkNotNullParameter(adapter, "adapter");
      this.adapter = (T)adapter;
      this._serialNumber = AbstractService.Companion.state();
      this._productCode = AbstractService.Companion.state();
      this._typeVariant = AbstractService.Companion.state();
      this._productName = AbstractService.Companion.state();
      this._isSampleHardware = AbstractService.Companion.state();
   }

   @NotNull
   protected final T getAdapter() {
      return this.adapter;
   }

   @NotNull
   @Override
   public StateFlow<EConnectedState> getConnectedState() {
      return this.adapter.getConnectedState();
   }

   @NotNull
   @Override
   public StateFlow<Boolean> getComponentConnectedAndReadOut() {
      return this.adapter.getComponentConnectedAndReadOut();
   }

   @NotNull
   @Override
   public StateFlow<Integer> getOpenRequestCount() {
      return this.adapter.getOpenRequestCount();
   }

   @NotNull
   protected final MutableStateFlow<String> get_serialNumber() {
      return this._serialNumber;
   }

   @NotNull
   @Override
   public StateFlow<String> getSerialNumber() {
      return FlowKt.asStateFlow(this._serialNumber);
   }

   @NotNull
   @Override
   public StateFlow<String> getProductCode() {
      return FlowKt.asStateFlow(this._productCode);
   }

   @NotNull
   @Override
   public StateFlow<String> getPartNumber() {
      return this.adapter.getPartNumber();
   }

   @NotNull
   @Override
   public StateFlow<LocalDate> getManufacturingDate() {
      return this.adapter.getManufacturingDate();
   }

   @NotNull
   @Override
   public StateFlow<Semver> getHardwareVersion() {
      return this.adapter.getHardwareVersion();
   }

   @NotNull
   @Override
   public StateFlow<Semver> getSoftwareVersion() {
      return this.adapter.getSoftwareVersion();
   }

   @NotNull
   @Override
   public StateFlow<Bes2ComponentType> getComponentType() {
      return this.adapter.getComponentType();
   }

   @NotNull
   @Override
   public StateFlow<Boolean> isSampleSoftware() {
      return this.adapter.isSampleSoftware();
   }

   @NotNull
   protected final MutableStateFlow<TYPE_VARIANT> get_typeVariant() {
      return this._typeVariant;
   }

   @NotNull
   @Override
   public StateFlow<TYPE_VARIANT> getTypeVariant() {
      return FlowKt.asStateFlow(this._typeVariant);
   }

   @NotNull
   protected final MutableStateFlow<String> get_productName() {
      return this._productName;
   }

   @NotNull
   @Override
   public StateFlow<String> getProductName() {
      return FlowKt.asStateFlow(this._productName);
   }

   @NotNull
   @Override
   public StateFlow<Boolean> isSampleHardware() {
      return FlowKt.asStateFlow(this._isSampleHardware);
   }

   @NotNull
   @Override
   public StateFlow<List<BikeComponentIssue>> getIssues() {
      return this.adapter.getIssues();
   }

   @Override
   protected void doInit() {
      this.initTypeVariantAndProductNameCalculation();
      this.initSampleHardwareDetection();
      this.initProductCodeTrim();
   }

   public void initTypeVariantAndProductNameCalculation() {
      FlowKt.launchIn(
         FlowKt.onEach(
            FlowKt.flowCombine(
               this.adapter.getComponentType(),
               this.getConnectedState(),
               (Function3<? super Bes2ComponentType, ? super EConnectedState, ? super Continuation<? super TYPE_VARIANT>, ? extends Object>)(
                  new Bes2ComponentInformationService.initTypeVariantAndProductNameCalculation$1<>(this, null)
               )
            ),
            (Function2<? super TYPE_VARIANT, ? super Continuation<? super Unit>, ? extends Object>)(
               new Bes2ComponentInformationService.initTypeVariantAndProductNameCalculation$2<>(this, null)
            )
         ),
         this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(
            FlowKt.flowCombine(
               this.adapter.getComponentType(),
               this.getConnectedState(),
               (Function3<? super Bes2ComponentType, ? super EConnectedState, ? super Continuation<? super String>, ? extends Object>)(
                  new Bes2ComponentInformationService.initTypeVariantAndProductNameCalculation$3<>(this, null)
               )
            ),
            (Function2<? super String, ? super Continuation<? super Unit>, ? extends Object>)(
               new Bes2ComponentInformationService.initTypeVariantAndProductNameCalculation$4<>(this, null)
            )
         ),
         this.getScope()
      );
   }

   private final void initSampleHardwareDetection() {
      this.ifConnectedMapNotNull(this.getPartNumber(), this._isSampleHardware, Bes2ComponentInformationService.initSampleHardwareDetection$1.INSTANCE);
   }

   private final void initProductCodeTrim() {
      this.ifConnectedMapNotNull(this.adapter.getProductCode(), this._productCode, Bes2ComponentInformationService.initProductCodeTrim$1.INSTANCE);
   }

   private final TYPE_VARIANT calculateTypeVariant(EConnectedState con, Bes2ComponentType typ) {
      return !EConnectedState.Companion.isConnected(con) ? (TYPE_VARIANT)null : this.doCalculateTypeVariant(typ);
   }

   @NotNull
   protected abstract TYPE_VARIANT doCalculateTypeVariant(@Nullable Bes2ComponentType var1);

   private final String calculateProductName(EConnectedState con, Bes2ComponentType typ) {
      return !EConnectedState.Companion.isConnected(con) ? (String)null : this.doCalculateProductName(typ);
   }

   @Nullable
   protected abstract String doCalculateProductName(@Nullable Bes2ComponentType var1);

   protected final <K, L> void ifConnectedMapNotNull(
      @NotNull StateFlow<? extends K> source, @NotNull MutableStateFlow<L> target, @NotNull Function1<? super K, ? extends L> f
   ) {
      Intrinsics.checkNotNullParameter(source, "source");
      Intrinsics.checkNotNullParameter(target, "target");
      Intrinsics.checkNotNullParameter(f, "f");
      FlowKt.launchIn(
         FlowKt.onEach(
            FlowKt.flowCombine(
               this.adapter.getConnectedState(),
               source,
               (Function3<? super EConnectedState, ? super T, ? super Continuation<? super L>, ? extends Object>)(
                  new Bes2ComponentInformationService.ifConnectedMapNotNull$1<>(f, null)
               )
            ),
            (Function2<? super L, ? super Continuation<? super Unit>, ? extends Object>)(
               new Bes2ComponentInformationService.ifConnectedMapNotNull$2<>(target, null)
            )
         ),
         this.getScope()
      );
   }

   protected final <K1, K2, L> void ifConnectedMap(
      @NotNull StateFlow<? extends K1> source1,
      @NotNull StateFlow<? extends K2> source2,
      @NotNull MutableStateFlow<L> target,
      @NotNull Function2<? super K1, ? super K2, ? extends L> f
   ) {
      Intrinsics.checkNotNullParameter(source1, "source1");
      Intrinsics.checkNotNullParameter(source2, "source2");
      Intrinsics.checkNotNullParameter(target, "target");
      Intrinsics.checkNotNullParameter(f, "f");
      FlowKt.launchIn(
         FlowKt.onEach(
            FlowKt.combine(
               this.adapter.getConnectedState(),
               source1,
               source2,
               (Function4<? super EConnectedState, ? super T, ? super T, ? super Continuation<? super L>, ? extends Object>)(
                  new Bes2ComponentInformationService.ifConnectedMap$1<>(f, null)
               )
            ),
            (Function2<? super L, ? super Continuation<? super Unit>, ? extends Object>)(new Bes2ComponentInformationService.ifConnectedMap$2<>(target, null))
         ),
         this.getScope()
      );
   }

   protected final <K1, K2, L> void ifConnectedMapNotNull(
      @NotNull StateFlow<? extends K1> source1,
      @NotNull StateFlow<? extends K2> source2,
      @NotNull MutableStateFlow<L> target,
      @NotNull Function2<? super K1, ? super K2, ? extends L> f
   ) {
      Intrinsics.checkNotNullParameter(source1, "source1");
      Intrinsics.checkNotNullParameter(source2, "source2");
      Intrinsics.checkNotNullParameter(target, "target");
      Intrinsics.checkNotNullParameter(f, "f");
      this.ifConnectedMap(source1, source2, target, new Bes2ComponentInformationService.ifConnectedMapNotNull$3<>(f));
   }

   @NotNull
   @Override
   public Either<ErrorResult, Unit> clearErrorMemory() {
      return (Either<ErrorResult, Unit>)KotlinBruecke.BuildersKt_runBlocking$default(
         null, new Bes2ComponentInformationService.clearErrorMemory$1<>(this, null), 1, null
      );
   }

   public static final TYPE_VARIANT access$calculateTypeVariant(Bes2ComponentInformationService $this, EConnectedState con, Bes2ComponentType typ) {
      return $this.calculateTypeVariant(con, typ);
   }

   public static final String access$calculateProductName(Bes2ComponentInformationService $this, EConnectedState con, Bes2ComponentType typ) {
      return $this.calculateProductName(con, typ);
   }

   @DebugMetadata(
      f = "Bes2ComponentInformationService.kt",
      l = 161,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2ComponentInformationService$clearErrorMemory$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\"\b\b\u0000\u0010\u0004*\u00020\u0005*\u00020\u0006H\u008a@",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "T",
            "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ComponentAdapter;",
            "Lkotlinx/coroutines/CoroutineScope;"
      }
   )
   static final class clearErrorMemory$1<T extends Bes2ComponentAdapter>
      extends SuspendLambda
      implements Function2<CoroutineScope, Continuation<? super Either<ErrorResult, Unit>>, Object> {
      int label;
      final Bes2ComponentInformationService<T> this$0;

      clearErrorMemory$1(Bes2ComponentInformationService<T> $receiver, Continuation<? super Bes2ComponentInformationService.clearErrorMemory$1> $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Object var10000;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               var10000 = this.this$0.getAdapter();
               Continuation var10001 = this;
               this.label = 1;
               var10000 = (Bes2ComponentAdapter)var10000.clearAndReadErrorMemory(var10001);
               if (var10000 == var2) {
                  return var2;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               var10000 = (Bes2ComponentAdapter)$result;
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return var10000;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new Bes2ComponentInformationService.clearErrorMemory$1<>(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Either<ErrorResult, Unit>> p2) {
         return ((Bes2ComponentInformationService.clearErrorMemory$1)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2ComponentInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2ComponentInformationService$ifConnectedMap$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u0001\"\b\b\u0003\u0010\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u0002H\u00022\u0006\u0010\t\u001a\u0002H\u0003H\u008a@",
      d2 = {
            "<anonymous>",
            "L",
            "K1",
            "K2",
            "T",
            "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ComponentAdapter;",
            "con",
            "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;",
            "k1",
            "k2"
      }
   )
   static final class ifConnectedMap$1<K1, K2, L> extends SuspendLambda implements Function4<EConnectedState, K1, K2, Continuation<? super L>, Object> {
      int label;
      Object L$0;
      Object L$1;
      Object L$2;
      final Function2<K1, K2, L> $f;

      ifConnectedMap$1(Function2<? super K1, ? super K2, ? extends L> $f, Continuation<? super Bes2ComponentInformationService.ifConnectedMap$1> $completion) {
         super(4, $completion);
         this.$f = $f;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               EConnectedState con = (EConnectedState)this.L$0;
               Object k1 = this.L$1;
               Object k2 = this.L$2;
               return !EConnectedState.Companion.isConnected(con) ? null : this.$f.invoke((K1)k1, (K2)k2);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(@NotNull EConnectedState p1, K1 p2, K2 p3, @Nullable Continuation<? super L> p4) {
         Bes2ComponentInformationService.ifConnectedMap$1 var5 = new Bes2ComponentInformationService.ifConnectedMap$1<>(this.$f, p4);
         var5.L$0 = p1;
         var5.L$1 = p2;
         var5.L$2 = p3;
         return var5.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2ComponentInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2ComponentInformationService$ifConnectedMap$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u0004\"\b\b\u0003\u0010\u0005*\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u0001H\u0004H\u008a@",
      d2 = {"<anonymous>", "", "K1", "K2", "L", "T", "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ComponentAdapter;", "it"}
   )
   static final class ifConnectedMap$2<L> extends SuspendLambda implements Function2<L, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final MutableStateFlow<L> $target;

      ifConnectedMap$2(MutableStateFlow<L> $target, Continuation<? super Bes2ComponentInformationService.ifConnectedMap$2> $completion) {
         super(2, $completion);
         this.$target = $target;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Object it = this.L$0;
               this.$target.setValue((L)it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2ComponentInformationService.ifConnectedMap$2 var3 = new Bes2ComponentInformationService.ifConnectedMap$2<>(this.$target, $completion);
         var3.L$0 = value;
         return var3;
      }

      @Nullable
      public final Object invoke(@Nullable L p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2ComponentInformationService.ifConnectedMap$2)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2ComponentInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2ComponentInformationService$ifConnectedMapNotNull$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0001\"\b\b\u0002\u0010\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u0001H\u0002H\u008a@",
      d2 = {
            "<anonymous>",
            "L",
            "K",
            "T",
            "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ComponentAdapter;",
            "con",
            "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;",
            "k"
      }
   )
   static final class ifConnectedMapNotNull$1<K, L> extends SuspendLambda implements Function3<EConnectedState, K, Continuation<? super L>, Object> {
      int label;
      Object L$0;
      Object L$1;
      final Function1<K, L> $f;

      ifConnectedMapNotNull$1(Function1<? super K, ? extends L> $f, Continuation<? super Bes2ComponentInformationService.ifConnectedMapNotNull$1> $completion) {
         super(3, $completion);
         this.$f = $f;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               EConnectedState con = (EConnectedState)this.L$0;
               Object k = this.L$1;
               return EConnectedState.Companion.isConnected(con) && k != null ? this.$f.invoke((K)k) : null;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(@NotNull EConnectedState p1, @Nullable K p2, @Nullable Continuation<? super L> p3) {
         Bes2ComponentInformationService.ifConnectedMapNotNull$1 var4 = new Bes2ComponentInformationService.ifConnectedMapNotNull$1<>(this.$f, p3);
         var4.L$0 = p1;
         var4.L$1 = p2;
         return var4.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2ComponentInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2ComponentInformationService$ifConnectedMapNotNull$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\b\b\u0002\u0010\u0004*\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u0001H\u0003H\u008a@",
      d2 = {"<anonymous>", "", "K", "L", "T", "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ComponentAdapter;", "it"}
   )
   static final class ifConnectedMapNotNull$2<L> extends SuspendLambda implements Function2<L, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final MutableStateFlow<L> $target;

      ifConnectedMapNotNull$2(MutableStateFlow<L> $target, Continuation<? super Bes2ComponentInformationService.ifConnectedMapNotNull$2> $completion) {
         super(2, $completion);
         this.$target = $target;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Object it = this.L$0;
               this.$target.setValue((L)it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2ComponentInformationService.ifConnectedMapNotNull$2 var3 = new Bes2ComponentInformationService.ifConnectedMapNotNull$2<>(this.$target, $completion);
         var3.L$0 = value;
         return var3;
      }

      @Nullable
      public final Object invoke(@Nullable L p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2ComponentInformationService.ifConnectedMapNotNull$2)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u0001\"\b\b\u0003\u0010\u0004*\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u0001H\u00022\b\u0010\u0007\u001a\u0004\u0018\u0001H\u0003H\n\u00a2\u0006\u0004\b\b\u0010\t",
      d2 = {
            "<anonymous>",
            "L",
            "K1",
            "K2",
            "T",
            "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ComponentAdapter;",
            "k1",
            "k2",
            "invoke",
            "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"
      }
   )
   static final class ifConnectedMapNotNull$3<K1, K2, L> extends Lambda implements Function2<K1, K2, L> {
      final Function2<K1, K2, L> $f;

      ifConnectedMapNotNull$3(Function2<? super K1, ? super K2, ? extends L> $f) {
         super(2);
         this.$f = $f;
      }

      @Nullable
      @Override
      public final L invoke(@Nullable K1 k1, @Nullable K2 k2) {
         return k1 != null && k2 != null ? this.$f.invoke((K1)k1, (K2)k2) : null;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0005",
      d2 = {"<anonymous>", "", "T", "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ComponentAdapter;", "it", "invoke"}
   )
   static final class initProductCodeTrim$1 extends Lambda implements Function1<String, String> {
      public static final Bes2ComponentInformationService.initProductCodeTrim$1 INSTANCE = new Bes2ComponentInformationService.initProductCodeTrim$1();

      initProductCodeTrim$1() {
         super(1);
      }

      @NotNull
      public final String invoke(@NotNull String it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return StringsKt.trim(it).toString();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0004\b\u0006\u0010\u0007",
      d2 = {
            "<anonymous>",
            "",
            "T",
            "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ComponentAdapter;",
            "it",
            "",
            "invoke",
            "(Ljava/lang/String;)Ljava/lang/Boolean;"
      }
   )
   static final class initSampleHardwareDetection$1 extends Lambda implements Function1<String, Boolean> {
      public static final Bes2ComponentInformationService.initSampleHardwareDetection$1 INSTANCE = new Bes2ComponentInformationService.initSampleHardwareDetection$1();

      initSampleHardwareDetection$1() {
         super(1);
      }

      @NotNull
      public final Boolean invoke(@NotNull String it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return it.length() == 10 ? false : it.length() != 12 || !KotlinBruecke.StringsKt_endsWith$default(it, "00", false, 2, null);
      }
   }

   @DebugMetadata(
      f = "Bes2ComponentInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2ComponentInformationService$initTypeVariantAndProductNameCalculation$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u008a@",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
            "T",
            "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ComponentAdapter;",
            "pc",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
            "con",
            "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;"
      }
   )
   static final class initTypeVariantAndProductNameCalculation$1<T extends Bes2ComponentAdapter>
      extends SuspendLambda
      implements Function3<Bes2ComponentType, EConnectedState, Continuation<? super TYPE_VARIANT>, Object> {
      int label;
      Object L$0;
      Object L$1;
      final Bes2ComponentInformationService<T> this$0;

      initTypeVariantAndProductNameCalculation$1(
         Bes2ComponentInformationService<T> $receiver,
         Continuation<? super Bes2ComponentInformationService.initTypeVariantAndProductNameCalculation$1> $completion
      ) {
         super(3, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Bes2ComponentType pc = (Bes2ComponentType)this.L$0;
               EConnectedState con = (EConnectedState)this.L$1;
               return Bes2ComponentInformationService.access$calculateTypeVariant(this.this$0, con, pc);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(@Nullable Bes2ComponentType p1, @NotNull EConnectedState p2, @Nullable Continuation<? super TYPE_VARIANT> p3) {
         Bes2ComponentInformationService.initTypeVariantAndProductNameCalculation$1 var4 = new Bes2ComponentInformationService.initTypeVariantAndProductNameCalculation$1<>(
            this.this$0, p3
         );
         var4.L$0 = p1;
         var4.L$1 = p2;
         return var4.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2ComponentInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2ComponentInformationService$initTypeVariantAndProductNameCalculation$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "T",
            "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ComponentAdapter;",
            "it",
            "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;"
      }
   )
   static final class initTypeVariantAndProductNameCalculation$2<T extends Bes2ComponentAdapter>
      extends SuspendLambda
      implements Function2<TYPE_VARIANT, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final Bes2ComponentInformationService<T> this$0;

      initTypeVariantAndProductNameCalculation$2(
         Bes2ComponentInformationService<T> $receiver,
         Continuation<? super Bes2ComponentInformationService.initTypeVariantAndProductNameCalculation$2> $completion
      ) {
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
               TYPE_VARIANT it = (TYPE_VARIANT)this.L$0;
               this.this$0.get_typeVariant().setValue(it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2ComponentInformationService.initTypeVariantAndProductNameCalculation$2 var3 = new Bes2ComponentInformationService.initTypeVariantAndProductNameCalculation$2<>(
            this.this$0, $completion
         );
         var3.L$0 = value;
         return var3;
      }

      @Nullable
      public final Object invoke(@Nullable TYPE_VARIANT p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2ComponentInformationService.initTypeVariantAndProductNameCalculation$2)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2ComponentInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2ComponentInformationService$initTypeVariantAndProductNameCalculation$3"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0018\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "T",
            "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ComponentAdapter;",
            "pc",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
            "con",
            "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;"
      }
   )
   static final class initTypeVariantAndProductNameCalculation$3<T extends Bes2ComponentAdapter>
      extends SuspendLambda
      implements Function3<Bes2ComponentType, EConnectedState, Continuation<? super String>, Object> {
      int label;
      Object L$0;
      Object L$1;
      final Bes2ComponentInformationService<T> this$0;

      initTypeVariantAndProductNameCalculation$3(
         Bes2ComponentInformationService<T> $receiver,
         Continuation<? super Bes2ComponentInformationService.initTypeVariantAndProductNameCalculation$3> $completion
      ) {
         super(3, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Bes2ComponentType pc = (Bes2ComponentType)this.L$0;
               EConnectedState con = (EConnectedState)this.L$1;
               return Bes2ComponentInformationService.access$calculateProductName(this.this$0, con, pc);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(@Nullable Bes2ComponentType p1, @NotNull EConnectedState p2, @Nullable Continuation<? super String> p3) {
         Bes2ComponentInformationService.initTypeVariantAndProductNameCalculation$3 var4 = new Bes2ComponentInformationService.initTypeVariantAndProductNameCalculation$3<>(
            this.this$0, p3
         );
         var4.L$0 = p1;
         var4.L$1 = p2;
         return var4.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2ComponentInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2ComponentInformationService$initTypeVariantAndProductNameCalculation$4"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u008a@",
      d2 = {"<anonymous>", "", "T", "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ComponentAdapter;", "it", ""}
   )
   static final class initTypeVariantAndProductNameCalculation$4<T extends Bes2ComponentAdapter>
      extends SuspendLambda
      implements Function2<String, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final Bes2ComponentInformationService<T> this$0;

      initTypeVariantAndProductNameCalculation$4(
         Bes2ComponentInformationService<T> $receiver,
         Continuation<? super Bes2ComponentInformationService.initTypeVariantAndProductNameCalculation$4> $completion
      ) {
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
               String it = (String)this.L$0;
               this.this$0.get_productName().setValue(it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2ComponentInformationService.initTypeVariantAndProductNameCalculation$4 var3 = new Bes2ComponentInformationService.initTypeVariantAndProductNameCalculation$4<>(
            this.this$0, $completion
         );
         var3.L$0 = value;
         return var3;
      }

      @Nullable
      public final Object invoke(@Nullable String p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2ComponentInformationService.initTypeVariantAndProductNameCalculation$4)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
