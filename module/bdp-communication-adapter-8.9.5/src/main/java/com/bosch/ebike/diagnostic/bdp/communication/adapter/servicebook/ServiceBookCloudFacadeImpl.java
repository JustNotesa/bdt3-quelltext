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
         Either rightEntries = Either.right(entriesx);
         Intrinsics.checkNotNullExpressionValue(rightEntries, "right(entries)");
         return rightEntries;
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
      Either leftError = Either.left(errorResult);
      Intrinsics.checkNotNullExpressionValue(leftError, "left(errorResult)");
      return leftError;
   }

   @NotNull
   @Override
   public Either<ErrorResult, Unit> createEntryInCloud(@NotNull UUID bikeId, @NotNull ServiceBookEntry entry) {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(entry, "entry");

      Errors error;
      try {
         if (false) throw (IOException)null; // Kotlin: ungeprüfte Ausnahme, kein Bytecode
         this.postEntryInCloud(entry, bikeId);
         Either rightUnit = Either.right(Unit.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(rightUnit, "right(Unit)");
         return rightUnit;
      } catch (ClientException e) {
         error = new HttpError("Client error creating service book entry: " + e.getMessage(), e.getStatusCode());
      } catch (ServerException e) {
         error = new HttpError("Server error creating service book entry: " + e.getMessage(), e.getStatusCode());
      } catch (IOException e) {
         error = new ConnectionError("Could not establish connection to server: " + e.getMessage());
      } catch (Throwable e) {
         error = new UnspecificConnectionError("Unknown error while trying to connect to server: " + e.getMessage());
      }

      Errors errorResult = error;
      Either leftError = Either.left(errorResult);
      Intrinsics.checkNotNullExpressionValue(leftError, "left(errorResult)");
      return leftError;
   }

   @NotNull
   @Override
   public Either<ErrorResult, Unit> deleteEntryFromCloud(@NotNull UUID bikeId, @NotNull UUID entryId) {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(entryId, "entryId");

      Errors error;
      try {
         if (false) throw (IOException)null; // Kotlin: ungeprüfte Ausnahme, kein Bytecode
         this.deleteEntryByIdInCloud(bikeId, entryId);
         Either rightUnit = Either.right(Unit.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(rightUnit, "right(Unit)");
         return rightUnit;
      } catch (ClientException e) {
         error = new HttpError("Client error deleting service book entry: " + e.getMessage(), e.getStatusCode());
      } catch (ServerException e) {
         error = new HttpError("Server error deleting service book entry: " + e.getMessage(), e.getStatusCode());
      } catch (IOException e) {
         error = new ConnectionError("Could not establish connection to server: " + e.getMessage());
      } catch (Throwable e) {
         error = new UnspecificConnectionError("Unknown error while trying to connect to server: " + e.getMessage());
      }

      Errors errorResult = error;
      Either leftError = Either.left(errorResult);
      Intrinsics.checkNotNullExpressionValue(leftError, "left(errorResult)");
      return leftError;
   }

   @NotNull
   @Override
   public Either<ErrorResult, Unit> deleteAllEntriesFromCloud(@NotNull UUID bikeId) {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");

      Errors error;
      try {
         if (false) throw (IOException)null; // Kotlin: ungeprüfte Ausnahme, kein Bytecode
         this.deleteAllEntriesForEBikeFromCloud(bikeId);
         Either rightUnit = Either.right(Unit.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(rightUnit, "right(Unit)");
         return rightUnit;
      } catch (ClientException e) {
         error = new HttpError("Client error deleting all service book entries: " + e.getMessage(), e.getStatusCode());
      } catch (ServerException e) {
         error = new HttpError("Server error deleting all service book entries: " + e.getMessage(), e.getStatusCode());
      } catch (IOException e) {
         error = new ConnectionError("Could not establish connection to server: " + e.getMessage());
      } catch (Throwable e) {
         error = new UnspecificConnectionError("Unknown error while trying to connect to server: " + e.getMessage());
      }

      Errors errorResult = error;
      Either leftError = Either.left(errorResult);
      Intrinsics.checkNotNullExpressionValue(leftError, "left(errorResult)");
      return leftError;
   }

   @NotNull
   @Override
   public Either<ErrorResult, Unit> updateBikeIdInCloud(@NotNull BikeIdChangeInformation bikeIdChangeInformation) {
      Intrinsics.checkNotNullParameter(bikeIdChangeInformation, "bikeIdChangeInformation");
      UpdateBikeIdRequestBody body = this.bikeIdChangeConverter.convertBikeIdChangeInfo(bikeIdChangeInformation);

      ErrorResult error;
      try {
         DigitalServiceBookApi apiInstance = this.api;
         if (this.api == null) {
            Intrinsics.throwUninitializedPropertyAccessException("api");
            apiInstance = null;
         }

         String userAgent = this.getUserAgent();
         Intrinsics.checkNotNullExpressionValue(userAgent, "userAgent");
         apiInstance.serviceBooksUpdateBikeIdPost(userAgent, body);
         Either rightUnit = Either.right(Unit.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(rightUnit, "right(Unit)");
         return rightUnit;
      } catch (UnsupportedOperationException e) {
         error = new ErrorMessage("Unsupported operation.");
      } catch (ServerException e) {
         error = new HttpError("Server error on update Id request: " + e.getMessage(), e.getStatusCode());
      } catch (ClientException e) {
         error = new HttpError("Client error on update Id request: " + e.getMessage(), e.getStatusCode());
      } catch (Throwable e) {
         error = new UnspecificConnectionError("Unknown error while trying to connect to server: " + e.getMessage());
      }

      ErrorResult errorResult = error;
      Either leftError = Either.left(errorResult);
      Intrinsics.checkNotNullExpressionValue(leftError, "left(errorResult)");
      return leftError;
   }

   protected void postEntryInCloud(@NotNull ServiceBookEntry entry, @NotNull UUID bikeId) {
      Intrinsics.checkNotNullParameter(entry, "entry");
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      ServiceRecordCreateBody body = this.serviceBookConverter.toCreateEntryBody(entry);
      DigitalServiceBookApi apiInstance = this.api;
      if (this.api == null) {
         Intrinsics.throwUninitializedPropertyAccessException("api");
         apiInstance = null;
      }

      String userAgent = this.getUserAgent();
      Intrinsics.checkNotNullExpressionValue(userAgent, "userAgent");
      apiInstance.serviceBooksBikeIdServiceRecordsPost(bikeId, userAgent, body);
   }

   @NotNull
   protected ServiceBookEntries fetchEntriesFromCloudAndConvert(@NotNull UUID bikeId) {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      DigitalServiceBookApi apiInstance = this.api;
      if (this.api == null) {
         Intrinsics.throwUninitializedPropertyAccessException("api");
         apiInstance = null;
      }

      String userAgent = this.getUserAgent();
      Intrinsics.checkNotNullExpressionValue(userAgent, "userAgent");
      ExtendedServiceRecordResponse response = apiInstance.serviceBooksBikeIdServiceRecordsGet(bikeId, userAgent, "application/vnd.api.v2+json");
      ExtendedServiceRecordResponseData responseData = response.getData();
      List serviceRecords = responseData != null ? responseData.getServiceRecords() : null;
      if (serviceRecords == null) {
         serviceRecords = CollectionsKt.emptyList();
      }

      List serviceBookEntries;
      Integer deactivatedCount;
      DeactivatedServiceBookEntries deactivatedEntries;
      label33: {
         List convertedEntries = (List)serviceRecords.stream().map(it -> ServiceBookCloudFacadeImpl.fetchEntriesFromCloudAndConvert$lambda$0(this, (ServiceRecordResponseItem)it)).collect(Collectors.toList());
         serviceBookEntries = convertedEntries == null ? Util.immutableListOf() : convertedEntries;


         ExtendedServiceRecordResponseData deactivatedCountData = response.getData();
         if (deactivatedCountData != null) {
            DeactivatedRecords deactivatedCountRecords = deactivatedCountData.getDeactivatedRecords();
            if (deactivatedCountRecords != null) {
               deactivatedCount = deactivatedCountRecords.getNumber();
               break label33;
            }
         }

         deactivatedCount = null;
      }

      OffsetDateTime nextDeletionTimestamp;
      label28: {
         ExtendedServiceRecordResponseData deactivatedTimestampData = response.getData();
         if (deactivatedTimestampData != null) {
            DeactivatedRecords deactivatedTimestampRecords = deactivatedTimestampData.getDeactivatedRecords();
            if (deactivatedTimestampRecords != null) {
               nextDeletionTimestamp = deactivatedTimestampRecords.getNextDeletionTimestamp();
               break label28;
            }
         }

         nextDeletionTimestamp = null;
      }

      deactivatedEntries = new DeactivatedServiceBookEntries(deactivatedCount, nextDeletionTimestamp);
      ServiceBookEntries entries = new ServiceBookEntries(serviceBookEntries, deactivatedEntries);
      return entries;
   }

   protected void deleteEntryByIdInCloud(@NotNull UUID bikeId, @NotNull UUID entryId) {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      Intrinsics.checkNotNullParameter(entryId, "entryId");
      DigitalServiceBookApi apiInstance = this.api;
      if (this.api == null) {
         Intrinsics.throwUninitializedPropertyAccessException("api");
         apiInstance = null;
      }

      String userAgent = this.getUserAgent();
      Intrinsics.checkNotNullExpressionValue(userAgent, "userAgent");
      apiInstance.serviceBooksBikeIdServiceRecordsServiceRecordIdDelete(bikeId, entryId, userAgent, "");
   }

   protected void deleteAllEntriesForEBikeFromCloud(@NotNull UUID bikeId) {
      Intrinsics.checkNotNullParameter(bikeId, "bikeId");
      DigitalServiceBookApi apiInstance = this.api;
      if (this.api == null) {
         Intrinsics.throwUninitializedPropertyAccessException("api");
         apiInstance = null;
      }

      String userAgent = this.getUserAgent();
      Intrinsics.checkNotNullExpressionValue(userAgent, "userAgent");
      apiInstance.serviceBooksBikeIdDelete(bikeId, userAgent, "");
   }

   @Override
   public void setBasePath(@Nullable String basePath) {
      this.api = this.getConfig().getDigitalServiceBookApi(basePath);
   }

   @NotNull
   @Override
   protected List<? extends ApiConfiguration> getConfigurations() {
      DigitalServiceBookConfiguration[] configurations = new DigitalServiceBookConfiguration[]{this.getConfig()};
      return CollectionsKt.mutableListOf(configurations);
   }

   private static final ServiceBookEntry fetchEntriesFromCloudAndConvert$lambda$0(ServiceBookCloudFacadeImpl this$0, ServiceRecordResponseItem it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      ServiceBookEntryConverter converter = this$0.serviceBookConverter;
      Intrinsics.checkNotNullExpressionValue(it, "it");
      return converter.toServiceBookEntry(it);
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
