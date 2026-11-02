package com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds;

import com.bosch.ebike.diagnostic.service.bes2.security.api.AccessLevel;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/SeedResponse;",
         "",
         "level",
         "Lcom/bosch/ebike/diagnostic/service/bes2/security/api/AccessLevel;",
         "seed",
         "",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/security/api/AccessLevel;[B)V",
         "getLevel",
         "()Lcom/bosch/ebike/diagnostic/service/bes2/security/api/AccessLevel;",
         "getSeed",
         "()[B",
         "component1",
         "component2",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "eds-adapter-bes2"
   }
)
public final class SeedResponse {
   @NotNull
   private final AccessLevel level;
   @NotNull
   private final byte[] seed;

   public SeedResponse(@NotNull AccessLevel level, @NotNull byte[] seed) {
      super();
      Intrinsics.checkNotNullParameter(level, "level");
      Intrinsics.checkNotNullParameter(seed, "seed");
      this.level = level;
      this.seed = seed;
   }

   @NotNull
   public final AccessLevel getLevel() {
      return this.level;
   }

   @NotNull
   public final byte[] getSeed() {
      return this.seed;
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof SeedResponse)) {
         return false;
      } else {
         return this.level != ((SeedResponse)other).level ? false : Arrays.equals(this.seed, ((SeedResponse)other).seed);
      }
   }

   @Override
   public int hashCode() {
      int result = this.level.hashCode();
      return 31 * result + Arrays.hashCode(this.seed);
   }

   @NotNull
   public final AccessLevel component1() {
      return this.level;
   }

   @NotNull
   public final byte[] component2() {
      return this.seed;
   }

   @NotNull
   public final SeedResponse copy(@NotNull AccessLevel level, @NotNull byte[] seed) {
      Intrinsics.checkNotNullParameter(level, "level");
      Intrinsics.checkNotNullParameter(seed, "seed");
      return new SeedResponse(level, seed);
   }

   public static SeedResponse copy$default(SeedResponse this$0, AccessLevel level, byte[] seed, int mask, Object marker) {
      if ((mask & 1) != 0) {
         level = this$0.level;
      }

      if ((mask & 2) != 0) {
         seed = this$0.seed;
      }

      return this$0.copy(level, seed);
   }

   @NotNull
   @Override
   public String toString() {
      return "SeedResponse(level=" + this.level + ", seed=" + Arrays.toString(this.seed) + ")";
   }
}
