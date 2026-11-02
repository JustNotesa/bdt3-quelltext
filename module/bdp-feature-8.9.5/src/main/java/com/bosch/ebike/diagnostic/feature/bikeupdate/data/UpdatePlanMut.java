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
      Map $this$mapValues$iv = this.plan.overallState(it);
      Map $this$mapValuesTo$iv$iv = $this$mapValues$iv;
      Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity($this$mapValues$iv.size()));
      Iterable $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv.entrySet();

      for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
         Object componentId;
         Map targetMap;
         ComponentPlanState state;
         Object typeValue;
         label17: {
            Entry it$iv$iv = (Entry)element$iv$iv$iv;
            Map destinationMap = destination$iv$iv;
            typeValue = it$iv$iv.getKey();
            Entry entry = (Entry)element$iv$iv$iv;
            componentId = typeValue;
            targetMap = destinationMap;
            IbdUpdateComponentId c = (IbdUpdateComponentId)entry.getKey();
            state = (ComponentPlanState)entry.getValue();
            typeValue = (BikeUpdateComponentInfo)it.get(c);
            if (typeValue != null) {
               TYPE_VARIANT typeVariant = ((BikeUpdateComponentInfo)typeValue).getTypeVariant();
               if (typeVariant != null) {
                  typeValue = typeVariant.getType();
                  break label17;
               }
            }

            typeValue = null;
         }

         Pair statePair = TuplesKt.to(state, typeValue);
         targetMap.put(componentId, statePair);
      }

      return destination$iv$iv;
   }

   public final void update(@NotNull IbdUpdateComponentId c, @Nullable BikeUpdateComponentInfo info) {
      Intrinsics.checkNotNullParameter(c, "c");
      if (info != null) {
         this.latestInfos.compute(c, ($a0, $a1) -> update$lambda$2(info, (IbdUpdateComponentId)$a0, (BikeUpdateComponentInfo)$a1));
      }
   }

   private static final BikeUpdateComponentInfo update$lambda$2(BikeUpdateComponentInfo $info, IbdUpdateComponentId componentId, BikeUpdateComponentInfo old) {
      Intrinsics.checkNotNullParameter(componentId, "<anonymous parameter 0>");
      BikeUpdateComponentInfo oldInfo = old;
      BikeUpdateComponentInfo result;
      if (oldInfo == null) {
         result = $info.getConnectedState().getConnected() ? $info : (BikeUpdateComponentInfo)null;
      } else if (oldInfo instanceof BikeUpdateComponentInfoBes2) {
         result = $info;
      } else {
         if (!(oldInfo instanceof BikeUpdateComponentInfoBes3)) {
            throw new NoWhenBranchMatchedException();
         }

         BikeUpdateComponentInfo currentInfo = $info;
         if (currentInfo instanceof BikeUpdateComponentInfoBes2) {
            result = $info;
         } else {
            if (!(currentInfo instanceof BikeUpdateComponentInfoBes3)) {
               throw new NoWhenBranchMatchedException();
            }


            EConnectedState connectedState = ((BikeUpdateComponentInfoBes3)$info).getConnectedState();
            TYPE_VARIANT typeVariant = ((BikeUpdateComponentInfoBes3)$info).getTypeVariant();
            String productCode = ((BikeUpdateComponentInfoBes3)$info).getProductCode();
            if (productCode == null) {
               productCode = ((BikeUpdateComponentInfoBes3)old).getProductCode();
            }

            Semver softwareVersion = ((BikeUpdateComponentInfoBes3)$info).getSoftwareVersion();
            if (softwareVersion == null) {
               softwareVersion = ((BikeUpdateComponentInfoBes3)old).getSoftwareVersion();
            }

            Semver hardwareSoftwareVersion = ((BikeUpdateComponentInfoBes3)$info).getHardwareSoftwareVersion();
            if (hardwareSoftwareVersion == null) {
               hardwareSoftwareVersion = ((BikeUpdateComponentInfoBes3)old).getHardwareSoftwareVersion();
            }

            result = new BikeUpdateComponentInfoBes3(connectedState, typeVariant, productCode, softwareVersion, hardwareSoftwareVersion);
            result = result;
         }
      }

      return result;
   }
}
