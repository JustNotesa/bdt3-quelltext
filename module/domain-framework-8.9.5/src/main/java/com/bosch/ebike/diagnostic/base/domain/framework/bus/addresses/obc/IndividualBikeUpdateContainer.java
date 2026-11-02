package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.DownloadProgress;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfoBes3;
import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetsResponseData;
import java.net.URI;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/** @deprecated */
@Deprecated(message = "use IbdUpdateFacade")
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u00c7\u0002\u0018\u00002\u00020\u0001:\u0002\u0007\bB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\t",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IndividualBikeUpdateContainer;",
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
public final class IndividualBikeUpdateContainer extends AddressBook {
   @NotNull
   public static final IndividualBikeUpdateContainer INSTANCE = new IndividualBikeUpdateContainer();
   @NotNull
   private static final URI address = uri$init("/IndividualBikeUpdateContainer/");

   private IndividualBikeUpdateContainer() {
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
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0005\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0005",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IndividualBikeUpdateContainer$Errors;",
            "",
            "()V",
            "DownloadError",
            "HttpError",
            "domain-framework"
      }
   )
   public abstract static class Errors {
      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\u0002\u0010\u0003J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u00c6\u0003J\u0015\u0010\u0007\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u00c6\u0001J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u00d6\u0003J\t\u0010\f\u001a\u00020\rH\u00d6\u0001J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0010",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IndividualBikeUpdateContainer$Errors$DownloadError;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "error",
               "(Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;)V",
               "getError",
               "()Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "component1",
               "copy",
               "equals",
               "",
               "other",
               "",
               "hashCode",
               "",
               "toString",
               "",
               "domain-framework"
         }
      )
      public static final class DownloadError extends ErrorResult {
         @Nullable
         private final ErrorResult error;

         public DownloadError(@Nullable ErrorResult error) {
            this.error = error;
         }

         @Nullable
         public final ErrorResult getError() {
            return this.error;
         }

         @Nullable
         public final ErrorResult component1() {
            return this.error;
         }

         @NotNull
         public final IndividualBikeUpdateContainer.Errors.DownloadError copy(@Nullable ErrorResult error) {
            return new IndividualBikeUpdateContainer.Errors.DownloadError(error);
         }

         public static IndividualBikeUpdateContainer.Errors.DownloadError copy$default(
            IndividualBikeUpdateContainer.Errors.DownloadError this$0, ErrorResult error, int mask, Object marker
         ) {
            if ((mask & 1) != 0) {
               error = this$0.error;
            }

            return this$0.copy(error);
         }

         @NotNull
         @Override
         public String toString() {
            return "DownloadError(error=" + this.error + ")";
         }

         @Override
         public int hashCode() {
            return this.error == null ? 0 : this.error.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof IndividualBikeUpdateContainer.Errors.DownloadError otherDownloadError) ? false : Intrinsics.areEqual(this.error, otherDownloadError.error);
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IndividualBikeUpdateContainer$Errors$HttpError;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "msg",
               "",
               "(Ljava/lang/String;)V",
               "getMsg",
               "()Ljava/lang/String;",
               "component1",
               "copy",
               "equals",
               "",
               "other",
               "",
               "hashCode",
               "",
               "toString",
               "domain-framework"
         }
      )
      public static final class HttpError extends ErrorResult {
         @Nullable
         private final String msg;

         public HttpError(@Nullable String msg) {
            this.msg = msg;
         }

         @Nullable
         public final String getMsg() {
            return this.msg;
         }

         @Nullable
         public final String component1() {
            return this.msg;
         }

         @NotNull
         public final IndividualBikeUpdateContainer.Errors.HttpError copy(@Nullable String msg) {
            return new IndividualBikeUpdateContainer.Errors.HttpError(msg);
         }

         public static IndividualBikeUpdateContainer.Errors.HttpError copy$default(
            IndividualBikeUpdateContainer.Errors.HttpError this$0, String msg, int mask, Object marker
         ) {
            if ((mask & 1) != 0) {
               msg = this$0.msg;
            }

            return this$0.copy(msg);
         }

         @NotNull
         @Override
         public String toString() {
            return "HttpError(msg=" + this.msg + ")";
         }

         @Override
         public int hashCode() {
            return this.msg == null ? 0 : this.msg.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof IndividualBikeUpdateContainer.Errors.HttpError otherHttpError) ? false : Intrinsics.areEqual(this.msg, otherHttpError.msg);
            }
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003:\u0004\t\n\u000b\fB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0004\r\u000e\u000f\u0010\u00a8\u0006\u0011",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IndividualBikeUpdateContainer$Methods;",
            "ArgType",
            "RetType",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "DownloadLatestAssistModes",
            "DownloadLatestFirmwares",
            "GetLatestFirmwareVersions",
            "GetReleaseInformation",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IndividualBikeUpdateContainer$Methods$DownloadLatestAssistModes;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IndividualBikeUpdateContainer$Methods$DownloadLatestFirmwares;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IndividualBikeUpdateContainer$Methods$GetLatestFirmwareVersions;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IndividualBikeUpdateContainer$Methods$GetReleaseInformation;",
            "domain-framework"
      }
   )
   public abstract static sealed class Methods<ArgType, RetType>
      extends Method<ArgType, RetType>
      permits IndividualBikeUpdateContainer.Methods.DownloadLatestAssistModes,
      IndividualBikeUpdateContainer.Methods.DownloadLatestFirmwares,
      IndividualBikeUpdateContainer.Methods.GetLatestFirmwareVersions,
      IndividualBikeUpdateContainer.Methods.GetReleaseInformation {
      @NotNull
      private final URI baseAddress = IndividualBikeUpdateContainer.INSTANCE.getAddress();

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
         d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001f\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IndividualBikeUpdateContainer$Methods$DownloadLatestAssistModes;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IndividualBikeUpdateContainer$Methods;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfoBes3;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/DownloadProgress;",
               "()V",
               "domain-framework"
         }
      )
      public static final class DownloadLatestAssistModes extends IndividualBikeUpdateContainer.Methods<Collection<IbdVersionInfoBes3>, List<DownloadProgress>> {
         @NotNull
         public static final IndividualBikeUpdateContainer.Methods.DownloadLatestAssistModes INSTANCE = new IndividualBikeUpdateContainer.Methods.DownloadLatestAssistModes();

         private DownloadLatestAssistModes() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IndividualBikeUpdateContainer$Methods$DownloadLatestFirmwares;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IndividualBikeUpdateContainer$Methods;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/DownloadProgress;",
               "()V",
               "domain-framework"
         }
      )
      public static final class DownloadLatestFirmwares extends IndividualBikeUpdateContainer.Methods<Set<Component>, List<DownloadProgress>> {
         @NotNull
         public static final IndividualBikeUpdateContainer.Methods.DownloadLatestFirmwares INSTANCE = new IndividualBikeUpdateContainer.Methods.DownloadLatestFirmwares();

         private DownloadLatestFirmwares() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002 \u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0004\u0012\u00020\u00060\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IndividualBikeUpdateContainer$Methods$GetLatestFirmwareVersions;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IndividualBikeUpdateContainer$Methods;",
               "Lkotlin/Pair;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
               "Ljava/util/UUID;",
               "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseData;",
               "()V",
               "domain-framework"
         }
      )
      public static final class GetLatestFirmwareVersions
         extends IndividualBikeUpdateContainer.Methods<Pair<? extends Set<Component>, ? extends UUID>, UpdateSetsResponseData> {
         @NotNull
         public static final IndividualBikeUpdateContainer.Methods.GetLatestFirmwareVersions INSTANCE = new IndividualBikeUpdateContainer.Methods.GetLatestFirmwareVersions();

         private GetLatestFirmwareVersions() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0005\u00a8\u0006\u0006",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IndividualBikeUpdateContainer$Methods$GetReleaseInformation;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IndividualBikeUpdateContainer$Methods;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ReleaseInformationLegacy;",
               "()V",
               "domain-framework"
         }
      )
      public static final class GetReleaseInformation extends IndividualBikeUpdateContainer.Methods<Set<Component>, Set<ReleaseInformationLegacy>> {
         @NotNull
         public static final IndividualBikeUpdateContainer.Methods.GetReleaseInformation INSTANCE = new IndividualBikeUpdateContainer.Methods.GetReleaseInformation();

         private GetReleaseInformation() {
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
