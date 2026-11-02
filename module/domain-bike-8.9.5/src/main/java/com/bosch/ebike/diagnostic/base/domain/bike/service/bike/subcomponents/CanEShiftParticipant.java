package com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents;

import com.bosch.ebike.bes3.messagebus.EShiftAvailableAtSomePoint;
import com.bosch.ebike.bes3.messagebus.EShiftAvailableAtSomePoint.Builder;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.CanEShift;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ThirdPartyDeviceInfo;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.google.inject.Singleton;
import java.util.concurrent.CompletableFuture;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005\u00a2\u0006\u0002\u0010\u0004J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u0016J\u001a\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e0\rH\u0016R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\u0011",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/subcomponents/CanEShiftParticipant;",
         "Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/subcomponents/ThirdPartyComponentParticipant;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/CanEShift;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyDeviceInfo;",
         "()V",
         "delegateDp",
         "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
         "getDelegateDp",
         "()Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
         "getTypeVariant",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "deviceInfo",
         "removeDevice",
         "Ljava/util/concurrent/CompletableFuture;",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "domain-bike"
   }
)
public final class CanEShiftParticipant extends ThirdPartyComponentParticipant<CanEShift, ThirdPartyDeviceInfo> {
   @NotNull
   private final DataPoint<ThirdPartyDeviceInfo> delegateDp = RemoteControl.INSTANCE.getDataPoints().getCanEShiftDeviceInfo();

   public CanEShiftParticipant() {
      super(CanEShift.INSTANCE);
   }

   @NotNull
   @Override
   public DataPoint<ThirdPartyDeviceInfo> getDelegateDp() {
      return this.delegateDp;
   }

   @NotNull
   @Override
   public TYPE_VARIANT getTypeVariant(@Nullable ThirdPartyDeviceInfo deviceInfo) {
      return TYPE_VARIANT.CAN_E_SHIFT_DEVICE;
   }

   @NotNull
   @Override
   public CompletableFuture<Either<ErrorResult, Unit>> removeDevice() {
      Builder builder;
      label11: {
         EShiftAvailableAtSomePoint currentValue = this.getBus().read(RemoteControl.INSTANCE.getDataPoints().getEShiftAvailableAtSomePoint());
         if (currentValue != null) {
            builder = currentValue.toBuilder();
            if (builder != null) {
               break label11;
            }
         }

         builder = EShiftAvailableAtSomePoint.newBuilder();
      }

      Builder oldValue = builder;
      Bus busRef = this.getBus();
      Method setMethod = RemoteControl.INSTANCE.getDataPoints().getEShiftAvailableAtSomePoint().getSet();
      EShiftAvailableAtSomePoint newValue = oldValue.setCan(false).build();
      Intrinsics.checkNotNullExpressionValue(newValue, "oldValue.setCan(false).build()");
      CompletableFuture future = busRef.rpcAsyncNative(setMethod, newValue).thenApply(x$0 -> CanEShiftParticipant.removeDevice$lambda$0((Either)x$0));
      Intrinsics.checkNotNullExpressionValue(future, "bus\n      .rpcAsyncNativ\u2026henApply { it.discard() }");
      return future;
   }

   private static final Either removeDevice$lambda$0(Either it) {
      return it.discard();
   }
}
