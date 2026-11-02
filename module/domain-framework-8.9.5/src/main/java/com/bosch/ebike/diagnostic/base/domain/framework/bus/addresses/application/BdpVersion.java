package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application;

import com.bosch.ebike.diagnostic.base.domain.framework.util.FileSystemArtifact;
import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.Event;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration;
import com.vdurmont.semver4j.Semver;
import java.net.URI;
import java.util.function.DoubleConsumer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0004\u0007\b\t\nB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u000b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "()V",
         "address",
         "Ljava/net/URI;",
         "getAddress",
         "()Ljava/net/URI;",
         "ArtifactRequest",
         "Events",
         "LatestBdpVersionInfo",
         "Methods",
         "domain-framework"
   }
)
public final class BdpVersion extends AddressBook {
   @NotNull
   public static final BdpVersion INSTANCE = new BdpVersion();
   @NotNull
   private static final URI address = uri$init("/BdpVersion/");

   private BdpVersion() {
   }

   @NotNull
   @Override
   public URI getAddress() {
      return address;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0001H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\bH\u00c6\u0003J\t\u0010\u001a\u001a\u00020\nH\u00c6\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u00c6\u0001J\u0013\u0010\u001c\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J\t\u0010 \u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015\u00a8\u0006!",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$ArtifactRequest;",
            "",
            "locale",
            "",
            "roleIdentifier",
            "bikeGeneration",
            "Lcom/bosch/ebike/diagnostic/common/common/data/BikeGeneration;",
            "updatesAllowed",
            "",
            "onProgress",
            "Ljava/util/function/DoubleConsumer;",
            "(Ljava/lang/String;Ljava/lang/Object;Lcom/bosch/ebike/diagnostic/common/common/data/BikeGeneration;ZLjava/util/function/DoubleConsumer;)V",
            "getBikeGeneration",
            "()Lcom/bosch/ebike/diagnostic/common/common/data/BikeGeneration;",
            "getLocale",
            "()Ljava/lang/String;",
            "getOnProgress",
            "()Ljava/util/function/DoubleConsumer;",
            "getRoleIdentifier",
            "()Ljava/lang/Object;",
            "getUpdatesAllowed",
            "()Z",
            "component1",
            "component2",
            "component3",
            "component4",
            "component5",
            "copy",
            "equals",
            "other",
            "hashCode",
            "",
            "toString",
            "domain-framework"
      }
   )
   public static final class ArtifactRequest {
      @NotNull
      private final String locale;
      @NotNull
      private final Object roleIdentifier;
      @NotNull
      private final BikeGeneration bikeGeneration;
      private final boolean updatesAllowed;
      @NotNull
      private final DoubleConsumer onProgress;

      public ArtifactRequest(
         @NotNull String locale,
         @NotNull Object roleIdentifier,
         @NotNull BikeGeneration bikeGeneration,
         boolean updatesAllowed,
         @NotNull DoubleConsumer onProgress
      ) {
         super();
         Intrinsics.checkNotNullParameter(locale, "locale");
         Intrinsics.checkNotNullParameter(roleIdentifier, "roleIdentifier");
         Intrinsics.checkNotNullParameter(bikeGeneration, "bikeGeneration");
         Intrinsics.checkNotNullParameter(onProgress, "onProgress");
         this.locale = locale;
         this.roleIdentifier = roleIdentifier;
         this.bikeGeneration = bikeGeneration;
         this.updatesAllowed = updatesAllowed;
         this.onProgress = onProgress;
      }

      @NotNull
      public final String getLocale() {
         return this.locale;
      }

      @NotNull
      public final Object getRoleIdentifier() {
         return this.roleIdentifier;
      }

      @NotNull
      public final BikeGeneration getBikeGeneration() {
         return this.bikeGeneration;
      }

      public final boolean getUpdatesAllowed() {
         return this.updatesAllowed;
      }

      @NotNull
      public final DoubleConsumer getOnProgress() {
         return this.onProgress;
      }

      @NotNull
      public final String component1() {
         return this.locale;
      }

      @NotNull
      public final Object component2() {
         return this.roleIdentifier;
      }

      @NotNull
      public final BikeGeneration component3() {
         return this.bikeGeneration;
      }

      public final boolean component4() {
         return this.updatesAllowed;
      }

      @NotNull
      public final DoubleConsumer component5() {
         return this.onProgress;
      }

      @NotNull
      public final BdpVersion.ArtifactRequest copy(
         @NotNull String locale,
         @NotNull Object roleIdentifier,
         @NotNull BikeGeneration bikeGeneration,
         boolean updatesAllowed,
         @NotNull DoubleConsumer onProgress
      ) {
         Intrinsics.checkNotNullParameter(locale, "locale");
         Intrinsics.checkNotNullParameter(roleIdentifier, "roleIdentifier");
         Intrinsics.checkNotNullParameter(bikeGeneration, "bikeGeneration");
         Intrinsics.checkNotNullParameter(onProgress, "onProgress");
         return new BdpVersion.ArtifactRequest(locale, roleIdentifier, bikeGeneration, updatesAllowed, onProgress);
      }

      public static BdpVersion.ArtifactRequest copy$default(
         BdpVersion.ArtifactRequest this$0, String locale, Object roleIdentifier, BikeGeneration bikeGeneration, boolean updatesAllowed, DoubleConsumer onProgress, int mask, Object marker
      ) {
         if ((mask & 1) != 0) {
            locale = this$0.locale;
         }

         if ((mask & 2) != 0) {
            roleIdentifier = this$0.roleIdentifier;
         }

         if ((mask & 4) != 0) {
            bikeGeneration = this$0.bikeGeneration;
         }

         if ((mask & 8) != 0) {
            updatesAllowed = this$0.updatesAllowed;
         }

         if ((mask & 16) != 0) {
            onProgress = this$0.onProgress;
         }

         return this$0.copy(locale, roleIdentifier, bikeGeneration, updatesAllowed, onProgress);
      }

      @NotNull
      @Override
      public String toString() {
         return "ArtifactRequest(locale="
            + this.locale
            + ", roleIdentifier="
            + this.roleIdentifier
            + ", bikeGeneration="
            + this.bikeGeneration
            + ", updatesAllowed="
            + this.updatesAllowed
            + ", onProgress="
            + this.onProgress
            + ")";
      }

      @Override
      public int hashCode() {
         int result = this.locale.hashCode();
         result = result * 31 + this.roleIdentifier.hashCode();
         result = result * 31 + this.bikeGeneration.hashCode();
         int resultTimes31 = result * 31;
         byte updatesAllowedFlag = (byte)(this.updatesAllowed ? 1 : 0);
         if (this.updatesAllowed) {
            updatesAllowedFlag = 1;
         }

         result = resultTimes31 + updatesAllowedFlag;
         return result * 31 + this.onProgress.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof BdpVersion.ArtifactRequest otherRequest)) {
            return false;
         } else if (!Intrinsics.areEqual(this.locale, otherRequest.locale)) {
            return false;
         } else if (!Intrinsics.areEqual(this.roleIdentifier, otherRequest.roleIdentifier)) {
            return false;
         } else if (this.bikeGeneration != otherRequest.bikeGeneration) {
            return false;
         } else {
            return this.updatesAllowed != otherRequest.updatesAllowed ? false : Intrinsics.areEqual(this.onProgress, otherRequest.onProgress);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001\u0004B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0003\u0082\u0001\u0001\u0005\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$Events;",
            "PayloadType",
            "Lcom/bosch/ebike/diagnostic/common/bus/Event;",
            "()V",
            "IssuesVersionUpdated",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$Events$IssuesVersionUpdated;",
            "domain-framework"
      }
   )
   public abstract static sealed class Events<PayloadType> extends Event<PayloadType> permits BdpVersion.Events.IssuesVersionUpdated {
      private Events() {
      }

      public Events(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$Events$IssuesVersionUpdated;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$Events;",
               "Lcom/vdurmont/semver4j/Semver;",
               "()V",
               "domain-framework"
         }
      )
      public static final class IssuesVersionUpdated extends BdpVersion.Events<Semver> {
         @NotNull
         public static final BdpVersion.Events.IssuesVersionUpdated INSTANCE = new BdpVersion.Events.IssuesVersionUpdated();

         private IssuesVersionUpdated() {
            super(null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\bH\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0006H\u00c6\u0003J;\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u001d\u001a\u00020\u00142\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001f\u001a\u00020 H\u00d6\u0001J\t\u0010!\u001a\u00020\"H\u00d6\u0001R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\u0013\u001a\u00020\u00148F\u00a2\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006#",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$LatestBdpVersionInfo;",
            "",
            "installedVersion",
            "Lcom/vdurmont/semver4j/Semver;",
            "latestVersion",
            "downloadUrl",
            "Ljava/net/URI;",
            "downloadSize",
            "",
            "releaseNotesUrl",
            "(Lcom/vdurmont/semver4j/Semver;Lcom/vdurmont/semver4j/Semver;Ljava/net/URI;JLjava/net/URI;)V",
            "getDownloadSize",
            "()J",
            "getDownloadUrl",
            "()Ljava/net/URI;",
            "getInstalledVersion",
            "()Lcom/vdurmont/semver4j/Semver;",
            "getLatestVersion",
            "getReleaseNotesUrl",
            "updateAvailable",
            "",
            "getUpdateAvailable",
            "()Z",
            "component1",
            "component2",
            "component3",
            "component4",
            "component5",
            "copy",
            "equals",
            "other",
            "hashCode",
            "",
            "toString",
            "",
            "domain-framework"
      }
   )
   public static final class LatestBdpVersionInfo {
      @NotNull
      private final Semver installedVersion;
      @NotNull
      private final Semver latestVersion;
      @NotNull
      private final URI downloadUrl;
      private final long downloadSize;
      @NotNull
      private final URI releaseNotesUrl;

      public LatestBdpVersionInfo(
         @NotNull Semver installedVersion, @NotNull Semver latestVersion, @NotNull URI downloadUrl, long downloadSize, @NotNull URI releaseNotesUrl
      ) {
         super();
         Intrinsics.checkNotNullParameter(installedVersion, "installedVersion");
         Intrinsics.checkNotNullParameter(latestVersion, "latestVersion");
         Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
         Intrinsics.checkNotNullParameter(releaseNotesUrl, "releaseNotesUrl");
         this.installedVersion = installedVersion;
         this.latestVersion = latestVersion;
         this.downloadUrl = downloadUrl;
         this.downloadSize = downloadSize;
         this.releaseNotesUrl = releaseNotesUrl;
      }

      @NotNull
      public final Semver getInstalledVersion() {
         return this.installedVersion;
      }

      @NotNull
      public final Semver getLatestVersion() {
         return this.latestVersion;
      }

      @NotNull
      public final URI getDownloadUrl() {
         return this.downloadUrl;
      }

      public final long getDownloadSize() {
         return this.downloadSize;
      }

      @NotNull
      public final URI getReleaseNotesUrl() {
         return this.releaseNotesUrl;
      }

      public final boolean getUpdateAvailable() {
         return this.installedVersion.isLowerThan(this.latestVersion);
      }

      @NotNull
      public final Semver component1() {
         return this.installedVersion;
      }

      @NotNull
      public final Semver component2() {
         return this.latestVersion;
      }

      @NotNull
      public final URI component3() {
         return this.downloadUrl;
      }

      public final long component4() {
         return this.downloadSize;
      }

      @NotNull
      public final URI component5() {
         return this.releaseNotesUrl;
      }

      @NotNull
      public final BdpVersion.LatestBdpVersionInfo copy(
         @NotNull Semver installedVersion, @NotNull Semver latestVersion, @NotNull URI downloadUrl, long downloadSize, @NotNull URI releaseNotesUrl
      ) {
         Intrinsics.checkNotNullParameter(installedVersion, "installedVersion");
         Intrinsics.checkNotNullParameter(latestVersion, "latestVersion");
         Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
         Intrinsics.checkNotNullParameter(releaseNotesUrl, "releaseNotesUrl");
         return new BdpVersion.LatestBdpVersionInfo(installedVersion, latestVersion, downloadUrl, downloadSize, releaseNotesUrl);
      }

      public static BdpVersion.LatestBdpVersionInfo copy$default(
         BdpVersion.LatestBdpVersionInfo this$0, Semver installedVersion, Semver latestVersion, URI downloadUrl, long downloadSize, URI releaseNotesUrl, int mask, Object marker
      ) {
         if ((mask & 1) != 0) {
            installedVersion = this$0.installedVersion;
         }

         if ((mask & 2) != 0) {
            latestVersion = this$0.latestVersion;
         }

         if ((mask & 4) != 0) {
            downloadUrl = this$0.downloadUrl;
         }

         if ((mask & 8) != 0) {
            downloadSize = this$0.downloadSize;
         }

         if ((mask & 16) != 0) {
            releaseNotesUrl = this$0.releaseNotesUrl;
         }

         return this$0.copy(installedVersion, latestVersion, downloadUrl, downloadSize, releaseNotesUrl);
      }

      @NotNull
      @Override
      public String toString() {
         return "LatestBdpVersionInfo(installedVersion="
            + this.installedVersion
            + ", latestVersion="
            + this.latestVersion
            + ", downloadUrl="
            + this.downloadUrl
            + ", downloadSize="
            + this.downloadSize
            + ", releaseNotesUrl="
            + this.releaseNotesUrl
            + ")";
      }

      @Override
      public int hashCode() {
         int result = this.installedVersion.hashCode();
         result = result * 31 + this.latestVersion.hashCode();
         result = result * 31 + this.downloadUrl.hashCode();
         result = result * 31 + Long.hashCode(this.downloadSize);
         return result * 31 + this.releaseNotesUrl.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof BdpVersion.LatestBdpVersionInfo otherInfo)) {
            return false;
         } else if (!Intrinsics.areEqual(this.installedVersion, otherInfo.installedVersion)) {
            return false;
         } else if (!Intrinsics.areEqual(this.latestVersion, otherInfo.latestVersion)) {
            return false;
         } else if (!Intrinsics.areEqual(this.downloadUrl, otherInfo.downloadUrl)) {
            return false;
         } else {
            return this.downloadSize != otherInfo.downloadSize ? false : Intrinsics.areEqual(this.releaseNotesUrl, otherInfo.releaseNotesUrl);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000:\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003:\b\t\n\u000b\f\r\u000e\u000f\u0010B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\b\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u00a8\u0006\u0019",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$Methods;",
            "ArgType",
            "RetType",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "GetCurrentBdpBaseVersion",
            "GetCurrentBdpVersion",
            "GetCurrentIssueDetailsVersion",
            "GetIssueOverview",
            "GetIssues",
            "GetLatestBdpVersionInfo",
            "GetLatestVersionInfo",
            "GetUserManual",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$Methods$GetCurrentBdpBaseVersion;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$Methods$GetCurrentBdpVersion;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$Methods$GetCurrentIssueDetailsVersion;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$Methods$GetIssueOverview;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$Methods$GetIssues;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$Methods$GetLatestBdpVersionInfo;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$Methods$GetLatestVersionInfo;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$Methods$GetUserManual;",
            "domain-framework"
      }
   )
   public abstract static sealed class Methods<ArgType, RetType>
      extends Method<ArgType, RetType>
      permits BdpVersion.Methods.GetCurrentBdpBaseVersion,
      BdpVersion.Methods.GetCurrentBdpVersion,
      BdpVersion.Methods.GetCurrentIssueDetailsVersion,
      BdpVersion.Methods.GetIssueOverview,
      BdpVersion.Methods.GetIssues,
      BdpVersion.Methods.GetLatestBdpVersionInfo,
      BdpVersion.Methods.GetLatestVersionInfo,
      BdpVersion.Methods.GetUserManual {
      @NotNull
      private final URI baseAddress = BdpVersion.INSTANCE.getAddress();

      private Methods() {
      }

      @NotNull
      @Override
      public URI getBaseAddress() {
         return this.baseAddress;
      }

      public Methods(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$Methods$GetCurrentBdpBaseVersion;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$Methods;",
               "",
               "Lcom/vdurmont/semver4j/Semver;",
               "()V",
               "domain-framework"
         }
      )
      public static final class GetCurrentBdpBaseVersion extends BdpVersion.Methods<Unit, Semver> {
         @NotNull
         public static final BdpVersion.Methods.GetCurrentBdpBaseVersion INSTANCE = new BdpVersion.Methods.GetCurrentBdpBaseVersion();

         private GetCurrentBdpBaseVersion() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$Methods$GetCurrentBdpVersion;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$Methods;",
               "",
               "Lcom/vdurmont/semver4j/Semver;",
               "()V",
               "domain-framework"
         }
      )
      public static final class GetCurrentBdpVersion extends BdpVersion.Methods<Unit, Semver> {
         @NotNull
         public static final BdpVersion.Methods.GetCurrentBdpVersion INSTANCE = new BdpVersion.Methods.GetCurrentBdpVersion();

         private GetCurrentBdpVersion() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$Methods$GetCurrentIssueDetailsVersion;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$Methods;",
               "",
               "Lcom/vdurmont/semver4j/Semver;",
               "()V",
               "domain-framework"
         }
      )
      public static final class GetCurrentIssueDetailsVersion extends BdpVersion.Methods<Unit, Semver> {
         @NotNull
         public static final BdpVersion.Methods.GetCurrentIssueDetailsVersion INSTANCE = new BdpVersion.Methods.GetCurrentIssueDetailsVersion();

         private GetCurrentIssueDetailsVersion() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$Methods$GetIssueOverview;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$Methods;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$ArtifactRequest;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/util/FileSystemArtifact;",
               "()V",
               "domain-framework"
         }
      )
      public static final class GetIssueOverview extends BdpVersion.Methods<BdpVersion.ArtifactRequest, FileSystemArtifact> {
         @NotNull
         public static final BdpVersion.Methods.GetIssueOverview INSTANCE = new BdpVersion.Methods.GetIssueOverview();

         private GetIssueOverview() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$Methods$GetIssues;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$Methods;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$ArtifactRequest;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/util/FileSystemArtifact;",
               "()V",
               "domain-framework"
         }
      )
      public static final class GetIssues extends BdpVersion.Methods<BdpVersion.ArtifactRequest, FileSystemArtifact> {
         @NotNull
         public static final BdpVersion.Methods.GetIssues INSTANCE = new BdpVersion.Methods.GetIssues();

         private GetIssues() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$Methods$GetLatestBdpVersionInfo;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$Methods;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$LatestBdpVersionInfo;",
               "()V",
               "domain-framework"
         }
      )
      public static final class GetLatestBdpVersionInfo extends BdpVersion.Methods<Unit, BdpVersion.LatestBdpVersionInfo> {
         @NotNull
         public static final BdpVersion.Methods.GetLatestBdpVersionInfo INSTANCE = new BdpVersion.Methods.GetLatestBdpVersionInfo();

         private GetLatestBdpVersionInfo() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$Methods$GetLatestVersionInfo;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$Methods;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpUpdateResponseV2;",
               "()V",
               "domain-framework"
         }
      )
      public static final class GetLatestVersionInfo extends BdpVersion.Methods<Boolean, BdpUpdateResponseV2> {
         @NotNull
         public static final BdpVersion.Methods.GetLatestVersionInfo INSTANCE = new BdpVersion.Methods.GetLatestVersionInfo();

         private GetLatestVersionInfo() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$Methods$GetUserManual;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$Methods;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/BdpVersion$ArtifactRequest;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/util/FileSystemArtifact;",
               "()V",
               "domain-framework"
         }
      )
      public static final class GetUserManual extends BdpVersion.Methods<BdpVersion.ArtifactRequest, FileSystemArtifact> {
         @NotNull
         public static final BdpVersion.Methods.GetUserManual INSTANCE = new BdpVersion.Methods.GetUserManual();

         private GetUserManual() {
            super(null);
         }
      }
   }

   // Kotlin kennt keine geprüften Ausnahmen: new URI(...) wirft URISyntaxException unverändert weiter (sneakyThrow)
   private static java.net.URI uri$init(String uri) {
      try {
         return new java.net.URI(uri);
      } catch (java.net.URISyntaxException e) {
         throw uri$sneakyThrow(e);
      }
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E uri$sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }
}
