package com.bosch.ebike.diagnostic.service.bes2.data;

import java.time.LocalDate;
import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BuiDateTime;",
         "",
         "date",
         "Ljava/time/LocalDate;",
         "time",
         "Ljava/time/LocalTime;",
         "(Ljava/time/LocalDate;Ljava/time/LocalTime;)V",
         "getDate",
         "()Ljava/time/LocalDate;",
         "getTime",
         "()Ljava/time/LocalTime;",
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
public final class Bes2BuiDateTime {
   @NotNull
   private final LocalDate date;
   @NotNull
   private final LocalTime time;

   public Bes2BuiDateTime(@NotNull LocalDate date, @NotNull LocalTime time) {
      super();
      Intrinsics.checkNotNullParameter(date, "date");
      Intrinsics.checkNotNullParameter(time, "time");
      this.date = date;
      this.time = time;
   }

   @NotNull
   public final LocalDate getDate() {
      return this.date;
   }

   @NotNull
   public final LocalTime getTime() {
      return this.time;
   }

   @NotNull
   public final LocalDate component1() {
      return this.date;
   }

   @NotNull
   public final LocalTime component2() {
      return this.time;
   }

   @NotNull
   public final Bes2BuiDateTime copy(@NotNull LocalDate date, @NotNull LocalTime time) {
      Intrinsics.checkNotNullParameter(date, "date");
      Intrinsics.checkNotNullParameter(time, "time");
      return new Bes2BuiDateTime(date, time);
   }

   public static Bes2BuiDateTime copy$default(Bes2BuiDateTime this$0, LocalDate date, LocalTime time, int mask, Object marker) {
      if ((mask & 1) != 0) {
         date = this$0.date;
      }

      if ((mask & 2) != 0) {
         time = this$0.time;
      }

      return this$0.copy(date, time);
   }

   @NotNull
   @Override
   public String toString() {
      return "Bes2BuiDateTime(date=" + this.date + ", time=" + this.time + ")";
   }

   @Override
   public int hashCode() {
      int result = this.date.hashCode();
      return result * 31 + this.time.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Bes2BuiDateTime otherBes2BuiDateTime)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.date, otherBes2BuiDateTime.date) ? false : Intrinsics.areEqual(this.time, otherBes2BuiDateTime.time);
      }
   }
}
