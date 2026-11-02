package com.bosch.ebike.diagnostic.credentialmanager;

import com.sun.jna.LastErrorException;
import com.sun.jna.Pointer;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.ptr.PointerByReference;
import com.sun.jna.win32.StdCallLibrary;

public interface WindowsCredentialsAdvapi32 extends StdCallLibrary {
   boolean CredEnumerateW(String filter, int flags, IntByReference count, PointerByReference credentials) throws LastErrorException;

   boolean CredWriteW(RawCredentials credential, int flags) throws LastErrorException;

   boolean CredDeleteW(Pointer target, int type, int flags) throws LastErrorException;
}
