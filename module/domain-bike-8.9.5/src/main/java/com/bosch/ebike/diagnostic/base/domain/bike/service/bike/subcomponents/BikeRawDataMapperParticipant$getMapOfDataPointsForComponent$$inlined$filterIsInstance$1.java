package com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.BikeDataPoint;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 3,
   xi = 48,
   d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007",
   d2 = {"<anonymous>", "", "R", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Boolean;", "kotlin/sequences/SequencesKt___SequencesKt$filterIsInstance$1"}
)
public final class BikeRawDataMapperParticipant$getMapOfDataPointsForComponent$$inlined$filterIsInstance$1
   extends Lambda<Boolean>
   implements Function1<Object, Boolean> {
   public static final BikeRawDataMapperParticipant$getMapOfDataPointsForComponent$$inlined$filterIsInstance$1 INSTANCE = new BikeRawDataMapperParticipant$getMapOfDataPointsForComponent$$inlined$filterIsInstance$1();

   public BikeRawDataMapperParticipant$getMapOfDataPointsForComponent$$inlined$filterIsInstance$1() {
      super(1);
   }

   @NotNull
   public final Boolean invoke(@Nullable Object it) {
      return it instanceof BikeDataPoint;
   }
}
