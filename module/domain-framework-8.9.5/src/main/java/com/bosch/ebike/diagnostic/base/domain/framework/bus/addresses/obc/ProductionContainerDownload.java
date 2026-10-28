package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc;

import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.ReleaseSetOemResponse;
import java.net.URI;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u0007\bB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\t",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ProductionContainerDownload;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "()V",
         "address",
         "Ljava/net/URI;",
         "getAddress",
         "()Ljava/net/URI;",
         "Errors",
         "Methods",
         "domain-framework"
   }
)
public final class ProductionContainerDownload extends AddressBook {
   @NotNull
   public static final ProductionContainerDownload INSTANCE = new ProductionContainerDownload();
   @NotNull
   private static final URI address = uri$init("/ProductionContainerObc/");

   private ProductionContainerDownload() {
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
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0001\u0004\u00a8\u0006\u0005",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ProductionContainerDownload$Errors;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "()V",
            "EmptyResponse",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ProductionContainerDownload$Errors$EmptyResponse;",
            "domain-framework"
      }
   )
   public abstract static sealed class Errors extends ErrorResult permits ProductionContainerDownload.Errors.EmptyResponse {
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
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ProductionContainerDownload$Errors$EmptyResponse;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ProductionContainerDownload$Errors;",
               "()V",
               "domain-framework"
         }
      )
      public static final class EmptyResponse extends ProductionContainerDownload.Errors {
         @NotNull
         public static final ProductionContainerDownload.Errors.EmptyResponse INSTANCE = new ProductionContainerDownload.Errors.EmptyResponse();

         private EmptyResponse() {
            super(null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003:\u0003\t\n\u000bB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0003\f\r\u000e\u00a8\u0006\u000f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ProductionContainerDownload$Methods;",
            "ArgType",
            "RetType",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "DownloadContainer",
            "GetBrands",
            "GetReleaseSets",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ProductionContainerDownload$Methods$DownloadContainer;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ProductionContainerDownload$Methods$GetBrands;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ProductionContainerDownload$Methods$GetReleaseSets;",
            "domain-framework"
      }
   )
   public abstract static sealed class Methods<ArgType, RetType>
      extends Method<ArgType, RetType>
      permits ProductionContainerDownload.Methods.DownloadContainer,
      ProductionContainerDownload.Methods.GetBrands,
      ProductionContainerDownload.Methods.GetReleaseSets {
      @NotNull
      private final URI baseAddress = ProductionContainerDownload.INSTANCE.getAddress();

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
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ProductionContainerDownload$Methods$DownloadContainer;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ProductionContainerDownload$Methods;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/DownloadProductionContainerParameters;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class DownloadContainer extends ProductionContainerDownload.Methods<DownloadProductionContainerParameters, Unit> {
         @NotNull
         public static final ProductionContainerDownload.Methods.DownloadContainer INSTANCE = new ProductionContainerDownload.Methods.DownloadContainer();

         private DownloadContainer() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0005\u00a8\u0006\u0006",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ProductionContainerDownload$Methods$GetBrands;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ProductionContainerDownload$Methods;",
               "",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/BrandInfo;",
               "()V",
               "domain-framework"
         }
      )
      public static final class GetBrands extends ProductionContainerDownload.Methods<Unit, List<? extends BrandInfo>> {
         @NotNull
         public static final ProductionContainerDownload.Methods.GetBrands INSTANCE = new ProductionContainerDownload.Methods.GetBrands();

         private GetBrands() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0005\u00a8\u0006\u0006",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ProductionContainerDownload$Methods$GetReleaseSets;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ProductionContainerDownload$Methods;",
               "",
               "",
               "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ReleaseSetOemResponse;",
               "()V",
               "domain-framework"
         }
      )
      public static final class GetReleaseSets extends ProductionContainerDownload.Methods<String, List<? extends ReleaseSetOemResponse>> {
         @NotNull
         public static final ProductionContainerDownload.Methods.GetReleaseSets INSTANCE = new ProductionContainerDownload.Methods.GetReleaseSets();

         private GetReleaseSets() {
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
