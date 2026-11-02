package com.bosch.ebike.diagnostic.service.bes2.data;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2LockStatus;",
         "",
         "lockingEnabled",
         "",
         "locked",
         "soundEnabled",
         "(ZZZ)V",
         "getLocked",
         "()Z",
         "getLockingEnabled",
         "getSoundEnabled",
         "component1",
         "component2",
         "component3",
         "copy",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "eds-domain-bes2"
   }
)
public final class Bes2LockStatus {
   private final boolean lockingEnabled;
   private final boolean locked;
   private final boolean soundEnabled;

   public Bes2LockStatus(boolean lockingEnabled, boolean locked, boolean soundEnabled) {
      this.lockingEnabled = lockingEnabled;
      this.locked = locked;
      this.soundEnabled = soundEnabled;
   }

   public final boolean getLockingEnabled() {
      return this.lockingEnabled;
   }

   public final boolean getLocked() {
      return this.locked;
   }

   public final boolean getSoundEnabled() {
      return this.soundEnabled;
   }

   public final boolean component1() {
      return this.lockingEnabled;
   }

   public final boolean component2() {
      return this.locked;
   }

   public final boolean component3() {
      return this.soundEnabled;
   }

   @NotNull
   public final Bes2LockStatus copy(boolean lockingEnabled, boolean locked, boolean soundEnabled) {
      return new Bes2LockStatus(lockingEnabled, locked, soundEnabled);
   }

   public static Bes2LockStatus copy$default(Bes2LockStatus this$0, boolean lockingEnabled, boolean locked, boolean soundEnabled, int mask, Object marker) {
      if ((mask & 1) != 0) {
         lockingEnabled = this$0.lockingEnabled;
      }

      if ((mask & 2) != 0) {
         locked = this$0.locked;
      }

      if ((mask & 4) != 0) {
         soundEnabled = this$0.soundEnabled;
      }

      return this$0.copy(lockingEnabled, locked, soundEnabled);
   }

   @NotNull
   @Override
   public String toString() {
      return "Bes2LockStatus(lockingEnabled=" + this.lockingEnabled + ", locked=" + this.locked + ", soundEnabled=" + this.soundEnabled + ")";
   }

   @Override
   public int hashCode() {
      int resultTimes31 = (int)(this.lockingEnabled ? 1 : 0);
      if (this.lockingEnabled) {
         resultTimes31 = 1;
      }

      int result = resultTimes31;
      resultTimes31 = result * 31;
      byte booleanFlag = (byte)(this.locked ? 1 : 0);
      if (this.locked) {
         booleanFlag = 1;
      }

      result = resultTimes31 + booleanFlag;
      resultTimes31 = result * 31;
      booleanFlag = (byte)(this.soundEnabled ? 1 : 0);
      if (this.soundEnabled) {
         booleanFlag = 1;
      }

      return resultTimes31 + booleanFlag;
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Bes2LockStatus otherBes2LockStatus)) {
         return false;
      } else if (this.lockingEnabled != otherBes2LockStatus.lockingEnabled) {
         return false;
      } else {
         return this.locked != otherBes2LockStatus.locked ? false : this.soundEnabled == otherBes2LockStatus.soundEnabled;
      }
   }
}
