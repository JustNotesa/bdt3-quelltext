package com.bosch.ebike.diagnostic.domain.persistence;

import com.bosch.ebike.diagnostic.common.common.settings.data.ProxyMode;
import com.bosch.ebike.diagnostic.domain.credentialmanager.Credentials;
import com.google.inject.Provider;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.net.Proxy.Type;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ProxyState extends ProxySelector {
   protected static final Logger LOGGER = LoggerFactory.getLogger(ProxyState.class);
   private String customProxyAddress;
   private Integer customProxyPort;
   private Credentials customCredentials;
   private ProxyMode proxyMode;
   private final Provider<ProxySelector> defaultProxySelectorProvider;

   public ProxyState(Provider<ProxySelector> defaultProxySelectorProvider, ProxyMode mode, String address, Integer port, Credentials credentials) {
      this.defaultProxySelectorProvider = defaultProxySelectorProvider;
      this.proxyMode = mode == null ? ProxyMode.DISABLE : mode;
      this.customProxyAddress = address;
      this.customProxyPort = port;
      this.customCredentials = credentials;
      this.configureDefaultProxySelector();
   }

   public ProxyState(Provider<ProxySelector> defaultProxySelectorProvider, ProxyMode mode) {
      this(defaultProxySelectorProvider, mode, null, null, null);
   }

   public void setFrom(ProxyState other) {
      this.proxyMode = other.proxyMode;
      this.customProxyAddress = other.customProxyAddress;
      this.customProxyPort = other.customProxyPort;
      this.customCredentials = other.customCredentials;
      this.configureDefaultProxySelector();
   }

   private void configureDefaultProxySelector() {
      switch (this.proxyMode) {
         case DISABLE:
            ProxySelector.setDefault(null);
            break;
         case CUSTOM:
            ProxySelector.setDefault(this);
            break;
         case SYSTEM:
            ProxySelector.setDefault(this.defaultProxySelectorProvider.get());
      }
   }

   public String getCustomProxyAddress() {
      return this.customProxyAddress;
   }

   public Integer getCustomProxyPort() {
      return this.customProxyPort;
   }

   public Credentials getCustomCredentials() {
      return this.customCredentials;
   }

   @Override
   public String toString() {
      return "ProxyState [address=" + this.customProxyAddress + ", port=" + this.customProxyPort + "]";
   }

   @Override
   public List<java.net.Proxy> select(URI uri) {
      List<java.net.Proxy> result = new LinkedList<>();
      switch (this.proxyMode) {
         case DISABLE:
            result.add(java.net.Proxy.NO_PROXY);
            LOGGER.debug("Request Proxy Setting for URL: {}. -> Using NO Proxy, Proxy is disabled!", uri);
            break;
         case CUSTOM:
            if (this.getCustomProxyAddress() != null && this.getCustomProxyPort() != null) {
               int port = this.getCustomProxyPort();
               result.add(new java.net.Proxy(Type.HTTP, new InetSocketAddress(this.getCustomProxyAddress(), port)));
               LOGGER.debug("Request Proxy Setting for URL: {}. -> Using CUSTOM Proxy: {}:", uri, result.get(0));
            } else {
               LOGGER.debug("Custom Proxy requested for uri {}, but no custom proxy address or port available. Switching to no proxy", uri);
               result.add(java.net.Proxy.NO_PROXY);
            }
            break;
         case SYSTEM:
            result.addAll(this.defaultProxySelectorProvider.get().select(uri));
            LOGGER.debug("Request Proxy Setting for URL: {}. -> Using following SYSTEM Proxy list:", uri);
            result.stream().forEach(proxy -> LOGGER.info(proxy.toString()));
      }

      return result;
   }

   @Override
   public void connectFailed(URI uri, SocketAddress sa, IOException ioe) {
      LOGGER.warn("Connection to Proxy {} to address {} failed.", sa.toString(), uri.toString(), ioe);
   }

   public ProxyMode getProxyMode() {
      return this.proxyMode;
   }

   @Override
   public int hashCode() {
      return Objects.hash(
         this.proxyMode, this.customProxyAddress, this.customProxyPort, this.customCredentials != null ? this.customCredentials.hashCode() : null
      );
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

      ProxyState otherProxyState = (ProxyState)obj;
      return Objects.equals(this.proxyMode, otherProxyState.proxyMode)
         && Objects.equals(this.getCustomProxyAddress(), otherProxyState.getCustomProxyAddress())
         && Objects.equals(this.getCustomProxyPort(), otherProxyState.getCustomProxyPort())
         && Objects.equals(this.customCredentials, otherProxyState.getCustomCredentials());
   }
}
