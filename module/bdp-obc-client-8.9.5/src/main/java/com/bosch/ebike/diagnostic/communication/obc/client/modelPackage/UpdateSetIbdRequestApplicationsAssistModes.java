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
   d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJ.\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0006\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0018",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetIbdRequestApplicationsAssistModes;",
         "",
         "id",
         "",
         "version",
         "",
         "isActive",
         "",
         "(Ljava/lang/String;ILjava/lang/Boolean;)V",
         "getId",
         "()Ljava/lang/String;",
         "()Ljava/lang/Boolean;",
         "Ljava/lang/Boolean;",
         "getVersion",
         "()I",
         "component1",
         "component2",
         "component3",
         "copy",
         "(Ljava/lang/String;ILjava/lang/Boolean;)Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetIbdRequestApplicationsAssistModes;",
         "equals",
         "other",
         "hashCode",
         "toString",
         "bdp-obc-client"
   }
)
public final class UpdateSetIbdRequestApplicationsAssistModes {
   @NotNull
   private final String id;
   private final int version;
   @Nullable
   private final Boolean isActive;

   public UpdateSetIbdRequestApplicationsAssistModes(
      @Json(name = "id") @NotNull String id, @Json(name = "version") int version, @Json(name = "isActive") @Nullable Boolean isActive
   ) {
      super();
      Intrinsics.checkNotNullParameter(id, "id");
      this.id = id;
      this.version = version;
      this.isActive = isActive;
   }

   public UpdateSetIbdRequestApplicationsAssistModes(String id, int version, Boolean isActive, int mask, DefaultConstructorMarker marker) {
      this(
         id,
         version,
         (Boolean)((mask & 4) != 0 ? null : isActive)
      );
   }

   @NotNull
   public final String getId() {
      return this.id;
   }

   public final int getVersion() {
      return this.version;
   }

   @Nullable
   public final Boolean isActive() {
      return this.isActive;
   }

   @NotNull
   public final String component1() {
      return this.id;
   }

   public final int component2() {
      return this.version;
   }

   @Nullable
   public final Boolean component3() {
      return this.isActive;
   }

   @NotNull
   public final UpdateSetIbdRequestApplicationsAssistModes copy(
      @Json(name = "id") @NotNull String id, @Json(name = "version") int version, @Json(name = "isActive") @Nullable Boolean isActive
   ) {
      Intrinsics.checkNotNullParameter(id, "id");
      return new UpdateSetIbdRequestApplicationsAssistModes(id, version, isActive);
   }

   public static UpdateSetIbdRequestApplicationsAssistModes copy$default(
      UpdateSetIbdRequestApplicationsAssistModes self, String id, int version, Boolean isActive, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         id = self.id;
      }

      if ((mask & 2) != 0) {
         version = self.version;
      }

      if ((mask & 4) != 0) {
         isActive = self.isActive;
      }

      return self.copy(id, version, isActive);
   }

   @NotNull
   @Override
   public String toString() {
      return "UpdateSetIbdRequestApplicationsAssistModes(id=" + this.id + ", version=" + this.version + ", isActive=" + this.isActive + ")";
   }

   @Override
   public int hashCode() {
      int result = this.id.hashCode();
      result = result * 31 + Integer.hashCode(this.version);
      return result * 31 + (this.isActive == null ? 0 : this.isActive.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof UpdateSetIbdRequestApplicationsAssistModes otherUpdateSetIbdRequestApplicationsAssistModes)) {
         return false;
      } else if (!Intrinsics.areEqual(this.id, otherUpdateSetIbdRequestApplicationsAssistModes.id)) {
         return false;
      } else {
         return this.version != otherUpdateSetIbdRequestApplicationsAssistModes.version
            ? false
            : Intrinsics.areEqual(this.isActive, otherUpdateSetIbdRequestApplicationsAssistModes.isActive);
      }
   }
}
