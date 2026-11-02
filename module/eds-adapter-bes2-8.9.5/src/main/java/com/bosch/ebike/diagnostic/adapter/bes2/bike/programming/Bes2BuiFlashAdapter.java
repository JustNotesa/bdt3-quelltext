package com.bosch.ebike.diagnostic.adapter.bes2.bike.programming;

import com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2FlashAdapter;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.Bes2GatewayPriorityView;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2Uds;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2UdsDataPoint;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.UdsSession;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2CanBaudRate;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2FlashBlock;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2FlashData;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2FlashDataSet;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.UnsignedKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001c\u001dB\u0005\u00a2\u0006\u0002\u0010\u0003J-\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000fJ5\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0014J-\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0017H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0018J5\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001aH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u0002X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u001e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/programming/Bes2BuiFlashAdapter;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/base/AbstractBes2FlashAdapter;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BUI;",
         "()V",
         "base",
         "getBase",
         "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BUI;",
         "programApplicationSoftware",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "componentType",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
         "fdsApp",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2FlashDataSet;",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2FlashDataSet;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "programApplicationSoftwareBlock",
         "address",
         "",
         "data",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;[B[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "programComponent",
         "type",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2FlashData;",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2FlashData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "retry",
         "",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2FlashData;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "Companion",
         "Provider",
         "eds-adapter-bes2"
   }
)
public final class Bes2BuiFlashAdapter extends AbstractBes2FlashAdapter<Bes2Uds.BUI> {
   @NotNull
   public static final Bes2BuiFlashAdapter.Companion Companion = new Bes2BuiFlashAdapter.Companion(null);
   @NotNull
   private final Bes2Uds.BUI base = Bes2Uds.BUI.INSTANCE;
   public static final int TIMEOUT_RECONNECT_AFTER_HARD_RESET_MS = 10000;
   public static final int TIMEOUT_RECONNECT_AFTER_PROGRAMMING_SESSION_MS = 10000;
   public static final int MAX_RETRY = 3;
   public static final long HID_INTERVAL_FLASH = 2500000L;

   @NotNull
   public Bes2Uds.BUI getBase() {
      return this.base;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Nullable
   @Override
   public Object programComponent(@NotNull Bes2ComponentType type, @NotNull Bes2FlashData data, @NotNull Continuation<? super Either<ErrorResult, Unit>> $completion) {
      Bes2BuiFlashAdapter.programComponent$1 $continuation;
      label38: {
         if ($completion instanceof Bes2BuiFlashAdapter.programComponent$1) {
            $continuation = (Bes2BuiFlashAdapter.programComponent$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label38;
            }
         }

         $continuation = new Bes2BuiFlashAdapter.programComponent$1(this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      int retry;

      Either result = switch ($continuation.label) {
         case 0 -> {
            ResultKt.throwOnFailure($result);
            retry = 0;
            Either leftResult = Either.left(new ErrorResult());
            Intrinsics.checkNotNullExpressionValue(leftResult, "left(ErrorResult())");
            yield leftResult;
         }
         case 1 -> {
            retry = $continuation.I$0;
            data = (Bes2FlashData)$continuation.L$2;
            type = (Bes2ComponentType)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            yield (Either)$result;
         }
         default -> throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      };

      while (++retry <= 3 && result.isLeft()) {
         $continuation.L$0 = this;
         $continuation.L$1 = type;
         $continuation.L$2 = data;
         $continuation.I$0 = retry;
         $continuation.label = 1;
         Object programResult = this.programComponent(type, data, retry, $continuation);
         if (programResult == coroutineSuspended) {
            return coroutineSuspended;
         }

         result = (Either)programResult;
      }

      return result;
   }

   private final Object programComponent(Bes2ComponentType componentType, Bes2FlashData data, int retry, Continuation<? super Either<ErrorResult, Unit>> $completion) {
      Bes2BuiFlashAdapter.programComponent$2 $continuation;
      label69: {
         if ($completion instanceof Bes2BuiFlashAdapter.programComponent$2) {
            $continuation = (Bes2BuiFlashAdapter.programComponent$2)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label69;
            }
         }

         $continuation = new Bes2BuiFlashAdapter.programComponent$2(this, $completion);
      }

      Either result;
      label80: {
         Object coroutineSuspended;
         label81: {
            label57: {
               Object appSoftwareResult;
               label56: {
                  Object $result = $continuation.result;
                  coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch ($continuation.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        this.get_progress().setValue(Boxing.boxInt(0));
                        this.getUds().setHidMessageInterval(2500000L * retry);
                        UdsSession programmingSession = UdsSession.PROGRAMMING_SESSION;
                        $continuation.L$0 = this;
                        $continuation.L$1 = componentType;
                        $continuation.L$2 = data;
                        $continuation.label = 1;
                        if (this.startSessionAndWaitForReconnect(programmingSession, 10000, $continuation) == coroutineSuspended) {
                           return coroutineSuspended;
                        }
                        break;
                     case 1:
                        data = (Bes2FlashData)$continuation.L$2;
                        componentType = (Bes2ComponentType)$continuation.L$1;

                        ResultKt.throwOnFailure($result);
                        break;
                     case 2:
                        componentType = (Bes2ComponentType)$continuation.L$1;

                        ResultKt.throwOnFailure($result);
                        appSoftwareResult = $result;
                        break label56;
                     case 3:
                        result = (Either)$continuation.L$2;
                        componentType = (Bes2ComponentType)$continuation.L$1;

                        ResultKt.throwOnFailure($result);
                        break label57;
                     case 4:
                        result = (Either)$continuation.L$1;

                        ResultKt.throwOnFailure($result);
                        break label81;
                     case 5:
                        result = (Either)$continuation.L$1;

                        ResultKt.throwOnFailure($result);
                        break label80;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  this.getUds().selectProtocol(3);
                  Bes2FlashDataSet appData = data.getAppData();
                  $continuation.L$0 = this;
                  $continuation.L$1 = componentType;
                  $continuation.L$2 = null;
                  $continuation.label = 2;
                  appSoftwareResult = this.programApplicationSoftware(componentType, appData, $continuation);
                  if (appSoftwareResult == coroutineSuspended) {
                     return coroutineSuspended;
                  }
               }

               result = (Either)appSoftwareResult;
               $continuation.L$0 = this;
               $continuation.L$1 = componentType;
               $continuation.L$2 = result;
               $continuation.label = 3;
               if (this.hardResetWithReconnect(10000, $continuation) == coroutineSuspended) {
                  return coroutineSuspended;
               }
            }

            this.getUds().selectProtocol(1);
            if (componentType != Bes2ComponentType.COMP_BUI251 && componentType != Bes2ComponentType.COMP_BUI255) {
               break label80;
            }

            UdsSession extendedSession = UdsSession.EXTENDED_SESSION;
            $continuation.L$0 = this;
            $continuation.L$1 = result;
            $continuation.L$2 = null;
            $continuation.label = 4;
            if (this.startSessionWithRetry(extendedSession, $continuation) == coroutineSuspended) {
               return coroutineSuspended;
            }
         }

         Bes2GatewayPriorityView gatewayView = this.getGateway();
         Bes2UdsDataPoint.ICallable canInterfaceControlPoint = this.getBase().getCanInterfaceControl();
         Bes2CanBaudRate baudRate = Bes2CanBaudRate.BAUD_500k;
         $continuation.L$0 = this;
         $continuation.L$1 = result;
         $continuation.label = 5;
         if (gatewayView.callPriority(canInterfaceControlPoint, baudRate, $continuation) == coroutineSuspended) {
            return coroutineSuspended;
         }
      }

      if (result.isRight()) {
         this.get_progress().setValue(Boxing.boxInt(100));
      }

      return result;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private final Object programApplicationSoftware(
      Bes2ComponentType componentType, Bes2FlashDataSet fdsApp, Continuation<? super Either<ErrorResult, Unit>> $completion
   ) {
      Bes2BuiFlashAdapter.programApplicationSoftware$1 $continuation;
      label48: {
         if ($completion instanceof Bes2BuiFlashAdapter.programApplicationSoftware$1) {
            $continuation = (Bes2BuiFlashAdapter.programApplicationSoftware$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label48;
            }
         }

         $continuation = new Bes2BuiFlashAdapter.programApplicationSoftware$1(this, $completion);
      }

      Object appSoftwareResult;
      label54: {
         Object $result = $continuation.result;
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Iterator $this$andThenKt$iv;
         switch ($continuation.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               $this$andThenKt$iv = fdsApp.getBlocks().iterator();
               break;
            case 1:
               $this$andThenKt$iv = (Iterator)$continuation.L$3;
               fdsApp = (Bes2FlashDataSet)$continuation.L$2;
               componentType = (Bes2ComponentType)$continuation.L$1;

               ResultKt.throwOnFailure($result);
               Either result = (Either)$result;
               if (result.isLeft()) {
                  return result;
               }
               break;
            case 2:

               ResultKt.throwOnFailure($result);
               appSoftwareResult = $result;
               break label54;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         while ($this$andThenKt$iv.hasNext()) {
            Bes2FlashBlock block = (Bes2FlashBlock)$this$andThenKt$iv.next();
            byte[] address = block.getAddress();
            byte[] data = block.getData();
            $continuation.L$0 = this;
            $continuation.L$1 = componentType;
            $continuation.L$2 = fdsApp;
            $continuation.L$3 = $this$andThenKt$iv;
            $continuation.label = 1;
            appSoftwareResult = this.programApplicationSoftwareBlock(componentType, address, data, $continuation);
            if (appSoftwareResult == coroutineSuspended) {
               return coroutineSuspended;
            }

            Either result = (Either)appSoftwareResult;
            if (result.isLeft()) {
               return result;
            }
         }

         byte[] checksum = fdsApp.getChecksum();
         $continuation.L$0 = this;
         $continuation.L$1 = null;
         $continuation.L$2 = null;
         $continuation.L$3 = null;
         $continuation.label = 2;
         appSoftwareResult = this.checkMemory(checksum, $continuation);
         if (appSoftwareResult == coroutineSuspended) {
            return coroutineSuspended;
         }
      }

      Either $this$andThenKt$iv = (Either)appSoftwareResult;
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

   private final Object programApplicationSoftwareBlock(
      Bes2ComponentType componentType, byte[] address, byte[] data, Continuation<? super Either<ErrorResult, Unit>> $completion
   ) {
      Bes2BuiFlashAdapter.programApplicationSoftwareBlock$1 $continuation;
      label95: {
         if ($completion instanceof Bes2BuiFlashAdapter.programApplicationSoftwareBlock$1) {
            $continuation = (Bes2BuiFlashAdapter.programApplicationSoftwareBlock$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label95;
            }
         }

         $continuation = new Bes2BuiFlashAdapter.programApplicationSoftwareBlock$1(this, $completion);
      }

      Object coroutineSuspended;
      Either eitherResult;
      label108: {
         label99: {
            label109: {
               label100: {
                  label80: {
                     label79: {
                        Object $result = $continuation.result;
                        coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch ($continuation.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);
                              if (componentType == Bes2ComponentType.COMP_BUI210
                                 || componentType == Bes2ComponentType.COMP_BUI215
                                 || componentType == Bes2ComponentType.COMP_CUI100) {
                                 $continuation.L$0 = this;
                                 $continuation.L$1 = address;
                                 $continuation.L$2 = data;
                                 $continuation.label = 1;
                                 // REKONSTRUIERT aus Bytecode: der checkcast auf Either steht im
                                 // Original NACH dem Vergleich mit COROUTINE_SUSPENDED
                                 // (165: invokevirtual eraseMemory; 168: dup; 169: aload 12;
                                 // 171: if_acmpne 211; ... 211: checkcast Either).
                                 Object eraseResult = this.eraseMemory(address, 212992, $continuation);
                                 if (eraseResult == coroutineSuspended) {
                                    return coroutineSuspended;
                                 }

                                 eitherResult = (Either)eraseResult;
                                 break label79;
                              }

                              $continuation.L$0 = this;
                              $continuation.L$1 = address;
                              $continuation.L$2 = data;
                              $continuation.label = 2;
                              // REKONSTRUIERT aus Bytecode: der checkcast auf Either steht im
                              // Original NACH dem Vergleich mit COROUTINE_SUSPENDED
                              // (248: invokevirtual eraseMemory; 251: dup; 252: aload 12;
                              // 254: if_acmpne 294; ... 294: checkcast Either).
                              Object eraseResult = this.eraseMemory(address, 229376, $continuation);
                              if (eraseResult == coroutineSuspended) {
                                 return coroutineSuspended;
                              }

                              eitherResult = (Either)eraseResult;
                              break;
                           case 1:
                              data = (byte[])$continuation.L$2;
                              address = (byte[])$continuation.L$1;

                              ResultKt.throwOnFailure($result);
                              eitherResult = (Either)$result;
                              break label79;
                           case 2:
                              data = (byte[])$continuation.L$2;
                              address = (byte[])$continuation.L$1;

                              ResultKt.throwOnFailure($result);
                              eitherResult = (Either)$result;
                              break;
                           case 3: {
                              data = (byte[])$continuation.L$1;

                              ResultKt.throwOnFailure($result);
                              eitherResult = (Either)$result;
                              break label100;
                           }
                           case 4: {

                              ResultKt.throwOnFailure($result);
                              eitherResult = (Either)$result;
                              break label99;
                           }
                           case 5: {
                              ResultKt.throwOnFailure($result);
                              return (Either)$result;
                           }
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        eitherResult = eitherResult;
                        break label80;
                     }

                     eitherResult = eitherResult;
                  }

                  Either $this$andThenKt$iv = eitherResult;
                  if ($this$andThenKt$iv.isLeft()) {
                     eitherResult = $this$andThenKt$iv.coerceLeft();
                     Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n    this.coerceLeft()\n  }");
                     break label109;
                  }

                  Unit unitResult = (Unit)$this$andThenKt$iv.getRight();
                  this.get_progress().setValue(Boxing.boxInt(2));
                  int dataLength = data.length;
                  $continuation.L$0 = this;
                  $continuation.L$1 = data;
                  $continuation.L$2 = null;
                  $continuation.label = 3;
                  // REKONSTRUIERT aus Bytecode: der checkcast auf Either steht im Original
                  // NACH dem Vergleich mit COROUTINE_SUSPENDED (381: invokevirtual
                  // requestDownload; 384: dup; 385: aload 12; 387: if_acmpne 424;
                  // ... 424: checkcast Either).
                  Object downloadResult = this.requestDownload(address, dataLength, false, $continuation);
                  if (downloadResult == coroutineSuspended) {
                     return coroutineSuspended;
                  }

                  eitherResult = (Either)downloadResult;
               }

               eitherResult = eitherResult;
            }

            Either $this$andThenKt$iv = eitherResult;
            if ($this$andThenKt$iv.isLeft()) {
               eitherResult = $this$andThenKt$iv.coerceLeft();
               Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n    this.coerceLeft()\n  }");
               break label108;
            }

            short blockLength = KotlinBruecke.UShort_unbox$impl((UShort)$this$andThenKt$iv.getRight());
            byte zeroByte = 0;
            int transferBlockLength = UnsignedKt.uintCompare(KotlinBruecke.UInt_constructor$impl(blockLength & 65535), zeroByte) > 0 ? blockLength & 65535 : 56;
            $continuation.L$0 = this;
            $continuation.L$1 = null;
            $continuation.L$2 = null;
            $continuation.label = 4;
            // REKONSTRUIERT aus Bytecode: der checkcast auf Either steht im Original
            // NACH dem Vergleich mit COROUTINE_SUSPENDED (539: invokevirtual transferData;
            // 542: dup; 543: aload 12; 545: if_acmpne 573; ... 573: checkcast Either).
            Object transferResult = this.transferData(data, transferBlockLength, 1, 3.0, 97.0, false, $continuation);
            if (transferResult == coroutineSuspended) {
               return coroutineSuspended;
            }

            eitherResult = (Either)transferResult;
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
         this.get_progress().setValue(Boxing.boxInt(98));
         $continuation.L$0 = null;
         $continuation.L$1 = null;
         $continuation.L$2 = null;
         $continuation.label = 5;
         // REKONSTRUIERT aus Bytecode: der checkcast auf Either steht im Original
         // NACH dem Vergleich mit COROUTINE_SUSPENDED (658: invokevirtual transferExit;
         // 661: dup; 662: aload 12; 664: if_acmpne 683; ... 683: checkcast Either).
         Object transferExitResult = this.transferExit($continuation);
         if (transferExitResult == coroutineSuspended) {
            return coroutineSuspended;
         }

         eitherResult = (Either)transferExitResult;
         return eitherResult;
      }
   }

   public static final Object access$programComponent(
      Bes2BuiFlashAdapter $this, Bes2ComponentType componentType, Bes2FlashData data, int retry, Continuation $completion
   ) {
      return $this.programComponent(componentType, data, retry, $completion);
   }

   public static final Object access$programApplicationSoftware(
      Bes2BuiFlashAdapter $this, Bes2ComponentType componentType, Bes2FlashDataSet fdsApp, Continuation $completion
   ) {
      return $this.programApplicationSoftware(componentType, fdsApp, $completion);
   }

   public static final Object access$programApplicationSoftwareBlock(
      Bes2BuiFlashAdapter $this, Bes2ComponentType componentType, byte[] address, byte[] data, Continuation $completion
   ) {
      return $this.programApplicationSoftwareBlock(componentType, address, data, $completion);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/programming/Bes2BuiFlashAdapter$Companion;",
            "",
            "()V",
            "HID_INTERVAL_FLASH",
            "",
            "MAX_RETRY",
            "",
            "TIMEOUT_RECONNECT_AFTER_HARD_RESET_MS",
            "TIMEOUT_RECONNECT_AFTER_PROGRAMMING_SESSION_MS",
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
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/programming/Bes2BuiFlashAdapter$Provider;",
            "",
            "get",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/programming/Bes2BuiFlashAdapter;",
            "base",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BUI;",
            "eds-adapter-bes2"
      }
   )
   public interface Provider {
      @NotNull
      Bes2BuiFlashAdapter get(@NotNull Bes2Uds.BUI base);
   }

   @DebugMetadata(
      f = "Bes2BuiFlashAdapter.kt",
      l = {96, 103},
      i = {0, 0, 0, 1},
      s = {"L$0", "L$1", "L$2", "L$0"},
      n = {"this", "componentType", "fdsApp", "this"},
      m = "programApplicationSoftware",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2BuiFlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class programApplicationSoftware$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object L$2;
      Object L$3;
      Object result;
      final Bes2BuiFlashAdapter this$0;
      int label;

      programApplicationSoftware$1(Bes2BuiFlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2BuiFlashAdapter.access$programApplicationSoftware(this.this$0, null, null, this);
      }
   }

   @DebugMetadata(
      f = "Bes2BuiFlashAdapter.kt",
      l = {120, 122, 126, 130, 134},
      i = {0, 0, 0, 1, 1, 1, 2, 2, 3},
      s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0"},
      n = {"this", "address", "data", "this", "address", "data", "this", "data", "this"},
      m = "programApplicationSoftwareBlock",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2BuiFlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class programApplicationSoftwareBlock$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object L$2;
      Object result;
      final Bes2BuiFlashAdapter this$0;
      int label;

      programApplicationSoftwareBlock$1(Bes2BuiFlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2BuiFlashAdapter.access$programApplicationSoftwareBlock(this.this$0, null, null, null, this);
      }
   }

   @DebugMetadata(
      f = "Bes2BuiFlashAdapter.kt",
      l = 45,
      i = {0, 0, 0, 0},
      s = {"L$0", "L$1", "L$2", "I$0"},
      n = {"this", "type", "data", "retry"},
      m = "programComponent",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2BuiFlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class programComponent$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object L$2;
      int I$0;
      Object result;
      final Bes2BuiFlashAdapter this$0;
      int label;

      programComponent$1(Bes2BuiFlashAdapter this$0, Continuation $completion) {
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
      f = "Bes2BuiFlashAdapter.kt",
      l = {58, 64, 67, 74, 75},
      i = {0, 0, 0, 1, 1, 2, 2, 2, 3, 3, 4, 4},
      s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1"},
      n = {"this", "componentType", "data", "this", "componentType", "this", "componentType", "result", "this", "result", "this", "result"},
      m = "programComponent",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2BuiFlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class programComponent$2 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object L$2;
      Object result;
      final Bes2BuiFlashAdapter this$0;
      int label;

      programComponent$2(Bes2BuiFlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2BuiFlashAdapter.access$programComponent(this.this$0, null, null, 0, this);
      }
   }
}
