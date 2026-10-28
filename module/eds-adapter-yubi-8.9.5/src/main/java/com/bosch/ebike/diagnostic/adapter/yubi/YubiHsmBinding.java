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

   int yh_init_connector(String var1, PointerByReference var2);

   int yh_connect(Pointer var1, int var2);

   int yh_create_session_derived(Pointer var1, short var2, String var3, int var4, boolean var5, PointerByReference var6);

   int yh_authenticate_session(Pointer var1);

   int yh_util_sign_eddsa(Pointer var1, short var2, byte[] var3, SizeT var4, byte[] var5, SizeTByReference var6);

   int yh_util_get_opaque(Pointer var1, short var2, byte[] var3, SizeTByReference var4);

   int yh_util_delete_object(Pointer var1, short var2, int var3);

   int yh_util_import_opaque(Pointer var1, ShortByReference var2, byte[] var3, short var4, byte[] var5, int var6, byte[] var7, SizeT var8);

   int yh_util_close_session(Pointer var1);

   int yh_destroy_session(PointerByReference var1);

   int yh_disconnect(Pointer var1);

   int yh_set_verbosity(Pointer var1, int var2);

   int yh_exit();

   int yh_util_import_authentication_key_derived(
      Pointer var1, ShortByReference var2, byte[] var3, short var4, byte[] var5, byte[] var6, byte[] var7, SizeT var8
   );

   int yh_util_import_ed_key(Pointer var1, ShortByReference var2, byte[] var3, short var4, byte[] var5, int var6, byte[] var7);

   int yh_util_get_device_info(
      Pointer var1,
      ByteByReference var2,
      ByteByReference var3,
      ByteByReference var4,
      IntByReference var5,
      ByteByReference var6,
      ByteByReference var7,
      int[] var8,
      SizeTByReference var9
   );

   int yh_util_generate_ed_key(Pointer var1, ShortByReference var2, byte[] var3, short var4, byte[] var5, int var6);

   int yh_util_get_object_info(Pointer var1, short var2, int var3, YubiHsmBinding.ObjectDescriptor var4);

   int yh_util_get_public_key(Pointer var1, short var2, byte[] var3, SizeTByReference var4, IntByReference var5);

   int yh_util_reset_device(Pointer var1);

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
