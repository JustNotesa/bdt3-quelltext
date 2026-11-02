package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc;

import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetsResponseAttributes.ReleaseState;
import java.time.OffsetDateTime;
import java.util.UUID;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/** @deprecated */
@Deprecated(message = "use IbdUpdateFacade/ReleaseInformation")
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u000bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003JE\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J\t\u0010 \u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014\u00a8\u0006!",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ReleaseInformationLegacy;",
         "",
         "id",
         "Ljava/util/UUID;",
         "name",
         "",
         "releaseState",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributes$ReleaseState;",
         "lastChangedAt",
         "Ljava/time/OffsetDateTime;",
         "bdpMinimumVersion",
         "(Ljava/util/UUID;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributes$ReleaseState;Ljava/time/OffsetDateTime;Ljava/lang/String;)V",
         "getBdpMinimumVersion",
         "()Ljava/lang/String;",
         "getId",
         "()Ljava/util/UUID;",
         "getLastChangedAt",
         "()Ljava/time/OffsetDateTime;",
         "getName",
         "getReleaseState",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributes$ReleaseState;",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "domain-framework"
   }
)
public final class ReleaseInformationLegacy {
   @Nullable
   private final UUID id;
   @Nullable
   private final String name;
   @Nullable
   private final ReleaseState releaseState;
   @Nullable
   private final OffsetDateTime lastChangedAt;
   @Nullable
   private final String bdpMinimumVersion;

   public ReleaseInformationLegacy(
      @Nullable UUID id, @Nullable String name, @Nullable ReleaseState releaseState, @Nullable OffsetDateTime lastChangedAt, @Nullable String bdpMinimumVersion
   ) {
      this.id = id;
      this.name = name;
      this.releaseState = releaseState;
      this.lastChangedAt = lastChangedAt;
      this.bdpMinimumVersion = bdpMinimumVersion;
   }

   @Nullable
   public final UUID getId() {
      return this.id;
   }

   @Nullable
   public final String getName() {
      return this.name;
   }

   @Nullable
   public final ReleaseState getReleaseState() {
      return this.releaseState;
   }

   @Nullable
   public final OffsetDateTime getLastChangedAt() {
      return this.lastChangedAt;
   }

   @Nullable
   public final String getBdpMinimumVersion() {
      return this.bdpMinimumVersion;
   }

   @Nullable
   public final UUID component1() {
      return this.id;
   }

   @Nullable
   public final String component2() {
      return this.name;
   }

   @Nullable
   public final ReleaseState component3() {
      return this.releaseState;
   }

   @Nullable
   public final OffsetDateTime component4() {
      return this.lastChangedAt;
   }

   @Nullable
   public final String component5() {
      return this.bdpMinimumVersion;
   }

   @NotNull
   public final ReleaseInformationLegacy copy(
      @Nullable UUID id, @Nullable String name, @Nullable ReleaseState releaseState, @Nullable OffsetDateTime lastChangedAt, @Nullable String bdpMinimumVersion
   ) {
      return new ReleaseInformationLegacy(id, name, releaseState, lastChangedAt, bdpMinimumVersion);
   }

   public static ReleaseInformationLegacy copy$default(
      ReleaseInformationLegacy this$0, UUID id, String name, ReleaseState releaseState, OffsetDateTime lastChangedAt, String bdpMinimumVersion, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         id = this$0.id;
      }

      if ((mask & 2) != 0) {
         name = this$0.name;
      }

      if ((mask & 4) != 0) {
         releaseState = this$0.releaseState;
      }

      if ((mask & 8) != 0) {
         lastChangedAt = this$0.lastChangedAt;
      }

      if ((mask & 16) != 0) {
         bdpMinimumVersion = this$0.bdpMinimumVersion;
      }

      return this$0.copy(id, name, releaseState, lastChangedAt, bdpMinimumVersion);
   }

   @NotNull
   @Override
   public String toString() {
      return "ReleaseInformationLegacy(id="
         + this.id
         + ", name="
         + this.name
         + ", releaseState="
         + this.releaseState
         + ", lastChangedAt="
         + this.lastChangedAt
         + ", bdpMinimumVersion="
         + this.bdpMinimumVersion
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.id == null ? 0 : this.id.hashCode();
      result = result * 31 + (this.name == null ? 0 : this.name.hashCode());
      result = result * 31 + (this.releaseState == null ? 0 : this.releaseState.hashCode());
      result = result * 31 + (this.lastChangedAt == null ? 0 : this.lastChangedAt.hashCode());
      return result * 31 + (this.bdpMinimumVersion == null ? 0 : this.bdpMinimumVersion.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ReleaseInformationLegacy otherReleaseInformationLegacy)) {
         return false;
      } else if (!Intrinsics.areEqual(this.id, otherReleaseInformationLegacy.id)) {
         return false;
      } else if (!Intrinsics.areEqual(this.name, otherReleaseInformationLegacy.name)) {
         return false;
      } else if (this.releaseState != otherReleaseInformationLegacy.releaseState) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.lastChangedAt, otherReleaseInformationLegacy.lastChangedAt) ? false : Intrinsics.areEqual(this.bdpMinimumVersion, otherReleaseInformationLegacy.bdpMinimumVersion);
      }
   }
}
