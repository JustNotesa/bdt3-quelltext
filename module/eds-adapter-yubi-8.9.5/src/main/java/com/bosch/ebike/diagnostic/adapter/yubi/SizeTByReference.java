package com.bosch.ebike.diagnostic.adapter.yubi;

import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.ptr.ByReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SizeTByReference extends ByReference {
   private static final Logger LOGGER = LoggerFactory.getLogger(SizeTByReference.class);

   public SizeTByReference() {
      super(Native.SIZE_T_SIZE);
   }

   public SizeTByReference(long value) {
      this();
      this.setValue(new SizeT(value));
   }

   public void setValue(SizeT value) {
      Pointer p = this.getPointer();
      switch (Native.SIZE_T_SIZE) {
         case 1:
            p.setByte(0L, value.byteValue());
            break;
         case 2:
            p.setShort(0L, value.shortValue());
            break;
         case 3:
         case 5:
         case 6:
         case 7:
         default:
            LOGGER.error("Unknown length for setValue: {}", Native.SIZE_T_SIZE);
            break;
         case 4:
            p.setInt(0L, value.intValue());
            break;
         case 8:
            p.setLong(0L, value.longValue());
      }
   }

   public SizeT getValue() {
      Pointer p = this.getPointer();
      long x = 0L;
      switch (Native.SIZE_T_SIZE) {
         case 1:
            x = p.getByte(0L);
            break;
         case 2:
            x = p.getShort(0L);
            break;
         case 3:
         case 5:
         case 6:
         case 7:
         default:
            LOGGER.error("Unknown length for getValue: {}", Native.SIZE_T_SIZE);
            break;
         case 4:
            x = p.getInt(0L);
            break;
         case 8:
            x = p.getLong(0L);
      }

      return new SizeT(x);
   }
}
