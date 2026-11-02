package com.bosch.ebike.diagnostic.communication.obc.kms.modelPackage;

import com.squareup.moshi.Json;
import java.io.File;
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
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0010\b\u0003\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0005J\u0011\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u00c6\u0003J\u001b\u0010\t\u001a\u00020\u00002\u0010\b\u0003\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0011",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/InlineResponse2001;",
         "",
         "propertyKeys",
         "",
         "Ljava/io/File;",
         "(Ljava/util/List;)V",
         "getPropertyKeys",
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
         "bdp-obc-kms-client"
   }
)
public final class InlineResponse2001 {
   @Nullable
   private final List<File> propertyKeys;

   public InlineResponse2001(@Json(name = "keys") @Nullable List<? extends File> propertyKeys) {
      this.propertyKeys = (List)propertyKeys;
   }

   public InlineResponse2001(List propertyKeys, int mask, DefaultConstructorMarker marker) {
      this(((mask & 1) != 0 ? null : propertyKeys));
   }

   @Nullable
   public final List<File> getPropertyKeys() {
      return this.propertyKeys;
   }

   @Nullable
   public final List<File> component1() {
      return this.propertyKeys;
   }

   @NotNull
   public final InlineResponse2001 copy(@Json(name = "keys") @Nullable List<? extends File> propertyKeys) {
      return new InlineResponse2001(propertyKeys);
   }

   public static InlineResponse2001 copy$default(InlineResponse2001 self, List propertyKeys, int mask, Object marker) {
      if ((mask & 1) != 0) {
         propertyKeys = self.propertyKeys;
      }

      return self.copy(propertyKeys);
   }

   @NotNull
   @Override
   public String toString() {
      return "InlineResponse2001(propertyKeys=" + this.propertyKeys + ")";
   }

   @Override
   public int hashCode() {
      return this.propertyKeys == null ? 0 : this.propertyKeys.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else {
         return !(other instanceof InlineResponse2001 otherInlineResponse2001) ? false : Intrinsics.areEqual(this.propertyKeys, otherInlineResponse2001.propertyKeys);
      }
   }

   public InlineResponse2001() {
      this(null, 1, null);
   }
}
