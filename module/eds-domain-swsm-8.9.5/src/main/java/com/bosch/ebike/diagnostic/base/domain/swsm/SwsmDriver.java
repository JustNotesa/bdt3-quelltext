package com.bosch.ebike.diagnostic.base.domain.swsm;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.container.Container;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.domain.crypto.SecurityModuleDriver;
import com.bosch.ebike.diagnostic.domain.crypto.CertificateVerifier.KnownRoot;
import com.bosch.obc.bes.commons.cvc.CvcEncoder;
import com.bosch.obc.bes.commons.cvc.model.Bes3Certificate;
import com.bosch.obc.bes.commons.cvc.model.Bes3CertificateBody;
import com.google.inject.Inject;
import com.google.inject.name.Named;
import java.time.ZonedDateTime;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.bouncycastle.crypto.params.Ed25519PrivateKeyParameters;
import org.bouncycastle.crypto.signers.Ed25519Signer;
import org.bouncycastle.util.encoders.Hex;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\u0018\u0000 42\u00020\u0001:\u00014B\u0019\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010+\u001a\u00020,H\u0016J\u0014\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020.0\bH\u0016J\u0014\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020.0\bH\u0016J\u001c\u00100\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020.0\b2\u0006\u00101\u001a\u00020.H\u0016J\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001b0\bJ\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00170\bR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8F\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R'\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0\b8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000f\u0010\fR'\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00130\b8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0014\u0010\fR\u0011\u0010\u0016\u001a\u00020\u00178F\u00a2\u0006\u0006\u001a\u0004\b\u0016\u0010\u0018R\u001d\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00170\b8F\u00a2\u0006\u0006\u001a\u0004\b\u0019\u0010\fR'\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001b0\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001d\u0010\u0011\u001a\u0004\b\u001c\u0010\fR'\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00170\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b \u0010\u0011\u001a\u0004\b\u001f\u0010\fR\u001d\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\"0\b8F\u00a2\u0006\u0006\u001a\u0004\b#\u0010\fR\u001d\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020%0\b8F\u00a2\u0006\u0006\u001a\u0004\b&\u0010\fR'\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020(0\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b*\u0010\u0011\u001a\u0004\b)\u0010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00065",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmDriver;",
         "Lcom/bosch/ebike/diagnostic/domain/crypto/SecurityModuleDriver;",
         "config",
         "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmDriverConfig;",
         "swsmContainerParser",
         "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmContainerParser;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmDriverConfig;Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmContainerParser;)V",
         "certificate",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Lcom/bosch/obc/bes/commons/cvc/model/Bes3Certificate;",
         "getCertificate",
         "()Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "container",
         "Lcom/bosch/ebike/diagnostic/common/common/container/Container;",
         "getContainer",
         "container$delegate",
         "Lkotlin/Lazy;",
         "expirationDate",
         "Ljava/time/ZonedDateTime;",
         "getExpirationDate",
         "expirationDate$delegate",
         "isConnected",
         "",
         "()Z",
         "isExpired",
         "lazyCertificateChainValidationResult",
         "Lcom/bosch/ebike/diagnostic/domain/crypto/CertificateVerifier$KnownRoot;",
         "getLazyCertificateChainValidationResult",
         "lazyCertificateChainValidationResult$delegate",
         "lazySignatureVerificationResult",
         "getLazySignatureVerificationResult",
         "lazySignatureVerificationResult$delegate",
         "role",
         "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmRole;",
         "getRole",
         "serialNumber",
         "",
         "getSerialNumber",
         "swSubstitutePkg",
         "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwSubstitutePkg;",
         "getSwSubstitutePkg",
         "swSubstitutePkg$delegate",
         "close",
         "",
         "getCertificateChain",
         "",
         "getPublicKey",
         "signEddsa",
         "msg",
         "validateChain",
         "verifySignature",
         "Companion",
         "eds-domain-swsm"
   }
)
public final class SwsmDriver implements SecurityModuleDriver {
   @NotNull
   public static final SwsmDriver.Companion Companion = new SwsmDriver.Companion(null);
   @NotNull
   private final SwsmDriverConfig config;
   @NotNull
   private final SwsmContainerParser swsmContainerParser;
   @NotNull
   private final Lazy container$delegate;
   @NotNull
   private final Lazy swSubstitutePkg$delegate;
   @NotNull
   private final Lazy expirationDate$delegate;
   @NotNull
   private final Lazy lazyCertificateChainValidationResult$delegate;
   @NotNull
   private final Lazy lazySignatureVerificationResult$delegate;
   @NotNull
   public static final String CONFIG = "swsmdriver_config";

   @Inject
   public SwsmDriver(@Named("swsmdriver_config") @NotNull SwsmDriverConfig config, @NotNull SwsmContainerParser swsmContainerParser) {
      super();
      Intrinsics.checkNotNullParameter(config, "config");
      Intrinsics.checkNotNullParameter(swsmContainerParser, "swsmContainerParser");
      this.config = config;
      this.swsmContainerParser = swsmContainerParser;
      this.container$delegate = LazyKt.lazy(new SwsmDriver.container$2(this));
      this.swSubstitutePkg$delegate = LazyKt.lazy(new SwsmDriver.swSubstitutePkg$2(this));
      this.expirationDate$delegate = LazyKt.lazy(new SwsmDriver.expirationDate$2(this));
      this.lazyCertificateChainValidationResult$delegate = LazyKt.lazy(new SwsmDriver.lazyCertificateChainValidationResult$2(this));
      this.lazySignatureVerificationResult$delegate = LazyKt.lazy(new SwsmDriver.lazySignatureVerificationResult$2(this));
   }

   @NotNull
   public final Either<ErrorResult, Container> getContainer() {
      Lazy containerDelegate = this.container$delegate;
      return (Either<ErrorResult, Container>)containerDelegate.getValue();
   }

   private final Either<ErrorResult, SwSubstitutePkg> getSwSubstitutePkg() {
      Lazy swSubstitutePkgDelegate = this.swSubstitutePkg$delegate;
      Object swSubstitutePkgValue = swSubstitutePkgDelegate.getValue();
      Intrinsics.checkNotNullExpressionValue(swSubstitutePkgValue, "<get-swSubstitutePkg>(...)");
      return (Either<ErrorResult, SwSubstitutePkg>)swSubstitutePkgValue;
   }

   @NotNull
   public final Either<ErrorResult, ZonedDateTime> getExpirationDate() {
      Lazy expirationDateDelegate = this.expirationDate$delegate;
      Object expirationDateValue = expirationDateDelegate.getValue();
      Intrinsics.checkNotNullExpressionValue(expirationDateValue, "<get-expirationDate>(...)");
      return (Either<ErrorResult, ZonedDateTime>)expirationDateValue;
   }

   private final Either<ErrorResult, KnownRoot> getLazyCertificateChainValidationResult() {
      Lazy chainValidationDelegate = this.lazyCertificateChainValidationResult$delegate;
      Object chainValidationValue = chainValidationDelegate.getValue();
      Intrinsics.checkNotNullExpressionValue(chainValidationValue, "<get-lazyCertificateChainValidationResult>(...)");
      return (Either<ErrorResult, KnownRoot>)chainValidationValue;
   }

   private final Either<ErrorResult, Boolean> getLazySignatureVerificationResult() {
      Lazy signatureVerificationDelegate = this.lazySignatureVerificationResult$delegate;
      Object signatureVerificationValue = signatureVerificationDelegate.getValue();
      Intrinsics.checkNotNullExpressionValue(signatureVerificationValue, "<get-lazySignatureVerificationResult>(...)");
      return (Either<ErrorResult, Boolean>)signatureVerificationValue;
   }

   public final boolean isConnected() {
      return this.getSwSubstitutePkg().isRight();
   }

   @NotNull
   public final Either<ErrorResult, Boolean> isExpired() {
      Either expiredResult = this.getSwSubstitutePkg().andThen(x$0 -> SwsmDriver._get_isExpired_$lambda$0(this, (SwSubstitutePkg)x$0));
      Intrinsics.checkNotNullExpressionValue(expiredResult, "swSubstitutePkg.andThen \u2026erParser.isExpired(pkg) }");
      return expiredResult;
   }

   @NotNull
   public final Either<ErrorResult, KnownRoot> validateChain() {
      return this.getLazyCertificateChainValidationResult();
   }

   @NotNull
   public final Either<ErrorResult, Boolean> verifySignature() {
      return this.getLazySignatureVerificationResult();
   }

   @NotNull
   public final Either<ErrorResult, String> getSerialNumber() {
      Either serialNumberResult = this.getCertificate().mapRight(SwsmDriver::_get_serialNumber_$lambda$1);
      Intrinsics.checkNotNullExpressionValue(serialNumberResult, "certificate.mapRight { (\u2026ring(body.serialNumber) }");
      return serialNumberResult;
   }

   @NotNull
   public final Either<ErrorResult, SwsmRole> getRole() {
      Either roleResult = this.getCertificate().andThen(SwsmDriver::_get_role_$lambda$2);
      Intrinsics.checkNotNullExpressionValue(roleResult, "certificate.andThen { (b\u2026nvalidRole)\n      }\n    }");
      return roleResult;
   }

   @NotNull
   public final Either<ErrorResult, Bes3Certificate> getCertificate() {
      Either certificateResult = this.getSwSubstitutePkg().andThen(x$0 -> SwsmDriver._get_certificate_$lambda$3(this, (SwSubstitutePkg)x$0));
      Intrinsics.checkNotNullExpressionValue(certificateResult, "swSubstitutePkg.andThen \u2026ser.getCertificate(pkg) }");
      return certificateResult;
   }

   @NotNull
   @Override
   public Either<ErrorResult, byte[]> getPublicKey() {
      Either publicKeyResult = this.getSwSubstitutePkg().mapRight(SwsmDriver::getPublicKey$lambda$4);
      Intrinsics.checkNotNullExpressionValue(publicKeyResult, "swSubstitutePkg.mapRight\u2026publicKey.toByteArray() }");
      return publicKeyResult;
   }

   @NotNull
   @Override
   public Either<ErrorResult, byte[]> getCertificateChain() {
      // Cast auf Either<ErrorResult, List>: erlaubt die Typableitung von andThen(...) (R = List),
      // damit mapRight die Zertifikatsliste (List) statt Object erwartet.
      Either certificateChainResult = ((Either<ErrorResult, List>)this.getSwSubstitutePkg().andThen(x$0 -> SwsmDriver.getCertificateChain$lambda$5(this, (SwSubstitutePkg)x$0))).mapRight(SwsmDriver::getCertificateChain$lambda$6);
      Intrinsics.checkNotNullExpressionValue(certificateChainResult, "swSubstitutePkg\n      .a\u2026Encoder().encode(certs) }");
      return certificateChainResult;
   }

   @NotNull
   @Override
   public Either<ErrorResult, byte[]> signEddsa(@NotNull byte[] msg) {
      Intrinsics.checkNotNullParameter(msg, "msg");
      Either signatureResult = this.getSwSubstitutePkg().andThen(x$0 -> SwsmDriver.signEddsa$lambda$7(msg, (SwSubstitutePkg)x$0));
      Intrinsics.checkNotNullExpressionValue(signatureResult, "swSubstitutePkg.andThen \u2026enerateSignature())\n    }");
      return signatureResult;
   }

   @Override
   public void close() {
   }

   private static final Either _get_isExpired_$lambda$0(SwsmDriver this$0, SwSubstitutePkg pkg) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      SwsmContainerParser swsmContainerParser = this$0.swsmContainerParser;
      Intrinsics.checkNotNullExpressionValue(pkg, "pkg");
      return swsmContainerParser.isExpired(pkg);
   }

   private static final String _get_serialNumber_$lambda$1(Bes3Certificate certificate) {
      Intrinsics.checkNotNullParameter(certificate, "<name for destructuring parameter 0>");
      Bes3CertificateBody body = certificate.component1();
      return Hex.toHexString(body.getSerialNumber());
   }

   private static final Either _get_role_$lambda$2(Bes3Certificate certificate) {
      Intrinsics.checkNotNullParameter(certificate, "<name for destructuring parameter 0>");
      Bes3CertificateBody body = certificate.component1();
      byte ownerId = body.getOwnerId()[0];
      return ownerId == (byte)79 ? Either.right(SwsmRole.OEM) : (ownerId == (byte)83 ? Either.right(SwsmRole.SP) : Either.left(SwsmError.InvalidRole.INSTANCE));
   }

   private static final Either _get_certificate_$lambda$3(SwsmDriver this$0, SwSubstitutePkg pkg) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      SwsmContainerParser swsmContainerParser = this$0.swsmContainerParser;
      Intrinsics.checkNotNullExpressionValue(pkg, "pkg");
      return swsmContainerParser.getCertificate(pkg);
   }

   private static final byte[] getPublicKey$lambda$4(SwSubstitutePkg pkg) {
      return pkg.getPublicKey().toByteArray();
   }

   private static final Either getCertificateChain$lambda$5(SwsmDriver this$0, SwSubstitutePkg pkg) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      SwsmContainerParser swsmContainerParser = this$0.swsmContainerParser;
      Intrinsics.checkNotNullExpressionValue(pkg, "pkg");
      return swsmContainerParser.getCertificates(pkg);
   }

   private static final byte[] getCertificateChain$lambda$6(List certs) {
      CvcEncoder cvcEncoder = new CvcEncoder();
      Intrinsics.checkNotNullExpressionValue(certs, "certs");
      return cvcEncoder.encode(certs);
   }

   private static final Either signEddsa$lambda$7(byte[] $msg, SwSubstitutePkg pkg) {
      Intrinsics.checkNotNullParameter($msg, "$msg");
      Intrinsics.checkNotNullParameter(pkg, "pkg");
      Ed25519Signer signer = new Ed25519Signer();
      signer.init(true, new Ed25519PrivateKeyParameters(pkg.getPrivateKey().toByteArray()));
      signer.reset();
      signer.update($msg, 0, $msg.length);
      return Either.right(signer.generateSignature());
   }

   public static final SwsmContainerParser access$getSwsmContainerParser$p(SwsmDriver $this) {
      return $this.swsmContainerParser;
   }

   public static final SwsmDriverConfig access$getConfig$p(SwsmDriver $this) {
      return $this.config;
   }

   public static final Either access$getSwSubstitutePkg(SwsmDriver $this) {
      return $this.getSwSubstitutePkg();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005",
      d2 = {"Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmDriver$Companion;", "", "()V", "CONFIG", "", "eds-domain-swsm"}
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "Lcom/bosch/ebike/diagnostic/common/common/container/Container;",
            "invoke"
      }
   )
   static final class container$2 extends Lambda<Either<ErrorResult, Container>> implements Function0<Either<ErrorResult, Container>> {
      final SwsmDriver this$0;

      container$2(SwsmDriver $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, Container> invoke() {
         return SwsmDriver.access$getSwsmContainerParser$p(this.this$0)
            .parseContainer(SwsmDriver.access$getConfig$p(this.this$0).getPath(), SwsmDriver.access$getConfig$p(this.this$0).getExtension());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001aB\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004 \u0003* \u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00010\u0001H\n\u00a2\u0006\u0002\b\u0005",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "kotlin.jvm.PlatformType",
            "Ljava/time/ZonedDateTime;",
            "invoke"
      }
   )
   static final class expirationDate$2 extends Lambda<Either<ErrorResult, ZonedDateTime>> implements Function0<Either<ErrorResult, ZonedDateTime>> {
      final SwsmDriver this$0;

      expirationDate$2(SwsmDriver $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      public final Either<ErrorResult, ZonedDateTime> invoke() {
         return SwsmDriver.access$getSwSubstitutePkg(this.this$0).andThen(x$0 -> SwsmDriver.expirationDate$2.invoke$lambda$0(this.this$0, (SwSubstitutePkg)x$0));
      }

      private static final Either invoke$lambda$0(SwsmDriver this$0, SwSubstitutePkg pkg) {
         Intrinsics.checkNotNullParameter(this$0, "this$0");
         SwsmContainerParser swsmContainerParser = SwsmDriver.access$getSwsmContainerParser$p(this$0);
         Intrinsics.checkNotNullExpressionValue(pkg, "pkg");
         return swsmContainerParser.getExpirationDate(pkg);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001aB\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004 \u0003* \u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00010\u0001H\n\u00a2\u0006\u0002\b\u0005",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "kotlin.jvm.PlatformType",
            "Lcom/bosch/ebike/diagnostic/domain/crypto/CertificateVerifier$KnownRoot;",
            "invoke"
      }
   )
   static final class lazyCertificateChainValidationResult$2
      extends Lambda<Either<ErrorResult, KnownRoot>>
      implements Function0<Either<ErrorResult, KnownRoot>> {
      final SwsmDriver this$0;

      lazyCertificateChainValidationResult$2(SwsmDriver $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      public final Either<ErrorResult, KnownRoot> invoke() {
         return this.this$0.getContainer().andThen(x$0 -> SwsmDriver.lazyCertificateChainValidationResult$2.invoke$lambda$0(this.this$0, (Container)x$0));
      }

      private static final Either invoke$lambda$0(SwsmDriver this$0, Container container) {
         Intrinsics.checkNotNullParameter(this$0, "this$0");
         SwsmContainerParser swsmContainerParser = SwsmDriver.access$getSwsmContainerParser$p(this$0);
         Intrinsics.checkNotNullExpressionValue(container, "container");
         return swsmContainerParser.validateContainerChain(container);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001aB\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004 \u0003* \u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00010\u0001H\n\u00a2\u0006\u0002\b\u0005",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "kotlin.jvm.PlatformType",
            "",
            "invoke"
      }
   )
   static final class lazySignatureVerificationResult$2 extends Lambda<Either<ErrorResult, Boolean>> implements Function0<Either<ErrorResult, Boolean>> {
      final SwsmDriver this$0;

      lazySignatureVerificationResult$2(SwsmDriver $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      public final Either<ErrorResult, Boolean> invoke() {
         return this.this$0.getContainer().andThen(x$0 -> SwsmDriver.lazySignatureVerificationResult$2.invoke$lambda$0(this.this$0, (Container)x$0));
      }

      private static final Either invoke$lambda$0(SwsmDriver this$0, Container container) {
         Intrinsics.checkNotNullParameter(this$0, "this$0");
         SwsmContainerParser swsmContainerParser = SwsmDriver.access$getSwsmContainerParser$p(this$0);
         Intrinsics.checkNotNullExpressionValue(container, "container");
         return Either.right(swsmContainerParser.verifyContainerSignature(container));
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001aB\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004 \u0003* \u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00010\u0001H\n\u00a2\u0006\u0002\b\u0005",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "kotlin.jvm.PlatformType",
            "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwSubstitutePkg;",
            "invoke"
      }
   )
   static final class swSubstitutePkg$2 extends Lambda<Either<ErrorResult, SwSubstitutePkg>> implements Function0<Either<ErrorResult, SwSubstitutePkg>> {
      final SwsmDriver this$0;

      swSubstitutePkg$2(SwsmDriver $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      public final Either<ErrorResult, SwSubstitutePkg> invoke() {
         return this.this$0.getContainer().andThen(x$0 -> SwsmDriver.swSubstitutePkg$2.invoke$lambda$0(this.this$0, (Container)x$0));
      }

      private static final Either invoke$lambda$0(SwsmDriver this$0, Container container) {
         Intrinsics.checkNotNullParameter(this$0, "this$0");
         SwsmContainerParser swsmContainerParser = SwsmDriver.access$getSwsmContainerParser$p(this$0);
         Intrinsics.checkNotNullExpressionValue(container, "container");
         return swsmContainerParser.extractSwSubstitutePkg(container);
      }
   }
}
