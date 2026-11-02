package com.bosch.ebike.diagnostic.feature.bikecommunication;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0007J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\tR\u0011\u0010\u000b\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0018",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/bikecommunication/CommunicationState;",
         "",
         "bikeConnected",
         "",
         "requestCount",
         "",
         "readingOutOther",
         "(ZIZ)V",
         "getBikeConnected",
         "()Z",
         "isConnecteButNotReadOut",
         "isConnectedAndReadOut",
         "getReadingOutOther",
         "getRequestCount",
         "()I",
         "component1",
         "component2",
         "component3",
         "copy",
         "equals",
         "other",
         "hashCode",
         "toString",
         "",
         "bdp-feature"
   }
)
public final class CommunicationState {
   private final boolean bikeConnected;
   private final int requestCount;
   private final boolean readingOutOther;

   public CommunicationState(boolean bikeConnected, int requestCount, boolean readingOutOther) {
      this.bikeConnected = bikeConnected;
      this.requestCount = requestCount;
      this.readingOutOther = readingOutOther;
   }

   public final boolean getBikeConnected() {
      return this.bikeConnected;
   }

   public final int getRequestCount() {
      return this.requestCount;
   }

   public final boolean getReadingOutOther() {
      return this.readingOutOther;
   }

   public final boolean isConnectedAndReadOut() {
      return this.bikeConnected && this.requestCount == 0 && !this.readingOutOther;
   }

   public final boolean isConnecteButNotReadOut() {
      return this.bikeConnected && (this.requestCount > 0 || this.readingOutOther);
   }

   public final boolean component1() {
      return this.bikeConnected;
   }

   public final int component2() {
      return this.requestCount;
   }

   public final boolean component3() {
      return this.readingOutOther;
   }

   @NotNull
   public final CommunicationState copy(boolean bikeConnected, int requestCount, boolean readingOutOther) {
      return new CommunicationState(bikeConnected, requestCount, readingOutOther);
   }

   public static CommunicationState copy$default(CommunicationState this$0, boolean bikeConnected, int requestCount, boolean readingOutOther, int mask, Object marker) {
      if ((mask & 1) != 0) {
         bikeConnected = this$0.bikeConnected;
      }

      if ((mask & 2) != 0) {
         requestCount = this$0.requestCount;
      }

      if ((mask & 4) != 0) {
         readingOutOther = this$0.readingOutOther;
      }

      return this$0.copy(bikeConnected, requestCount, readingOutOther);
   }

   @NotNull
   @Override
   public String toString() {
      return "CommunicationState(bikeConnected="
         + this.bikeConnected
         + ", requestCount="
         + this.requestCount
         + ", readingOutOther="
         + this.readingOutOther
         + ")";
   }

   @Override
   public int hashCode() {
      int hash = this.bikeConnected ? 1 : 0;

      int result = hash;
      result = result * 31 + Integer.hashCode(this.requestCount);
      hash = result * 31;
      byte readingOutOtherFlag = (byte)(this.readingOutOther ? 1 : 0);

      return hash + readingOutOtherFlag;
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof CommunicationState otherState)) {
         return false;
      } else if (this.bikeConnected != otherState.bikeConnected) {
         return false;
      } else {
         return this.requestCount != otherState.requestCount ? false : this.readingOutOther == otherState.readingOutOther;
      }
   }
}
