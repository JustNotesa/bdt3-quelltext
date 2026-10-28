package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.ExternalSystemUrlFromJson;
import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.vdurmont.semver4j.Semver;
import java.net.URI;
import java.net.URL;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/** @deprecated */
@Deprecated(message = "Use UrlProviderService instead")
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u00c7\u0002\u0018\u00002\u00020\u0001:\u0002\u0007\bB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\t",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/urls/Urls;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "()V",
         "address",
         "Ljava/net/URI;",
         "getAddress",
         "()Ljava/net/URI;",
         "DataPoints",
         "Methods",
         "domain-framework"
   }
)
public final class Urls extends AddressBook {
   @NotNull
   public static final Urls INSTANCE = new Urls();
   @NotNull
   private static final URI address = uri$init("/Urls/");

   private Urls() {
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
      d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001\bB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\t\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/urls/Urls$DataPoints;",
            "PayloadType",
            "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "CustomUrlsAreBeingUsed",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/urls/Urls$DataPoints$CustomUrlsAreBeingUsed;",
            "domain-framework"
      }
   )
   public abstract static sealed class DataPoints<PayloadType> extends DataPoint<PayloadType> permits Urls.DataPoints.CustomUrlsAreBeingUsed {
      @NotNull
      private final URI baseAddress = Urls.INSTANCE.getAddress();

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
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/urls/Urls$DataPoints$CustomUrlsAreBeingUsed;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/urls/Urls$DataPoints;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class CustomUrlsAreBeingUsed extends Urls.DataPoints<Boolean> {
         @NotNull
         public static final Urls.DataPoints.CustomUrlsAreBeingUsed INSTANCE = new Urls.DataPoints.CustomUrlsAreBeingUsed();

         private CustomUrlsAreBeingUsed() {
            super(null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003:\u0004\t\n\u000b\fB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0004\r\u000e\u000f\u0010\u00a8\u0006\u0011",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/urls/Urls$Methods;",
            "ArgType",
            "RetType",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "GetUrl",
            "GetUrlObject",
            "GetUrlsPki",
            "GetUrlsVersion",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/urls/Urls$Methods$GetUrl;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/urls/Urls$Methods$GetUrlObject;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/urls/Urls$Methods$GetUrlsPki;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/urls/Urls$Methods$GetUrlsVersion;",
            "domain-framework"
      }
   )
   public abstract static sealed class Methods<ArgType, RetType>
      extends Method<ArgType, RetType>
      permits Urls.Methods.GetUrl,
      Urls.Methods.GetUrlObject,
      Urls.Methods.GetUrlsPki,
      Urls.Methods.GetUrlsVersion {
      @NotNull
      private final URI baseAddress = Urls.INSTANCE.getAddress();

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
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/urls/Urls$Methods$GetUrl;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/urls/Urls$Methods;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/urls/ExternalSystemUrl;",
               "Ljava/net/URL;",
               "()V",
               "domain-framework"
         }
      )
      public static final class GetUrl extends Urls.Methods<ExternalSystemUrl, URL> {
         @NotNull
         public static final Urls.Methods.GetUrl INSTANCE = new Urls.Methods.GetUrl();

         private GetUrl() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0004\u0012\u00020\u00050\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/urls/Urls$Methods$GetUrlObject;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/urls/Urls$Methods;",
               "Lkotlin/Pair;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/urls/ExternalSystemUrl;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/urls/UrlFileLookupMode;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/ExternalSystemUrlFromJson;",
               "()V",
               "domain-framework"
         }
      )
      public static final class GetUrlObject extends Urls.Methods<Pair<? extends ExternalSystemUrl, ? extends UrlFileLookupMode>, ExternalSystemUrlFromJson> {
         @NotNull
         public static final Urls.Methods.GetUrlObject INSTANCE = new Urls.Methods.GetUrlObject();

         private GetUrlObject() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/urls/Urls$Methods$GetUrlsPki;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/urls/Urls$Methods;",
               "",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class GetUrlsPki extends Urls.Methods<Unit, String> {
         @NotNull
         public static final Urls.Methods.GetUrlsPki INSTANCE = new Urls.Methods.GetUrlsPki();

         private GetUrlsPki() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/urls/Urls$Methods$GetUrlsVersion;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/urls/Urls$Methods;",
               "",
               "Lcom/vdurmont/semver4j/Semver;",
               "()V",
               "domain-framework"
         }
      )
      public static final class GetUrlsVersion extends Urls.Methods<Unit, Semver> {
         @NotNull
         public static final Urls.Methods.GetUrlsVersion INSTANCE = new Urls.Methods.GetUrlsVersion();

         private GetUrlsVersion() {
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
