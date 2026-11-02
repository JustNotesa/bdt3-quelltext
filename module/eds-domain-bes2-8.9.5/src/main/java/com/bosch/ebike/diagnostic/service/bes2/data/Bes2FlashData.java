package com.bosch.ebike.diagnostic.service.bes2.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0013",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2FlashData;",
         "",
         "fblData",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2FlashDataSet;",
         "appData",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2FlashDataSet;Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2FlashDataSet;)V",
         "getAppData",
         "()Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2FlashDataSet;",
         "getFblData",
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
public final class Bes2FlashData {
   @Nullable
   private final Bes2FlashDataSet fblData;
   @NotNull
   private final Bes2FlashDataSet appData;

   public Bes2FlashData(@Nullable Bes2FlashDataSet fblData, @NotNull Bes2FlashDataSet appData) {
      super();
      Intrinsics.checkNotNullParameter(appData, "appData");
      this.fblData = fblData;
      this.appData = appData;
   }

   @Nullable
   public final Bes2FlashDataSet getFblData() {
      return this.fblData;
   }

   @NotNull
   public final Bes2FlashDataSet getAppData() {
      return this.appData;
   }

   @Nullable
   public final Bes2FlashDataSet component1() {
      return this.fblData;
   }

   @NotNull
   public final Bes2FlashDataSet component2() {
      return this.appData;
   }

   @NotNull
   public final Bes2FlashData copy(@Nullable Bes2FlashDataSet fblData, @NotNull Bes2FlashDataSet appData) {
      Intrinsics.checkNotNullParameter(appData, "appData");
      return new Bes2FlashData(fblData, appData);
   }

   public static Bes2FlashData copy$default(Bes2FlashData this$0, Bes2FlashDataSet fblData, Bes2FlashDataSet appData, int mask, Object marker) {
      if ((mask & 1) != 0) {
         fblData = this$0.fblData;
      }

      if ((mask & 2) != 0) {
         appData = this$0.appData;
      }

      return this$0.copy(fblData, appData);
   }

   @NotNull
   @Override
   public String toString() {
      return "Bes2FlashData(fblData=" + this.fblData + ", appData=" + this.appData + ")";
   }

   @Override
   public int hashCode() {
      int result = this.fblData == null ? 0 : this.fblData.hashCode();
      return result * 31 + this.appData.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Bes2FlashData otherBes2FlashData)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.fblData, otherBes2FlashData.fblData) ? false : Intrinsics.areEqual(this.appData, otherBes2FlashData.appData);
      }
   }
}
