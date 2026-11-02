package com.bosch.ebike.diagnostic.service.bes3;

import com.bosch.ebike.bes3.messagebus.IdentifierAvailableApplication;
import com.bosch.ebike.bes3.messagebus.BleConnectionStateEnumType.BleConnectionStateEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Diagnosable;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ThirdPartyComponent;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BleDevice;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BoschBleDevice;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.domain.common.productname.ProductName;
import com.bosch.ebike.diagnostic.domain.common.productname.ProductNameService;
import com.bosch.ebike.diagnostic.domain.common.productname.ProductName.Given;
import com.bosch.ebike.diagnostic.domain.common.productname.ProductName.NotAvailable;
import com.bosch.ebike.diagnostic.domain.common.productname.ProductName.UnknownName;
import com.bosch.ebike.diagnostic.domain.common.productname.ProductNameService.Companion;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u000f\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0014J\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0011H\u0002J\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\u0006\u0010\u000f\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0003H\u0016J\u0010\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0014\u0010\u0014\u001a\u00020\n2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0011H\u0002J\u0010\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0012H\u0002J\u0018\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u000e2\u0006\u0010\u000f\u001a\u00020\u0003H\u0002J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000f\u001a\u00020\u0003H\u0016J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\u0006\u0010\u000f\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/Bes3ProductNameService;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductNameService;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Diagnosable;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;)V",
         "latestKnownProductNameStorage",
         "Ljava/util/concurrent/ConcurrentMap;",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName;",
         "doInit",
         "",
         "getProductNameImpl",
         "Lkotlinx/coroutines/flow/Flow;",
         "comp",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyComponent;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice;",
         "getProductNameNow",
         "getProductNameValue",
         "getSerialNumber",
         "",
         "latestKnownProductName",
         "productNames",
         "eds-domain-bes3"
   }
)
public final class Bes3ProductNameService extends AbstractService implements ProductNameService<Diagnosable> {
   @NotNull
   private final Bus bus;
   @NotNull
   private final ConcurrentMap<Diagnosable, StateFlow<ProductName>> latestKnownProductNameStorage;

   @Inject
   public Bes3ProductNameService(@NotNull Bus bus) {
      super(CollectionsKt.emptyList());
      Intrinsics.checkNotNullParameter(bus, "bus");
      this.bus = bus;
      this.latestKnownProductNameStorage = new ConcurrentHashMap<>();
   }

   private final Flow<ProductName> getProductNameImpl(Component comp) {
      DataPoint[] dataPoints = new DataPoint[]{
         comp.getDataPoints().getConnectedState(), comp.getDataPoints().getComponentConnectedAndFullyReadOut(), comp.getDataPoints().getProductCode()
      };
      List dependencies = CollectionsKt.plus(
         CollectionsKt.listOf(dataPoints),
         Intrinsics.areEqual(comp, DriveUnit.INSTANCE)
            ? CollectionsKt.listOf(DriveUnit.INSTANCE.getDataPoints().getProductApplicationAvailable())
            : CollectionsKt.listOf(comp.getDataPoints().getProductName())
      );
      return BusFlowKt.busFlow(this.bus, dependencies, new Bes3ProductNameService.getProductNameImpl$1(this, comp, null));
   }

   private final Flow<ProductName> getProductNameImpl(BleDevice comp) {
      DataPoint[] dataPoints = new DataPoint[]{
         comp.getDataPoints().getConnectionState(), comp.getDataPoints().getReadingDataFromDevice(), comp.getDataPoints().getProductName()
      };
      List dependencies = CollectionsKt.plus(
         CollectionsKt.listOf(dataPoints),
         comp instanceof BoschBleDevice ? CollectionsKt.listOf(((BoschBleDevice)comp).getDataPoints().getProductCode()) : CollectionsKt.emptyList()
      );
      return BusFlowKt.busFlow(this.bus, dependencies, new Bes3ProductNameService.getProductNameImpl$2(this, comp, null));
   }

   private final Flow<ProductName> getProductNameImpl(ThirdPartyComponent<?> comp) {
      List dependencies = CollectionsKt.listOf(comp.getDataPoints().getFullInfo());
      return BusFlowKt.busFlow(this.bus, dependencies, new Bes3ProductNameService.getProductNameImpl$3(this, comp, null));
   }

   @NotNull
   public Flow<ProductName> productNames(@NotNull Diagnosable comp) {
      Intrinsics.checkNotNullParameter(comp, "comp");
      Diagnosable diagnosable = comp;
      Flow productNameFlow;
      if (diagnosable instanceof Component) {
         productNameFlow = this.getProductNameImpl((Component)comp);
      } else if (diagnosable instanceof BleDevice) {
         productNameFlow = this.getProductNameImpl((BleDevice)comp);
      } else {
         if (!(diagnosable instanceof ThirdPartyComponent)) {
            String notImplementedMessage = "implement this diagnosable: " + comp;
            throw new NotImplementedError("An operation is not implemented: " + notImplementedMessage);
         }

         productNameFlow = this.getProductNameImpl((ThirdPartyComponent<?>)comp);
      }

      return productNameFlow;
   }

   @NotNull
   public ProductName getProductNameNow(@NotNull Diagnosable comp) {
      Intrinsics.checkNotNullParameter(comp, "comp");
      Diagnosable diagnosable = comp;
      ProductName productName;
      if (diagnosable instanceof Component) {
         productName = this.getProductNameValue((Component)comp);
      } else if (diagnosable instanceof BleDevice) {
         productName = this.getProductNameValue((BleDevice)comp);
      } else {
         if (!(diagnosable instanceof ThirdPartyComponent)) {
            String notImplementedMessage = "implement this diagnosable: " + comp;
            throw new NotImplementedError("An operation is not implemented: " + notImplementedMessage);
         }

         productName = this.getProductNameValue((ThirdPartyComponent<?>)comp);
      }

      return productName;
   }

   @NotNull
   public StateFlow<ProductName> latestKnownProductName(@NotNull Diagnosable comp) {
      Intrinsics.checkNotNullParameter(comp, "comp");
      return com.bosch.ebike.diagnostic.domain.common.productname.ProductNameService.Companion.latestKnownProductNameDefaultImpl$default(
         ProductNameService.Companion, this, this.latestKnownProductNameStorage, this.getScope(), this.getSerialNumber(comp), comp, null, 16, null
      );
   }

   private final Flow<String> getSerialNumber(Diagnosable comp) {
      return BusFlowKt.busFlow(this.bus, comp.getDataPoints().getSerialNumber());
   }

   private final ProductName getProductNameValue(Component comp) {
      if (!EConnectedState.Companion.isConnected(this.bus.read(comp.getDataPoints().getConnectedState()))) {
         return UnknownName.INSTANCE;
      }

      if (!Intrinsics.areEqual(this.bus.read(comp.getDataPoints().getComponentConnectedAndFullyReadOut()), true)) {
         return NotAvailable.INSTANCE;
      }

      String normalNameRaw;
      if (Intrinsics.areEqual(comp, DriveUnit.INSTANCE)) {
         IdentifierAvailableApplication productApplicationAvailable = this.bus.read(DriveUnit.INSTANCE.getDataPoints().getProductApplicationAvailable());
         normalNameRaw = productApplicationAvailable != null ? productApplicationAvailable.getName() : null;
      } else {
         normalNameRaw = this.bus.read(comp.getDataPoints().getProductName());
      }

      String normalName = normalNameRaw;
      if (normalName != null) {
         return new Given(normalName);
      }

      String productCode = this.bus.read(comp.getDataPoints().getProductCode());
      return productCode != null ? new Given(productCode) : UnknownName.INSTANCE;
   }

   private final ProductName getProductNameValue(BleDevice comp) {
      if (this.bus.read(comp.getDataPoints().getConnectionState()) == BleConnectionStateEnum.UNRECOGNIZED) {
         return UnknownName.INSTANCE;
      }

      if (Intrinsics.areEqual(this.bus.read(comp.getDataPoints().getReadingDataFromDevice()), true)) {
         return NotAvailable.INSTANCE;
      }

      String normalName = this.bus.read(comp.getDataPoints().getProductName());
      if (normalName != null) {
         return new Given(normalName);
      }

      String productCode = comp instanceof BoschBleDevice ? this.bus.read(((BoschBleDevice)comp).getDataPoints().getProductCode()) : (String)null;
      return productCode != null ? new Given(productCode) : UnknownName.INSTANCE;
   }

   private final ProductName getProductNameValue(ThirdPartyComponent<?> comp) {
      if (!Intrinsics.areEqual(this.bus.read(comp.getDataPoints().getIsConnected()), true)) {
         return UnknownName.INSTANCE;
      }

      String normalName = this.bus.read(comp.getDataPoints().getProductName());
      return normalName != null ? new Given(normalName) : UnknownName.INSTANCE;
   }

   @Override
   protected void doInit() {
   }

   public static final ProductName access$getProductNameValue(Bes3ProductNameService $this, Component comp) {
      return $this.getProductNameValue(comp);
   }

   public static final ProductName access$getProductNameValue(Bes3ProductNameService $this, BleDevice comp) {
      return $this.getProductNameValue(comp);
   }

   public static final ProductName access$getProductNameValue(Bes3ProductNameService $this, ThirdPartyComponent comp) {
      return $this.getProductNameValue(comp);
   }

   @DebugMetadata(
      f = "Bes3ProductNameService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes3.Bes3ProductNameService$getProductNameImpl$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName;", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class getProductNameImpl$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ProductName>, Object> {
      int label;
      final Bes3ProductNameService this$0;
      final Component $comp;

      getProductNameImpl$1(Bes3ProductNameService $receiver, Component $comp, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$comp = $comp;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               return Bes3ProductNameService.access$getProductNameValue(this.this$0, this.$comp);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new Bes3ProductNameService.getProductNameImpl$1(this.this$0, this.$comp, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super ProductName> p2) {
         return ((Bes3ProductNameService.getProductNameImpl$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes3ProductNameService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes3.Bes3ProductNameService$getProductNameImpl$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName;", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class getProductNameImpl$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ProductName>, Object> {
      int label;
      final Bes3ProductNameService this$0;
      final BleDevice $comp;

      getProductNameImpl$2(Bes3ProductNameService $receiver, BleDevice $comp, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$comp = $comp;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               return Bes3ProductNameService.access$getProductNameValue(this.this$0, this.$comp);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new Bes3ProductNameService.getProductNameImpl$2(this.this$0, this.$comp, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super ProductName> p2) {
         return ((Bes3ProductNameService.getProductNameImpl$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes3ProductNameService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes3.Bes3ProductNameService$getProductNameImpl$3"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName;", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class getProductNameImpl$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ProductName>, Object> {
      int label;
      final Bes3ProductNameService this$0;
      final ThirdPartyComponent<?> $comp;

      getProductNameImpl$3(Bes3ProductNameService $receiver, ThirdPartyComponent $comp, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$comp = $comp;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               return Bes3ProductNameService.access$getProductNameValue(this.this$0, this.$comp);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new Bes3ProductNameService.getProductNameImpl$3(this.this$0, this.$comp, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super ProductName> p2) {
         return ((Bes3ProductNameService.getProductNameImpl$3)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
