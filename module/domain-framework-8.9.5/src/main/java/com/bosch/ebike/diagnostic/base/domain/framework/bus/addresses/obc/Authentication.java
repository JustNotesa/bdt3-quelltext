package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.UrlFileLookupMode;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.Token;
import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.Event;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.bus.WritableDataPoint;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.concurrent.function.ThrowingConsumer;
import java.net.URI;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0006\u0007\b\t\n\u000b\fB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\r",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Authentication;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "()V",
         "address",
         "Ljava/net/URI;",
         "getAddress",
         "()Ljava/net/URI;",
         "DataPoints",
         "Errors",
         "Events",
         "LoginParameters",
         "LogoutParameters",
         "Methods",
         "domain-framework"
   }
)
public final class Authentication extends AddressBook {
   @NotNull
   public static final Authentication INSTANCE = new Authentication();
   @NotNull
   private static final URI address = uri$init("/Authentication/");

   private Authentication() {
   }

   @NotNull
   @Override
   public URI getAddress() {
      return address;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0002\b\tB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\n\u00a8\u0006\u000b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Authentication$DataPoints;",
            "PayloadType",
            "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "AccessToken",
            "LoginTask",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Authentication$DataPoints$AccessToken;",
            "domain-framework"
      }
   )
   public abstract static sealed class DataPoints<PayloadType> extends DataPoint<PayloadType> permits Authentication.DataPoints.AccessToken {
      @NotNull
      private final URI baseAddress = Authentication.INSTANCE.getAddress();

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
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Authentication$DataPoints$AccessToken;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Authentication$DataPoints;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/AccessToken;",
               "()V",
               "domain-framework"
         }
      )
      public static final class AccessToken extends Authentication.DataPoints<com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken> {
         @NotNull
         public static final Authentication.DataPoints.AccessToken INSTANCE = new Authentication.DataPoints.AccessToken();

         private AccessToken() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Authentication$DataPoints$LoginTask;",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "Ljava/util/concurrent/CompletableFuture;",
               "",
               "()V",
               "baseAddress",
               "Ljava/net/URI;",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class LoginTask extends WritableDataPoint<CompletableFuture<Unit>> {
         @NotNull
         public static final Authentication.DataPoints.LoginTask INSTANCE = new Authentication.DataPoints.LoginTask();

         private LoginTask() {
         }

         @NotNull
         @Override
         public URI getBaseAddress() {
            return Authentication.INSTANCE.getAddress();
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0001\u0004\u00a8\u0006\u0005",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Authentication$Errors;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "()V",
            "UrlProblem",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Authentication$Errors$UrlProblem;",
            "domain-framework"
      }
   )
   public abstract static sealed class Errors extends ErrorResult permits Authentication.Errors.UrlProblem {
      private Errors() {
      }

      public Errors(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Authentication$Errors$UrlProblem;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Authentication$Errors;",
               "()V",
               "domain-framework"
         }
      )
      public static final class UrlProblem extends Authentication.Errors {
         @NotNull
         public static final Authentication.Errors.UrlProblem INSTANCE = new Authentication.Errors.UrlProblem();

         private UrlProblem() {
            super(null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001\u0004B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0003\u0082\u0001\u0001\u0005\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Authentication$Events;",
            "PayloadType",
            "Lcom/bosch/ebike/diagnostic/common/bus/Event;",
            "()V",
            "BrowserLoginLogoutComplete",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Authentication$Events$BrowserLoginLogoutComplete;",
            "domain-framework"
      }
   )
   public abstract static sealed class Events<PayloadType> extends Event<PayloadType> permits Authentication.Events.BrowserLoginLogoutComplete {
      private Events() {
      }

      public Events(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Authentication$Events$BrowserLoginLogoutComplete;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Authentication$Events;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class BrowserLoginLogoutComplete extends Authentication.Events<Boolean> {
         @NotNull
         public static final Authentication.Events.BrowserLoginLogoutComplete INSTANCE = new Authentication.Events.BrowserLoginLogoutComplete();

         private BrowserLoginLogoutComplete() {
            super(null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0015",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Authentication$LoginParameters;",
            "",
            "storeCredentials",
            "",
            "browseTo",
            "Lcom/bosch/ebike/diagnostic/common/common/concurrent/function/ThrowingConsumer;",
            "Ljava/net/URI;",
            "(ZLcom/bosch/ebike/diagnostic/common/common/concurrent/function/ThrowingConsumer;)V",
            "getBrowseTo",
            "()Lcom/bosch/ebike/diagnostic/common/common/concurrent/function/ThrowingConsumer;",
            "getStoreCredentials",
            "()Z",
            "component1",
            "component2",
            "copy",
            "equals",
            "other",
            "hashCode",
            "",
            "toString",
            "",
            "domain-framework"
      }
   )
   public static final class LoginParameters {
      private final boolean storeCredentials;
      @NotNull
      private final ThrowingConsumer<URI> browseTo;

      public LoginParameters(boolean storeCredentials, @NotNull ThrowingConsumer<URI> browseTo) {
         super();
         Intrinsics.checkNotNullParameter(browseTo, "browseTo");
         this.storeCredentials = storeCredentials;
         this.browseTo = browseTo;
      }

      public final boolean getStoreCredentials() {
         return this.storeCredentials;
      }

      @NotNull
      public final ThrowingConsumer<URI> getBrowseTo() {
         return this.browseTo;
      }

      public final boolean component1() {
         return this.storeCredentials;
      }

      @NotNull
      public final ThrowingConsumer<URI> component2() {
         return this.browseTo;
      }

      @NotNull
      public final Authentication.LoginParameters copy(boolean storeCredentials, @NotNull ThrowingConsumer<URI> browseTo) {
         Intrinsics.checkNotNullParameter(browseTo, "browseTo");
         return new Authentication.LoginParameters(storeCredentials, browseTo);
      }

      public static Authentication.LoginParameters copy$default(Authentication.LoginParameters original, boolean storeCredentials, ThrowingConsumer browseTo, int mask, Object marker) {
         if ((mask & 1) != 0) {
            storeCredentials = original.storeCredentials;
         }

         if ((mask & 2) != 0) {
            browseTo = original.browseTo;
         }

         return original.copy(storeCredentials, browseTo);
      }

      @NotNull
      @Override
      public String toString() {
         return "LoginParameters(storeCredentials=" + this.storeCredentials + ", browseTo=" + this.browseTo + ")";
      }

      @Override
      public int hashCode() {
         byte booleanFlag = (byte)(this.storeCredentials ? 1 : 0);
         if (this.storeCredentials) {
            booleanFlag = 1;
         }

         int result = booleanFlag;
         return result * 31 + this.browseTo.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof Authentication.LoginParameters loginParameters)) {
            return false;
         } else {
            return this.storeCredentials != loginParameters.storeCredentials ? false : Intrinsics.areEqual(this.browseTo, loginParameters.browseTo);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0015",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Authentication$LogoutParameters;",
            "",
            "doLogoutInBrowser",
            "",
            "browseTo",
            "Lcom/bosch/ebike/diagnostic/common/common/concurrent/function/ThrowingConsumer;",
            "Ljava/net/URI;",
            "(ZLcom/bosch/ebike/diagnostic/common/common/concurrent/function/ThrowingConsumer;)V",
            "getBrowseTo",
            "()Lcom/bosch/ebike/diagnostic/common/common/concurrent/function/ThrowingConsumer;",
            "getDoLogoutInBrowser",
            "()Z",
            "component1",
            "component2",
            "copy",
            "equals",
            "other",
            "hashCode",
            "",
            "toString",
            "",
            "domain-framework"
      }
   )
   public static final class LogoutParameters {
      private final boolean doLogoutInBrowser;
      @NotNull
      private final ThrowingConsumer<URI> browseTo;

      public LogoutParameters(boolean doLogoutInBrowser, @NotNull ThrowingConsumer<URI> browseTo) {
         super();
         Intrinsics.checkNotNullParameter(browseTo, "browseTo");
         this.doLogoutInBrowser = doLogoutInBrowser;
         this.browseTo = browseTo;
      }

      public final boolean getDoLogoutInBrowser() {
         return this.doLogoutInBrowser;
      }

      @NotNull
      public final ThrowingConsumer<URI> getBrowseTo() {
         return this.browseTo;
      }

      public final boolean component1() {
         return this.doLogoutInBrowser;
      }

      @NotNull
      public final ThrowingConsumer<URI> component2() {
         return this.browseTo;
      }

      @NotNull
      public final Authentication.LogoutParameters copy(boolean doLogoutInBrowser, @NotNull ThrowingConsumer<URI> browseTo) {
         Intrinsics.checkNotNullParameter(browseTo, "browseTo");
         return new Authentication.LogoutParameters(doLogoutInBrowser, browseTo);
      }

      public static Authentication.LogoutParameters copy$default(
         Authentication.LogoutParameters original, boolean doLogoutInBrowser, ThrowingConsumer browseTo, int mask, Object marker
      ) {
         if ((mask & 1) != 0) {
            doLogoutInBrowser = original.doLogoutInBrowser;
         }

         if ((mask & 2) != 0) {
            browseTo = original.browseTo;
         }

         return original.copy(doLogoutInBrowser, browseTo);
      }

      @NotNull
      @Override
      public String toString() {
         return "LogoutParameters(doLogoutInBrowser=" + this.doLogoutInBrowser + ", browseTo=" + this.browseTo + ")";
      }

      @Override
      public int hashCode() {
         byte booleanFlag = (byte)(this.doLogoutInBrowser ? 1 : 0);
         if (this.doLogoutInBrowser) {
            booleanFlag = 1;
         }

         int result = booleanFlag;
         return result * 31 + this.browseTo.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof Authentication.LogoutParameters logoutParameters)) {
            return false;
         } else {
            return this.doLogoutInBrowser != logoutParameters.doLogoutInBrowser ? false : Intrinsics.areEqual(this.browseTo, logoutParameters.browseTo);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003:\u0005\t\n\u000b\f\rB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0005\u000e\u000f\u0010\u0011\u0012\u00a8\u0006\u0013",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Authentication$Methods;",
            "ArgType",
            "RetType",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "Login",
            "Logout",
            "SetClientId",
            "UpdateTokens",
            "UpdateUrls",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Authentication$Methods$Login;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Authentication$Methods$Logout;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Authentication$Methods$SetClientId;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Authentication$Methods$UpdateTokens;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Authentication$Methods$UpdateUrls;",
            "domain-framework"
      }
   )
   public abstract static sealed class Methods<ArgType, RetType>
      extends Method<ArgType, RetType>
      permits Authentication.Methods.Login,
      Authentication.Methods.Logout,
      Authentication.Methods.SetClientId,
      Authentication.Methods.UpdateTokens,
      Authentication.Methods.UpdateUrls {
      @NotNull
      private final URI baseAddress = Authentication.INSTANCE.getAddress();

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
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Authentication$Methods$Login;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Authentication$Methods;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Authentication$LoginParameters;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/AccessToken;",
               "()V",
               "domain-framework"
         }
      )
      public static final class Login
         extends Authentication.Methods<Authentication.LoginParameters, com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken> {
         @NotNull
         public static final Authentication.Methods.Login INSTANCE = new Authentication.Methods.Login();

         private Login() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Authentication$Methods$Logout;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Authentication$Methods;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Authentication$LogoutParameters;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class Logout extends Authentication.Methods<Authentication.LogoutParameters, Boolean> {
         @NotNull
         public static final Authentication.Methods.Logout INSTANCE = new Authentication.Methods.Logout();

         private Logout() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Authentication$Methods$SetClientId;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Authentication$Methods;",
               "",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class SetClientId extends Authentication.Methods<String, Unit> {
         @NotNull
         public static final Authentication.Methods.SetClientId INSTANCE = new Authentication.Methods.SetClientId();

         private SetClientId() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Authentication$Methods$UpdateTokens;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Authentication$Methods;",
               "",
               "",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/Token;",
               "()V",
               "domain-framework"
         }
      )
      public static final class UpdateTokens extends Authentication.Methods<Unit, Map<String, ? extends Token>> {
         @NotNull
         public static final Authentication.Methods.UpdateTokens INSTANCE = new Authentication.Methods.UpdateTokens();

         private UpdateTokens() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Authentication$Methods$UpdateUrls;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Authentication$Methods;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/urls/UrlFileLookupMode;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class UpdateUrls extends Authentication.Methods<UrlFileLookupMode, Unit> {
         @NotNull
         public static final Authentication.Methods.UpdateUrls INSTANCE = new Authentication.Methods.UpdateUrls();

         private UpdateUrls() {
            super(null);
         }
      }
   }

   // Kotlin kennt keine geprüften Ausnahmen: new URI(...) wirft URISyntaxException unverändert weiter (sneakyThrow)
   private static java.net.URI uri$init(String uri) {
      try {
         return new java.net.URI(uri);
      } catch (java.net.URISyntaxException e) {
         throw uri$sneakyThrow(e);
      }
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E uri$sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }
}
