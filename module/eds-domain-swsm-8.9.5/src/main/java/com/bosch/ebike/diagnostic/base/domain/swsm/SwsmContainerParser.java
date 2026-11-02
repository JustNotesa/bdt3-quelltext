package com.bosch.ebike.diagnostic.base.domain.swsm;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.container.Container;
import com.bosch.ebike.diagnostic.common.common.container.ContainerParser;
import com.bosch.ebike.diagnostic.common.common.container.FileAccessor;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.domain.crypto.CertificateVerifier;
import com.bosch.ebike.diagnostic.domain.crypto.CertificateVerifier.KnownRoot;
import com.bosch.obc.bes.commons.cvc.CvcDecoder;
import com.bosch.obc.bes.commons.cvc.model.Bes3Certificate;
import com.google.protobuf.ByteString;
import com.google.protobuf.InvalidProtocolBufferException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.chrono.ChronoZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0005\u00a2\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0007\u001a\u00020\bJ\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\u00042\u0006\u0010\u000b\u001a\u00020\u0006J \u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\r0\u00042\u0006\u0010\u000b\u001a\u00020\u0006J\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f0\u00042\u0006\u0010\u000b\u001a\u00020\u0006J\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u00042\u0006\u0010\u000b\u001a\u00020\u0006J(\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00130\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u001c\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u0013J\"\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00042\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u001a\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001b0\u00042\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\b\u00a8\u0006\u001e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmContainerParser;",
         "Lcom/bosch/ebike/diagnostic/common/common/container/ContainerParser;",
         "()V",
         "extractSwSubstitutePkg",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwSubstitutePkg;",
         "container",
         "Lcom/bosch/ebike/diagnostic/common/common/container/Container;",
         "getCertificate",
         "Lcom/bosch/obc/bes/commons/cvc/model/Bes3Certificate;",
         "pkg",
         "getCertificates",
         "",
         "getExpirationDate",
         "Ljava/time/ZonedDateTime;",
         "isExpired",
         "",
         "openContainerFile",
         "Ljava/io/InputStream;",
         "path",
         "Ljava/nio/file/Path;",
         "fileExtension",
         "",
         "parseContainer",
         "inputStream",
         "validateContainerChain",
         "Lcom/bosch/ebike/diagnostic/domain/crypto/CertificateVerifier$KnownRoot;",
         "verifyContainerSignature",
         "Companion",
         "eds-domain-swsm"
   }
)
public class SwsmContainerParser extends ContainerParser {
   @NotNull
   public static final SwsmContainerParser.Companion Companion = new SwsmContainerParser.Companion(null);
   private static final Logger LOGGER = LoggerFactory.getLogger(SwsmContainerParser.class);
   @NotNull
   protected static final String MAGIC_IDENTIFIER = "BDPSWSUPKG";

   @NotNull
   public Either<ErrorResult, InputStream> openContainerFile(@Nullable Path path, @Nullable String fileExtension) {
      if (path != null && fileExtension != null) {
         Optional firstFile = FileAccessor.getFirstFileByExtension(path, fileExtension);
         if (firstFile.isEmpty()) {
            LOGGER.info("No Software Security Module file found.");
            Either noFileFoundResult = Either.left(SwsmError.NoSwsmFile.INSTANCE);
            Intrinsics.checkNotNullExpressionValue(noFileFoundResult, "left(SwsmError.NoSwsmFile)");
            return noFileFoundResult;
         }

         Either result;
         try {
            InputStream inputStream = new FileInputStream((File)firstFile.get());
            Either inputStreamResult = Either.right(inputStream);
            Intrinsics.checkNotNullExpressionValue(inputStreamResult, "{\n      val inputStream:\u2026.right(inputStream)\n    }");
            result = inputStreamResult;
         } catch (FileNotFoundException e) {
            Either fileNotFoundResult = Either.left(SwsmError.NoSwsmFile.INSTANCE);
            Intrinsics.checkNotNullExpressionValue(fileNotFoundResult, "{\n      Either.left(SwsmError.NoSwsmFile)\n    }");
            result = fileNotFoundResult;
         }

         return result;
      } else {
         LOGGER.error("Invalid path or extension.");
         Either invalidArgumentsResult = Either.left(SwsmError.InvalidArguments.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(invalidArgumentsResult, "left(SwsmError.InvalidArguments)");
         return invalidArgumentsResult;
      }
   }

   @NotNull
   public final Either<ErrorResult, Container> parseContainer(@NotNull Path path, @NotNull String fileExtension) {
      Intrinsics.checkNotNullParameter(path, "path");
      Intrinsics.checkNotNullParameter(fileExtension, "fileExtension");
      Either containerResult = this.openContainerFile(path, fileExtension).andThen(x$0 -> SwsmContainerParser.parseContainer$lambda$0(this, (InputStream)x$0));
      Intrinsics.checkNotNullExpressionValue(containerResult, "openContainerFile(path, \u2026tainer(inputStream)\n    }");
      return containerResult;
   }

   @NotNull
   public final Either<ErrorResult, Container> parseContainer(@Nullable InputStream inputStream) {
      Either result;
      try {
         Optional containerResult = this.parseContainer(inputStream, "BDPSWSUPKG");
         Either containerEither = containerResult.isEmpty() ? Either.left(SwsmError.NoSwsmContainer.INSTANCE) : Either.right(containerResult.get());
         Intrinsics.checkNotNullExpressionValue(containerEither, "{\n      val containerRes\u2026tainerResult.get())\n    }");
         result = containerEither;
      } catch (Exception e) {
         LOGGER.error("Could not parse container: {}", e.getMessage());
         Either parsingErrorResult = Either.left(new SwsmError.ParsingError("Could not parse container: " + e.getMessage()));
         Intrinsics.checkNotNullExpressionValue(parsingErrorResult, "{\n      LOGGER.error(\"Co\u2026er: \" + e.message))\n    }");
         result = parsingErrorResult;
      }

      return result;
   }

   @NotNull
   public final Either<ErrorResult, KnownRoot> validateContainerChain(@NotNull Container container) {
      Intrinsics.checkNotNullParameter(container, "container");
      CvcDecoder cvcDecoder = new CvcDecoder();
      byte[] certificates = container.getCertificates();
      Intrinsics.checkNotNullExpressionValue(certificates, "container.certificates");
      List chain = cvcDecoder.decodeList(certificates);
      Either validationResult = CertificateVerifier.validateCertificateChainStatic(chain);
      Intrinsics.checkNotNullExpressionValue(validationResult, "validateCertificateChainStatic(chain)");
      return validationResult;
   }

   @NotNull
   public final Either<ErrorResult, ZonedDateTime> getExpirationDate(@NotNull SwSubstitutePkg pkg) {
      Intrinsics.checkNotNullParameter(pkg, "pkg");
      // Typisiertes Either: sonst ist der Parameter von andThen(...) nur Object und die
      // Methodenreferenz passt nicht (Bytecode: andThen auf Either<ErrorResult, Bes3Certificate>).
      Either<ErrorResult, Bes3Certificate> bes3Certificate = this.getCertificate(pkg);
      Either expirationDateResult = bes3Certificate.andThen(SwsmContainerParser::getExpirationDate$lambda$1);
      Intrinsics.checkNotNullExpressionValue(expirationDateResult, "bes3Certificate.andThen \u2026ay(ZoneOffset.UTC))\n    }");
      return expirationDateResult;
   }

   @NotNull
   public final Either<ErrorResult, Boolean> isExpired(@NotNull SwSubstitutePkg pkg) {
      Intrinsics.checkNotNullParameter(pkg, "pkg");
      Either expiredResult = this.getExpirationDate(pkg).mapRight(SwsmContainerParser::isExpired$lambda$2);
      Intrinsics.checkNotNullExpressionValue(expiredResult, "getExpirationDate(pkg).m\u2026m(LocalDate.now()))\n    }");
      return expiredResult;
   }

   public final boolean verifyContainerSignature(@NotNull Container container) {
      Intrinsics.checkNotNullParameter(container, "container");
      CvcDecoder cvcDecoder = new CvcDecoder();
      byte[] certificates = container.getCertificates();
      Intrinsics.checkNotNullExpressionValue(certificates, "container.certificates");
      List chain = cvcDecoder.decodeList(certificates);
      byte[] key = ((Bes3Certificate)chain.get(chain.size() - 1)).getBody().getPublicKey().getKey();
      byte[] signedBytes = ByteBuffer.allocate(container.getHeaderBytes().length + container.getPayload().length)
         .put(container.getHeaderBytes())
         .put(container.getPayload())
         .array();
      boolean signatureVerificationResult = CertificateVerifier.verifySignature(signedBytes, container.getSignature(), key);
      LOGGER.info("Signature validation result: {}", signatureVerificationResult);
      return signatureVerificationResult;
   }

   @NotNull
   public final Either<ErrorResult, SwSubstitutePkg> extractSwSubstitutePkg(@NotNull Container container) {
      Intrinsics.checkNotNullParameter(container, "container");

      Either result;
      try {
         Either swSubstitutePkgResult = Either.right(SwSubstitutePkg.parseFrom(container.getPayload()));
         Intrinsics.checkNotNullExpressionValue(swSubstitutePkgResult, "{\n      Either.right(SwS\u2026container.payload))\n    }");
         result = swSubstitutePkgResult;
      } catch (InvalidProtocolBufferException e) {
         LOGGER.error("Could not parse SwSubstitutePkg: {}", e.getMessage());
         Either parsingErrorResult = Either.left(new SwsmError.SwSubstitutePkgParsingError("Could not parse SwSubstitutePkg: " + e.getMessage()));
         Intrinsics.checkNotNullExpressionValue(parsingErrorResult, "{\n      LOGGER.error(\"Co\u2026kg: \" + e.message))\n    }");
         result = parsingErrorResult;
      }

      return result;
   }

   @NotNull
   public final Either<ErrorResult, Bes3Certificate> getCertificate(@NotNull SwSubstitutePkg pkg) {
      Intrinsics.checkNotNullParameter(pkg, "pkg");
      if (pkg.getCertificatesCount() == 0) {
         Either noCertificatesResult = Either.left(new SwsmError.SwSubstitutePkgParsingError("No certificates available"));
         Intrinsics.checkNotNullExpressionValue(noCertificatesResult, "left(SwSubstitutePkgPars\u2026certificates available\"))");
         return noCertificatesResult;
      } else {
         ByteString cert = pkg.getCertificates(pkg.getCertificatesList().size() - 1);
         CvcDecoder cvcDecoder = new CvcDecoder();
         byte[] certificateBytes = cert.toByteArray();
         Intrinsics.checkNotNullExpressionValue(certificateBytes, "cert.toByteArray()");
         Bes3Certificate bes3Certificate = cvcDecoder.decode(certificateBytes);
         Either certificateResult = Either.right(bes3Certificate);
         Intrinsics.checkNotNullExpressionValue(certificateResult, "right(bes3Certificate)");
         return certificateResult;
      }
   }

   @NotNull
   public final Either<ErrorResult, List<Bes3Certificate>> getCertificates(@NotNull SwSubstitutePkg pkg) {
      Intrinsics.checkNotNullParameter(pkg, "pkg");
      if (pkg.getCertificatesCount() == 0) {
         Either noCertificatesResult = Either.left(new SwsmError.SwSubstitutePkgParsingError("No certificates available"));
         Intrinsics.checkNotNullExpressionValue(noCertificatesResult, "left(SwSubstitutePkgPars\u2026certificates available\"))");
         return noCertificatesResult;
      } else {
         List cert = pkg.getCertificatesList();
         ArrayList certList = new ArrayList();
         cert.forEach(x$0 -> SwsmContainerParser.getCertificates$lambda$3(certList, (ByteString)x$0));
         Either certificatesResult = Either.right(certList);
         Intrinsics.checkNotNullExpressionValue(certificatesResult, "right(certList)");
         return certificatesResult;
      }
   }

   private static final Either parseContainer$lambda$0(SwsmContainerParser this$0, InputStream inputStream) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      return this$0.parseContainer(inputStream);
   }

   private static final Either getExpirationDate$lambda$1(Bes3Certificate certificate) {
      LocalDate expires = certificate.getBody().getExpirationDay();
      LOGGER.info("expires: {}", expires);
      return Either.right(expires.atStartOfDay(ZoneOffset.UTC));
   }

   private static final Boolean isExpired$lambda$2(ZonedDateTime date) {
      Intrinsics.checkNotNullParameter(date, "date");
      return date.isBefore(ChronoZonedDateTime.from(LocalDate.now()));
   }

   private static final void getCertificates$lambda$3(ArrayList $certList, ByteString certificate) {
      Intrinsics.checkNotNullParameter($certList, "$certList");
      Intrinsics.checkNotNullParameter(certificate, "certificate");
      CvcDecoder cvcDecoder = new CvcDecoder();
      byte[] certificateBytes = certificate.toByteArray();
      Intrinsics.checkNotNullExpressionValue(certificateBytes, "certificate.toByteArray()");
      $certList.add(cvcDecoder.decode(certificateBytes));
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0084T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmContainerParser$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "MAGIC_IDENTIFIER",
            "",
            "eds-domain-swsm"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
