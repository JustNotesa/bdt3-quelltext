package com.bosch.ebike.diagnostic.domain.credentialmanager;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Credentials {
   private String address;
   private String username;
   private char[] password;

   public String getAddress() {
      return this.address;
   }

   public void setAddress(String address) {
      this.address = address;
   }

   public String getUsername() {
      return this.username;
   }

   public void setUsername(String username) {
      this.username = username;
   }

   public char[] getPassword() {
      return this.password;
   }

   public void setPassword(char[] password) {
      this.password = password;
   }

   @Override
   public String toString() {
      return "address: "
         + this.getAddress()
         + ", \nusername: "
         + this.getUsername()
         + ", \npassword: "
         + (this.password != null && 0 < this.password.length ? "NOT DISPLAYED" : this.password);
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.address, this.username, Arrays.hashCode(this.password));
   }

   @Override
   public boolean equals(Object obj) {
      if (this == obj) {
         return true;
      }

      if (obj == null) {
         return false;
      }

      if (this.getClass() != obj.getClass()) {
         return false;
      }

      Credentials other = (Credentials)obj;
      return Objects.equals(this.address, other.getAddress())
         && Objects.equals(this.username, other.getUsername())
         && Arrays.equals(this.password, other.getPassword());
   }

   public enum CredentialPersistType {
      CRED_PERSIST_SESSION(1),
      CRED_PERSIST_LOCAL_MACHINE(2),
      CRED_PERSIST_ENTERPRISE(3);

      private int code;
      private static Map<Integer, Credentials.CredentialPersistType> map = new HashMap<>();

      CredentialPersistType(int code) {
         this.code = code;
      }

      public int getCode() {
         return this.code;
      }

      static Credentials.CredentialPersistType valueOf(int n) {
         return map.get(n);
      }

      static {
         for (Credentials.CredentialPersistType c : values()) {
            map.put(c.code, c);
         }
      }
   }

   public enum CredentialType {
      CRED_TYPE_GENERIC(1),
      CRED_TYPE_DOMAIN_PASSWORD(2),
      CRED_TYPE_DOMAIN_CERTIFICATE(3),
      CRED_TYPE_DOMAIN_VISIBLE_PASSWORD(4),
      CRED_TYPE_GENERIC_CERTIFICATE(5),
      CRED_TYPE_DOMAIN_EXTENDED(6),
      CRED_TYPE_MAXIMUM(7);

      private int code;
      private static Map<Integer, Credentials.CredentialType> map = new HashMap<>();

      public int getCode() {
         return this.code;
      }

      CredentialType(int code) {
         this.code = code;
      }

      public static Credentials.CredentialType valueOf(int n) {
         return map.get(n);
      }

      static {
         for (Credentials.CredentialType c : values()) {
            map.put(c.code, c);
         }
      }
   }
}
