package com.bosch.ebike.diagnostic.service.bes2.container.cff.impl.data;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.file.ZipFileHelper;
import com.bosch.ebike.diagnostic.service.bes2.container.cff.CffBinaryInfo;
import com.bosch.ebike.diagnostic.service.bes2.container.cff.CffContainer;
import com.bosch.ebike.diagnostic.service.bes2.container.cff.impl.CffCrypto;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import com.google.common.base.Preconditions;
import java.nio.file.FileSystem;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.zip.CRC32;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b \u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J.\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u0002H\u00100\u000e\"\u0004\b\u0000\u0010\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u0002H\u00100\u0012H\u0016J\f\u0010\u0013\u001a\u00020\u0014*\u00020\u0015H\u0004R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/impl/data/AbstractCffContainer;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/CffContainer;",
         "zipFileHelper",
         "Lcom/bosch/ebike/diagnostic/common/common/file/ZipFileHelper;",
         "filePath",
         "Ljava/nio/file/Path;",
         "(Lcom/bosch/ebike/diagnostic/common/common/file/ZipFileHelper;Ljava/nio/file/Path;)V",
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
         "toComponentType",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
         "",
         "Companion",
         "eds-domain-bes2-cff"
   }
)
public abstract class AbstractCffContainer implements CffContainer {
   @NotNull
   public static final AbstractCffContainer.Companion Companion = new AbstractCffContainer.Companion(null);
   @NotNull
   private final ZipFileHelper zipFileHelper;
   @NotNull
   private final Path filePath;
   private static final Logger LOGGER = LoggerFactory.getLogger(AbstractCffContainer.class);

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }
   @NotNull
   private static final String UNIFORM = "Uniform";

   public AbstractCffContainer(@NotNull ZipFileHelper zipFileHelper, @NotNull Path filePath) {
      super();
      Intrinsics.checkNotNullParameter(zipFileHelper, "zipFileHelper");
      Intrinsics.checkNotNullParameter(filePath, "filePath");
      this.zipFileHelper = zipFileHelper;
      this.filePath = filePath;
   }

   @NotNull
   @Override
   public <T> Either<ErrorResult, T> openContainer(@NotNull Function1<? super FileSystem, ? extends T> actions) {
      Intrinsics.checkNotNullParameter(actions, "actions");

      Either result;
      try {
         Object resultRaw = this.zipFileHelper.withZipFileSystem(this.filePath, lp$0 -> AbstractCffContainer.openContainer$lambda$0(actions, (java.nio.file.FileSystem)lp$0));
         Intrinsics.checkNotNullExpressionValue(resultRaw, "{\n      zipFileHelper.wi\u2026ctions(it))\n      }\n    }");
         result = (Either)resultRaw;
      } catch (Exception e) {
         LOGGER.error("Unzipping container failed.", e);
         Either errorResult = Either.left(new ExceptionThrown(e));
         Intrinsics.checkNotNullExpressionValue(errorResult, "{\n      LOGGER.error(\"Un\u2026ExceptionThrown(e))\n    }");
         result = errorResult;
      }

      return result;
   }

   @NotNull
   @Override
   public byte[] getBinaryData(@NotNull FileSystem fs, @NotNull CffBinaryInfo info) {
      Intrinsics.checkNotNullParameter(fs, "fs");
      Intrinsics.checkNotNullParameter(info, "info");
      Path path = fs.getPath(info.getFileName());
      byte[] bytesRaw;
      try {
         bytesRaw = Files.readAllBytes(path);
      } catch (java.io.IOException $e) {
         // Kotlin: geprüfte Ausnahme unverändert weiterwerfen
         throw AbstractCffContainer.<RuntimeException>sneakyThrow($e);
      }
      if (Intrinsics.areEqual(info.getCryptoInfo().getKeyId(), UNIFORM)) {
         CffCrypto crypto = CffCrypto.INSTANCE;
         Intrinsics.checkNotNullExpressionValue(bytesRaw, "bytesRaw");
         byte[] decryptedBytes = crypto.decryptBinaryData(bytesRaw, info.getCryptoInfo().getKeyIv());
         CRC32 crc32 = new CRC32();
         crc32.update(decryptedBytes);
         int crc32Checksum = KotlinBruecke.UInt_constructor$impl((int)crc32.getValue());
         Preconditions.checkState(crc32Checksum == info.getChecksum$pVg5ArA(), "CRC32 missmatch!");
         return decryptedBytes;
      } else {
         Intrinsics.checkNotNullExpressionValue(bytesRaw, "bytesRaw");
         return bytesRaw;
      }
   }

   @NotNull
   protected final Bes2ComponentType toComponentType(@NotNull String $this$toComponentType) {
      Intrinsics.checkNotNullParameter($this$toComponentType, "<this>");

      Bes2ComponentType componentType;
      try {
         componentType = Bes2ComponentType.valueOf($this$toComponentType);
      } catch (IllegalArgumentException e) {
         LOGGER.error("Unexpected component type {}, mapping to COMP_UNSPECIFIED.", $this$toComponentType);
         componentType = Bes2ComponentType.COMP_UNSPECIFIED;
      }

      return componentType;
   }

   private static final Either openContainer$lambda$0(Function1 $actions, FileSystem it) {
      Intrinsics.checkNotNullParameter($actions, "$actions");
      Intrinsics.checkNotNullExpressionValue(it, "it");
      return Either.right($actions.invoke(it));
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/impl/data/AbstractCffContainer$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "UNIFORM",
            "",
            "eds-domain-bes2-cff"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
