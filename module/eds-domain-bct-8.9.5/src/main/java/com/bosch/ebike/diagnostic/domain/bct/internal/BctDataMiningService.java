package com.bosch.ebike.diagnostic.domain.bct.internal;

import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.domain.bct.api.adapter.BctDatamining;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress;
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctError;
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctStatusInfo;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails;
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus;
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService;
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context;
import com.google.common.base.CaseFormat;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB/\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\b\u0010\r\u001a\u00020\u000eH\u0014J\b\u0010\u000f\u001a\u00020\u000eH\u0002J$\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014H\u0002J\u0014\u0010\u0017\u001a\u00020\u00182\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u001aH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/bct/internal/BctDataMiningService;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "bctService",
         "Lcom/bosch/ebike/diagnostic/domain/bct/internal/BctServiceImpl;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "bctDataMiningWriter",
         "Lcom/bosch/ebike/diagnostic/domain/bct/internal/BctDataMiningWriter;",
         "systemStateService",
         "Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "(Lcom/bosch/ebike/diagnostic/domain/bct/internal/BctServiceImpl;Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lcom/bosch/ebike/diagnostic/domain/bct/internal/BctDataMiningWriter;Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;)V",
         "doInit",
         "",
         "lastBikeIdDataMining",
         "prepareDataAndWrite",
         "status",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;",
         "bctDatamining",
         "Ljava/util/EnumMap;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/adapter/BctDatamining;",
         "",
         "propertyToName",
         "",
         "prop",
         "Lkotlin/reflect/KProperty;",
         "Companion",
         "eds-domain-bct"
   }
)
public final class BctDataMiningService extends AbstractService {
   @NotNull
   public static final BctDataMiningService.Companion Companion = new BctDataMiningService.Companion(null);
   @NotNull
   private final BctServiceImpl bctService;
   @NotNull
   private final Bus bus;
   @NotNull
   private final BctDataMiningWriter bctDataMiningWriter;
   @NotNull
   private final SystemStateService systemStateService;
   @NotNull
   private final Settings settings;
   @NotNull
   private static final Logger LOGGER;

   @Inject
   private BctDataMiningService(
      BctServiceImpl bctService, Bus bus, BctDataMiningWriter bctDataMiningWriter, SystemStateService systemStateService, Settings settings
   ) {
      super(CollectionsKt.listOf(bctService));
      this.bctService = bctService;
      this.bus = bus;
      this.bctDataMiningWriter = bctDataMiningWriter;
      this.systemStateService = systemStateService;
      this.settings = settings;
   }

   @Override
   protected void doInit() {
      FlowKt.launchIn(
         FlowKt.combine(
            FlowKt.distinctUntilChanged(FlowKt.filterNotNull(FlowKt.conflate(BusFlowKt.busFlow(this.bus, BctAddress.DataPoints.Status.INSTANCE)))),
            this.systemStateService.isLoggedIn(),
            this.systemStateService.getCurrentContext(),
            new BctDataMiningService.doInit$1(this, null)
         ),
         this.getScope()
      );
   }

   private final void prepareDataAndWrite(BctStatusInfo status, EnumMap<BctDatamining, Integer> bctDatamining) {
      String bctSerialNumber = this.bctService.getBctDetails().getSerialNumber();
      BbpDetails var10000 = this.bus.read(BctAddress.DataPoints.BbpDetails.INSTANCE);
      if (var10000 == null) {
         var10000 = new BbpDetails(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
      }

      BbpDetails bbpDetails = var10000;
      KProperty1[] $this$associateBy$iv = new KProperty1[]{
         BctDataMiningService.prepareDataAndWrite$bbpDetailsDataMiningMap$1.INSTANCE,
         BctDataMiningService.prepareDataAndWrite$bbpDetailsDataMiningMap$2.INSTANCE,
         BctDataMiningService.prepareDataAndWrite$bbpDetailsDataMiningMap$3.INSTANCE,
         BctDataMiningService.prepareDataAndWrite$bbpDetailsDataMiningMap$4.INSTANCE,
         BctDataMiningService.prepareDataAndWrite$bbpDetailsDataMiningMap$5.INSTANCE,
         BctDataMiningService.prepareDataAndWrite$bbpDetailsDataMiningMap$6.INSTANCE,
         BctDataMiningService.prepareDataAndWrite$bbpDetailsDataMiningMap$7.INSTANCE
      };
      Iterable var19 = CollectionsKt.listOf($this$associateBy$iv);
      int $i$f$associateBy = 0;
      int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(var19, 10)), 16);
      Iterable $this$associateByTo$iv$iv = var19;
      Map destination$iv$iv = new LinkedHashMap(capacity$iv);
      int $i$f$associateByTo = 0;

      for (Object element$iv$iv : $this$associateByTo$iv$iv) {
         KProperty1 it = (KProperty1)element$iv$iv;
         Map var16 = destination$iv$iv;
         int $i$a$$associateBy$BctDataMiningService$prepareDataAndWrite$bbpDetailsDataMiningMap$8 = 0;
         String var10001 = this.propertyToName(it);
         it = (KProperty1)element$iv$iv;
         String var17 = var10001;
         var16 = var16;
         $i$a$$associateBy$BctDataMiningService$prepareDataAndWrite$bbpDetailsDataMiningMap$8 = 0;
         Object var18 = it.get(bbpDetails);
         var16.put(var17, var18);
      }

      Map bbpDetailsDataMiningMap = MapsKt.toMutableMap(destination$iv$iv);
      if (status.getOperationStatus() == BctOperationStatus.MEASUREMENT_FINISHED) {
         bbpDetailsDataMiningMap.put("MEASURED_CAPACITY", this.bus.read(BctAddress.DataPoints.MeasuredCapacity.INSTANCE));
      }

      this.bctDataMiningWriter.writeDataMining(bctDatamining, bbpDetailsDataMiningMap, bctSerialNumber);
   }

   private final void lastBikeIdDataMining() {
      this.bctService
         .getLastBikeId()
         .observeLeft(BctDataMiningService::lastBikeIdDataMining$lambda$2)
         .handleRight(x$0 -> BctDataMiningService.lastBikeIdDataMining$lambda$3(this, (UUID)x$0));
   }

   private final String propertyToName(KProperty<?> prop) {
      String var10000 = CaseFormat.LOWER_CAMEL.to(CaseFormat.UPPER_UNDERSCORE, prop.getName());
      Intrinsics.checkNotNullExpressionValue(var10000, "LOWER_CAMEL.to(CaseForma\u2026ER_UNDERSCORE, prop.name)");
      return var10000;
   }

   private static final void lastBikeIdDataMining$lambda$2(BctError it) {
      LOGGER.error("LastBikeId retrieval failed : " + it.getStatus());
   }

   private static final void lastBikeIdDataMining$lambda$3(BctDataMiningService this$0, UUID it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.bctDataMiningWriter.writeBikeId(it.toString());
   }

   // Original: public static final access$getLOGGER$cp() – in Java nicht möglich (verdeckt static final aus AbstractService)
   public static final Logger access$getLOGGER$cp$BctDataMiningService() {
      return LOGGER;
   }

   public static final Settings access$getSettings$p(BctDataMiningService $this) {
      return $this.settings;
   }

   public static final void access$lastBikeIdDataMining(BctDataMiningService $this) {
      $this.lastBikeIdDataMining();
   }

   public static final BctServiceImpl access$getBctService$p(BctDataMiningService $this) {
      return $this.bctService;
   }

   public static final void access$prepareDataAndWrite(BctDataMiningService $this, BctStatusInfo status, EnumMap bctDatamining) {
      $this.prepareDataAndWrite(status, bctDatamining);
   }

   static {
      Logger var10000 = LoggerFactory.getLogger(BctDataMiningService.class);
      Intrinsics.checkNotNullExpressionValue(var10000, "getLogger(BctDataMiningService::class.java)");
      LOGGER = var10000;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/bct/internal/BctDataMiningService$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "getLOGGER",
            "()Lorg/slf4j/Logger;",
            "eds-domain-bct"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Logger getLOGGER() {
         return BctDataMiningService.access$getLOGGER$cp$BctDataMiningService();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @DebugMetadata(
      f = "BctDataMiningService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.domain.bct.internal.BctDataMiningService$doInit$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "status",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;",
            "isLoggedIn",
            "",
            "currentContext",
            "Lcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;"
      }
   )
   static final class doInit$1 extends SuspendLambda implements Function4<Object, Object, Object, Object, Object> {
      int label;
      Object L$0;
      boolean Z$0;
      Object L$1;
      final BctDataMiningService this$0;

      doInit$1(BctDataMiningService $receiver, Continuation $completion) {
         super(4, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               BctStatusInfo status = (BctStatusInfo)this.L$0;
               boolean isLoggedIn = this.Z$0;
               Context currentContext = (Context)this.L$1;
               if (BctOperationStatus.Companion.getBCT_ACTION_FINISHED_OR_ERROR_STATES().contains(status.getOperationStatus())) {
                  if (isLoggedIn && currentContext == Context.IBD) {
                     if (BctDataMiningService.access$getSettings$p(this.this$0).get(Setting.bctEnableBikeIdRetrieval)) {
                        BctDataMiningService.access$lastBikeIdDataMining(this.this$0);
                     }

                     Either dataMining = BctDataMiningService.access$getBctService$p(this.this$0)
                        .getBctMiningData()
                        .observeRight(x$0 -> BctDataMiningService.doInit$1.invokeSuspend$lambda$0(this.this$0, status, (EnumMap)x$0));
                     BctDataMiningService.Companion.getLOGGER().debug("BCT dataMining returned {}", dataMining);
                  }
               } else {
                  BctDataMiningService.Companion.getLOGGER().debug("RoleType is not IBD. BCT dataMining not possible");
               }

               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(@NotNull BctStatusInfo p1, boolean p2, @NotNull Context p3, @Nullable Continuation<? super Unit> p4) {
         BctDataMiningService.doInit$1 var5 = new BctDataMiningService.doInit$1(this.this$0, p4);
         var5.L$0 = p1;
         var5.Z$0 = p2;
         var5.L$1 = p3;
         return var5.invokeSuspend(Unit.INSTANCE);
      }

      private static final void invokeSuspend$lambda$0(BctDataMiningService this$0, BctStatusInfo $status, EnumMap it) {
         Intrinsics.checkNotNullExpressionValue(it, "it");
         BctDataMiningService.access$prepareDataAndWrite(this$0, $status, it);
      }

      // Brückenmethode wie im Kotlin-Bytecode (FunctionN roh implementiert).
      // Achtung: das Boolean muss explizit entboxt werden, sonst wählt javac in Phase 1
      // (nur Widening Reference Conversion) wieder diese Brücke selbst -> Rekursion.
      public Object invoke(Object p1, Object p2, Object p3, Object p4) {
         return this.invoke((BctStatusInfo)p1, ((Boolean)p2).booleanValue(), (Context)p3, (Continuation)p4);
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Property-Referenz (von Vineflower ausgelassen)
   static final class prepareDataAndWrite$bbpDetailsDataMiningMap$1 extends kotlin.jvm.internal.PropertyReference1Impl {
      public static final prepareDataAndWrite$bbpDetailsDataMiningMap$1 INSTANCE = new prepareDataAndWrite$bbpDetailsDataMiningMap$1();

      prepareDataAndWrite$bbpDetailsDataMiningMap$1() {
         super(BbpDetails.class, "manufacturingDate", "getManufacturingDate()Ljava/lang/String;", 0);
      }

      public Object get(Object p0) {
         return ((BbpDetails)p0).getManufacturingDate();
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Property-Referenz (von Vineflower ausgelassen)
   static final class prepareDataAndWrite$bbpDetailsDataMiningMap$2 extends kotlin.jvm.internal.PropertyReference1Impl {
      public static final prepareDataAndWrite$bbpDetailsDataMiningMap$2 INSTANCE = new prepareDataAndWrite$bbpDetailsDataMiningMap$2();

      prepareDataAndWrite$bbpDetailsDataMiningMap$2() {
         super(BbpDetails.class, "hwVersion", "getHwVersion()Ljava/lang/String;", 0);
      }

      public Object get(Object p0) {
         return ((BbpDetails)p0).getHwVersion();
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Property-Referenz (von Vineflower ausgelassen)
   static final class prepareDataAndWrite$bbpDetailsDataMiningMap$3 extends kotlin.jvm.internal.PropertyReference1Impl {
      public static final prepareDataAndWrite$bbpDetailsDataMiningMap$3 INSTANCE = new prepareDataAndWrite$bbpDetailsDataMiningMap$3();

      prepareDataAndWrite$bbpDetailsDataMiningMap$3() {
         super(BbpDetails.class, "nominalCapacity", "getNominalCapacity()Ljava/lang/Integer;", 0);
      }

      public Object get(Object p0) {
         return ((BbpDetails)p0).getNominalCapacity();
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Property-Referenz (von Vineflower ausgelassen)
   static final class prepareDataAndWrite$bbpDetailsDataMiningMap$4 extends kotlin.jvm.internal.PropertyReference1Impl {
      public static final prepareDataAndWrite$bbpDetailsDataMiningMap$4 INSTANCE = new prepareDataAndWrite$bbpDetailsDataMiningMap$4();

      prepareDataAndWrite$bbpDetailsDataMiningMap$4() {
         super(BbpDetails.class, "fullChargeCycles", "getFullChargeCycles()Ljava/lang/Double;", 0);
      }

      public Object get(Object p0) {
         return ((BbpDetails)p0).getFullChargeCycles();
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Property-Referenz (von Vineflower ausgelassen)
   static final class prepareDataAndWrite$bbpDetailsDataMiningMap$5 extends kotlin.jvm.internal.PropertyReference1Impl {
      public static final prepareDataAndWrite$bbpDetailsDataMiningMap$5 INSTANCE = new prepareDataAndWrite$bbpDetailsDataMiningMap$5();

      prepareDataAndWrite$bbpDetailsDataMiningMap$5() {
         super(BbpDetails.class, "partNumber", "getPartNumber()Ljava/lang/String;", 0);
      }

      public Object get(Object p0) {
         return ((BbpDetails)p0).getPartNumber();
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Property-Referenz (von Vineflower ausgelassen)
   static final class prepareDataAndWrite$bbpDetailsDataMiningMap$6 extends kotlin.jvm.internal.PropertyReference1Impl {
      public static final prepareDataAndWrite$bbpDetailsDataMiningMap$6 INSTANCE = new prepareDataAndWrite$bbpDetailsDataMiningMap$6();

      prepareDataAndWrite$bbpDetailsDataMiningMap$6() {
         super(BbpDetails.class, "serialNumber", "getSerialNumber()Ljava/lang/String;", 0);
      }

      public Object get(Object p0) {
         return ((BbpDetails)p0).getSerialNumber();
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Property-Referenz (von Vineflower ausgelassen)
   static final class prepareDataAndWrite$bbpDetailsDataMiningMap$7 extends kotlin.jvm.internal.PropertyReference1Impl {
      public static final prepareDataAndWrite$bbpDetailsDataMiningMap$7 INSTANCE = new prepareDataAndWrite$bbpDetailsDataMiningMap$7();

      prepareDataAndWrite$bbpDetailsDataMiningMap$7() {
         super(BbpDetails.class, "swVersion", "getSwVersion()Ljava/lang/String;", 0);
      }

      public Object get(Object p0) {
         return ((BbpDetails)p0).getSwVersion();
      }
   }
}
