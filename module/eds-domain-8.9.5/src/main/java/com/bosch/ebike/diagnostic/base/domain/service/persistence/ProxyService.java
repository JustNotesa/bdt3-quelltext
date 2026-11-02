package com.bosch.ebike.diagnostic.base.domain.service.persistence;

import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.settings.data.ProxyMode;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.domain.credentialmanager.CredentialManager;
import com.bosch.ebike.diagnostic.domain.credentialmanager.Credentials;
import com.bosch.ebike.diagnostic.domain.persistence.ProxyState;
import com.google.inject.Provider;
import com.google.inject.Singleton;
import com.google.inject.name.Named;
import java.net.ProxySelector;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\n\u001a\u00020\u000bH\u0014J\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u000e\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/service/persistence/ProxyService;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "credentialManager",
         "Lcom/bosch/ebike/diagnostic/domain/credentialmanager/CredentialManager;",
         "(Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;Lcom/bosch/ebike/diagnostic/domain/credentialmanager/CredentialManager;)V",
         "defaultProxySelectorProvider",
         "Lcom/google/inject/Provider;",
         "Ljava/net/ProxySelector;",
         "doInit",
         "",
         "getProxySettings",
         "Lcom/bosch/ebike/diagnostic/domain/persistence/ProxyState;",
         "setState",
         "newState",
         "Companion",
         "eds-domain"
   }
)
public final class ProxyService extends AbstractService {
   @NotNull
   public static final ProxyService.Companion Companion = new ProxyService.Companion(null);
   @NotNull
   private final Settings settings;
   @NotNull
   private final CredentialManager credentialManager;
   @Inject
   @Named("defaultProxySelector")
   private Provider<ProxySelector> defaultProxySelectorProvider;
   private static final Logger LOGGER = LoggerFactory.getLogger(ProxyService.class);

   @Inject
   public ProxyService(@NotNull Settings settings, @NotNull CredentialManager credentialManager) {
      super(CollectionsKt.emptyList());
      Intrinsics.checkNotNullParameter(settings, "settings");
      Intrinsics.checkNotNullParameter(credentialManager, "credentialManager");
      this.settings = settings;
      this.credentialManager = credentialManager;
   }

   @Override
   protected void doInit() {
   }

   public final void setState(@Nullable ProxyState newState) {
      ProxyMode proxyMode = newState != null ? newState.getProxyMode() : null;
      if (proxyMode == null) {
         proxyMode = ProxyMode.DISABLE;
      }

      this.settings.put(Setting.ProxyMode, proxyMode);
      this.settings.put(Setting.ProxyAddress, newState != null ? newState.getCustomProxyAddress() : null);
      this.settings.put(Setting.ProxyPort, newState != null ? newState.getCustomProxyPort() : null);
      Credentials credentials = newState != null ? newState.getCustomCredentials() : null;
      if (credentials == null) {
         this.credentialManager.deleteCredentialsByName("632748d8-575a-4860-8641-4ede57539752");
      } else {
         this.credentialManager.writeCredentials(credentials);
      }
   }

   @NotNull
   public final ProxyState getProxySettings() {
      Credentials creds = this.credentialManager.getCredentialsByName("632748d8-575a-4860-8641-4ede57539752");
      ProxyState proxyState;
      Provider proxySelectorProvider = this.defaultProxySelectorProvider;
      if (this.defaultProxySelectorProvider == null) {
         Intrinsics.throwUninitializedPropertyAccessException("defaultProxySelectorProvider");
         proxySelectorProvider = null;
      }

      proxyState = new ProxyState(
         proxySelectorProvider, this.settings.get(Setting.ProxyMode), this.settings.get(Setting.ProxyAddress), this.settings.get(Setting.ProxyPort), creds
      );
      ProxyState result = proxyState;
      LOGGER.debug("Proxy settings: {}", result);
      return result;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/service/persistence/ProxyService$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "eds-domain"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
