package com.bosch.ebike.diagnostic.adapter.yubi;

import com.sun.jna.Library;
import com.sun.jna.Pointer;
import com.sun.jna.Structure;
import com.sun.jna.Structure.FieldOrder;
import com.sun.jna.ptr.ByteByReference;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.ptr.PointerByReference;
import com.sun.jna.ptr.ShortByReference;

public interface YubiHsmBinding extends Library {
   int yh_init();

   int yh_init_connector(String url, PointerByReference connectorPtr);

   int yh_connect(Pointer connector, int timeout);

   int yh_create_session_derived(Pointer connector, short sessionId, String password, int passwordLen, boolean shouldDeriveKey, PointerByReference sessionPtr);

   int yh_authenticate_session(Pointer session);

   int yh_util_sign_eddsa(Pointer session, short keyId, byte[] message, SizeT messageLen, byte[] signature, SizeTByReference signatureLen);

   int yh_util_get_opaque(Pointer session, short objectId, byte[] data, SizeTByReference dataLen);

   int yh_util_delete_object(Pointer session, short objectId, int objectType);

   int yh_util_import_opaque(Pointer session, ShortByReference objectId, byte[] name, short domains, byte[] capabilities, int algorithm, byte[] data, SizeT dataLen);

   int yh_util_close_session(Pointer session);

   int yh_destroy_session(PointerByReference sessionPtr);

   int yh_disconnect(Pointer connector);

   int yh_set_verbosity(Pointer connector, int level);

   int yh_exit();

   int yh_util_import_authentication_key_derived(
      Pointer session, ShortByReference objectId, byte[] name, short domains, byte[] capabilities, byte[] delegatedCapabilities, byte[] password, SizeT passwordLen
   );

   int yh_util_import_ed_key(Pointer session, ShortByReference objectId, byte[] name, short domains, byte[] capabilities, int algorithm, byte[] key);

   int yh_util_get_device_info(
      Pointer connector,
      ByteByReference majorVersion,
      ByteByReference minorVersion,
      ByteByReference patchVersion,
      IntByReference serialNumber,
      ByteByReference logTotal,
      ByteByReference logUsed,
      int[] algorithms,
      SizeTByReference algorithmsLen
   );

   int yh_util_generate_ed_key(Pointer session, ShortByReference objectId, byte[] name, short domains, byte[] capabilities, int algorithm);

   int yh_util_get_object_info(Pointer session, short objectId, int objectType, YubiHsmBinding.ObjectDescriptor info);

   int yh_util_get_public_key(Pointer session, short objectId, byte[] data, SizeTByReference dataLen, IntByReference algorithm);

   int yh_util_reset_device(Pointer session);

   @FieldOrder({"capabilities", "id", "len", "domains", "type", "algorithm", "sequence", "origin", "label", "delegated_capabilities"})
   class ObjectDescriptor extends Structure {
      public byte[] capabilities = Capability.emptyCapabilities();
      public short id;
      public short len;
      public short domains;
      public int type;
      public int algorithm;
      public byte sequence;
      public byte origin;
      public byte[] label = new byte[41];
      public byte[] delegated_capabilities = Capability.emptyCapabilities();
   }
}
