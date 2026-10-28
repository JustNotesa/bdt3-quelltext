package com.bosch.ebike.diagnostic.credentialmanager;

import com.sun.jna.LastErrorException;
import com.sun.jna.Pointer;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.ptr.PointerByReference;
import com.sun.jna.win32.StdCallLibrary;

public interface WindowsCredentialsAdvapi32 extends StdCallLibrary {
   boolean CredEnumerateW(String var1, int var2, IntByReference var3, PointerByReference var4) throws LastErrorException;

   boolean CredWriteW(RawCredentials var1, int var2) throws LastErrorException;

   boolean CredDeleteW(Pointer var1, int var2, int var3) throws LastErrorException;
}
