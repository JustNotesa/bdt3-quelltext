package com.bosch.ebike.diagnostic.credentialmanager;

import com.bosch.ebike.diagnostic.domain.credentialmanager.CredentialManager;
import com.bosch.ebike.diagnostic.domain.credentialmanager.Credentials;
import com.bosch.ebike.diagnostic.domain.credentialmanager.Credentials.CredentialPersistType;
import com.bosch.ebike.diagnostic.domain.credentialmanager.Credentials.CredentialType;
import com.sun.jna.LastErrorException;
import com.sun.jna.Memory;
import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.ptr.PointerByReference;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CredentialManagerImpl implements CredentialManager {
   protected static final Logger LOGGER = LoggerFactory.getLogger(CredentialManagerImpl.class);
   private WindowsCredentialsAdvapi32 advApi;
   protected static final int PASSWORD_MAX_LENGTH = 512;
   protected static final String ADDRESS_POSTFIX = "-";

   public CredentialManagerImpl() {
      this(Native.load("advapi32", WindowsCredentialsAdvapi32.class));
   }

   public CredentialManagerImpl(WindowsCredentialsAdvapi32 advApi) {
      this.advApi = advApi;
   }

   @Override
   public Credentials getCredentialsByName(String credentialsName) {
      Credentials combinedCredentials = null;
      Credentials foundCredentials = null;
      int i = 0;

      do {
         String currentSplitAddress = this.getCredentialsNameForSplit(credentialsName, i++);
         foundCredentials = this.getCredentialsByNameHelper(currentSplitAddress);
         if (foundCredentials != null) {
            combinedCredentials = this.mergeSplitCredentials(combinedCredentials, foundCredentials, credentialsName);
         }
      } while (foundCredentials != null);

      return combinedCredentials;
   }

   @Override
   public boolean deleteCredentialsByName(String name) {
      Credentials foundCredentials = null;
      int i = 0;
      boolean successSoFar = true;
      boolean credentialsExist = false;

      do {
         String currentSplitAddress = this.getCredentialsNameForSplit(name, i++);
         foundCredentials = this.getCredentialsByNameHelper(currentSplitAddress);
         if (foundCredentials != null) {
            credentialsExist = true;
            successSoFar = successSoFar && this.deleteCredentialsWithAddressHelper(currentSplitAddress);
         }
      } while (foundCredentials != null);

      return successSoFar && credentialsExist;
   }

   @Override
   public boolean writeCredentials(Credentials credentials) {
      if (this.containsNullEntry(credentials)) {
         LOGGER.error("Given credentials object contains at least one null entry");
         return false;
      }

      List<Credentials> listOfSplitCredentials = this.splitCredentials(credentials);
      boolean result = true;

      for (Credentials c : listOfSplitCredentials) {
         result = result && this.writeCredentialsHelper(c);
      }

      return result;
   }

   protected List<Credentials> splitCredentials(Credentials credentials) {
      List<Credentials> splitCredentials = new ArrayList<>();
      char[] pw = credentials.getPassword();
      if (pw != null) {
         int count = 0;

         for (int i = 0; i < pw.length; i += 512) {
            char[] slice = Arrays.copyOfRange(pw, i, Math.min(pw.length, i + 512));
            Credentials creds = new Credentials();
            creds.setAddress(this.getCredentialsNameForSplit(credentials.getAddress(), count++));
            creds.setPassword(slice);
            creds.setUsername(credentials.getUsername());
            splitCredentials.add(creds);
         }
      }

      return splitCredentials;
   }

   protected Credentials getCredentialsByNameHelper(String credentialsName) {
      IntByReference pCount = new IntByReference();
      PointerByReference pCredentials = new PointerByReference();

      try {
         synchronized (this.advApi) {
            this.advApi.CredEnumerateW(null, 0, pCount, pCredentials);
         }
      } catch (LastErrorException e) {
         LOGGER.error("Error getting credentials: {}", e.getMessage());
         return null;
      }

      Pointer[] credentialsPointers = pCredentials.getValue().getPointerArray(0L, pCount.getValue());

      for (Pointer p : credentialsPointers) {
         RawCredentials rawCreds = new RawCredentials(p);
         rawCreds.read();
         if (CredentialType.valueOf(rawCreds.Type) == CredentialType.CRED_TYPE_GENERIC) {
            String targetName = this.getTargetNameFromRaw(rawCreds);
            if (credentialsName.equals(targetName)) {
               Credentials creds = new Credentials();
               creds.setAddress(targetName);
               creds.setUsername(this.decodeFromBase64(this.getUserNameFromRaw(rawCreds)));
               creds.setPassword(this.decodeFromBase64(this.getPasswordFromRaw(rawCreds)));
               return creds;
            }
         }
      }

      return null;
   }

   protected boolean writeCredentialsHelper(Credentials credentials) {
      if (this.containsNullEntry(credentials)) {
         LOGGER.error("Given credentials object contains at least one null entry");
         return false;
      }

      RawCredentials cred = new RawCredentials();
      cred.Type = CredentialType.CRED_TYPE_GENERIC.getCode();
      String target = credentials.getAddress();
      Pointer pTarget = new Memory((long)Native.WCHAR_SIZE * (target.length() + 1));
      pTarget.setWideString(0L, target);
      cred.TargetName = pTarget;
      String user = this.encodeToBase64(credentials.getUsername());
      Pointer pUser = new Memory((long)Native.WCHAR_SIZE * (user.length() + 1));
      pUser.setWideString(0L, user);
      cred.UserName = pUser;
      char[] password = this.encodeToBase64(credentials.getPassword());
      if (password.length == 0) {
         return false;
      }

      int credentialBlobSize = Native.WCHAR_SIZE * (password.length + 1);
      cred.CredentialBlobSize = credentialBlobSize;
      Pointer pPassword = new Memory(credentialBlobSize);
      pPassword.setWideString(0L, new String(password));
      cred.CredentialBlob = pPassword;
      cred.Persist = CredentialPersistType.CRED_PERSIST_LOCAL_MACHINE.getCode();

      try {
         synchronized (this.advApi) {
            this.advApi.CredWriteW(cred, 0);
         }

         return true;
      } catch (LastErrorException e) {
         LOGGER.error("Writing credential failed: {}", e.getMessage());
         return false;
      } finally {
         pPassword.clear(new String(password).getBytes().length);
      }
   }

   protected boolean deleteCredentialsWithAddressHelper(String name) {
      if (name == null) {
         return false;
      }

      int type = CredentialType.CRED_TYPE_GENERIC.getCode();
      Pointer pAddress = new Memory((long)Native.WCHAR_SIZE * (name.length() + 1));
      pAddress.setWideString(0L, name);

      try {
         synchronized (this.advApi) {
            this.advApi.CredDeleteW(pAddress, type, 0);
         }

         return true;
      } catch (LastErrorException e) {
         LOGGER.error("Deleting credential failed: {}", e.getMessage());
         return false;
      }
   }

   private Credentials mergeSplitCredentials(Credentials unifiedCredentials, Credentials incomingCredentials, String credentialsName) {
      if (unifiedCredentials == null) {
         unifiedCredentials = new Credentials();
      }

      unifiedCredentials.setAddress(credentialsName);
      unifiedCredentials.setUsername(incomingCredentials.getUsername());
      StringBuilder sb = new StringBuilder();
      if (unifiedCredentials.getPassword() != null) {
         sb.append(unifiedCredentials.getPassword());
      }

      if (incomingCredentials.getPassword() != null) {
         sb.append(incomingCredentials.getPassword());
      }

      unifiedCredentials.setPassword(sb.toString().toCharArray());
      return unifiedCredentials;
   }

   private String getCredentialsNameForSplit(String address, int number) {
      return address + "-" + number;
   }

   private boolean containsNullEntry(Credentials credentials) {
      return credentials == null || credentials.getAddress() == null || credentials.getUsername() == null || credentials.getPassword() == null;
   }

   private String getUserNameFromRaw(RawCredentials rawCreds) {
      return rawCreds.UserName != null ? rawCreds.UserName.getWideString(0L) : null;
   }

   private String getTargetNameFromRaw(RawCredentials rawCreds) {
      return rawCreds.TargetName != null ? rawCreds.TargetName.getWideString(0L) : null;
   }

   private char[] getPasswordFromRaw(RawCredentials rawCreds) {
      char[] passwordAsChars = new char[0];
      if (rawCreds.CredentialBlobSize > 0) {
         byte[] bytes = rawCreds.CredentialBlob.getByteArray(0L, rawCreds.CredentialBlobSize);
         passwordAsChars = new String(bytes, StandardCharsets.UTF_16LE).toCharArray();
      }

      return passwordAsChars;
   }

   private String encodeToBase64(String plainString) {
      return plainString == null ? null : new String(this.encodeToBase64(plainString.toCharArray()));
   }

   private char[] encodeToBase64(char[] chars) {
      return chars != null && chars.length != 0 ? Base64.getEncoder().encodeToString(new String(chars).getBytes()).toCharArray() : new char[0];
   }

   private String decodeFromBase64(String encodedString) {
      if (encodedString == null) {
         return null;
      }

      byte[] decodedBytes = Base64.getDecoder().decode(encodedString.trim());
      return new String(decodedBytes);
   }

   private char[] decodeFromBase64(char[] encodedChars) {
      return encodedChars != null && encodedChars.length != 0 ? this.decodeFromBase64(new String(encodedChars)).toCharArray() : new char[0];
   }
}
