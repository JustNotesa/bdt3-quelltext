package com.bosch.ebike.diagnostic.service.bes2.container.cff;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import java.nio.file.FileSystem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H&J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H&J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&J.\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u0002H\u00110\u000f\"\u0004\b\u0000\u0010\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u0002H\u00110\u0013H&\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/CffContainer;",
         "",
         "getAllApplicationData",
         "",
         "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/CffApplicationInfo;",
         "getAllFirmwareData",
         "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/CffFirmwareInfo;",
         "getAllFlashDriverData",
         "getBinaryData",
         "",
         "fs",
         "Ljava/nio/file/FileSystem;",
         "info",
         "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/CffBinaryInfo;",
         "openContainer",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "T",
         "actions",
         "Lkotlin/Function1;",
         "Companion",
         "eds-domain-bes2"
   }
)
public interface CffContainer {
   @NotNull
   CffContainer.Companion Companion = CffContainer.Companion.$$INSTANCE;
   @NotNull
   String BAS_VARIANT = "BAS_STANDARD_VARIANT_INFO";

   @NotNull
   <T> Either<ErrorResult, T> openContainer(@NotNull Function1<? super FileSystem, ? extends T> actions);

   @NotNull
   List<CffFirmwareInfo> getAllFirmwareData();

   @NotNull
   List<CffFirmwareInfo> getAllFlashDriverData();

   @NotNull
   List<CffApplicationInfo> getAllApplicationData();

   @NotNull
   byte[] getBinaryData(@NotNull FileSystem fs, @NotNull CffBinaryInfo info);

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005",
      d2 = {"Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/CffContainer$Companion;", "", "()V", "BAS_VARIANT", "", "eds-domain-bes2"}
   )
   final class Companion {
      static final CffContainer.Companion $$INSTANCE = new CffContainer.Companion();
      @NotNull
      public static final String BAS_VARIANT = "BAS_STANDARD_VARIANT_INFO";

      private Companion() {
      }
   }
}
