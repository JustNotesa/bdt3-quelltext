package com.bosch.ebike.diagnostic.domain.common.resource.api;

import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.file.Resource;
import java.net.URI;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.UShort;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u0007\bB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\t",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/common/resource/api/ResourceRegistry;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "()V",
         "address",
         "Ljava/net/URI;",
         "getAddress",
         "()Ljava/net/URI;",
         "Errors",
         "Methods",
         "eds-domain"
   }
)
public final class ResourceRegistry extends AddressBook {
   @NotNull
   public static final ResourceRegistry INSTANCE = new ResourceRegistry();
   @NotNull
   private static final URI address;

   static {
      // Kotlin: geprüfte Ausnahme unverändert weiterwerfen (wie im Bytecode)
      try {
         address = new URI("/ResourceRegistry/");
      } catch (java.net.URISyntaxException $e) {
         throw ResourceRegistry.<RuntimeException>sneakyThrow($e);
      }
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }

   private ResourceRegistry() {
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
            "Lcom/bosch/ebike/diagnostic/domain/common/resource/api/ResourceRegistry$Errors;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "()V",
            "UnknownResource",
            "Lcom/bosch/ebike/diagnostic/domain/common/resource/api/ResourceRegistry$Errors$UnknownResource;",
            "eds-domain"
      }
   )
   public abstract static sealed class Errors extends ErrorResult permits ResourceRegistry.Errors.UnknownResource {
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
               "Lcom/bosch/ebike/diagnostic/domain/common/resource/api/ResourceRegistry$Errors$UnknownResource;",
               "Lcom/bosch/ebike/diagnostic/domain/common/resource/api/ResourceRegistry$Errors;",
               "()V",
               "eds-domain"
         }
      )
      public static final class UnknownResource extends ResourceRegistry.Errors {
         @NotNull
         public static final ResourceRegistry.Errors.UnknownResource INSTANCE = new ResourceRegistry.Errors.UnknownResource();

         private UnknownResource() {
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
            "Lcom/bosch/ebike/diagnostic/domain/common/resource/api/ResourceRegistry$Methods;",
            "ArgType",
            "ReturnType",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "CreateResourceForLbtpPushToDataPoint",
            "GetResourceById",
            "RegisterResource",
            "Lcom/bosch/ebike/diagnostic/domain/common/resource/api/ResourceRegistry$Methods$CreateResourceForLbtpPushToDataPoint;",
            "Lcom/bosch/ebike/diagnostic/domain/common/resource/api/ResourceRegistry$Methods$GetResourceById;",
            "Lcom/bosch/ebike/diagnostic/domain/common/resource/api/ResourceRegistry$Methods$RegisterResource;",
            "eds-domain"
      }
   )
   public abstract static sealed class Methods<ArgType, ReturnType>
      extends Method<ArgType, ReturnType>
      permits ResourceRegistry.Methods.CreateResourceForLbtpPushToDataPoint,
      ResourceRegistry.Methods.GetResourceById,
      ResourceRegistry.Methods.RegisterResource {
      @NotNull
      private final URI baseAddress = ResourceRegistry.INSTANCE.getAddress();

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
         d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0004\u0012\u00020\u00050\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0006\u00f8\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0007",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/common/resource/api/ResourceRegistry$Methods$CreateResourceForLbtpPushToDataPoint;",
               "Lcom/bosch/ebike/diagnostic/domain/common/resource/api/ResourceRegistry$Methods;",
               "Lkotlin/Pair;",
               "Lkotlin/UShort;",
               "",
               "Lcom/bosch/ebike/diagnostic/common/common/file/Resource;",
               "()V",
               "eds-domain"
         }
      )
      @ExperimentalUnsignedTypes
      public static final class CreateResourceForLbtpPushToDataPoint extends ResourceRegistry.Methods<Pair<? extends UShort, ? extends String>, Resource> {
         @NotNull
         public static final ResourceRegistry.Methods.CreateResourceForLbtpPushToDataPoint INSTANCE = new ResourceRegistry.Methods.CreateResourceForLbtpPushToDataPoint();

         private CreateResourceForLbtpPushToDataPoint() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/common/resource/api/ResourceRegistry$Methods$GetResourceById;",
               "Lcom/bosch/ebike/diagnostic/domain/common/resource/api/ResourceRegistry$Methods;",
               "",
               "Lcom/bosch/ebike/diagnostic/common/common/file/Resource;",
               "()V",
               "eds-domain"
         }
      )
      public static final class GetResourceById extends ResourceRegistry.Methods<String, Resource> {
         @NotNull
         public static final ResourceRegistry.Methods.GetResourceById INSTANCE = new ResourceRegistry.Methods.GetResourceById();

         private GetResourceById() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/common/resource/api/ResourceRegistry$Methods$RegisterResource;",
               "Lcom/bosch/ebike/diagnostic/domain/common/resource/api/ResourceRegistry$Methods;",
               "Lcom/bosch/ebike/diagnostic/common/common/file/Resource;",
               "()V",
               "eds-domain"
         }
      )
      public static final class RegisterResource extends ResourceRegistry.Methods<Resource, Resource> {
         @NotNull
         public static final ResourceRegistry.Methods.RegisterResource INSTANCE = new ResourceRegistry.Methods.RegisterResource();

         private RegisterResource() {
            super(null);
         }
      }
   }
}
