package com.bosch.ebike.diagnostic.service.bes2.data;

import com.bosch.ebike.diagnostic.data.AbsWssTestStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0013",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2AbsWssTestData;",
         "",
         "wssTestFront",
         "Lcom/bosch/ebike/diagnostic/data/AbsWssTestStatus;",
         "wssTestBack",
         "(Lcom/bosch/ebike/diagnostic/data/AbsWssTestStatus;Lcom/bosch/ebike/diagnostic/data/AbsWssTestStatus;)V",
         "getWssTestBack",
         "()Lcom/bosch/ebike/diagnostic/data/AbsWssTestStatus;",
         "getWssTestFront",
         "component1",
         "component2",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "eds-domain-bes2"
   }
)
public final class Bes2AbsWssTestData {
   @NotNull
   private final AbsWssTestStatus wssTestFront;
   @NotNull
   private final AbsWssTestStatus wssTestBack;

   public Bes2AbsWssTestData(@NotNull AbsWssTestStatus wssTestFront, @NotNull AbsWssTestStatus wssTestBack) {
      super();
      Intrinsics.checkNotNullParameter(wssTestFront, "wssTestFront");
      Intrinsics.checkNotNullParameter(wssTestBack, "wssTestBack");
      this.wssTestFront = wssTestFront;
      this.wssTestBack = wssTestBack;
   }

   @NotNull
   public final AbsWssTestStatus getWssTestFront() {
      return this.wssTestFront;
   }

   @NotNull
   public final AbsWssTestStatus getWssTestBack() {
      return this.wssTestBack;
   }

   @NotNull
   public final AbsWssTestStatus component1() {
      return this.wssTestFront;
   }

   @NotNull
   public final AbsWssTestStatus component2() {
      return this.wssTestBack;
   }

   @NotNull
   public final Bes2AbsWssTestData copy(@NotNull AbsWssTestStatus wssTestFront, @NotNull AbsWssTestStatus wssTestBack) {
      Intrinsics.checkNotNullParameter(wssTestFront, "wssTestFront");
      Intrinsics.checkNotNullParameter(wssTestBack, "wssTestBack");
      return new Bes2AbsWssTestData(wssTestFront, wssTestBack);
   }

   public static Bes2AbsWssTestData copy$default(Bes2AbsWssTestData this$0, AbsWssTestStatus wssTestFront, AbsWssTestStatus wssTestBack, int mask, Object marker) {
      if ((mask & 1) != 0) {
         wssTestFront = this$0.wssTestFront;
      }

      if ((mask & 2) != 0) {
         wssTestBack = this$0.wssTestBack;
      }

      return this$0.copy(wssTestFront, wssTestBack);
   }

   @NotNull
   @Override
   public String toString() {
      return "Bes2AbsWssTestData(wssTestFront=" + this.wssTestFront + ", wssTestBack=" + this.wssTestBack + ")";
   }

   @Override
   public int hashCode() {
      int result = this.wssTestFront.hashCode();
      return result * 31 + this.wssTestBack.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Bes2AbsWssTestData otherBes2AbsWssTestData)) {
         return false;
      } else {
         return this.wssTestFront != otherBes2AbsWssTestData.wssTestFront ? false : this.wssTestBack == otherBes2AbsWssTestData.wssTestBack;
      }
   }
}
