package com.bosch.ebike.diagnostic.base.domain.swsm;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0003\u0004\u0005\u0006\u0007\b\tB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0007\n\u000b\f\r\u000e\u000f\u0010\u00a8\u0006\u0011",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmError;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "()V",
         "GeneralError",
         "InvalidArguments",
         "InvalidRole",
         "NoSwsmContainer",
         "NoSwsmFile",
         "ParsingError",
         "SwSubstitutePkgParsingError",
         "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmError$GeneralError;",
         "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmError$InvalidArguments;",
         "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmError$InvalidRole;",
         "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmError$NoSwsmContainer;",
         "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmError$NoSwsmFile;",
         "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmError$ParsingError;",
         "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmError$SwSubstitutePkgParsingError;",
         "eds-domain-swsm"
   }
)
public abstract sealed class SwsmError
   extends ErrorResult
   permits SwsmError.GeneralError,
   SwsmError.InvalidArguments,
   SwsmError.InvalidRole,
   SwsmError.NoSwsmContainer,
   SwsmError.NoSwsmFile,
   SwsmError.ParsingError,
   SwsmError.SwSubstitutePkgParsingError {
   private SwsmError() {
   }

   public SwsmError(DefaultConstructorMarker $constructor_marker) {
      this();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmError$GeneralError;",
            "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmError;",
            "errorResult",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "(Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;)V",
            "getErrorResult",
            "()Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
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
            "eds-domain-swsm"
      }
   )
   public static final class GeneralError extends SwsmError {
      @Nullable
      private final ErrorResult errorResult;

      public GeneralError(@Nullable ErrorResult errorResult) {
         super(null);
         this.errorResult = errorResult;
      }

      @Nullable
      public final ErrorResult getErrorResult() {
         return this.errorResult;
      }

      @Nullable
      public final ErrorResult component1() {
         return this.errorResult;
      }

      @NotNull
      public final SwsmError.GeneralError copy(@Nullable ErrorResult errorResult) {
         return new SwsmError.GeneralError(errorResult);
      }

      public static SwsmError.GeneralError copy$default(SwsmError.GeneralError generalError, ErrorResult errorResult, int mask, Object marker) {
         if ((mask & 1) != 0) {
            errorResult = generalError.errorResult;
         }

         return generalError.copy(errorResult);
      }

      @NotNull
      @Override
      public String toString() {
         return "GeneralError(errorResult=" + this.errorResult + ")";
      }

      @Override
      public int hashCode() {
         return this.errorResult == null ? 0 : this.errorResult.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof SwsmError.GeneralError otherGeneralError) ? false : Intrinsics.areEqual(this.errorResult, otherGeneralError.errorResult);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmError$InvalidArguments;",
            "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmError;",
            "()V",
            "eds-domain-swsm"
      }
   )
   public static final class InvalidArguments extends SwsmError {
      @NotNull
      public static final SwsmError.InvalidArguments INSTANCE = new SwsmError.InvalidArguments();

      private InvalidArguments() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmError$InvalidRole;",
            "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmError;",
            "()V",
            "eds-domain-swsm"
      }
   )
   public static final class InvalidRole extends SwsmError {
      @NotNull
      public static final SwsmError.InvalidRole INSTANCE = new SwsmError.InvalidRole();

      private InvalidRole() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmError$NoSwsmContainer;",
            "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmError;",
            "()V",
            "eds-domain-swsm"
      }
   )
   public static final class NoSwsmContainer extends SwsmError {
      @NotNull
      public static final SwsmError.NoSwsmContainer INSTANCE = new SwsmError.NoSwsmContainer();

      private NoSwsmContainer() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmError$NoSwsmFile;",
            "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmError;",
            "()V",
            "eds-domain-swsm"
      }
   )
   public static final class NoSwsmFile extends SwsmError {
      @NotNull
      public static final SwsmError.NoSwsmFile INSTANCE = new SwsmError.NoSwsmFile();

      private NoSwsmFile() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmError$ParsingError;",
            "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmError;",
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
            "eds-domain-swsm"
      }
   )
   public static final class ParsingError extends SwsmError {
      @NotNull
      private final String msg;

      public ParsingError(@NotNull String msg) {
         super(null);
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
      public final SwsmError.ParsingError copy(@NotNull String msg) {
         Intrinsics.checkNotNullParameter(msg, "msg");
         return new SwsmError.ParsingError(msg);
      }

      public static SwsmError.ParsingError copy$default(SwsmError.ParsingError parsingError, String msg, int mask, Object marker) {
         if ((mask & 1) != 0) {
            msg = parsingError.msg;
         }

         return parsingError.copy(msg);
      }

      @NotNull
      @Override
      public String toString() {
         return "ParsingError(msg=" + this.msg + ")";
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
            return !(other instanceof SwsmError.ParsingError otherParsingError) ? false : Intrinsics.areEqual(this.msg, otherParsingError.msg);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmError$SwSubstitutePkgParsingError;",
            "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmError;",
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
            "eds-domain-swsm"
      }
   )
   public static final class SwSubstitutePkgParsingError extends SwsmError {
      @NotNull
      private final String msg;

      public SwSubstitutePkgParsingError(@NotNull String msg) {
         super(null);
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
      public final SwsmError.SwSubstitutePkgParsingError copy(@NotNull String msg) {
         Intrinsics.checkNotNullParameter(msg, "msg");
         return new SwsmError.SwSubstitutePkgParsingError(msg);
      }

      public static SwsmError.SwSubstitutePkgParsingError copy$default(SwsmError.SwSubstitutePkgParsingError swSubstitutePkgParsingError, String msg, int mask, Object marker) {
         if ((mask & 1) != 0) {
            msg = swSubstitutePkgParsingError.msg;
         }

         return swSubstitutePkgParsingError.copy(msg);
      }

      @NotNull
      @Override
      public String toString() {
         return "SwSubstitutePkgParsingError(msg=" + this.msg + ")";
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
            return !(other instanceof SwsmError.SwSubstitutePkgParsingError otherSwSubstitutePkgParsingError) ? false : Intrinsics.areEqual(this.msg, otherSwSubstitutePkgParsingError.msg);
         }
      }
   }
}
