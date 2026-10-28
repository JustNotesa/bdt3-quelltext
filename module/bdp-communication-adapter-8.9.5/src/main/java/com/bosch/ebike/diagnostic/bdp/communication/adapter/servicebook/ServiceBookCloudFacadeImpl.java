package com.bosch.ebike.diagnostic.bdp.communication.adapter.servicebook;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.api.DigitalServiceBookConfiguration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.ApiConfiguration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.HttpServiceLegacy;
import com.bosch.ebike.diagnostic.bdp.domain.service.bikeidchange.BikeIdChangeInformation;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.DeactivatedServiceBookEntries;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookCloudFacade;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookEntries;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookEntry;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookAddress.Errors;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookAddress.Errors.ConnectionError;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookAddress.Errors.HttpError;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookAddress.Errors.ParsingError;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookAddress.Errors.UnspecificConnectionError;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.apiPackage.DigitalServiceBookApi;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ClientException;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure.ServerException;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.DeactivatedRecords;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ExtendedServiceRecordResponse;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ExtendedServiceRecordResponseData;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceRecordCreateBody;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceRecordResponseItem;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.UpdateBikeIdRequestBody;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.squareup.moshi.JsonDataException;
import java.io.IOException;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000 *2\u00020\u00012\u00020\u0002:\u0001*B\u0017\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J$\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0014J\u001c\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0018\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0015H\u0014J$\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0015H\u0016J\u001c\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001e0\u00112\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0014\u001a\u00020\u0015H\u0014J\u0010\u0010 \u001a\n\u0012\u0006\b\u0001\u0012\u00020\"0!H\u0014J\u0018\u0010#\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0015H\u0014J\u0012\u0010$\u001a\u00020\u00132\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u001c\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010(\u001a\u00020)H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006+",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/ServiceBookCloudFacadeImpl;",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookCloudFacade;",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/base/HttpServiceLegacy;",
         "serviceBookConverter",
         "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/ServiceBookEntryConverter;",
         "bikeIdChangeConverter",
         "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/BikeIdChangeDetailsConverter;",
         "(Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/ServiceBookEntryConverter;Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/BikeIdChangeDetailsConverter;)V",
         "api",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/apiPackage/DigitalServiceBookApi;",
         "config",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/api/DigitalServiceBookConfiguration;",
         "getConfig",
         "()Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/api/DigitalServiceBookConfiguration;",
         "setConfig",
         "(Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/api/DigitalServiceBookConfiguration;)V",
         "createEntryInCloud",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "bikeId",
         "Ljava/util/UUID;",
         "entry",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;",
         "deleteAllEntriesForEBikeFromCloud",
         "deleteAllEntriesFromCloud",
         "deleteEntryByIdInCloud",
         "entryId",
         "deleteEntryFromCloud",
         "fetchEntriesFromCloud",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntries;",
         "fetchEntriesFromCloudAndConvert",
         "getConfigurations",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/base/ApiConfiguration;",
         "postEntryInCloud",
         "setBasePath",
         "basePath",
         "",
         "updateBikeIdInCloud",
         "bikeIdChangeInformation",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/bikeidchange/BikeIdChangeInformation;",
         "Companion",
         "bdp-communication-adapter"
   }
)
@ExperimentalUnsignedTypes
public class ServiceBookCloudFacadeImpl extends HttpServiceLegacy implements ServiceBookCloudFacade {
   @NotNull
   public static final ServiceBookCloudFacadeImpl.Companion Companion = new ServiceBookCloudFacadeImpl.Companion(null);
   @Inject
   public DigitalServiceBookConfiguration config;
   private DigitalServiceBookApi api;
   @NotNull
   private final ServiceBookEntryConverter serviceBookConverter;
   @NotNull
   private final BikeIdChangeDetailsConverter bikeIdChangeConverter;
   @NotNull
   public static final String apiAcceptV2 = "application/vnd.api.v2+json";
   @NotNull
   public static final String errorMessageConnectionServer = "Could not establish connection to server: ";
   @NotNull
   public static final String errorMessageUnknown = "Unknown error while trying to connect to server: ";

   @Inject
   public ServiceBookCloudFacadeImpl(@NotNull ServiceBookEntryConverter serviceBookConverter, @NotNull BikeIdChangeDetailsConverter bikeIdChangeConverter) {
      super(ServiceBookCloudFacadeImplAddress.INSTANCE, CollectionsKt.emptyList(), ExternalSystemUrl.OBC_DIGITAL_SERVICE_BOOK);
      Intrinsics.checkNotNullParameter(serviceBookConverter, "serviceBookConverter");
      Intrinsics.checkNotNullParameter(bikeIdChangeConverter, "bikeIdChangeConverter");
      this.serviceBookConverter = serviceBookConverter;
      this.bikeIdChangeConverter = bikeIdChangeConverter;
   }

   @NotNull
   public final DigitalServiceBookConfiguration getConfig() {
      if (this.config != null) {
         return this.config;
      }

      Intrinsics.throwUninitializedPropertyAccessException("config");
      return null;
   }

   public final void setConfig(@NotNull DigitalServiceBookConfiguration $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.config = $set$$$;
   }

   @NotNull
   @Override
   public Either<ErrorResult, ServiceBookEntries> fetchEntriesFromCloud(@NotNull UUID bikeId) {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");

      Errors entries;
      try {
         if (false) throw (IOException)null; // Kotlin: ungeprüfte Ausnahme, kein Bytecode
         ServiceBookEntries entriesx = this.fetchEntriesFromCloudAndConvert(bikeId);
         Either var11 = Either.right(entriesx);
         Intrinsics.checkNotNullExpressionValue(var11, "right(entries)");
         return var11;
      } catch (ClientException e) {
         entries = new HttpError("Client error fetching service book entries: " + e.getMessage(), e.getStatusCode());
      } catch (ServerException e) {
         entries = new HttpError("Server error fetching service book entries: " + e.getMessage(), e.getStatusCode());
      } catch (JsonDataException e) {
         entries = new ParsingError("Could not parse server response: " + e.getMessage());
      } catch (IOException e) {
         entries = new ConnectionError("Could not establish connection to server: " + e.getMessage());
      } catch (Throwable e) {
         entries = new UnspecificConnectionError("Unknown error while trying to connect to server: " + e.getMessage());
      }

      Errors errorResult = entries;
      Either var10000 = Either.left(errorResult);
      Intrinsics.checkNotNullExpressionValue(var10000, "left(errorResult)");
      return var10000;
   }

   @NotNull
   @Override
   public Either<ErrorResult, Unit> createEntryInCloud(@NotNull UUID bikeId, @NotNull ServiceBookEntry entry) {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(entry, "entry");

      Errors var4;
      try {
         if (false) throw (IOException)null; // Kotlin: ungeprüfte Ausnahme, kein Bytecode
         this.postEntryInCloud(entry, bikeId);
         Either var10 = Either.right(Unit.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(var10, "right(Unit)");
         return var10;
      } catch (ClientException e) {
         var4 = new HttpError("Client error creating service book entry: " + e.getMessage(), e.getStatusCode());
      } catch (ServerException e) {
         var4 = new HttpError("Server error creating service book entry: " + e.getMessage(), e.getStatusCode());
      } catch (IOException e) {
         var4 = new ConnectionError("Could not establish connection to server: " + e.getMessage());
      } catch (Throwable e) {
         var4 = new UnspecificConnectionError("Unknown error while trying to connect to server: " + e.getMessage());
      }

      Errors errorResult = var4;
      Either var10000 = Either.left(errorResult);
      Intrinsics.checkNotNullExpressionValue(var10000, "left(errorResult)");
      return var10000;
   }

   @NotNull
   @Override
   public Either<ErrorResult, Unit> deleteEntryFromCloud(@NotNull UUID bikeId, @NotNull UUID entryId) {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(entryId, "entryId");

      Errors var4;
      try {
         if (false) throw (IOException)null; // Kotlin: ungeprüfte Ausnahme, kein Bytecode
         this.deleteEntryByIdInCloud(bikeId, entryId);
         Either var10 = Either.right(Unit.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(var10, "right(Unit)");
         return var10;
      } catch (ClientException e) {
         var4 = new HttpError("Client error deleting service book entry: " + e.getMessage(), e.getStatusCode());
      } catch (ServerException e) {
         var4 = new HttpError("Server error deleting service book entry: " + e.getMessage(), e.getStatusCode());
      } catch (IOException e) {
         var4 = new ConnectionError("Could not establish connection to server: " + e.getMessage());
      } catch (Throwable e) {
         var4 = new UnspecificConnectionError("Unknown error while trying to connect to server: " + e.getMessage());
      }

      Errors errorResult = var4;
      Either var10000 = Either.left(errorResult);
      Intrinsics.checkNotNullExpressionValue(var10000, "left(errorResult)");
      return var10000;
   }

   @NotNull
   @Override
   public Either<ErrorResult, Unit> deleteAllEntriesFromCloud(@NotNull UUID bikeId) {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");

      Errors var3;
      try {
         if (false) throw (IOException)null; // Kotlin: ungeprüfte Ausnahme, kein Bytecode
         this.deleteAllEntriesForEBikeFromCloud(bikeId);
         Either var9 = Either.right(Unit.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(var9, "right(Unit)");
         return var9;
      } catch (ClientException e) {
         var3 = new HttpError("Client error deleting all service book entries: " + e.getMessage(), e.getStatusCode());
      } catch (ServerException e) {
         var3 = new HttpError("Server error deleting all service book entries: " + e.getMessage(), e.getStatusCode());
      } catch (IOException e) {
         var3 = new ConnectionError("Could not establish connection to server: " + e.getMessage());
      } catch (Throwable e) {
         var3 = new UnspecificConnectionError("Unknown error while trying to connect to server: " + e.getMessage());
      }

      Errors errorResult = var3;
      Either var10000 = Either.left(errorResult);
      Intrinsics.checkNotNullExpressionValue(var10000, "left(errorResult)");
      return var10000;
   }

   @NotNull
   @Override
   public Either<ErrorResult, Unit> updateBikeIdInCloud(@NotNull BikeIdChangeInformation bikeIdChangeInformation) {
      Intrinsics.checkNotNullParameter(bikeIdChangeInformation, "bikeIdChangeInformation");
      UpdateBikeIdRequestBody body = this.bikeIdChangeConverter.convertBikeIdChangeInfo(bikeIdChangeInformation);

      ErrorResult var4;
      try {
         DigitalServiceBookApi var10 = this.api;
         if (this.api == null) {
            Intrinsics.throwUninitializedPropertyAccessException("api");
            var10 = null;
         }

         String var10001 = this.getUserAgent();
         Intrinsics.checkNotNullExpressionValue(var10001, "userAgent");
         var10.serviceBooksUpdateBikeIdPost(var10001, body);
         Either var11 = Either.right(Unit.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(var11, "right(Unit)");
         return var11;
      } catch (UnsupportedOperationException e) {
         var4 = new ErrorMessage("Unsupported operation.");
      } catch (ServerException e) {
         var4 = new HttpError("Server error on update Id request: " + e.getMessage(), e.getStatusCode());
      } catch (ClientException e) {
         var4 = new HttpError("Client error on update Id request: " + e.getMessage(), e.getStatusCode());
      } catch (Throwable e) {
         var4 = new UnspecificConnectionError("Unknown error while trying to connect to server: " + e.getMessage());
      }

      ErrorResult errorResult = var4;
      Either var10000 = Either.left(errorResult);
      Intrinsics.checkNotNullExpressionValue(var10000, "left(errorResult)");
      return var10000;
   }

   protected void postEntryInCloud(@NotNull ServiceBookEntry entry, @NotNull UUID bikeId) {
      Intrinsics.checkNotNullParameter(entry, "entry");
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      ServiceRecordCreateBody body = this.serviceBookConverter.toCreateEntryBody(entry);
      DigitalServiceBookApi var10000 = this.api;
      if (this.api == null) {
         Intrinsics.throwUninitializedPropertyAccessException("api");
         var10000 = null;
      }

      String var10002 = this.getUserAgent();
      Intrinsics.checkNotNullExpressionValue(var10002, "userAgent");
      var10000.serviceBooksBikeIdServiceRecordsPost(bikeId, var10002, body);
   }

   @NotNull
   protected ServiceBookEntries fetchEntriesFromCloudAndConvert(@NotNull UUID bikeId) {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      DigitalServiceBookApi var10000 = this.api;
      if (this.api == null) {
         Intrinsics.throwUninitializedPropertyAccessException("api");
         var10000 = null;
      }

      String var10002 = this.getUserAgent();
      Intrinsics.checkNotNullExpressionValue(var10002, "userAgent");
      ExtendedServiceRecordResponse response = var10000.serviceBooksBikeIdServiceRecordsGet(bikeId, var10002, "application/vnd.api.v2+json");
      ExtendedServiceRecordResponseData var5 = response.getData();
      List var6 = var5 != null ? var5.getServiceRecords() : null;
      if (var6 == null) {
         var6 = CollectionsKt.emptyList();
      }

      List serviceBookEntries;
      Integer var9;
      DeactivatedServiceBookEntries var10003;
      label33: {
         List var4 = (List)var6.stream().map(it -> ServiceBookCloudFacadeImpl.fetchEntriesFromCloudAndConvert$lambda$0(this, (ServiceRecordResponseItem)it)).collect(Collectors.toList());
         serviceBookEntries = var4 == null ? Util.immutableListOf() : var4;


         ExtendedServiceRecordResponseData var10005 = response.getData();
         if (var10005 != null) {
            DeactivatedRecords var8 = var10005.getDeactivatedRecords();
            if (var8 != null) {
               var9 = var8.getNumber();
               break label33;
            }
         }

         var9 = null;
      }

      OffsetDateTime var11;
      label28: {
         ExtendedServiceRecordResponseData var10006 = response.getData();
         if (var10006 != null) {
            DeactivatedRecords var10 = var10006.getDeactivatedRecords();
            if (var10 != null) {
               var11 = var10.getNextDeletionTimestamp();
               break label28;
            }
         }

         var11 = null;
      }

      var10003 = new DeactivatedServiceBookEntries(var9, var11);
      ServiceBookEntries var7 = new ServiceBookEntries(serviceBookEntries, var10003);
      return var7;
   }

   protected void deleteEntryByIdInCloud(@NotNull UUID bikeId, @NotNull UUID entryId) {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(entryId, "entryId");
      DigitalServiceBookApi var10000 = this.api;
      if (this.api == null) {
         Intrinsics.throwUninitializedPropertyAccessException("api");
         var10000 = null;
      }

      String var10003 = this.getUserAgent();
      Intrinsics.checkNotNullExpressionValue(var10003, "userAgent");
      var10000.serviceBooksBikeIdServiceRecordsServiceRecordIdDelete(bikeId, entryId, var10003, "");
   }

   protected void deleteAllEntriesForEBikeFromCloud(@NotNull UUID bikeId) {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      DigitalServiceBookApi var10000 = this.api;
      if (this.api == null) {
         Intrinsics.throwUninitializedPropertyAccessException("api");
         var10000 = null;
      }

      String var10002 = this.getUserAgent();
      Intrinsics.checkNotNullExpressionValue(var10002, "userAgent");
      var10000.serviceBooksBikeIdDelete(bikeId, var10002, "");
   }

   @Override
   public void setBasePath(@Nullable String basePath) {
      this.api = this.getConfig().getDigitalServiceBookApi(basePath);
   }

   @NotNull
   @Override
   protected List<? extends ApiConfiguration> getConfigurations() {
      DigitalServiceBookConfiguration[] var1 = new DigitalServiceBookConfiguration[]{this.getConfig()};
      return CollectionsKt.mutableListOf(var1);
   }

   private static final ServiceBookEntry fetchEntriesFromCloudAndConvert$lambda$0(ServiceBookCloudFacadeImpl this$0, ServiceRecordResponseItem it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      ServiceBookEntryConverter var10000 = this$0.serviceBookConverter;
      Intrinsics.checkNotNullExpressionValue(it, "it");
      return var10000.toServiceBookEntry(it);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/ServiceBookCloudFacadeImpl$Companion;",
            "",
            "()V",
            "apiAcceptV2",
            "",
            "errorMessageConnectionServer",
            "errorMessageUnknown",
            "bdp-communication-adapter"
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
