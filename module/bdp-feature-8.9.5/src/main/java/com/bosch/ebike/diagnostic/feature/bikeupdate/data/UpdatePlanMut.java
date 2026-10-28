package com.bosch.ebike.diagnostic.feature.bikeupdate.data;

import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.data.softwareupdate.BikeUpdateComponentInfo;
import com.bosch.ebike.diagnostic.data.softwareupdate.BikeUpdateComponentInfoBes2;
import com.bosch.ebike.diagnostic.data.softwareupdate.BikeUpdateComponentInfoBes3;
import com.bosch.ebike.diagnostic.data.softwareupdate.ComponentPlanState;
import com.bosch.ebike.diagnostic.data.softwareupdate.UpdatePlan;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateComponentId;
import com.vdurmont.semver4j.Semver;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\bR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R+\u0010\u000b\u001a\u001c\u0012\u0004\u0012\u00020\u0007\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\r0\f8F\u00a2\u0006\u0006\u001a\u0004\b\u0010\u0010\n\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/UpdatePlanMut;",
         "",
         "plan",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/UpdatePlan;",
         "(Lcom/bosch/ebike/diagnostic/data/softwareupdate/UpdatePlan;)V",
         "latestInfos",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateComponentId;",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/BikeUpdateComponentInfo;",
         "getLatestInfos$bdp_feature",
         "()Ljava/util/Map;",
         "state",
         "",
         "Lkotlin/Pair;",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/ComponentPlanState;",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE;",
         "getState",
         "update",
         "",
         "c",
         "info",
         "bdp-feature"
   }
)
public final class UpdatePlanMut {
   @NotNull
   private final UpdatePlan plan;
   @NotNull
   private final Map<IbdUpdateComponentId, BikeUpdateComponentInfo> latestInfos;

   public UpdatePlanMut(@NotNull UpdatePlan plan) {
      super();
      Intrinsics.checkNotNullParameter(plan, "plan");
      this.plan = plan;
      this.latestInfos = new LinkedHashMap<>();
   }

   @NotNull
   public final Map<IbdUpdateComponentId, BikeUpdateComponentInfo> getLatestInfos$bdp_feature() {
      return this.latestInfos;
   }

   @NotNull
   public final Map<IbdUpdateComponentId, Pair<ComponentPlanState, TYPE>> getState() {
      LinkedHashMap it = new LinkedHashMap<>(this.latestInfos);
      int $i$a$$let$UpdatePlanMut$state$1 = 0;
      Map $this$mapValues$iv = this.plan.overallState(it);
      int $i$f$mapValues = 0;
      Map $this$mapValuesTo$iv$iv = $this$mapValues$iv;
      Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity($this$mapValues$iv.size()));
      int $i$f$mapValuesTo = 0;
      Iterable $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv.entrySet();
      int $i$f$associateByTo = 0;

      for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
         Object var16;
         Map var17;
         ComponentPlanState state;
         Object var24;
         label17: {
            Entry it$iv$iv = (Entry)element$iv$iv$iv;
            Map var13 = destination$iv$iv;
            int $i$a$$associateByTo$MapsKt__MapsKt$mapValuesTo$1$iv$iv = 0;
            var24 = it$iv$iv.getKey();
            Entry var15 = (Entry)element$iv$iv$iv;
            var16 = var24;
            var17 = var13;
            int $i$a$$mapValues$UpdatePlanMut$state$1$1 = 0;
            IbdUpdateComponentId c = (IbdUpdateComponentId)var15.getKey();
            state = (ComponentPlanState)var15.getValue();
            var24 = (BikeUpdateComponentInfo)it.get(c);
            if (var24 != null) {
               TYPE_VARIANT var23 = ((BikeUpdateComponentInfo)var24).getTypeVariant();
               if (var23 != null) {
                  var24 = var23.getType();
                  break label17;
               }
            }

            var24 = null;
         }

         Pair var21 = TuplesKt.to(state, var24);
         var17.put(var16, var21);
      }

      return destination$iv$iv;
   }

   public final void update(@NotNull IbdUpdateComponentId c, @Nullable BikeUpdateComponentInfo info) {
      Intrinsics.checkNotNullParameter(c, "c");
      if (info != null) {
         this.latestInfos.compute(c, ($a0, $a1) -> update$lambda$2(info, (IbdUpdateComponentId)$a0, (BikeUpdateComponentInfo)$a1));
      }
   }

   private static final BikeUpdateComponentInfo update$lambda$2(BikeUpdateComponentInfo $info, IbdUpdateComponentId var1, BikeUpdateComponentInfo old) {
      Intrinsics.checkNotNullParameter(var1, "<anonymous parameter 0>");
      BikeUpdateComponentInfo var3 = old;
      BikeUpdateComponentInfo var10000;
      if (var3 == null) {
         var10000 = $info.getConnectedState().getConnected() ? $info : (BikeUpdateComponentInfo)null;
      } else if (var3 instanceof BikeUpdateComponentInfoBes2) {
         var10000 = $info;
      } else {
         if (!(var3 instanceof BikeUpdateComponentInfoBes3)) {
            throw new NoWhenBranchMatchedException();
         }

         BikeUpdateComponentInfo var4 = $info;
         if (var4 instanceof BikeUpdateComponentInfoBes2) {
            var10000 = $info;
         } else {
            if (!(var4 instanceof BikeUpdateComponentInfoBes3)) {
               throw new NoWhenBranchMatchedException();
            }


            EConnectedState var10002 = ((BikeUpdateComponentInfoBes3)$info).getConnectedState();
            TYPE_VARIANT var10003 = ((BikeUpdateComponentInfoBes3)$info).getTypeVariant();
            String var10004 = ((BikeUpdateComponentInfoBes3)$info).getProductCode();
            if (var10004 == null) {
               var10004 = ((BikeUpdateComponentInfoBes3)old).getProductCode();
            }

            Semver var10005 = ((BikeUpdateComponentInfoBes3)$info).getSoftwareVersion();
            if (var10005 == null) {
               var10005 = ((BikeUpdateComponentInfoBes3)old).getSoftwareVersion();
            }

            Semver var10006 = ((BikeUpdateComponentInfoBes3)$info).getHardwareSoftwareVersion();
            if (var10006 == null) {
               var10006 = ((BikeUpdateComponentInfoBes3)old).getHardwareSoftwareVersion();
            }

            var10000 = new BikeUpdateComponentInfoBes3(var10002, var10003, var10004, var10005, var10006);
            var10000 = var10000;
         }
      }

      return var10000;
   }
}
