package com.bosch.ebike.diagnostic.bdp.domain.service.assistmode;

import com.bosch.ebike.bes3.messagebus.StartAssistModePositionEnumType.StartAssistModePositionEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdUpdateReleaseSetBes3;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfoBes3;
import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.bosch.ebike.diagnostic.data.softwareupdate.UpdatePlan;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.TransferDetails;
import java.net.URI;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0003\u0007\b\tB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\n",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "()V",
         "address",
         "Ljava/net/URI;",
         "getAddress",
         "()Ljava/net/URI;",
         "AssistModeTransferDetails",
         "DataPoints",
         "Methods",
         "bdp-domain"
   }
)
public final class AssistModeAddress extends AddressBook {
   @NotNull
   public static final AssistModeAddress INSTANCE = new AssistModeAddress();
   @NotNull
   private static final URI address = uri$init("/AssistMode/");

   private AssistModeAddress() {
   }

   @NotNull
   @Override
   public URI getAddress() {
      return address;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\nH\u00c6\u0003JC\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\nH\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006 ",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$AssistModeTransferDetails;",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/TransferDetails;",
            "toInstall",
            "",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistMode;",
            "toRemove",
            "involvedComponents",
            "",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component;",
            "updatePlan",
            "Lcom/bosch/ebike/diagnostic/data/softwareupdate/UpdatePlan;",
            "(Ljava/util/Collection;Ljava/util/Collection;Ljava/util/List;Lcom/bosch/ebike/diagnostic/data/softwareupdate/UpdatePlan;)V",
            "getInvolvedComponents",
            "()Ljava/util/List;",
            "getToInstall",
            "()Ljava/util/Collection;",
            "getToRemove",
            "getUpdatePlan",
            "()Lcom/bosch/ebike/diagnostic/data/softwareupdate/UpdatePlan;",
            "component1",
            "component2",
            "component3",
            "component4",
            "copy",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "",
            "toString",
            "",
            "bdp-domain"
      }
   )
   public static final class AssistModeTransferDetails implements TransferDetails {
      @NotNull
      private final Collection<AssistMode> toInstall;
      @NotNull
      private final Collection<AssistMode> toRemove;
      @NotNull
      private final List<Bes3Component> involvedComponents;
      @NotNull
      private final UpdatePlan updatePlan;

      public AssistModeTransferDetails(
         @NotNull Collection<AssistMode> toInstall,
         @NotNull Collection<AssistMode> toRemove,
         @NotNull List<Bes3Component> involvedComponents,
         @NotNull UpdatePlan updatePlan
      ) {
         super();
         Intrinsics.checkNotNullParameter(toInstall, "toInstall");
         Intrinsics.checkNotNullParameter(toRemove, "toRemove");
         Intrinsics.checkNotNullParameter(involvedComponents, "involvedComponents");
         Intrinsics.checkNotNullParameter(updatePlan, "updatePlan");
         this.toInstall = toInstall;
         this.toRemove = toRemove;
         this.involvedComponents = involvedComponents;
         this.updatePlan = updatePlan;
      }

      @NotNull
      public final Collection<AssistMode> getToInstall() {
         return this.toInstall;
      }

      @NotNull
      public final Collection<AssistMode> getToRemove() {
         return this.toRemove;
      }

      @NotNull
      public final List<Bes3Component> getInvolvedComponents() {
         return this.involvedComponents;
      }

      @NotNull
      public final UpdatePlan getUpdatePlan() {
         return this.updatePlan;
      }

      @NotNull
      public final Collection<AssistMode> component1() {
         return this.toInstall;
      }

      @NotNull
      public final Collection<AssistMode> component2() {
         return this.toRemove;
      }

      @NotNull
      public final List<Bes3Component> component3() {
         return this.involvedComponents;
      }

      @NotNull
      public final UpdatePlan component4() {
         return this.updatePlan;
      }

      @NotNull
      public final AssistModeAddress.AssistModeTransferDetails copy(
         @NotNull Collection<AssistMode> toInstall,
         @NotNull Collection<AssistMode> toRemove,
         @NotNull List<Bes3Component> involvedComponents,
         @NotNull UpdatePlan updatePlan
      ) {
         Intrinsics.checkNotNullParameter(toInstall, "toInstall");
         Intrinsics.checkNotNullParameter(toRemove, "toRemove");
         Intrinsics.checkNotNullParameter(involvedComponents, "involvedComponents");
         Intrinsics.checkNotNullParameter(updatePlan, "updatePlan");
         return new AssistModeAddress.AssistModeTransferDetails(toInstall, toRemove, involvedComponents, updatePlan);
      }

      public static AssistModeAddress.AssistModeTransferDetails copy$default(
         AssistModeAddress.AssistModeTransferDetails this$0, Collection toInstall, Collection toRemove, List involvedComponents, UpdatePlan updatePlan, int mask, Object marker
      ) {
         if ((mask & 1) != 0) {
            toInstall = this$0.toInstall;
         }

         if ((mask & 2) != 0) {
            toRemove = this$0.toRemove;
         }

         if ((mask & 4) != 0) {
            involvedComponents = this$0.involvedComponents;
         }

         if ((mask & 8) != 0) {
            updatePlan = this$0.updatePlan;
         }

         return this$0.copy(toInstall, toRemove, involvedComponents, updatePlan);
      }

      @NotNull
      @Override
      public String toString() {
         return "AssistModeTransferDetails(toInstall="
            + this.toInstall
            + ", toRemove="
            + this.toRemove
            + ", involvedComponents="
            + this.involvedComponents
            + ", updatePlan="
            + this.updatePlan
            + ")";
      }

      @Override
      public int hashCode() {
         int result = this.toInstall.hashCode();
         result = result * 31 + this.toRemove.hashCode();
         result = result * 31 + this.involvedComponents.hashCode();
         return result * 31 + this.updatePlan.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof AssistModeAddress.AssistModeTransferDetails otherTransferDetails)) {
            return false;
         } else if (!Intrinsics.areEqual(this.toInstall, otherTransferDetails.toInstall)) {
            return false;
         } else if (!Intrinsics.areEqual(this.toRemove, otherTransferDetails.toRemove)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.involvedComponents, otherTransferDetails.involvedComponents) ? false : Intrinsics.areEqual(this.updatePlan, otherTransferDetails.updatePlan);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\t\b\t\n\u000b\f\r\u000e\u000f\u0010B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\t\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u00a8\u0006\u001a",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$DataPoints;",
            "T",
            "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "AddingAssistModesLocked",
            "BikeActiveAssistModes",
            "BikeAvailableAssistModes",
            "CustomizedAssistModes",
            "FilteredAvailableReleaseSets",
            "ObcCheckError",
            "RemovableAssistModes",
            "SelectedReleaseSet",
            "StartAssistModeConfiguration",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$DataPoints$AddingAssistModesLocked;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$DataPoints$BikeActiveAssistModes;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$DataPoints$BikeAvailableAssistModes;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$DataPoints$CustomizedAssistModes;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$DataPoints$FilteredAvailableReleaseSets;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$DataPoints$ObcCheckError;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$DataPoints$RemovableAssistModes;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$DataPoints$SelectedReleaseSet;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$DataPoints$StartAssistModeConfiguration;",
            "bdp-domain"
      }
   )
   public abstract static sealed class DataPoints<T>
      extends DataPoint<T>
      permits AssistModeAddress.DataPoints.AddingAssistModesLocked,
      AssistModeAddress.DataPoints.BikeActiveAssistModes,
      AssistModeAddress.DataPoints.BikeAvailableAssistModes,
      AssistModeAddress.DataPoints.CustomizedAssistModes,
      AssistModeAddress.DataPoints.FilteredAvailableReleaseSets,
      AssistModeAddress.DataPoints.ObcCheckError,
      AssistModeAddress.DataPoints.RemovableAssistModes,
      AssistModeAddress.DataPoints.SelectedReleaseSet,
      AssistModeAddress.DataPoints.StartAssistModeConfiguration {
      @NotNull
      private final URI baseAddress = AssistModeAddress.INSTANCE.getAddress();

      private DataPoints() {
      }

      @NotNull
      @Override
      public URI getBaseAddress() {
         return this.baseAddress;
      }

      public DataPoints(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$DataPoints$AddingAssistModesLocked;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$DataPoints;",
               "",
               "()V",
               "bdp-domain"
         }
      )
      public static final class AddingAssistModesLocked extends AssistModeAddress.DataPoints<Boolean> {
         @NotNull
         public static final AssistModeAddress.DataPoints.AddingAssistModesLocked INSTANCE = new AssistModeAddress.DataPoints.AddingAssistModesLocked();

         private AddingAssistModesLocked() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001f\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$DataPoints$BikeActiveAssistModes;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$DataPoints;",
               "",
               "",
               "()V",
               "bdp-domain"
         }
      )
      public static final class BikeActiveAssistModes extends AssistModeAddress.DataPoints<Collection<String>> {
         @NotNull
         public static final AssistModeAddress.DataPoints.BikeActiveAssistModes INSTANCE = new AssistModeAddress.DataPoints.BikeActiveAssistModes();

         private BikeActiveAssistModes() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001f\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$DataPoints$BikeAvailableAssistModes;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$DataPoints;",
               "",
               "",
               "()V",
               "bdp-domain"
         }
      )
      public static final class BikeAvailableAssistModes extends AssistModeAddress.DataPoints<Collection<String>> {
         @NotNull
         public static final AssistModeAddress.DataPoints.BikeAvailableAssistModes INSTANCE = new AssistModeAddress.DataPoints.BikeAvailableAssistModes();

         private BikeAvailableAssistModes() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001f\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$DataPoints$CustomizedAssistModes;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$DataPoints;",
               "",
               "",
               "()V",
               "bdp-domain"
         }
      )
      public static final class CustomizedAssistModes extends AssistModeAddress.DataPoints<Collection<String>> {
         @NotNull
         public static final AssistModeAddress.DataPoints.CustomizedAssistModes INSTANCE = new AssistModeAddress.DataPoints.CustomizedAssistModes();

         private CustomizedAssistModes() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$DataPoints$FilteredAvailableReleaseSets;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$DataPoints;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdUpdateReleaseSetBes3;",
               "()V",
               "bdp-domain"
         }
      )
      public static final class FilteredAvailableReleaseSets extends AssistModeAddress.DataPoints<List<IbdUpdateReleaseSetBes3>> {
         @NotNull
         public static final AssistModeAddress.DataPoints.FilteredAvailableReleaseSets INSTANCE = new AssistModeAddress.DataPoints.FilteredAvailableReleaseSets();

         private FilteredAvailableReleaseSets() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$DataPoints$ObcCheckError;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$DataPoints;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "()V",
               "bdp-domain"
         }
      )
      public static final class ObcCheckError extends AssistModeAddress.DataPoints<ErrorResult> {
         @NotNull
         public static final AssistModeAddress.DataPoints.ObcCheckError INSTANCE = new AssistModeAddress.DataPoints.ObcCheckError();

         private ObcCheckError() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001f\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$DataPoints$RemovableAssistModes;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$DataPoints;",
               "",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistMode;",
               "()V",
               "bdp-domain"
         }
      )
      public static final class RemovableAssistModes extends AssistModeAddress.DataPoints<Collection<AssistMode>> {
         @NotNull
         public static final AssistModeAddress.DataPoints.RemovableAssistModes INSTANCE = new AssistModeAddress.DataPoints.RemovableAssistModes();

         private RemovableAssistModes() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$DataPoints$SelectedReleaseSet;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$DataPoints;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdUpdateReleaseSetBes3;",
               "()V",
               "bdp-domain"
         }
      )
      public static final class SelectedReleaseSet extends AssistModeAddress.DataPoints<IbdUpdateReleaseSetBes3> {
         @NotNull
         public static final AssistModeAddress.DataPoints.SelectedReleaseSet INSTANCE = new AssistModeAddress.DataPoints.SelectedReleaseSet();

         private SelectedReleaseSet() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$DataPoints$StartAssistModeConfiguration;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$DataPoints;",
               "Lcom/bosch/ebike/bes3/messagebus/StartAssistModePositionEnumType$StartAssistModePositionEnum;",
               "()V",
               "bdp-domain"
         }
      )
      public static final class StartAssistModeConfiguration extends AssistModeAddress.DataPoints<StartAssistModePositionEnum> {
         @NotNull
         public static final AssistModeAddress.DataPoints.StartAssistModeConfiguration INSTANCE = new AssistModeAddress.DataPoints.StartAssistModeConfiguration();

         private StartAssistModeConfiguration() {
            super(null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003:\u0005\t\n\u000b\f\rB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0005\u000e\u000f\u0010\u0011\u0012\u00a8\u0006\u0013",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$Methods;",
            "A",
            "R",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "GetInstallableAssistModes",
            "GetRemovableAssistModes",
            "IsTransferToBikePossible",
            "SelectReleaseSet",
            "TransferToBike",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$Methods$GetInstallableAssistModes;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$Methods$GetRemovableAssistModes;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$Methods$IsTransferToBikePossible;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$Methods$SelectReleaseSet;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$Methods$TransferToBike;",
            "bdp-domain"
      }
   )
   public abstract static sealed class Methods<A, R>
      extends Method<A, R>
      permits AssistModeAddress.Methods.GetInstallableAssistModes,
      AssistModeAddress.Methods.GetRemovableAssistModes,
      AssistModeAddress.Methods.IsTransferToBikePossible,
      AssistModeAddress.Methods.SelectReleaseSet,
      AssistModeAddress.Methods.TransferToBike {
      @NotNull
      private final URI baseAddress = AssistModeAddress.INSTANCE.getAddress();

      private Methods() {
      }

      @NotNull
      @Override
      public URI getBaseAddress() {
         return this.baseAddress;
      }

      public Methods(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0005\u00a8\u0006\u0006",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$Methods$GetInstallableAssistModes;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$Methods;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfoBes3;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistMode;",
               "()V",
               "bdp-domain"
         }
      )
      public static final class GetInstallableAssistModes extends AssistModeAddress.Methods<Collection<IbdVersionInfoBes3>, Collection<AssistMode>> {
         @NotNull
         public static final AssistModeAddress.Methods.GetInstallableAssistModes INSTANCE = new AssistModeAddress.Methods.GetInstallableAssistModes();

         private GetInstallableAssistModes() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0005\u00a8\u0006\u0006",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$Methods$GetRemovableAssistModes;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$Methods;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfoBes3;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistMode;",
               "()V",
               "bdp-domain"
         }
      )
      public static final class GetRemovableAssistModes extends AssistModeAddress.Methods<Collection<IbdVersionInfoBes3>, Collection<AssistMode>> {
         @NotNull
         public static final AssistModeAddress.Methods.GetRemovableAssistModes INSTANCE = new AssistModeAddress.Methods.GetRemovableAssistModes();

         private GetRemovableAssistModes() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002 \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0002\u0012\u0004\u0012\u00020\u00060\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$Methods$IsTransferToBikePossible;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$Methods;",
               "Lkotlin/Pair;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdUpdateReleaseSetBes3;",
               "",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistMode;",
               "",
               "()V",
               "bdp-domain"
         }
      )
      public static final class IsTransferToBikePossible
         extends AssistModeAddress.Methods<Pair<? extends IbdUpdateReleaseSetBes3, ? extends Collection<AssistMode>>, Boolean> {
         @NotNull
         public static final AssistModeAddress.Methods.IsTransferToBikePossible INSTANCE = new AssistModeAddress.Methods.IsTransferToBikePossible();

         private IsTransferToBikePossible() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$Methods$SelectReleaseSet;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$Methods;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdUpdateReleaseSetBes3;",
               "",
               "()V",
               "bdp-domain"
         }
      )
      public static final class SelectReleaseSet extends AssistModeAddress.Methods<IbdUpdateReleaseSetBes3, Unit> {
         @NotNull
         public static final AssistModeAddress.Methods.SelectReleaseSet INSTANCE = new AssistModeAddress.Methods.SelectReleaseSet();

         private SelectReleaseSet() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002 \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0002\u0012\u0004\u0012\u00020\u00060\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$Methods$TransferToBike;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$Methods;",
               "Lkotlin/Pair;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdUpdateReleaseSetBes3;",
               "",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistMode;",
               "Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;",
               "()V",
               "bdp-domain"
         }
      )
      public static final class TransferToBike
         extends AssistModeAddress.Methods<Pair<? extends IbdUpdateReleaseSetBes3, ? extends Collection<AssistMode>>, SubscribableProgress> {
         @NotNull
         public static final AssistModeAddress.Methods.TransferToBike INSTANCE = new AssistModeAddress.Methods.TransferToBike();

         private TransferToBike() {
            super(null);
         }
      }
   }

   // Kotlin kennt keine geprüften Ausnahmen: new URI(...) wirft URISyntaxException unverändert weiter (sneakyThrow)
   private static java.net.URI uri$init(String uri) {
      try {
         return new java.net.URI(uri);
      } catch (java.net.URISyntaxException e) {
         throw uri$sneakyThrow(e);
      }
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E uri$sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }
}
