package com.bosch.ebike.diagnostic.common.common.util;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J3\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0006H\u00d6\u0001R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/common/common/util/Execution;",
         "",
         "exitCode",
         "",
         "out",
         "",
         "",
         "err",
         "(ILjava/util/List;Ljava/util/List;)V",
         "getErr",
         "()Ljava/util/List;",
         "getExitCode",
         "()I",
         "getOut",
         "component1",
         "component2",
         "component3",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "toString",
         "eds-common"
   }
)
public final class Execution {
   private final int exitCode;
   @NotNull
   private final List<String> out;
   @NotNull
   private final List<String> err;

   public Execution(int exitCode, @NotNull List<String> out, @NotNull List<String> err) {
      super();
      Intrinsics.checkNotNullParameter(out, "out");
      Intrinsics.checkNotNullParameter(err, "err");
      this.exitCode = exitCode;
      this.out = out;
      this.err = err;
   }

   public final int getExitCode() {
      return this.exitCode;
   }

   @NotNull
   public final List<String> getOut() {
      return this.out;
   }

   @NotNull
   public final List<String> getErr() {
      return this.err;
   }

   public final int component1() {
      return this.exitCode;
   }

   @NotNull
   public final List<String> component2() {
      return this.out;
   }

   @NotNull
   public final List<String> component3() {
      return this.err;
   }

   @NotNull
   public final Execution copy(int exitCode, @NotNull List<String> out, @NotNull List<String> err) {
      Intrinsics.checkNotNullParameter(out, "out");
      Intrinsics.checkNotNullParameter(err, "err");
      return new Execution(exitCode, out, err);
   }

   public static Execution copy$default(Execution this$0, int exitCode, List out, List err, int mask, Object marker) {
      if ((mask & 1) != 0) {
         exitCode = this$0.exitCode;
      }

      if ((mask & 2) != 0) {
         out = this$0.out;
      }

      if ((mask & 4) != 0) {
         err = this$0.err;
      }

      return this$0.copy(exitCode, out, err);
   }

   @NotNull
   @Override
   public String toString() {
      return "Execution(exitCode=" + this.exitCode + ", out=" + this.out + ", err=" + this.err + ")";
   }

   @Override
   public int hashCode() {
      int result = Integer.hashCode(this.exitCode);
      result = result * 31 + this.out.hashCode();
      return result * 31 + this.err.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Execution otherExecution)) {
         return false;
      } else if (this.exitCode != otherExecution.exitCode) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.out, otherExecution.out) ? false : Intrinsics.areEqual(this.err, otherExecution.err);
      }
   }
}
