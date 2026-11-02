package com.bosch.ebike.diagnostic.domain.persistence;

import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.domain.credentialmanager.Credentials;
import java.net.URI;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u000e\u000fB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001e\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0007J\u001e\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\u0010",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/persistence/Proxy;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "()V",
         "PROXY_CREDENTIALS_ID",
         "",
         "address",
         "Ljava/net/URI;",
         "getAddress",
         "()Ljava/net/URI;",
         "mkCredentials",
         "Lcom/bosch/ebike/diagnostic/domain/credentialmanager/Credentials;",
         "username",
         "password",
         "",
         "DataPoints",
         "Methods",
         "eds-domain"
   }
)
public final class Proxy extends AddressBook {
   @NotNull
   public static final Proxy INSTANCE = new Proxy();
   @NotNull
   private static final URI address;

   static {
      // Kotlin: geprüfte Ausnahme unverändert weiterwerfen (wie im Bytecode)
      try {
         address = new URI("/Proxy/");
      } catch (java.net.URISyntaxException $e) {
         throw Proxy.<RuntimeException>sneakyThrow($e);
      }
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }

   @NotNull
   public static final String PROXY_CREDENTIALS_ID = "632748d8-575a-4860-8641-4ede57539752";

   private Proxy() {
   }

   @NotNull
   @Override
   public URI getAddress() {
      return address;
   }

   @JvmStatic
   @Nullable
   public static final Credentials mkCredentials(@Nullable String username, @Nullable String password) {
      String usernameValue;
      if (username != null) {
         CharSequence usernameRaw = username;
         if (usernameRaw.length() == 0) {
            usernameValue = null;
         } else {
            usernameValue = (String)usernameRaw;
         }

         usernameValue = usernameValue;
      } else {
         usernameValue = null;
      }

      if (password != null) {
         CharSequence passwordRaw = password;
         String passwordValue;
         if (passwordRaw.length() == 0) {
            String usernameValueCopy = usernameValue;
            passwordValue = null;
            usernameValue = usernameValueCopy;
         } else {
            passwordValue = (String)passwordRaw;
         }

         passwordValue = passwordValue;
         if (passwordValue != null) {
            char[] passwordChars = passwordValue.toCharArray();
            Intrinsics.checkNotNullExpressionValue(passwordChars, "this as java.lang.String).toCharArray()");
            return mkCredentials(usernameValue, passwordChars);
         }
      }

      return mkCredentials(usernameValue, (char[])null);
   }

   @JvmStatic
   @Nullable
   public static final Credentials mkCredentials(@Nullable String username, @Nullable char[] password) {
      if (username == null) {
         return null;
      }

      if (password == null) {
         return null;
      }

      Credentials credentials = new Credentials();
      Credentials it = credentials;
      it.setUsername(username);
      it.setPassword(password);
      it.setAddress("632748d8-575a-4860-8641-4ede57539752");
      return credentials;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001\bB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\t\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/persistence/Proxy$DataPoints;",
            "T",
            "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "State",
            "Lcom/bosch/ebike/diagnostic/domain/persistence/Proxy$DataPoints$State;",
            "eds-domain"
      }
   )
   public abstract static sealed class DataPoints<T> extends DataPoint<T> permits Proxy.DataPoints.State {
      @NotNull
      private final URI baseAddress = Proxy.INSTANCE.getAddress();

      private DataPoints() {
      }

      @NotNull
      @Override
      public URI getBaseAddress() {
         return this.baseAddress;
      }

      public DataPoints(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/persistence/Proxy$DataPoints$State;",
               "Lcom/bosch/ebike/diagnostic/domain/persistence/Proxy$DataPoints;",
               "Lcom/bosch/ebike/diagnostic/domain/persistence/ProxyState;",
               "()V",
               "eds-domain"
         }
      )
      public static final class State extends Proxy.DataPoints<ProxyState> {
         @NotNull
         public static final Proxy.DataPoints.State INSTANCE = new Proxy.DataPoints.State();

         private State() {
            super(null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003:\u0001\tB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0001\n\u00a8\u0006\u000b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/persistence/Proxy$Methods;",
            "A",
            "R",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "SetState",
            "Lcom/bosch/ebike/diagnostic/domain/persistence/Proxy$Methods$SetState;",
            "eds-domain"
      }
   )
   public abstract static sealed class Methods<A, R> extends Method<A, R> permits Proxy.Methods.SetState {
      @NotNull
      private final URI baseAddress = Proxy.INSTANCE.getAddress();

      private Methods() {
      }

      @NotNull
      @Override
      public URI getBaseAddress() {
         return this.baseAddress;
      }

      public Methods(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/persistence/Proxy$Methods$SetState;",
               "Lcom/bosch/ebike/diagnostic/domain/persistence/Proxy$Methods;",
               "Lcom/bosch/ebike/diagnostic/domain/persistence/ProxyState;",
               "",
               "()V",
               "eds-domain"
         }
      )
      public static final class SetState extends Proxy.Methods<ProxyState, Unit> {
         @NotNull
         public static final Proxy.Methods.SetState INSTANCE = new Proxy.Methods.SetState();

         private SetState() {
            super(null);
         }
      }
   }
}
