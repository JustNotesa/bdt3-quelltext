package com.bosch.ebike.diagnostic.service.bes2.container.cff.impl.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B8\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000bR\u001c\u0010\u0007\u001a\u00020\b\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006\u0016",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/impl/data/AbsMetaInfo;",
         "",
         "fileName",
         "",
         "id",
         "keyIv",
         "",
         "crc32",
         "Lkotlin/UInt;",
         "signatureSalt",
         "signatureValue",
         "(Ljava/lang/String;Ljava/lang/String;[BI[B[BLkotlin/jvm/internal/DefaultConstructorMarker;)V",
         "getCrc32-pVg5ArA",
         "()I",
         "I",
         "getFileName",
         "()Ljava/lang/String;",
         "getId",
         "getKeyIv",
         "()[B",
         "getSignatureSalt",
         "getSignatureValue",
         "eds-domain-bes2-cff"
   }
)
public final class AbsMetaInfo {
   @NotNull
   private final String fileName;
   @NotNull
   private final String id;
   @NotNull
   private final byte[] keyIv;
   private final int crc32;
   @NotNull
   private final byte[] signatureSalt;
   @NotNull
   private final byte[] signatureValue;

   private AbsMetaInfo(String fileName, String id, byte[] keyIv, int crc32, byte[] signatureSalt, byte[] signatureValue) {
      this.fileName = fileName;
      this.id = id;
      this.keyIv = keyIv;
      this.crc32 = crc32;
      this.signatureSalt = signatureSalt;
      this.signatureValue = signatureValue;
   }

   @NotNull
   public final String getFileName() {
      return this.fileName;
   }

   @NotNull
   public final String getId() {
      return this.id;
   }

   @NotNull
   public final byte[] getKeyIv() {
      return this.keyIv;
   }

   public final int getCrc32$pVg5ArA() {
      return this.crc32;
   }

   @NotNull
   public final byte[] getSignatureSalt() {
      return this.signatureSalt;
   }

   @NotNull
   public final byte[] getSignatureValue() {
      return this.signatureValue;
   }

   public AbsMetaInfo(
      String fileName, String id, byte[] keyIv, int crc32, byte[] signatureSalt, byte[] signatureValue, DefaultConstructorMarker $constructor_marker
   ) {
      this(fileName, id, keyIv, crc32, signatureSalt, signatureValue);
   }
}
