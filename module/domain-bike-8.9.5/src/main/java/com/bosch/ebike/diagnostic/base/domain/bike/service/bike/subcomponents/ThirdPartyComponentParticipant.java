package com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentRuntimeState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ThirdPartyComponent;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ThirdPartyDeviceInfo;
import com.bosch.ebike.diagnostic.common.bus.AbstractParticipant;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import java.util.concurrent.CompletableFuture;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00030\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\u00020\u0005B\r\u0012\u0006\u0010\u0006\u001a\u00028\u0000\u00a2\u0006\u0002\u0010\u0007J\b\u0010\u000f\u001a\u00020\u0010H\u0014J\u0017\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00018\u0001H&\u00a2\u0006\u0002\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00018\u0001H\u0002\u00a2\u0006\u0002\u0010\u0016J\u001a\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00100\u00190\u0018H&R\u0016\u0010\u0006\u001a\u00028\u0000X\u0096\u0004\u00a2\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0018\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\fX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u001b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/subcomponents/ThirdPartyComponentParticipant;",
         "A",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyComponent;",
         "T",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyDeviceInfo;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AbstractParticipant;",
         "base",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyComponent;)V",
         "getBase",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyComponent;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyComponent;",
         "delegateDp",
         "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
         "getDelegateDp",
         "()Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
         "doInit",
         "",
         "getTypeVariant",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "deviceInfo",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyDeviceInfo;)Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "readOrClear",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyDeviceInfo;)V",
         "removeDevice",
         "Ljava/util/concurrent/CompletableFuture;",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "domain-bike"
   }
)
public abstract class ThirdPartyComponentParticipant<A extends ThirdPartyComponent<T>, T extends ThirdPartyDeviceInfo> extends AbstractParticipant {
   @NotNull
   private final A base;

   public ThirdPartyComponentParticipant(@NotNull A base) {
      super(base, CollectionsKt.listOf(base.getDataPoints().getFullInfo()));
      Intrinsics.checkNotNullParameter(base, "base");
      this.base = (A)base;
   }

   @NotNull
   public A getBase() {
      return this.base;
   }

   @NotNull
   public abstract DataPoint<T> getDelegateDp();

   @NotNull
   public abstract CompletableFuture<Either<ErrorResult, Unit>> removeDevice();

   @NotNull
   public abstract TYPE_VARIANT getTypeVariant(@Nullable T deviceInfo);

   @Override
   protected void doInit() {
      this.subscribeToDataPointAndRead(this.getDelegateDp(), new ThirdPartyComponentParticipant.doInit$1<>(this));
      this.registerMethodWrapped(this.getBase().getMethods().getRemove(), new ThirdPartyComponentParticipant.doInit$2(this));
   }

   private final void readOrClear(T deviceInfo) {
      if ((deviceInfo != null ? deviceInfo.getAvailableAtSomePoint() : false) && !deviceInfo.isConnected()) {
         DataPoint runtimeStatesDp = this.getBase().getDataPoints().getRuntimeStates();
         ComponentRuntimeState[] missingStates = new ComponentRuntimeState[]{ComponentRuntimeState.MISSING};
         this.update(runtimeStatesDp, SetsKt.mutableSetOf(missingStates));
      } else {
         DataPoint runtimeStatesDp = this.getBase().getDataPoints().getRuntimeStates();
         ComponentRuntimeState[] noneStates = new ComponentRuntimeState[]{ComponentRuntimeState.NONE};
         this.update(runtimeStatesDp, SetsKt.mutableSetOf(noneStates));
      }

      this.update(this.getBase().getDataPoints().getIsConnected(), deviceInfo != null ? deviceInfo.isConnected() : false);
      this.update(this.getBase().getDataPoints().getAvailableAtSomePoint(), deviceInfo != null ? deviceInfo.getAvailableAtSomePoint() : null);
      if (deviceInfo != null ? deviceInfo.isConnected() : false) {
         this.update(this.getBase().getDataPoints().getProductName(), deviceInfo.getProductName());
         this.update(this.getBase().getDataPoints().getSerialNumber(), deviceInfo.getSerialNumber());
         this.update(this.getBase().getDataPoints().getManufacturerName(), deviceInfo.getManufacturerName());
         this.update(this.getBase().getDataPoints().getHardwareVersion(), deviceInfo.getHardwareVersion());
         this.update(this.getBase().getDataPoints().getSoftwareVersion(), deviceInfo.getSoftwareVersion());
      } else {
         this.update(this.getBase().getDataPoints().getProductName(), null);
         this.update(this.getBase().getDataPoints().getSerialNumber(), null);
         this.update(this.getBase().getDataPoints().getManufacturerName(), null);
         this.update(this.getBase().getDataPoints().getHardwareVersion(), null);
         this.update(this.getBase().getDataPoints().getSoftwareVersion(), null);
      }

      this.update(this.getBase().getDataPoints().getTypeVariant(), this.getTypeVariant((T)deviceInfo));
      this.update(this.getBase().getDataPoints().getFullInfo(), (T)deviceInfo);
   }

   public static final void access$readOrClear(ThirdPartyComponentParticipant $this, ThirdPartyDeviceInfo deviceInfo) {
      $this.readOrClear(deviceInfo);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\b\b\u0001\u0010\u0004*\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u0001H\u0004H\n\u00a2\u0006\u0004\b\u0007\u0010\b",
      d2 = {
            "<anonymous>",
            "",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyComponent;",
            "T",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyDeviceInfo;",
            "deviceInfo",
            "invoke",
            "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyDeviceInfo;)V"
      }
   )
   static final class doInit$1<T extends ThirdPartyDeviceInfo, A extends ThirdPartyComponent<T>> extends Lambda<Unit> implements Function1<Object, Unit> {
      final ThirdPartyComponentParticipant<A, T> this$0;

      doInit$1(ThirdPartyComponentParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      public final void invoke(@Nullable T deviceInfo) {
         ThirdPartyComponentParticipant.access$readOrClear(this.this$0, deviceInfo);
      }

      // Brückenmethode (im Bytecode vorhanden, von Vineflower weggelassen)
      public Unit invoke(Object p1) {
         this.invoke((T)p1);
         return Unit.INSTANCE;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001\"\u000e\b\u0000\u0010\u0005*\b\u0012\u0004\u0012\u0002H\u00070\u0006\"\b\b\u0001\u0010\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\u0004H\n\u00a2\u0006\u0004\b\n\u0010\u000b",
      d2 = {
            "<anonymous>",
            "Ljava/util/concurrent/CompletableFuture;",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyComponent;",
            "T",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyDeviceInfo;",
            "it",
            "invoke",
            "(Lkotlin/Unit;)Ljava/util/concurrent/CompletableFuture;"
      }
   )
   static final class doInit$2<A extends ThirdPartyComponent<T>, T extends ThirdPartyDeviceInfo>
      extends Lambda<CompletableFuture<Either<ErrorResult, Unit>>>
      implements Function1<Unit, CompletableFuture<Either<ErrorResult, Unit>>> {
      final ThirdPartyComponentParticipant<A, T> this$0;

      doInit$2(ThirdPartyComponentParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final CompletableFuture<Either<ErrorResult, Unit>> invoke(@NotNull Unit it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return this.this$0.removeDevice();
      }
   }
}
