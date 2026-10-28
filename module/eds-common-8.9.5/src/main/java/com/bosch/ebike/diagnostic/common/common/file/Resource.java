package com.bosch.ebike.diagnostic.common.common.file;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.SeekableByteChannel;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 \u00142\u00020\u0001:\u0003\u0014\u0015\u0016B\u0005\u00a2\u0006\u0002\u0010\u0002J\u001c\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\u0013H&R\u0012\u0010\u0003\u001a\u00020\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\bX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/common/common/file/Resource;",
         "",
         "()V",
         "id",
         "",
         "getId",
         "()Ljava/lang/String;",
         "size",
         "",
         "getSize",
         "()Ljava/lang/Long;",
         "getContents",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "offset",
         "",
         "writeBuffer",
         "b",
         "Ljava/nio/ByteBuffer;",
         "Companion",
         "Direct",
         "PathBased",
         "eds-common"
   }
)
public abstract class Resource {
   @NotNull
   public static final Resource.Companion Companion = new Resource.Companion(null);

   @NotNull
   public abstract Either<ErrorResult, byte[]> getContents(int var1);

   @Nullable
   public abstract ErrorResult writeBuffer(@NotNull ByteBuffer var1);

   @Nullable
   public abstract Long getSize();

   @NotNull
   public abstract String getId();

   @JvmStatic
   @NotNull
   public static final byte[] getPartial(@NotNull byte[] content, int offset) {
      return Companion.getPartial(content, offset);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0007\u00a8\u0006\b",
      d2 = {"Lcom/bosch/ebike/diagnostic/common/common/file/Resource$Companion;", "", "()V", "getPartial", "", "content", "offset", "", "eds-common"}
   )
   public static final class Companion {
      private Companion() {
      }

      @JvmStatic
      @NotNull
      public final byte[] getPartial(@NotNull byte[] content, int offset) {
         Intrinsics.checkNotNullParameter(content, "content");
         if (offset == 0) {
            return content;
         }

         byte[] result = new byte[content.length - offset];
         System.arraycopy(content, offset, result, 0, result.length);
         return result;
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u00d6\u0003J\u001c\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00050\u00172\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\t\u0010\u001b\u001a\u00020\u001aH\u00d6\u0001J\t\u0010\u001c\u001a\u00020\u0003H\u00d6\u0001J\u0010\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001fH\u0016R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006 ",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/common/file/Resource$Direct;",
            "Lcom/bosch/ebike/diagnostic/common/common/file/Resource;",
            "id",
            "",
            "content",
            "",
            "(Ljava/lang/String;[B)V",
            "getContent",
            "()[B",
            "getId",
            "()Ljava/lang/String;",
            "size",
            "",
            "getSize",
            "()Ljava/lang/Long;",
            "component1",
            "component2",
            "copy",
            "equals",
            "",
            "other",
            "",
            "getContents",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "offset",
            "",
            "hashCode",
            "toString",
            "writeBuffer",
            "b",
            "Ljava/nio/ByteBuffer;",
            "eds-common"
      }
   )
   public static final class Direct extends Resource {
      @NotNull
      private final String id;
      @NotNull
      private final byte[] content;
      private final long size;

      public Direct(@NotNull String id, @NotNull byte[] content) {
         super();
         Intrinsics.checkNotNullParameter(id, "id");
         Intrinsics.checkNotNullParameter(content, "content");
         this.id = id;
         this.content = content;
         this.size = this.content.length;
      }

      @NotNull
      @Override
      public String getId() {
         return this.id;
      }

      @NotNull
      public final byte[] getContent() {
         return this.content;
      }

      @NotNull
      @Override
      public Long getSize() {
         return this.size;
      }

      @NotNull
      @Override
      public Either<ErrorResult, byte[]> getContents(int offset) {
         Either var10000 = Either.right(Resource.Companion.getPartial(this.content, offset));
         Intrinsics.checkNotNullExpressionValue(var10000, "right(getPartial(content, offset))");
         return var10000;
      }

      @NotNull
      @Override
      public ErrorResult writeBuffer(@NotNull ByteBuffer b) {
         Intrinsics.checkNotNullParameter(b, "b");
         return new ErrorResult.ErrorMessage("RAM update not supported");
      }

      @NotNull
      public final String component1() {
         return this.getId();
      }

      @NotNull
      public final byte[] component2() {
         return this.content;
      }

      @NotNull
      public final Resource.Direct copy(@NotNull String id, @NotNull byte[] content) {
         Intrinsics.checkNotNullParameter(id, "id");
         Intrinsics.checkNotNullParameter(content, "content");
         return new Resource.Direct(id, content);
      }

      public static Resource.Direct copy$default(Resource.Direct var0, String var1, byte[] var2, int var3, Object var4) {
         if ((var3 & 1) != 0) {
            var1 = var0.getId();
         }

         if ((var3 & 2) != 0) {
            var2 = var0.content;
         }

         return var0.copy(var1, var2);
      }

      @NotNull
      @Override
      public String toString() {
         return "Direct(id=" + this.getId() + ", content=" + Arrays.toString(this.content) + ")";
      }

      @Override
      public int hashCode() {
         int result = this.getId().hashCode();
         return result * 31 + Arrays.hashCode(this.content);
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof Resource.Direct var2)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.getId(), var2.getId()) ? false : Intrinsics.areEqual(this.content, var2.content);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u00d6\u0003J\u001c\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00172\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\t\u0010\u001c\u001a\u00020\u001bH\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u0003H\u00d6\u0001J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001f\u001a\u00020 H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\r\u0010\u000e\u00a8\u0006!",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/common/file/Resource$PathBased;",
            "Lcom/bosch/ebike/diagnostic/common/common/file/Resource;",
            "id",
            "",
            "p",
            "Ljava/nio/file/Path;",
            "(Ljava/lang/String;Ljava/nio/file/Path;)V",
            "getId",
            "()Ljava/lang/String;",
            "getP",
            "()Ljava/nio/file/Path;",
            "size",
            "",
            "getSize",
            "()Ljava/lang/Long;",
            "component1",
            "component2",
            "copy",
            "equals",
            "",
            "other",
            "",
            "getContents",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "offset",
            "",
            "hashCode",
            "toString",
            "writeBuffer",
            "b",
            "Ljava/nio/ByteBuffer;",
            "eds-common"
      }
   )
   public static final class PathBased extends Resource {
      @NotNull
      private final String id;
      @NotNull
      private final Path p;

      public PathBased(@NotNull String id, @NotNull Path p) {
         super();
         Intrinsics.checkNotNullParameter(id, "id");
         Intrinsics.checkNotNullParameter(p, "p");
         this.id = id;
         this.p = p;
      }

      @NotNull
      @Override
      public String getId() {
         return this.id;
      }

      @NotNull
      public final Path getP() {
         return this.p;
      }

      @Nullable
      @Override
      public Long getSize() {
         Long var1;
         try {
            var1 = Files.size(this.p);
         } catch (Exception e) {
            var1 = (Long)null;
         }

         return var1;
      }

      @NotNull
      @Override
      public Either<ErrorResult, byte[]> getContents(int offset) {
         Either var2;
         try {
            File var17 = this.p.toFile();
            Intrinsics.checkNotNullExpressionValue(var17, "p.toFile()");
            File var4 = var17;
            FileInputStream stream = new FileInputStream(var4);
            var var15 = stream;
            Throwable var5 = null;

            Either var16;
            try {
               FileInputStream it = var15;
               int $i$a$$use$Resource$PathBased$getContents$1 = 0;
               stream.skip(offset);
               var16 = Either.right(stream.readAllBytes());
            } catch (Throwable var11) {
               var5 = var11;
               throw var11;
            } finally {
               CloseableKt.closeFinally(var15, var5);
            }

            var2 = var16;
            Intrinsics.checkNotNullExpressionValue(var2, "{\n        val stream = p\u2026ytes())\n        }\n      }");
            var2 = var2;
         } catch (Exception e) {
            Either var10000 = Either.left(new ErrorResult.ExceptionThrown(e));
            Intrinsics.checkNotNullExpressionValue(var10000, "{\n        Either.left(Er\u2026ceptionThrown(e))\n      }");
            var2 = var10000;
         }

         return var2;
      }

      @Nullable
      @Override
      public ErrorResult writeBuffer(@NotNull ByteBuffer b) {
         Intrinsics.checkNotNullParameter(b, "b");

         ErrorResult var2;
         try {
            Path var10000 = this.p;
            OpenOption[] var12 = new OpenOption[]{StandardOpenOption.WRITE, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING};
            var var13 = Files.newByteChannel(var10000, var12);
            Throwable e = null;

            try {
               SeekableByteChannel openResourceForPushs = (SeekableByteChannel)var13;
               int $i$a$$use$Resource$PathBased$writeBuffer$1 = 0;
               int var14 = openResourceForPushs.write(b);
            } catch (Throwable var9) {
               e = var9;
               throw var9;
            } finally {
               CloseableKt.closeFinally(var13, e);
            }

            var2 = (ErrorResult)null;
         } catch (IOException e) {
            var2 = new ErrorResult.ExceptionThrown(e);
         }

         return var2;
      }

      @NotNull
      public final String component1() {
         return this.getId();
      }

      @NotNull
      public final Path component2() {
         return this.p;
      }

      @NotNull
      public final Resource.PathBased copy(@NotNull String id, @NotNull Path p) {
         Intrinsics.checkNotNullParameter(id, "id");
         Intrinsics.checkNotNullParameter(p, "p");
         return new Resource.PathBased(id, p);
      }

      public static Resource.PathBased copy$default(Resource.PathBased var0, String var1, Path var2, int var3, Object var4) {
         if ((var3 & 1) != 0) {
            var1 = var0.getId();
         }

         if ((var3 & 2) != 0) {
            var2 = var0.p;
         }

         return var0.copy(var1, var2);
      }

      @NotNull
      @Override
      public String toString() {
         return "PathBased(id=" + this.getId() + ", p=" + this.p + ")";
      }

      @Override
      public int hashCode() {
         int result = this.getId().hashCode();
         return result * 31 + this.p.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof Resource.PathBased var2)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.getId(), var2.getId()) ? false : Intrinsics.areEqual(this.p, var2.p);
         }
      }
   }
}
