package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData;
import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.Event;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.file.Resource;
import java.net.URI;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0003\u0007\b\tB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\n",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ConfigurationContainer;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "()V",
         "address",
         "Ljava/net/URI;",
         "getAddress",
         "()Ljava/net/URI;",
         "Errors",
         "Events",
         "Methods",
         "domain-framework"
   }
)
public final class ConfigurationContainer extends AddressBook {
   @NotNull
   public static final ConfigurationContainer INSTANCE = new ConfigurationContainer();
   @NotNull
   private static final URI address = uri$init("/ConfigurationContainer/");

   private ConfigurationContainer() {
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
      d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ConfigurationContainer$Errors;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "()V",
            "MissingBikeDetails",
            "PayloadLengthExceeded",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ConfigurationContainer$Errors$MissingBikeDetails;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ConfigurationContainer$Errors$PayloadLengthExceeded;",
            "domain-framework"
      }
   )
   public abstract static sealed class Errors
      extends ErrorResult
      permits ConfigurationContainer.Errors.MissingBikeDetails,
      ConfigurationContainer.Errors.PayloadLengthExceeded {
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
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ConfigurationContainer$Errors$MissingBikeDetails;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ConfigurationContainer$Errors;",
               "()V",
               "domain-framework"
         }
      )
      public static final class MissingBikeDetails extends ConfigurationContainer.Errors {
         @NotNull
         public static final ConfigurationContainer.Errors.MissingBikeDetails INSTANCE = new ConfigurationContainer.Errors.MissingBikeDetails();

         private MissingBikeDetails() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ConfigurationContainer$Errors$PayloadLengthExceeded;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ConfigurationContainer$Errors;",
               "()V",
               "domain-framework"
         }
      )
      public static final class PayloadLengthExceeded extends ConfigurationContainer.Errors {
         @NotNull
         public static final ConfigurationContainer.Errors.PayloadLengthExceeded INSTANCE = new ConfigurationContainer.Errors.PayloadLengthExceeded();

         private PayloadLengthExceeded() {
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
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ConfigurationContainer$Events;",
            "PayloadType",
            "Lcom/bosch/ebike/diagnostic/common/bus/Event;",
            "()V",
            "ForceRecalculationOfBrowserViewErrorsAndWarnings",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ConfigurationContainer$Events$ForceRecalculationOfBrowserViewErrorsAndWarnings;",
            "domain-framework"
      }
   )
   public abstract static sealed class Events<PayloadType>
      extends Event<PayloadType>
      permits ConfigurationContainer.Events.ForceRecalculationOfBrowserViewErrorsAndWarnings {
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
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ConfigurationContainer$Events$ForceRecalculationOfBrowserViewErrorsAndWarnings;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ConfigurationContainer$Events;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class ForceRecalculationOfBrowserViewErrorsAndWarnings extends ConfigurationContainer.Events<Boolean> {
         @NotNull
         public static final ConfigurationContainer.Events.ForceRecalculationOfBrowserViewErrorsAndWarnings INSTANCE = new ConfigurationContainer.Events.ForceRecalculationOfBrowserViewErrorsAndWarnings();

         private ForceRecalculationOfBrowserViewErrorsAndWarnings() {
            super(null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003:\u0002\t\nB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0002\u000b\f\u00a8\u0006\r",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ConfigurationContainer$Methods;",
            "ArgType",
            "RetType",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "BuildConfigurationContainer",
            "BuildConfigurationContainerForBackup",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ConfigurationContainer$Methods$BuildConfigurationContainer;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ConfigurationContainer$Methods$BuildConfigurationContainerForBackup;",
            "domain-framework"
      }
   )
   public abstract static sealed class Methods<ArgType, RetType>
      extends Method<ArgType, RetType>
      permits ConfigurationContainer.Methods.BuildConfigurationContainer,
      ConfigurationContainer.Methods.BuildConfigurationContainerForBackup {
      @NotNull
      private final URI baseAddress = ConfigurationContainer.INSTANCE.getAddress();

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
         d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0004\u0012\u00020\u00050\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ConfigurationContainer$Methods$BuildConfigurationContainer;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ConfigurationContainer$Methods;",
               "Lkotlin/Pair;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/IdentificationData;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/CompleteConfiguration;",
               "Lcom/bosch/ebike/diagnostic/common/common/file/Resource;",
               "()V",
               "domain-framework"
         }
      )
      public static final class BuildConfigurationContainer
         extends ConfigurationContainer.Methods<Pair<? extends IdentificationData, ? extends CompleteConfiguration>, Resource> {
         @NotNull
         public static final ConfigurationContainer.Methods.BuildConfigurationContainer INSTANCE = new ConfigurationContainer.Methods.BuildConfigurationContainer();

         private BuildConfigurationContainer() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0004\u0012\u00020\u00050\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ConfigurationContainer$Methods$BuildConfigurationContainerForBackup;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ConfigurationContainer$Methods;",
               "Lkotlin/Pair;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/IdentificationData;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/CompleteConfiguration;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class BuildConfigurationContainerForBackup
         extends ConfigurationContainer.Methods<Pair<? extends IdentificationData, ? extends CompleteConfiguration>, byte[]> {
         @NotNull
         public static final ConfigurationContainer.Methods.BuildConfigurationContainerForBackup INSTANCE = new ConfigurationContainer.Methods.BuildConfigurationContainerForBackup();

         private BuildConfigurationContainerForBackup() {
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
