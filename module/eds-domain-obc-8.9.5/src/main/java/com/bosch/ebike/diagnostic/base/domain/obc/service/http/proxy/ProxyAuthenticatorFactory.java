package com.bosch.ebike.diagnostic.base.domain.obc.service.http.proxy;

import com.bosch.ebike.diagnostic.base.domain.framework.util.Kernel32UtilWrapper;
import com.bosch.ebike.diagnostic.common.common.settings.data.ProxyMode;
import com.bosch.ebike.diagnostic.domain.credentialmanager.Credentials;
import com.bosch.ebike.diagnostic.domain.persistence.ProxyState;
import com.burgstaller.okhttp.DispatchingAuthenticator;
import com.burgstaller.okhttp.DispatchingAuthenticator.Builder;
import com.burgstaller.okhttp.basic.BasicAuthenticator;
import com.burgstaller.okhttp.digest.DigestAuthenticator;
import com.google.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH\u0002R\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\r",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/http/proxy/ProxyAuthenticatorFactory;",
         "",
         "kernel32UtilWrapper",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/util/Kernel32UtilWrapper;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/util/Kernel32UtilWrapper;)V",
         "getKernel32UtilWrapper",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/util/Kernel32UtilWrapper;",
         "createProxyAuthenticator",
         "Lcom/burgstaller/okhttp/DispatchingAuthenticator;",
         "proxyState",
         "Lcom/bosch/ebike/diagnostic/domain/persistence/ProxyState;",
         "ensureNonNullCredentials",
         "Lcom/bosch/ebike/diagnostic/domain/credentialmanager/Credentials;",
         "eds-domain-obc"
   }
)
public final class ProxyAuthenticatorFactory {
   @NotNull
   private final Kernel32UtilWrapper kernel32UtilWrapper;

   @Inject
   public ProxyAuthenticatorFactory(@NotNull Kernel32UtilWrapper kernel32UtilWrapper) {
      super();
      Intrinsics.checkNotNullParameter(kernel32UtilWrapper, "kernel32UtilWrapper");
      this.kernel32UtilWrapper = kernel32UtilWrapper;
   }

   @NotNull
   protected final Kernel32UtilWrapper getKernel32UtilWrapper() {
      return this.kernel32UtilWrapper;
   }

   @Nullable
   public final synchronized DispatchingAuthenticator createProxyAuthenticator(@NotNull ProxyState proxyState) {
      Intrinsics.checkNotNullParameter(proxyState, "proxyState");
      if (proxyState.getProxyMode() != ProxyMode.CUSTOM) {
         return null;
      }

      Credentials creds = this.ensureNonNullCredentials(proxyState);
      String var10002 = creds.getUsername();
      char[] var10003 = creds.getPassword();
      Intrinsics.checkNotNullExpressionValue(var10003, "creds.password");
      char[] basicAuthenticator = var10003;
      com.burgstaller.okhttp.digest.Credentials credentials = new com.burgstaller.okhttp.digest.Credentials(var10002, new String(basicAuthenticator));
      BasicAuthenticator basicAuthenticatorx = new BasicAuthenticator(credentials);
      DigestAuthenticator digestAuthenticator = new DigestAuthenticator(credentials);
      NtlmAuthenticator ntlmAuthenticator = new NtlmAuthenticator(creds, this.kernel32UtilWrapper);
      return new Builder().with("basic", basicAuthenticatorx).with("ntlm", ntlmAuthenticator).with("digest", digestAuthenticator).build();
   }

   private final Credentials ensureNonNullCredentials(ProxyState proxyState) {
      Credentials credentials;
      char[] var3;
      label19: {
         credentials = new Credentials();
         Credentials var10001 = proxyState.getCustomCredentials();
         if (var10001 != null) {
            var3 = var10001.getPassword();
            if (var3 != null) {
               break label19;
            }
         }

         var3 = "".toCharArray();
         Intrinsics.checkNotNullExpressionValue(var3, "this as java.lang.String).toCharArray()");
      }

      label14: {
         credentials.setPassword(var3);
         Credentials var4 = proxyState.getCustomCredentials();
         if (var4 != null) {
            var5 = var4.getUsername();
            if (var5 != null) {
               break label14;
            }
         }

         var5 = "";
      }

      credentials.setUsername(var5);
      return credentials;
   }
}
