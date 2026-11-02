package com.bosch.ebike.diagnostic.service.bes2.security.impl;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Bes2ChallengeArgs;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Bes2Device;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Kms.Methods.Bes2ChallengeL0;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Kms.Methods.Bes2ChallengeL1;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Kms.Methods.Bes2ChallengeL2;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.domain.crypto.SecurityModuleDriver;
import com.bosch.ebike.diagnostic.domain.crypto.SecurityModuleDriverProvider;
import com.bosch.ebike.diagnostic.domain.crypto.SecurityModuleProofUtil;
import com.bosch.ebike.diagnostic.service.bes2.security.api.AccessLevel;
import com.bosch.ebike.diagnostic.service.bes2.security.api.SecurityApi;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u001f\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0099\u0001\u0010\t\u001a\u008a\u0001\u0012\f\u0012\n \f*\u0004\u0018\u00010\u000b0\u000b\u00120\u0012.\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u000f \f*\u0016\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u000f\u0018\u00010\r0\r \f*D\u0012\f\u0012\n \f*\u0004\u0018\u00010\u000b0\u000b\u00120\u0012.\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u000f \f*\u0016\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u000f\u0018\u00010\r0\r\u0018\u00010\n0\n2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J,\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00110\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/security/impl/SecurityApiImpl;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/security/api/SecurityApi;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "smDriverProvider",
         "Lcom/bosch/ebike/diagnostic/domain/crypto/SecurityModuleDriverProvider;",
         "smProofUtil",
         "Lcom/bosch/ebike/diagnostic/domain/crypto/SecurityModuleProofUtil;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lcom/bosch/ebike/diagnostic/domain/crypto/SecurityModuleDriverProvider;Lcom/bosch/ebike/diagnostic/domain/crypto/SecurityModuleProofUtil;)V",
         "getHardwareSm",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "kotlin.jvm.PlatformType",
         "Lkotlin/Pair;",
         "",
         "",
         "seed",
         "",
         "getKeyForSeed",
         "level",
         "Lcom/bosch/ebike/diagnostic/service/bes2/security/api/AccessLevel;",
         "obcDevice",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Bes2Device;",
         "eds-domain-bes2"
   }
)
public final class SecurityApiImpl implements SecurityApi {
   @NotNull
   private final Bus bus;
   @NotNull
   private final SecurityModuleDriverProvider smDriverProvider;
   @NotNull
   private final SecurityModuleProofUtil smProofUtil;

   @Inject
   private SecurityApiImpl(Bus bus, SecurityModuleDriverProvider smDriverProvider, SecurityModuleProofUtil smProofUtil) {
      this.bus = bus;
      this.smDriverProvider = smDriverProvider;
      this.smProofUtil = smProofUtil;
   }

   @NotNull
   @Override
   public Either<ErrorResult, byte[]> getKeyForSeed(@NotNull AccessLevel level, @NotNull byte[] seed, @NotNull Bes2Device obcDevice) {
      Intrinsics.checkNotNullParameter(level, "level");
      Intrinsics.checkNotNullParameter(seed, "seed");
      Intrinsics.checkNotNullParameter(obcDevice, "obcDevice");
      Either result;
      switch (SecurityApiImpl.WhenMappings.$EnumSwitchMapping$0[level.ordinal()]) {
         case 1:
            Bus level0Bus = this.bus;
            Method level0Method = Bes2ChallengeL0.INSTANCE;
            Object level0ChallengeArgs = this.getHardwareSm(seed)
               .mapRight(lp$0 -> SecurityApiImpl.getKeyForSeed$lambda$0(obcDevice, seed, (kotlin.Pair)lp$0))
               .orElse(new Bes2ChallengeArgs(obcDevice, seed, null, null, 12, null));
            Intrinsics.checkNotNullExpressionValue(level0ChallengeArgs, "getHardwareSm(seed)\n    \u2026ngeArgs(obcDevice, seed))");
            result = level0Bus.rpcSync(level0Method, level0ChallengeArgs);
            break;
         case 2:
            Bus level1Bus = this.bus;
            Method level1Method = Bes2ChallengeL1.INSTANCE;
            Object level1ChallengeArgs = this.getHardwareSm(seed)
               .mapRight(lp$0 -> SecurityApiImpl.getKeyForSeed$lambda$1(obcDevice, seed, (kotlin.Pair)lp$0))
               .orElse(new Bes2ChallengeArgs(obcDevice, seed, null, null, 12, null));
            Intrinsics.checkNotNullExpressionValue(level1ChallengeArgs, "getHardwareSm(seed)\n    \u2026ngeArgs(obcDevice, seed))");
            result = level1Bus.rpcSync(level1Method, level1ChallengeArgs);
            break;
         case 3:
            result = this.getHardwareSm(seed).andThen(lp$0 -> SecurityApiImpl.getKeyForSeed$lambda$2(this, obcDevice, seed, (kotlin.Pair)lp$0));
            Intrinsics.checkNotNullExpressionValue(result, "{\n        getHardwareSm(\u2026econd))\n        }\n      }");
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      return result;
   }

   // $VF: Extended synchronized range to monitorexit
   private final Either<ErrorResult, Pair<String, List<String>>> getHardwareSm(byte[] seed) {
      synchronized (this) {
         return this.smDriverProvider.get().andThen(lp$0 -> SecurityApiImpl.getHardwareSm$lambda$5$lambda$4(this, seed, (com.bosch.ebike.diagnostic.domain.crypto.SecurityModuleDriver)lp$0));
      }
   }

   private static final Bes2ChallengeArgs getKeyForSeed$lambda$0(Bes2Device $obcDevice, byte[] $seed, Pair it) {
      Intrinsics.checkNotNullParameter($obcDevice, "$obcDevice");
      Intrinsics.checkNotNullParameter($seed, "$seed");
      return new Bes2ChallengeArgs($obcDevice, $seed, (String)it.getFirst(), (List<String>)it.getSecond());
   }

   private static final Bes2ChallengeArgs getKeyForSeed$lambda$1(Bes2Device $obcDevice, byte[] $seed, Pair it) {
      Intrinsics.checkNotNullParameter($obcDevice, "$obcDevice");
      Intrinsics.checkNotNullParameter($seed, "$seed");
      return new Bes2ChallengeArgs($obcDevice, $seed, (String)it.getFirst(), (List<String>)it.getSecond());
   }

   private static final Either getKeyForSeed$lambda$2(SecurityApiImpl this$0, Bes2Device $obcDevice, byte[] $seed, Pair it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($obcDevice, "$obcDevice");
      Intrinsics.checkNotNullParameter($seed, "$seed");
      return this$0.bus.rpcSync(Bes2ChallengeL2.INSTANCE, new Bes2ChallengeArgs($obcDevice, $seed, (String)it.getFirst(), (List<String>)it.getSecond()));
   }

   private static final Either getHardwareSm$lambda$5$lambda$4(SecurityApiImpl this$0, byte[] $seed, SecurityModuleDriver driver) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($seed, "$seed");
      var driverResource = driver;
      Throwable driverResourceThrowable = null;

      try {
         SecurityModuleDriver it = (SecurityModuleDriver)driverResource;
         SecurityModuleProofUtil smProofUtil = this$0.smProofUtil;
         Intrinsics.checkNotNullExpressionValue(it, "it");
         return smProofUtil.getSignatureAndChain(it, $seed);
      } catch (Throwable caughtThrowable) {
         driverResourceThrowable = caughtThrowable;
         throw caughtThrowable;
      } finally {
         AutoCloseableKt.closeFinally(driverResource, driverResourceThrowable);
      }
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] mapping = new int[com.bosch.ebike.diagnostic.service.bes2.security.api.AccessLevel.values().length];
         mapping[com.bosch.ebike.diagnostic.service.bes2.security.api.AccessLevel.LEVEL0.ordinal()] = 1;
         mapping[com.bosch.ebike.diagnostic.service.bes2.security.api.AccessLevel.LEVEL1.ordinal()] = 2;
         mapping[com.bosch.ebike.diagnostic.service.bes2.security.api.AccessLevel.LEVEL2.ordinal()] = 3;
         $EnumSwitchMapping$0 = mapping;
      }
   }
}
