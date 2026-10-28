package com.bosch.ebike.diagnostic.adapter.yubi;

enum Algorithm {
   YH_ALGO_RSA_PKCS1_SHA1((byte)1),
   YH_ALGO_RSA_PKCS1_SHA256((byte)2),
   YH_ALGO_RSA_PKCS1_SHA384((byte)3),
   YH_ALGO_RSA_PKCS1_SHA512((byte)4),
   YH_ALGO_RSA_PSS_SHA1((byte)5),
   YH_ALGO_RSA_PSS_SHA256((byte)6),
   YH_ALGO_RSA_PSS_SHA384((byte)7),
   YH_ALGO_RSA_PSS_SHA512((byte)8),
   YH_ALGO_RSA_2048((byte)9),
   YH_ALGO_RSA_3072((byte)10),
   YH_ALGO_RSA_4096((byte)11),
   YH_ALGO_EC_P256((byte)12),
   YH_ALGO_EC_P384((byte)13),
   YH_ALGO_EC_P521((byte)14),
   YH_ALGO_EC_K256((byte)15),
   YH_ALGO_EC_BP256((byte)16),
   YH_ALGO_EC_BP384((byte)17),
   YH_ALGO_EC_BP512((byte)18),
   YH_ALGO_HMAC_SHA1((byte)19),
   YH_ALGO_HMAC_SHA256((byte)20),
   YH_ALGO_HMAC_SHA384((byte)21),
   YH_ALGO_HMAC_SHA512((byte)22),
   YH_ALGO_EC_ECDSA_SHA1((byte)23),
   YH_ALGO_EC_ECDH((byte)24),
   YH_ALGO_RSA_OAEP_SHA1((byte)25),
   YH_ALGO_RSA_OAEP_SHA256((byte)26),
   YH_ALGO_RSA_OAEP_SHA384((byte)27),
   YH_ALGO_RSA_OAEP_SHA512((byte)28),
   YH_ALGO_AES128_CCM_WRAP((byte)29),
   YH_ALGO_OPAQUE_DATA((byte)30),
   YH_ALGO_OPAQUE_X509_CERTIFICATE((byte)31),
   YH_ALGO_MGF1_SHA1((byte)32),
   YH_ALGO_MGF1_SHA256((byte)33),
   YH_ALGO_MGF1_SHA384((byte)34),
   YH_ALGO_MGF1_SHA512((byte)35),
   YH_ALGO_TEMPLATE_SSH((byte)36),
   YH_ALGO_AES128_YUBICO_OTP((byte)37),
   YH_ALGO_AES128_YUBICO_AUTHENTICATION((byte)38),
   YH_ALGO_AES192_YUBICO_OTP((byte)39),
   YH_ALGO_AES256_YUBICO_OTP((byte)40),
   YH_ALGO_AES192_CCM_WRAP((byte)41),
   YH_ALGO_AES256_CCM_WRAP((byte)42),
   YH_ALGO_EC_ECDSA_SHA256((byte)43),
   YH_ALGO_EC_ECDSA_SHA384((byte)44),
   YH_ALGO_EC_ECDSA_SHA512((byte)45),
   YH_ALGO_EC_ED25519((byte)46),
   YH_ALGO_EC_P224((byte)47),
   YH_ALGO_RSA_PKCS1_DECRYPT((byte)48),
   YH_ALGO_EC_P256_YUBICO_AUTHENTICATION((byte)49);

   final byte value;

   Algorithm(byte value) {
      this.value = value;
   }
}
