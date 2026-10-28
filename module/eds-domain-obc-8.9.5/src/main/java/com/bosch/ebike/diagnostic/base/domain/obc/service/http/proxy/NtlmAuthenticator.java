package com.bosch.ebike.diagnostic.base.domain.obc.service.http.proxy;

import com.bosch.ebike.diagnostic.base.domain.framework.util.Kernel32UtilWrapper;
import com.bosch.ebike.diagnostic.domain.credentialmanager.Credentials;
import com.google.common.base.Strings;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import okhttp3.Authenticator;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;
import org.apache.http.Header;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.auth.NTCredentials;
import org.apache.http.client.CredentialsProvider;
import org.apache.http.impl.auth.NTLMScheme;
import org.apache.http.impl.client.BasicCredentialsProvider;
import org.apache.http.message.BasicHeader;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NtlmAuthenticator implements Authenticator {
   private static final Logger LOGGER = LoggerFactory.getLogger(NtlmAuthenticator.class);
   public static final String NTLM = "NTLM";
   public static final String HEADER_PROXY_AUTHENTICATE = "Proxy-Authenticate";
   public static final String HEADER_PROXY_AUTHORIZATION = "Proxy-Authorization";
   private final Credentials credentials;
   private final Kernel32UtilWrapper kernel32UtilWrapper;
   private final Object sync = new Object();

   public NtlmAuthenticator(@NotNull Credentials credentials, @NotNull Kernel32UtilWrapper kernel32UtilWrapper) {
      this.credentials = credentials;
      this.kernel32UtilWrapper = kernel32UtilWrapper;
   }

   @Nullable
   @Override
   public Request authenticate(@Nullable Route route, @NotNull Response response) throws IOException {
      synchronized (this.sync) {
         Request var10000;
         try {
            List<String> proxyAuthenticateMessages = response.headers().values("Proxy-Authenticate");
            Optional<String> authenticateMessage = proxyAuthenticateMessages.stream().filter(a -> a.startsWith("NTLM")).findFirst();
            if (authenticateMessage.isEmpty()) {
               LOGGER.error("No fitting NTLM authenticate header received (received {})", proxyAuthenticateMessages);
               return null;
            }

            NTLMScheme ntlmScheme = new NTLMScheme();
            CredentialsProvider credentialsProvider = this.createCredentialsProvider();
            BasicHeader authenticateHeader = new BasicHeader("Proxy-Authenticate", authenticateMessage.get());
            LOGGER.debug("NTLM: authenticate header: {}", authenticateHeader);
            if ("NTLM".equalsIgnoreCase(authenticateMessage.get())) {
               LOGGER.debug("NTLM: 1st step, preparing negotiate message (type 1)");
            } else {
               LOGGER.debug("NTLM: last step, preparing auth message (type 3)");
               ntlmScheme.processChallenge(new BasicHeader("Proxy-Authenticate", "NTLM"));
               ntlmScheme.authenticate(credentialsProvider.getCredentials(AuthScope.ANY), null);
            }

            ntlmScheme.processChallenge(authenticateHeader);
            Header authorizeHeader = ntlmScheme.authenticate(credentialsProvider.getCredentials(AuthScope.ANY), null);
            LOGGER.debug("NTLM: authorize header: {}", authorizeHeader);
            var10000 = response.request().newBuilder().header("Proxy-Authorization", authorizeHeader.getValue()).build();
         } catch (AuthenticationException | MalformedChallengeException e) {
            LOGGER.error("Error authenticating using NTLM: {}", e.getMessage(), e);
            return null;
         }

         return var10000;
      }
   }

   private CredentialsProvider createCredentialsProvider() throws AuthenticationException {
      String computerName = this.kernel32UtilWrapper.getComputerName();
      String domain = System.getenv("USERDOMAIN");
      if (this.invalidValueExists(computerName, domain)) {
         String message = String.format("Empty/null computer name '%s' or domain '%s'", computerName, domain);
         throw new AuthenticationException(message);
      } else {
         CredentialsProvider credentialsProvider = new BasicCredentialsProvider();
         char[] password = Objects.requireNonNullElse(this.credentials.getPassword(), "".toCharArray());
         String username = Objects.requireNonNullElse(this.credentials.getUsername(), "");
         NTCredentials ntCredentials = new NTCredentials(username, String.copyValueOf(password), computerName, domain);
         credentialsProvider.setCredentials(AuthScope.ANY, ntCredentials);
         return credentialsProvider;
      }
   }

   private boolean invalidValueExists(String computerName, String domain) {
      return Stream.of(computerName, domain).anyMatch(Strings::isNullOrEmpty);
   }
}
