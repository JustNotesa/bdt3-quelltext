package com.bosch.ebike.diagnostic.domain.hsm.impl;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.domain.hsm.HsmDriver;
import com.bosch.ebike.diagnostic.domain.securitymodule.api.UpdateableSecurityModule;
import com.bosch.ebike.diagnostic.domain.securitymodule.api.UpdateableSecurityModule.CertChain;
import com.bosch.obc.bes.commons.cvc.CvcDecoder;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B-\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\u0010\t\u001a\n0\nR\u0006\u0012\u0002\b\u00030\u000b\u00a2\u0006\u0002\u0010\fJ\b\u0010\r\u001a\u00020\u000eH\u0016J\u0014\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010H\u0016J\u001c\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000e0\u00102\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u001c\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00150\u00102\u0006\u0010\u0017\u001a\u00020\u0015H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n0\nR\u0006\u0012\u0002\b\u00030\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/hsm/impl/HsmUpdateableSecurityModule;",
         "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/UpdateableSecurityModule;",
         "Ljava/lang/AutoCloseable;",
         "creator",
         "Lcom/bosch/ebike/diagnostic/domain/hsm/impl/HsmServiceImpl;",
         "decoder",
         "Lcom/bosch/obc/bes/commons/cvc/CvcDecoder;",
         "serialNumber",
         "",
         "updateSession",
         "Lcom/bosch/ebike/diagnostic/domain/hsm/HsmDriver$WithSession;",
         "Lcom/bosch/ebike/diagnostic/domain/hsm/HsmDriver;",
         "(Lcom/bosch/ebike/diagnostic/domain/hsm/impl/HsmServiceImpl;Lcom/bosch/obc/bes/commons/cvc/CvcDecoder;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/domain/hsm/HsmDriver$WithSession;)V",
         "close",
         "",
         "getCertificateChain",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/UpdateableSecurityModule$CertChain;",
         "putOrUpdateCertificateChain",
         "chainBytes",
         "",
         "signEddsa",
         "msg",
         "eds-domain-hsm"
   }
)
public final class HsmUpdateableSecurityModule implements UpdateableSecurityModule, AutoCloseable {
   @NotNull
   private final HsmServiceImpl creator;
   @NotNull
   private final CvcDecoder decoder;
   @NotNull
   private final String serialNumber;
   @NotNull
   private final HsmDriver<?>.WithSession updateSession;

   public HsmUpdateableSecurityModule(
      @NotNull HsmServiceImpl creator, @NotNull CvcDecoder decoder, @NotNull String serialNumber, @NotNull HsmDriver<?>.WithSession updateSession
   ) {
      super();
      Intrinsics.checkNotNullParameter(creator, "creator");
      Intrinsics.checkNotNullParameter(decoder, "decoder");
      Intrinsics.checkNotNullParameter(serialNumber, "serialNumber");
      Intrinsics.checkNotNullParameter(updateSession, "updateSession");
      this.creator = creator;
      this.decoder = decoder;
      this.serialNumber = serialNumber;
      this.updateSession = updateSession;
   }

   @NotNull
   @Override
   public Either<ErrorResult, CertChain> getCertificateChain() {
      Either certChainResult = this.updateSession
         .getPublicKey()
         .and(this.updateSession.getCertificateChain(), this.updateSession.getDeviceInfoSerial())
         .mapRight(HsmUpdateableSecurityModule::getCertificateChain$lambda$0);
      Intrinsics.checkNotNullExpressionValue(certChainResult, "updateSession.publicKey\n\u2026ateChain, serial)\n      }");
      return certChainResult;
   }

   @NotNull
   @Override
   public Either<ErrorResult, byte[]> signEddsa(@NotNull byte[] msg) {
      Intrinsics.checkNotNullParameter(msg, "msg");
      Either signatureResult = this.updateSession.signEddsa(msg);
      Intrinsics.checkNotNullExpressionValue(signatureResult, "updateSession.signEddsa(msg)");
      return signatureResult;
   }

   @NotNull
   @Override
   public Either<ErrorResult, Unit> putOrUpdateCertificateChain(@NotNull byte[] chainBytes) {
      Intrinsics.checkNotNullParameter(chainBytes, "chainBytes");
      Either updateResult = this.updateSession.putOrUpdateCertificateChain(chainBytes).andThen(x$0 -> HsmUpdateableSecurityModule.putOrUpdateCertificateChain$lambda$1(this, chainBytes, (Unit)x$0));
      Intrinsics.checkNotNullExpressionValue(updateResult, "updateSession.putOrUpdat\u2026erialNumber, chain)\n    }");
      return updateResult;
   }

   @Override
   public void close() {
      this.updateSession.close();
   }

   private static final CertChain getCertificateChain$lambda$0(Triple triple) {
      byte[] publicKey = (byte[])triple.component1();
      byte[] certificateChain = (byte[])triple.component2();
      String serial = (String)triple.component3();
      Intrinsics.checkNotNullExpressionValue(publicKey, "publicKey");
      Intrinsics.checkNotNullExpressionValue(certificateChain, "certificateChain");
      Intrinsics.checkNotNullExpressionValue(serial, "serial");
      return new CertChain(publicKey, certificateChain, serial);
   }

   private static final Either putOrUpdateCertificateChain$lambda$1(HsmUpdateableSecurityModule this$0, byte[] $chainBytes, Unit it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($chainBytes, "$chainBytes");
      List chain = this$0.decoder.decodeList($chainBytes);
      return this$0.creator.replaceDongleCacheEntry$eds_domain_hsm(this$0.serialNumber, chain);
   }
}
