package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc;

import java.util.Arrays;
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
   d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\tH\u00c6\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\tH\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u0007H\u00d6\u0001R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Bes2ChallengeArgs;",
         "",
         "device",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Bes2Device;",
         "seed",
         "",
         "signature",
         "",
         "certificateChain",
         "",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Bes2Device;[BLjava/lang/String;Ljava/util/List;)V",
         "getCertificateChain",
         "()Ljava/util/List;",
         "getDevice",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Bes2Device;",
         "getSeed",
         "()[B",
         "getSignature",
         "()Ljava/lang/String;",
         "component1",
         "component2",
         "component3",
         "component4",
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
public final class Bes2ChallengeArgs {
   @NotNull
   private final Bes2Device device;
   @NotNull
   private final byte[] seed;
   @Nullable
   private final String signature;
   @Nullable
   private final List<String> certificateChain;

   public Bes2ChallengeArgs(@NotNull Bes2Device device, @NotNull byte[] seed, @Nullable String signature, @Nullable List<String> certificateChain) {
      super();
      Intrinsics.checkNotNullParameter(device, "device");
      Intrinsics.checkNotNullParameter(seed, "seed");
      this.device = device;
      this.seed = seed;
      this.signature = signature;
      this.certificateChain = certificateChain;
   }

   public Bes2ChallengeArgs(Bes2Device var1, byte[] var2, String var3, List var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 4) != 0) {
         var3 = null;
      }

      if ((var5 & 8) != 0) {
         var4 = null;
      }

      this(var1, var2, var3, var4);
   }

   @NotNull
   public final Bes2Device getDevice() {
      return this.device;
   }

   @NotNull
   public final byte[] getSeed() {
      return this.seed;
   }

   @Nullable
   public final String getSignature() {
      return this.signature;
   }

   @Nullable
   public final List<String> getCertificateChain() {
      return this.certificateChain;
   }

   @NotNull
   public final Bes2Device component1() {
      return this.device;
   }

   @NotNull
   public final byte[] component2() {
      return this.seed;
   }

   @Nullable
   public final String component3() {
      return this.signature;
   }

   @Nullable
   public final List<String> component4() {
      return this.certificateChain;
   }

   @NotNull
   public final Bes2ChallengeArgs copy(@NotNull Bes2Device device, @NotNull byte[] seed, @Nullable String signature, @Nullable List<String> certificateChain) {
      Intrinsics.checkNotNullParameter(device, "device");
      Intrinsics.checkNotNullParameter(seed, "seed");
      return new Bes2ChallengeArgs(device, seed, signature, certificateChain);
   }

   public static Bes2ChallengeArgs copy$default(Bes2ChallengeArgs var0, Bes2Device var1, byte[] var2, String var3, List var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.device;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.seed;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.signature;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.certificateChain;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   @NotNull
   @Override
   public String toString() {
      return "Bes2ChallengeArgs(device="
         + this.device
         + ", seed="
         + Arrays.toString(this.seed)
         + ", signature="
         + this.signature
         + ", certificateChain="
         + this.certificateChain
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.device.hashCode();
      result = result * 31 + Arrays.hashCode(this.seed);
      result = result * 31 + (this.signature == null ? 0 : this.signature.hashCode());
      return result * 31 + (this.certificateChain == null ? 0 : this.certificateChain.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Bes2ChallengeArgs var2)) {
         return false;
      } else if (this.device != var2.device) {
         return false;
      } else if (!Intrinsics.areEqual(this.seed, var2.seed)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.signature, var2.signature) ? false : Intrinsics.areEqual(this.certificateChain, var2.certificateChain);
      }
   }
}
