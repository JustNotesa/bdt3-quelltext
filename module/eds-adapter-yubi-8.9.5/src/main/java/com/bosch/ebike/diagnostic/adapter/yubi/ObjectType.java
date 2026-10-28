package com.bosch.ebike.diagnostic.adapter.yubi;

enum ObjectType {
   YH_OPAQUE((byte)1),
   YH_AUTHENTICATION_KEY((byte)2),
   YH_ASYMETRIC_KEY((byte)3),
   YH_WRAP_KEY((byte)4),
   YH_HMAC_KEY((byte)5),
   YH_TEMPLATE((byte)6),
   YH_OTP_AEAD_KEY((byte)7),
   YH_PUBLIC_KEY((byte)-125);

   final byte value;

   ObjectType(byte value) {
      this.value = value;
   }
}
