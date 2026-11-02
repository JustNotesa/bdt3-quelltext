package com.bosch.ebike.diagnostic.domain.securitymodule.obc.impl;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.RenewCertificateParameters;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Kms.Errors.ApiException;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Kms.Methods.RenewCertificate;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.CertificateAuthorityResponse;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.CertificateChainResponse;
import com.bosch.ebike.diagnostic.domain.crypto.CertificateVerifier;
import com.bosch.ebike.diagnostic.domain.securitymodule.api.UpdateableSecurityModule;
import com.bosch.ebike.diagnostic.domain.securitymodule.api.UpdateableSecurityModule.CertChain;
import com.bosch.ebike.diagnostic.domain.securitymodule.obc.api.SmUpdateService;
import com.bosch.obc.bes.commons.cvc.CvcDecoder;
import com.bosch.obc.bes.commons.cvc.CvcEncoder;
import com.bosch.obc.bes.commons.cvc.model.Bes3Certificate;
import com.google.inject.Inject;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty1;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\b\u0003\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0014J\u0015\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018H\u0000\u00a2\u0006\u0002\b\u0019J\u001c\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00150\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/securitymodule/obc/impl/SmUpdateServiceImpl;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "Lcom/bosch/ebike/diagnostic/domain/securitymodule/obc/api/SmUpdateService;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "certificateVerifier",
         "Lcom/bosch/ebike/diagnostic/domain/crypto/CertificateVerifier;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lcom/bosch/ebike/diagnostic/domain/crypto/CertificateVerifier;)V",
         "decoder",
         "Lcom/bosch/obc/bes/commons/cvc/CvcDecoder;",
         "encoder",
         "Lcom/bosch/obc/bes/commons/cvc/CvcEncoder;",
         "decodeChain",
         "",
         "Lcom/bosch/obc/bes/commons/cvc/model/Bes3Certificate;",
         "certificateChain",
         "",
         "decodeRenewCertificateError",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "e",
         "doInit",
         "",
         "encodeObcResult",
         "response",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CertificateChainResponse;",
         "encodeObcResult$eds_domain_securitymodule_obc",
         "updateHsm",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "sm",
         "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/UpdateableSecurityModule;",
         "eds-domain-securitymodule-obc"
   }
)
public final class SmUpdateServiceImpl extends AbstractService implements SmUpdateService {
   @NotNull
   private final Bus bus;
   @NotNull
   private final CertificateVerifier certificateVerifier;
   @NotNull
   private final CvcDecoder decoder;
   @NotNull
   private final CvcEncoder encoder;

   @Inject
   private SmUpdateServiceImpl(Bus bus, CertificateVerifier certificateVerifier) {
      super(CollectionsKt.emptyList());
      this.bus = bus;
      this.certificateVerifier = certificateVerifier;
      this.decoder = new CvcDecoder();
      this.encoder = new CvcEncoder();
   }

   @Override
   protected void doInit() {
   }

   @NotNull
   @Override
   public Either<ErrorResult, Unit> updateHsm(@NotNull UpdateableSecurityModule sm) {
      Intrinsics.checkNotNullParameter(sm, "sm");
      Either result = sm.getCertificateChain().andThen(x$0 -> SmUpdateServiceImpl.updateHsm$lambda$1(this, sm, (CertChain)x$0)).andThen(x$0 -> SmUpdateServiceImpl.updateHsm$lambda$3(this, sm, (CertificateChainResponse)x$0));
      Intrinsics.checkNotNullExpressionValue(result, "sm.getCertificateChain()\u2026ain(chainBytes) }\n      }");
      return result;
   }

   private final List<Bes3Certificate> decodeChain(byte[] certificateChain) {
      return this.decoder.decodeList(certificateChain);
   }

   @NotNull
   public final byte[] encodeObcResult$eds_domain_securitymodule_obc(@NotNull CertificateChainResponse response) {
      Intrinsics.checkNotNullParameter(response, "response");
      KProperty1 var$tmp0 = (KProperty1)SmUpdateServiceImpl.encodeObcResult$allCerts$2.INSTANCE;
      ArrayList allCerts = (ArrayList)response.getCertificateAuthorityChain()
         .stream()
         .sorted(Comparator.comparingInt(SmUpdateServiceImpl::encodeObcResult$lambda$4))
         .map(x$0 -> SmUpdateServiceImpl.encodeObcResult$lambda$5(var$tmp0, (CertificateAuthorityResponse)x$0))
         .map(x$0 -> SmUpdateServiceImpl.encodeObcResult$lambda$6(this, (String)x$0))
         .collect(Collectors.toCollection(SmUpdateServiceImpl::encodeObcResult$lambda$7));
      allCerts.add(this.decoder.decode(response.getCertificate()));
      CvcEncoder encoderValue = this.encoder;
      Intrinsics.checkNotNullExpressionValue(allCerts, "allCerts");
      return encoderValue.encode(allCerts);
   }

   private final ErrorResult decodeRenewCertificateError(ErrorResult e) {
      if (e instanceof ApiException) {
         Integer serverStatusCode = ((ApiException)e).getStatusCode();
         if (serverStatusCode != null && 451 == serverStatusCode) {
            return SmUpdateService.Blacklisted.INSTANCE;
         }
      }

      return new SmUpdateService.ObcError(e);
   }

   private static final ErrorResult updateHsm$lambda$1$lambda$0(SmUpdateServiceImpl this$0, ErrorResult e) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(e, "e");
      return this$0.decodeRenewCertificateError(e);
   }

   private static final Either updateHsm$lambda$1(SmUpdateServiceImpl this$0, UpdateableSecurityModule $sm, CertChain certChain) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($sm, "$sm");
      List chain = this$0.decodeChain(certChain.getCertificateChain());
      Bes3Certificate existingCertificate = (Bes3Certificate)chain.get(chain.size() - 1);
      return this$0.bus
         .rpcSync(
            RenewCertificate.INSTANCE,
            new RenewCertificateParameters(
               certChain.getPublicKey(), existingCertificate, certChain.getSerialNumber(), new SmUpdateServiceImpl.updateHsm$1$1($sm)
            )
         )
         .mapLeft(x$0 -> SmUpdateServiceImpl.updateHsm$lambda$1$lambda$0(this$0, (ErrorResult)x$0));
   }

   private static final Either updateHsm$lambda$3$lambda$2(UpdateableSecurityModule $sm, byte[] $chainBytes) {
      Intrinsics.checkNotNullParameter($sm, "$sm");
      Intrinsics.checkNotNullParameter($chainBytes, "$chainBytes");
      return $sm.putOrUpdateCertificateChain($chainBytes);
   }

   private static final Either updateHsm$lambda$3(SmUpdateServiceImpl this$0, UpdateableSecurityModule $sm, CertificateChainResponse result) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($sm, "$sm");
      Intrinsics.checkNotNullParameter(result, "result");
      byte[] chainBytes = this$0.encodeObcResult$eds_domain_securitymodule_obc(result);
      List chain = this$0.decodeChain(chainBytes);
      return this$0.certificateVerifier.validateCertificateChain(chain).sequence(() -> SmUpdateServiceImpl.updateHsm$lambda$3$lambda$2($sm, chainBytes));
   }

   private static final int encodeObcResult$lambda$4(CertificateAuthorityResponse certificateAuthorityResponse) {
      Intrinsics.checkNotNullParameter(certificateAuthorityResponse, "<name for destructuring parameter 0>");
      String ownerId = certificateAuthorityResponse.component1();
      return ownerId.length();
   }

   private static final String encodeObcResult$lambda$5(KProperty1 $tmp0, CertificateAuthorityResponse p0) {
      Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
      return (String)$tmp0.invoke(p0);
   }

   private static final Bes3Certificate encodeObcResult$lambda$6(SmUpdateServiceImpl this$0, String base64EncodedCertificate) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(base64EncodedCertificate, "base64EncodedCertificate");
      return this$0.decoder.decode(base64EncodedCertificate);
   }

   private static final ArrayList encodeObcResult$lambda$7() {
      return new ArrayList();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0003",
      d2 = {"<anonymous>", "", "b", "invoke"}
   )
   static final class updateHsm$1$1 extends Lambda<byte[]> implements Function1<byte[], byte[]> {
      final UpdateableSecurityModule $sm;

      updateHsm$1$1(UpdateableSecurityModule $sm) {
         super(1);
         this.$sm = $sm;
      }

      @NotNull
      public final byte[] invoke(@NotNull byte[] b) {
         Intrinsics.checkNotNullParameter(b, "b");
         Object signature = this.$sm.signEddsa(b).orElse(new byte[0]);
         Intrinsics.checkNotNullExpressionValue(signature, "sm.signEddsa(b).orElse(ByteArray(0))");
         return (byte[])signature;
      }
   }

   // REKONSTRUIERT aus Bytecode: synthetische Kotlin-Property-Referenz CertificateAuthorityResponse::certificate (von Vineflower weggelassen)
   static final class encodeObcResult$allCerts$2 extends kotlin.jvm.internal.PropertyReference1Impl {
      public static final SmUpdateServiceImpl.encodeObcResult$allCerts$2 INSTANCE = new SmUpdateServiceImpl.encodeObcResult$allCerts$2();

      encodeObcResult$allCerts$2() {
         super(com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.CertificateAuthorityResponse.class, "certificate", "getCertificate()Ljava/lang/String;", 0);
      }

      @Override
      public Object get(Object receiver0) {
         return ((com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.CertificateAuthorityResponse)receiver0).getCertificate();
      }
   }
}
