package com.bosch.ebike.diagnostic.domain.crypto;

import com.bosch.ebike.diagnostic.base.domain.hsm.blacklist.BdpBlacklist;
import com.bosch.ebike.diagnostic.base.domain.hsm.blacklist.CertificateIdentifier;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.container.Container;
import com.bosch.ebike.diagnostic.common.common.container.ContainerParser;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.obc.bes.commons.cvc.CvcDecoder;
import com.bosch.obc.bes.commons.cvc.exception.CvcDecodeException;
import com.bosch.obc.bes.commons.cvc.model.Bes3Certificate;
import java.io.IOException;
import java.io.InputStream;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BdpBlacklistParser {
   private static final Logger LOGGER = LoggerFactory.getLogger(BdpBlacklistParser.class);
   protected static final CvcDecoder decoder = new CvcDecoder();
   public static final String BLACKLIST_FILE_NAME = "BDPExclude";
   public static final String HEADER_MAGIC_BLACKLIST_STRING = "BDPBLCKLST";

   private static String getCertSN(CertificateIdentifier oneCertId) {
      return new String(oneCertId.getCertificateSerialNumber().toByteArray());
   }

   public Optional<List<String>> parse(InputStream inputStream) throws IOException, SecurityException {
      ContainerParser containerParser = new ContainerParser();
      Optional<Container> containerOptional = containerParser.parseContainer(inputStream, "BDPBLCKLST");
      List<String> blacklist = null;
      if (containerOptional.isPresent()) {
         Container container = containerOptional.get();

         try {
            List<Bes3Certificate> certChain = decoder.decodeList(container.getCertificates());
            Either<ErrorResult, CertificateVerifier.KnownRoot> certChainCheckResult = CertificateVerifier.validateCertificateChainStatic(certChain);
            Bes3Certificate blacklistSignerCert = certChain.get(certChain.size() - 1);
            byte[] signedBytes = ByteBuffer.allocate(container.getHeaderBytes().length + container.getPayload().length)
               .put(container.getHeaderBytes())
               .put(container.getPayload())
               .array();
            boolean verifySignature = CertificateVerifier.verifySignature(
               signedBytes, container.getSignature(), blacklistSignerCert.getBody().getPublicKey().getKey()
            );
            if (certChainCheckResult.isLeft() || !verifySignature) {
               throw new SecurityException("Found invalid signature in Blocklist file");
            }

            BdpBlacklist bdpBlacklist = BdpBlacklist.parseFrom(container.getPayload());
            blacklist = bdpBlacklist.getEntriesList().stream().map(BdpBlacklistParser::getCertSN).collect(Collectors.toCollection(ArrayList::new));
         } catch (BufferUnderflowException e) {
            throw new SecurityException("Found invalid Blocklist file");
         } catch (CvcDecodeException e) {
            throw new SecurityException("Found invalid certificate bytes in Blocklist file");
         } catch (NullPointerException e) {
            LOGGER.error("NPE from CVCDecoder and failed parsing manipulated Blocklist file.");
            throw new SecurityException("CVCDecoder failed parsing it and threw NPE.");
         }

         LOGGER.info("Find {} serial numbers in blacklist.", blacklist.size());
      }

      return Optional.ofNullable(blacklist);
   }

   public boolean isBlacklisted(String dongleCertSerialNumber, InputStream inputStream) throws IOException {
      String blacklistIsNull = "blacklist is null";
      if (inputStream == null) {
         throw new IOException(blacklistIsNull);
      }

      Optional<List<String>> blacklist = this.parse(inputStream);
      return !blacklist.isPresent()
         ? false
         : blacklist.get().contains(dongleCertSerialNumber.toUpperCase()) || blacklist.get().contains(dongleCertSerialNumber.toLowerCase());
   }
}
