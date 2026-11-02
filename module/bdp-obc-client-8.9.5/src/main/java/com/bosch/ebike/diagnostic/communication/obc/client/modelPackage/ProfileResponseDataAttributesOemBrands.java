package com.bosch.ebike.diagnostic.communication.obc.client.modelPackage;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\f\u001a\u00020\rH\u00d6\u0001J\t\u0010\u000e\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u000f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ProfileResponseDataAttributesOemBrands;",
         "",
         "name",
         "",
         "(Ljava/lang/String;)V",
         "getName",
         "()Ljava/lang/String;",
         "component1",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "bdp-obc-client"
   }
)
public final class ProfileResponseDataAttributesOemBrands {
   @Nullable
   private final String name;

   public ProfileResponseDataAttributesOemBrands(@Json(name = "name") @Nullable String name) {
      this.name = name;
   }

   public ProfileResponseDataAttributesOemBrands(String name, int mask, DefaultConstructorMarker marker) {
      this(
         (String)((mask & 1) != 0 ? null : name)
      );
   }

   @Nullable
   public final String getName() {
      return this.name;
   }

   @Nullable
   public final String component1() {
      return this.name;
   }

   @NotNull
   public final ProfileResponseDataAttributesOemBrands copy(@Json(name = "name") @Nullable String name) {
      return new ProfileResponseDataAttributesOemBrands(name);
   }

   public static ProfileResponseDataAttributesOemBrands copy$default(
      ProfileResponseDataAttributesOemBrands self, String name, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         name = self.name;
      }

      return self.copy(name);
   }

   @NotNull
   @Override
   public String toString() {
      return "ProfileResponseDataAttributesOemBrands(name=" + this.name + ")";
   }

   @Override
   public int hashCode() {
      return this.name == null ? 0 : this.name.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else {
         return !(other instanceof ProfileResponseDataAttributesOemBrands otherProfileResponseDataAttributesOemBrands) ? false : Intrinsics.areEqual(this.name, otherProfileResponseDataAttributesOemBrands.name);
      }
   }

   public ProfileResponseDataAttributesOemBrands() {
      this(null, 1, null);
   }
}
