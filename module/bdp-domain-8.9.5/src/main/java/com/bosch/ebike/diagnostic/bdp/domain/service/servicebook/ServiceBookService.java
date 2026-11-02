package com.bosch.ebike.diagnostic.bdp.domain.service.servicebook;

import com.bosch.ebike.diagnostic.bdp.domain.service.bikeidchange.BikeIdChangeInformation;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ThrowingRunnable;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Forbidden;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService;
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission;
import com.bosch.ebike.diagnostic.service.bes3.bikesession.BikeSession;
import com.bosch.ebike.diagnostic.service.bes3.bikesession.BikeSession.BikeIdChanged;
import com.bosch.ebike.diagnostic.service.bes3.bikesession.BikeSession.Closed;
import com.bosch.ebike.diagnostic.service.bes3.bikesession.BikeSession.Closed.SubState.WaitingForBike;
import com.google.inject.Inject;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.TypeIntrinsics;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 L2\u00020\u0001:\u0001LB\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u001a\u0010%\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u001a0&2\u0006\u0010(\u001a\u00020!J&\u0010)\u001a\u00020*2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020!0,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0002J\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u001a0&J\u001a\u00102\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u001a0&2\u0006\u00103\u001a\u00020!J\u0010\u00104\u001a\u00020\u00142\u0006\u00105\u001a\u00020'H\u0002J\b\u00106\u001a\u0004\u0018\u00010\u0010J\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u001008J\u0006\u00109\u001a\u00020\u001aJ\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u001a0&J\b\u0010;\u001a\u00020\u001aH\u0002J\b\u0010<\u001a\u0004\u0018\u00010\u0013J\f\u0010=\u001a\b\u0012\u0004\u0012\u00020!0,J\u0016\u0010>\u001a\b\u0012\u0004\u0012\u00020!0,2\b\u0010?\u001a\u0004\u0018\u00010\u0010J\f\u0010@\u001a\b\u0012\u0004\u0012\u00020!0,J\u0012\u0010A\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u001a0&J\u0010\u0010B\u001a\u00020\u00112\b\u0010?\u001a\u0004\u0018\u00010\u0010J\u000e\u0010C\u001a\u00020\u00112\u0006\u0010?\u001a\u00020\u0010J \u0010D\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u001a0&2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020!0,J\u001a\u0010F\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u001a0&2\u0006\u0010G\u001a\u00020HJ\u000e\u0010I\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\nJ\u0014\u0010J\u001a\u00020.2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020!0,J\u001c\u0010K\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u001a0&2\u0006\u00103\u001a\u00020!H\u0002R\u001e\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u0015\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\u0014@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R \u0010$\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 0\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006M",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookService;",
         "",
         "serviceBookCloudFacade",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookCloudFacade;",
         "taskFactory",
         "Lcom/bosch/ebike/diagnostic/common/common/concurrent/TaskFactory;",
         "permissionService",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/api/PermissionsService;",
         "(Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookCloudFacade;Lcom/bosch/ebike/diagnostic/common/common/concurrent/TaskFactory;Lcom/bosch/ebike/diagnostic/feature/permissions/api/PermissionsService;)V",
         "<set-?>",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession;",
         "bikeSession",
         "getBikeSession",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession;",
         "consentGrantedMap",
         "",
         "Ljava/util/UUID;",
         "",
         "deactivatedEntriesOfCurrentBike",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/DeactivatedServiceBookEntries;",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/LoadingState;",
         "loadingState",
         "getLoadingState",
         "()Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/LoadingState;",
         "participantCallback",
         "Lkotlin/Function0;",
         "",
         "getParticipantCallback",
         "()Lkotlin/jvm/functions/Function0;",
         "setParticipantCallback",
         "(Lkotlin/jvm/functions/Function0;)V",
         "savedEntriesOfCurrentBike",
         "",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;",
         "getTaskFactory",
         "()Lcom/bosch/ebike/diagnostic/common/common/concurrent/TaskFactory;",
         "unsavedEntriesMap",
         "addOrReplaceUnsavedEntry",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "serviceBookEntry",
         "createUploadTask",
         "Lcom/bosch/ebike/diagnostic/common/common/ThrowingRunnable;",
         "entries",
         "",
         "subscribableProgress",
         "Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;",
         "percentagePerItem",
         "",
         "deleteAllEntriesOfCurrentBikeFromCloudSync",
         "deleteEntryFromCloudSync",
         "entry",
         "errorToLoadingState",
         "error",
         "evaluateIdOfLastMissingSystemWithUnsavedEntries",
         "evaluateIdsOfMissingSystemsWithUnsavedEntries",
         "Ljava/util/LinkedList;",
         "fetchEntriesForCurrentBikeFromCloudAsync",
         "fetchEntriesForCurrentBikeFromCloudSync",
         "fireChange",
         "getDeactivatedEntriesOfCurrentBike",
         "getSavedEntriesSnapshotOfCurrentBike",
         "getUnsavedEntriesSnapshot",
         "systemId",
         "getUnsavedEntriesSnapshotOfCurrentBike",
         "grantConsentForCurrentBike",
         "isConsentGranted",
         "isServiceBookNonEmptyForIdSync",
         "removeUnsavedEntries",
         "entriesToBeRemoved",
         "updateBikeIdInCloudSync",
         "information",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/bikeidchange/BikeIdChangeInformation;",
         "updateBikeSession",
         "uploadEntriesToCloud",
         "uploadEntryToCloud",
         "Companion",
         "bdp-domain"
   }
)
public final class ServiceBookService {
   @NotNull
   public static final ServiceBookService.Companion Companion = new ServiceBookService.Companion(null);
   @NotNull
   private final ServiceBookCloudFacade serviceBookCloudFacade;
   @NotNull
   private final TaskFactory taskFactory;
   @NotNull
   private final PermissionsService permissionService;
   @NotNull
   private BikeSession bikeSession;
   @NotNull
   private List<ServiceBookEntry> savedEntriesOfCurrentBike;
   @Nullable
   private DeactivatedServiceBookEntries deactivatedEntriesOfCurrentBike;
   @NotNull
   private Map<UUID, Boolean> consentGrantedMap;
   @NotNull
   private Map<UUID, List<ServiceBookEntry>> unsavedEntriesMap;
   @NotNull
   private LoadingState loadingState;
   @NotNull
   private Function0<Unit> participantCallback;
   @JvmField
   @NotNull
   public static final Logger LOGGER;

   @Inject
   public ServiceBookService(
      @NotNull ServiceBookCloudFacade serviceBookCloudFacade, @NotNull TaskFactory taskFactory, @NotNull PermissionsService permissionService
   ) {
      super();
      Intrinsics.checkNotNullParameter(serviceBookCloudFacade, "serviceBookCloudFacade");
      Intrinsics.checkNotNullParameter(taskFactory, "taskFactory");
      Intrinsics.checkNotNullParameter(permissionService, "permissionService");
      this.serviceBookCloudFacade = serviceBookCloudFacade;
      this.taskFactory = taskFactory;
      this.permissionService = permissionService;
      this.bikeSession = new Closed(WaitingForBike.INSTANCE);
      this.savedEntriesOfCurrentBike = new ArrayList<>();
      this.consentGrantedMap = new LinkedHashMap<>();
      this.unsavedEntriesMap = new LinkedHashMap<>();
      this.loadingState = LoadingState.NOT_LOADED;
      this.participantCallback = ServiceBookService.participantCallback$1.INSTANCE;
   }

   @NotNull
   public final TaskFactory getTaskFactory() {
      return this.taskFactory;
   }

   @NotNull
   public final BikeSession getBikeSession() {
      return this.bikeSession;
   }

   @NotNull
   public final LoadingState getLoadingState() {
      return this.loadingState;
   }

   @NotNull
   public final Function0<Unit> getParticipantCallback() {
      return this.participantCallback;
   }

   public final void setParticipantCallback(@NotNull Function0<Unit> $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.participantCallback = $set$$$;
   }

   private final void fireChange() {
      this.participantCallback.invoke();
   }

   public final void updateBikeSession(@NotNull BikeSession bikeSession) {
      Intrinsics.checkNotNullParameter(bikeSession, "bikeSession");
      this.bikeSession = bikeSession;
      if (bikeSession instanceof BikeIdChanged) {
         Boolean consentGranted = this.consentGrantedMap.get(((BikeIdChanged)bikeSession).getOldBikeId());
         if (consentGranted != null) {
            LOGGER.info(
               "Change Bike ID of service book consent from {} to {}", ((BikeIdChanged)bikeSession).getOldBikeId(), ((BikeIdChanged)bikeSession).getBikeId()
            );
            this.consentGrantedMap.put(((BikeIdChanged)bikeSession).getBikeId(), consentGranted);
            this.consentGrantedMap.remove(((BikeIdChanged)bikeSession).getOldBikeId());
         }

         List unconvertedUnsavedEntries = this.unsavedEntriesMap.get(((BikeIdChanged)bikeSession).getOldBikeId());
         if (unconvertedUnsavedEntries != null && !unconvertedUnsavedEntries.isEmpty()) {
            LOGGER.info(
               "Change Bike ID of unsaved service book entries from {} to {}",
               ((BikeIdChanged)bikeSession).getOldBikeId(),
               ((BikeIdChanged)bikeSession).getBikeId()
            );
            Map unsavedEntriesMapLocal = this.unsavedEntriesMap;
            UUID newBikeId = ((BikeIdChanged)bikeSession).getBikeId();
            Iterable $this$map$iv = unconvertedUnsavedEntries;
            Iterable $this$mapTo$iv$iv = $this$map$iv;
            var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

            for (Object item$iv$iv : $this$mapTo$iv$iv) {
               ServiceBookEntry it = (ServiceBookEntry)item$iv$iv;
               Collection destinationCollection = destination$iv$iv;
               destinationCollection.add(Companion.adaptBikeId(it, ((BikeIdChanged)bikeSession).getBikeId()));
            }

            List adaptedEntries = TypeIntrinsics.asMutableList((List)destination$iv$iv);
            unsavedEntriesMapLocal.put(newBikeId, adaptedEntries);
            this.unsavedEntriesMap.remove(((BikeIdChanged)bikeSession).getOldBikeId());
         }
      }

      this.fetchEntriesForCurrentBikeFromCloudAsync();
      this.fireChange();
   }

   @Nullable
   public final UUID evaluateIdOfLastMissingSystemWithUnsavedEntries() {
      LinkedList ids = this.evaluateIdsOfMissingSystemsWithUnsavedEntries();

      UUID lastSystemId;
      try {
         lastSystemId = (UUID)ids.getLast();
      } catch (NoSuchElementException e) {
         lastSystemId = (UUID)null;
      }

      return lastSystemId;
   }

   @NotNull
   public final LinkedList<UUID> evaluateIdsOfMissingSystemsWithUnsavedEntries() {
      Object missingSystemIds = this.unsavedEntriesMap
         .entrySet()
         .stream()
         .filter(x$0 -> ServiceBookService.evaluateIdsOfMissingSystemsWithUnsavedEntries$lambda$1(this, (Entry)x$0))
         .map(ServiceBookService::evaluateIdsOfMissingSystemsWithUnsavedEntries$lambda$2)
         .collect(Collectors.toCollection(LinkedList::new));
      Intrinsics.checkNotNullExpressionValue(missingSystemIds, "unsavedEntriesMap.entrie\u2026Collection(::LinkedList))");
      return (LinkedList<UUID>)missingSystemIds;
   }

   public final boolean isConsentGranted(@Nullable UUID systemId) {
      boolean consentGranted;
      if (systemId != null) {
         Boolean consentGrantedValue = this.consentGrantedMap.get(systemId);
         consentGranted = consentGrantedValue != null ? consentGrantedValue : false;
      } else {
         consentGranted = false;
      }

      return consentGranted;
   }

   @NotNull
   public final Either<ErrorResult, Unit> grantConsentForCurrentBike() {
      UUID currSystemId = this.bikeSession.getBikeId();
      if (currSystemId == null) {
         LOGGER.error("GRANT CONSENT failed: system id was null");
         Either systemIdNullLeftResult = Either.left(new ServiceBookAddress.Errors.SystemIdWasNull("System ID was null"));
         Intrinsics.checkNotNullExpressionValue(systemIdNullLeftResult, "left(ServiceBookAddress.\u2026ll(\"System ID was null\"))");
         return systemIdNullLeftResult;
      } else {
         this.consentGrantedMap.put(currSystemId, true);
         LOGGER.info("CONSENT GRANTED: for system {}", this.bikeSession.getBikeId());
         this.fireChange();
         this.fetchEntriesForCurrentBikeFromCloudAsync();
         Either rightResult = Either.right(Unit.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(rightResult, "right(Unit)");
         return rightResult;
      }
   }

   @NotNull
   public final Either<ErrorResult, Unit> addOrReplaceUnsavedEntry(@NotNull ServiceBookEntry serviceBookEntry) {
      Intrinsics.checkNotNullParameter(serviceBookEntry, "serviceBookEntry");
      if (this.permissionService.hasPermissionNow(Permission.SERVICE_DIGITAL_SERVICE_BOOK_VIEW)
         && this.permissionService.hasPermissionNow(Permission.SERVICE_DIGITAL_SERVICE_BOOK_WRITE)) {
         Either entrySystemIdResult = Companion.extractSystemId(serviceBookEntry);
         if (entrySystemIdResult.isLeft()) {
            LOGGER.error("ADD/REPLACE failed: unsaved entry {}", Companion.entryToString(serviceBookEntry));
            Either entrySystemIdLeftResult = Either.left(entrySystemIdResult.getLeft());
            Intrinsics.checkNotNullExpressionValue(entrySystemIdLeftResult, "left(entrySystemIdResult.left)");
            return entrySystemIdLeftResult;
         }

         Object rawValue = entrySystemIdResult.getRight();
         Intrinsics.checkNotNullExpressionValue(rawValue, "entrySystemIdResult.right");
         UUID entrySystemId = (UUID)rawValue;
         Map $this$getOrPut$iv = this.unsavedEntriesMap;
         Object value$iv = $this$getOrPut$iv.get(entrySystemId);
         if (value$iv == null) {
            Object answer$iv = new ArrayList();
            $this$getOrPut$iv.put(entrySystemId, answer$iv);
            rawValue = answer$iv;
         } else {
            rawValue = value$iv;
         }

         List unsavedEntries = (List)rawValue;
         String addOrReplace = CollectionsKt.removeAll(unsavedEntries, new ServiceBookService.addOrReplaceUnsavedEntry$addOrReplace$1(serviceBookEntry))
            ? "REPLACED"
            : "ADDED";
         unsavedEntries.add(serviceBookEntry);
         Logger logger = LOGGER;
         Object[] logArguments = new Object[]{addOrReplace, Companion.entryToString(serviceBookEntry), entrySystemId};
         logger.info("{}: unsaved entry {} for system {}", logArguments);
         this.fireChange();
         Either rightResult = Either.right(Unit.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(rightResult, "right(Unit)");
         return rightResult;
      } else {
         Either forbiddenResult = Either.left(new Forbidden("No permission to add/replace service book entries"));
         Intrinsics.checkNotNullExpressionValue(forbiddenResult, "left(ErrorResult.Forbidd\u2026e service book entries\"))");
         return forbiddenResult;
      }
   }

   @NotNull
   public final Either<ErrorResult, Unit> removeUnsavedEntries(@NotNull List<ServiceBookEntry> entriesToBeRemoved) {
      Intrinsics.checkNotNullParameter(entriesToBeRemoved, "entriesToBeRemoved");
      List removedEntries = new ArrayList();
      Runnable fireChangeIfNeeded = () -> ServiceBookService.removeUnsavedEntries$lambda$4(removedEntries, this);

      for (ServiceBookEntry entryToBeRemoved : entriesToBeRemoved) {
         Either entrySystemIdResult = Companion.extractSystemId(entryToBeRemoved);
         if (entrySystemIdResult.isLeft()) {
            LOGGER.error("REMOVE failed: unsaved entry {}", Companion.entryToString(entryToBeRemoved));
            fireChangeIfNeeded.run();
            Either entrySystemIdLeftResult = Either.left(entrySystemIdResult.getLeft());
            Intrinsics.checkNotNullExpressionValue(entrySystemIdLeftResult, "left(entrySystemIdResult.left)");
            return entrySystemIdLeftResult;
         }

         Object entrySystemIdRight = entrySystemIdResult.getRight();
         Intrinsics.checkNotNullExpressionValue(entrySystemIdRight, "entrySystemIdResult.right");
         UUID entrySystemId = (UUID)entrySystemIdRight;
         List unsavedEntries = this.unsavedEntriesMap.get(entrySystemId);
         if (unsavedEntries == null || !unsavedEntries.remove(entryToBeRemoved)) {
            LOGGER.error("REMOVE failed: unsaved entry {} for system {}: was not present", Companion.entryToString(entryToBeRemoved), entrySystemId);
            fireChangeIfNeeded.run();
            Either entryNotPresentLeftResult = Either.left(new ServiceBookAddress.Errors.EntryWasNotPresent(entryToBeRemoved));
            Intrinsics.checkNotNullExpressionValue(entryNotPresentLeftResult, "left(ServiceBookAddress.\u2026resent(entryToBeRemoved))");
            return entryNotPresentLeftResult;
         }

         removedEntries.add(entryToBeRemoved);
         LOGGER.info("REMOVED: unsaved entry {} for system {}", Companion.entryToString(entryToBeRemoved), entrySystemId);
         if (unsavedEntries.isEmpty()) {
            LOGGER.info("REMOVED: unsaved service book entries memory removed for system {}", entrySystemId);
            this.unsavedEntriesMap.remove(entrySystemId);
         }
      }

      fireChangeIfNeeded.run();
      Either rightResult = Either.right(Unit.INSTANCE);
      Intrinsics.checkNotNullExpressionValue(rightResult, "right(Unit)");
      return rightResult;
   }

   @NotNull
   public final List<ServiceBookEntry> getUnsavedEntriesSnapshot(@Nullable UUID systemId) {
      List entries;
      if (systemId != null) {
         entries = this.unsavedEntriesMap.get(systemId);
         if (entries != null) {
            entries = Util.toImmutableList(entries);
            if (entries != null) {
               return entries;
            }
         }

         entries = CollectionsKt.emptyList();
      } else {
         entries = CollectionsKt.emptyList();
      }

      return entries;
   }

   @NotNull
   public final List<ServiceBookEntry> getUnsavedEntriesSnapshotOfCurrentBike() {
      List entries = this.unsavedEntriesMap.get(this.bikeSession.getBikeId());
      if (entries != null) {
         entries = Util.toImmutableList(entries);
         if (entries != null) {
            return entries;
         }
      }

      return CollectionsKt.emptyList();
   }

   @NotNull
   public final List<ServiceBookEntry> getSavedEntriesSnapshotOfCurrentBike() {
      return Util.toImmutableList(this.savedEntriesOfCurrentBike);
   }

   @Nullable
   public final DeactivatedServiceBookEntries getDeactivatedEntriesOfCurrentBike() {
      return this.deactivatedEntriesOfCurrentBike;
   }

   @NotNull
   public final SubscribableProgress uploadEntriesToCloud(@NotNull List<ServiceBookEntry> entries) {
      Intrinsics.checkNotNullParameter(entries, "entries");
      SubscribableProgress subscribableProgress = new SubscribableProgress();
      double percentagePerItem = entries.isEmpty() ? 0.0 : 1.0 / entries.size();
      ThrowingRunnable uploadTask = this.createUploadTask(entries, subscribableProgress, percentagePerItem);
      this.taskFactory.create().background(uploadTask).onDone(() -> ServiceBookService.uploadEntriesToCloud$lambda$5(subscribableProgress, entries, this)).execute();
      return subscribableProgress;
   }

   private final Either<ErrorResult, Unit> uploadEntryToCloud(ServiceBookEntry entry) {
      Either entrySystemIdResult = Companion.extractSystemId(entry);
      if (entrySystemIdResult.isLeft()) {
         LOGGER.error("UPLOAD failed: unsaved entry {} to cloud", Companion.entryToString(entry));
         Either entrySystemIdLeftResult = Either.left(entrySystemIdResult.getLeft());
         Intrinsics.checkNotNullExpressionValue(entrySystemIdLeftResult, "left(entrySystemIdResult.left)");
         return entrySystemIdLeftResult;
      } else {
         Object entrySystemIdRight = entrySystemIdResult.getRight();
         Intrinsics.checkNotNullExpressionValue(entrySystemIdRight, "entrySystemIdResult.right");
         UUID entrySystemId = (UUID)entrySystemIdRight;
         return this.serviceBookCloudFacade.createEntryInCloud(entrySystemId, entry);
      }
   }

   private final ThrowingRunnable createUploadTask(List<ServiceBookEntry> entries, SubscribableProgress subscribableProgress, double percentagePerItem) {
      return () -> ServiceBookService.createUploadTask$lambda$6(entries, this, subscribableProgress, percentagePerItem);
   }

   @NotNull
   public final Either<ErrorResult, Unit> fetchEntriesForCurrentBikeFromCloudSync() {
      UUID currSystemId = this.bikeSession.getBikeId();
      if (currSystemId != null) {
         this.loadingState = LoadingState.LOADING;
         this.fireChange();
         Either result = this.serviceBookCloudFacade.fetchEntriesFromCloud(currSystemId);
         if (result.isLeft()) {
            ServiceBookService.Companion companion = Companion;
            Object errorResult = result.getLeft();
            Intrinsics.checkNotNullExpressionValue(errorResult, "result.left");
            companion.logExceptionIfCritical((ErrorResult)errorResult);
            Object loadingError = result.getLeft();
            Intrinsics.checkNotNullExpressionValue(loadingError, "result.left");
            this.loadingState = this.errorToLoadingState((ErrorResult)loadingError);
            LOGGER.error("FETCH failed: saved entries for system {} from cloud: {}", currSystemId, result.getLeft());
            this.fireChange();
            Either fetchFailedLeftResult = Either.left(result.getLeft());
            Intrinsics.checkNotNullExpressionValue(fetchFailedLeftResult, "left(result.left)");
            return fetchFailedLeftResult;
         }

         this.savedEntriesOfCurrentBike = CollectionsKt.toMutableList(((ServiceBookEntries)result.getRight()).getSavedRecords());
         this.deactivatedEntriesOfCurrentBike = ((ServiceBookEntries)result.getRight()).getDeactivatedServiceBookEntries();
         this.loadingState = LoadingState.SUCCESS;
         LOGGER.info("FETCHED: {} saved entries for system {} from cloud", this.savedEntriesOfCurrentBike.size(), currSystemId);
         this.fireChange();
      } else if (!this.savedEntriesOfCurrentBike.isEmpty()) {
         this.savedEntriesOfCurrentBike.clear();
         this.deactivatedEntriesOfCurrentBike = null;
         this.loadingState = LoadingState.NOT_LOADED;
         this.fireChange();
      }

      Either rightResult = Either.right(Unit.INSTANCE);
      Intrinsics.checkNotNullExpressionValue(rightResult, "right(Unit)");
      return rightResult;
   }

   private final LoadingState errorToLoadingState(ErrorResult error) {
      return error instanceof ServiceBookAddress.Errors.ParsingError ? LoadingState.FAILURE_OUTDATED_BDP : LoadingState.FAILURE_GENERAL;
   }

   public final void fetchEntriesForCurrentBikeFromCloudAsync() {
      ThrowingRunnable fetchEntriesTask = () -> ServiceBookService.fetchEntriesForCurrentBikeFromCloudAsync$lambda$7(this);
      this.taskFactory.create().background(fetchEntriesTask).onDone(ServiceBookService::fetchEntriesForCurrentBikeFromCloudAsync$lambda$8).execute();
   }

   public final boolean isServiceBookNonEmptyForIdSync(@NotNull UUID systemId) {
      Intrinsics.checkNotNullParameter(systemId, "systemId");
      Either entriesResult = this.serviceBookCloudFacade.fetchEntriesFromCloud(systemId);
      boolean isNonEmpty;
      if (entriesResult.isLeft()) {
         LOGGER.error("Could not load entries for id {}", systemId);
         isNonEmpty = false;
      } else {
         isNonEmpty = !((ServiceBookEntries)entriesResult.getRight()).getSavedRecords().isEmpty();
      }

      return isNonEmpty;
   }

   @NotNull
   public final Either<ErrorResult, Unit> deleteEntryFromCloudSync(@NotNull ServiceBookEntry entry) {
      Intrinsics.checkNotNullParameter(entry, "entry");
      boolean mayDelete = this.permissionService.hasPermissionNow(Permission.SERVICE_DIGITAL_SERVICE_BOOK_DELETE);
      if (!mayDelete) {
         LOGGER.error("DELETE failed: No permission to delete entries from cloud.");
         Either forbiddenResult = Either.left(new Forbidden("No permission to delete service book entries"));
         Intrinsics.checkNotNullExpressionValue(forbiddenResult, "left(ErrorResult.Forbidd\u2026e service book entries\"))");
         return forbiddenResult;
      }

      if (entry.getEntryId() != null) {
         UUID entryId = entry.getEntryId();
         Either entrySystemIdResult = Companion.extractSystemId(entry);
         if (entrySystemIdResult.isLeft()) {
            LOGGER.error("DELETE failed: saved entry {} from cloud: invalid system id", Companion.entryToString(entry));
            Either entrySystemIdLeftResult = Either.left(entrySystemIdResult.getLeft());
            Intrinsics.checkNotNullExpressionValue(entrySystemIdLeftResult, "left(entrySystemIdResult.left)");
            return entrySystemIdLeftResult;
         } else {
            UUID entrySystemId = (UUID)entrySystemIdResult.getRight();
            ServiceBookCloudFacade serviceBookCloudFacadeLocal = this.serviceBookCloudFacade;
            Intrinsics.checkNotNullExpressionValue(entrySystemId, "entrySystemId");
            Either result = serviceBookCloudFacadeLocal.deleteEntryFromCloud(entrySystemId, entryId);
            if (result.isLeft()) {
               ServiceBookService.Companion companion = Companion;
               Object errorResult = result.getLeft();
               Intrinsics.checkNotNullExpressionValue(errorResult, "result.left");
               companion.logExceptionIfCritical((ErrorResult)errorResult);
               LOGGER.error("DELETE failed: saved entry {} for system {} from cloud", Companion.entryToString(entry), entrySystemId);
               Either deleteFailedLeftResult = Either.left(result.getLeft());
               Intrinsics.checkNotNullExpressionValue(deleteFailedLeftResult, "left(result.left)");
               return deleteFailedLeftResult;
            } else {
               LOGGER.info("DELETED: saved entry {} for system {} from cloud", Companion.entryToString(entry), entrySystemId);
               this.fetchEntriesForCurrentBikeFromCloudAsync();
               this.fireChange();
               Either rightResult = Either.right(Unit.INSTANCE);
               Intrinsics.checkNotNullExpressionValue(rightResult, "right(Unit)");
               return rightResult;
            }
         }
      } else {
         LOGGER.error("DELETE failed: saved entry from cloud: entry id was null");
         Either entryIdNullLeftResult = Either.left(new ServiceBookAddress.Errors.EntryIdWasNull(entry));
         Intrinsics.checkNotNullExpressionValue(entryIdNullLeftResult, "left(ServiceBookAddress.\u2026rs.EntryIdWasNull(entry))");
         return entryIdNullLeftResult;
      }
   }

   @NotNull
   public final Either<ErrorResult, Unit> deleteAllEntriesOfCurrentBikeFromCloudSync() {
      boolean mayDelete = this.permissionService.hasPermissionNow(Permission.SERVICE_DIGITAL_SERVICE_BOOK_DELETE);
      if (!mayDelete) {
         LOGGER.error("DELETE failed: all saved entries from cloud: No permission to delete entries from cloud.");
         Either forbiddenResult = Either.left(new Forbidden("No permission to delete service book entries"));
         Intrinsics.checkNotNullExpressionValue(forbiddenResult, "left(ErrorResult.Forbidd\u2026e service book entries\"))");
         return forbiddenResult;
      }

      UUID currSystemId = this.bikeSession.getBikeId();
      if (currSystemId == null) {
         LOGGER.error("DELETE failed: all saved entries from cloud: system ID was null");
         Either systemIdNullLeftResult = Either.left(new ServiceBookAddress.Errors.SystemIdWasNull("System ID was null"));
         Intrinsics.checkNotNullExpressionValue(systemIdNullLeftResult, "left(ServiceBookAddress.\u2026ll(\"System ID was null\"))");
         return systemIdNullLeftResult;
      }

      UUID validSystemId = currSystemId;
      Either result = this.serviceBookCloudFacade.deleteAllEntriesFromCloud(validSystemId);
      if (result.isLeft()) {
         ServiceBookService.Companion companion = Companion;
         Object errorResult = result.getLeft();
         Intrinsics.checkNotNullExpressionValue(errorResult, "result.left");
         companion.logExceptionIfCritical((ErrorResult)errorResult);
         LOGGER.error("DELETE failed: saved entries for system {} from cloud", validSystemId);
         Either deleteFailedLeftResult = Either.left(result.getLeft());
         Intrinsics.checkNotNullExpressionValue(deleteFailedLeftResult, "left(result.left)");
         return deleteFailedLeftResult;
      }

      LOGGER.info("DELETED: saved entries for system {} from cloud", validSystemId);
      if (Intrinsics.areEqual(validSystemId, this.bikeSession.getBikeId())) {
         this.fetchEntriesForCurrentBikeFromCloudAsync();
         this.fireChange();
      }

      Either rightResult = Either.right(Unit.INSTANCE);
      Intrinsics.checkNotNullExpressionValue(rightResult, "right(Unit)");
      return rightResult;
   }

   @NotNull
   public final Either<ErrorResult, Unit> updateBikeIdInCloudSync(@NotNull BikeIdChangeInformation information) {
      Intrinsics.checkNotNullParameter(information, "information");
      return this.serviceBookCloudFacade.updateBikeIdInCloud(information);
   }

   private static final boolean evaluateIdsOfMissingSystemsWithUnsavedEntries$lambda$1(ServiceBookService this$0, Entry entry) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      return (!Intrinsics.areEqual(entry.getKey(), this$0.bikeSession.getBikeId()) || !this$0.bikeSession.isRelevantBikeConnected())
         && !((Collection)entry.getValue()).isEmpty();
   }

   private static final UUID evaluateIdsOfMissingSystemsWithUnsavedEntries$lambda$2(Entry entry) {
      return (UUID)entry.getKey();
   }

   private static final void removeUnsavedEntries$lambda$4(List $removedEntries, ServiceBookService this$0) {
      Intrinsics.checkNotNullParameter($removedEntries, "$removedEntries");
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      if (!$removedEntries.isEmpty()) {
         this$0.fireChange();
      }
   }

   private static final void uploadEntriesToCloud$lambda$5(SubscribableProgress $subscribableProgress, List $entries, ServiceBookService this$0) {
      Intrinsics.checkNotNullParameter($subscribableProgress, "$subscribableProgress");
      Intrinsics.checkNotNullParameter($entries, "$entries");
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      if (!$subscribableProgress.isAborted()) {
         $subscribableProgress.setCompleted(true);
         LOGGER.info("UPLOADED: all unsaved entries ({}) to cloud", $entries.size());
      }

      this$0.fetchEntriesForCurrentBikeFromCloudAsync();
      this$0.fireChange();
   }

   private static final void createUploadTask$lambda$6(
      List<ServiceBookEntry> $entries, ServiceBookService this$0, SubscribableProgress $subscribableProgress, double $percentagePerItem
   ) {
      Intrinsics.checkNotNullParameter($entries, "$entries");
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($subscribableProgress, "$subscribableProgress");
      List uploadedEntries = new ArrayList();

      for (ServiceBookEntry entry : $entries) {
         Either result = this$0.uploadEntryToCloud(entry);
         if (result.isLeft()) {
            ServiceBookService.Companion companion = Companion;
            Object errorResult = result.getLeft();
            Intrinsics.checkNotNullExpressionValue(errorResult, "result.left");
            companion.logExceptionIfCritical((ErrorResult)errorResult);
            $subscribableProgress.setAbortedReason((ErrorResult)result.getLeft());
            $subscribableProgress.abort();
            break;
         }

         LOGGER.info("UPLOADED: unsaved entry {} for system {} into cloud", Companion.entryToString(entry), Companion.extractSystemId(entry).getRight());
         $subscribableProgress.setProgress($subscribableProgress.getProgress() + $percentagePerItem);
         uploadedEntries.add(entry);
      }

      this$0.removeUnsavedEntries(uploadedEntries);
   }

   private static final void fetchEntriesForCurrentBikeFromCloudAsync$lambda$7(ServiceBookService this$0) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.fetchEntriesForCurrentBikeFromCloudSync();
   }

   private static final void fetchEntriesForCurrentBikeFromCloudAsync$lambda$8() {
      LOGGER.info("FETCHED async: saved entries from cloud");
   }

   static {
      Logger logger = LoggerFactory.getLogger(ServiceBookService.class);
      Intrinsics.checkNotNullExpressionValue(logger, "getLogger(ServiceBookService::class.java)");
      LOGGER = logger;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006J\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t0\r2\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000eR\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookService$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "adaptBikeId",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;",
            "entry",
            "newBikeId",
            "Ljava/util/UUID;",
            "entryToString",
            "",
            "extractSystemId",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "logExceptionIfCritical",
            "",
            "errorResult",
            "bdp-domain"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Either<ErrorResult, UUID> extractSystemId(@NotNull ServiceBookEntry entry) {
         Intrinsics.checkNotNullParameter(entry, "entry");

         Either result;
         try {
            Either rightResult = Either.right(UUID.fromString(entry.getEbikeInformation().getSystemId()));
            Intrinsics.checkNotNullExpressionValue(rightResult, "{\n        Either.right(U\u2026mation.systemId))\n      }");
            result = rightResult;
         } catch (IllegalArgumentException e) {
            ServiceBookService.LOGGER
               .error("Invalid system id UUID string in entry {}: (\"{}\")", this.entryToString(entry), entry.getEbikeInformation().getSystemId());
            Either leftResult = Either.left(new ServiceBookAddress.Errors.InvalidEntrySystemId(entry));
            Intrinsics.checkNotNullExpressionValue(leftResult, "{\n        LOGGER.error(\"\u2026ySystemId(entry))\n      }");
            result = leftResult;
         }

         return result;
      }

      public final void logExceptionIfCritical(@NotNull ErrorResult errorResult) {
         Intrinsics.checkNotNullParameter(errorResult, "errorResult");
         if (errorResult instanceof ServiceBookAddress.Errors.UnspecificConnectionError) {
            ServiceBookService.LOGGER.error("Unknown error: {}", errorResult);
         }
      }

      @NotNull
      public final String entryToString(@NotNull ServiceBookEntry entry) {
         Intrinsics.checkNotNullParameter(entry, "entry");
         return "(" + entry.getEntryType() + ": " + entry.getEntryId() + ")";
      }

      @NotNull
      public final ServiceBookEntry adaptBikeId(@NotNull ServiceBookEntry entry, @NotNull UUID newBikeId) {
         Intrinsics.checkNotNullParameter(entry, "entry");
         Intrinsics.checkNotNullParameter(newBikeId, "newBikeId");
         EntryType entryType = entry.getEntryType();
         ZonedDateTime entryDate = entry.getDate();
         Long odometer = entry.getOdometer();
         DealerInformation dealerInformation = entry.getDealerInformation();
         String oemBikeId = entry.getEbikeInformation().getOemBikeId();
         String brandName = entry.getEbikeInformation().getBrandName();
         String systemId = newBikeId.toString();
         Intrinsics.checkNotNullExpressionValue(systemId, "newBikeId.toString()");
         return new ServiceBookEntry(
            entryType,
            entryDate,
            odometer,
            dealerInformation,
            new EBikeInformation(oemBikeId, brandName, systemId),
            entry.getToolVersion(),
            entry.getEntryDetails(),
            entry.getEntryId()
         );
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {
            "<anonymous>",
            "",
            "it",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;",
            "invoke",
            "(Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;)Ljava/lang/Boolean;"
      }
   )
   static final class addOrReplaceUnsavedEntry$addOrReplace$1 extends Lambda<Boolean> implements Function1<ServiceBookEntry, Boolean> {
      final ServiceBookEntry $serviceBookEntry;

      addOrReplaceUnsavedEntry$addOrReplace$1(ServiceBookEntry $serviceBookEntry) {
         super(1);
         this.$serviceBookEntry = $serviceBookEntry;
      }

      @NotNull
      public final Boolean invoke(@NotNull ServiceBookEntry it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return it.getEntryType() == this.$serviceBookEntry.getEntryType();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002",
      d2 = {"<anonymous>", "", "invoke"}
   )
   static final class participantCallback$1 extends Lambda implements Function0 {
      public static final ServiceBookService.participantCallback$1 INSTANCE = new ServiceBookService.participantCallback$1();

      participantCallback$1() {
         super(0);
      }

      // Kotlin: 'void invoke()' + Brücke 'Object invoke()'; Java erlaubt nur eine -> Brücke mit Rumpf von invoke()V
      public final Object invoke() {
         return Unit.INSTANCE;
      }
   }
}
