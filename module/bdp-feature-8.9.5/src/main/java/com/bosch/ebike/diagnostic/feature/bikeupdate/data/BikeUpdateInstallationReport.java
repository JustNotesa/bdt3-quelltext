package com.bosch.ebike.diagnostic.feature.bikeupdate.data;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Bes3IbdUpdateInstallationResultStatus;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2BikeComponent;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2IbdUpdateInstallationResultStatus;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateReleaseSetInfo;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateReleaseSetInfoBes2;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateReleaseSetInfoBes3;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u00042\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0002\u0005\u0006\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateInstallationReport;",
         "",
         "Bes2BikeUpdateInstallationReport",
         "Bes3BikeUpdateInstallationReport",
         "Companion",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateInstallationReport$Bes2BikeUpdateInstallationReport;",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateInstallationReport$Bes3BikeUpdateInstallationReport;",
         "bdp-feature"
   }
)
public sealed interface BikeUpdateInstallationReport
   permits BikeUpdateInstallationReport.Bes2BikeUpdateInstallationReport,
   BikeUpdateInstallationReport.Bes3BikeUpdateInstallationReport {
   @NotNull
   BikeUpdateInstallationReport.Companion Companion = BikeUpdateInstallationReport.Companion.$$INSTANCE;

   @JvmStatic
   @NotNull
   static BikeUpdateInstallationReport failure(@NotNull IbdUpdateReleaseSetInfo updateSet) {
      return Companion.failure(updateSet);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0002\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\fH\u00c6\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\fH\u00c6\u0003JS\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u00c6\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$H\u00d6\u0003J\t\u0010%\u001a\u00020&H\u00d6\u0001J\t\u0010'\u001a\u00020\fH\u00d6\u0001R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\r\u001a\u0004\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019\u00a8\u0006(",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateInstallationReport$Bes2BikeUpdateInstallationReport;",
            "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateInstallationReport;",
            "updateSet",
            "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfoBes2;",
            "status",
            "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2IbdUpdateInstallationResultStatus;",
            "processStatus",
            "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateProgress;",
            "bikeAfterInstallation",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2BikeComponent;",
            "installedApplication",
            "",
            "msg",
            "(Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfoBes2;Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2IbdUpdateInstallationResultStatus;Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateProgress;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V",
            "getBikeAfterInstallation",
            "()Ljava/util/List;",
            "getInstalledApplication",
            "()Ljava/lang/String;",
            "getMsg",
            "getProcessStatus",
            "()Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateProgress;",
            "getStatus",
            "()Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2IbdUpdateInstallationResultStatus;",
            "getUpdateSet",
            "()Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfoBes2;",
            "component1",
            "component2",
            "component3",
            "component4",
            "component5",
            "component6",
            "copy",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "",
            "toString",
            "bdp-feature"
      }
   )
   final class Bes2BikeUpdateInstallationReport implements BikeUpdateInstallationReport {
      @NotNull
      private final IbdUpdateReleaseSetInfoBes2 updateSet;
      @NotNull
      private final Bes2IbdUpdateInstallationResultStatus status;
      @Nullable
      private final BikeUpdateProgress processStatus;
      @Nullable
      private final List<Bes2BikeComponent> bikeAfterInstallation;
      @Nullable
      private final String installedApplication;
      @Nullable
      private final String msg;

      public Bes2BikeUpdateInstallationReport(
         @NotNull IbdUpdateReleaseSetInfoBes2 updateSet,
         @NotNull Bes2IbdUpdateInstallationResultStatus status,
         @Nullable BikeUpdateProgress processStatus,
         @Nullable List<? extends Bes2BikeComponent> bikeAfterInstallation,
         @Nullable String installedApplication,
         @Nullable String msg
      ) {
         super();
         Intrinsics.checkNotNullParameter(updateSet, "updateSet");
         Intrinsics.checkNotNullParameter(status, "status");
         this.updateSet = updateSet;
         this.status = status;
         this.processStatus = processStatus;
         this.bikeAfterInstallation = (List)bikeAfterInstallation;
         this.installedApplication = installedApplication;
         this.msg = msg;
      }

      @NotNull
      public final IbdUpdateReleaseSetInfoBes2 getUpdateSet() {
         return this.updateSet;
      }

      @NotNull
      public final Bes2IbdUpdateInstallationResultStatus getStatus() {
         return this.status;
      }

      @Nullable
      public final BikeUpdateProgress getProcessStatus() {
         return this.processStatus;
      }

      @Nullable
      public final List<Bes2BikeComponent> getBikeAfterInstallation() {
         return this.bikeAfterInstallation;
      }

      @Nullable
      public final String getInstalledApplication() {
         return this.installedApplication;
      }

      @Nullable
      public final String getMsg() {
         return this.msg;
      }

      @NotNull
      public final IbdUpdateReleaseSetInfoBes2 component1() {
         return this.updateSet;
      }

      @NotNull
      public final Bes2IbdUpdateInstallationResultStatus component2() {
         return this.status;
      }

      @Nullable
      public final BikeUpdateProgress component3() {
         return this.processStatus;
      }

      @Nullable
      public final List<Bes2BikeComponent> component4() {
         return this.bikeAfterInstallation;
      }

      @Nullable
      public final String component5() {
         return this.installedApplication;
      }

      @Nullable
      public final String component6() {
         return this.msg;
      }

      @NotNull
      public final BikeUpdateInstallationReport.Bes2BikeUpdateInstallationReport copy(
         @NotNull IbdUpdateReleaseSetInfoBes2 updateSet,
         @NotNull Bes2IbdUpdateInstallationResultStatus status,
         @Nullable BikeUpdateProgress processStatus,
         @Nullable List<? extends Bes2BikeComponent> bikeAfterInstallation,
         @Nullable String installedApplication,
         @Nullable String msg
      ) {
         Intrinsics.checkNotNullParameter(updateSet, "updateSet");
         Intrinsics.checkNotNullParameter(status, "status");
         return new BikeUpdateInstallationReport.Bes2BikeUpdateInstallationReport(
            updateSet, status, processStatus, bikeAfterInstallation, installedApplication, msg
         );
      }

      public static BikeUpdateInstallationReport.Bes2BikeUpdateInstallationReport copy$default(
         BikeUpdateInstallationReport.Bes2BikeUpdateInstallationReport instance,
         IbdUpdateReleaseSetInfoBes2 updateSet,
         Bes2IbdUpdateInstallationResultStatus status,
         BikeUpdateProgress processStatus,
         List bikeAfterInstallation,
         String installedApplication,
         String msg,
         int mask,
         Object marker
      ) {
         if ((mask & 1) != 0) {
            updateSet = instance.updateSet;
         }

         if ((mask & 2) != 0) {
            status = instance.status;
         }

         if ((mask & 4) != 0) {
            processStatus = instance.processStatus;
         }

         if ((mask & 8) != 0) {
            bikeAfterInstallation = instance.bikeAfterInstallation;
         }

         if ((mask & 16) != 0) {
            installedApplication = instance.installedApplication;
         }

         if ((mask & 32) != 0) {
            msg = instance.msg;
         }

         return instance.copy(updateSet, status, processStatus, bikeAfterInstallation, installedApplication, msg);
      }

      @NotNull
      @Override
      public String toString() {
         return "Bes2BikeUpdateInstallationReport(updateSet="
            + this.updateSet
            + ", status="
            + this.status
            + ", processStatus="
            + this.processStatus
            + ", bikeAfterInstallation="
            + this.bikeAfterInstallation
            + ", installedApplication="
            + this.installedApplication
            + ", msg="
            + this.msg
            + ")";
      }

      @Override
      public int hashCode() {
         int result = this.updateSet.hashCode();
         result = result * 31 + this.status.hashCode();
         result = result * 31 + (this.processStatus == null ? 0 : this.processStatus.hashCode());
         result = result * 31 + (this.bikeAfterInstallation == null ? 0 : this.bikeAfterInstallation.hashCode());
         result = result * 31 + (this.installedApplication == null ? 0 : this.installedApplication.hashCode());
         return result * 31 + (this.msg == null ? 0 : this.msg.hashCode());
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof BikeUpdateInstallationReport.Bes2BikeUpdateInstallationReport otherReport)) {
            return false;
         } else if (!Intrinsics.areEqual(this.updateSet, otherReport.updateSet)) {
            return false;
         } else if (this.status != otherReport.status) {
            return false;
         } else if (!Intrinsics.areEqual(this.processStatus, otherReport.processStatus)) {
            return false;
         } else if (!Intrinsics.areEqual(this.bikeAfterInstallation, otherReport.bikeAfterInstallation)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.installedApplication, otherReport.installedApplication) ? false : Intrinsics.areEqual(this.msg, otherReport.msg);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J+\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u0007H\u00d6\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u001a",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateInstallationReport$Bes3BikeUpdateInstallationReport;",
            "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateInstallationReport;",
            "updateSet",
            "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfoBes3;",
            "status",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Bes3IbdUpdateInstallationResultStatus;",
            "msg",
            "",
            "(Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfoBes3;Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Bes3IbdUpdateInstallationResultStatus;Ljava/lang/String;)V",
            "getMsg",
            "()Ljava/lang/String;",
            "getStatus",
            "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Bes3IbdUpdateInstallationResultStatus;",
            "getUpdateSet",
            "()Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfoBes3;",
            "component1",
            "component2",
            "component3",
            "copy",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "",
            "toString",
            "bdp-feature"
      }
   )
   final class Bes3BikeUpdateInstallationReport implements BikeUpdateInstallationReport {
      @NotNull
      private final IbdUpdateReleaseSetInfoBes3 updateSet;
      @Nullable
      private final Bes3IbdUpdateInstallationResultStatus status;
      @Nullable
      private final String msg;

      public Bes3BikeUpdateInstallationReport(
         @NotNull IbdUpdateReleaseSetInfoBes3 updateSet, @Nullable Bes3IbdUpdateInstallationResultStatus status, @Nullable String msg
      ) {
         super();
         Intrinsics.checkNotNullParameter(updateSet, "updateSet");
         this.updateSet = updateSet;
         this.status = status;
         this.msg = msg;
      }

      @NotNull
      public final IbdUpdateReleaseSetInfoBes3 getUpdateSet() {
         return this.updateSet;
      }

      @Nullable
      public final Bes3IbdUpdateInstallationResultStatus getStatus() {
         return this.status;
      }

      @Nullable
      public final String getMsg() {
         return this.msg;
      }

      @NotNull
      public final IbdUpdateReleaseSetInfoBes3 component1() {
         return this.updateSet;
      }

      @Nullable
      public final Bes3IbdUpdateInstallationResultStatus component2() {
         return this.status;
      }

      @Nullable
      public final String component3() {
         return this.msg;
      }

      @NotNull
      public final BikeUpdateInstallationReport.Bes3BikeUpdateInstallationReport copy(
         @NotNull IbdUpdateReleaseSetInfoBes3 updateSet, @Nullable Bes3IbdUpdateInstallationResultStatus status, @Nullable String msg
      ) {
         Intrinsics.checkNotNullParameter(updateSet, "updateSet");
         return new BikeUpdateInstallationReport.Bes3BikeUpdateInstallationReport(updateSet, status, msg);
      }

      public static BikeUpdateInstallationReport.Bes3BikeUpdateInstallationReport copy$default(
         BikeUpdateInstallationReport.Bes3BikeUpdateInstallationReport instance,
         IbdUpdateReleaseSetInfoBes3 updateSet,
         Bes3IbdUpdateInstallationResultStatus status,
         String msg,
         int mask,
         Object marker
      ) {
         if ((mask & 1) != 0) {
            updateSet = instance.updateSet;
         }

         if ((mask & 2) != 0) {
            status = instance.status;
         }

         if ((mask & 4) != 0) {
            msg = instance.msg;
         }

         return instance.copy(updateSet, status, msg);
      }

      @NotNull
      @Override
      public String toString() {
         return "Bes3BikeUpdateInstallationReport(updateSet=" + this.updateSet + ", status=" + this.status + ", msg=" + this.msg + ")";
      }

      @Override
      public int hashCode() {
         int result = this.updateSet.hashCode();
         result = result * 31 + (this.status == null ? 0 : this.status.hashCode());
         return result * 31 + (this.msg == null ? 0 : this.msg.hashCode());
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof BikeUpdateInstallationReport.Bes3BikeUpdateInstallationReport otherReport)) {
            return false;
         } else if (!Intrinsics.areEqual(this.updateSet, otherReport.updateSet)) {
            return false;
         } else {
            return this.status != otherReport.status ? false : Intrinsics.areEqual(this.msg, otherReport.msg);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateInstallationReport$Companion;",
            "",
            "()V",
            "failure",
            "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateInstallationReport;",
            "updateSet",
            "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfo;",
            "bdp-feature"
      }
   )
   final class Companion {
      static final BikeUpdateInstallationReport.Companion $$INSTANCE = new BikeUpdateInstallationReport.Companion();

      private Companion() {
      }

      @JvmStatic
      @NotNull
      public final BikeUpdateInstallationReport failure(@NotNull IbdUpdateReleaseSetInfo updateSet) {
         Intrinsics.checkNotNullParameter(updateSet, "updateSet");
         IbdUpdateReleaseSetInfo updateSetValue = updateSet;
         BikeUpdateInstallationReport report;
         if (updateSetValue instanceof IbdUpdateReleaseSetInfoBes2) {
            report = new BikeUpdateInstallationReport.Bes2BikeUpdateInstallationReport(
               (IbdUpdateReleaseSetInfoBes2)updateSet, Bes2IbdUpdateInstallationResultStatus.UNKNOWN, null, null, null, null
            );
         } else {
            if (!(updateSetValue instanceof IbdUpdateReleaseSetInfoBes3)) {
               throw new NoWhenBranchMatchedException();
            }

            report = new BikeUpdateInstallationReport.Bes3BikeUpdateInstallationReport(
               (IbdUpdateReleaseSetInfoBes3)updateSet, Bes3IbdUpdateInstallationResultStatus.UNKNOWN, null
            );
         }

         return report;
      }
   }
}
