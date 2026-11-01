package com.bosch.ebike.diagnostic.adapter.bes2.bike.programming;

import com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2FlashAdapter;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.Bes2GatewayPriorityView;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2Uds;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2UdsDataPoint;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.UdsSession;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.UsbUds.Errors.TransmissionTimeout;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Bes2Device;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.util.ControlProcess;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BikeAdapter;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Bui330FlashState;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2FlashData;
import com.bosch.ebike.diagnostic.service.bes2.security.api.AccessLevel;
import com.bosch.ebike.diagnostic.service.bes2.update.Bes2ComponentUpdateState;
import com.vdurmont.semver4j.Semver;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\u0018\u0000 A2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003ABCB\u000f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005J%\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\r\u001a\u00020\u000eH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000fJ$\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00110\n2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0011H\u0002J\u001d\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00110\nH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0016J\u001c\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\u0014\u001a\u00020\u0011H\u0002J+\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00110\n2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u001aH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u001bJ\u001c\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00110\n2\u0006\u0010\u0014\u001a\u00020\u0011H\u0002J\u001d\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0016J\u0011\u0010\u001e\u001a\u00020\fH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0016J\"\u0010\u001f\u001a\u00020\f2\u0006\u0010 \u001a\u00020!2\u0010\u0010\"\u001a\f\u0012\u0004\u0012\u00020\u000b\u0012\u0002\b\u00030\nH\u0002J\u001d\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0016J-\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010%\u001a\u00020&2\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010'J \u0010(\u001a\u00020\f2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,H\u0002J\u001d\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020*0\nH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0016J\u001d\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0016J\u001d\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0016J\u001d\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0016J\u001d\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0016J\u001d\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0016J\u001d\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0016J-\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000209H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010:J%\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010-\u001a\u00020,H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010<J\u001d\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0016J,\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00110\n*\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00110\n2\u0006\u0010 \u001a\u00020!H\u0002J5\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n*\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010 \u001a\u00020!H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010@R\u0014\u0010\u0006\u001a\u00020\u0002X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006D",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/programming/Bes2Bui330FlashAdapter;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/base/AbstractBes2FlashAdapter;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BUI;",
         "bikeAdapter",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeAdapter;",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeAdapter;)V",
         "base",
         "getBase",
         "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BUI;",
         "checkFirmwareVersion",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "version",
         "Lcom/vdurmont/semver4j/Semver;",
         "(Lcom/vdurmont/semver4j/Semver;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "copyFirmware",
         "Ljava/io/File;",
         "data",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2FlashData;",
         "drive",
         "enterMassStorageMode",
         "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "exitMassStorageMode",
         "findMassStorageDrive",
         "previousDrives",
         "",
         "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "formatMassStorageDrive",
         "handleMassStorageExitFailure",
         "handleReadFlashStateNegativeResponse",
         "handleStepResult",
         "step",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/programming/Bes2Bui330FlashAdapter$Step;",
         "result",
         "prepareProgrammingAndCheckPreconditions",
         "programComponent",
         "type",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2FlashData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "publishProgressOfInternalRoutine",
         "state",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Bui330FlashState;",
         "progressAtRoutineStart",
         "",
         "progressRange",
         "readFlashProgressWithRestartOnFailure",
         "restartComponent",
         "startExtendedSession",
         "startMassStorageMode",
         "startProgrammingSession",
         "waitForApplicationMode",
         "waitForBootloaderMode",
         "waitForDevice",
         "device",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/BuiDevice;",
         "timeout",
         "",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/BuiDevice;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "waitForEndOfInternalRoutine",
         "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "waitForStartOfInternalRoutine",
         "handleDriveStepResult",
         "handleUnitStepResult",
         "(Lcom/bosch/ebike/diagnostic/common/common/either/Either;Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/programming/Bes2Bui330FlashAdapter$Step;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "Companion",
         "Provider",
         "Step",
         "eds-adapter-bes2"
   }
)
public final class Bes2Bui330FlashAdapter extends AbstractBes2FlashAdapter<Bes2Uds.BUI> {
   @NotNull
   public static final Bes2Bui330FlashAdapter.Companion Companion = new Bes2Bui330FlashAdapter.Companion(null);
   @NotNull
   private final Bes2BikeAdapter bikeAdapter;
   @NotNull
   private final Bes2Uds.BUI base;
   private static final Logger LOGGER = LoggerFactory.getLogger(Bes2Bui330FlashAdapter.class);
   private static final int PROGRESS_FINISHED = 100;
   private static final int PROGRESS_FORMAT = 8;
   private static final int PROGRESS_COPY = 40;
   private static final int PROGRESS_EXTRACT = 40;
   private static final int EXTENDED_SESSION_MAX_RETRY = 10;
   @NotNull
   private static final String FIRMWARE_TARGET_FILENAME = "firmware.tar";
   @NotNull
   private static final String FIRMWARE_PREFIX = "bui330";
   @NotNull
   private static final String FIRMWARE_SUFFIX = "tar";

   @Inject
   public Bes2Bui330FlashAdapter(@NotNull Bes2BikeAdapter bikeAdapter) {
      super();
      Intrinsics.checkNotNullParameter(bikeAdapter, "bikeAdapter");
      this.bikeAdapter = bikeAdapter;
      this.base = Bes2Uds.BUI.INSTANCE;
   }

   @NotNull
   public Bes2Uds.BUI getBase() {
      return this.base;
   }

   @Nullable
   @Override
   public Object programComponent(@NotNull Bes2ComponentType type, @NotNull Bes2FlashData data, @NotNull Continuation<? super Either<ErrorResult, Unit>> var3) {
      Bes2Bui330FlashAdapter.programComponent$1 $continuation;
      label305: {
         if (var3 instanceof Bes2Bui330FlashAdapter.programComponent$1) {
            $continuation = (Bes2Bui330FlashAdapter.programComponent$1)var3;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label305;
            }
         }

         $continuation = new Bes2Bui330FlashAdapter.programComponent$1(this, var3);
      }

      String autoplay;
      Either var146;
      label342: {
         label343: {
            Bes2Bui330FlashAdapter var10;
            Object var14;
            label308: {
               label344: {
                  label345: {
                     label309: {
                        label346: {
                           label347: {
                              label310: {
                                 label348: {
                                    label349: {
                                       label311: {
                                          label350: {
                                             label351: {
                                                label312: {
                                                   label352: {
                                                      label353: {
                                                         label313: {
                                                            label354: {
                                                               label314: {
                                                                  label355: {
                                                                     label315: {
                                                                        label356: {
                                                                           label357: {
                                                                              label316: {
                                                                                 label358: {
                                                                                    label359: {
                                                                                       label317: {
                                                                                          label360: {
                                                                                             label361: {
                                                                                                label318: {
                                                                                                   label248: {
                                                                                                      Object $result = $continuation.result;
                                                                                                      var14 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                                                                      Bes2Bui330FlashAdapter var11;
                                                                                                      switch ($continuation.label) {
                                                                                                         case 0:
                                                                                                            ResultKt.throwOnFailure($result);
                                                                                                            if (type != Bes2ComponentType.COMP_BUI330) {
                                                                                                               LOGGER.error(
                                                                                                                  "BUI330 update failed: Invalid component type {}",
                                                                                                                  type
                                                                                                               );
                                                                                                               Either var15 = Either.left(
                                                                                                                  new ErrorMessage(
                                                                                                                     "BUI330 update: Invalid component type "
                                                                                                                        + type
                                                                                                                  )
                                                                                                               );
                                                                                                               Intrinsics.checkNotNullExpressionValue(
                                                                                                                  var15,
                                                                                                                  "left(ErrorResult.ErrorMe\u2026d component type $type\"))"
                                                                                                               );
                                                                                                               return var15;
                                                                                                            }

                                                                                                            if (data.getAppData().getBlocks().isEmpty()) {
                                                                                                               LOGGER.error(
                                                                                                                  "BUI330 update failed: Firmware file not found"
                                                                                                               );
                                                                                                               var146 = Either.left(
                                                                                                                  new ErrorMessage(
                                                                                                                     "BUI330 update: Firmware file not found"
                                                                                                                  )
                                                                                                               );
                                                                                                               Intrinsics.checkNotNullExpressionValue(
                                                                                                                  var146,
                                                                                                                  "left(ErrorResult.ErrorMe\u2026irmware file not found\"))"
                                                                                                               );
                                                                                                               return var146;
                                                                                                            }

                                                                                                            autoplay = ControlProcess.disableAutoPlay();
                                                                                                            this.get_progress().setValue(Boxing.boxInt(1));
                                                                                                            var11 = this;
                                                                                                            $continuation.L$0 = this;
                                                                                                            $continuation.L$1 = data;
                                                                                                            $continuation.L$2 = autoplay;
                                                                                                            $continuation.L$3 = var11;
                                                                                                            $continuation.label = 1;
                                                                                                            // REKONSTRUIERT aus Bytecode: der checkcast auf
                                                                                                            // Either steht im Original NACH dem Vergleich mit
                                                                                                            // COROUTINE_SUSPENDED (329: invokespecial
                                                                                                            // waitForEndOfInternalRoutine; 332: dup; 333: aload 14;
                                                                                                            // 335: if_acmpne 386; ... 389: checkcast Either).
                                                                                                            Object var10100 = this.waitForEndOfInternalRoutine(
                                                                                                               8, $continuation
                                                                                                            );
                                                                                                            if (var10100 == var14) {
                                                                                                               return var14;
                                                                                                            }

                                                                                                            var146 = (Either)var10100;
                                                                                                            break;
                                                                                                         case 1:
                                                                                                            var11 = (Bes2Bui330FlashAdapter)$continuation.L$3;
                                                                                                            autoplay = (String)$continuation.L$2;
                                                                                                            data = (Bes2FlashData)$continuation.L$1;

                                                                                                            ResultKt.throwOnFailure($result);
                                                                                                            var146 = (Either)$result;
                                                                                                            break;
                                                                                                         case 2:
                                                                                                            autoplay = (String)$continuation.L$2;
                                                                                                            data = (Bes2FlashData)$continuation.L$1;

                                                                                                            ResultKt.throwOnFailure($result);
                                                                                                            var146 = (Either)$result;
                                                                                                            break label248;
                                                                                                         case 3: {
                                                                                                            int $i$f$andThenKt = 0;
                                                                                                            int $i$a$$andThenKt$Bes2Bui330FlashAdapter$programComponent$result$1 = 0;
                                                                                                            var10 = (Bes2Bui330FlashAdapter)$continuation.L$3;
                                                                                                            autoplay = (String)$continuation.L$2;
                                                                                                            data = (Bes2FlashData)$continuation.L$1;

                                                                                                            ResultKt.throwOnFailure($result);
                                                                                                            var146 = (Either)$result;
                                                                                                            break label318;
                                                                                                         }
                                                                                                         case 4: {
                                                                                                            int $i$f$andThenKt = 0;
                                                                                                            int $i$a$$andThenKt$Bes2Bui330FlashAdapter$programComponent$result$1 = 0;
                                                                                                            autoplay = (String)$continuation.L$2;
                                                                                                            data = (Bes2FlashData)$continuation.L$1;

                                                                                                            ResultKt.throwOnFailure($result);
                                                                                                            var146 = (Either)$result;
                                                                                                            break label361;
                                                                                                         }
                                                                                                         case 5: {
                                                                                                            int $i$f$andThenKt = 0;
                                                                                                            int $i$a$$andThenKt$Bes2Bui330FlashAdapter$programComponent$result$2 = 0;
                                                                                                            var10 = (Bes2Bui330FlashAdapter)$continuation.L$3;
                                                                                                            autoplay = (String)$continuation.L$2;
                                                                                                            data = (Bes2FlashData)$continuation.L$1;

                                                                                                            ResultKt.throwOnFailure($result);
                                                                                                            var146 = (Either)$result;
                                                                                                            break label317;
                                                                                                         }
                                                                                                         case 6: {
                                                                                                            int $i$f$andThenKt = 0;
                                                                                                            int $i$a$$andThenKt$Bes2Bui330FlashAdapter$programComponent$result$2 = 0;
                                                                                                            autoplay = (String)$continuation.L$2;
                                                                                                            data = (Bes2FlashData)$continuation.L$1;

                                                                                                            ResultKt.throwOnFailure($result);
                                                                                                            var146 = (Either)$result;
                                                                                                            break label359;
                                                                                                         }
                                                                                                         case 7: {
                                                                                                            int $i$f$andThenKt = 0;
                                                                                                            int $i$a$$andThenKt$Bes2Bui330FlashAdapter$programComponent$result$3 = 0;
                                                                                                            var10 = (Bes2Bui330FlashAdapter)$continuation.L$3;
                                                                                                            autoplay = (String)$continuation.L$2;
                                                                                                            data = (Bes2FlashData)$continuation.L$1;

                                                                                                            ResultKt.throwOnFailure($result);
                                                                                                            var146 = (Either)$result;
                                                                                                            break label316;
                                                                                                         }
                                                                                                         case 8: {
                                                                                                            int $i$f$andThenKt = 0;
                                                                                                            int $i$a$$andThenKt$Bes2Bui330FlashAdapter$programComponent$result$3 = 0;
                                                                                                            autoplay = (String)$continuation.L$2;
                                                                                                            data = (Bes2FlashData)$continuation.L$1;

                                                                                                            ResultKt.throwOnFailure($result);
                                                                                                            var146 = (Either)$result;
                                                                                                            break label357;
                                                                                                         }
                                                                                                         case 9: {
                                                                                                            int $i$f$andThenKt = 0;
                                                                                                            int $i$a$$andThenKt$Bes2Bui330FlashAdapter$programComponent$result$4 = 0;
                                                                                                            var10 = (Bes2Bui330FlashAdapter)$continuation.L$3;
                                                                                                            autoplay = (String)$continuation.L$2;
                                                                                                            data = (Bes2FlashData)$continuation.L$1;

                                                                                                            ResultKt.throwOnFailure($result);
                                                                                                            var146 = (Either)$result;
                                                                                                            break label315;
                                                                                                         }
                                                                                                         case 10: {
                                                                                                            int $i$f$andThenKt = 0;
                                                                                                            int $i$a$$andThenKt$Bes2Bui330FlashAdapter$programComponent$result$7 = 0;
                                                                                                            autoplay = (String)$continuation.L$2;
                                                                                                            data = (Bes2FlashData)$continuation.L$1;

                                                                                                            ResultKt.throwOnFailure($result);
                                                                                                            var146 = (Either)$result;
                                                                                                            break label314;
                                                                                                         }
                                                                                                         case 11: {
                                                                                                            int $i$f$andThenKt = 0;
                                                                                                            int $i$a$$andThenKt$Bes2Bui330FlashAdapter$programComponent$result$8 = 0;
                                                                                                            var10 = (Bes2Bui330FlashAdapter)$continuation.L$3;
                                                                                                            autoplay = (String)$continuation.L$2;
                                                                                                            data = (Bes2FlashData)$continuation.L$1;

                                                                                                            ResultKt.throwOnFailure($result);
                                                                                                            var146 = (Either)$result;
                                                                                                            break label313;
                                                                                                         }
                                                                                                         case 12: {
                                                                                                            int $i$f$andThenKt = 0;
                                                                                                            int $i$a$$andThenKt$Bes2Bui330FlashAdapter$programComponent$result$8 = 0;
                                                                                                            autoplay = (String)$continuation.L$2;
                                                                                                            data = (Bes2FlashData)$continuation.L$1;

                                                                                                            ResultKt.throwOnFailure($result);
                                                                                                            var146 = (Either)$result;
                                                                                                            break label353;
                                                                                                         }
                                                                                                         case 13: {
                                                                                                            int $i$f$andThenKt = 0;
                                                                                                            int $i$a$$andThenKt$Bes2Bui330FlashAdapter$programComponent$result$9 = 0;
                                                                                                            var10 = (Bes2Bui330FlashAdapter)$continuation.L$3;
                                                                                                            autoplay = (String)$continuation.L$2;
                                                                                                            data = (Bes2FlashData)$continuation.L$1;

                                                                                                            ResultKt.throwOnFailure($result);
                                                                                                            var146 = (Either)$result;
                                                                                                            break label312;
                                                                                                         }
                                                                                                         case 14: {
                                                                                                            int $i$f$andThenKt = 0;
                                                                                                            int $i$a$$andThenKt$Bes2Bui330FlashAdapter$programComponent$result$9 = 0;
                                                                                                            autoplay = (String)$continuation.L$2;
                                                                                                            data = (Bes2FlashData)$continuation.L$1;

                                                                                                            ResultKt.throwOnFailure($result);
                                                                                                            var146 = (Either)$result;
                                                                                                            break label351;
                                                                                                         }
                                                                                                         case 15: {
                                                                                                            int $i$f$andThenKt = 0;
                                                                                                            int $i$a$$andThenKt$Bes2Bui330FlashAdapter$programComponent$result$10 = 0;
                                                                                                            var10 = (Bes2Bui330FlashAdapter)$continuation.L$3;
                                                                                                            autoplay = (String)$continuation.L$2;
                                                                                                            data = (Bes2FlashData)$continuation.L$1;

                                                                                                            ResultKt.throwOnFailure($result);
                                                                                                            var146 = (Either)$result;
                                                                                                            break label311;
                                                                                                         }
                                                                                                         case 16: {
                                                                                                            int $i$f$andThenKt = 0;
                                                                                                            int $i$a$$andThenKt$Bes2Bui330FlashAdapter$programComponent$result$10 = 0;
                                                                                                            autoplay = (String)$continuation.L$2;
                                                                                                            data = (Bes2FlashData)$continuation.L$1;

                                                                                                            ResultKt.throwOnFailure($result);
                                                                                                            var146 = (Either)$result;
                                                                                                            break label349;
                                                                                                         }
                                                                                                         case 17: {
                                                                                                            int $i$f$andThenKt = 0;
                                                                                                            int $i$a$$andThenKt$Bes2Bui330FlashAdapter$programComponent$result$11 = 0;
                                                                                                            var10 = (Bes2Bui330FlashAdapter)$continuation.L$3;
                                                                                                            autoplay = (String)$continuation.L$2;
                                                                                                            data = (Bes2FlashData)$continuation.L$1;

                                                                                                            ResultKt.throwOnFailure($result);
                                                                                                            var146 = (Either)$result;
                                                                                                            break label310;
                                                                                                         }
                                                                                                         case 18: {
                                                                                                            int $i$f$andThenKt = 0;
                                                                                                            int $i$a$$andThenKt$Bes2Bui330FlashAdapter$programComponent$result$11 = 0;
                                                                                                            autoplay = (String)$continuation.L$2;
                                                                                                            data = (Bes2FlashData)$continuation.L$1;

                                                                                                            ResultKt.throwOnFailure($result);
                                                                                                            var146 = (Either)$result;
                                                                                                            break label347;
                                                                                                         }
                                                                                                         case 19: {
                                                                                                            int $i$f$andThenKt = 0;
                                                                                                            int $i$a$$andThenKt$Bes2Bui330FlashAdapter$programComponent$result$12 = 0;
                                                                                                            var10 = (Bes2Bui330FlashAdapter)$continuation.L$3;
                                                                                                            autoplay = (String)$continuation.L$2;
                                                                                                            data = (Bes2FlashData)$continuation.L$1;

                                                                                                            ResultKt.throwOnFailure($result);
                                                                                                            var146 = (Either)$result;
                                                                                                            break label309;
                                                                                                         }
                                                                                                         case 20: {
                                                                                                            int $i$f$andThenKt = 0;
                                                                                                            int $i$a$$andThenKt$Bes2Bui330FlashAdapter$programComponent$result$12 = 0;
                                                                                                            autoplay = (String)$continuation.L$2;
                                                                                                            data = (Bes2FlashData)$continuation.L$1;

                                                                                                            ResultKt.throwOnFailure($result);
                                                                                                            var146 = (Either)$result;
                                                                                                            break label345;
                                                                                                         }
                                                                                                         case 21: {
                                                                                                            int $i$f$andThenKt = 0;
                                                                                                            int $i$a$$andThenKt$Bes2Bui330FlashAdapter$programComponent$result$13 = 0;
                                                                                                            var10 = (Bes2Bui330FlashAdapter)$continuation.L$1;
                                                                                                            autoplay = (String)$continuation.L$0;
                                                                                                            ResultKt.throwOnFailure($result);
                                                                                                            var146 = (Either)$result;
                                                                                                            break label308;
                                                                                                         }
                                                                                                         case 22: {
                                                                                                            int $i$f$andThenKt = 0;
                                                                                                            int $i$a$$andThenKt$Bes2Bui330FlashAdapter$programComponent$result$13 = 0;
                                                                                                            autoplay = (String)$continuation.L$0;
                                                                                                            ResultKt.throwOnFailure($result);
                                                                                                            var146 = (Either)$result;
                                                                                                            break label343;
                                                                                                         }
                                                                                                         default:
                                                                                                            throw new IllegalStateException(
                                                                                                               "call to 'resume' before 'invoke' with coroutine"
                                                                                                            );
                                                                                                      }

                                                                                                      Either var10001 = var146;
                                                                                                      Bes2Bui330FlashAdapter.Step var10002 = Bes2Bui330FlashAdapter.Step.CHECK_FOR_INTERNAL_ROUTINE;
                                                                                                      $continuation.L$0 = this;
                                                                                                      $continuation.L$1 = data;
                                                                                                      $continuation.L$2 = autoplay;
                                                                                                      $continuation.L$3 = null;
                                                                                                      $continuation.label = 2;
                                                                                                      // REKONSTRUIERT aus Bytecode: der checkcast auf
                                                                                                      // Either steht im Original NACH dem Vergleich mit
                                                                                                      // COROUTINE_SUSPENDED (428: invokespecial
                                                                                                      // handleUnitStepResult; 431: dup; 432: aload 14;
                                                                                                      // 434: if_acmpne 475; ... 475: checkcast Either).
                                                                                                      Object var10101 = var11.handleUnitStepResult(
                                                                                                         var10001, var10002, $continuation
                                                                                                      );
                                                                                                      if (var10101 == var14) {
                                                                                                         return var14;
                                                                                                      }

                                                                                                      var146 = (Either)var10101;
                                                                                                   }

                                                                                                   Either $this$andThenKt$iv = var146;
                                                                                                   int $i$f$andThenKt = 0;
                                                                                                   if ($this$andThenKt$iv.isLeft()) {
                                                                                                      var146 = $this$andThenKt$iv.coerceLeft();
                                                                                                      Intrinsics.checkNotNullExpressionValue(
                                                                                                         var146, "{\n    this.coerceLeft()\n  }"
                                                                                                      );
                                                                                                      break label360;
                                                                                                   }

                                                                                                   Unit var124 = (Unit)$this$andThenKt$iv.getRight();
                                                                                                   int $i$a$$andThenKt$Bes2Bui330FlashAdapter$programComponent$result$1 = 0;
                                                                                                   var10 = this;
                                                                                                   $continuation.L$0 = this;
                                                                                                   $continuation.L$1 = data;
                                                                                                   $continuation.L$2 = autoplay;
                                                                                                   $continuation.L$3 = var10;
                                                                                                   $continuation.label = 3;
                                                                                                   // REKONSTRUIERT aus Bytecode: der checkcast auf
                                                                                                   // Either steht im Original NACH dem Vergleich mit
                                                                                                   // COROUTINE_SUSPENDED (556: invokespecial
                                                                                                   // prepareProgrammingAndCheckPreconditions; 559: dup;
                                                                                                   // 560: aload 14; 562: if_acmpne 619;
                                                                                                   // ... 622: checkcast Either).
                                                                                                   Object var10102 = this.prepareProgrammingAndCheckPreconditions(
                                                                                                      $continuation
                                                                                                   );
                                                                                                   if (var10102 == var14) {
                                                                                                      return var14;
                                                                                                   }

                                                                                                   var146 = (Either)var10102;
                                                                                                }

                                                                                                Either var148 = var146;
                                                                                                Bes2Bui330FlashAdapter.Step var159 = Bes2Bui330FlashAdapter.Step.PREPARE_PROGRAMMING;
                                                                                                $continuation.L$0 = this;
                                                                                                $continuation.L$1 = data;
                                                                                                $continuation.L$2 = autoplay;
                                                                                                $continuation.L$3 = null;
                                                                                                $continuation.label = 4;
                                                                                                // REKONSTRUIERT aus Bytecode: der checkcast auf
                                                                                                // Either steht im Original NACH dem Vergleich mit
                                                                                                // COROUTINE_SUSPENDED (661: invokespecial
                                                                                                // handleUnitStepResult; 664: dup; 665: aload 14;
                                                                                                // 667: if_acmpne 714; ... 714: checkcast Either).
                                                                                                Object var10103 = var10.handleUnitStepResult(
                                                                                                   var148, var159, $continuation
                                                                                                );
                                                                                                if (var10103 == var14) {
                                                                                                   return var14;
                                                                                                }

                                                                                                var146 = (Either)var10103;
                                                                                             }

                                                                                             var146 = var146;
                                                                                          }

                                                                                          Either $this$andThenKt$iv = var146;
                                                                                          int $i$f$andThenKt = 0;
                                                                                          if ($this$andThenKt$iv.isLeft()) {
                                                                                             var146 = $this$andThenKt$iv.coerceLeft();
                                                                                             Intrinsics.checkNotNullExpressionValue(
                                                                                                var146, "{\n    this.coerceLeft()\n  }"
                                                                                             );
                                                                                             break label358;
                                                                                          }

                                                                                          Unit var126 = (Unit)$this$andThenKt$iv.getRight();
                                                                                          int $i$a$$andThenKt$Bes2Bui330FlashAdapter$programComponent$result$2 = 0;
                                                                                          var10 = this;
                                                                                          $continuation.L$0 = this;
                                                                                          $continuation.L$1 = data;
                                                                                          $continuation.L$2 = autoplay;
                                                                                          $continuation.L$3 = var10;
                                                                                          $continuation.label = 5;
                                                                                          // REKONSTRUIERT aus Bytecode: der checkcast auf
                                                                                          // Either steht im Original NACH dem Vergleich mit
                                                                                          // COROUTINE_SUSPENDED (796: invokespecial
                                                                                          // startProgrammingSession; 799: dup; 800: aload 14;
                                                                                          // 802: if_acmpne 862; ... 862: checkcast Either).
                                                                                          Object var10104 = this.startProgrammingSession($continuation);
                                                                                          if (var10104 == var14) {
                                                                                             return var14;
                                                                                          }

                                                                                          var146 = (Either)var10104;
                                                                                       }

                                                                                       Either var149 = var146;
                                                                                       Bes2Bui330FlashAdapter.Step var160 = Bes2Bui330FlashAdapter.Step.START_PROGRAMMING_SESSION;
                                                                                       $continuation.L$0 = this;
                                                                                       $continuation.L$1 = data;
                                                                                       $continuation.L$2 = autoplay;
                                                                                       $continuation.L$3 = null;
                                                                                       $continuation.label = 6;
                                                                                       // REKONSTRUIERT aus Bytecode: der checkcast auf
                                                                                       // Either steht im Original NACH dem Vergleich mit
                                                                                       // COROUTINE_SUSPENDED (902: invokespecial
                                                                                       // handleUnitStepResult; 905: dup; 906: aload 14;
                                                                                       // 908: if_acmpne 955; ... 955: checkcast Either).
                                                                                       Object var10105 = var10.handleUnitStepResult(
                                                                                          var149, var160, $continuation
                                                                                       );
                                                                                       if (var10105 == var14) {
                                                                                          return var14;
                                                                                       }

                                                                                       var146 = (Either)var10105;
                                                                                    }

                                                                                    var146 = var146;
                                                                                 }

                                                                                 Either $this$andThenKt$iv = var146;
                                                                                 int $i$f$andThenKt = 0;
                                                                                 if ($this$andThenKt$iv.isLeft()) {
                                                                                    var146 = $this$andThenKt$iv.coerceLeft();
                                                                                    Intrinsics.checkNotNullExpressionValue(
                                                                                       var146, "{\n    this.coerceLeft()\n  }"
                                                                                    );
                                                                                    break label356;
                                                                                 }

                                                                                 Unit var128 = (Unit)$this$andThenKt$iv.getRight();
                                                                                 int $i$a$$andThenKt$Bes2Bui330FlashAdapter$programComponent$result$3 = 0;
                                                                                 var10 = this;
                                                                                 $continuation.L$0 = this;
                                                                                 $continuation.L$1 = data;
                                                                                 $continuation.L$2 = autoplay;
                                                                                 $continuation.L$3 = var10;
                                                                                 $continuation.label = 7;
                                                                                 // REKONSTRUIERT aus Bytecode: der checkcast auf
                                                                                 // Either steht im Original NACH dem Vergleich mit
                                                                                 // COROUTINE_SUSPENDED (1038: invokespecial
                                                                                 // waitForBootloaderMode; 1041: dup; 1042: aload 14;
                                                                                 // 1044: if_acmpne 1104; ... 1104: checkcast Either).
                                                                                 Object var10106 = this.waitForBootloaderMode($continuation);
                                                                                 if (var10106 == var14) {
                                                                                    return var14;
                                                                                 }

                                                                                 var146 = (Either)var10106;
                                                                              }

                                                                              Either var150 = var146;
                                                                              Bes2Bui330FlashAdapter.Step var161 = Bes2Bui330FlashAdapter.Step.RECONNECT_AFTER_PROGRAMMING_SESSION;
                                                                              $continuation.L$0 = this;
                                                                              $continuation.L$1 = data;
                                                                              $continuation.L$2 = autoplay;
                                                                              $continuation.L$3 = null;
                                                                              $continuation.label = 8;
                                                                              // REKONSTRUIERT aus Bytecode: der checkcast auf
                                                                              // Either steht im Original NACH dem Vergleich mit
                                                                              // COROUTINE_SUSPENDED (1144: invokespecial
                                                                              // handleUnitStepResult; 1147: dup; 1148: aload 14;
                                                                              // 1150: if_acmpne 1197; ... 1197: checkcast Either).
                                                                              Object var10107 = var10.handleUnitStepResult(var150, var161, $continuation);
                                                                              if (var10107 == var14) {
                                                                                 return var14;
                                                                              }

                                                                              var146 = (Either)var10107;
                                                                           }

                                                                           var146 = var146;
                                                                        }

                                                                        Either $this$andThenKt$iv = var146;
                                                                        int $i$f$andThenKt = 0;
                                                                        if ($this$andThenKt$iv.isLeft()) {
                                                                           var146 = $this$andThenKt$iv.coerceLeft();
                                                                           Intrinsics.checkNotNullExpressionValue(var146, "{\n    this.coerceLeft()\n  }");
                                                                           break label355;
                                                                        }

                                                                        Unit var130 = (Unit)$this$andThenKt$iv.getRight();
                                                                        int $i$a$$andThenKt$Bes2Bui330FlashAdapter$programComponent$result$4 = 0;
                                                                        var10 = this;
                                                                        $continuation.L$0 = this;
                                                                        $continuation.L$1 = data;
                                                                        $continuation.L$2 = autoplay;
                                                                        $continuation.L$3 = var10;
                                                                        $continuation.label = 9;
                                                                        // REKONSTRUIERT aus Bytecode: der checkcast auf Either
                                                                        // steht im Original NACH dem Vergleich mit
                                                                        // COROUTINE_SUSPENDED (1280: invokespecial
                                                                        // enterMassStorageMode; 1283: dup; 1284: aload 14;
                                                                        // 1286: if_acmpne 1343; ... 1346: checkcast Either).
                                                                        Object var10108 = this.enterMassStorageMode($continuation);
                                                                        if (var10108 == var14) {
                                                                           return var14;
                                                                        }

                                                                        var146 = (Either)var10108;
                                                                     }

                                                                     var146 = var10.handleDriveStepResult(
                                                                        var146, Bes2Bui330FlashAdapter.Step.ENTER_MASS_STORAGE_MODE
                                                                     );
                                                                  }

                                                                  Either $this$andThenKt$iv = var146;
                                                                  int $i$f$andThenKt = 0;
                                                                  if ($this$andThenKt$iv.isLeft()) {
                                                                     var146 = $this$andThenKt$iv.coerceLeft();
                                                                     Intrinsics.checkNotNullExpressionValue(var146, "{\n    this.coerceLeft()\n  }");
                                                                  } else {
                                                                     File it = (File)$this$andThenKt$iv.getRight();
                                                                     int $i$a$$andThenKt$Bes2Bui330FlashAdapter$programComponent$result$5 = 0;
                                                                     var146 = this.handleDriveStepResult(
                                                                        this.formatMassStorageDrive(it), Bes2Bui330FlashAdapter.Step.FORMAT_DRIVE
                                                                     );
                                                                  }

                                                                  $this$andThenKt$iv = var146;
                                                                  $i$f$andThenKt = 0;
                                                                  if ($this$andThenKt$iv.isLeft()) {
                                                                     var146 = $this$andThenKt$iv.coerceLeft();
                                                                     Intrinsics.checkNotNullExpressionValue(var146, "{\n    this.coerceLeft()\n  }");
                                                                  } else {
                                                                     File it = (File)$this$andThenKt$iv.getRight();
                                                                     int $i$a$$andThenKt$Bes2Bui330FlashAdapter$programComponent$result$6 = 0;
                                                                     var146 = this.handleDriveStepResult(
                                                                        this.copyFirmware(data, it), Bes2Bui330FlashAdapter.Step.COPY_FIRMWARE
                                                                     );
                                                                  }

                                                                  $this$andThenKt$iv = var146;
                                                                  $i$f$andThenKt = 0;
                                                                  if ($this$andThenKt$iv.isLeft()) {
                                                                     var146 = $this$andThenKt$iv.coerceLeft();
                                                                     Intrinsics.checkNotNullExpressionValue(var146, "{\n    this.coerceLeft()\n  }");
                                                                     break label354;
                                                                  }

                                                                  File it = (File)$this$andThenKt$iv.getRight();
                                                                  int $i$a$$andThenKt$Bes2Bui330FlashAdapter$programComponent$result$7 = 0;
                                                                  Either var151 = this.exitMassStorageMode(it);
                                                                  Bes2Bui330FlashAdapter.Step var162 = Bes2Bui330FlashAdapter.Step.EXIT_MASS_STORAGE_MODE;
                                                                  $continuation.L$0 = this;
                                                                  $continuation.L$1 = data;
                                                                  $continuation.L$2 = autoplay;
                                                                  $continuation.L$3 = null;
                                                                  $continuation.label = 10;
                                                                  // REKONSTRUIERT aus Bytecode: der checkcast auf Either
                                                                  // steht im Original NACH dem Vergleich mit
                                                                  // COROUTINE_SUSPENDED (1552: invokespecial
                                                                  // handleUnitStepResult; 1555: dup; 1556: aload 14;
                                                                  // 1558: if_acmpne 1605; ... 1605: checkcast Either).
                                                                  Object var10109 = this.handleUnitStepResult(var151, var162, $continuation);
                                                                  if (var10109 == var14) {
                                                                     return var14;
                                                                  }

                                                                  var146 = (Either)var10109;
                                                               }

                                                               var146 = var146;
                                                            }

                                                            Either $this$andThenKt$iv = var146;
                                                            int $i$f$andThenKt = 0;
                                                            if ($this$andThenKt$iv.isLeft()) {
                                                               var146 = $this$andThenKt$iv.coerceLeft();
                                                               Intrinsics.checkNotNullExpressionValue(var146, "{\n    this.coerceLeft()\n  }");
                                                               break label352;
                                                            }

                                                            Unit var135 = (Unit)$this$andThenKt$iv.getRight();
                                                            int $i$a$$andThenKt$Bes2Bui330FlashAdapter$programComponent$result$8 = 0;
                                                            var10 = this;
                                                            $continuation.L$0 = this;
                                                            $continuation.L$1 = data;
                                                            $continuation.L$2 = autoplay;
                                                            $continuation.L$3 = var10;
                                                            $continuation.label = 11;
                                                            // REKONSTRUIERT aus Bytecode: der checkcast auf Either
                                                            // steht im Original NACH dem Vergleich mit
                                                            // COROUTINE_SUSPENDED (1688: invokespecial
                                                            // waitForBootloaderMode; 1691: dup; 1692: aload 14;
                                                            // 1694: if_acmpne 1754; ... 1754: checkcast Either).
                                                            Object var10110 = this.waitForBootloaderMode($continuation);
                                                            if (var10110 == var14) {
                                                               return var14;
                                                            }

                                                            var146 = (Either)var10110;
                                                         }

                                                         Either var152 = var146;
                                                         Bes2Bui330FlashAdapter.Step var163 = Bes2Bui330FlashAdapter.Step.RECONNECT_AFTER_MASS_STORAGE_MODE;
                                                         $continuation.L$0 = this;
                                                         $continuation.L$1 = data;
                                                         $continuation.L$2 = autoplay;
                                                         $continuation.L$3 = null;
                                                         $continuation.label = 12;
                                                         // REKONSTRUIERT aus Bytecode: der checkcast auf Either
                                                         // steht im Original NACH dem Vergleich mit
                                                         // COROUTINE_SUSPENDED (1794: invokespecial
                                                         // handleUnitStepResult; 1797: dup; 1798: aload 14;
                                                         // 1800: if_acmpne 1847; ... 1847: checkcast Either).
                                                         Object var10111 = var10.handleUnitStepResult(var152, var163, $continuation);
                                                         if (var10111 == var14) {
                                                            return var14;
                                                         }

                                                         var146 = (Either)var10111;
                                                      }

                                                      var146 = var146;
                                                   }

                                                   Either $this$andThenKt$iv = var146;
                                                   int $i$f$andThenKt = 0;
                                                   if ($this$andThenKt$iv.isLeft()) {
                                                      var146 = $this$andThenKt$iv.coerceLeft();
                                                      Intrinsics.checkNotNullExpressionValue(var146, "{\n    this.coerceLeft()\n  }");
                                                      break label350;
                                                   }

                                                   Unit var137 = (Unit)$this$andThenKt$iv.getRight();
                                                   int $i$a$$andThenKt$Bes2Bui330FlashAdapter$programComponent$result$9 = 0;
                                                   var10 = this;
                                                   $continuation.L$0 = this;
                                                   $continuation.L$1 = data;
                                                   $continuation.L$2 = autoplay;
                                                   $continuation.L$3 = var10;
                                                   $continuation.label = 13;
                                                   // REKONSTRUIERT aus Bytecode: der checkcast auf Either
                                                   // steht im Original NACH dem Vergleich mit
                                                   // COROUTINE_SUSPENDED (1930: invokespecial
                                                   // waitForStartOfInternalRoutine; 1933: dup; 1934: aload 14;
                                                   // 1936: if_acmpne 1993; ... 1996: checkcast Either).
                                                   Object var10112 = this.waitForStartOfInternalRoutine($continuation);
                                                   if (var10112 == var14) {
                                                      return var14;
                                                   }

                                                   var146 = (Either)var10112;
                                                }

                                                Either var153 = var146;
                                                Bes2Bui330FlashAdapter.Step var164 = Bes2Bui330FlashAdapter.Step.START_INTERNAL_ROUTINE;
                                                $continuation.L$0 = this;
                                                $continuation.L$1 = data;
                                                $continuation.L$2 = autoplay;
                                                $continuation.L$3 = null;
                                                $continuation.label = 14;
                                                // REKONSTRUIERT aus Bytecode: der checkcast auf Either
                                                // steht im Original NACH dem Vergleich mit
                                                // COROUTINE_SUSPENDED (2036: invokespecial
                                                // handleUnitStepResult; 2039: dup; 2040: aload 14;
                                                // 2042: if_acmpne 2089; ... 2089: checkcast Either).
                                                Object var10113 = var10.handleUnitStepResult(var153, var164, $continuation);
                                                if (var10113 == var14) {
                                                   return var14;
                                                }

                                                var146 = (Either)var10113;
                                             }

                                             var146 = var146;
                                          }

                                          Either $this$andThenKt$iv = var146;
                                          int $i$f$andThenKt = 0;
                                          if ($this$andThenKt$iv.isLeft()) {
                                             var146 = $this$andThenKt$iv.coerceLeft();
                                             Intrinsics.checkNotNullExpressionValue(var146, "{\n    this.coerceLeft()\n  }");
                                             break label348;
                                          }

                                          Unit var139 = (Unit)$this$andThenKt$iv.getRight();
                                          int $i$a$$andThenKt$Bes2Bui330FlashAdapter$programComponent$result$10 = 0;
                                          var10 = this;
                                          $continuation.L$0 = this;
                                          $continuation.L$1 = data;
                                          $continuation.L$2 = autoplay;
                                          $continuation.L$3 = var10;
                                          $continuation.label = 15;
                                          // REKONSTRUIERT aus Bytecode: der checkcast auf Either steht
                                          // im Original NACH dem Vergleich mit COROUTINE_SUSPENDED
                                          // (2174: invokespecial waitForEndOfInternalRoutine; 2177: dup;
                                          // 2178: aload 14; 2180: if_acmpne 2237; ... 2240: checkcast Either).
                                          Object var10114 = this.waitForEndOfInternalRoutine(40, $continuation);
                                          if (var10114 == var14) {
                                             return var14;
                                          }

                                          var146 = (Either)var10114;
                                       }

                                       Either var154 = var146;
                                       Bes2Bui330FlashAdapter.Step var165 = Bes2Bui330FlashAdapter.Step.PROCESS_INTERNAL_ROUTINE;
                                       $continuation.L$0 = this;
                                       $continuation.L$1 = data;
                                       $continuation.L$2 = autoplay;
                                       $continuation.L$3 = null;
                                       $continuation.label = 16;
                                       // REKONSTRUIERT aus Bytecode: der checkcast auf Either steht
                                       // im Original NACH dem Vergleich mit COROUTINE_SUSPENDED
                                       // (2280: invokespecial handleUnitStepResult; 2283: dup;
                                       // 2284: aload 14; 2286: if_acmpne 2333; ... 2333: checkcast Either).
                                       Object var10115 = var10.handleUnitStepResult(var154, var165, $continuation);
                                       if (var10115 == var14) {
                                          return var14;
                                       }

                                       var146 = (Either)var10115;
                                    }

                                    var146 = var146;
                                 }

                                 Either $this$andThenKt$iv = var146;
                                 int $i$f$andThenKt = 0;
                                 if ($this$andThenKt$iv.isLeft()) {
                                    var146 = $this$andThenKt$iv.coerceLeft();
                                    Intrinsics.checkNotNullExpressionValue(var146, "{\n    this.coerceLeft()\n  }");
                                    break label346;
                                 }

                                 Unit var141 = (Unit)$this$andThenKt$iv.getRight();
                                 int $i$a$$andThenKt$Bes2Bui330FlashAdapter$programComponent$result$11 = 0;
                                 var10 = this;
                                 $continuation.L$0 = this;
                                 $continuation.L$1 = data;
                                 $continuation.L$2 = autoplay;
                                 $continuation.L$3 = var10;
                                 $continuation.label = 17;
                                 // REKONSTRUIERT aus Bytecode: der checkcast auf Either steht im
                                 // Original NACH dem Vergleich mit COROUTINE_SUSPENDED (2416:
                                 // invokespecial waitForApplicationMode; 2419: dup; 2420: aload 14;
                                 // 2422: if_acmpne 2479; ... 2482: checkcast Either).
                                 Object var10116 = this.waitForApplicationMode($continuation);
                                 if (var10116 == var14) {
                                    return var14;
                                 }

                                 var146 = (Either)var10116;
                              }

                              Either var155 = var146;
                              Bes2Bui330FlashAdapter.Step var166 = Bes2Bui330FlashAdapter.Step.RECONNECT_AFTER_INTERNAL_ROUTINE;
                              $continuation.L$0 = this;
                              $continuation.L$1 = data;
                              $continuation.L$2 = autoplay;
                              $continuation.L$3 = null;
                              $continuation.label = 18;
                              // REKONSTRUIERT aus Bytecode: der checkcast auf Either steht im
                              // Original NACH dem Vergleich mit COROUTINE_SUSPENDED (2522:
                              // invokespecial handleUnitStepResult; 2525: dup; 2526: aload 14;
                              // 2528: if_acmpne 2575; ... 2575: checkcast Either).
                              Object var10117 = var10.handleUnitStepResult(var155, var166, $continuation);
                              if (var10117 == var14) {
                                 return var14;
                              }

                              var146 = (Either)var10117;
                           }

                           var146 = var146;
                        }

                        Either $this$andThenKt$iv = var146;
                        int $i$f$andThenKt = 0;
                        if ($this$andThenKt$iv.isLeft()) {
                           var146 = $this$andThenKt$iv.coerceLeft();
                           Intrinsics.checkNotNullExpressionValue(var146, "{\n    this.coerceLeft()\n  }");
                           break label344;
                        }

                        Unit var143 = (Unit)$this$andThenKt$iv.getRight();
                        int $i$a$$andThenKt$Bes2Bui330FlashAdapter$programComponent$result$12 = 0;
                        var10 = this;
                        $continuation.L$0 = this;
                        $continuation.L$1 = data;
                        $continuation.L$2 = autoplay;
                        $continuation.L$3 = var10;
                        $continuation.label = 19;
                        // REKONSTRUIERT aus Bytecode: der checkcast auf Either steht im
                        // Original NACH dem Vergleich mit COROUTINE_SUSPENDED (2658:
                        // invokespecial startExtendedSession; 2661: dup; 2662: aload 14;
                        // 2664: if_acmpne 2721; ... 2724: checkcast Either).
                        Object var10118 = this.startExtendedSession($continuation);
                        if (var10118 == var14) {
                           return var14;
                        }

                        var146 = (Either)var10118;
                     }

                     Either var156 = var146;
                     Bes2Bui330FlashAdapter.Step var167 = Bes2Bui330FlashAdapter.Step.START_EXTENDED_SESSION;
                     $continuation.L$0 = this;
                     $continuation.L$1 = data;
                     $continuation.L$2 = autoplay;
                     $continuation.L$3 = null;
                     $continuation.label = 20;
                     // REKONSTRUIERT aus Bytecode: der checkcast auf Either steht im Original
                     // NACH dem Vergleich mit COROUTINE_SUSPENDED (2764: invokespecial
                     // handleUnitStepResult; 2767: dup; 2768: aload 14; 2770: if_acmpne 2817;
                     // ... 2817: checkcast Either).
                     Object var10119 = var10.handleUnitStepResult(var156, var167, $continuation);
                     if (var10119 == var14) {
                        return var14;
                     }

                     var146 = (Either)var10119;
                  }

                  var146 = var146;
               }

               Either $this$andThenKt$iv = var146;
               int $i$f$andThenKt = 0;
               if ($this$andThenKt$iv.isLeft()) {
                  var146 = $this$andThenKt$iv.coerceLeft();
                  Intrinsics.checkNotNullExpressionValue(var146, "{\n    this.coerceLeft()\n  }");
                  break label342;
               }

               Unit var145 = (Unit)$this$andThenKt$iv.getRight();
               int $i$a$$andThenKt$Bes2Bui330FlashAdapter$programComponent$result$13 = 0;
               var10 = this;
               Semver var157 = data.getAppData().getVersion();
               $continuation.L$0 = autoplay;
               $continuation.L$1 = var10;
               $continuation.L$2 = null;
               $continuation.L$3 = null;
               $continuation.label = 21;
               // REKONSTRUIERT aus Bytecode: der checkcast auf Either steht im Original NACH
               // dem Vergleich mit COROUTINE_SUSPENDED (2907: invokespecial
               // checkFirmwareVersion; 2910: dup; 2911: aload 14; 2913: if_acmpne 2955;
               // ... 2955: checkcast Either).
               Object var10120 = this.checkFirmwareVersion(var157, $continuation);
               if (var10120 == var14) {
                  return var14;
               }

               var146 = (Either)var10120;
            }

            Either var158 = var146;
            Bes2Bui330FlashAdapter.Step var168 = Bes2Bui330FlashAdapter.Step.CHECK_FIRMWARE_VERSION;
            $continuation.L$0 = autoplay;
            $continuation.L$1 = null;
            $continuation.label = 22;
            // REKONSTRUIERT aus Bytecode: der checkcast auf Either steht im Original NACH
            // dem Vergleich mit COROUTINE_SUSPENDED (2983: invokespecial
            // handleUnitStepResult; 2986: dup; 2987: aload 14; 2989: if_acmpne 3018;
            // ... 3018: checkcast Either).
            Object var10121 = var10.handleUnitStepResult(var158, var168, $continuation);
            if (var10121 == var14) {
               return var14;
            }

            var146 = (Either)var10121;
         }

         var146 = var146;
      }

      Either result = var146;
      ControlProcess.enableAutoPlay(autoplay);
      return result;
   }

   private final Object waitForEndOfInternalRoutine(int progressRange, Continuation<? super Either<ErrorResult, Unit>> var2) {
      Bes2Bui330FlashAdapter.waitForEndOfInternalRoutine$1 $continuation;
      label24: {
         if (var2 instanceof Bes2Bui330FlashAdapter.waitForEndOfInternalRoutine$1) {
            $continuation = (Bes2Bui330FlashAdapter.waitForEndOfInternalRoutine$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label24;
            }
         }

         $continuation = new Bes2Bui330FlashAdapter.waitForEndOfInternalRoutine$1(this, var2);
      }

      Object $result = $continuation.result;
      Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            long var7 = this.getSettings().get(Setting.Bes2Bui330FlashFinishProcessTimeout).longValue();
            Function2 var10001 = new Bes2Bui330FlashAdapter.waitForEndOfInternalRoutine$result$1(this, progressRange, null);
            $continuation.label = 1;
            var10000 = TimeoutKt.withTimeoutOrNull(var7, var10001, $continuation);
            if (var10000 == var6) {
               return var6;
            }
            break;
         case 1:
            ResultKt.throwOnFailure($result);
            var10000 = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Either result = (Either)var10000;
      Either var8 = result;
      if (result == null) {
         var8 = Either.left(new ErrorMessage("BUI330 update: Timeout waiting for internal routine to finish"));
         Intrinsics.checkNotNullExpressionValue(var8, "left(\n      ErrorResult.\u2026rnal routine to finish\"))");
      }

      return var8;
   }

   private final Object readFlashProgressWithRestartOnFailure(Continuation<? super Either<ErrorResult, Bes2Bui330FlashState>> var1) {
      Bes2Bui330FlashAdapter.readFlashProgressWithRestartOnFailure$1 $continuation;
      label36: {
         if (var1 instanceof Bes2Bui330FlashAdapter.readFlashProgressWithRestartOnFailure$1) {
            $continuation = (Bes2Bui330FlashAdapter.readFlashProgressWithRestartOnFailure$1)var1;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label36;
            }
         }

         $continuation = new Bes2Bui330FlashAdapter.readFlashProgressWithRestartOnFailure$1(this, var1);
      }

      Object $result = $continuation.result;
      Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            Bes2GatewayPriorityView var6 = this.getGateway();
            Bes2UdsDataPoint.IReadable var10001 = this.getBase().getBui330FlashState();
            $continuation.L$0 = this;
            $continuation.label = 1;
            var10000 = var6.readPriority(var10001, $continuation);
            if (var10000 == var5) {
               return var5;
            }
            break;
         case 1:

            ResultKt.throwOnFailure($result);
            var10000 = $result;
            break;
         case 2:
            Either stateResult = (Either)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            return stateResult;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Either stateResult = (Either)var10000;
      if (stateResult.isLeft()) {
         $continuation.L$0 = stateResult;
         $continuation.label = 2;
         if (this.handleReadFlashStateNegativeResponse($continuation) == var5) {
            return var5;
         }
      }

      return stateResult;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private final Object prepareProgrammingAndCheckPreconditions(Continuation<? super Either<ErrorResult, Unit>> var1) {
      Bes2Bui330FlashAdapter.prepareProgrammingAndCheckPreconditions$1 $continuation;
      label66: {
         if (var1 instanceof Bes2Bui330FlashAdapter.prepareProgrammingAndCheckPreconditions$1) {
            $continuation = (Bes2Bui330FlashAdapter.prepareProgrammingAndCheckPreconditions$1)var1;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label66;
            }
         }

         $continuation = new Bes2Bui330FlashAdapter.prepareProgrammingAndCheckPreconditions$1(this, var1);
      }

      long timeoutMillis;
      Either result;
      Object var10;
      label69: {
         Object $result = $continuation.result;
         var10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Object var16;
         switch ($continuation.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Bes2GatewayPriorityView var17 = this.getGateway();
               Bes2UdsDataPoint.ICallable var10001 = this.getBase().getPrepareProgramming();
               Unit var10002 = Unit.INSTANCE;
               $continuation.L$0 = this;
               $continuation.label = 1;
               var16 = var17.callPriority(var10001, var10002, $continuation);
               if (var16 == var10) {
                  return var10;
               }
               break;
            case 1:

               ResultKt.throwOnFailure($result);
               var16 = $result;
               break;
            case 2: {
               int $i$f$andThenKt = 0;
               int $i$a$$andThenKt$Bes2Bui330FlashAdapter$prepareProgrammingAndCheckPreconditions$2 = 0;
               timeoutMillis = $continuation.J$0;

               ResultKt.throwOnFailure($result);
               result = (Either)$result;
               if (result.isRight()) {
                  return result;
               }

               long var10000 = this.getSettings().get(Setting.Bes2FlashRequestRepetitionDelay).longValue();
               $continuation.L$0 = this;
               $continuation.L$1 = result;
               $continuation.J$0 = timeoutMillis;
               $continuation.label = 3;
               if (DelayKt.delay(var10000, $continuation) == var10) {
                  return var10;
               }
               break label69;
            }
            case 3: {
               int $i$f$andThenKt = 0;
               int $i$a$$andThenKt$Bes2Bui330FlashAdapter$prepareProgrammingAndCheckPreconditions$2 = 0;
               timeoutMillis = $continuation.J$0;
               result = (Either)$continuation.L$1;

               ResultKt.throwOnFailure($result);
               break label69;
            }
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         Either $this$andThenKt$iv = (Either)var16;
         int $i$f$andThenKt = 0;
         if ($this$andThenKt$iv.isLeft()) {
            Either var15 = $this$andThenKt$iv.coerceLeft();
            Intrinsics.checkNotNullExpressionValue(var15, "{\n    this.coerceLeft()\n  }");
            return var15;
         }

         Unit var18 = (Unit)$this$andThenKt$iv.getRight();
         int $i$a$$andThenKt$Bes2Bui330FlashAdapter$prepareProgrammingAndCheckPreconditions$2 = 0;
         timeoutMillis = System.currentTimeMillis() + this.getSettings().get(Setting.Bes2Bui330FlashPreconditionCheckTimeout).longValue();
         Either var19 = Either.right(Unit.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(var19, "right(Unit)");
         result = var19;
      }

      while (System.currentTimeMillis() <= timeoutMillis) {
         Bes2GatewayPriorityView var20 = this.getGateway();
         Bes2UdsDataPoint.ICallable var23 = this.getBase().getCheckProgrammingPreconditions();
         Unit var24 = Unit.INSTANCE;
         $continuation.L$0 = this;
         $continuation.L$1 = null;
         $continuation.J$0 = timeoutMillis;
         $continuation.label = 2;
         Object var21 = var20.callPriority(var23, var24, $continuation);
         if (var21 == var10) {
            return var10;
         }

         result = (Either)var21;
         if (result.isRight()) {
            return result;
         }

         long var22 = this.getSettings().get(Setting.Bes2FlashRequestRepetitionDelay).longValue();
         $continuation.L$0 = this;
         $continuation.L$1 = result;
         $continuation.J$0 = timeoutMillis;
         $continuation.label = 3;
         if (DelayKt.delay(var22, $continuation) == var10) {
            return var10;
         }
      }

      return result;
   }

   private final Object handleReadFlashStateNegativeResponse(Continuation<? super Unit> var1) {
      Bes2Bui330FlashAdapter.handleReadFlashStateNegativeResponse$1 $continuation;
      label37: {
         if (var1 instanceof Bes2Bui330FlashAdapter.handleReadFlashStateNegativeResponse$1) {
            $continuation = (Bes2Bui330FlashAdapter.handleReadFlashStateNegativeResponse$1)var1;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label37;
            }
         }

         $continuation = new Bes2Bui330FlashAdapter.handleReadFlashStateNegativeResponse$1(this, var1);
      }

      BuiDevice device;
      Object var8;
      label47: {
         Object $result = $continuation.result;
         Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         label28:
         switch ($continuation.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               device = this.bikeAdapter.getConnectedBui().getValue();
               switch (Bes2Bui330FlashAdapter.WhenMappings.$EnumSwitchMapping$0[device.ordinal()]) {
                  case 1:
                     Bes2GatewayPriorityView var10 = this.getGateway();
                     Bes2UdsDataPoint.ICallable var11 = this.getBase().getEnterSession();
                     UdsSession var12 = UdsSession.EXTENDED_SESSION;
                     $continuation.L$0 = device;
                     $continuation.label = 1;
                     var8 = var10.callPriority(var11, var12, $continuation);
                     if (var8 == var6) {
                        return var6;
                     }
                     break label47;
                  case 2:
                     Bes2GatewayPriorityView var9 = this.getGateway();
                     Bes2UdsDataPoint.ICallable var10001 = this.getBase().getEnterSession();
                     UdsSession var10002 = UdsSession.PROGRAMMING_SESSION;
                     $continuation.L$0 = device;
                     $continuation.label = 2;
                     var8 = var9.callPriority(var10001, var10002, $continuation);
                     if (var8 == var6) {
                        return var6;
                     }
                     break label28;
                  default:
                     return Unit.INSTANCE;
               }
            case 1:
               device = (BuiDevice)$continuation.L$0;
               ResultKt.throwOnFailure($result);
               var8 = $result;
               break label47;
            case 2:
               device = (BuiDevice)$continuation.L$0;
               ResultKt.throwOnFailure($result);
               var8 = $result;
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         Either result = (Either)var8;
         LOGGER.debug("BUI330 update: Start programming session for {} with result {}", device, result);
         return Unit.INSTANCE;
      }

      Either result = (Either)var8;
      LOGGER.debug("BUI330 update: Start extended session for {} with result {}", device, result);
      return Unit.INSTANCE;
   }

   private final void publishProgressOfInternalRoutine(Bes2Bui330FlashState state, int progressAtRoutineStart, int progressRange) {
      LOGGER.info("BUI330 update: Progress of internal routine: {}%", state.getProgress());
      this.get_progress().setValue(progressAtRoutineStart + state.getProgress() * progressRange / 100);
   }

   private final Object enterMassStorageMode(Continuation<? super Either<ErrorResult, File>> var1) {
      Bes2Bui330FlashAdapter.enterMassStorageMode$1 $continuation;
      label41: {
         if (var1 instanceof Bes2Bui330FlashAdapter.enterMassStorageMode$1) {
            $continuation = (Bes2Bui330FlashAdapter.enterMassStorageMode$1)var1;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label41;
            }
         }

         $continuation = new Bes2Bui330FlashAdapter.enterMassStorageMode$1(this, var1);
      }

      Object $result = $continuation.result;
      Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      File[] connectedDrives;
      Object var11;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            LOGGER.info("BUI330 update: Start mass storage mode");
            connectedDrives = File.listRoots();
            LOGGER.info("BUI330 update: Connected drives before entering mass storage mode {}", connectedDrives);
            if (connectedDrives == null) {
               Either var14 = Either.left(new ErrorMessage("BUI330 update: Drives could not be determined"));
               Intrinsics.checkNotNullExpressionValue(var14, "left(ErrorResult.ErrorMe\u2026ould not be determined\"))");
               return var14;
            }

            $continuation.L$0 = this;
            $continuation.L$1 = connectedDrives;
            $continuation.label = 1;
            var11 = this.startMassStorageMode($continuation);
            if (var11 == var8) {
               return var8;
            }
            break;
         case 1:
            connectedDrives = (File[])$continuation.L$1;

            ResultKt.throwOnFailure($result);
            var11 = $result;
            break;
         case 2:
            int $i$f$andThenKt = 0;
            int $i$a$$andThenKt$Bes2Bui330FlashAdapter$enterMassStorageMode$2 = 0;
            ResultKt.throwOnFailure($result);
            return (Either)$result;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Either $this$andThenKt$iv = (Either)var11;
      int $i$f$andThenKt = 0;
      if ($this$andThenKt$iv.isLeft()) {
         Either var13 = $this$andThenKt$iv.coerceLeft();
         Intrinsics.checkNotNullExpressionValue(var13, "{\n    this.coerceLeft()\n  }");
         return var13;
      } else {
         Unit var12 = (Unit)$this$andThenKt$iv.getRight();
         int $i$a$$andThenKt$Bes2Bui330FlashAdapter$enterMassStorageMode$2 = 0;
         Intrinsics.checkNotNullExpressionValue(connectedDrives, "connectedDrives");
         List var10001 = ArraysKt.toList(connectedDrives);
         $continuation.L$0 = null;
         $continuation.L$1 = null;
         $continuation.label = 2;
         Object var10000 = this.findMassStorageDrive(var10001, $continuation);
         return var10000 == var8 ? var8 : (Either)var10000;
      }
   }

   private final Object startMassStorageMode(Continuation<? super Either<ErrorResult, Unit>> var1) {
      Bes2Bui330FlashAdapter.startMassStorageMode$1 $continuation;
      label26: {
         if (var1 instanceof Bes2Bui330FlashAdapter.startMassStorageMode$1) {
            $continuation = (Bes2Bui330FlashAdapter.startMassStorageMode$1)var1;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label26;
            }
         }

         $continuation = new Bes2Bui330FlashAdapter.startMassStorageMode$1(this, var1);
      }

      Object $result = $continuation.result;
      Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            Bes2GatewayPriorityView var6 = this.getGateway();
            Bes2UdsDataPoint.ICallable var10001 = this.getBase().getBui330StartMassStorageMode();
            Unit var10002 = Unit.INSTANCE;
            $continuation.label = 1;
            var10000 = var6.callPriority(var10001, var10002, $continuation);
            if (var10000 == var5) {
               return var5;
            }
            break;
         case 1:
            ResultKt.throwOnFailure($result);
            var10000 = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Either result = ((Either)var10000).observeLeft(lp$0 -> Bes2Bui330FlashAdapter.startMassStorageMode$lambda$15((com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0));
      if (result.isLeft() && result.getLeft() instanceof TransmissionTimeout) {
         Either var7 = Either.right(Unit.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(var7, "right(Unit)");
         return var7;
      } else {
         Intrinsics.checkNotNullExpressionValue(result, "result");
         return result;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private final Object findMassStorageDrive(List<? extends File> previousDrives, Continuation<? super Either<ErrorResult, File>> var2) {
      Bes2Bui330FlashAdapter.findMassStorageDrive$1 $continuation;
      label57: {
         if (var2 instanceof Bes2Bui330FlashAdapter.findMassStorageDrive$1) {
            $continuation = (Bes2Bui330FlashAdapter.findMassStorageDrive$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label57;
            }
         }

         $continuation = new Bes2Bui330FlashAdapter.findMassStorageDrive$1(this, var2);
      }

      Object $result = $continuation.result;
      Object var18 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      long delayMs;
      long n;
      long var9;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            long timeoutMs = this.getSettings().get(Setting.Bes2Bui330FlashMassStorageTimeout).longValue();
            delayMs = this.getSettings().get(Setting.Bes2FlashRequestRepetitionDelay).longValue();
            n = 0L;
            var9 = timeoutMs / delayMs;
            if (n >= var9) {
               Either var20 = Either.left(new ErrorMessage("BUI330 update: Mass storage drive not found"));
               Intrinsics.checkNotNullExpressionValue(var20, "left(ErrorResult.ErrorMe\u2026torage drive not found\"))");
               return var20;
            }

            $continuation.L$0 = previousDrives;
            $continuation.J$0 = delayMs;
            $continuation.J$1 = n;
            $continuation.J$2 = var9;
            $continuation.label = 1;
            if (DelayKt.delay(delayMs, $continuation) == var18) {
               return var18;
            }
            break;
         case 1:
            var9 = $continuation.J$2;
            n = $continuation.J$1;
            delayMs = $continuation.J$0;
            previousDrives = (List)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      do {
         File[] currentDrives = File.listRoots();
         if (currentDrives == null) {
            n++;
         } else {
            File[] var12 = currentDrives;
            int var13 = 0;

            for (int var14 = var12.length; var13 < var14; var13++) {
               File drive = var12[var13];
               if (!previousDrives.contains(drive)) {
                  LOGGER.info("BUI330 update: Mass storage drive {} found", drive);
                  Either var10000 = Either.right(drive);
                  Intrinsics.checkNotNullExpressionValue(var10000, "right(drive)");
                  return var10000;
               }
            }

            n++;
         }

         if (n >= var9) {
            Either var19 = Either.left(new ErrorMessage("BUI330 update: Mass storage drive not found"));
            Intrinsics.checkNotNullExpressionValue(var19, "left(ErrorResult.ErrorMe\u2026torage drive not found\"))");
            return var19;
         }

         $continuation.L$0 = previousDrives;
         $continuation.J$0 = delayMs;
         $continuation.J$1 = n;
         $continuation.J$2 = var9;
         $continuation.label = 1;
      } while (DelayKt.delay(delayMs, $continuation) != var18);

      return var18;
   }

   private final Either<ErrorResult, File> formatMassStorageDrive(File drive) {
      LOGGER.info("BUI330 update: Format mass storage drive {}", drive);
      Either var10000 = ControlProcess.formatDrive(drive.getAbsolutePath()).mapRight(lp$0 -> Bes2Bui330FlashAdapter.formatMassStorageDrive$lambda$16(drive, (kotlin.Unit)lp$0));
      Intrinsics.checkNotNullExpressionValue(var10000, "formatDrive(drive.absolutePath).mapRight { drive }");
      return var10000;
   }

   private final Either<ErrorResult, File> copyFirmware(Bes2FlashData data, File drive) {
      File source;
      try {
         source = Files.createTempFile("bui330", "tar").toFile();
      } catch (java.io.IOException e) {
         // Kotlin kennt keine geprüften Ausnahmen: IOException unverändert weiterwerfen
         throw Bes2Bui330FlashAdapter.<RuntimeException>sneakyThrow$(e);
      }
      Intrinsics.checkNotNullExpressionValue(source, "source");
      FilesKt.writeBytes(source, data.getAppData().getBlocks().get(0).getData());
      File target = new File(drive.getAbsolutePath() + File.separator + "firmware.tar");
      LOGGER.info("BUI330 update: Copy firmware file from {} to {}", source, target);

      try {
         var ex = new FileInputStream(source);
         Throwable var6 = null;

         try {
            FileInputStream fis = ex;
            int $i$a$$use$Bes2Bui330FlashAdapter$copyFirmware$1 = 0;
            var var9 = new FileOutputStream(target);
            Throwable var10 = null;

            try {
               FileOutputStream fos = var9;
               int $i$a$$use$Bes2Bui330FlashAdapter$copyFirmware$1$1 = 0;
               long fileSize = source.length();
               int packetSize = (int)fileSize / 40;
               long bytesCopied = 0L;
               int r = 0;
               byte[] b = new byte[packetSize];

               while (true) {
                  int percentageCopied = fis.read(b);
                  int it = percentageCopied;
                  int $i$a$$also$Bes2Bui330FlashAdapter$copyFirmware$1$1$1 = 0;
                  r = it;
                  if (percentageCopied == -1) {
                     fos.flush();
                     Unit var52 = Unit.INSTANCE;
                     break;
                  }

                  fos.write(b, 0, r);
                  bytesCopied += r;
                  percentageCopied = (int)(bytesCopied * 100 / fileSize);
                  LOGGER.info("BUI330 update: Copy firmware file {}%", percentageCopied);
                  MutableStateFlow var55 = this.get_progress();
                  $i$a$$also$Bes2Bui330FlashAdapter$copyFirmware$1$1$1 = ((Number)var55.getValue()).intValue();
                  var55.setValue($i$a$$also$Bes2Bui330FlashAdapter$copyFirmware$1$1$1 + 1);
               }
            } catch (Throwable var44) {
               var10 = var44;
               throw var44;
            } finally {
               CloseableKt.closeFinally(var9, var10);
            }

            Unit var51 = Unit.INSTANCE;
         } catch (Throwable var46) {
            var6 = var46;
            throw var46;
         } finally {
            CloseableKt.closeFinally(ex, var6);
         }
      } catch (FileNotFoundException ex) {
         Either var57 = Either.left(new ExceptionThrown(ex));
         Intrinsics.checkNotNullExpressionValue(var57, "left(ErrorResult.ExceptionThrown(ex))");
         return var57;
      } catch (IOException ex) {
         Either var10000 = Either.left(new ExceptionThrown(ex));
         Intrinsics.checkNotNullExpressionValue(var10000, "left(ErrorResult.ExceptionThrown(ex))");
         return var10000;
      } finally {
         source.delete();
      }

      Either var58 = Either.right(drive);
      Intrinsics.checkNotNullExpressionValue(var58, "right(drive)");
      return var58;
   }

   private final Either<ErrorResult, Unit> exitMassStorageMode(File drive) {
      LOGGER.info("BUI330 update: Eject mass storage drive {}", drive.getAbsolutePath());
      Either var10000 = ControlProcess.ejectDrive(drive.getAbsolutePath());
      Intrinsics.checkNotNullExpressionValue(var10000, "ejectDrive(drive.absolutePath)");
      return var10000;
   }

   private final Object waitForBootloaderMode(Continuation<? super Either<ErrorResult, Unit>> $completion) {
      return this.waitForDevice(BuiDevice.BUI330_FBL, this.getSettings().get(Setting.Bes2Bui330FlashMassStorageExitTimeout).longValue(), $completion);
   }

   private final Object waitForApplicationMode(Continuation<? super Either<ErrorResult, Unit>> $completion) {
      return this.waitForDevice(BuiDevice.BUI330_APP, this.getSettings().get(Setting.Bes2Bui330FlashMassStorageExitTimeout).longValue(), $completion);
   }

   private final Object waitForDevice(BuiDevice device, long timeout, Continuation<? super Either<ErrorResult, Unit>> var4) {
      Bes2Bui330FlashAdapter.waitForDevice$1 $continuation;
      label25: {
         if (var4 instanceof Bes2Bui330FlashAdapter.waitForDevice$1) {
            $continuation = (Bes2Bui330FlashAdapter.waitForDevice$1)var4;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label25;
            }
         }

         $continuation = new Bes2Bui330FlashAdapter.waitForDevice$1(this, var4);
      }

      Object $result = $continuation.result;
      Object var9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            Function2 var10001 = new Bes2Bui330FlashAdapter.waitForDevice$result$1(this, device, null);
            $continuation.label = 1;
            var10000 = TimeoutKt.withTimeoutOrNull(timeout, var10001, $continuation);
            if (var10000 == var9) {
               return var9;
            }
            break;
         case 1:
            ResultKt.throwOnFailure($result);
            var10000 = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Boolean result = (Boolean)var10000;
      Either var10;
      if (Intrinsics.areEqual(result, Boxing.boxBoolean(true))) {
         Either var6 = Either.right(Unit.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(var6, "right(Unit)");
         var10 = var6;
      } else {
         var10 = Either.left(new ErrorMessage("BUI330 update: Timeout waiting for device"));
         Intrinsics.checkNotNullExpressionValue(var10, "left(\n      ErrorResult.\u2026out waiting for device\"))");
      }

      return var10;
   }

   private final Object waitForStartOfInternalRoutine(Continuation<? super Either<ErrorResult, Unit>> var1) {
      Bes2Bui330FlashAdapter.waitForStartOfInternalRoutine$1 $continuation;
      label25: {
         if (var1 instanceof Bes2Bui330FlashAdapter.waitForStartOfInternalRoutine$1) {
            $continuation = (Bes2Bui330FlashAdapter.waitForStartOfInternalRoutine$1)var1;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label25;
            }
         }

         $continuation = new Bes2Bui330FlashAdapter.waitForStartOfInternalRoutine$1(this, var1);
      }

      Object $result = $continuation.result;
      Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            long var7 = this.getSettings().get(Setting.Bes2Bui330FlashStartProcessTimeout).longValue();
            Function2 var10001 = new Bes2Bui330FlashAdapter.waitForStartOfInternalRoutine$result$1(this, null);
            $continuation.label = 1;
            var10000 = TimeoutKt.withTimeoutOrNull(var7, var10001, $continuation);
            if (var10000 == var6) {
               return var6;
            }
            break;
         case 1:
            ResultKt.throwOnFailure($result);
            var10000 = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Boolean result = (Boolean)var10000;
      Either var8;
      if (Intrinsics.areEqual(result, Boxing.boxBoolean(true))) {
         Either var3 = Either.right(Unit.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(var3, "right(Unit)");
         var8 = var3;
      } else {
         var8 = Either.left(new ErrorMessage("BUI330 update: Timeout waiting for internal routine to start"));
         Intrinsics.checkNotNullExpressionValue(var8, "left(\n      ErrorResult.\u2026ernal routine to start\"))");
      }

      return var8;
   }

   private final Object startProgrammingSession(Continuation<? super Either<ErrorResult, Unit>> $completion) {
      return this.getGateway().callPriority(this.getBase().getEnterSession(), UdsSession.PROGRAMMING_SESSION, $completion);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private final Object startExtendedSession(Continuation<? super Either<ErrorResult, Unit>> var1) {
      Bes2Bui330FlashAdapter.startExtendedSession$1 $continuation;
      label52: {
         if (var1 instanceof Bes2Bui330FlashAdapter.startExtendedSession$1) {
            $continuation = (Bes2Bui330FlashAdapter.startExtendedSession$1)var1;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label52;
            }
         }

         $continuation = new Bes2Bui330FlashAdapter.startExtendedSession$1(this, var1);
      }

      Object $result = $continuation.result;
      Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      int n;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            n = 0;
            break;
         case 1:
            n = $continuation.I$0;

            ResultKt.throwOnFailure($result);
            if (((Either)$result).isRight()) {
               Either var8 = Either.right(Unit.INSTANCE);
               Intrinsics.checkNotNullExpressionValue(var8, "right(Unit)");
               return var8;
            }

            long var10000 = this.getSettings().get(Setting.Bes2FlashRequestRepetitionDelay).longValue();
            $continuation.L$0 = this;
            $continuation.I$0 = n;
            $continuation.label = 2;
            if (DelayKt.delay(var10000, $continuation) == var5) {
               return var5;
            }

            n++;
            break;
         case 2:
            n = $continuation.I$0;

            ResultKt.throwOnFailure($result);
            n++;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      while (n < 10) {
         Bes2GatewayPriorityView var9 = this.getGateway();
         Bes2UdsDataPoint.ICallable var10001 = this.getBase().getEnterSession();
         UdsSession var10002 = UdsSession.EXTENDED_SESSION;
         $continuation.L$0 = this;
         $continuation.I$0 = n;
         $continuation.label = 1;
         Object var10 = var9.callPriority(var10001, var10002, $continuation);
         if (var10 == var5) {
            return var5;
         }

         if (((Either)var10).isRight()) {
            Either var12 = Either.right(Unit.INSTANCE);
            Intrinsics.checkNotNullExpressionValue(var12, "right(Unit)");
            return var12;
         }

         long var11 = this.getSettings().get(Setting.Bes2FlashRequestRepetitionDelay).longValue();
         $continuation.L$0 = this;
         $continuation.I$0 = n;
         $continuation.label = 2;
         if (DelayKt.delay(var11, $continuation) == var5) {
            return var5;
         }

         n++;
      }

      Either var13 = Either.left(new ErrorMessage("BUI330 update: Start of extended session failed"));
      Intrinsics.checkNotNullExpressionValue(var13, "left(ErrorResult.ErrorMe\u2026xtended session failed\"))");
      return var13;
   }

   private final Object checkFirmwareVersion(Semver version, Continuation<? super Either<ErrorResult, Unit>> var2) {
      Bes2Bui330FlashAdapter.checkFirmwareVersion$1 $continuation;
      label29: {
         if (var2 instanceof Bes2Bui330FlashAdapter.checkFirmwareVersion$1) {
            $continuation = (Bes2Bui330FlashAdapter.checkFirmwareVersion$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label29;
            }
         }

         $continuation = new Bes2Bui330FlashAdapter.checkFirmwareVersion$1(this, var2);
      }

      Object $result = $continuation.result;
      Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Semver expected;
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            String versionResult = version.toString();
            Intrinsics.checkNotNullExpressionValue(versionResult, "version.toString()");
            expected = new Semver(KotlinBruecke.StringsKt_replace$default(versionResult, "+", ".", false, 4, null));
            Bes2GatewayPriorityView var9 = this.getGateway();
            Bes2UdsDataPoint.IReadable var10001 = this.getBase().getSoftwareVersion();
            $continuation.L$0 = expected;
            $continuation.label = 1;
            var10000 = var9.readPriority(var10001, $continuation);
            if (var10000 == var7) {
               return var7;
            }
            break;
         case 1:
            expected = (Semver)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            var10000 = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Either versionResult = ((Either)var10000).mapRight(lp$0 -> Bes2Bui330FlashAdapter.checkFirmwareVersion$lambda$20((com.vdurmont.semver4j.Semver)lp$0));
      Either var10;
      if (versionResult.isRight() && ((Semver)versionResult.getRight()).isEqualTo(expected)) {
         var10 = Either.right(Unit.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(var10, "{\n      Either.right(Unit)\n    }");
      } else {
         var10 = Either.left(new ErrorMessage("BUI330 update: Check of firmware version failed"));
         Intrinsics.checkNotNullExpressionValue(var10, "{\n      Either.left(Erro\u2026e version failed\"))\n    }");
      }

      return var10;
   }

   private final Object handleUnitStepResult(
      Either<ErrorResult, Unit> $this$handleUnitStepResult, Bes2Bui330FlashAdapter.Step step, Continuation<? super Either<ErrorResult, Unit>> var3
   ) {
      Bes2Bui330FlashAdapter.handleUnitStepResult$1 $continuation;
      label34: {
         if (var3 instanceof Bes2Bui330FlashAdapter.handleUnitStepResult$1) {
            $continuation = (Bes2Bui330FlashAdapter.handleUnitStepResult$1)var3;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label34;
            }
         }

         $continuation = new Bes2Bui330FlashAdapter.handleUnitStepResult$1(this, var3);
      }

      Either var8;
      label28: {
         Object $result = $continuation.result;
         Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch ($continuation.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               if (step == Bes2Bui330FlashAdapter.Step.RECONNECT_AFTER_MASS_STORAGE_MODE && $this$handleUnitStepResult.isLeft()) {
                  $continuation.L$0 = this;
                  $continuation.L$1 = step;
                  $continuation.label = 1;
                  // REKONSTRUIERT aus Bytecode: der checkcast auf Either steht im
                  // Original NACH dem Vergleich mit COROUTINE_SUSPENDED (128:
                  // invokespecial handleMassStorageExitFailure; 131: dup; 132: aload 7;
                  // 134: if_acmpne 165; ... 165: checkcast Either).
                  Object var10122 = this.handleMassStorageExitFailure($continuation);
                  if (var10122 == var7) {
                     return var7;
                  }

                  var8 = (Either)var10122;
                  break;
               }

               var8 = $this$handleUnitStepResult;
               break label28;
            case 1:
               step = (Bes2Bui330FlashAdapter.Step)$continuation.L$1;

               ResultKt.throwOnFailure($result);
               var8 = (Either)$result;
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         var8 = var8;
      }

      Either result = var8;
      this.handleStepResult(step, result);
      return result;
   }

   private final Either<ErrorResult, File> handleDriveStepResult(Either<ErrorResult, File> $this$handleDriveStepResult, Bes2Bui330FlashAdapter.Step step) {
      this.handleStepResult(step, $this$handleDriveStepResult);
      return $this$handleDriveStepResult;
   }

   private final void handleStepResult(Bes2Bui330FlashAdapter.Step step, Either<ErrorResult, ?> result) {
      if (result.isLeft()) {
         LOGGER.error("BUI330 update: {} failed", step.getDescription());
      } else {
         LOGGER.error("BUI330 update: {} succeeded", step.getDescription());
         this.get_state().setValue(Bes2ComponentUpdateState.RUNNING);
         Integer var10000 = step.getProgressAfter();
         if (var10000 != null) {
            int it = var10000.intValue();
            int $i$a$$let$Bes2Bui330FlashAdapter$handleStepResult$1 = 0;
            this.get_progress().setValue(step.getProgressAfter());
         }
      }
   }

   private final Object handleMassStorageExitFailure(Continuation<? super Either<ErrorResult, Unit>> $completion) {
      this.get_state().setValue(Bes2ComponentUpdateState.WAITING);
      return this.waitForBootloaderMode($completion);
   }

   @Nullable
   @Override
   public Object restartComponent(@NotNull Continuation<? super Either<ErrorResult, Unit>> var1) {
      Bes2Bui330FlashAdapter.restartComponent$1 $continuation;
      label37: {
         if (var1 instanceof Bes2Bui330FlashAdapter.restartComponent$1) {
            $continuation = (Bes2Bui330FlashAdapter.restartComponent$1)var1;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label37;
            }
         }

         $continuation = new Bes2Bui330FlashAdapter.restartComponent$1(this, var1);
      }

      Object $result = $continuation.result;
      Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            AccessLevel var10001 = AccessLevel.LEVEL1;
            Bes2Device var10002 = Bes2Device.BUI330;
            $continuation.L$0 = this;
            $continuation.label = 1;
            var10 = this.securityAccessWithRetry(var10001, var10002, $continuation);
            if (var10 == var7) {
               return var7;
            }
            break;
         case 1:

            ResultKt.throwOnFailure($result);
            var10 = $result;
            break;
         case 2:
            int $i$f$andThenKt = 0;
            int $i$a$$andThenKt$Bes2Bui330FlashAdapter$restartComponent$2 = 0;
            ResultKt.throwOnFailure($result);
            return (Either)$result;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Either $this$andThenKt$iv = (Either)var10;
      int $i$f$andThenKt = 0;
      if ($this$andThenKt$iv.isLeft()) {
         Either var12 = $this$andThenKt$iv.coerceLeft();
         Intrinsics.checkNotNullExpressionValue(var12, "{\n    this.coerceLeft()\n  }");
         return var12;
      } else {
         Unit var11 = (Unit)$this$andThenKt$iv.getRight();
         int $i$a$$andThenKt$Bes2Bui330FlashAdapter$restartComponent$2 = 0;
         $continuation.L$0 = null;
         $continuation.label = 2;
         Object var10000 = super.restartComponent($continuation);
         return var10000 == var7 ? var7 : (Either)var10000;
      }
   }

   private static final void startMassStorageMode$lambda$15(ErrorResult it) {
      LOGGER.error("BUI330 update failed: UDS service to enter mass storage mode rejected");
   }

   private static final File formatMassStorageDrive$lambda$16(File $drive, Unit it) {
      Intrinsics.checkNotNullParameter($drive, "$drive");
      return $drive;
   }

   private static final Semver checkFirmwareVersion$lambda$20(Semver it) {
      String var10002 = it.toString();
      Intrinsics.checkNotNullExpressionValue(var10002, "it.toString()");
      return new Semver(KotlinBruecke.StringsKt_replace$default(var10002, "+", ".", false, 4, null));
   }

   public static final Object access$waitForEndOfInternalRoutine(Bes2Bui330FlashAdapter $this, int progressRange, Continuation $completion) {
      return $this.waitForEndOfInternalRoutine(progressRange, $completion);
   }

   public static final MutableStateFlow access$get_progress(Bes2Bui330FlashAdapter $this) {
      return $this.get_progress();
   }

   public static final Object access$readFlashProgressWithRestartOnFailure(Bes2Bui330FlashAdapter $this, Continuation $completion) {
      return $this.readFlashProgressWithRestartOnFailure($completion);
   }

   public static final void access$publishProgressOfInternalRoutine(
      Bes2Bui330FlashAdapter $this, Bes2Bui330FlashState state, int progressAtRoutineStart, int progressRange
   ) {
      $this.publishProgressOfInternalRoutine(state, progressAtRoutineStart, progressRange);
   }

   public static final Object access$prepareProgrammingAndCheckPreconditions(Bes2Bui330FlashAdapter $this, Continuation $completion) {
      return $this.prepareProgrammingAndCheckPreconditions($completion);
   }

   public static final Object access$handleReadFlashStateNegativeResponse(Bes2Bui330FlashAdapter $this, Continuation $completion) {
      return $this.handleReadFlashStateNegativeResponse($completion);
   }

   public static final Object access$enterMassStorageMode(Bes2Bui330FlashAdapter $this, Continuation $completion) {
      return $this.enterMassStorageMode($completion);
   }

   public static final Object access$startMassStorageMode(Bes2Bui330FlashAdapter $this, Continuation $completion) {
      return $this.startMassStorageMode($completion);
   }

   public static final Object access$findMassStorageDrive(Bes2Bui330FlashAdapter $this, List previousDrives, Continuation $completion) {
      return $this.findMassStorageDrive(previousDrives, $completion);
   }

   public static final Object access$waitForBootloaderMode(Bes2Bui330FlashAdapter $this, Continuation $completion) {
      return $this.waitForBootloaderMode($completion);
   }

   public static final Object access$waitForApplicationMode(Bes2Bui330FlashAdapter $this, Continuation $completion) {
      return $this.waitForApplicationMode($completion);
   }

   public static final Object access$waitForDevice(Bes2Bui330FlashAdapter $this, BuiDevice device, long timeout, Continuation $completion) {
      return $this.waitForDevice(device, timeout, $completion);
   }

   public static final Bes2BikeAdapter access$getBikeAdapter$p(Bes2Bui330FlashAdapter $this) {
      return $this.bikeAdapter;
   }

   public static final Logger access$getLOGGER$cp() {
      return LOGGER;
   }

   public static final Object access$waitForStartOfInternalRoutine(Bes2Bui330FlashAdapter $this, Continuation $completion) {
      return $this.waitForStartOfInternalRoutine($completion);
   }

   public static final Object access$startProgrammingSession(Bes2Bui330FlashAdapter $this, Continuation $completion) {
      return $this.startProgrammingSession($completion);
   }

   public static final Object access$startExtendedSession(Bes2Bui330FlashAdapter $this, Continuation $completion) {
      return $this.startExtendedSession($completion);
   }

   public static final Object access$checkFirmwareVersion(Bes2Bui330FlashAdapter $this, Semver version, Continuation $completion) {
      return $this.checkFirmwareVersion(version, $completion);
   }

   public static final Object access$handleUnitStepResult(
      Bes2Bui330FlashAdapter $this, Either $receiver, Bes2Bui330FlashAdapter.Step step, Continuation $completion
   ) {
      return $this.handleUnitStepResult($receiver, step, $completion);
   }

   public static final Object access$handleMassStorageExitFailure(Bes2Bui330FlashAdapter $this, Continuation $completion) {
      return $this.handleMassStorageExitFailure($completion);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/programming/Bes2Bui330FlashAdapter$Companion;",
            "",
            "()V",
            "EXTENDED_SESSION_MAX_RETRY",
            "",
            "FIRMWARE_PREFIX",
            "",
            "FIRMWARE_SUFFIX",
            "FIRMWARE_TARGET_FILENAME",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "PROGRESS_COPY",
            "PROGRESS_EXTRACT",
            "PROGRESS_FINISHED",
            "PROGRESS_FORMAT",
            "eds-adapter-bes2"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/programming/Bes2Bui330FlashAdapter$Provider;",
            "",
            "get",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/programming/Bes2Bui330FlashAdapter;",
            "base",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BUI;",
            "eds-adapter-bes2"
      }
   )
   public interface Provider {
      @NotNull
      Bes2Bui330FlashAdapter get(@NotNull Bes2Uds.BUI var1);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019\u00a8\u0006\u001a",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/programming/Bes2Bui330FlashAdapter$Step;",
            "",
            "progressAfter",
            "",
            "description",
            "",
            "(Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/String;)V",
            "getDescription",
            "()Ljava/lang/String;",
            "getProgressAfter",
            "()Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            "CHECK_FOR_INTERNAL_ROUTINE",
            "PREPARE_PROGRAMMING",
            "START_PROGRAMMING_SESSION",
            "RECONNECT_AFTER_PROGRAMMING_SESSION",
            "ENTER_MASS_STORAGE_MODE",
            "FORMAT_DRIVE",
            "COPY_FIRMWARE",
            "EXIT_MASS_STORAGE_MODE",
            "RECONNECT_AFTER_MASS_STORAGE_MODE",
            "START_INTERNAL_ROUTINE",
            "PROCESS_INTERNAL_ROUTINE",
            "RECONNECT_AFTER_INTERNAL_ROUTINE",
            "START_EXTENDED_SESSION",
            "CHECK_FIRMWARE_VERSION",
            "eds-adapter-bes2"
      }
   )
   private enum Step {
      CHECK_FOR_INTERNAL_ROUTINE(2, "Check for already running internal routine"),
      PREPARE_PROGRAMMING(3, "Prepare programming"),
      START_PROGRAMMING_SESSION(4, "Start programming session"),
      RECONNECT_AFTER_PROGRAMMING_SESSION(10, "Reconnect in bootloader mode after start of programming session"),
      ENTER_MASS_STORAGE_MODE(11, "Enter mass storage mode"),
      FORMAT_DRIVE(12, "Format drive"),
      COPY_FIRMWARE(52, "Copy firmware"),
      EXIT_MASS_STORAGE_MODE(53, "Exit mass storage mode"),
      RECONNECT_AFTER_MASS_STORAGE_MODE(54, "Reconnect in bootloader mode after exit of mass storage mode"),
      START_INTERNAL_ROUTINE(55, "Start internal flash routine"),
      PROCESS_INTERNAL_ROUTINE(96, "Wait for internal routine to finish"),
      RECONNECT_AFTER_INTERNAL_ROUTINE(97, "Reconnect after processing internal routine"),
      START_EXTENDED_SESSION(98, "Start extended session"),
      CHECK_FIRMWARE_VERSION(100, "Check firmware version");

      @Nullable
      private final Integer progressAfter;
      @NotNull
      private final String description;
      private static final Bes2Bui330FlashAdapter.Step[] $VALUES = $values();

      Step(Integer progressAfter, String description) {
         this.progressAfter = progressAfter;
         this.description = description;
      }

      @Nullable
      public final Integer getProgressAfter() {
         return this.progressAfter;
      }

      @NotNull
      public final String getDescription() {
         return this.description;
      }

      private static final Bes2Bui330FlashAdapter.Step[] $values() {
         return new Bes2Bui330FlashAdapter.Step[]{
            CHECK_FOR_INTERNAL_ROUTINE,
            PREPARE_PROGRAMMING,
            START_PROGRAMMING_SESSION,
            RECONNECT_AFTER_PROGRAMMING_SESSION,
            ENTER_MASS_STORAGE_MODE,
            FORMAT_DRIVE,
            COPY_FIRMWARE,
            EXIT_MASS_STORAGE_MODE,
            RECONNECT_AFTER_MASS_STORAGE_MODE,
            START_INTERNAL_ROUTINE,
            PROCESS_INTERNAL_ROUTINE,
            RECONNECT_AFTER_INTERNAL_ROUTINE,
            START_EXTENDED_SESSION,
            CHECK_FIRMWARE_VERSION
         };
      }
   }

   @DebugMetadata(
      f = "Bes2Bui330FlashAdapter.kt",
      l = 389,
      i = 0,
      s = "L$0",
      n = "expected",
      m = "checkFirmwareVersion",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2Bui330FlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class checkFirmwareVersion$1 extends ContinuationImpl {
      Object L$0;
      Object result;
      final Bes2Bui330FlashAdapter this$0;
      int label;

      checkFirmwareVersion$1(Bes2Bui330FlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2Bui330FlashAdapter.access$checkFirmwareVersion(this.this$0, null, this);
      }
   }

   @DebugMetadata(
      f = "Bes2Bui330FlashAdapter.kt",
      l = {245, 246},
      i = {0, 0},
      s = {"L$0", "L$1"},
      n = {"this", "connectedDrives"},
      m = "enterMassStorageMode",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2Bui330FlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class enterMassStorageMode$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object result;
      final Bes2Bui330FlashAdapter this$0;
      int label;

      enterMassStorageMode$1(Bes2Bui330FlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2Bui330FlashAdapter.access$enterMassStorageMode(this.this$0, this);
      }
   }

   @DebugMetadata(
      f = "Bes2Bui330FlashAdapter.kt",
      l = 265,
      i = {0, 0, 0},
      s = {"L$0", "J$0", "J$1"},
      n = {"previousDrives", "delayMs", "n"},
      m = "findMassStorageDrive",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2Bui330FlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class findMassStorageDrive$1 extends ContinuationImpl {
      Object L$0;
      long J$0;
      long J$1;
      long J$2;
      Object result;
      final Bes2Bui330FlashAdapter this$0;
      int label;

      findMassStorageDrive$1(Bes2Bui330FlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2Bui330FlashAdapter.access$findMassStorageDrive(this.this$0, null, this);
      }
   }

   @DebugMetadata(
      f = "Bes2Bui330FlashAdapter.kt",
      l = {209, 214},
      i = {0, 1},
      s = {"L$0", "L$0"},
      n = {"device", "device"},
      m = "handleReadFlashStateNegativeResponse",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2Bui330FlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class handleReadFlashStateNegativeResponse$1 extends ContinuationImpl {
      Object L$0;
      Object result;
      final Bes2Bui330FlashAdapter this$0;
      int label;

      handleReadFlashStateNegativeResponse$1(Bes2Bui330FlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2Bui330FlashAdapter.access$handleReadFlashStateNegativeResponse(this.this$0, this);
      }
   }

   @DebugMetadata(
      f = "Bes2Bui330FlashAdapter.kt",
      l = 399,
      i = {0, 0},
      s = {"L$0", "L$1"},
      n = {"this", "step"},
      m = "handleUnitStepResult",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2Bui330FlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class handleUnitStepResult$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object result;
      final Bes2Bui330FlashAdapter this$0;
      int label;

      handleUnitStepResult$1(Bes2Bui330FlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2Bui330FlashAdapter.access$handleUnitStepResult(this.this$0, null, null, this);
      }
   }

   @DebugMetadata(
      f = "Bes2Bui330FlashAdapter.kt",
      l = {192, 196, 200},
      i = {0, 1, 1, 2, 2, 2},
      s = {"L$0", "L$0", "J$0", "L$0", "L$1", "J$0"},
      n = {"this", "this", "timeoutMillis", "this", "result", "timeoutMillis"},
      m = "prepareProgrammingAndCheckPreconditions",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2Bui330FlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class prepareProgrammingAndCheckPreconditions$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      long J$0;
      Object result;
      final Bes2Bui330FlashAdapter this$0;
      int label;

      prepareProgrammingAndCheckPreconditions$1(Bes2Bui330FlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2Bui330FlashAdapter.access$prepareProgrammingAndCheckPreconditions(this.this$0, this);
      }
   }

   @DebugMetadata(
      f = "Bes2Bui330FlashAdapter.kt",
      l = {101, 102, 104, 104, 107, 107, 110, 110, 113, 122, 125, 125, 128, 128, 131, 131, 134, 134, 137, 137, 140, 140},
      i = {
            0,
            0,
            0,
            1,
            1,
            1,
            2,
            2,
            2,
            3,
            3,
            3,
            4,
            4,
            4,
            5,
            5,
            5,
            6,
            6,
            6,
            7,
            7,
            7,
            8,
            8,
            8,
            9,
            9,
            9,
            10,
            10,
            10,
            11,
            11,
            11,
            12,
            12,
            12,
            13,
            13,
            13,
            14,
            14,
            14,
            15,
            15,
            15,
            16,
            16,
            16,
            17,
            17,
            17,
            18,
            18,
            18,
            19,
            19,
            19,
            20,
            21
      },
      s = {
            "L$0",
            "L$1",
            "L$2",
            "L$0",
            "L$1",
            "L$2",
            "L$0",
            "L$1",
            "L$2",
            "L$0",
            "L$1",
            "L$2",
            "L$0",
            "L$1",
            "L$2",
            "L$0",
            "L$1",
            "L$2",
            "L$0",
            "L$1",
            "L$2",
            "L$0",
            "L$1",
            "L$2",
            "L$0",
            "L$1",
            "L$2",
            "L$0",
            "L$1",
            "L$2",
            "L$0",
            "L$1",
            "L$2",
            "L$0",
            "L$1",
            "L$2",
            "L$0",
            "L$1",
            "L$2",
            "L$0",
            "L$1",
            "L$2",
            "L$0",
            "L$1",
            "L$2",
            "L$0",
            "L$1",
            "L$2",
            "L$0",
            "L$1",
            "L$2",
            "L$0",
            "L$1",
            "L$2",
            "L$0",
            "L$1",
            "L$2",
            "L$0",
            "L$1",
            "L$2",
            "L$0",
            "L$0"
      },
      n = {
            "this",
            "data",
            "autoplay",
            "this",
            "data",
            "autoplay",
            "this",
            "data",
            "autoplay",
            "this",
            "data",
            "autoplay",
            "this",
            "data",
            "autoplay",
            "this",
            "data",
            "autoplay",
            "this",
            "data",
            "autoplay",
            "this",
            "data",
            "autoplay",
            "this",
            "data",
            "autoplay",
            "this",
            "data",
            "autoplay",
            "this",
            "data",
            "autoplay",
            "this",
            "data",
            "autoplay",
            "this",
            "data",
            "autoplay",
            "this",
            "data",
            "autoplay",
            "this",
            "data",
            "autoplay",
            "this",
            "data",
            "autoplay",
            "this",
            "data",
            "autoplay",
            "this",
            "data",
            "autoplay",
            "this",
            "data",
            "autoplay",
            "this",
            "data",
            "autoplay",
            "autoplay",
            "autoplay"
      },
      m = "programComponent",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2Bui330FlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class programComponent$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object L$2;
      Object L$3;
      Object result;
      final Bes2Bui330FlashAdapter this$0;
      int label;

      programComponent$1(Bes2Bui330FlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.programComponent(null, null, this);
      }
   }

   @DebugMetadata(
      f = "Bes2Bui330FlashAdapter.kt",
      l = {184, 186},
      i = {0, 1},
      s = {"L$0", "L$0"},
      n = {"this", "stateResult"},
      m = "readFlashProgressWithRestartOnFailure",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2Bui330FlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class readFlashProgressWithRestartOnFailure$1 extends ContinuationImpl {
      Object L$0;
      Object result;
      final Bes2Bui330FlashAdapter this$0;
      int label;

      readFlashProgressWithRestartOnFailure$1(Bes2Bui330FlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2Bui330FlashAdapter.access$readFlashProgressWithRestartOnFailure(this.this$0, this);
      }
   }

   @DebugMetadata(
      f = "Bes2Bui330FlashAdapter.kt",
      l = {428, 429},
      i = 0,
      s = "L$0",
      n = "this",
      m = "restartComponent",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2Bui330FlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class restartComponent$1 extends ContinuationImpl {
      Object L$0;
      Object result;
      final Bes2Bui330FlashAdapter this$0;
      int label;

      restartComponent$1(Bes2Bui330FlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.restartComponent(this);
      }
   }

   @DebugMetadata(
      f = "Bes2Bui330FlashAdapter.kt",
      l = {379, 382},
      i = {0, 0, 1, 1},
      s = {"L$0", "I$0", "L$0", "I$0"},
      n = {"this", "n", "this", "n"},
      m = "startExtendedSession",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2Bui330FlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class startExtendedSession$1 extends ContinuationImpl {
      Object L$0;
      int I$0;
      Object result;
      final Bes2Bui330FlashAdapter this$0;
      int label;

      startExtendedSession$1(Bes2Bui330FlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2Bui330FlashAdapter.access$startExtendedSession(this.this$0, this);
      }
   }

   @DebugMetadata(
      f = "Bes2Bui330FlashAdapter.kt",
      l = 252,
      i = {},
      s = {},
      n = {},
      m = "startMassStorageMode",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2Bui330FlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class startMassStorageMode$1 extends ContinuationImpl {
      Object result;
      final Bes2Bui330FlashAdapter this$0;
      int label;

      startMassStorageMode$1(Bes2Bui330FlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2Bui330FlashAdapter.access$startMassStorageMode(this.this$0, this);
      }
   }

   @DebugMetadata(
      f = "Bes2Bui330FlashAdapter.kt",
      l = 346,
      i = {},
      s = {},
      n = {},
      m = "waitForDevice",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2Bui330FlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class waitForDevice$1 extends ContinuationImpl {
      Object result;
      final Bes2Bui330FlashAdapter this$0;
      int label;

      waitForDevice$1(Bes2Bui330FlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2Bui330FlashAdapter.access$waitForDevice(this.this$0, null, 0L, this);
      }
   }

   @DebugMetadata(
      f = "Bes2Bui330FlashAdapter.kt",
      l = 348,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2Bui330FlashAdapter$waitForDevice$result$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class waitForDevice$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
      int label;
      final Bes2Bui330FlashAdapter this$0;
      final BuiDevice $device;

      waitForDevice$result$1(Bes2Bui330FlashAdapter $receiver, BuiDevice $device, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$device = $device;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         while (Bes2Bui330FlashAdapter.access$getBikeAdapter$p(this.this$0).getConnectedBui().getValue() != this.$device) {
            long var10000 = this.this$0.getSettings().get(Setting.Bes2FlashRequestRepetitionDelay).longValue();
            Continuation var10001 = this;
            this.label = 1;
            if (DelayKt.delay(var10000, var10001) == var2) {
               return var2;
            }
         }

         Bes2Bui330FlashAdapter.access$getLOGGER$cp().info("BUI330 update: Device {} connected", this.$device);
         return Boxing.boxBoolean(true);
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation)new Bes2Bui330FlashAdapter.waitForDevice$result$1(this.this$0, this.$device, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Boolean> p2) {
         return ((Bes2Bui330FlashAdapter.waitForDevice$result$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2Bui330FlashAdapter.kt",
      l = 157,
      i = {},
      s = {},
      n = {},
      m = "waitForEndOfInternalRoutine",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2Bui330FlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class waitForEndOfInternalRoutine$1 extends ContinuationImpl {
      Object result;
      final Bes2Bui330FlashAdapter this$0;
      int label;

      waitForEndOfInternalRoutine$1(Bes2Bui330FlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2Bui330FlashAdapter.access$waitForEndOfInternalRoutine(this.this$0, 0, this);
      }
   }

   @DebugMetadata(
      f = "Bes2Bui330FlashAdapter.kt",
      l = {161, 174},
      i = {0, 0, 1, 1},
      s = {"I$0", "I$1", "I$0", "I$1"},
      n = {"progressStart", "lastRoutineProgress", "progressStart", "lastRoutineProgress"},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2Bui330FlashAdapter$waitForEndOfInternalRoutine$result$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a#\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u00040\u0001\u00a2\u0006\u0002\b\u0005*\u00020\u0006H\u008a@",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "kotlin.jvm.PlatformType",
            "",
            "Lorg/jetbrains/annotations/NotNull;",
            "Lkotlinx/coroutines/CoroutineScope;"
      }
   )
   static final class waitForEndOfInternalRoutine$result$1
      extends SuspendLambda
      implements Function2<CoroutineScope, Continuation<? super Either<ErrorResult, Unit>>, Object> {
      int I$0;
      int I$1;
      int label;
      final Bes2Bui330FlashAdapter this$0;
      final int $progressRange;

      waitForEndOfInternalRoutine$result$1(Bes2Bui330FlashAdapter $receiver, int $progressRange, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$progressRange = $progressRange;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         int progressStart;
         int lastRoutineProgress;
         Object var6;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               progressStart = ((Number)Bes2Bui330FlashAdapter.access$get_progress(this.this$0).getValue()).intValue();
               lastRoutineProgress = 0;
               Bes2Bui330FlashAdapter var7 = this.this$0;
               Continuation var11 = this;
               this.I$0 = progressStart;
               this.I$1 = lastRoutineProgress;
               this.label = 1;
               var6 = Bes2Bui330FlashAdapter.access$readFlashProgressWithRestartOnFailure(var7, var11);
               if (var6 == var5) {
                  return var5;
               }
               break;
            case 1:
               lastRoutineProgress = this.I$1;
               progressStart = this.I$0;
               ResultKt.throwOnFailure($result);
               var6 = $result;
               break;
            case 2:
               lastRoutineProgress = this.I$1;
               progressStart = this.I$0;
               ResultKt.throwOnFailure($result);
               Bes2Bui330FlashAdapter var10000 = this.this$0;
               Continuation var10001 = this;
               this.I$0 = progressStart;
               this.I$1 = lastRoutineProgress;
               this.label = 1;
               var6 = Bes2Bui330FlashAdapter.access$readFlashProgressWithRestartOnFailure(var10000, var10001);
               if (var6 == var5) {
                  return var5;
               }
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         do {
            Either stateResult = (Either)var6;
            if (stateResult.isRight()) {
               if (!((Bes2Bui330FlashState)stateResult.getRight()).getRunning()) {
                  return Either.right(Unit.INSTANCE);
               }

               Bes2Bui330FlashAdapter var8 = this.this$0;
               Object var12 = stateResult.getRight();
               Intrinsics.checkNotNullExpressionValue(var12, "stateResult.right");
               Bes2Bui330FlashAdapter.access$publishProgressOfInternalRoutine(var8, (Bes2Bui330FlashState)var12, progressStart, this.$progressRange);
               if (((Bes2Bui330FlashState)stateResult.getRight()).getProgress() < lastRoutineProgress) {
                  return Either.right(Unit.INSTANCE);
               }

               lastRoutineProgress = ((Bes2Bui330FlashState)stateResult.getRight()).getProgress();
            }

            long var9 = this.this$0.getSettings().get(Setting.Bes2FlashRequestRepetitionDelay).longValue();
            Continuation var13 = this;
            this.I$0 = progressStart;
            this.I$1 = lastRoutineProgress;
            this.label = 2;
            if (DelayKt.delay(var9, var13) == var5) {
               return var5;
            }

            Bes2Bui330FlashAdapter var10 = this.this$0;
            var13 = this;
            this.I$0 = progressStart;
            this.I$1 = lastRoutineProgress;
            this.label = 1;
            var6 = Bes2Bui330FlashAdapter.access$readFlashProgressWithRestartOnFailure(var10, var13);
         } while (var6 != var5);

         return var5;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation)new Bes2Bui330FlashAdapter.waitForEndOfInternalRoutine$result$1(this.this$0, this.$progressRange, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Either<ErrorResult, Unit>> p2) {
         return ((Bes2Bui330FlashAdapter.waitForEndOfInternalRoutine$result$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2Bui330FlashAdapter.kt",
      l = 358,
      i = {},
      s = {},
      n = {},
      m = "waitForStartOfInternalRoutine",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2Bui330FlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class waitForStartOfInternalRoutine$1 extends ContinuationImpl {
      Object result;
      final Bes2Bui330FlashAdapter this$0;
      int label;

      waitForStartOfInternalRoutine$1(Bes2Bui330FlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2Bui330FlashAdapter.access$waitForStartOfInternalRoutine(this.this$0, this);
      }
   }

   @DebugMetadata(
      f = "Bes2Bui330FlashAdapter.kt",
      l = {360, 364},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2Bui330FlashAdapter$waitForStartOfInternalRoutine$result$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class waitForStartOfInternalRoutine$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
      int label;
      final Bes2Bui330FlashAdapter this$0;

      waitForStartOfInternalRoutine$result$1(Bes2Bui330FlashAdapter $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Object var4;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Bes2Bui330FlashAdapter var5 = this.this$0;
               Continuation var8 = this;
               this.label = 1;
               var4 = Bes2Bui330FlashAdapter.access$readFlashProgressWithRestartOnFailure(var5, var8);
               if (var4 == var3) {
                  return var3;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               var4 = $result;
               break;
            case 2:
               ResultKt.throwOnFailure($result);
               Bes2Bui330FlashAdapter var10000 = this.this$0;
               Continuation var10001 = this;
               this.label = 1;
               var4 = Bes2Bui330FlashAdapter.access$readFlashProgressWithRestartOnFailure(var10000, var10001);
               if (var4 == var3) {
                  return var3;
               }
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         do {
            Either stateResult = (Either)var4;
            if (stateResult.isRight() && ((Bes2Bui330FlashState)stateResult.getRight()).getRunning()) {
               return Boxing.boxBoolean(true);
            }

            long var6 = this.this$0.getSettings().get(Setting.Bes2FlashRequestRepetitionDelay).longValue();
            Continuation var9 = this;
            this.label = 2;
            if (DelayKt.delay(var6, var9) == var3) {
               return var3;
            }

            Bes2Bui330FlashAdapter var7 = this.this$0;
            var9 = this;
            this.label = 1;
            var4 = Bes2Bui330FlashAdapter.access$readFlashProgressWithRestartOnFailure(var7, var9);
         } while (var4 != var3);

         return var3;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation)new Bes2Bui330FlashAdapter.waitForStartOfInternalRoutine$result$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Boolean> p2) {
         return ((Bes2Bui330FlashAdapter.waitForStartOfInternalRoutine$result$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      private WhenMappings() {
      }

      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.values().length];
         var0[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.BUI330_APP.ordinal()] = 1;
         var0[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.BuiDevice.BUI330_FBL.ordinal()] = 2;
         $EnumSwitchMapping$0 = var0;
      }
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E sneakyThrow$(Throwable e) throws E {
      throw (E)e;
   }
}
