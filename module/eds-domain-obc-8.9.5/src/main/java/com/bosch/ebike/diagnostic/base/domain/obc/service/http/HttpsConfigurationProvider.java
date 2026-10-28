package com.bosch.ebike.diagnostic.base.domain.obc.service.http;

import ch.qos.logback.core.net.server.Client;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.CipherSuite;
import okhttp3.ConnectionSpec;
import okhttp3.TlsVersion;
import okhttp3.OkHttpClient.Builder;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HttpsConfigurationProvider {
   private static final Logger LOGGER = LoggerFactory.getLogger(HttpsConfigurationProvider.class);
   private static final KeyStore keyStore = getKeyStore();
   private static final KeyManagerFactory keyManagerFactory = initKeyManagerFactory();
   private static final TrustManagerFactory trustManagerFactory = initTrustManagerFactory();
   private static final String TRUSTSTORE_BDP_PW = "}:_]m5>$Tp_&7Sq$1PRq";
   private static final String TRUSTSTORE_BDP_JKS = "certificate/truststore_bdp.jks";
   private static final List<CipherSuite> enabledCiphers = List.of(
      CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256,
      CipherSuite.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384,
      CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384
   );
   private static final TlsVersion tlsVersion = TlsVersion.TLS_1_2;

   private HttpsConfigurationProvider() {
   }

   public static void initTLS() {
      getSslContext();
   }

   public static SSLContext configureTlsOfHttpClient(Builder clientBuilder) {
      SSLContext sslContext = getSslContext();
      ConnectionSpec spec = getAndConfigureHttpsConnectionSpec(clientBuilder, sslContext);
      clientBuilder.connectionSpecs(List.of(spec));
      return sslContext;
   }

   @NotNull
   public static ConnectionSpec getAndConfigureHttpsConnectionSpec(Builder clientBuilder, SSLContext sslContext) {
      X509TrustManager trustManager = null;
      TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();

      for (TrustManager manager : trustManagers) {
         if (manager instanceof X509TrustManager) {
            trustManager = (X509TrustManager)manager;
            break;
         }
      }

      if (trustManager == null) {
         throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
      }

      clientBuilder.sslSocketFactory(Objects.requireNonNull(sslContext).getSocketFactory(), trustManager);
      return new okhttp3.ConnectionSpec.Builder(ConnectionSpec.MODERN_TLS)
         .tlsVersions(TlsVersion.TLS_1_2)
         .cipherSuites(enabledCiphers.toArray(new CipherSuite[0]))
         .build();
   }

   private static KeyStore getKeyStore() {
      KeyStore keyStore = null;

      try (InputStream stream = Client.class.getClassLoader().getResourceAsStream("certificate/truststore_bdp.jks")) {
         keyStore = KeyStore.getInstance("JKS");
         if (stream != null) {
            loadKeyStore(keyStore, stream, "}:_]m5>$Tp_&7Sq$1PRq".toCharArray());
            LOGGER.info("Successfully loaded keystore!");
         } else {
            LOGGER.error("Could not load keystore!");
         }
      } catch (KeyStoreException e) {
         LOGGER.error("Error getting Keystore instance", e);
      } catch (IOException e) {
         LOGGER.error("Error loading truststore", e);
      }

      return keyStore;
   }

   private static KeyManagerFactory initKeyManagerFactory() {
      KeyManagerFactory keyManagerFactory = null;

      try {
         keyManagerFactory = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
         keyManagerFactory.init(keyStore, "}:_]m5>$Tp_&7Sq$1PRq".toCharArray());
         LOGGER.info("Successfully initialized keystore!");
      } catch (NoSuchAlgorithmException ex) {
         LOGGER.error("Error loading default security provider for keymanager", ex);
      } catch (KeyStoreException | UnrecoverableKeyException ex) {
         LOGGER.error("Error initializing keymanagerfactory", ex);
      }

      return keyManagerFactory;
   }

   private static TrustManagerFactory initTrustManagerFactory() {
      TrustManagerFactory trustManagerFactory = null;

      try {
         trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
         trustManagerFactory.init(keyStore);
      } catch (NoSuchAlgorithmException ex) {
         LOGGER.error("Error loading default security provider for trustmanager", ex);
      } catch (KeyStoreException ex) {
         LOGGER.error("Error initializing trustmanagerfactory", ex);
      }

      return trustManagerFactory;
   }

   public static SSLContext getSslContext() {
      SSLContext sslContext = null;

      try {
         String enabledCiphersString = enabledCiphers.stream().map(CipherSuite::javaName).collect(Collectors.joining(","));
         System.setProperty("jdk.tls.client.cipherSuites", enabledCiphersString);
         LOGGER.info("Calling SSLContext.getInstance(\"{}\").", tlsVersion);
         sslContext = SSLContext.getInstance(tlsVersion.javaName());
         if (keyManagerFactory != null && trustManagerFactory != null) {
            sslContext.init(keyManagerFactory.getKeyManagers(), trustManagerFactory.getTrustManagers(), new SecureRandom());
            SSLContext.setDefault(sslContext);
            SSLSocketFactory socketFactory = sslContext.getSocketFactory();
            HttpsURLConnection.setDefaultSSLSocketFactory(socketFactory);
            LOGGER.info("Successfully created SSLContext!");
         } else {
            LOGGER.error("Failed to create SSLContext, keyManagerFactore or trustManagerFactory is null!");
         }
      } catch (NoSuchAlgorithmException e) {
         LOGGER.error("No provider found for the specified protocol: {} ", tlsVersion.javaName(), e);
      } catch (KeyManagementException e) {
         LOGGER.error("Init of SSLContext failed!", e);
      }

      return sslContext;
   }

   private static void loadKeyStore(KeyStore store, InputStream stream, char[] password) {
      try {
         store.load(stream, password);
      } catch (NoSuchAlgorithmException | CertificateException | IOException e) {
         LOGGER.error("Error accessing certificates in client keystore", e);
      }
   }
}
