package com.bosch.ebike.diagnostic.feature.serviceinspection.data;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0004\u0005J\b\u0010\u0002\u001a\u00020\u0003H&\u0082\u0001\u0002\u0006\u0007\u00a8\u0006\b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/serviceinspection/data/BikeIdentifier;",
         "",
         "asString",
         "",
         "Bes2BikeIdentifier",
         "Bes3BikeIdentifier",
         "Lcom/bosch/ebike/diagnostic/feature/serviceinspection/data/BikeIdentifier$Bes2BikeIdentifier;",
         "Lcom/bosch/ebike/diagnostic/feature/serviceinspection/data/BikeIdentifier$Bes3BikeIdentifier;",
         "bdp-feature"
   }
)
public sealed interface BikeIdentifier permits BikeIdentifier.Bes2BikeIdentifier, BikeIdentifier.Bes3BikeIdentifier {
   @NotNull
   String asString();

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\b\u0010\t\u001a\u00020\u0003H\u0016J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0014",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/serviceinspection/data/BikeIdentifier$Bes2BikeIdentifier;",
            "Lcom/bosch/ebike/diagnostic/feature/serviceinspection/data/BikeIdentifier;",
            "bduSerialNumber",
            "",
            "bduPartNumber",
            "(Ljava/lang/String;Ljava/lang/String;)V",
            "getBduPartNumber",
            "()Ljava/lang/String;",
            "getBduSerialNumber",
            "asString",
            "component1",
            "component2",
            "copy",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "",
            "toString",
            "bdp-feature"
      }
   )
   final class Bes2BikeIdentifier implements BikeIdentifier {
      @NotNull
      private final String bduSerialNumber;
      @NotNull
      private final String bduPartNumber;

      public Bes2BikeIdentifier(@NotNull String bduSerialNumber, @NotNull String bduPartNumber) {
         super();
         Intrinsics.checkNotNullParameter(bduSerialNumber, "bduSerialNumber");
         Intrinsics.checkNotNullParameter(bduPartNumber, "bduPartNumber");
         this.bduSerialNumber = bduSerialNumber;
         this.bduPartNumber = bduPartNumber;
      }

      @NotNull
      public final String getBduSerialNumber() {
         return this.bduSerialNumber;
      }

      @NotNull
      public final String getBduPartNumber() {
         return this.bduPartNumber;
      }

      @NotNull
      @Override
      public String asString() {
         return this.bduSerialNumber + this.bduPartNumber;
      }

      @NotNull
      public final String component1() {
         return this.bduSerialNumber;
      }

      @NotNull
      public final String component2() {
         return this.bduPartNumber;
      }

      @NotNull
      public final BikeIdentifier.Bes2BikeIdentifier copy(@NotNull String bduSerialNumber, @NotNull String bduPartNumber) {
         Intrinsics.checkNotNullParameter(bduSerialNumber, "bduSerialNumber");
         Intrinsics.checkNotNullParameter(bduPartNumber, "bduPartNumber");
         return new BikeIdentifier.Bes2BikeIdentifier(bduSerialNumber, bduPartNumber);
      }

      public static BikeIdentifier.Bes2BikeIdentifier copy$default(BikeIdentifier.Bes2BikeIdentifier this$0, String bduSerialNumber, String bduPartNumber, int mask, Object marker) {
         if ((mask & 1) != 0) {
            bduSerialNumber = this$0.bduSerialNumber;
         }

         if ((mask & 2) != 0) {
            bduPartNumber = this$0.bduPartNumber;
         }

         return this$0.copy(bduSerialNumber, bduPartNumber);
      }

      @NotNull
      @Override
      public String toString() {
         return "Bes2BikeIdentifier(bduSerialNumber=" + this.bduSerialNumber + ", bduPartNumber=" + this.bduPartNumber + ")";
      }

      @Override
      public int hashCode() {
         int result = this.bduSerialNumber.hashCode();
         return result * 31 + this.bduPartNumber.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof BikeIdentifier.Bes2BikeIdentifier otherBes2BikeIdentifier)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.bduSerialNumber, otherBes2BikeIdentifier.bduSerialNumber) ? false : Intrinsics.areEqual(this.bduPartNumber, otherBes2BikeIdentifier.bduPartNumber);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\bH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0012",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/serviceinspection/data/BikeIdentifier$Bes3BikeIdentifier;",
            "Lcom/bosch/ebike/diagnostic/feature/serviceinspection/data/BikeIdentifier;",
            "sessionId",
            "Ljava/util/UUID;",
            "(Ljava/util/UUID;)V",
            "getSessionId",
            "()Ljava/util/UUID;",
            "asString",
            "",
            "component1",
            "copy",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "",
            "toString",
            "bdp-feature"
      }
   )
   final class Bes3BikeIdentifier implements BikeIdentifier {
      @NotNull
      private final UUID sessionId;

      public Bes3BikeIdentifier(@NotNull UUID sessionId) {
         super();
         Intrinsics.checkNotNullParameter(sessionId, "sessionId");
         this.sessionId = sessionId;
      }

      @NotNull
      public final UUID getSessionId() {
         return this.sessionId;
      }

      @NotNull
      @Override
      public String asString() {
         String sessionIdString = this.sessionId.toString();
         Intrinsics.checkNotNullExpressionValue(sessionIdString, "sessionId.toString()");
         return sessionIdString;
      }

      @NotNull
      public final UUID component1() {
         return this.sessionId;
      }

      @NotNull
      public final BikeIdentifier.Bes3BikeIdentifier copy(@NotNull UUID sessionId) {
         Intrinsics.checkNotNullParameter(sessionId, "sessionId");
         return new BikeIdentifier.Bes3BikeIdentifier(sessionId);
      }

      public static BikeIdentifier.Bes3BikeIdentifier copy$default(BikeIdentifier.Bes3BikeIdentifier this$0, UUID sessionId, int mask, Object marker) {
         if ((mask & 1) != 0) {
            sessionId = this$0.sessionId;
         }

         return this$0.copy(sessionId);
      }

      @NotNull
      @Override
      public String toString() {
         return "Bes3BikeIdentifier(sessionId=" + this.sessionId + ")";
      }

      @Override
      public int hashCode() {
         return this.sessionId.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof BikeIdentifier.Bes3BikeIdentifier otherBes3BikeIdentifier) ? false : Intrinsics.areEqual(this.sessionId, otherBes3BikeIdentifier.sessionId);
         }
      }
   }
}
