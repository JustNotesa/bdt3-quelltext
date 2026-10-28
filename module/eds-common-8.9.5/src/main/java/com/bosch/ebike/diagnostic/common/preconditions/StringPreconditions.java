package com.bosch.ebike.diagnostic.common.preconditions;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J;\u0010\u0005\u001a$\u0012\u0004\u0012\u0002H\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u0002H\u00070\b0\u0006j\b\u0012\u0004\u0012\u0002H\u0007`\n\"\u0004\b\u0000\u0010\u00072\u0006\u0010\u000b\u001a\u0002H\u0007\u00a2\u0006\u0002\u0010\fJ\"\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0\b0\u0006j\u0002`\u000fJ*\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0\b0\u0006j\u0002`\u000f2\u0006\u0010\u0011\u001a\u00020\u0012J*\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0\b0\u0006j\u0002`\u000f2\u0006\u0010\u0014\u001a\u00020\u0012J*\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0\b0\u0006j\u0002`\u000f2\u0006\u0010\u0016\u001a\u00020\u000eJ\u0018\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u000eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/common/preconditions/StringPreconditions;",
         "",
         "()V",
         "hexChars",
         "Lkotlin/text/Regex;",
         "checkEquals",
         "Lkotlin/Function1;",
         "T",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Lcom/bosch/ebike/diagnostic/common/preconditions/Precondition;",
         "expected",
         "(Ljava/lang/Object;)Lkotlin/jvm/functions/Function1;",
         "checkHexChars",
         "",
         "Lcom/bosch/ebike/diagnostic/common/preconditions/StringPrecondition;",
         "checkMaxLength",
         "maxLength",
         "",
         "checkMinLength",
         "minLength",
         "checkResourceName",
         "expectedExtension",
         "ellipsize",
         "actual",
         "eds-common"
   }
)
public final class StringPreconditions {
   @NotNull
   public static final StringPreconditions INSTANCE = new StringPreconditions();
   @NotNull
   private static final Regex hexChars = new Regex("^[0-9a-fA-F]*$");

   private StringPreconditions() {
   }

   private final String ellipsize(int maxLength, String actual) {
      return actual.length() <= maxLength ? actual : StringsKt.take(actual, maxLength * 2) + "\u2026";
   }

   @NotNull
   public final Function1<String, Either<ErrorResult, String>> checkMaxLength(int maxLength) {
      return new StringPreconditions.checkMaxLength$1(maxLength);
   }

   @NotNull
   public final Function1<String, Either<ErrorResult, String>> checkMinLength(int minLength) {
      return new StringPreconditions.checkMinLength$1(minLength);
   }

   @NotNull
   public final Function1<String, Either<ErrorResult, String>> checkHexChars() {
      return StringPreconditions.checkHexChars$1.INSTANCE;
   }

   @NotNull
   public final <T> Function1<T, Either<ErrorResult, T>> checkEquals(T expected) {
      return (Function1<T, Either<ErrorResult, T>>)(new StringPreconditions.checkEquals$1<>(expected));
   }

   @NotNull
   public final Function1<String, Either<ErrorResult, String>> checkResourceName(@NotNull String expectedExtension) {
      Intrinsics.checkNotNullParameter(expectedExtension, "expectedExtension");
      return new StringPreconditions.checkResourceName$1(expectedExtension);
   }

   public static final String access$ellipsize(StringPreconditions $this, int maxLength, String actual) {
      return $this.ellipsize(maxLength, actual);
   }

   public static final Regex access$getHexChars$p() {
      return hexChars;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0003H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "T",
            "it",
            "invoke",
            "(Ljava/lang/Object;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;"
      }
   )
   static final class checkEquals$1<T> extends Lambda<Either<ErrorResult, T>> implements Function1<T, Either<ErrorResult, T>> {
      final T $expected;

      checkEquals$1(Object $expected) {
         super(1);
         this.$expected = (T)$expected;
      }

      @NotNull
      public final Either<ErrorResult, T> invoke(T it) {
         Either var10000;
         if (!Intrinsics.areEqual(this.$expected, it)) {
            var10000 = Either.left(new ErrorResult.ErrorMessage("\"Value does not match! expected \"" + this.$expected + "\" != \"" + it + "\" actual"));
            Intrinsics.checkNotNullExpressionValue(var10000, "{\n      Either.left(Erro\u2026= \"$it\" actual\"\"\"))\n    }");
         } else {
            var10000 = Either.right(it);
            Intrinsics.checkNotNullExpressionValue(var10000, "{\n      Either.right(it)\n    }");
         }

         return var10000;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0005",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "it",
            "invoke"
      }
   )
   static final class checkHexChars$1 extends Lambda<Either<ErrorResult, String>> implements Function1<String, Either<ErrorResult, String>> {
      public static final StringPreconditions.checkHexChars$1 INSTANCE = new StringPreconditions.checkHexChars$1();

      checkHexChars$1() {
         super(1);
      }

      @NotNull
      public final Either<ErrorResult, String> invoke(@NotNull String it) {
         Intrinsics.checkNotNullParameter(it, "it");
         Either var10000;
         if (StringPreconditions.access$getHexChars$p().matches(it)) {
            var10000 = Either.right(it);
            Intrinsics.checkNotNullExpressionValue(var10000, "{\n      Either.right(it)\n    }");
         } else {
            var10000 = Either.left(new ErrorResult.ErrorMessage("Value contains invalid characters! " + it));
            Intrinsics.checkNotNullExpressionValue(var10000, "{\n      Either.left(Erro\u2026 characters! $it\"))\n    }");
         }

         return var10000;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0005",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "it",
            "invoke"
      }
   )
   static final class checkMaxLength$1 extends Lambda<Either<ErrorResult, String>> implements Function1<String, Either<ErrorResult, String>> {
      final int $maxLength;

      checkMaxLength$1(int $maxLength) {
         super(1);
         this.$maxLength = $maxLength;
      }

      @NotNull
      public final Either<ErrorResult, String> invoke(@NotNull String it) {
         Intrinsics.checkNotNullParameter(it, "it");
         Either var10000;
         if (it.length() > this.$maxLength) {
            var10000 = Either.left(
               new ErrorResult.ErrorMessage(
                  "Value too long! Maximum length: "
                     + this.$maxLength
                     + ", actual: "
                     + StringPreconditions.access$ellipsize(StringPreconditions.INSTANCE, this.$maxLength, it)
               )
            );
            Intrinsics.checkNotNullExpressionValue(var10000, "{\n      Either.left(\n   \u2026(maxLength, it)}\"))\n    }");
         } else {
            var10000 = Either.right(it);
            Intrinsics.checkNotNullExpressionValue(var10000, "{\n      Either.right(it)\n    }");
         }

         return var10000;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0005",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "it",
            "invoke"
      }
   )
   static final class checkMinLength$1 extends Lambda<Either<ErrorResult, String>> implements Function1<String, Either<ErrorResult, String>> {
      final int $minLength;

      checkMinLength$1(int $minLength) {
         super(1);
         this.$minLength = $minLength;
      }

      @NotNull
      public final Either<ErrorResult, String> invoke(@NotNull String it) {
         Intrinsics.checkNotNullParameter(it, "it");
         Either var10000;
         if (it.length() < this.$minLength) {
            var10000 = Either.left(new ErrorResult.ErrorMessage("Value too short! Minimum length: " + this.$minLength + ", actual: " + it));
            Intrinsics.checkNotNullExpressionValue(var10000, "{\n      Either.left(Erro\u2026gth, actual: $it\"))\n    }");
         } else {
            var10000 = Either.right(it);
            Intrinsics.checkNotNullExpressionValue(var10000, "{\n      Either.right(it)\n    }");
         }

         return var10000;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001aB\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004 \u0003* \u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "kotlin.jvm.PlatformType",
            "",
            "s",
            "invoke"
      }
   )
   static final class checkResourceName$1 extends Lambda<Either<ErrorResult, String>> implements Function1<String, Either<ErrorResult, String>> {
      final String $expectedExtension;

      checkResourceName$1(String $expectedExtension) {
         super(1);
         this.$expectedExtension = $expectedExtension;
      }

      public final Either<ErrorResult, String> invoke(@NotNull String s) {
         Intrinsics.checkNotNullParameter(s, "s");
         int totalExpectedLength = 33 + this.$expectedExtension.length();
         Either var10000 = StringPreconditions.INSTANCE
            .checkMaxLength(totalExpectedLength)
            .invoke(s)
            .andThen(StringPreconditions.checkResourceName$1.$andThenMinLength(StringPreconditions.INSTANCE.checkMinLength(totalExpectedLength)))
            .also(it -> StringPreconditions.checkResourceName$1.invoke$lambda$3(s, this.$expectedExtension, (String)it));
         Intrinsics.checkNotNullExpressionValue(var10000, "checkMaxLength(totalExpe\u2026nsion)(extension) }\n    }");
         return var10000;
      }

      // REKONSTRUIERT aus Bytecode: Vineflower hatte den eingefangenen Wert checkMinLength(totalExpectedLength) verloren
      private static java.util.function.Function $andThenMinLength(Function1 tmp0) {
         return p0 -> invoke$lambda$0(tmp0, (String)p0);
      }

      private static final Either invoke$lambda$0(Function1 $tmp0, String p0) {
         Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
         return (Either<ErrorResult, String>)$tmp0.invoke(p0);
      }

      private static final Either invoke$lambda$3$lambda$1(char $dot, String it) {
         return StringPreconditions.INSTANCE.checkEquals('.').invoke($dot);
      }

      private static final Either invoke$lambda$3$lambda$2(String $expectedExtension, String $extension, String it) {
         Intrinsics.checkNotNullParameter($expectedExtension, "$expectedExtension");
         Intrinsics.checkNotNullParameter($extension, "$extension");
         return StringPreconditions.INSTANCE.checkEquals($expectedExtension).invoke($extension);
      }

      private static final Either invoke$lambda$3(String $s, String $expectedExtension, String it) {
         Intrinsics.checkNotNullParameter($s, "$s");
         Intrinsics.checkNotNullParameter($expectedExtension, "$expectedExtension");
         String fileName = StringsKt.substring($s, RangesKt.until((int)0, (int)32));
         char dot = $s.charAt(32);
         String var10000 = $s.substring(33);
         Intrinsics.checkNotNullExpressionValue(var10000, "this as java.lang.String).substring(startIndex)");
         String extension = var10000;
         return StringPreconditions.INSTANCE
            .checkHexChars()
            .invoke(fileName)
            .also(it2 -> StringPreconditions.checkResourceName$1.invoke$lambda$3$lambda$1(dot, (String)it2))
            .also(it2 -> StringPreconditions.checkResourceName$1.invoke$lambda$3$lambda$2($expectedExtension, extension, (String)it2));
      }
   }
}
