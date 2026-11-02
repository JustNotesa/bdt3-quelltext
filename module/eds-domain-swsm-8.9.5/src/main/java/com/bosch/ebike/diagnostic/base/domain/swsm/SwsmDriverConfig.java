package com.bosch.ebike.diagnostic.base.domain.swsm;

import java.nio.file.Path;
import java.nio.file.Paths;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmDriverConfig;",
         "",
         "path",
         "Ljava/nio/file/Path;",
         "extension",
         "",
         "(Ljava/nio/file/Path;Ljava/lang/String;)V",
         "getExtension",
         "()Ljava/lang/String;",
         "getPath",
         "()Ljava/nio/file/Path;",
         "component1",
         "component2",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "Companion",
         "eds-domain-swsm"
   }
)
public final class SwsmDriverConfig {
   @NotNull
   public static final SwsmDriverConfig.Companion Companion = new SwsmDriverConfig.Companion(null);
   @NotNull
   private final Path path;
   @NotNull
   private final String extension;
   @NotNull
   private static final String EXTENSION = ".bssp";
   private static final Path PROGRAMDATA;
   @NotNull
   private static final SwsmDriverConfig DEFAULT;

   public SwsmDriverConfig(@NotNull Path path, @NotNull String extension) {
      super();
      Intrinsics.checkNotNullParameter(path, "path");
      Intrinsics.checkNotNullParameter(extension, "extension");
      this.path = path;
      this.extension = extension;
   }

   @NotNull
   public final Path getPath() {
      return this.path;
   }

   @NotNull
   public final String getExtension() {
      return this.extension;
   }

   @NotNull
   public final Path component1() {
      return this.path;
   }

   @NotNull
   public final String component2() {
      return this.extension;
   }

   @NotNull
   public final SwsmDriverConfig copy(@NotNull Path path, @NotNull String extension) {
      Intrinsics.checkNotNullParameter(path, "path");
      Intrinsics.checkNotNullParameter(extension, "extension");
      return new SwsmDriverConfig(path, extension);
   }

   public static SwsmDriverConfig copy$default(SwsmDriverConfig config, Path path, String extension, int mask, Object marker) {
      if ((mask & 1) != 0) {
         path = config.path;
      }

      if ((mask & 2) != 0) {
         extension = config.extension;
      }

      return config.copy(path, extension);
   }

   @NotNull
   @Override
   public String toString() {
      return "SwsmDriverConfig(path=" + this.path + ", extension=" + this.extension + ")";
   }

   @Override
   public int hashCode() {
      int result = this.path.hashCode();
      return result * 31 + this.extension.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof SwsmDriverConfig otherSwsmDriverConfig)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.path, otherSwsmDriverConfig.path) ? false : Intrinsics.areEqual(this.extension, otherSwsmDriverConfig.extension);
      }
   }

   public static final SwsmDriverConfig access$getDEFAULT$cp() {
      return DEFAULT;
   }

   static {
      String programdataEnv = System.getenv("PROGRAMDATA");
      String[] pathSegments = new String[]{"BoschDiagnosticTool3"};
      PROGRAMDATA = Paths.get(programdataEnv, pathSegments);
      Path defaultPath = PROGRAMDATA;
      Intrinsics.checkNotNullExpressionValue(PROGRAMDATA, "PROGRAMDATA");
      DEFAULT = new SwsmDriverConfig(defaultPath, ".bssp");
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082T\u00a2\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmDriverConfig$Companion;",
            "",
            "()V",
            "DEFAULT",
            "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmDriverConfig;",
            "getDEFAULT",
            "()Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmDriverConfig;",
            "EXTENSION",
            "",
            "PROGRAMDATA",
            "Ljava/nio/file/Path;",
            "kotlin.jvm.PlatformType",
            "eds-domain-swsm"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final SwsmDriverConfig getDEFAULT() {
         return SwsmDriverConfig.access$getDEFAULT$cp();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
