package com.bosch.ebike.diagnostic.credentialmanager;

import com.sun.jna.Pointer;
import com.sun.jna.Structure;
import com.sun.jna.platform.win32.WinBase.FILETIME;
import java.util.List;

public class RawCredentials extends Structure {
   public int Flags;
   public int Type;
   public Pointer TargetName;
   public Pointer Comment;
   public FILETIME LastWritten = new FILETIME();
   public int CredentialBlobSize;
   public Pointer CredentialBlob;
   public int Persist;
   public int AttributeCount;
   public Pointer Attributes;
   public Pointer TargetAlias;
   public Pointer UserName;

   @Override
   protected List<String> getFieldOrder() {
      return List.of(
         "Flags",
         "Type",
         "TargetName",
         "Comment",
         "LastWritten",
         "CredentialBlobSize",
         "CredentialBlob",
         "Persist",
         "AttributeCount",
         "Attributes",
         "TargetAlias",
         "UserName"
      );
   }

   RawCredentials(Pointer p) {
      super(p);
   }

   RawCredentials() {
   }

   @Override
   public boolean equals(Object obj) {
      if (obj == this) {
         return true;
      } else if (obj != null && this.getClass() == obj.getClass()) {
         RawCredentials raw = (RawCredentials)obj;
         return raw.TargetName != this.TargetName ? false : super.equals(obj);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return super.hashCode() + (this.TargetName == null ? 0 : this.TargetName.hashCode() * 31);
   }
}
