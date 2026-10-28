package com.bosch.ebike.diagnostic.adapter.yubi;

enum Verbosity {
   QUIET((byte)0),
   INTERMEDIATE((byte)1),
   CRYPTO((byte)2),
   RAW((byte)4),
   INFO((byte)8),
   ERROR((byte)16),
   ALL((byte)-1);

   final byte value;

   Verbosity(byte value) {
      this.value = value;
   }
}
