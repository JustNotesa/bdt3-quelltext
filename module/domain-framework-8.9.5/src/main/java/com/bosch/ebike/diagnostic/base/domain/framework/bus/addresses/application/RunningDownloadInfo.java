package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application;

import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/RunningDownloadInfo;",
         "",
         "subscribableProgress",
         "Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;",
         "info",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$LatestBdpVersionInfo;",
         "(Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$LatestBdpVersionInfo;)V",
         "getInfo",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$LatestBdpVersionInfo;",
         "getSubscribableProgress",
         "()Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;",
         "component1",
         "component2",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "domain-framework"
   }
)
public final class RunningDownloadInfo {
   @NotNull
   private final SubscribableProgress subscribableProgress;
   @NotNull
   private final BdpVersion.LatestBdpVersionInfo info;

   public RunningDownloadInfo(@NotNull SubscribableProgress subscribableProgress, @NotNull BdpVersion.LatestBdpVersionInfo info) {
      super();
      Intrinsics.checkNotNullParameter(subscribableProgress, "subscribableProgress");
      Intrinsics.checkNotNullParameter(info, "info");
      this.subscribableProgress = subscribableProgress;
      this.info = info;
   }

   @NotNull
   public final SubscribableProgress getSubscribableProgress() {
      return this.subscribableProgress;
   }

   @NotNull
   public final BdpVersion.LatestBdpVersionInfo getInfo() {
      return this.info;
   }

   @NotNull
   public final SubscribableProgress component1() {
      return this.subscribableProgress;
   }

   @NotNull
   public final BdpVersion.LatestBdpVersionInfo component2() {
      return this.info;
   }

   @NotNull
   public final RunningDownloadInfo copy(@NotNull SubscribableProgress subscribableProgress, @NotNull BdpVersion.LatestBdpVersionInfo info) {
      Intrinsics.checkNotNullParameter(subscribableProgress, "subscribableProgress");
      Intrinsics.checkNotNullParameter(info, "info");
      return new RunningDownloadInfo(subscribableProgress, info);
   }

   public static RunningDownloadInfo copy$default(
      RunningDownloadInfo var0, SubscribableProgress var1, BdpVersion.LatestBdpVersionInfo var2, int var3, Object var4
   ) {
      if ((var3 & 1) != 0) {
         var1 = var0.subscribableProgress;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.info;
      }

      return var0.copy(var1, var2);
   }

   @NotNull
   @Override
   public String toString() {
      return "RunningDownloadInfo(subscribableProgress=" + this.subscribableProgress + ", info=" + this.info + ")";
   }

   @Override
   public int hashCode() {
      int result = this.subscribableProgress.hashCode();
      return result * 31 + this.info.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof RunningDownloadInfo var2)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.subscribableProgress, var2.subscribableProgress) ? false : Intrinsics.areEqual(this.info, var2.info);
      }
   }
}
