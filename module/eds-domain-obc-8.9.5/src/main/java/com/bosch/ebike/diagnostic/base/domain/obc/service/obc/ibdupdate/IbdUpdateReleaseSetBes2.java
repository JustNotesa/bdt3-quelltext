package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdUpdateReleaseSet;
import com.vdurmont.semver4j.Semver;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t\u00a2\u0006\u0002\u0010\rJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0007H\u00c6\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u00c6\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\tH\u00c6\u0003JI\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tH\u00c6\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u00d6\u0003J\t\u0010!\u001a\u00020\"H\u00d6\u0001J\t\u0010#\u001a\u00020\u0005H\u00d6\u0001R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006$",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/IbdUpdateReleaseSetBes2;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdUpdateReleaseSet;",
         "id",
         "Ljava/util/UUID;",
         "name",
         "",
         "minimumBdpVersion",
         "Lcom/vdurmont/semver4j/Semver;",
         "componentUpdates",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2ComponentFirmware;",
         "duApplications",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2DuApplication;",
         "(Ljava/util/UUID;Ljava/lang/String;Lcom/vdurmont/semver4j/Semver;Ljava/util/List;Ljava/util/List;)V",
         "getComponentUpdates",
         "()Ljava/util/List;",
         "getDuApplications",
         "getId",
         "()Ljava/util/UUID;",
         "getMinimumBdpVersion",
         "()Lcom/vdurmont/semver4j/Semver;",
         "getName",
         "()Ljava/lang/String;",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "copy",
         "equals",
         "",
         "other",
         "",
         "hashCode",
         "",
         "toString",
         "eds-domain-obc"
   }
)
public final class IbdUpdateReleaseSetBes2 implements IbdUpdateReleaseSet {
   @Nullable
   private final UUID id;
   @NotNull
   private final String name;
   @NotNull
   private final Semver minimumBdpVersion;
   @NotNull
   private final List<Bes2ComponentFirmware> componentUpdates;
   @NotNull
   private final List<Bes2DuApplication> duApplications;

   public IbdUpdateReleaseSetBes2(
      @Nullable UUID id,
      @NotNull String name,
      @NotNull Semver minimumBdpVersion,
      @NotNull List<Bes2ComponentFirmware> componentUpdates,
      @NotNull List<Bes2DuApplication> duApplications
   ) {
      super();
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(minimumBdpVersion, "minimumBdpVersion");
      Intrinsics.checkNotNullParameter(componentUpdates, "componentUpdates");
      Intrinsics.checkNotNullParameter(duApplications, "duApplications");
      this.id = id;
      this.name = name;
      this.minimumBdpVersion = minimumBdpVersion;
      this.componentUpdates = componentUpdates;
      this.duApplications = duApplications;
   }

   @Nullable
   @Override
   public UUID getId() {
      return this.id;
   }

   @NotNull
   @Override
   public String getName() {
      return this.name;
   }

   @NotNull
   @Override
   public Semver getMinimumBdpVersion() {
      return this.minimumBdpVersion;
   }

   @NotNull
   public final List<Bes2ComponentFirmware> getComponentUpdates() {
      return this.componentUpdates;
   }

   @NotNull
   public final List<Bes2DuApplication> getDuApplications() {
      return this.duApplications;
   }

   @Nullable
   public final UUID component1() {
      return this.getId();
   }

   @NotNull
   public final String component2() {
      return this.getName();
   }

   @NotNull
   public final Semver component3() {
      return this.getMinimumBdpVersion();
   }

   @NotNull
   public final List<Bes2ComponentFirmware> component4() {
      return this.componentUpdates;
   }

   @NotNull
   public final List<Bes2DuApplication> component5() {
      return this.duApplications;
   }

   @NotNull
   public final IbdUpdateReleaseSetBes2 copy(
      @Nullable UUID id,
      @NotNull String name,
      @NotNull Semver minimumBdpVersion,
      @NotNull List<Bes2ComponentFirmware> componentUpdates,
      @NotNull List<Bes2DuApplication> duApplications
   ) {
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(minimumBdpVersion, "minimumBdpVersion");
      Intrinsics.checkNotNullParameter(componentUpdates, "componentUpdates");
      Intrinsics.checkNotNullParameter(duApplications, "duApplications");
      return new IbdUpdateReleaseSetBes2(id, name, minimumBdpVersion, componentUpdates, duApplications);
   }

   public static IbdUpdateReleaseSetBes2 copy$default(
      IbdUpdateReleaseSetBes2 var0, UUID var1, String var2, Semver var3, List var4, List var5, int var6, Object var7
   ) {
      if ((var6 & 1) != 0) {
         var1 = var0.getId();
      }

      if ((var6 & 2) != 0) {
         var2 = var0.getName();
      }

      if ((var6 & 4) != 0) {
         var3 = var0.getMinimumBdpVersion();
      }

      if ((var6 & 8) != 0) {
         var4 = var0.componentUpdates;
      }

      if ((var6 & 16) != 0) {
         var5 = var0.duApplications;
      }

      return var0.copy(var1, var2, var3, var4, var5);
   }

   @NotNull
   @Override
   public String toString() {
      return "IbdUpdateReleaseSetBes2(id="
         + this.getId()
         + ", name="
         + this.getName()
         + ", minimumBdpVersion="
         + this.getMinimumBdpVersion()
         + ", componentUpdates="
         + this.componentUpdates
         + ", duApplications="
         + this.duApplications
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.getId() == null ? 0 : this.getId().hashCode();
      result = result * 31 + this.getName().hashCode();
      result = result * 31 + this.getMinimumBdpVersion().hashCode();
      result = result * 31 + this.componentUpdates.hashCode();
      return result * 31 + this.duApplications.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof IbdUpdateReleaseSetBes2 var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.getId(), var2.getId())) {
         return false;
      } else if (!Intrinsics.areEqual(this.getName(), var2.getName())) {
         return false;
      } else if (!Intrinsics.areEqual(this.getMinimumBdpVersion(), var2.getMinimumBdpVersion())) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.componentUpdates, var2.componentUpdates) ? false : Intrinsics.areEqual(this.duApplications, var2.duApplications);
      }
   }
}
