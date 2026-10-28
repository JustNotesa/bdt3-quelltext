package com.bosch.ebike.diagnostic.common.common.container;

public class Container {
   private final Header header;
   private final byte[] payload;
   private final byte[] signature;
   private final byte[] certificates;

   public Container(Header header, byte[] payload, byte[] signature, byte[] certificates) {
      this.header = header;
      this.payload = payload;
      this.signature = signature;
      this.certificates = certificates;
   }

   public Header getHeader() {
      return this.header;
   }

   public byte[] getHeaderBytes() {
      return this.header.getBytes();
   }

   public byte[] getPayload() {
      return this.payload;
   }

   public byte[] getSignature() {
      return this.signature;
   }

   public byte[] getCertificates() {
      return this.certificates;
   }
}
