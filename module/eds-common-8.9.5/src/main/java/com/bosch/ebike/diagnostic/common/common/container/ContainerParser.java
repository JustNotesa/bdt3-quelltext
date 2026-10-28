package com.bosch.ebike.diagnostic.common.common.container;

import java.io.IOException;
import java.io.InputStream;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ContainerParser {
   private String magicString;
   static final byte HEADER_VALID_VERSION = 1;
   static final int HEADER_SIZE = 15;
   private static final Logger LOGGER = LoggerFactory.getLogger(ContainerParser.class);
   public static final String ERROR_INVALID_INPUTSTREAM = "Parse error: Invalid Inputstream!";

   public Optional<Container> parseContainer(InputStream inputStream, String magicString) throws IOException {
      Container container = null;
      this.magicString = magicString;

      try {
         Optional<Header> headerOptional = this.parseHeader(inputStream, magicString);
         if (headerOptional.isPresent()) {
            Header header = headerOptional.get();
            byte[] payload = inputStream.readNBytes(header.getSignatureOffset() - 15);
            byte[] signature = inputStream.readNBytes(header.getCertificatesOffset() - header.getSignatureOffset());
            byte[] certificates = inputStream.readAllBytes();
            container = new Container(header, payload, signature, certificates);
         }
      } catch (IOException ioException) {
         LOGGER.error("Could not read from {}", inputStream);
         throw new IOException("Parse error: Invalid Inputstream!");
      } catch (BufferUnderflowException | IndexOutOfBoundsException | IllegalArgumentException ex) {
         LOGGER.error("Parse error: Invalid Inputstream!", ex);
         throw new IOException("Parse error: Invalid Inputstream!");
      }

      return Optional.ofNullable(container);
   }

   public Optional<Header> parseHeader(InputStream inputStream, String magicString) throws IOException {
      this.magicString = magicString;
      byte[] headerRawBytes = inputStream.readNBytes(15);
      ByteBuffer headerByteBuffer = ByteBuffer.wrap(headerRawBytes);
      headerByteBuffer.order(ByteOrder.LITTLE_ENDIAN);
      byte[] headerMagic = new byte[magicString.length()];
      headerByteBuffer.get(headerMagic, 0, magicString.length());
      byte version = headerByteBuffer.get();
      if (!this.isHeaderMagicAndVersionValid(headerMagic, version)) {
         return Optional.empty();
      }

      char signatureOffset = headerByteBuffer.getChar();
      char certificatesOffset = headerByteBuffer.getChar();
      Header header = new Header(headerRawBytes, headerMagic, version, signatureOffset, certificatesOffset);
      return Optional.of(header);
   }

   private boolean isHeaderMagicAndVersionValid(byte[] headerMagic, byte version) {
      return Arrays.compare(this.magicString.getBytes(), headerMagic) == 0 && version > 0;
   }
}
