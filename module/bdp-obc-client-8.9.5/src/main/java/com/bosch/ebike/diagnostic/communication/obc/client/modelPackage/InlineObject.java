package com.bosch.ebike.diagnostic.communication.obc.client.modelPackage;

import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0010\b\u0003\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\u0011\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003H\u00c6\u0003J\u001b\u0010\b\u001a\u00020\u00002\u0010\b\u0003\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\f\u001a\u00020\rH\u00d6\u0001J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/InlineObject;",
         "",
         "producedBikes",
         "",
         "(Ljava/util/List;)V",
         "getProducedBikes",
         "()Ljava/util/List;",
         "component1",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "bdp-obc-client"
   }
)
public final class InlineObject {
   @Nullable
   private final List<Object> producedBikes;

   public InlineObject(@Json(name = "producedBikes") @Nullable List<? extends Object> producedBikes) {
      this.producedBikes = (List)producedBikes;
   }

   public InlineObject(List producedBikes, int mask, DefaultConstructorMarker marker) {
      this(
         (List)((mask & 1) != 0 ? null : producedBikes)
      );
   }

   @Nullable
   public final List<Object> getProducedBikes() {
      return this.producedBikes;
   }

   @Nullable
   public final List<Object> component1() {
      return this.producedBikes;
   }

   @NotNull
   public final InlineObject copy(@Json(name = "producedBikes") @Nullable List<? extends Object> producedBikes) {
      return new InlineObject(producedBikes);
   }

   public static InlineObject copy$default(InlineObject self, List producedBikes, int mask, Object marker) {
      if ((mask & 1) != 0) {
         producedBikes = self.producedBikes;
      }

      return self.copy(producedBikes);
   }

   @NotNull
   @Override
   public String toString() {
      return "InlineObject(producedBikes=" + this.producedBikes + ")";
   }

   @Override
   public int hashCode() {
      return this.producedBikes == null ? 0 : this.producedBikes.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else {
         return !(other instanceof InlineObject otherInlineObject) ? false : Intrinsics.areEqual(this.producedBikes, otherInlineObject.producedBikes);
      }
   }

   public InlineObject() {
      this(null, 1, null);
   }
}
