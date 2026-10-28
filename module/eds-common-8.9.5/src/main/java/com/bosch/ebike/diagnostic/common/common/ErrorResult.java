package com.bosch.ebike.diagnostic.common.common;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u0001:\u0007\u0003\u0004\u0005\u0006\u0007\b\tB\u0005\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\n",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "()V",
         "Composed",
         "ErrorMessage",
         "ExceptionThrown",
         "Forbidden",
         "InitializationError",
         "Interrupted",
         "InvalidArgument",
         "eds-common"
   }
)
public class ErrorResult {
   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\u000f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u00c6\u0003J\u0019\u0010\b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult$Composed;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "errors",
            "",
            "(Ljava/util/List;)V",
            "getErrors",
            "()Ljava/util/List;",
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
            "eds-common"
      }
   )
   public static final class Composed extends ErrorResult {
      @NotNull
      private final List<ErrorResult> errors;

      public Composed(@NotNull List<? extends ErrorResult> errors) {
         super();
         Intrinsics.checkNotNullParameter(errors, "errors");
         this.errors = (List<ErrorResult>)errors;
      }

      @NotNull
      public final List<ErrorResult> getErrors() {
         return this.errors;
      }

      @NotNull
      public final List<ErrorResult> component1() {
         return this.errors;
      }

      @NotNull
      public final ErrorResult.Composed copy(@NotNull List<? extends ErrorResult> errors) {
         Intrinsics.checkNotNullParameter(errors, "errors");
         return new ErrorResult.Composed(errors);
      }

      public static ErrorResult.Composed copy$default(ErrorResult.Composed var0, List var1, int var2, Object var3) {
         if ((var2 & 1) != 0) {
            var1 = var0.errors;
         }

         return var0.copy(var1);
      }

      @NotNull
      @Override
      public String toString() {
         return "Composed(errors=" + this.errors + ")";
      }

      @Override
      public int hashCode() {
         return this.errors.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof ErrorResult.Composed var2) ? false : Intrinsics.areEqual(this.errors, var2.errors);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult$ErrorMessage;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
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
            "eds-common"
      }
   )
   public static final class ErrorMessage extends ErrorResult {
      @NotNull
      private final String msg;

      public ErrorMessage(@NotNull String msg) {
         super();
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
      public final ErrorResult.ErrorMessage copy(@NotNull String msg) {
         Intrinsics.checkNotNullParameter(msg, "msg");
         return new ErrorResult.ErrorMessage(msg);
      }

      public static ErrorResult.ErrorMessage copy$default(ErrorResult.ErrorMessage var0, String var1, int var2, Object var3) {
         if ((var2 & 1) != 0) {
            var1 = var0.msg;
         }

         return var0.copy(var1);
      }

      @NotNull
      @Override
      public String toString() {
         return "ErrorMessage(msg=" + this.msg + ")";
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
            return !(other instanceof ErrorResult.ErrorMessage var2) ? false : Intrinsics.areEqual(this.msg, var2.msg);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult$ExceptionThrown;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "e",
            "",
            "(Ljava/lang/Throwable;)V",
            "getE",
            "()Ljava/lang/Throwable;",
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
            "eds-common"
      }
   )
   public static final class ExceptionThrown extends ErrorResult {
      @NotNull
      private final Throwable e;

      public ExceptionThrown(@NotNull Throwable e) {
         super();
         Intrinsics.checkNotNullParameter(e, "e");
         this.e = e;
      }

      @NotNull
      public final Throwable getE() {
         return this.e;
      }

      @NotNull
      public final Throwable component1() {
         return this.e;
      }

      @NotNull
      public final ErrorResult.ExceptionThrown copy(@NotNull Throwable e) {
         Intrinsics.checkNotNullParameter(e, "e");
         return new ErrorResult.ExceptionThrown(e);
      }

      public static ErrorResult.ExceptionThrown copy$default(ErrorResult.ExceptionThrown var0, Throwable var1, int var2, Object var3) {
         if ((var2 & 1) != 0) {
            var1 = var0.e;
         }

         return var0.copy(var1);
      }

      @NotNull
      @Override
      public String toString() {
         return "ExceptionThrown(e=" + this.e + ")";
      }

      @Override
      public int hashCode() {
         return this.e.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof ErrorResult.ExceptionThrown var2) ? false : Intrinsics.areEqual(this.e, var2.e);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult$Forbidden;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "e",
            "",
            "(Ljava/lang/String;)V",
            "getE",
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
            "eds-common"
      }
   )
   public static final class Forbidden extends ErrorResult {
      @Nullable
      private final String e;

      public Forbidden(@Nullable String e) {
         this.e = e;
      }

      @Nullable
      public final String getE() {
         return this.e;
      }

      @Nullable
      public final String component1() {
         return this.e;
      }

      @NotNull
      public final ErrorResult.Forbidden copy(@Nullable String e) {
         return new ErrorResult.Forbidden(e);
      }

      public static ErrorResult.Forbidden copy$default(ErrorResult.Forbidden var0, String var1, int var2, Object var3) {
         if ((var2 & 1) != 0) {
            var1 = var0.e;
         }

         return var0.copy(var1);
      }

      @NotNull
      @Override
      public String toString() {
         return "Forbidden(e=" + this.e + ")";
      }

      @Override
      public int hashCode() {
         return this.e == null ? 0 : this.e.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof ErrorResult.Forbidden var2) ? false : Intrinsics.areEqual(this.e, var2.e);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult$InitializationError;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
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
            "eds-common"
      }
   )
   public static final class InitializationError extends ErrorResult {
      @Nullable
      private final String msg;

      public InitializationError(@Nullable String msg) {
         this.msg = msg;
      }

      @Nullable
      public final String getMsg() {
         return this.msg;
      }

      @Nullable
      public final String component1() {
         return this.msg;
      }

      @NotNull
      public final ErrorResult.InitializationError copy(@Nullable String msg) {
         return new ErrorResult.InitializationError(msg);
      }

      public static ErrorResult.InitializationError copy$default(ErrorResult.InitializationError var0, String var1, int var2, Object var3) {
         if ((var2 & 1) != 0) {
            var1 = var0.msg;
         }

         return var0.copy(var1);
      }

      @NotNull
      @Override
      public String toString() {
         return "InitializationError(msg=" + this.msg + ")";
      }

      @Override
      public int hashCode() {
         return this.msg == null ? 0 : this.msg.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof ErrorResult.InitializationError var2) ? false : Intrinsics.areEqual(this.msg, var2.msg);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult$Interrupted;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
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
            "eds-common"
      }
   )
   public static final class Interrupted extends ErrorResult {
      @Nullable
      private final String msg;

      public Interrupted(@Nullable String msg) {
         this.msg = msg;
      }

      @Nullable
      public final String getMsg() {
         return this.msg;
      }

      @Nullable
      public final String component1() {
         return this.msg;
      }

      @NotNull
      public final ErrorResult.Interrupted copy(@Nullable String msg) {
         return new ErrorResult.Interrupted(msg);
      }

      public static ErrorResult.Interrupted copy$default(ErrorResult.Interrupted var0, String var1, int var2, Object var3) {
         if ((var2 & 1) != 0) {
            var1 = var0.msg;
         }

         return var0.copy(var1);
      }

      @NotNull
      @Override
      public String toString() {
         return "Interrupted(msg=" + this.msg + ")";
      }

      @Override
      public int hashCode() {
         return this.msg == null ? 0 : this.msg.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof ErrorResult.Interrupted var2) ? false : Intrinsics.areEqual(this.msg, var2.msg);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult$InvalidArgument;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "()V",
            "eds-common"
      }
   )
   public static final class InvalidArgument extends ErrorResult {
      @NotNull
      public static final ErrorResult.InvalidArgument INSTANCE = new ErrorResult.InvalidArgument();

      private InvalidArgument() {
      }
   }
}
