package com.bosch.ebike.diagnostic.common.common.container;

public class Header {
   private byte[] bytes;
   private byte[] magic;
   private byte version;
   private char signatureOffset;
   private char certificatesOffset;

   public Header(byte[] headerRawBytes, byte[] magic, byte version, char signatureOffset, char certificatesOffset) {
      this.bytes = headerRawBytes;
      this.magic = magic;
      this.version = version;
      this.signatureOffset = signatureOffset;
      this.certificatesOffset = certificatesOffset;
   }

   public byte[] getBytes() {
      return this.bytes;
   }

   public byte[] getMagic() {
      return this.magic;
   }

   public byte getVersion() {
      return this.version;
   }

   public char getSignatureOffset() {
      return this.signatureOffset;
   }

   public char getCertificatesOffset() {
      return this.certificatesOffset;
   }
}
