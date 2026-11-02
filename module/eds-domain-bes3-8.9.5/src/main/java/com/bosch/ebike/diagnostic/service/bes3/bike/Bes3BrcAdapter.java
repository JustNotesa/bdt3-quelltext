package com.bosch.ebike.diagnostic.service.bes3.bike;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.file.Resource;
import com.bosch.ebike.diagnostic.common.common.settings.data.UnitSystem;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.BikeState;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Button;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.ButtonDevice;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.DownloadRequestReturn;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.DownloadStatus;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.InstallSoftwareUpdateReturn;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Precondition;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.SoftwareUpdateFinalAction;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.TimeFormat;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.bikeupdate.Bes3BikeUpdateProgress;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0003\bf\u0018\u0000 E2\u00020\u0001:\u0001EJ'\u0010%\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u000b0&2\b\b\u0002\u0010(\u001a\u00020\u000bH\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010)J'\u0010*\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u000b0&2\b\b\u0002\u0010(\u001a\u00020\u000bH\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010)J/\u0010+\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020,0&2\u0006\u0010-\u001a\u00020.2\b\b\u0002\u0010(\u001a\u00020\u000bH\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010/J/\u00100\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020,0&2\u0006\u00101\u001a\u00020.2\b\b\u0002\u0010(\u001a\u00020\u000bH\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010/J/\u00102\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u00040&2\u0006\u00103\u001a\u0002042\b\b\u0002\u0010(\u001a\u00020\u000bH\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00105J/\u00106\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u0002070&2\u0006\u00108\u001a\u00020\u000b2\b\b\u0002\u0010(\u001a\u00020\u000bH\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00109J7\u0010:\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u000b0&2\u0006\u0010;\u001a\u00020\u00042\u0006\u0010<\u001a\u00020=2\b\b\u0002\u0010(\u001a\u00020\u000bH\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010>J'\u0010?\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u000b0&2\b\b\u0002\u0010(\u001a\u00020\u000bH\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010)J7\u0010@\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u000b0&2\u0006\u0010A\u001a\u00020\u00042\u0006\u0010B\u001a\u00020C2\b\b\u0002\u0010(\u001a\u00020\u000bH\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010DR\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\u0006R\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000f\u0010\u0006R\u001e\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0013\u0010\u0006R\u0018\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0015\u0010\u0006R\u001e\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0019\u0010\u0006R\u001a\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001b\u0010\u0006R\u001a\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001e\u0010\u0006R\u001a\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b!\u0010\u0006R\u001a\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b$\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006F",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BrcAdapter;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3ComponentAdapter;",
         "availableConfigurationBackupSlots",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BikeState;",
         "",
         "getAvailableConfigurationBackupSlots",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BikeState;",
         "configurationContainerDownloadsFinished",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/DownloadStatus;",
         "getConfigurationContainerDownloadsFinished",
         "keyExchangePending",
         "",
         "getKeyExchangePending",
         "language",
         "",
         "getLanguage",
         "pressedButtons",
         "",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Button;",
         "getPressedButtons",
         "refreshSoftwareInstallationComponentInformationFinished",
         "getRefreshSoftwareInstallationComponentInformationFinished",
         "softwareInstallationMissingPreconditions",
         "",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Precondition;",
         "getSoftwareInstallationMissingPreconditions",
         "softwareUpdateDownloadsFinished",
         "getSoftwareUpdateDownloadsFinished",
         "softwareUpdateStatus",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/bikeupdate/Bes3BikeUpdateProgress;",
         "getSoftwareUpdateStatus",
         "timeFormat",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/TimeFormat;",
         "getTimeFormat",
         "units",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/data/UnitSystem;",
         "getUnits",
         "cancelConfigurationContainerDownloads",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "inForeground",
         "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "cancelSoftwareUpdateDownloads",
         "downloadConfigurationContainer",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/DownloadRequestReturn;",
         "ccf",
         "Lcom/bosch/ebike/diagnostic/common/common/file/Resource;",
         "(Lcom/bosch/ebike/diagnostic/common/common/file/Resource;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "downloadSoftwareUpdateManifest",
         "manifest",
         "getPeripheralForButtonDevice",
         "device",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/ButtonDevice;",
         "(Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/ButtonDevice;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "installSoftwareUpdate",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/InstallSoftwareUpdateReturn;",
         "forceInstall",
         "(ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "overwriteSoftwareUpdateFinalizeBehaviour",
         "delay",
         "finalAction",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/SoftwareUpdateFinalAction;",
         "(ILcom/bosch/ebike/diagnostic/service/bes3/bike/data/SoftwareUpdateFinalAction;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "refreshSoftwareInstallationComponentInformation",
         "storeConfigurationBackupRecord",
         "slot",
         "content",
         "",
         "(I[BZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "Companion",
         "eds-domain-bes3"
   }
)
public interface Bes3BrcAdapter extends Bes3ComponentAdapter {
   @NotNull
   Bes3BrcAdapter.Companion Companion = Bes3BrcAdapter.Companion.$$INSTANCE;
   int DEFAULT_KNOWN_CCF_BACKUP_SLOT_COUNT = 4;

   @NotNull
   BikeState<List<Button>> getPressedButtons();

   @Nullable
   Object getPeripheralForButtonDevice(@NotNull ButtonDevice device, boolean inForeground, @NotNull Continuation<? super Either<ErrorResult, Integer>> completion);

   @NotNull
   BikeState<Set<Precondition>> getSoftwareInstallationMissingPreconditions();

   @NotNull
   BikeState<DownloadStatus> getConfigurationContainerDownloadsFinished();

   @NotNull
   BikeState<Bes3BikeUpdateProgress> getSoftwareUpdateStatus();

   @NotNull
   BikeState<Boolean> getRefreshSoftwareInstallationComponentInformationFinished();

   @NotNull
   BikeState<Integer> getAvailableConfigurationBackupSlots();

   @NotNull
   BikeState<DownloadStatus> getSoftwareUpdateDownloadsFinished();

   @Nullable
   Object cancelSoftwareUpdateDownloads(boolean inForeground, @NotNull Continuation<? super Either<ErrorResult, Boolean>> completion);

   @Nullable
   Object cancelConfigurationContainerDownloads(boolean inForeground, @NotNull Continuation<? super Either<ErrorResult, Boolean>> completion);

   @Nullable
   Object refreshSoftwareInstallationComponentInformation(boolean inForeground, @NotNull Continuation<? super Either<ErrorResult, Boolean>> completion);

   @Nullable
   Object downloadSoftwareUpdateManifest(@NotNull Resource manifest, boolean inForeground, @NotNull Continuation<? super Either<ErrorResult, DownloadRequestReturn>> completion);

   @Nullable
   Object downloadConfigurationContainer(@NotNull Resource ccf, boolean inForeground, @NotNull Continuation<? super Either<ErrorResult, DownloadRequestReturn>> completion);

   @Nullable
   Object installSoftwareUpdate(boolean forceInstall, boolean inForeground, @NotNull Continuation<? super Either<ErrorResult, InstallSoftwareUpdateReturn>> completion);

   @Nullable
   Object overwriteSoftwareUpdateFinalizeBehaviour(
      int delay, @NotNull SoftwareUpdateFinalAction finalAction, boolean inForeground, @NotNull Continuation<? super Either<ErrorResult, Boolean>> completion
   );

   @Nullable
   Object storeConfigurationBackupRecord(int slot, @NotNull byte[] content, boolean inForeground, @NotNull Continuation<? super Either<ErrorResult, Boolean>> completion);

   @NotNull
   BikeState<String> getLanguage();

   @NotNull
   BikeState<TimeFormat> getTimeFormat();

   @NotNull
   BikeState<UnitSystem> getUnits();

   @NotNull
   BikeState<Boolean> getKeyExchangePending();

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005",
      d2 = {"Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BrcAdapter$Companion;", "", "()V", "DEFAULT_KNOWN_CCF_BACKUP_SLOT_COUNT", "", "eds-domain-bes3"}
   )
   final class Companion {
      static final Bes3BrcAdapter.Companion $$INSTANCE = new Bes3BrcAdapter.Companion();
      public static final int DEFAULT_KNOWN_CCF_BACKUP_SLOT_COUNT = 4;

      private Companion() {
      }
   }

   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   final class DefaultImpls {
      public static Object getPeripheralForButtonDevice$default(Bes3BrcAdapter this$0, ButtonDevice device, boolean inForeground, Continuation completion, int mask, Object marker) {
         if (marker != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPeripheralForButtonDevice");
         }

         if ((mask & 2) != 0) {
            inForeground = true;
         }

         return this$0.getPeripheralForButtonDevice(device, inForeground, completion);
      }

      public static Object cancelSoftwareUpdateDownloads$default(Bes3BrcAdapter this$0, boolean inForeground, Continuation completion, int mask, Object marker) {
         if (marker != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancelSoftwareUpdateDownloads");
         }

         if ((mask & 1) != 0) {
            inForeground = true;
         }

         return this$0.cancelSoftwareUpdateDownloads(inForeground, completion);
      }

      public static Object cancelConfigurationContainerDownloads$default(Bes3BrcAdapter this$0, boolean inForeground, Continuation completion, int mask, Object marker) {
         if (marker != null) {
            throw new UnsupportedOperationException(
               "Super calls with default arguments not supported in this target, function: cancelConfigurationContainerDownloads"
            );
         }

         if ((mask & 1) != 0) {
            inForeground = true;
         }

         return this$0.cancelConfigurationContainerDownloads(inForeground, completion);
      }

      public static Object refreshSoftwareInstallationComponentInformation$default(Bes3BrcAdapter this$0, boolean inForeground, Continuation completion, int mask, Object marker) {
         if (marker != null) {
            throw new UnsupportedOperationException(
               "Super calls with default arguments not supported in this target, function: refreshSoftwareInstallationComponentInformation"
            );
         }

         if ((mask & 1) != 0) {
            inForeground = true;
         }

         return this$0.refreshSoftwareInstallationComponentInformation(inForeground, completion);
      }

      public static Object downloadSoftwareUpdateManifest$default(Bes3BrcAdapter this$0, Resource manifest, boolean inForeground, Continuation completion, int mask, Object marker) {
         if (marker != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: downloadSoftwareUpdateManifest");
         }

         if ((mask & 2) != 0) {
            inForeground = true;
         }

         return this$0.downloadSoftwareUpdateManifest(manifest, inForeground, completion);
      }

      public static Object downloadConfigurationContainer$default(Bes3BrcAdapter this$0, Resource ccf, boolean inForeground, Continuation completion, int mask, Object marker) {
         if (marker != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: downloadConfigurationContainer");
         }

         if ((mask & 2) != 0) {
            inForeground = true;
         }

         return this$0.downloadConfigurationContainer(ccf, inForeground, completion);
      }

      public static Object installSoftwareUpdate$default(Bes3BrcAdapter this$0, boolean forceInstall, boolean inForeground, Continuation completion, int mask, Object marker) {
         if (marker != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: installSoftwareUpdate");
         }

         if ((mask & 2) != 0) {
            inForeground = true;
         }

         return this$0.installSoftwareUpdate(forceInstall, inForeground, completion);
      }

      public static Object overwriteSoftwareUpdateFinalizeBehaviour$default(
         Bes3BrcAdapter this$0, int delay, SoftwareUpdateFinalAction finalAction, boolean inForeground, Continuation completion, int mask, Object marker
      ) {
         if (marker != null) {
            throw new UnsupportedOperationException(
               "Super calls with default arguments not supported in this target, function: overwriteSoftwareUpdateFinalizeBehaviour"
            );
         }

         if ((mask & 4) != 0) {
            inForeground = true;
         }

         return this$0.overwriteSoftwareUpdateFinalizeBehaviour(delay, finalAction, inForeground, completion);
      }

      public static Object storeConfigurationBackupRecord$default(
         Bes3BrcAdapter this$0, int slot, byte[] content, boolean inForeground, Continuation completion, int mask, Object marker
      ) {
         if (marker != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: storeConfigurationBackupRecord");
         }

         if ((mask & 4) != 0) {
            inForeground = true;
         }

         return this$0.storeConfigurationBackupRecord(slot, content, inForeground, completion);
      }
   }
}
