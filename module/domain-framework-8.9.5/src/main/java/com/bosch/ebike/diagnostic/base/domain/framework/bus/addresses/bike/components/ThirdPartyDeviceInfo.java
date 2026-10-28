package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components;

import com.vdurmont.semver4j.Semver;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0016\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\fJ\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0003J\u000e\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003J8\u0010\u0019\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010\u00a8\u0006\u001a",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ThirdPartyDeviceInfo;",
         "",
         "isConnected",
         "",
         "availableAtSomePoint",
         "manufacturerName",
         "",
         "productName",
         "softwareVersion",
         "Lcom/vdurmont/semver4j/Semver;",
         "hardwareVersion",
         "serialNumber",
         "(ZZLjava/lang/String;Ljava/lang/String;Lcom/vdurmont/semver4j/Semver;Lcom/vdurmont/semver4j/Semver;Ljava/lang/String;)V",
         "getAvailableAtSomePoint",
         "()Z",
         "getHardwareVersion",
         "()Lcom/vdurmont/semver4j/Semver;",
         "getManufacturerName",
         "()Ljava/lang/String;",
         "getProductName",
         "getSerialNumber",
         "getSoftwareVersion",
         "setIsAvailableAtSomePoint",
         "isAvailableAtSomePoint",
         "setIsConnected",
         "updateDeviceInfo",
         "domain-framework"
   }
)
public class ThirdPartyDeviceInfo {
   private final boolean isConnected;
   private final boolean availableAtSomePoint;
   @Nullable
   private final String manufacturerName;
   @Nullable
   private final String productName;
   @Nullable
   private final Semver softwareVersion;
   @Nullable
   private final Semver hardwareVersion;
   @Nullable
   private final String serialNumber;

   public ThirdPartyDeviceInfo(
      boolean isConnected,
      boolean availableAtSomePoint,
      @Nullable String manufacturerName,
      @Nullable String productName,
      @Nullable Semver softwareVersion,
      @Nullable Semver hardwareVersion,
      @Nullable String serialNumber
   ) {
      this.isConnected = isConnected;
      this.availableAtSomePoint = availableAtSomePoint;
      this.manufacturerName = manufacturerName;
      this.productName = productName;
      this.softwareVersion = softwareVersion;
      this.hardwareVersion = hardwareVersion;
      this.serialNumber = serialNumber;
   }

   public final boolean isConnected() {
      return this.isConnected;
   }

   public final boolean getAvailableAtSomePoint() {
      return this.availableAtSomePoint;
   }

   @Nullable
   public final String getManufacturerName() {
      return this.manufacturerName;
   }

   @Nullable
   public final String getProductName() {
      return this.productName;
   }

   @Nullable
   public final Semver getSoftwareVersion() {
      return this.softwareVersion;
   }

   @Nullable
   public final Semver getHardwareVersion() {
      return this.hardwareVersion;
   }

   @Nullable
   public final String getSerialNumber() {
      return this.serialNumber;
   }

   @NotNull
   public final ThirdPartyDeviceInfo setIsConnected(boolean isConnected) {
      return new ThirdPartyDeviceInfo(
         isConnected, this.availableAtSomePoint, this.manufacturerName, this.productName, this.softwareVersion, this.hardwareVersion, this.serialNumber
      );
   }

   @NotNull
   public final ThirdPartyDeviceInfo setIsAvailableAtSomePoint(boolean isAvailableAtSomePoint) {
      return new ThirdPartyDeviceInfo(
         this.isConnected, isAvailableAtSomePoint, this.manufacturerName, this.productName, this.softwareVersion, this.hardwareVersion, this.serialNumber
      );
   }

   @NotNull
   public final ThirdPartyDeviceInfo updateDeviceInfo(
      @Nullable String manufacturerName,
      @Nullable String productName,
      @Nullable Semver softwareVersion,
      @Nullable Semver hardwareVersion,
      @Nullable String serialNumber
   ) {
      return new ThirdPartyDeviceInfo(
         this.isConnected, this.availableAtSomePoint, manufacturerName, productName, softwareVersion, hardwareVersion, serialNumber
      );
   }
}
