package com.bosch.ebike.diagnostic.domain.crypto;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.obc.bes.commons.cvc.CvcDecoder;
import com.bosch.obc.bes.commons.cvc.CvcEncoder;
import com.bosch.obc.bes.commons.cvc.model.Bes3Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.codec.binary.Base64;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J4\u0010\u0007\u001a \u0012\u0004\u0012\u00020\t\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\f0\n0\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/crypto/SecurityModuleProofUtil;",
         "",
         "()V",
         "decoder",
         "Lcom/bosch/obc/bes/commons/cvc/CvcDecoder;",
         "encoder",
         "Lcom/bosch/obc/bes/commons/cvc/CvcEncoder;",
         "getSignatureAndChain",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Lkotlin/Pair;",
         "",
         "",
         "smDriver",
         "Lcom/bosch/ebike/diagnostic/domain/crypto/SecurityModuleDriver;",
         "payload",
         "",
         "eds-domain-crypto"
   }
)
public final class SecurityModuleProofUtil {
   @NotNull
   public static final SecurityModuleProofUtil INSTANCE = new SecurityModuleProofUtil();
   @NotNull
   private static final CvcEncoder encoder = new CvcEncoder();
   @NotNull
   private static final CvcDecoder decoder = new CvcDecoder();

   private SecurityModuleProofUtil() {
   }

   @NotNull
   public final Either<ErrorResult, Pair<String, List<String>>> getSignatureAndChain(@NotNull SecurityModuleDriver smDriver, @NotNull byte[] payload) {
      Intrinsics.checkNotNullParameter(smDriver, "smDriver");
      Intrinsics.checkNotNullParameter(payload, "payload");
      Either signature = smDriver.signEddsa(payload).mapRight(SecurityModuleProofUtil::getSignatureAndChain$lambda$0);
      Either var10000 = signature.andLazy(() -> SecurityModuleProofUtil.getSignatureAndChain$lambda$4(smDriver));
      Intrinsics.checkNotNullExpressionValue(var10000, "signature.andLazy {\n    \u2026tring(it) }\n      }\n    }");
      return var10000;
   }

   private static final String getSignatureAndChain$lambda$0(byte[] it) {
      return Base64.encodeBase64String(it);
   }

   private static final List getSignatureAndChain$lambda$4$lambda$3(byte[] chain) {
      CvcDecoder var10000 = decoder;
      Intrinsics.checkNotNullExpressionValue(chain, "chain");
      Iterable $this$map$iv = var10000.decodeList(chain);
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Bes3Certificate it = (Bes3Certificate)item$iv$iv;
         Collection var10 = destination$iv$iv;
         int $i$a$$map$SecurityModuleProofUtil$getSignatureAndChain$1$1$1 = 0;
         var10.add(encoder.encode(it));
      }

      $this$map$iv = (Iterable & List)destination$iv$iv;
      $i$f$map = 0;
      $this$mapTo$iv$iv = $this$map$iv;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         byte[] var18 = (byte[])item$iv$iv;
         Collection var20 = destination$iv$iv;
         int $i$a$$map$SecurityModuleProofUtil$getSignatureAndChain$1$1$2 = 0;
         var20.add(Base64.encodeBase64String(var18));
      }

      return (List)destination$iv$iv;
   }

   private static final Either getSignatureAndChain$lambda$4(SecurityModuleDriver $smDriver) {
      Intrinsics.checkNotNullParameter($smDriver, "$smDriver");
      return $smDriver.getCertificateChain().mapRight(SecurityModuleProofUtil::getSignatureAndChain$lambda$4$lambda$3);
   }
}
