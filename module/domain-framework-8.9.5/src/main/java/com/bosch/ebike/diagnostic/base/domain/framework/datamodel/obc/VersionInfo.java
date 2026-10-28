package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc;

import com.vdurmont.semver4j.Semver;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0016\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0011\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0000H\u0096\u0002J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\fH\u0096\u0002J\b\u0010\r\u001a\u00020\bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u000f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/VersionInfo;",
         "",
         "version",
         "Lcom/vdurmont/semver4j/Semver;",
         "(Lcom/vdurmont/semver4j/Semver;)V",
         "getVersion",
         "()Lcom/vdurmont/semver4j/Semver;",
         "compareTo",
         "",
         "other",
         "equals",
         "",
         "",
         "hashCode",
         "Companion",
         "domain-framework"
   }
)
public class VersionInfo implements Comparable<VersionInfo> {
   @NotNull
   public static final VersionInfo.Companion Companion = new VersionInfo.Companion(null);
   @NotNull
   private final Semver version;

   public VersionInfo(@NotNull Semver version) {
      super();
      Intrinsics.checkNotNullParameter(version, "version");
      this.version = version;
   }

   @NotNull
   public final Semver getVersion() {
      return this.version;
   }

   public int compareTo(@NotNull VersionInfo other) {
      Intrinsics.checkNotNullParameter(other, "other");
      return this.version.compareTo(other.version);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else {
         return !(other instanceof VersionInfo) ? false : Intrinsics.areEqual(this.version, ((VersionInfo)other).version);
      }
   }

   @Override
   public int hashCode() {
      return this.version.hashCode();
   }

   @JvmStatic
   public static final boolean isUpToDate(@Nullable VersionInfo v) {
      return Companion.isUpToDate(v);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/VersionInfo$Companion;",
            "",
            "()V",
            "isUpToDate",
            "",
            "v",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/VersionInfo;",
            "domain-framework"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @JvmStatic
      public final boolean isUpToDate(@Nullable VersionInfo v) {
         return v == null || v instanceof VersionInfoUpToDate;
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
