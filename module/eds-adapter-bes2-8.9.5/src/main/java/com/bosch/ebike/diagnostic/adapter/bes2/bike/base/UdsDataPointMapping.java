package com.bosch.ebike.diagnostic.adapter.bes2.bike.base;

import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2UdsDataPoint;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002B3\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\u0002\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\tR\u0019\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u0014",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/base/UdsDataPointMapping;",
         "T",
         "",
         "serviceDp",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "udsDefinition",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$IReadable;",
         "supportedComponentTypes",
         "",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
         "(Lkotlinx/coroutines/flow/MutableStateFlow;Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$IReadable;Ljava/util/Set;)V",
         "getServiceDp",
         "()Lkotlinx/coroutines/flow/MutableStateFlow;",
         "getSupportedComponentTypes",
         "()Ljava/util/Set;",
         "getUdsDefinition",
         "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$IReadable;",
         "isSupportedByComponent",
         "",
         "componentType",
         "eds-adapter-bes2"
   }
)
public final class UdsDataPointMapping<T> {
   @NotNull
   private final MutableStateFlow<T> serviceDp;
   @NotNull
   private final Bes2UdsDataPoint.IReadable<T> udsDefinition;
   @NotNull
   private final Set<Bes2ComponentType> supportedComponentTypes;

   public UdsDataPointMapping(
      @NotNull MutableStateFlow<T> serviceDp,
      @NotNull Bes2UdsDataPoint.IReadable<T> udsDefinition,
      @NotNull Set<? extends Bes2ComponentType> supportedComponentTypes
   ) {
      super();
      Intrinsics.checkNotNullParameter(serviceDp, "serviceDp");
      Intrinsics.checkNotNullParameter(udsDefinition, "udsDefinition");
      Intrinsics.checkNotNullParameter(supportedComponentTypes, "supportedComponentTypes");
      this.serviceDp = serviceDp;
      this.udsDefinition = udsDefinition;
      this.supportedComponentTypes = (Set)supportedComponentTypes;
   }

   public UdsDataPointMapping(MutableStateFlow serviceDp, Bes2UdsDataPoint.IReadable udsDefinition, Set supportedComponentTypes, int mask, DefaultConstructorMarker marker) {
      this(serviceDp, udsDefinition, (mask & 4) != 0 ? SetsKt.emptySet() : supportedComponentTypes);
   }

   @NotNull
   public final MutableStateFlow<T> getServiceDp() {
      return this.serviceDp;
   }

   @NotNull
   public final Bes2UdsDataPoint.IReadable<T> getUdsDefinition() {
      return this.udsDefinition;
   }

   @NotNull
   public final Set<Bes2ComponentType> getSupportedComponentTypes() {
      return this.supportedComponentTypes;
   }

   public final boolean isSupportedByComponent(@Nullable Bes2ComponentType componentType) {
      return componentType == null || this.supportedComponentTypes.isEmpty() || this.supportedComponentTypes.contains(componentType);
   }
}