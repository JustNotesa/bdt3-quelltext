package com.bosch.ebike.diagnostic.adapter.bes2.bike.programming;

import com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2FlashAdapter;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.Bes2GatewayPriorityView;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2Uds;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2UdsDataPoint;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.UdsSession;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Bes2Device;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentContext;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2FlashData;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2FlashDataSet;
import com.bosch.ebike.diagnostic.service.bes2.security.api.AccessLevel;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001c\u001dB\u0005\u00a2\u0006\u0002\u0010\u0003J\u001c\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\r\u001a\u00020\u000eH\u0014J\u001d\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0010J\u001d\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0094@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0010J\u001d\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0010J%\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\u0014\u001a\u00020\u0015H\u0094@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0016J(\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00180\n2\u0006\u0010\u0019\u001a\u00020\u001aH\u0082@\u00f8\u0001\u0000\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u0002X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u001e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/programming/Bes2BasFlashAdapter;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/programming/Bes2UdsFlashAdapter;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BAS;",
         "()V",
         "base",
         "getBase",
         "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BAS;",
         "context",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentContext;",
         "checkDataConsistency",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "data",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2FlashData;",
         "eraseMemory",
         "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "initializeComponent",
         "prepareProgramming",
         "programApplicationSoftware",
         "fdsApp",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2FlashDataSet;",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2FlashDataSet;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "requestDownload",
         "Lkotlin/UShort;",
         "encrypted",
         "",
         "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "Companion",
         "Provider",
         "eds-adapter-bes2"
   }
)
public final class Bes2BasFlashAdapter extends Bes2UdsFlashAdapter<Bes2Uds.BAS> {
   @NotNull
   public static final Bes2BasFlashAdapter.Companion Companion = new Bes2BasFlashAdapter.Companion(null);
   @NotNull
   private final Bes2Uds.BAS base = Bes2Uds.BAS.INSTANCE;
   @NotNull
   private Bes2ComponentContext context = Bes2ComponentContext.UNSPECIFIED;
   private static final Logger LOGGER = LoggerFactory.getLogger(Bes2BasFlashAdapter.class);

   @NotNull
   public Bes2Uds.BAS getBase() {
      return this.base;
   }

   @Nullable
   @Override
   protected Object initializeComponent(@NotNull Continuation<? super Either<ErrorResult, Unit>> $completion) {
      Bes2BasFlashAdapter.initializeComponent$1 $continuation;
      label53: {
         if ($completion instanceof Bes2BasFlashAdapter.initializeComponent$1) {
            $continuation = (Bes2BasFlashAdapter.initializeComponent$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label53;
            }
         }

         $continuation = new Bes2BasFlashAdapter.initializeComponent$1(this, $completion);
      }

      Object coroutineSuspended;
      Either eitherResult;
      label44: {
         label57: {
            Object $result = $continuation.result;
            coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Bes2BasFlashAdapter self;
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  self = this;
                  Bes2GatewayPriorityView gatewayView = this.getGateway();
                  Bes2UdsDataPoint.IReadable contextPoint = this.getBase().getContext();
                  $continuation.L$0 = this;
                  $continuation.L$1 = self;
                  $continuation.label = 1;
                  // REKONSTRUIERT aus Bytecode: das Ergebnis des Suspend-Aufrufs wird NICHT vorher
                  // gecastet (Original-Bytecode 139: invokeinterface readPriority; 144: dup;
                  // 145: aload 8; 147: if_acmpne 179; 182: checkcast Either) - erst nach dem Vergleich
                  // mit COROUTINE_SUSPENDED wird auf Either gecastet.
                  Object readResult = gatewayView.readPriority(contextPoint, $continuation);
                  if (readResult == coroutineSuspended) {
                     return coroutineSuspended;
                  }
                  eitherResult = (Either)readResult;
                  break;
               case 1:
                  self = (Bes2BasFlashAdapter)$continuation.L$1;

                  ResultKt.throwOnFailure($result);
                  eitherResult = (Either)$result;
                  break;
               case 2:

                  ResultKt.throwOnFailure($result);
                  eitherResult = (Either)$result;
                  break label57;
               case 3:
                  ResultKt.throwOnFailure($result);
                  return (Either)$result;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            Object contextResult = eitherResult.mapRight(lp$0 -> Bes2BasFlashAdapter.initializeComponent$lambda$0((com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentContext)lp$0)).orElseGet(lp$0 -> Bes2BasFlashAdapter.initializeComponent$lambda$1((com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0));
            Intrinsics.checkNotNullExpressionValue(contextResult, "gateway.readPriority(bas\u2026nentContext.UNSPECIFIED }");
            self.context = (Bes2ComponentContext)contextResult;
            if (this.context != Bes2ComponentContext.BOOTLOADER) {
               eitherResult = Either.right(Unit.INSTANCE);
               Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n      Either.right(Unit)\n    }");
               break label44;
            }

            UdsSession session = UdsSession.PROGRAMMING_SESSION;
            $continuation.L$0 = this;
            $continuation.L$1 = null;
            $continuation.label = 2;
            // REKONSTRUIERT aus Bytecode: das Ergebnis des Suspend-Aufrufs wird NICHT vorher
            // gecastet (Original-Bytecode 247: invokevirtual startSessionWithRetry; 250: dup;
            // 251: aload 8; 253: if_acmpne 275; 275: checkcast Either) - erst nach dem Vergleich
            // mit COROUTINE_SUSPENDED wird auf Either gecastet.
            Object sessionResult = this.startSessionWithRetry(session, $continuation);
            if (sessionResult == coroutineSuspended) {
               return coroutineSuspended;
            }
            eitherResult = (Either)sessionResult;
         }

         eitherResult = eitherResult;
      }

      Either $this$andThenKt$iv = eitherResult;
      if ($this$andThenKt$iv.isLeft()) {
         eitherResult = $this$andThenKt$iv.coerceLeft();
         Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n    this.coerceLeft()\n  }");
         return eitherResult;
      } else {
         Unit unitResult = (Unit)$this$andThenKt$iv.getRight();
         AccessLevel level = AccessLevel.LEVEL0;
         Bes2Device obcDeviceType = this.getObcDeviceType(Bes2ComponentType.COMP_BBA100);
         $continuation.L$0 = null;
         $continuation.L$1 = null;
         $continuation.label = 3;
         // REKONSTRUIERT aus Bytecode: das Ergebnis des Suspend-Aufrufs wird NICHT vorher
         // gecastet (Original-Bytecode 358: invokevirtual securityAccess; 361: dup; 362: aload 8;
         // 364: if_acmpne 382; 382: checkcast Either) - erst nach dem Vergleich mit
         // COROUTINE_SUSPENDED wird auf Either gecastet.
         Object securityAccessResult = this.securityAccess(level, obcDeviceType, $continuation);
         if (securityAccessResult == coroutineSuspended) {
            return coroutineSuspended;
         }
         eitherResult = (Either)securityAccessResult;
         return eitherResult;
      }
   }

   @Nullable
   @Override
   public Object prepareProgramming(@NotNull Continuation<? super Either<ErrorResult, Unit>> $completion) {
      if (this.context == Bes2ComponentContext.BOOTLOADER) {
         Either eitherResult = Either.right(Unit.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n      Either.right(Unit)\n    }");
         return eitherResult;
      } else {
         return super.prepareProgramming($completion);
      }
   }

   @NotNull
   @Override
   protected Either<ErrorResult, Unit> checkDataConsistency(@NotNull Bes2FlashData data) {
      Intrinsics.checkNotNullParameter(data, "data");
      Either eitherResult;
      if (data.getAppData().getChecksum() == null) {
         LOGGER.error(
            "Flash data for {} is inconsistent: Firmware checksum missing", Reflection.getOrCreateKotlinClass(this.getBase().getClass()).getSimpleName()
         );
         eitherResult = Either.left(AbstractBes2FlashAdapter.Error.DataConsistencyFailure.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n      LOGGER.error(\"Fl\u2026ConsistencyFailure)\n    }");
      } else {
         eitherResult = Either.right(Unit.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n      Either.right(Unit)\n    }");
      }

      return eitherResult;
   }

   @Nullable
   @Override
   protected Object programApplicationSoftware(@NotNull Bes2FlashDataSet fdsApp, @NotNull Continuation<? super Either<ErrorResult, Unit>> $completion) {
      Bes2BasFlashAdapter.programApplicationSoftware$1 $continuation;
      label90: {
         if ($completion instanceof Bes2BasFlashAdapter.programApplicationSoftware$1) {
            $continuation = (Bes2BasFlashAdapter.programApplicationSoftware$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label90;
            }
         }

         $continuation = new Bes2BasFlashAdapter.programApplicationSoftware$1(this, $completion);
      }

      Object suspendResult;
      Either transferDataResult;
      Either programmingResult;
      label98: {
         Object coroutineSuspended;
         label105: {
            label95: {
               label106: {
                  label96: {
                     label97: {
                        Object $result = $continuation.result;
                        coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch ($continuation.label) {
                           case 0: {
                              ResultKt.throwOnFailure($result);
                              LOGGER.info("Download firmware for {}", Reflection.getOrCreateKotlinClass(this.getBase().getClass()).getSimpleName());
                              $continuation.L$0 = this;
                              $continuation.L$1 = fdsApp;
                              $continuation.label = 1;
                              suspendResult = this.eraseMemory($continuation);
                              if (suspendResult == coroutineSuspended) {
                                 return coroutineSuspended;
                              }
                              break;
                           }
                           case 1: {
                              fdsApp = (Bes2FlashDataSet)$continuation.L$1;

                              ResultKt.throwOnFailure($result);
                              suspendResult = $result;
                              break;
                           }
                           case 2: {
                              fdsApp = (Bes2FlashDataSet)$continuation.L$1;

                              ResultKt.throwOnFailure($result);
                              suspendResult = $result;
                              break label97;
                           }
                           case 3: {
                              fdsApp = (Bes2FlashDataSet)$continuation.L$1;

                              ResultKt.throwOnFailure($result);
                              suspendResult = $result;
                              break label96;
                           }
                           case 4: {
                              fdsApp = (Bes2FlashDataSet)$continuation.L$1;

                              ResultKt.throwOnFailure($result);
                              suspendResult = $result;
                              break label95;
                           }
                           case 5: {

                              ResultKt.throwOnFailure($result);
                              suspendResult = $result;
                              break label98;
                           }
                           default: {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }
                        }

                        Either $this$andThenKt$iv = (Either)suspendResult;
                        if ($this$andThenKt$iv.isLeft()) {
                           programmingResult = $this$andThenKt$iv.coerceLeft();
                           Intrinsics.checkNotNullExpressionValue(programmingResult, "{\n    this.coerceLeft()\n  }");
                           break label105;
                        }

                        Unit unitResult = (Unit)$this$andThenKt$iv.getRight();
                        this.get_progress().setValue(Boxing.boxInt(8));
                        boolean encrypted = fdsApp.isEncrypted();
                        $continuation.L$0 = this;
                        $continuation.L$1 = fdsApp;
                        $continuation.label = 2;
                        suspendResult = this.requestDownload(encrypted, $continuation);
                        if (suspendResult == coroutineSuspended) {
                           return coroutineSuspended;
                        }
                     }

                     Either $this$andThenKt$iv = (Either)suspendResult;
                     if ($this$andThenKt$iv.isLeft()) {
                        transferDataResult = $this$andThenKt$iv.coerceLeft();
                        Intrinsics.checkNotNullExpressionValue(transferDataResult, "{\n    this.coerceLeft()\n  }");
                        break label106;
                     }

                     short it = KotlinBruecke.UShort_unbox$impl((UShort)$this$andThenKt$iv.getRight());
                     byte[] blockData = fdsApp.getBlocks().get(0).getData();
                     int blockLength = it & '\uffff';
                     $continuation.L$0 = this;
                     $continuation.L$1 = fdsApp;
                     $continuation.label = 3;
                     suspendResult = this.transferData(blockData, blockLength, 0, 10.0, 86.0, true, $continuation);
                     if (suspendResult == coroutineSuspended) {
                        return coroutineSuspended;
                     }
                  }

                  transferDataResult = (Either)suspendResult;
               }

               Either $this$andThenKt$iv = transferDataResult;
               if ($this$andThenKt$iv.isLeft()) {
                  programmingResult = $this$andThenKt$iv.coerceLeft();
                  Intrinsics.checkNotNullExpressionValue(programmingResult, "{\n    this.coerceLeft()\n  }");
                  break label105;
               }

               Unit unitResult = (Unit)$this$andThenKt$iv.getRight();
               $continuation.L$0 = this;
               $continuation.L$1 = fdsApp;
               $continuation.label = 4;
               suspendResult = this.transferExit($continuation);
               if (suspendResult == coroutineSuspended) {
                  return coroutineSuspended;
               }
            }

            programmingResult = (Either)suspendResult;
         }

         Either $this$andThenKt$iv = programmingResult;
         if ($this$andThenKt$iv.isLeft()) {
            Either leftResult = $this$andThenKt$iv.coerceLeft();
            Intrinsics.checkNotNullExpressionValue(leftResult, "{\n    this.coerceLeft()\n  }");
            return leftResult;
         }

         Unit unitResult = (Unit)$this$andThenKt$iv.getRight();
         byte[] checksum = fdsApp.getChecksum();
         $continuation.L$0 = this;
         $continuation.L$1 = null;
         $continuation.label = 5;
         suspendResult = this.checkMemory(checksum, $continuation);
         if (suspendResult == coroutineSuspended) {
            return coroutineSuspended;
         }
      }

      Either $this$andThenKt$iv = (Either)suspendResult;
      Either eitherResult;
      if ($this$andThenKt$iv.isLeft()) {
         eitherResult = $this$andThenKt$iv.coerceLeft();
         Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n    this.coerceLeft()\n  }");
      } else {
         Unit unitResult = (Unit)$this$andThenKt$iv.getRight();
         this.get_progress().setValue(Boxing.boxInt(99));
         eitherResult = Either.right(Unit.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(eitherResult, "right(Unit)");
      }

      return eitherResult;
   }

   private final Object eraseMemory(Continuation<? super Either<ErrorResult, Unit>> $completion) {
      return this.getGateway().callPriority(this.getBase().getEraseMemory(), new byte[0], $completion);
   }

   private final Object requestDownload(boolean encrypted, Continuation<? super Either<ErrorResult, UShort>> $completion) {
      Bes2BasFlashAdapter.requestDownload$1 $continuation;
      label42: {
         if ($completion instanceof Bes2BasFlashAdapter.requestDownload$1) {
            $continuation = (Bes2BasFlashAdapter.requestDownload$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label42;
            }
         }

         $continuation = new Bes2BasFlashAdapter.requestDownload$1(this, $completion);
      }

      Either eitherResult;
      label36: {
         label35: {
            Object $result = $continuation.result;
            Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  byte[] $this$andThenKt$iv = new byte[]{0, 5, 64, 0};
                  byte[] memorySize = $this$andThenKt$iv;
                  if (encrypted) {
                     Bes2GatewayPriorityView encryptedGateway = this.getGateway();
                     Bes2UdsDataPoint.ICallable requestDownloadEncryptedPoint = this.getBase().getRequestDownloadEncrypted();
                     $continuation.label = 1;
                     // REKONSTRUIERT aus Bytecode: das Ergebnis des Suspend-Aufrufs wird NICHT vorher
                     // gecastet (Original-Bytecode 153: invokeinterface callPriority; 158: dup;
                     // 159: aload 14; 161: if_acmpne 174; 174: checkcast Either) - erst nach dem
                     // Vergleich mit COROUTINE_SUSPENDED wird auf Either gecastet.
                     Object encryptedResult = encryptedGateway.callPriority(requestDownloadEncryptedPoint, memorySize, $continuation);
                     if (encryptedResult == coroutineSuspended) {
                        return coroutineSuspended;
                     }
                     eitherResult = (Either)encryptedResult;
                     break label35;
                  }

                  Bes2GatewayPriorityView gatewayView = this.getGateway();
                  Bes2UdsDataPoint.ICallable requestDownloadPoint = this.getBase().getRequestDownload();
                  $continuation.label = 2;
                  // REKONSTRUIERT aus Bytecode: das Ergebnis des Suspend-Aufrufs wird NICHT vorher
                  // gecastet (Original-Bytecode 203: invokeinterface callPriority; 208: dup;
                  // 209: aload 14; 211: if_acmpne 224; 224: checkcast Either) - erst nach dem
                  // Vergleich mit COROUTINE_SUSPENDED wird auf Either gecastet.
                  Object downloadResult = gatewayView.callPriority(requestDownloadPoint, memorySize, $continuation);
                  if (downloadResult == coroutineSuspended) {
                     return coroutineSuspended;
                  }
                  eitherResult = (Either)downloadResult;
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  eitherResult = (Either)$result;
                  break label35;
               case 2:
                  ResultKt.throwOnFailure($result);
                  eitherResult = (Either)$result;
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            eitherResult = eitherResult;
            break label36;
         }

         eitherResult = eitherResult;
      }

      Either $this$andThenKt$iv = eitherResult;
      if ($this$andThenKt$iv.isLeft()) {
         eitherResult = $this$andThenKt$iv.coerceLeft();
         Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n    this.coerceLeft()\n  }");
      } else {
         byte[] data = (byte[])$this$andThenKt$iv.getRight();
         byte[] dataBytes = data;
         byte offset = 1;
         int dataLength = data.length;
         short blockLength = KotlinBruecke.UShort_constructor$impl(ByteBuffer.wrap(ArraysKt.copyOfRange(dataBytes, offset, dataLength)).getShort());
         offset = 2;
         eitherResult = Either.right(
            KotlinBruecke.UShort_box$impl(
               KotlinBruecke.UShort_constructor$impl(
                  (short)KotlinBruecke.UInt_constructor$impl(KotlinBruecke.UInt_constructor$impl(blockLength & 65535) - offset)
               )
            )
         );
         Intrinsics.checkNotNullExpressionValue(eitherResult, "right((blockLength - 2u).toUShort())");
      }

      return eitherResult;
   }

   private static final Bes2ComponentContext initializeComponent$lambda$0(Bes2ComponentContext it) {
      return it;
   }

   private static final Bes2ComponentContext initializeComponent$lambda$1(ErrorResult it) {
      return Bes2ComponentContext.UNSPECIFIED;
   }

   public static final Object access$eraseMemory(Bes2BasFlashAdapter $this, Continuation $completion) {
      return $this.eraseMemory($completion);
   }

   public static final Object access$requestDownload(Bes2BasFlashAdapter $this, boolean encrypted, Continuation $completion) {
      return $this.requestDownload(encrypted, $completion);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/programming/Bes2BasFlashAdapter$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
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
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/programming/Bes2BasFlashAdapter$Provider;",
            "",
            "get",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/programming/Bes2BasFlashAdapter;",
            "base",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BAS;",
            "eds-adapter-bes2"
      }
   )
   public interface Provider {
      @NotNull
      Bes2BasFlashAdapter get(@NotNull Bes2Uds.BAS base);
   }

   @DebugMetadata(
      f = "Bes2BasFlashAdapter.kt",
      l = {41, 43, 47},
      i = {0, 1},
      s = {"L$0", "L$0"},
      n = {"this", "this"},
      m = "initializeComponent",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2BasFlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class initializeComponent$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object result;
      final Bes2BasFlashAdapter this$0;
      int label;

      initializeComponent$1(Bes2BasFlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.initializeComponent(this);
      }
   }

   @DebugMetadata(
      f = "Bes2BasFlashAdapter.kt",
      l = {71, 73, 74, 75, 77},
      i = {0, 0, 1, 1, 2, 2, 3, 3, 4},
      s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0"},
      n = {"this", "fdsApp", "this", "fdsApp", "this", "fdsApp", "this", "fdsApp", "this"},
      m = "programApplicationSoftware",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2BasFlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class programApplicationSoftware$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object result;
      final Bes2BasFlashAdapter this$0;
      int label;

      programApplicationSoftware$1(Bes2BasFlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.programApplicationSoftware(null, this);
      }
   }

   @DebugMetadata(
      f = "Bes2BasFlashAdapter.kt",
      l = {91, 93},
      i = {},
      s = {},
      n = {},
      m = "requestDownload",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2BasFlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class requestDownload$1 extends ContinuationImpl {
      Object result;
      final Bes2BasFlashAdapter this$0;
      int label;

      requestDownload$1(Bes2BasFlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2BasFlashAdapter.access$requestDownload(this.this$0, false, this);
      }
   }
}
