package com.bosch.ebike.diagnostic.domain.securitymodule.api;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\fJ\u0014\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H&J\u001c\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00032\u0006\u0010\b\u001a\u00020\tH&J\u001c\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u00032\u0006\u0010\u000b\u001a\u00020\tH&\u00a8\u0006\r",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/UpdateableSecurityModule;",
         "Ljava/lang/AutoCloseable;",
         "getCertificateChain",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/UpdateableSecurityModule$CertChain;",
         "putOrUpdateCertificateChain",
         "",
         "chainBytes",
         "",
         "signEddsa",
         "msg",
         "CertChain",
         "eds-domain-securitymodule"
   }
)
public interface UpdateableSecurityModule extends AutoCloseable {
   @NotNull
   Either<ErrorResult, UpdateableSecurityModule.CertChain> getCertificateChain();

   @NotNull
   Either<ErrorResult, byte[]> signEddsa(@NotNull byte[] msg);

   @NotNull
   Either<ErrorResult, Unit> putOrUpdateCertificateChain(@NotNull byte[] chainBytes);

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\r",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/UpdateableSecurityModule$CertChain;",
            "",
            "publicKey",
            "",
            "certificateChain",
            "serialNumber",
            "",
            "([B[BLjava/lang/String;)V",
            "getCertificateChain",
            "()[B",
            "getPublicKey",
            "getSerialNumber",
            "()Ljava/lang/String;",
            "eds-domain-securitymodule"
      }
   )
   final class CertChain {
      @NotNull
      private final byte[] publicKey;
      @NotNull
      private final byte[] certificateChain;
      @NotNull
      private final String serialNumber;

      public CertChain(@NotNull byte[] publicKey, @NotNull byte[] certificateChain, @NotNull String serialNumber) {
         super();
         Intrinsics.checkNotNullParameter(publicKey, "publicKey");
         Intrinsics.checkNotNullParameter(certificateChain, "certificateChain");
         Intrinsics.checkNotNullParameter(serialNumber, "serialNumber");
         this.publicKey = publicKey;
         this.certificateChain = certificateChain;
         this.serialNumber = serialNumber;
      }

      @NotNull
      public final byte[] getPublicKey() {
         return this.publicKey;
      }

      @NotNull
      public final byte[] getCertificateChain() {
         return this.certificateChain;
      }

      @NotNull
      public final String getSerialNumber() {
         return this.serialNumber;
      }
   }
}
