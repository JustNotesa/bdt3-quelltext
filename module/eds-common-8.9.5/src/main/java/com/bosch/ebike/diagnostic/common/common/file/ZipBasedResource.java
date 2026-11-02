package com.bosch.ebike.diagnostic.common.common.file;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.nio.ByteBuffer;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0007J\u001c\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0017\u001a\u00020\u0018H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000bX\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\u000f\u00a8\u0006\u0019",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/common/common/file/ZipBasedResource;",
         "Lcom/bosch/ebike/diagnostic/common/common/file/Resource;",
         "id",
         "",
         "pathToZip",
         "Ljava/nio/file/Path;",
         "pathInZip",
         "(Ljava/lang/String;Ljava/nio/file/Path;Ljava/nio/file/Path;)V",
         "getId",
         "()Ljava/lang/String;",
         "size",
         "",
         "getSize",
         "()Ljava/lang/Long;",
         "sizeCache",
         "Ljava/lang/Long;",
         "getContents",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "offset",
         "",
         "writeBuffer",
         "b",
         "Ljava/nio/ByteBuffer;",
         "eds-common"
   }
)
public final class ZipBasedResource extends Resource {
   @NotNull
   private final String id;
   @NotNull
   private final Path pathToZip;
   @NotNull
   private final Path pathInZip;
   @Nullable
   private Long sizeCache;

   public ZipBasedResource(@NotNull String id, @NotNull Path pathToZip, @NotNull Path pathInZip) {
      super();
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(pathToZip, "pathToZip");
      Intrinsics.checkNotNullParameter(pathInZip, "pathInZip");
      this.id = id;
      this.pathToZip = pathToZip;
      this.pathInZip = pathInZip;
   }

   @NotNull
   @Override
   public String getId() {
      return this.id;
   }

   @NotNull
   @Override
   public Either<ErrorResult, byte[]> getContents(int offset) {
      try {
         var e = new ZipFile(this.pathToZip.toFile());
         Throwable zipFileThrowable = null;

         try {
            ZipFile zipFile = e;
            ZipEntry zipEntry = zipFile.getEntry(StringsKt.removePrefix(this.pathInZip.toString(), "/"));
            var closeableStream = zipFile.getInputStream(zipEntry);
            Throwable inputStreamThrowable = null;

            try {
               InputStream inputStream = closeableStream;
               Either result;
               if (inputStream.skip(offset) < offset) {
                  result = Either.left(new ErrorResult.ErrorMessage("Offset error on input stream."));
                  Intrinsics.checkNotNullExpressionValue(result, "{\n            Either.lef\u2026ut stream.\"))\n          }");
               } else {
                  result = Either.right(inputStream.readAllBytes());
                  Intrinsics.checkNotNullExpressionValue(result, "{\n            Either.rig\u2026adAllBytes())\n          }");
               }

               return result;
            } catch (Throwable caughtThrowable) {
               inputStreamThrowable = caughtThrowable;
               throw caughtThrowable;
            } finally {
               CloseableKt.closeFinally(closeableStream, inputStreamThrowable);
            }
         } catch (Throwable caughtThrowable) {
            zipFileThrowable = caughtThrowable;
            throw caughtThrowable;
         } finally {
            CloseableKt.closeFinally(e, zipFileThrowable);
         }
      } catch (IOException e) {
         Either leftValue = Either.left(new ErrorResult.ExceptionThrown(e));
         Intrinsics.checkNotNullExpressionValue(leftValue, "left(ExceptionThrown(e))");
         return leftValue;
      }
   }

   @Nullable
   @Override
   public ErrorResult writeBuffer(@NotNull ByteBuffer b) {
      Intrinsics.checkNotNullParameter(b, "b");
      Map env = MapsKt.mapOf(TuplesKt.to("create", "false"));
      URI uri = URI.create("jar:" + this.pathToZip.toUri());

      try {
         var e = FileSystems.newFileSystem(uri, env);
         Throwable fileSystemThrowable = null;

         try {
            FileSystem fs = e;
            Path path = fs.getPath(this.pathInZip.toString());
            Files.write(path, b.array());
            return null;
         } catch (Throwable caughtThrowable) {
            fileSystemThrowable = caughtThrowable;
            throw caughtThrowable;
         } finally {
            CloseableKt.closeFinally(e, fileSystemThrowable);
         }
      } catch (Exception e) {
         return new ErrorResult.ExceptionThrown(e);
      }
   }

   @Nullable
   @Override
   public Long getSize() {
      if (this.sizeCache == null) {
         this.sizeCache = this.getContents(0).mapRight(ZipBasedResource::_get_size_$lambda$3).orElse(null);
      }

      return this.sizeCache;
   }

   private static final Long _get_size_$lambda$3(byte[] it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return (long)it.length;
   }
}
