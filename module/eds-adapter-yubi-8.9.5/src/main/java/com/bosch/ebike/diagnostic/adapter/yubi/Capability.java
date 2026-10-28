package com.bosch.ebike.diagnostic.adapter.yubi;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Set;

public enum Capability {
   GET_OPAQUE(1L),
   PUT_OPAQUE(2L),
   PUT_AUTHENTICATION_KEY(4L),
   PUT_ASYMMETRIC_KEY(8L),
   GENERATE_ASYMMETRIC_KEY(16L),
   SIGN_PKCS(32L),
   SIGN_PSS(64L),
   SIGN_ECDSA(128L),
   SIGN_EDDSA(256L),
   DECRYPT_PKCS(512L),
   DECRYPT_OAEP(1024L),
   DERIVE_ECDH(2048L),
   EXPORT_WRAPPED(4096L),
   IMPORT_WRAPPED(8192L),
   PUT_WRAP_KEY(16384L),
   GENERATE_WRAP_KEY(32768L),
   EXPORTABLE_UNDER_WRAP(65536L),
   SET_OPTION(131072L),
   GET_OPTION(262144L),
   GET_PSEUDO_RANDOM(524288L),
   PUT_MAC_KEY(1048576L),
   GENERATE_HMAC_KEY(2097152L),
   SIGN_HMAC(4194304L),
   VERIFY_HMAC(8388608L),
   GET_LOG_ENTRIES(16777216L),
   SIGN_SSH_CERTIFICATE(33554432L),
   GET_TEMPLATE(67108864L),
   PUT_TEMPLATE(134217728L),
   RESET_DEVICE(268435456L),
   DECRYPT_OTP(536870912L),
   CREATE_OTP_AEAD(1073741824L),
   RANDOMIZE_OTP_AEAD(2147483648L),
   REWRAP_FROM_OTP_AEAD_KEY(4294967296L),
   REWRAP_TO_OTP_AEAD_KEY(8589934592L),
   SIGN_ATTESTATION_CERTIFICATE(17179869184L),
   PUT_OTP_AEAD_KEY(34359738368L),
   GENERATE_OTP_AEAD_KEY(68719476736L),
   WRAP_DATA(137438953472L),
   UNWRAP_DATA(274877906944L),
   DELETE_OPAQUE(549755813888L),
   DELETE_AUTHENTICATION_KEY(1099511627776L),
   DELETE_ASYMMETRIC_KEY(2199023255552L),
   DELETE_WRAP_KEY(4398046511104L),
   DELETE_HMAC_KEY(8796093022208L),
   DELETE_TEMPLATE(17592186044416L),
   DELETE_OTP_AEAD_KEY(35184372088832L),
   CHANGE_AUTHENTICATION_KEY(70368744177664L);

   private final long value;

   Capability(long value) {
      this.value = value;
   }

   public long getValue() {
      return this.value;
   }

   public static byte[] encodeCapabilities(Set<Capability> capabilitySet) {
      Long result = capabilitySet.stream().map(Capability::getValue).reduce(0L, (c, l) -> l | c);
      byte[] resultBytes = new byte[8];
      ByteBuffer buf = ByteBuffer.wrap(resultBytes).order(ByteOrder.BIG_ENDIAN);
      buf.putLong(result);
      return resultBytes;
   }

   public static byte[] emptyCapabilities() {
      byte[] result = new byte[8];
      Arrays.fill(result, (byte)0);
      return result;
   }

   public static byte[] allCapabilities() {
      return new byte[]{0, 0, 127, -1, -1, -1, -1, -1};
   }
}
