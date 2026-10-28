package com.bosch.ebike.diagnostic.service.bes2.data;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0005H\u00c6\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0013\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0016",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Bui330FlashState;",
         "",
         "running",
         "",
         "progress",
         "",
         "errorCode",
         "(ZII)V",
         "getErrorCode",
         "()I",
         "getProgress",
         "getRunning",
         "()Z",
         "component1",
         "component2",
         "component3",
         "copy",
         "equals",
         "other",
         "hashCode",
         "toString",
         "",
         "eds-domain-bes2"
   }
)
public final class Bes2Bui330FlashState {
   private final boolean running;
   private final int progress;
   private final int errorCode;

   public Bes2Bui330FlashState(boolean running, int progress, int errorCode) {
      this.running = running;
      this.progress = progress;
      this.errorCode = errorCode;
   }

   public final boolean getRunning() {
      return this.running;
   }

   public final int getProgress() {
      return this.progress;
   }

   public final int getErrorCode() {
      return this.errorCode;
   }

   public final boolean component1() {
      return this.running;
   }

   public final int component2() {
      return this.progress;
   }

   public final int component3() {
      return this.errorCode;
   }

   @NotNull
   public final Bes2Bui330FlashState copy(boolean running, int progress, int errorCode) {
      return new Bes2Bui330FlashState(running, progress, errorCode);
   }

   public static Bes2Bui330FlashState copy$default(Bes2Bui330FlashState var0, boolean var1, int var2, int var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.running;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.progress;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.errorCode;
      }

      return var0.copy(var1, var2, var3);
   }

   @NotNull
   @Override
   public String toString() {
      return "Bes2Bui330FlashState(running=" + this.running + ", progress=" + this.progress + ", errorCode=" + this.errorCode + ")";
   }

   @Override
   public int hashCode() {
      byte var10000 = (byte)(this.running ? 1 : 0);
      if (this.running) {
         var10000 = 1;
      }

      int result = var10000;
      result = result * 31 + Integer.hashCode(this.progress);
      return result * 31 + Integer.hashCode(this.errorCode);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Bes2Bui330FlashState var2)) {
         return false;
      } else if (this.running != var2.running) {
         return false;
      } else {
         return this.progress != var2.progress ? false : this.errorCode == var2.errorCode;
      }
   }
}
