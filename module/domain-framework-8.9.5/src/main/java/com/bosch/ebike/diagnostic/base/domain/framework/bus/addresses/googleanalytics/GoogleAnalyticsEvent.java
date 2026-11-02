package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.googleanalytics;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/googleanalytics/GoogleAnalyticsEvent;",
         "",
         "nodeId",
         "",
         "path",
         "(Ljava/lang/String;Ljava/lang/String;)V",
         "getNodeId",
         "()Ljava/lang/String;",
         "getPath",
         "component1",
         "component2",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "domain-framework"
   }
)
public final class GoogleAnalyticsEvent {
   @NotNull
   private final String nodeId;
   @NotNull
   private final String path;

   public GoogleAnalyticsEvent(@NotNull String nodeId, @NotNull String path) {
      super();
      Intrinsics.checkNotNullParameter(nodeId, "nodeId");
      Intrinsics.checkNotNullParameter(path, "path");
      this.nodeId = nodeId;
      this.path = path;
   }

   @NotNull
   public final String getNodeId() {
      return this.nodeId;
   }

   @NotNull
   public final String getPath() {
      return this.path;
   }

   @NotNull
   public final String component1() {
      return this.nodeId;
   }

   @NotNull
   public final String component2() {
      return this.path;
   }

   @NotNull
   public final GoogleAnalyticsEvent copy(@NotNull String nodeId, @NotNull String path) {
      Intrinsics.checkNotNullParameter(nodeId, "nodeId");
      Intrinsics.checkNotNullParameter(path, "path");
      return new GoogleAnalyticsEvent(nodeId, path);
   }

   public static GoogleAnalyticsEvent copy$default(GoogleAnalyticsEvent original, String nodeId, String path, int mask, Object marker) {
      if ((mask & 1) != 0) {
         nodeId = original.nodeId;
      }

      if ((mask & 2) != 0) {
         path = original.path;
      }

      return original.copy(nodeId, path);
   }

   @NotNull
   @Override
   public String toString() {
      return "GoogleAnalyticsEvent(nodeId=" + this.nodeId + ", path=" + this.path + ")";
   }

   @Override
   public int hashCode() {
      int result = this.nodeId.hashCode();
      return result * 31 + this.path.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof GoogleAnalyticsEvent googleAnalyticsEvent)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.nodeId, googleAnalyticsEvent.nodeId) ? false : Intrinsics.areEqual(this.path, googleAnalyticsEvent.path);
      }
   }
}
