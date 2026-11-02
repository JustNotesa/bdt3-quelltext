package com.bosch.ebike.diagnostic.service.bes3.bikeflash.api;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateComponentId;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\n\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\n\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashErrors;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "()V",
         "BikeFlashError",
         "ComponentDisconnected",
         "FilesystemCorrupted",
         "FilesystemError",
         "FlashInProgress",
         "LastDownloadFailed",
         "LowBbp1Charge",
         "LowBbp2Charge",
         "LowBrcCharge",
         "ResourceInvalid",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashErrors$BikeFlashError;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashErrors$ComponentDisconnected;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashErrors$FilesystemCorrupted;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashErrors$FilesystemError;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashErrors$FlashInProgress;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashErrors$LastDownloadFailed;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashErrors$LowBbp1Charge;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashErrors$LowBbp2Charge;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashErrors$LowBrcCharge;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashErrors$ResourceInvalid;",
         "eds-domain-bes3"
   }
)
public abstract sealed class BikeFlashErrors
   extends ErrorResult
   permits BikeFlashErrors.BikeFlashError,
   BikeFlashErrors.ComponentDisconnected,
   BikeFlashErrors.FilesystemCorrupted,
   BikeFlashErrors.FilesystemError,
   BikeFlashErrors.FlashInProgress,
   BikeFlashErrors.LastDownloadFailed,
   BikeFlashErrors.LowBbp1Charge,
   BikeFlashErrors.LowBbp2Charge,
   BikeFlashErrors.LowBrcCharge,
   BikeFlashErrors.ResourceInvalid {
   private BikeFlashErrors() {
   }

   public BikeFlashErrors(DefaultConstructorMarker $constructor_marker) {
      this();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashErrors$BikeFlashError;",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashErrors;",
            "msg",
            "",
            "(Ljava/lang/String;)V",
            "getMsg",
            "()Ljava/lang/String;",
            "component1",
            "copy",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "",
            "toString",
            "eds-domain-bes3"
      }
   )
   public static final class BikeFlashError extends BikeFlashErrors {
      @NotNull
      private final String msg;

      public BikeFlashError(@NotNull String msg) {
         super(null);
         Intrinsics.checkNotNullParameter(msg, "msg");
         this.msg = msg;
      }

      @NotNull
      public final String getMsg() {
         return this.msg;
      }

      @NotNull
      public final String component1() {
         return this.msg;
      }

      @NotNull
      public final BikeFlashErrors.BikeFlashError copy(@NotNull String msg) {
         Intrinsics.checkNotNullParameter(msg, "msg");
         return new BikeFlashErrors.BikeFlashError(msg);
      }

      public static BikeFlashErrors.BikeFlashError copy$default(BikeFlashErrors.BikeFlashError this$0, String msg, int mask, Object marker) {
         if ((mask & 1) != 0) {
            msg = this$0.msg;
         }

         return this$0.copy(msg);
      }

      @NotNull
      @Override
      public String toString() {
         return "BikeFlashError(msg=" + this.msg + ")";
      }

      @Override
      public int hashCode() {
         return this.msg.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof BikeFlashErrors.BikeFlashError otherBikeFlashError) ? false : Intrinsics.areEqual(this.msg, otherBikeFlashError.msg);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0003J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0012",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashErrors$ComponentDisconnected;",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashErrors;",
            "components",
            "",
            "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateComponentId;",
            "(Ljava/util/Set;)V",
            "getComponents",
            "()Ljava/util/Set;",
            "component1",
            "copy",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "",
            "toString",
            "",
            "eds-domain-bes3"
      }
   )
   public static final class ComponentDisconnected extends BikeFlashErrors {
      @NotNull
      private final Set<IbdUpdateComponentId> components;

      public ComponentDisconnected(@NotNull Set<? extends IbdUpdateComponentId> components) {
         super(null);
         Intrinsics.checkNotNullParameter(components, "components");
         this.components = (Set)components;
      }

      @NotNull
      public final Set<IbdUpdateComponentId> getComponents() {
         return this.components;
      }

      @NotNull
      public final Set<IbdUpdateComponentId> component1() {
         return this.components;
      }

      @NotNull
      public final BikeFlashErrors.ComponentDisconnected copy(@NotNull Set<? extends IbdUpdateComponentId> components) {
         Intrinsics.checkNotNullParameter(components, "components");
         return new BikeFlashErrors.ComponentDisconnected(components);
      }

      public static BikeFlashErrors.ComponentDisconnected copy$default(BikeFlashErrors.ComponentDisconnected this$0, Set components, int mask, Object marker) {
         if ((mask & 1) != 0) {
            components = this$0.components;
         }

         return this$0.copy(components);
      }

      @NotNull
      @Override
      public String toString() {
         return "ComponentDisconnected(components=" + this.components + ")";
      }

      @Override
      public int hashCode() {
         return this.components.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof BikeFlashErrors.ComponentDisconnected otherComponentDisconnected) ? false : Intrinsics.areEqual(this.components, otherComponentDisconnected.components);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashErrors$FilesystemCorrupted;",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashErrors;",
            "()V",
            "eds-domain-bes3"
      }
   )
   public static final class FilesystemCorrupted extends BikeFlashErrors {
      @NotNull
      public static final BikeFlashErrors.FilesystemCorrupted INSTANCE = new BikeFlashErrors.FilesystemCorrupted();

      private FilesystemCorrupted() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashErrors$FilesystemError;",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashErrors;",
            "()V",
            "eds-domain-bes3"
      }
   )
   public static final class FilesystemError extends BikeFlashErrors {
      @NotNull
      public static final BikeFlashErrors.FilesystemError INSTANCE = new BikeFlashErrors.FilesystemError();

      private FilesystemError() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashErrors$FlashInProgress;",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashErrors;",
            "()V",
            "eds-domain-bes3"
      }
   )
   public static final class FlashInProgress extends BikeFlashErrors {
      @NotNull
      public static final BikeFlashErrors.FlashInProgress INSTANCE = new BikeFlashErrors.FlashInProgress();

      private FlashInProgress() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashErrors$LastDownloadFailed;",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashErrors;",
            "()V",
            "eds-domain-bes3"
      }
   )
   public static final class LastDownloadFailed extends BikeFlashErrors {
      @NotNull
      public static final BikeFlashErrors.LastDownloadFailed INSTANCE = new BikeFlashErrors.LastDownloadFailed();

      private LastDownloadFailed() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashErrors$LowBbp1Charge;",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashErrors;",
            "()V",
            "eds-domain-bes3"
      }
   )
   public static final class LowBbp1Charge extends BikeFlashErrors {
      @NotNull
      public static final BikeFlashErrors.LowBbp1Charge INSTANCE = new BikeFlashErrors.LowBbp1Charge();

      private LowBbp1Charge() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashErrors$LowBbp2Charge;",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashErrors;",
            "()V",
            "eds-domain-bes3"
      }
   )
   public static final class LowBbp2Charge extends BikeFlashErrors {
      @NotNull
      public static final BikeFlashErrors.LowBbp2Charge INSTANCE = new BikeFlashErrors.LowBbp2Charge();

      private LowBbp2Charge() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashErrors$LowBrcCharge;",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashErrors;",
            "()V",
            "eds-domain-bes3"
      }
   )
   public static final class LowBrcCharge extends BikeFlashErrors {
      @NotNull
      public static final BikeFlashErrors.LowBrcCharge INSTANCE = new BikeFlashErrors.LowBrcCharge();

      private LowBrcCharge() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashErrors$ResourceInvalid;",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashErrors;",
            "()V",
            "eds-domain-bes3"
      }
   )
   public static final class ResourceInvalid extends BikeFlashErrors {
      @NotNull
      public static final BikeFlashErrors.ResourceInvalid INSTANCE = new BikeFlashErrors.ResourceInvalid();

      private ResourceInvalid() {
         super(null);
      }
   }
}
