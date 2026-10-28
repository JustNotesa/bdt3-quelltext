package com.bosch.ebike.diagnostic.domain.crypto;

import com.bosch.obc.bes.commons.cvc.model.Bes3CertificateBody;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007\u00a8\u0006\u0006",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/crypto/CertificateVerifierKotlinInterop;",
         "",
         "()V",
         "clearKnownEncoding",
         "Lcom/bosch/obc/bes/commons/cvc/model/Bes3CertificateBody;",
         "it",
         "eds-domain-crypto"
   }
)
public final class CertificateVerifierKotlinInterop {
   @NotNull
   public static final CertificateVerifierKotlinInterop INSTANCE = new CertificateVerifierKotlinInterop();

   private CertificateVerifierKotlinInterop() {
   }

   @JvmStatic
   @NotNull
   public static final Bes3CertificateBody clearKnownEncoding(@NotNull Bes3CertificateBody it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return KotlinBruecke.Bes3CertificateBody_copy$default(it, null, null, null, null, null, null, null, null, null, null, 511, null);
   }
}
