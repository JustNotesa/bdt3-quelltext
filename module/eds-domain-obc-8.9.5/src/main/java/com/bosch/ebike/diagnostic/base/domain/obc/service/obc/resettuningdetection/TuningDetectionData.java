package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.resettuningdetection;

import com.vdurmont.semver4j.Semver;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u00a2\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\nH\u00c6\u0003J\t\u0010\u001f\u001a\u00020\fH\u00c6\u0003JO\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u00c6\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010$\u001a\u00020\nH\u00d6\u0001J\t\u0010%\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018\u00a8\u0006&",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/resettuningdetection/TuningDetectionData;",
         "",
         "duSerialNumber",
         "",
         "duPartNumber",
         "duProductCode",
         "duSoftwareVersion",
         "Lcom/vdurmont/semver4j/Semver;",
         "duHardwareSoftwareVersion",
         "duTuningDetectionNonce",
         "",
         "duSystemId",
         "Ljava/util/UUID;",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/vdurmont/semver4j/Semver;Lcom/vdurmont/semver4j/Semver;ILjava/util/UUID;)V",
         "getDuHardwareSoftwareVersion",
         "()Lcom/vdurmont/semver4j/Semver;",
         "getDuPartNumber",
         "()Ljava/lang/String;",
         "getDuProductCode",
         "getDuSerialNumber",
         "getDuSoftwareVersion",
         "getDuSystemId",
         "()Ljava/util/UUID;",
         "getDuTuningDetectionNonce",
         "()I",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "component7",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "toString",
         "eds-domain-obc"
   }
)
public final class TuningDetectionData {
   @NotNull
   private final String duSerialNumber;
   @NotNull
   private final String duPartNumber;
   @NotNull
   private final String duProductCode;
   @NotNull
   private final Semver duSoftwareVersion;
   @NotNull
   private final Semver duHardwareSoftwareVersion;
   private final int duTuningDetectionNonce;
   @NotNull
   private final UUID duSystemId;

   public TuningDetectionData(
      @NotNull String duSerialNumber,
      @NotNull String duPartNumber,
      @NotNull String duProductCode,
      @NotNull Semver duSoftwareVersion,
      @NotNull Semver duHardwareSoftwareVersion,
      int duTuningDetectionNonce,
      @NotNull UUID duSystemId
   ) {
      super();
      Intrinsics.checkNotNullParameter(duSerialNumber, "duSerialNumber");
      Intrinsics.checkNotNullParameter(duPartNumber, "duPartNumber");
      Intrinsics.checkNotNullParameter(duProductCode, "duProductCode");
      Intrinsics.checkNotNullParameter(duSoftwareVersion, "duSoftwareVersion");
      Intrinsics.checkNotNullParameter(duHardwareSoftwareVersion, "duHardwareSoftwareVersion");
      Intrinsics.checkNotNullParameter(duSystemId, "duSystemId");
      this.duSerialNumber = duSerialNumber;
      this.duPartNumber = duPartNumber;
      this.duProductCode = duProductCode;
      this.duSoftwareVersion = duSoftwareVersion;
      this.duHardwareSoftwareVersion = duHardwareSoftwareVersion;
      this.duTuningDetectionNonce = duTuningDetectionNonce;
      this.duSystemId = duSystemId;
   }

   @NotNull
   public final String getDuSerialNumber() {
      return this.duSerialNumber;
   }

   @NotNull
   public final String getDuPartNumber() {
      return this.duPartNumber;
   }

   @NotNull
   public final String getDuProductCode() {
      return this.duProductCode;
   }

   @NotNull
   public final Semver getDuSoftwareVersion() {
      return this.duSoftwareVersion;
   }

   @NotNull
   public final Semver getDuHardwareSoftwareVersion() {
      return this.duHardwareSoftwareVersion;
   }

   public final int getDuTuningDetectionNonce() {
      return this.duTuningDetectionNonce;
   }

   @NotNull
   public final UUID getDuSystemId() {
      return this.duSystemId;
   }

   @NotNull
   public final String component1() {
      return this.duSerialNumber;
   }

   @NotNull
   public final String component2() {
      return this.duPartNumber;
   }

   @NotNull
   public final String component3() {
      return this.duProductCode;
   }

   @NotNull
   public final Semver component4() {
      return this.duSoftwareVersion;
   }

   @NotNull
   public final Semver component5() {
      return this.duHardwareSoftwareVersion;
   }

   public final int component6() {
      return this.duTuningDetectionNonce;
   }

   @NotNull
   public final UUID component7() {
      return this.duSystemId;
   }

   @NotNull
   public final TuningDetectionData copy(
      @NotNull String duSerialNumber,
      @NotNull String duPartNumber,
      @NotNull String duProductCode,
      @NotNull Semver duSoftwareVersion,
      @NotNull Semver duHardwareSoftwareVersion,
      int duTuningDetectionNonce,
      @NotNull UUID duSystemId
   ) {
      Intrinsics.checkNotNullParameter(duSerialNumber, "duSerialNumber");
      Intrinsics.checkNotNullParameter(duPartNumber, "duPartNumber");
      Intrinsics.checkNotNullParameter(duProductCode, "duProductCode");
      Intrinsics.checkNotNullParameter(duSoftwareVersion, "duSoftwareVersion");
      Intrinsics.checkNotNullParameter(duHardwareSoftwareVersion, "duHardwareSoftwareVersion");
      Intrinsics.checkNotNullParameter(duSystemId, "duSystemId");
      return new TuningDetectionData(
         duSerialNumber, duPartNumber, duProductCode, duSoftwareVersion, duHardwareSoftwareVersion, duTuningDetectionNonce, duSystemId
      );
   }

   public static TuningDetectionData copy$default(
      TuningDetectionData var0, String var1, String var2, String var3, Semver var4, Semver var5, int var6, UUID var7, int var8, Object var9
   ) {
      if ((var8 & 1) != 0) {
         var1 = var0.duSerialNumber;
      }

      if ((var8 & 2) != 0) {
         var2 = var0.duPartNumber;
      }

      if ((var8 & 4) != 0) {
         var3 = var0.duProductCode;
      }

      if ((var8 & 8) != 0) {
         var4 = var0.duSoftwareVersion;
      }

      if ((var8 & 16) != 0) {
         var5 = var0.duHardwareSoftwareVersion;
      }

      if ((var8 & 32) != 0) {
         var6 = var0.duTuningDetectionNonce;
      }

      if ((var8 & 64) != 0) {
         var7 = var0.duSystemId;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7);
   }

   @NotNull
   @Override
   public String toString() {
      return "TuningDetectionData(duSerialNumber="
         + this.duSerialNumber
         + ", duPartNumber="
         + this.duPartNumber
         + ", duProductCode="
         + this.duProductCode
         + ", duSoftwareVersion="
         + this.duSoftwareVersion
         + ", duHardwareSoftwareVersion="
         + this.duHardwareSoftwareVersion
         + ", duTuningDetectionNonce="
         + this.duTuningDetectionNonce
         + ", duSystemId="
         + this.duSystemId
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.duSerialNumber.hashCode();
      result = result * 31 + this.duPartNumber.hashCode();
      result = result * 31 + this.duProductCode.hashCode();
      result = result * 31 + this.duSoftwareVersion.hashCode();
      result = result * 31 + this.duHardwareSoftwareVersion.hashCode();
      result = result * 31 + Integer.hashCode(this.duTuningDetectionNonce);
      return result * 31 + this.duSystemId.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof TuningDetectionData var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.duSerialNumber, var2.duSerialNumber)) {
         return false;
      } else if (!Intrinsics.areEqual(this.duPartNumber, var2.duPartNumber)) {
         return false;
      } else if (!Intrinsics.areEqual(this.duProductCode, var2.duProductCode)) {
         return false;
      } else if (!Intrinsics.areEqual(this.duSoftwareVersion, var2.duSoftwareVersion)) {
         return false;
      } else if (!Intrinsics.areEqual(this.duHardwareSoftwareVersion, var2.duHardwareSoftwareVersion)) {
         return false;
      } else {
         return this.duTuningDetectionNonce != var2.duTuningDetectionNonce ? false : Intrinsics.areEqual(this.duSystemId, var2.duSystemId);
      }
   }
}
