package com.bosch.ebike.diagnostic.domain.credentialmanager;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0005H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0007H&\u00a8\u0006\u000b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/credentialmanager/CredentialManager;",
         "",
         "deleteCredentialsByName",
         "",
         "name",
         "",
         "getCredentialsByName",
         "Lcom/bosch/ebike/diagnostic/domain/credentialmanager/Credentials;",
         "credentialsName",
         "writeCredentials",
         "credentials",
         "eds-domain"
   }
)
public interface CredentialManager {
   boolean writeCredentials(@NotNull Credentials credentials);

   @Nullable
   Credentials getCredentialsByName(@NotNull String credentialsName);

   boolean deleteCredentialsByName(@NotNull String name);
}
