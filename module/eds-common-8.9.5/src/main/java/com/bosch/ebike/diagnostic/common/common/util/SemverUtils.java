package com.bosch.ebike.diagnostic.common.common.util;

import com.vdurmont.semver4j.Semver;
import com.vdurmont.semver4j.Semver.SemverType;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0017\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007\u00a2\u0006\u0002\u0010\nJ\u0014\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0007J\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007H\u0007J\u001a\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u0007H\u0007R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/common/common/util/SemverUtils;",
         "",
         "()V",
         "LOGGER",
         "Lorg/slf4j/Logger;",
         "kotlin.jvm.PlatformType",
         "parse",
         "Lcom/vdurmont/semver4j/Semver;",
         "version",
         "",
         "(Ljava/lang/Integer;)Lcom/vdurmont/semver4j/Semver;",
         "tryParseVersion",
         "versionStr",
         "",
         "fallback",
         "tryParseVersionSafe",
         "eds-common"
   }
)
public final class SemverUtils {
   @NotNull
   public static final SemverUtils INSTANCE = new SemverUtils();
   private static final Logger LOGGER = LoggerFactory.getLogger(SemverUtils.class);

   private SemverUtils() {
   }

   @JvmStatic
   @NotNull
   public static final Semver tryParseVersionSafe(@NotNull String versionStr, @NotNull Semver fallback) {
      Intrinsics.checkNotNullParameter(versionStr, "versionStr");
      Intrinsics.checkNotNullParameter(fallback, "fallback");
      Semver result = tryParseVersion(versionStr, fallback);
      Intrinsics.checkNotNull(result);
      return result;
   }

   public static Semver tryParseVersionSafe$default(String versionStr, Semver fallback, int mask, Object marker) {
      if ((mask & 2) != 0) {
         fallback = new Semver("0.0.0");
      }

      return tryParseVersionSafe(versionStr, fallback);
   }

   @JvmStatic
   @NotNull
   public static final Semver parse(@Nullable Integer version) {
      return tryParseVersionSafe$default(String.valueOf(version != null ? version : 0), null, 2, null);
   }

   @JvmStatic
   @Nullable
   public static final Semver tryParseVersion(@Nullable String versionStr, @Nullable Semver fallback) {
      if (versionStr != null) {
         try {
            return new Semver(versionStr, SemverType.LOOSE);
         } catch (Exception e) {
            LOGGER.debug(e.getMessage(), e);
         }
      }

      return fallback;
   }

   @JvmStatic
   @Nullable
   public static final Semver tryParseVersion(@Nullable String versionStr) {
      return tryParseVersion(versionStr, null);
   }
}
