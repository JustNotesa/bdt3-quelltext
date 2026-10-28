package com.bosch.ebike.diagnostic.adapter.yubi;

import com.sun.jna.IntegerType;
import com.sun.jna.Native;

public class SizeT extends IntegerType {
   private static final long serialVersionUID = 1477120926028349582L;

   public SizeT() {
      super(Native.SIZE_T_SIZE, true);
   }

   public SizeT(long value) {
      super(Native.SIZE_T_SIZE, value, true);
   }
}
