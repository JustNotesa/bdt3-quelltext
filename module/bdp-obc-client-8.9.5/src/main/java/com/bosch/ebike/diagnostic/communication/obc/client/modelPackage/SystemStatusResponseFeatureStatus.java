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
   d1 = "\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u00073456789Be\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0002\u0010\u0012J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\rH\u00c6\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0011H\u00c6\u0003Ji\u0010+\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u00c6\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010/\u001a\u000200H\u00d6\u0001J\t\u00101\u001a\u000202H\u00d6\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\"\u00a8\u0006:",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatus;",
         "",
         "downloadProductionContainer",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatus$DownloadProductionContainer;",
         "remoteConfiguration",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatus$RemoteConfiguration;",
         "individualBikeUpdate",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatus$IndividualBikeUpdate;",
         "bdpUpdate",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatus$BdpUpdate;",
         "userProfile",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatus$UserProfile;",
         "ibdLicenseManagement",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatus$IbdLicenseManagement;",
         "login",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatus$Login;",
         "configurationContainerGeneration",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatusConfigurationContainerGeneration;",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatus$DownloadProductionContainer;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatus$RemoteConfiguration;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatus$IndividualBikeUpdate;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatus$BdpUpdate;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatus$UserProfile;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatus$IbdLicenseManagement;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatus$Login;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatusConfigurationContainerGeneration;)V",
         "getBdpUpdate",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatus$BdpUpdate;",
         "getConfigurationContainerGeneration",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatusConfigurationContainerGeneration;",
         "getDownloadProductionContainer",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatus$DownloadProductionContainer;",
         "getIbdLicenseManagement",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatus$IbdLicenseManagement;",
         "getIndividualBikeUpdate",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatus$IndividualBikeUpdate;",
         "getLogin",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatus$Login;",
         "getRemoteConfiguration",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatus$RemoteConfiguration;",
         "getUserProfile",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatus$UserProfile;",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "component7",
         "component8",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "BdpUpdate",
         "DownloadProductionContainer",
         "IbdLicenseManagement",
         "IndividualBikeUpdate",
         "Login",
         "RemoteConfiguration",
         "UserProfile",
         "bdp-obc-client"
   }
)
public final class SystemStatusResponseFeatureStatus {
   @Nullable
   private final SystemStatusResponseFeatureStatus.DownloadProductionContainer downloadProductionContainer;
   @Nullable
   private final SystemStatusResponseFeatureStatus.RemoteConfiguration remoteConfiguration;
   @Nullable
   private final SystemStatusResponseFeatureStatus.IndividualBikeUpdate individualBikeUpdate;
   @Nullable
   private final SystemStatusResponseFeatureStatus.BdpUpdate bdpUpdate;
   @Nullable
   private final SystemStatusResponseFeatureStatus.UserProfile userProfile;
   @Nullable
   private final SystemStatusResponseFeatureStatus.IbdLicenseManagement ibdLicenseManagement;
   @Nullable
   private final SystemStatusResponseFeatureStatus.Login login;
   @Nullable
   private final SystemStatusResponseFeatureStatusConfigurationContainerGeneration configurationContainerGeneration;

   public SystemStatusResponseFeatureStatus(
      @Json(name = "downloadProductionContainer") @Nullable SystemStatusResponseFeatureStatus.DownloadProductionContainer downloadProductionContainer,
      @Json(name = "remoteConfiguration") @Nullable SystemStatusResponseFeatureStatus.RemoteConfiguration remoteConfiguration,
      @Json(name = "individualBikeUpdate") @Nullable SystemStatusResponseFeatureStatus.IndividualBikeUpdate individualBikeUpdate,
      @Json(name = "bdpUpdate") @Nullable SystemStatusResponseFeatureStatus.BdpUpdate bdpUpdate,
      @Json(name = "userProfile") @Nullable SystemStatusResponseFeatureStatus.UserProfile userProfile,
      @Json(name = "ibdLicenseManagement") @Nullable SystemStatusResponseFeatureStatus.IbdLicenseManagement ibdLicenseManagement,
      @Json(name = "login") @Nullable SystemStatusResponseFeatureStatus.Login login,
      @Json(name = "configurationContainerGeneration") @Nullable SystemStatusResponseFeatureStatusConfigurationContainerGeneration configurationContainerGeneration
   ) {
      this.downloadProductionContainer = downloadProductionContainer;
      this.remoteConfiguration = remoteConfiguration;
      this.individualBikeUpdate = individualBikeUpdate;
      this.bdpUpdate = bdpUpdate;
      this.userProfile = userProfile;
      this.ibdLicenseManagement = ibdLicenseManagement;
      this.login = login;
      this.configurationContainerGeneration = configurationContainerGeneration;
   }

   public SystemStatusResponseFeatureStatus(
      SystemStatusResponseFeatureStatus.DownloadProductionContainer downloadProductionContainer,
      SystemStatusResponseFeatureStatus.RemoteConfiguration remoteConfiguration,
      SystemStatusResponseFeatureStatus.IndividualBikeUpdate individualBikeUpdate,
      SystemStatusResponseFeatureStatus.BdpUpdate bdpUpdate,
      SystemStatusResponseFeatureStatus.UserProfile userProfile,
      SystemStatusResponseFeatureStatus.IbdLicenseManagement ibdLicenseManagement,
      SystemStatusResponseFeatureStatus.Login login,
      SystemStatusResponseFeatureStatusConfigurationContainerGeneration configurationContainerGeneration,
      int mask,
      DefaultConstructorMarker marker
   ) {
      this(
         (SystemStatusResponseFeatureStatus.DownloadProductionContainer)((mask & 1) != 0 ? null : downloadProductionContainer),
         (SystemStatusResponseFeatureStatus.RemoteConfiguration)((mask & 2) != 0 ? null : remoteConfiguration),
         (SystemStatusResponseFeatureStatus.IndividualBikeUpdate)((mask & 4) != 0 ? null : individualBikeUpdate),
         (SystemStatusResponseFeatureStatus.BdpUpdate)((mask & 8) != 0 ? null : bdpUpdate),
         (SystemStatusResponseFeatureStatus.UserProfile)((mask & 16) != 0 ? null : userProfile),
         (SystemStatusResponseFeatureStatus.IbdLicenseManagement)((mask & 32) != 0 ? null : ibdLicenseManagement),
         (SystemStatusResponseFeatureStatus.Login)((mask & 64) != 0 ? null : login),
         (SystemStatusResponseFeatureStatusConfigurationContainerGeneration)((mask & 128) != 0 ? null : configurationContainerGeneration)
      );
   }

   @Nullable
   public final SystemStatusResponseFeatureStatus.DownloadProductionContainer getDownloadProductionContainer() {
      return this.downloadProductionContainer;
   }

   @Nullable
   public final SystemStatusResponseFeatureStatus.RemoteConfiguration getRemoteConfiguration() {
      return this.remoteConfiguration;
   }

   @Nullable
   public final SystemStatusResponseFeatureStatus.IndividualBikeUpdate getIndividualBikeUpdate() {
      return this.individualBikeUpdate;
   }

   @Nullable
   public final SystemStatusResponseFeatureStatus.BdpUpdate getBdpUpdate() {
      return this.bdpUpdate;
   }

   @Nullable
   public final SystemStatusResponseFeatureStatus.UserProfile getUserProfile() {
      return this.userProfile;
   }

   @Nullable
   public final SystemStatusResponseFeatureStatus.IbdLicenseManagement getIbdLicenseManagement() {
      return this.ibdLicenseManagement;
   }

   @Nullable
   public final SystemStatusResponseFeatureStatus.Login getLogin() {
      return this.login;
   }

   @Nullable
   public final SystemStatusResponseFeatureStatusConfigurationContainerGeneration getConfigurationContainerGeneration() {
      return this.configurationContainerGeneration;
   }

   @Nullable
   public final SystemStatusResponseFeatureStatus.DownloadProductionContainer component1() {
      return this.downloadProductionContainer;
   }

   @Nullable
   public final SystemStatusResponseFeatureStatus.RemoteConfiguration component2() {
      return this.remoteConfiguration;
   }

   @Nullable
   public final SystemStatusResponseFeatureStatus.IndividualBikeUpdate component3() {
      return this.individualBikeUpdate;
   }

   @Nullable
   public final SystemStatusResponseFeatureStatus.BdpUpdate component4() {
      return this.bdpUpdate;
   }

   @Nullable
   public final SystemStatusResponseFeatureStatus.UserProfile component5() {
      return this.userProfile;
   }

   @Nullable
   public final SystemStatusResponseFeatureStatus.IbdLicenseManagement component6() {
      return this.ibdLicenseManagement;
   }

   @Nullable
   public final SystemStatusResponseFeatureStatus.Login component7() {
      return this.login;
   }

   @Nullable
   public final SystemStatusResponseFeatureStatusConfigurationContainerGeneration component8() {
      return this.configurationContainerGeneration;
   }

   @NotNull
   public final SystemStatusResponseFeatureStatus copy(
      @Json(name = "downloadProductionContainer") @Nullable SystemStatusResponseFeatureStatus.DownloadProductionContainer downloadProductionContainer,
      @Json(name = "remoteConfiguration") @Nullable SystemStatusResponseFeatureStatus.RemoteConfiguration remoteConfiguration,
      @Json(name = "individualBikeUpdate") @Nullable SystemStatusResponseFeatureStatus.IndividualBikeUpdate individualBikeUpdate,
      @Json(name = "bdpUpdate") @Nullable SystemStatusResponseFeatureStatus.BdpUpdate bdpUpdate,
      @Json(name = "userProfile") @Nullable SystemStatusResponseFeatureStatus.UserProfile userProfile,
      @Json(name = "ibdLicenseManagement") @Nullable SystemStatusResponseFeatureStatus.IbdLicenseManagement ibdLicenseManagement,
      @Json(name = "login") @Nullable SystemStatusResponseFeatureStatus.Login login,
      @Json(name = "configurationContainerGeneration") @Nullable SystemStatusResponseFeatureStatusConfigurationContainerGeneration configurationContainerGeneration
   ) {
      return new SystemStatusResponseFeatureStatus(
         downloadProductionContainer,
         remoteConfiguration,
         individualBikeUpdate,
         bdpUpdate,
         userProfile,
         ibdLicenseManagement,
         login,
         configurationContainerGeneration
      );
   }

   public static SystemStatusResponseFeatureStatus copy$default(
      SystemStatusResponseFeatureStatus self,
      SystemStatusResponseFeatureStatus.DownloadProductionContainer downloadProductionContainer,
      SystemStatusResponseFeatureStatus.RemoteConfiguration remoteConfiguration,
      SystemStatusResponseFeatureStatus.IndividualBikeUpdate individualBikeUpdate,
      SystemStatusResponseFeatureStatus.BdpUpdate bdpUpdate,
      SystemStatusResponseFeatureStatus.UserProfile userProfile,
      SystemStatusResponseFeatureStatus.IbdLicenseManagement ibdLicenseManagement,
      SystemStatusResponseFeatureStatus.Login login,
      SystemStatusResponseFeatureStatusConfigurationContainerGeneration configurationContainerGeneration,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         downloadProductionContainer = self.downloadProductionContainer;
      }

      if ((mask & 2) != 0) {
         remoteConfiguration = self.remoteConfiguration;
      }

      if ((mask & 4) != 0) {
         individualBikeUpdate = self.individualBikeUpdate;
      }

      if ((mask & 8) != 0) {
         bdpUpdate = self.bdpUpdate;
      }

      if ((mask & 16) != 0) {
         userProfile = self.userProfile;
      }

      if ((mask & 32) != 0) {
         ibdLicenseManagement = self.ibdLicenseManagement;
      }

      if ((mask & 64) != 0) {
         login = self.login;
      }

      if ((mask & 128) != 0) {
         configurationContainerGeneration = self.configurationContainerGeneration;
      }

      return self.copy(
         downloadProductionContainer,
         remoteConfiguration,
         individualBikeUpdate,
         bdpUpdate,
         userProfile,
         ibdLicenseManagement,
         login,
         configurationContainerGeneration
      );
   }

   @NotNull
   @Override
   public String toString() {
      return "SystemStatusResponseFeatureStatus(downloadProductionContainer="
         + this.downloadProductionContainer
         + ", remoteConfiguration="
         + this.remoteConfiguration
         + ", individualBikeUpdate="
         + this.individualBikeUpdate
         + ", bdpUpdate="
         + this.bdpUpdate
         + ", userProfile="
         + this.userProfile
         + ", ibdLicenseManagement="
         + this.ibdLicenseManagement
         + ", login="
         + this.login
         + ", configurationContainerGeneration="
         + this.configurationContainerGeneration
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.downloadProductionContainer == null ? 0 : this.downloadProductionContainer.hashCode();
      result = result * 31 + (this.remoteConfiguration == null ? 0 : this.remoteConfiguration.hashCode());
      result = result * 31 + (this.individualBikeUpdate == null ? 0 : this.individualBikeUpdate.hashCode());
      result = result * 31 + (this.bdpUpdate == null ? 0 : this.bdpUpdate.hashCode());
      result = result * 31 + (this.userProfile == null ? 0 : this.userProfile.hashCode());
      result = result * 31 + (this.ibdLicenseManagement == null ? 0 : this.ibdLicenseManagement.hashCode());
      result = result * 31 + (this.login == null ? 0 : this.login.hashCode());
      return result * 31 + (this.configurationContainerGeneration == null ? 0 : this.configurationContainerGeneration.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof SystemStatusResponseFeatureStatus otherSystemStatusResponseFeatureStatus)) {
         return false;
      } else if (this.downloadProductionContainer != otherSystemStatusResponseFeatureStatus.downloadProductionContainer) {
         return false;
      } else if (this.remoteConfiguration != otherSystemStatusResponseFeatureStatus.remoteConfiguration) {
         return false;
      } else if (this.individualBikeUpdate != otherSystemStatusResponseFeatureStatus.individualBikeUpdate) {
         return false;
      } else if (this.bdpUpdate != otherSystemStatusResponseFeatureStatus.bdpUpdate) {
         return false;
      } else if (this.userProfile != otherSystemStatusResponseFeatureStatus.userProfile) {
         return false;
      } else if (this.ibdLicenseManagement != otherSystemStatusResponseFeatureStatus.ibdLicenseManagement) {
         return false;
      } else {
         return this.login != otherSystemStatusResponseFeatureStatus.login
            ? false
            : Intrinsics.areEqual(this.configurationContainerGeneration, otherSystemStatusResponseFeatureStatus.configurationContainerGeneration);
      }
   }

   public SystemStatusResponseFeatureStatus() {
      this(null, null, null, null, null, null, null, null, 255, null);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatus$BdpUpdate;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "uP",
            "dOWN",
            "bdp-obc-client"
      }
   )
   public enum BdpUpdate {
      @Json(name = "UP")
      uP("UP"),
      @Json(name = "DOWN")
      dOWN("DOWN");

      @NotNull
      private final String value;
      private static final SystemStatusResponseFeatureStatus.BdpUpdate[] $VALUES = $values();

      BdpUpdate(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final SystemStatusResponseFeatureStatus.BdpUpdate[] $values() {
         return new SystemStatusResponseFeatureStatus.BdpUpdate[]{uP, dOWN};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatus$DownloadProductionContainer;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "uP",
            "dOWN",
            "bdp-obc-client"
      }
   )
   public enum DownloadProductionContainer {
      @Json(name = "UP")
      uP("UP"),
      @Json(name = "DOWN")
      dOWN("DOWN");

      @NotNull
      private final String value;
      private static final SystemStatusResponseFeatureStatus.DownloadProductionContainer[] $VALUES = $values();

      DownloadProductionContainer(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final SystemStatusResponseFeatureStatus.DownloadProductionContainer[] $values() {
         return new SystemStatusResponseFeatureStatus.DownloadProductionContainer[]{uP, dOWN};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatus$IbdLicenseManagement;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "uP",
            "dOWN",
            "bdp-obc-client"
      }
   )
   public enum IbdLicenseManagement {
      @Json(name = "UP")
      uP("UP"),
      @Json(name = "DOWN")
      dOWN("DOWN");

      @NotNull
      private final String value;
      private static final SystemStatusResponseFeatureStatus.IbdLicenseManagement[] $VALUES = $values();

      IbdLicenseManagement(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final SystemStatusResponseFeatureStatus.IbdLicenseManagement[] $values() {
         return new SystemStatusResponseFeatureStatus.IbdLicenseManagement[]{uP, dOWN};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatus$IndividualBikeUpdate;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "uP",
            "dOWN",
            "bdp-obc-client"
      }
   )
   public enum IndividualBikeUpdate {
      @Json(name = "UP")
      uP("UP"),
      @Json(name = "DOWN")
      dOWN("DOWN");

      @NotNull
      private final String value;
      private static final SystemStatusResponseFeatureStatus.IndividualBikeUpdate[] $VALUES = $values();

      IndividualBikeUpdate(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final SystemStatusResponseFeatureStatus.IndividualBikeUpdate[] $values() {
         return new SystemStatusResponseFeatureStatus.IndividualBikeUpdate[]{uP, dOWN};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatus$Login;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "uP",
            "dOWN",
            "bdp-obc-client"
      }
   )
   public enum Login {
      @Json(name = "UP")
      uP("UP"),
      @Json(name = "DOWN")
      dOWN("DOWN");

      @NotNull
      private final String value;
      private static final SystemStatusResponseFeatureStatus.Login[] $VALUES = $values();

      Login(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final SystemStatusResponseFeatureStatus.Login[] $values() {
         return new SystemStatusResponseFeatureStatus.Login[]{uP, dOWN};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatus$RemoteConfiguration;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "uP",
            "dOWN",
            "bdp-obc-client"
      }
   )
   public enum RemoteConfiguration {
      @Json(name = "UP")
      uP("UP"),
      @Json(name = "DOWN")
      dOWN("DOWN");

      @NotNull
      private final String value;
      private static final SystemStatusResponseFeatureStatus.RemoteConfiguration[] $VALUES = $values();

      RemoteConfiguration(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final SystemStatusResponseFeatureStatus.RemoteConfiguration[] $values() {
         return new SystemStatusResponseFeatureStatus.RemoteConfiguration[]{uP, dOWN};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/SystemStatusResponseFeatureStatus$UserProfile;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "uP",
            "dOWN",
            "bdp-obc-client"
      }
   )
   public enum UserProfile {
      @Json(name = "UP")
      uP("UP"),
      @Json(name = "DOWN")
      dOWN("DOWN");

      @NotNull
      private final String value;
      private static final SystemStatusResponseFeatureStatus.UserProfile[] $VALUES = $values();

      UserProfile(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final SystemStatusResponseFeatureStatus.UserProfile[] $values() {
         return new SystemStatusResponseFeatureStatus.UserProfile[]{uP, dOWN};
      }
   }
}
