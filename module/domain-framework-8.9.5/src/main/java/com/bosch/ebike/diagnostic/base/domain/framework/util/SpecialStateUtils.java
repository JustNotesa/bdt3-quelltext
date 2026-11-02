package com.bosch.ebike.diagnostic.base.domain.framework.util;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Diagnosable;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentRuntimeState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentStateWrapper;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import java.util.Collection;
import java.util.EnumSet;
import java.util.LinkedHashSet;
import java.util.Optional;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0007\u00a8\u0006\f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/util/SpecialStateUtils;",
         "",
         "()V",
         "getWorstComponentState",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentStateWrapper;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "addressBook",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Diagnosable;",
         "componentRuntimeStates",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState;",
         "domain-framework"
   }
)
public final class SpecialStateUtils {
   @NotNull
   public static final SpecialStateUtils INSTANCE = new SpecialStateUtils();

   private SpecialStateUtils() {
   }

   @JvmStatic
   @Nullable
   public static final ComponentStateWrapper getWorstComponentState(@NotNull Bus bus, @NotNull Diagnosable addressBook) {
      Intrinsics.checkNotNullParameter(bus, "bus");
      Intrinsics.checkNotNullParameter(addressBook, "addressBook");
      Set readRuntimeStates = bus.read(addressBook.getDataPoints().getRuntimeStates());
      if (readRuntimeStates == null) {
         readRuntimeStates = new LinkedHashSet();
      }

      Set componentRuntimeStates = readRuntimeStates;
      return getWorstComponentState(componentRuntimeStates);
   }

   @JvmStatic
   @Nullable
   public static final ComponentStateWrapper getWorstComponentState(@NotNull Collection<? extends ComponentRuntimeState> componentRuntimeStates) {
      Intrinsics.checkNotNullParameter(componentRuntimeStates, "componentRuntimeStates");
      return Optional.ofNullable((Collection<ComponentRuntimeState>)componentRuntimeStates)
         .orElse(EnumSet.noneOf(ComponentRuntimeState.class))
         .stream()
         .filter(SpecialStateUtils::getWorstComponentState$lambda$0)
         .min(ComponentRuntimeState.getPriorityComparator())
         .map(SpecialStateUtils::getWorstComponentState$lambda$1)
         .orElse(null);
   }

   private static final boolean getWorstComponentState$lambda$0(ComponentRuntimeState state) {
      Intrinsics.checkNotNullParameter(state, "state");
      return state != ComponentRuntimeState.NONE;
   }

   private static final ComponentStateWrapper getWorstComponentState$lambda$1(ComponentRuntimeState componentRuntimeState) {
      return new ComponentStateWrapper(componentRuntimeState);
   }
}
