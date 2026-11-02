package com.bosch.ebike.diagnostic.adapter.bes2.bike.programming;

import com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2FlashAdapter;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2ComponentAddresses;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.UdsSession;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Bes2Device;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2FlashBlock;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2FlashData;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2FlashDataSet;
import com.bosch.ebike.diagnostic.service.bes2.security.api.AccessLevel;
import java.nio.ByteBuffer;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.UShort;
import kotlin.Unit;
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
   d1 = "\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000 **\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001*B\u0005\u00a2\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\t\u001a\u00020\nH\u0014JM\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0015J5\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0019J\u001d\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0094@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u001bJ%\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u001d\u001a\u00020\u0018H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u001eJ%\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010 \u001a\u00020\u0018H\u0094@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u001eJ-\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\"\u001a\u00020#2\u0006\u0010\t\u001a\u00020\nH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010$J-\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\"\u001a\u00020%2\u0006\u0010\t\u001a\u00020\nH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010&J\u0011\u0010'\u001a\u00020\bH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u001bJ%\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\t\u001a\u00020\nH\u0094@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010)\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006+",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/programming/Bes2UdsFlashAdapter;",
         "T",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/base/AbstractBes2FlashAdapter;",
         "()V",
         "checkDataConsistency",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "data",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2FlashData;",
         "downloadDataSegment",
         "encrypted",
         "",
         "address",
         "",
         "size",
         "",
         "stepStart",
         "",
         "stepSize",
         "(Z[B[BIDDLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "downloadFlashDataSet",
         "flashData",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2FlashDataSet;",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2FlashDataSet;DDLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "initializeComponent",
         "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "loadFlashDriver",
         "fdsBoot",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2FlashDataSet;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "programApplicationSoftware",
         "fdsApp",
         "programComponent",
         "type",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Bes2Device;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Bes2Device;Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2FlashData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2FlashData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "restartAfterProgramming",
         "updateComponent",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2FlashData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "Companion",
         "eds-adapter-bes2"
   }
)
public abstract class Bes2UdsFlashAdapter<T extends Bes2ComponentAddresses> extends AbstractBes2FlashAdapter<T> {
   @NotNull
   public static final Bes2UdsFlashAdapter.Companion Companion = new Bes2UdsFlashAdapter.Companion(null);
   private static final Logger LOGGER = LoggerFactory.getLogger(Bes2UdsFlashAdapter.class);
   public static final int MAX_RETRY = 3;
   public static final int TIMEOUT_HARD_RESET_MS = 5000;

   @Nullable
   @Override
   public Object programComponent(
      @NotNull Bes2ComponentType type, @NotNull Bes2FlashData data, @NotNull Continuation<? super Either<ErrorResult, Unit>> $completion
   ) {
      return programComponent$suspendImpl(this, type, data, $completion);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static Object programComponent$suspendImpl(Bes2UdsFlashAdapter $this, Bes2ComponentType type, Bes2FlashData data, Continuation $completion) {
      Bes2UdsFlashAdapter.programComponent$1 $continuation;
      label66: {
         if ($completion instanceof Bes2UdsFlashAdapter.programComponent$1) {
            $continuation = (Bes2UdsFlashAdapter.programComponent$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label66;
            }
         }

         $continuation = new Bes2UdsFlashAdapter.programComponent$1($this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      int retry;
      Either result;
      switch ($continuation.label) {
         case 0: {
            ResultKt.throwOnFailure($result);
            Either $this$andThenKt$iv = $this.checkDataConsistency(data);
            if ($this$andThenKt$iv.isLeft()) {
               Either leftResult = $this$andThenKt$iv.coerceLeft();
               Intrinsics.checkNotNullExpressionValue(leftResult, "{\n    this.coerceLeft()\n  }");
               return leftResult;
            }

            Unit unitResult = (Unit)$this$andThenKt$iv.getRight();
            retry = 0;
            Either initialLeftResult = Either.left(new ErrorResult());
            Intrinsics.checkNotNullExpressionValue(initialLeftResult, "left(ErrorResult())");
            result = initialLeftResult;
            break;
         }
         case 1: {
            retry = $continuation.I$0;
            data = (Bes2FlashData)$continuation.L$2;
            type = (Bes2ComponentType)$continuation.L$1;
            $this = (Bes2UdsFlashAdapter)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            Either $this$andThenKt$iv = (Either)$result;
            boolean andThenFlag = false;
            Either eitherResult;
            if ($this$andThenKt$iv.isLeft()) {
               eitherResult = $this$andThenKt$iv.coerceLeft();
               Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n    this.coerceLeft()\n  }");
            } else {
               Unit unitResult = (Unit)$this$andThenKt$iv.getRight();
               boolean andThenMarker = false;
               Bes2Device obcDeviceType = $this.getObcDeviceType(type);
               $continuation.L$0 = $this;
               $continuation.L$1 = type;
               $continuation.L$2 = data;
               $continuation.I$0 = retry;
               $continuation.label = 2;
               // REKONSTRUIERT aus Bytecode: der checkcast auf Either steht im Original NACH dem
               // Vergleich mit COROUTINE_SUSPENDED (394: invokespecial programComponent; 397: dup;
               // 398: aload 14; 400: if_acmpne 459; ... 459: checkcast Either). Der Cast darf
               // deshalb erst nach der Suspend-Pruefung erfolgen.
               Object programResult = $this.programComponent(obcDeviceType, data, $continuation);
               if (programResult == coroutineSuspended) {
                  return coroutineSuspended;
               }

               eitherResult = (Either)programResult;
            }

            result = eitherResult;
            break;
         }
         case 2: {
            retry = $continuation.I$0;
            data = (Bes2FlashData)$continuation.L$2;
            type = (Bes2ComponentType)$continuation.L$1;
            $this = (Bes2UdsFlashAdapter)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            result = (Either)$result;
            break;
         }
         default: {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      while (++retry <= 3 && result.isLeft()) {
         Logger infoLogger = LOGGER;
         Object[] infoArgs = new Object[]{type, Boxing.boxInt(retry), Boxing.boxInt(3)};
         infoLogger.info("{} - Start firmware update try {} of {}", infoArgs);
         $continuation.L$0 = $this;
         $continuation.L$1 = type;
         $continuation.L$2 = data;
         $continuation.I$0 = retry;
         $continuation.label = 1;
         Object initializeResult = $this.initializeComponent($continuation);
         if (initializeResult == coroutineSuspended) {
            return coroutineSuspended;
         }

         Either $this$andThenKt$iv = (Either)initializeResult;
         Either eitherResult;
         if ($this$andThenKt$iv.isLeft()) {
            eitherResult = $this$andThenKt$iv.coerceLeft();
            Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n    this.coerceLeft()\n  }");
         } else {
            Unit unitResult = (Unit)$this$andThenKt$iv.getRight();
            Bes2Device obcDeviceType = $this.getObcDeviceType(type);
            $continuation.L$0 = $this;
            $continuation.L$1 = type;
            $continuation.L$2 = data;
            $continuation.I$0 = retry;
            $continuation.label = 2;
            // REKONSTRUIERT aus Bytecode: der checkcast auf Either steht im Original NACH dem
            // Vergleich mit COROUTINE_SUSPENDED (394: invokespecial programComponent; 397: dup;
            // 398: aload 14; 400: if_acmpne 459; ... 459: checkcast Either).
            Object programResult = $this.programComponent(obcDeviceType, data, $continuation);
            if (programResult == coroutineSuspended) {
               return coroutineSuspended;
            }

            eitherResult = (Either)programResult;
         }

         result = eitherResult;
      }

      return result;
   }

   @Nullable
   protected Object initializeComponent(@NotNull Continuation<? super Either<ErrorResult, Unit>> $completion) {
      return initializeComponent$suspendImpl(this, $completion);
   }

   static Object initializeComponent$suspendImpl(Bes2UdsFlashAdapter $this, Continuation $completion) {
      Either rightResult = Either.right(Unit.INSTANCE);
      Intrinsics.checkNotNullExpressionValue(rightResult, "right(Unit)");
      return rightResult;
   }

   private final Object programComponent(Bes2Device type, Bes2FlashData data, Continuation<? super Either<ErrorResult, Unit>> $completion) {
      Bes2UdsFlashAdapter.programComponent$3 $continuation;
      label83: {
         if ($completion instanceof Bes2UdsFlashAdapter.programComponent$3) {
            $continuation = (Bes2UdsFlashAdapter.programComponent$3)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label83;
            }
         }

         $continuation = new Bes2UdsFlashAdapter.programComponent$3(this, $completion);
      }

      Either result;
      label76: {
         Object coroutineSuspended;
         Either eitherResult;
         label95: {
            label87: {
               label96: {
                  label88: {
                     label69: {
                        label89: {
                           Object $result = $continuation.result;
                           coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           switch ($continuation.label) {
                              case 0:
                                 ResultKt.throwOnFailure($result);
                                 this.get_progress().setValue(Boxing.boxInt(1));
                                 LOGGER.info("{} - Prepare programming", Reflection.getOrCreateKotlinClass(this.getBase().getClass()).getSimpleName());
                                 $continuation.L$0 = this;
                                 $continuation.L$1 = type;
                                 $continuation.L$2 = data;
                                 $continuation.label = 1;
                                 // REKONSTRUIERT aus Bytecode: der checkcast auf Either steht im Original
                                 // NACH dem Vergleich mit COROUTINE_SUSPENDED (174: invokevirtual
                                 // prepareProgramming; 177: dup; 178: aload 10; 180: if_acmpne 220;
                                 // ... 220: checkcast Either).
                                 Object prepareProgrammingResult = this.prepareProgramming($continuation);
                                 if (prepareProgrammingResult == coroutineSuspended) {
                                    return coroutineSuspended;
                                 }

                                 eitherResult = (Either)prepareProgrammingResult;
                                 break;
                              case 1:
                                 data = (Bes2FlashData)$continuation.L$2;
                                 type = (Bes2Device)$continuation.L$1;

                                 ResultKt.throwOnFailure($result);
                                 eitherResult = (Either)$result;
                                 break;
                              case 2: {
                                 data = (Bes2FlashData)$continuation.L$2;
                                 type = (Bes2Device)$continuation.L$1;

                                 ResultKt.throwOnFailure($result);
                                 eitherResult = (Either)$result;
                                 break label89;
                              }
                              case 3: {
                                 data = (Bes2FlashData)$continuation.L$1;

                                 ResultKt.throwOnFailure($result);
                                 eitherResult = (Either)$result;
                                 break label88;
                              }
                              case 4: {

                                 ResultKt.throwOnFailure($result);
                                 eitherResult = (Either)$result;
                                 break label87;
                              }
                              case 5:
                                 result = (Either)$continuation.L$1;

                                 ResultKt.throwOnFailure($result);
                                 break label76;
                              default:
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           Either $this$andThenKt$iv = eitherResult;
                           if ($this$andThenKt$iv.isLeft()) {
                              eitherResult = $this$andThenKt$iv.coerceLeft();
                              Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n    this.coerceLeft()\n  }");
                              break label69;
                           }

                           Unit unitResult = (Unit)$this$andThenKt$iv.getRight();
                           this.get_progress().setValue(Boxing.boxInt(2));
                           LOGGER.info("{} - Start programming session", Reflection.getOrCreateKotlinClass(this.getBase().getClass()).getSimpleName());
                           UdsSession session = UdsSession.PROGRAMMING_SESSION;
                           $continuation.L$0 = this;
                           $continuation.L$1 = type;
                           $continuation.L$2 = data;
                           $continuation.label = 2;
                           // REKONSTRUIERT aus Bytecode: der checkcast auf Either steht im Original
                           // NACH dem Vergleich mit COROUTINE_SUSPENDED (331: invokevirtual
                           // startSessionWithRetry; 334: dup; 335: aload 10; 337: if_acmpne 383;
                           // ... 383: checkcast Either).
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
                        break label96;
                     }

                     Unit unitResult = (Unit)$this$andThenKt$iv.getRight();
                     this.get_progress().setValue(Boxing.boxInt(3));
                     LOGGER.info("{} - Security access", Reflection.getOrCreateKotlinClass(this.getBase().getClass()).getSimpleName());
                     AccessLevel level = AccessLevel.LEVEL0;
                     $continuation.L$0 = this;
                     $continuation.L$1 = data;
                     $continuation.L$2 = null;
                     $continuation.label = 3;
                     // REKONSTRUIERT aus Bytecode: der checkcast auf Either steht im Original
                     // NACH dem Vergleich mit COROUTINE_SUSPENDED (496: invokevirtual
                     // securityAccessWithRetry; 499: dup; 500: aload 10; 502: if_acmpne 539;
                     // ... 539: checkcast Either). Der Cast darf erst nach der
                     // Suspend-Pruefung erfolgen.
                     Object securityAccessResult = this.securityAccessWithRetry(level, type, $continuation);
                     if (securityAccessResult == coroutineSuspended) {
                        return coroutineSuspended;
                     }

                     eitherResult = (Either)securityAccessResult;
                  }

                  eitherResult = eitherResult;
               }

               Either $this$andThenKt$iv = eitherResult;
               if ($this$andThenKt$iv.isLeft()) {
                  eitherResult = $this$andThenKt$iv.coerceLeft();
                  Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n    this.coerceLeft()\n  }");
                  break label95;
               }

               Unit unitResult = (Unit)$this$andThenKt$iv.getRight();
               this.get_progress().setValue(Boxing.boxInt(4));
               LOGGER.info("{} - Start update", Reflection.getOrCreateKotlinClass(this.getBase().getClass()).getSimpleName());
               $continuation.L$0 = this;
               $continuation.L$1 = null;
               $continuation.L$2 = null;
               $continuation.label = 4;
               // REKONSTRUIERT aus Bytecode: der checkcast auf Either steht im Original
               // NACH dem Vergleich mit COROUTINE_SUSPENDED (649: invokevirtual
               // updateComponent; 652: dup; 653: aload 10; 655: if_acmpne 683;
               // ... 683: checkcast Either).
               Object updateResult = this.updateComponent(data, $continuation);
               if (updateResult == coroutineSuspended) {
                  return coroutineSuspended;
               }

               eitherResult = (Either)updateResult;
            }

            eitherResult = eitherResult;
         }

         result = eitherResult;
         $continuation.L$0 = this;
         $continuation.L$1 = result;
         $continuation.L$2 = null;
         $continuation.label = 5;
         if (this.restartAfterProgramming($continuation) == coroutineSuspended) {
            return coroutineSuspended;
         }
      }

      Either finalResult;
      if (result.isRight()) {
         this.get_progress().setValue(Boxing.boxInt(100));
         finalResult = Either.right(Unit.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(finalResult, "{\n      _progress.value \u2026 Either.right(Unit)\n    }");
      } else {
         finalResult = result;
      }

      return finalResult;
   }

   @Nullable
   public Object restartAfterProgramming(@NotNull Continuation<? super Unit> $completion) {
      return restartAfterProgramming$suspendImpl(this, $completion);
   }

   static Object restartAfterProgramming$suspendImpl(Bes2UdsFlashAdapter $this, Continuation $completion) {
      Bes2UdsFlashAdapter.restartAfterProgramming$1 $continuation;
      label37: {
         if ($completion instanceof Bes2UdsFlashAdapter.restartAfterProgramming$1) {
            $continuation = (Bes2UdsFlashAdapter.restartAfterProgramming$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label37;
            }
         }

         $continuation = new Bes2UdsFlashAdapter.restartAfterProgramming$1($this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object resetResult;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            LOGGER.info("{} - Hard reset", Reflection.getOrCreateKotlinClass($this.getBase().getClass()).getSimpleName());
            $continuation.L$0 = $this;
            $continuation.label = 1;
            resetResult = $this.hardResetWithReconnect(5000, $continuation);
            if (resetResult == coroutineSuspended) {
               return coroutineSuspended;
            }
            break;
         case 1:
            $this = (Bes2UdsFlashAdapter)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            resetResult = $result;
            break;
         case 2:
            ResultKt.throwOnFailure($result);
            return Unit.INSTANCE;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Either $this$andThenKt$iv = (Either)resetResult;
      if ($this$andThenKt$iv.isLeft()) {
         Intrinsics.checkNotNullExpressionValue($this$andThenKt$iv.coerceLeft(), "{\n    this.coerceLeft()\n  }");
      } else {
         Unit unitResult = (Unit)$this$andThenKt$iv.getRight();
         LOGGER.info("{} - Start extended session", Reflection.getOrCreateKotlinClass($this.getBase().getClass()).getSimpleName());
         UdsSession session = UdsSession.EXTENDED_SESSION;
         $continuation.L$0 = null;
         $continuation.label = 2;
         if ($this.startSessionWithRetry(session, $continuation) == coroutineSuspended) {
            return coroutineSuspended;
         }
      }

      return Unit.INSTANCE;
   }

   @Nullable
   protected Object updateComponent(@NotNull Bes2FlashData data, @NotNull Continuation<? super Either<ErrorResult, Unit>> $completion) {
      return updateComponent$suspendImpl(this, data, $completion);
   }

   static Object updateComponent$suspendImpl(Bes2UdsFlashAdapter $this, Bes2FlashData data, Continuation $completion) {
      Bes2UdsFlashAdapter.updateComponent$1 $continuation;
      label76: {
         if ($completion instanceof Bes2UdsFlashAdapter.updateComponent$1) {
            $continuation = (Bes2UdsFlashAdapter.updateComponent$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label76;
            }
         }

         $continuation = new Bes2UdsFlashAdapter.updateComponent$1($this, $completion);
      }

      Either eitherResult;
      label87: {
         label79: {
            Object coroutineSuspended;
            label88: {
               label82: {
                  label63: {
                     label81: {
                        Object $result = $continuation.result;
                        coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch ($continuation.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);
                              $this.getUds().selectProtocol(4);
                              $continuation.L$0 = $this;
                              $continuation.L$1 = data;
                              $continuation.label = 1;
                              // REKONSTRUIERT aus Bytecode: der checkcast auf Either steht im
                              // Original NACH dem Vergleich mit COROUTINE_SUSPENDED
                              // (137: invokevirtual writeFingerprint; 140: dup; 141: aload 10;
                              // 143: if_acmpne 174; ... 174: checkcast Either).
                              Object writeResult = $this.writeFingerprint($continuation);
                              if (writeResult == coroutineSuspended) {
                                 return coroutineSuspended;
                              }

                              eitherResult = (Either)writeResult;
                              break;
                           case 1:
                              data = (Bes2FlashData)$continuation.L$1;
                              $this = (Bes2UdsFlashAdapter)$continuation.L$0;
                              ResultKt.throwOnFailure($result);
                              eitherResult = (Either)$result;
                              break;
                           case 2: {
                              data = (Bes2FlashData)$continuation.L$1;
                              $this = (Bes2UdsFlashAdapter)$continuation.L$0;
                              ResultKt.throwOnFailure($result);
                              eitherResult = (Either)$result;
                              break label81;
                           }
                           case 3: {
                              $this = (Bes2UdsFlashAdapter)$continuation.L$0;
                              ResultKt.throwOnFailure($result);
                              eitherResult = (Either)$result;
                              break label82;
                           }
                           case 4: {
                              $this = (Bes2UdsFlashAdapter)$continuation.L$0;
                              ResultKt.throwOnFailure($result);
                              eitherResult = (Either)$result;
                              break label79;
                           }
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        Either $this$andThenKt$iv = eitherResult;
                        if ($this$andThenKt$iv.isLeft()) {
                           eitherResult = $this$andThenKt$iv.coerceLeft();
                           Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n    this.coerceLeft()\n  }");
                           break label63;
                        }

                        Unit unitResult = (Unit)$this$andThenKt$iv.getRight();
                        $this.get_progress().setValue(Boxing.boxInt(5));
                        if (data.getFblData() == null) {
                           eitherResult = Either.right(Unit.INSTANCE);
                           Intrinsics.checkNotNullExpressionValue(eitherResult, "{ // Some components so \u2026ither.right(Unit)\n      }");
                           break label63;
                        }

                        Bes2FlashDataSet fdsBoot = data.getFblData();
                        Intrinsics.checkNotNull(fdsBoot);
                        $continuation.L$0 = $this;
                        $continuation.L$1 = data;
                        $continuation.label = 2;
                        // REKONSTRUIERT aus Bytecode: der checkcast auf Either steht im
                        // Original NACH dem Vergleich mit COROUTINE_SUSPENDED
                        // (265: invokespecial loadFlashDriver; 268: dup; 271: aload 10;
                        // 273: if_acmpne 308; ... 308: checkcast Either).
                        Object loadDriverResult = $this.loadFlashDriver(fdsBoot, $continuation);
                        if (loadDriverResult == coroutineSuspended) {
                           return coroutineSuspended;
                        }

                        eitherResult = (Either)loadDriverResult;
                     }

                     eitherResult = eitherResult;
                  }

                  Either $this$andThenKt$iv = eitherResult;
                  if ($this$andThenKt$iv.isLeft()) {
                     eitherResult = $this$andThenKt$iv.coerceLeft();
                     Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n    this.coerceLeft()\n  }");
                     break label88;
                  }

                  Unit unitResult = (Unit)$this$andThenKt$iv.getRight();
                  Bes2FlashDataSet fdsApp = data.getAppData();
                  $continuation.L$0 = $this;
                  $continuation.L$1 = null;
                  $continuation.label = 3;
                  // REKONSTRUIERT aus Bytecode: der checkcast auf Either steht im Original
                  // NACH dem Vergleich mit COROUTINE_SUSPENDED (393: invokevirtual
                  // programApplicationSoftware; 396: dup; 397: aload 10; 399: if_acmpne 427;
                  // ... 427: checkcast Either).
                  Object programApplicationResult = $this.programApplicationSoftware(fdsApp, $continuation);
                  if (programApplicationResult == coroutineSuspended) {
                     return coroutineSuspended;
                  }

                  eitherResult = (Either)programApplicationResult;
               }

               eitherResult = eitherResult;
            }

            Either $this$andThenKt$iv = eitherResult;
            if ($this$andThenKt$iv.isLeft()) {
               eitherResult = $this$andThenKt$iv.coerceLeft();
               Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n    this.coerceLeft()\n  }");
               break label87;
            }

            Unit unitResult = (Unit)$this$andThenKt$iv.getRight();
            $continuation.L$0 = $this;
            $continuation.L$1 = null;
            $continuation.label = 4;
            // REKONSTRUIERT aus Bytecode: der checkcast auf Either steht im Original
            // NACH dem Vergleich mit COROUTINE_SUSPENDED (491: invokevirtual
            // checkProgrammingDependencies; 494: dup; 495: aload 10; 497: if_acmpne 525;
            // ... 525: checkcast Either).
            Object dependenciesResult = $this.checkProgrammingDependencies($continuation);
            if (dependenciesResult == coroutineSuspended) {
               return coroutineSuspended;
            }

            eitherResult = (Either)dependenciesResult;
         }

         Either result = eitherResult;
         $this.get_progress().setValue(Boxing.boxInt(100));
         eitherResult = result;
      }

      Either result = eitherResult;
      $this.getUds().selectProtocol(1);
      return result;
   }

   private final Object loadFlashDriver(Bes2FlashDataSet fdsBoot, Continuation<? super Either<ErrorResult, Unit>> $completion) {
      Bes2UdsFlashAdapter.loadFlashDriver$1 $continuation;
      label42: {
         if ($completion instanceof Bes2UdsFlashAdapter.loadFlashDriver$1) {
            $continuation = (Bes2UdsFlashAdapter.loadFlashDriver$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label42;
            }
         }

         $continuation = new Bes2UdsFlashAdapter.loadFlashDriver$1(this, $completion);
      }

      Object suspendResult;
      label46: {
         Object $result = $continuation.result;
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch ($continuation.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               LOGGER.info("Load flash driver for {}", Reflection.getOrCreateKotlinClass(this.getBase().getClass()).getSimpleName());
               $continuation.L$0 = this;
               $continuation.L$1 = fdsBoot;
               $continuation.label = 1;
               suspendResult = this.downloadFlashDataSet(fdsBoot, 0.0, 4.0, $continuation);
               if (suspendResult == coroutineSuspended) {
                  return coroutineSuspended;
               }
               break;
            case 1:
               fdsBoot = (Bes2FlashDataSet)$continuation.L$1;

               ResultKt.throwOnFailure($result);
               suspendResult = $result;
               break;
            case 2:

               ResultKt.throwOnFailure($result);
               suspendResult = $result;
               break label46;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         Either $this$andThenKt$iv = (Either)suspendResult;
         if ($this$andThenKt$iv.isLeft()) {
            Either leftResult = $this$andThenKt$iv.coerceLeft();
            Intrinsics.checkNotNullExpressionValue(leftResult, "{\n    this.coerceLeft()\n  }");
            return leftResult;
         }

         Unit unitResult = (Unit)$this$andThenKt$iv.getRight();
         this.get_progress().setValue(Boxing.boxInt(6));
         byte[] checksum = fdsBoot.getChecksum();
         $continuation.L$0 = this;
         $continuation.L$1 = null;
         $continuation.label = 2;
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
         this.get_progress().setValue(Boxing.boxInt(7));
         eitherResult = Either.right(Unit.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(eitherResult, "right(Unit)");
      }

      return eitherResult;
   }

   @Nullable
   protected Object programApplicationSoftware(@NotNull Bes2FlashDataSet fdsApp, @NotNull Continuation<? super Either<ErrorResult, Unit>> $completion) {
      return programApplicationSoftware$suspendImpl(this, fdsApp, $completion);
   }

   static Object programApplicationSoftware$suspendImpl(Bes2UdsFlashAdapter $this, Bes2FlashDataSet fdsApp, Continuation $completion) {
      Bes2UdsFlashAdapter.programApplicationSoftware$1 $continuation;
      label58: {
         if ($completion instanceof Bes2UdsFlashAdapter.programApplicationSoftware$1) {
            $continuation = (Bes2UdsFlashAdapter.programApplicationSoftware$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label58;
            }
         }

         $continuation = new Bes2UdsFlashAdapter.programApplicationSoftware$1($this, $completion);
      }

      Object suspendResult;
      Either programmingResult;
      label62: {
         Object coroutineSuspended;
         label49: {
            label63: {
               Object $result = $continuation.result;
               coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch ($continuation.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     LOGGER.info("Download firmware for {}", Reflection.getOrCreateKotlinClass($this.getBase().getClass()).getSimpleName());
                     Bes2FlashBlock firstBlock = fdsApp.getBlocks().get(0);
                     Bes2FlashBlock lastBlock = fdsApp.getBlocks().get(fdsApp.getBlocks().size() - 1);
                     int memSize = ByteBuffer.wrap(lastBlock.getAddress()).getInt() + lastBlock.getSize() - ByteBuffer.wrap(firstBlock.getAddress()).getInt();
                     byte[] firstBlockAddress = firstBlock.getAddress();
                     $continuation.L$0 = $this;
                     $continuation.L$1 = fdsApp;
                     $continuation.label = 1;
                     suspendResult = $this.eraseMemory(firstBlockAddress, memSize, $continuation);
                     if (suspendResult == coroutineSuspended) {
                        return coroutineSuspended;
                     }
                     break;
                  case 1:
                     fdsApp = (Bes2FlashDataSet)$continuation.L$1;
                     $this = (Bes2UdsFlashAdapter)$continuation.L$0;
                     ResultKt.throwOnFailure($result);
                     suspendResult = $result;
                     break;
                  case 2: {
                     fdsApp = (Bes2FlashDataSet)$continuation.L$1;
                     $this = (Bes2UdsFlashAdapter)$continuation.L$0;
                     ResultKt.throwOnFailure($result);
                     suspendResult = $result;
                     break label63;
                  }
                  case 3: {
                     $this = (Bes2UdsFlashAdapter)$continuation.L$0;
                     ResultKt.throwOnFailure($result);
                     suspendResult = $result;
                     break label62;
                  }
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               Either $this$andThenKt$iv = (Either)suspendResult;
               if ($this$andThenKt$iv.isLeft()) {
                  programmingResult = $this$andThenKt$iv.coerceLeft();
                  Intrinsics.checkNotNullExpressionValue(programmingResult, "{\n    this.coerceLeft()\n  }");
                  break label49;
               }

               Unit unitResult = (Unit)$this$andThenKt$iv.getRight();
               $this.get_progress().setValue(Boxing.boxInt(8));
               $continuation.L$0 = $this;
               $continuation.L$1 = fdsApp;
               $continuation.label = 2;
               suspendResult = $this.downloadFlashDataSet(fdsApp, 8.0, 90.0, $continuation);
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
         $continuation.L$0 = $this;
         $continuation.L$1 = null;
         $continuation.label = 3;
         suspendResult = $this.checkMemory(checksum, $continuation);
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
         $this.get_progress().setValue(Boxing.boxInt(99));
         eitherResult = Either.right(Unit.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(eitherResult, "right(Unit)");
      }

      return eitherResult;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private final Object downloadFlashDataSet(
      Bes2FlashDataSet flashData, double stepStart, double stepSize, Continuation<? super Either<ErrorResult, Unit>> $completion
   ) {
      Bes2UdsFlashAdapter.downloadFlashDataSet$1 $continuation;
      label41: {
         if ($completion instanceof Bes2UdsFlashAdapter.downloadFlashDataSet$1) {
            $continuation = (Bes2UdsFlashAdapter.downloadFlashDataSet$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label41;
            }
         }

         $continuation = new Bes2UdsFlashAdapter.downloadFlashDataSet$1(this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Iterator iterator;
      double blockProgressStart;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            blockProgressStart = stepStart;
            iterator = flashData.getBlocks().iterator();
            break;
         case 1:
            double blockProgressSize = $continuation.D$2;
            blockProgressStart = $continuation.D$1;
            stepSize = $continuation.D$0;
            iterator = (Iterator)$continuation.L$2;
            flashData = (Bes2FlashDataSet)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            Either result = (Either)$result;
            if (result.isLeft()) {
               return result;
            }

            blockProgressStart += blockProgressSize;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      while (iterator.hasNext()) {
         Bes2FlashBlock block = (Bes2FlashBlock)iterator.next();
         double blockProgressSize = stepSize * block.getSize() / flashData.getDataSize();
         boolean encrypted = flashData.isEncrypted();
         byte[] address = block.getAddress();
         byte[] data = block.getData();
         int size = block.getSize();
         $continuation.L$0 = this;
         $continuation.L$1 = flashData;
         $continuation.L$2 = iterator;
         $continuation.D$0 = stepSize;
         $continuation.D$1 = blockProgressStart;
         $continuation.D$2 = blockProgressSize;
         $continuation.label = 1;
         Object downloadResult = this.downloadDataSegment(encrypted, address, data, size, blockProgressStart, blockProgressSize, $continuation);
         if (downloadResult == coroutineSuspended) {
            return coroutineSuspended;
         }

         Either result = (Either)downloadResult;
         if (result.isLeft()) {
            return result;
         }

         blockProgressStart += blockProgressSize;
      }

      Either rightResult = Either.right(Unit.INSTANCE);
      Intrinsics.checkNotNullExpressionValue(rightResult, "right(Unit)");
      return rightResult;
   }

   private final Object downloadDataSegment(
      boolean encrypted, byte[] address, byte[] data, int size, double stepStart, double stepSize, Continuation<? super Either<ErrorResult, Unit>> $completion
   ) {
      Bes2UdsFlashAdapter.downloadDataSegment$1 $continuation;
      label58: {
         if ($completion instanceof Bes2UdsFlashAdapter.downloadDataSegment$1) {
            $continuation = (Bes2UdsFlashAdapter.downloadDataSegment$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label58;
            }
         }

         $continuation = new Bes2UdsFlashAdapter.downloadDataSegment$1(this, $completion);
      }

      Object coroutineSuspended;
      Either eitherResult;
      label49: {
         label62: {
            Object $result = $continuation.result;
            coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  $continuation.L$0 = this;
                  $continuation.L$1 = data;
                  $continuation.D$0 = stepStart;
                  $continuation.D$1 = stepSize;
                  $continuation.label = 1;
                  // REKONSTRUIERT aus Bytecode: der checkcast auf Either steht im Original
                  // NACH dem Vergleich mit COROUTINE_SUSPENDED (152: invokevirtual
                  // requestDownload; 155: dup; 156: aload 16; 158: if_acmpne 203;
                  // ... 203: checkcast Either).
                  Object requestDownloadResult = this.requestDownload(address, size, encrypted, $continuation);
                  if (requestDownloadResult == coroutineSuspended) {
                     return coroutineSuspended;
                  }

                  eitherResult = (Either)requestDownloadResult;
                  break;
               case 1:
                  stepSize = $continuation.D$1;
                  stepStart = $continuation.D$0;
                  data = (byte[])$continuation.L$1;

                  ResultKt.throwOnFailure($result);
                  eitherResult = (Either)$result;
                  break;
               case 2: {

                  ResultKt.throwOnFailure($result);
                  eitherResult = (Either)$result;
                  break label62;
               }
               case 3: {
                  ResultKt.throwOnFailure($result);
                  return (Either)$result;
               }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            Either $this$andThenKt$iv = eitherResult;
            if ($this$andThenKt$iv.isLeft()) {
               eitherResult = $this$andThenKt$iv.coerceLeft();
               Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n    this.coerceLeft()\n  }");
               break label49;
            }

            short it = KotlinBruecke.UShort_unbox$impl((UShort)$this$andThenKt$iv.getRight());
            int blockLength = it & '\uffff';
            $continuation.L$0 = this;
            $continuation.L$1 = null;
            $continuation.label = 2;
            // REKONSTRUIERT aus Bytecode: der checkcast auf Either steht im Original
            // NACH dem Vergleich mit COROUTINE_SUSPENDED (283: invokevirtual transferData;
            // 286: dup; 287: aload 16; 289: if_acmpne 317; ... 317: checkcast Either).
            Object transferResult = this.transferData(data, blockLength, 0, stepStart, stepSize, true, $continuation);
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
         $continuation.L$0 = null;
         $continuation.L$1 = null;
         $continuation.label = 3;
         // REKONSTRUIERT aus Bytecode: der checkcast auf Either steht im Original
         // NACH dem Vergleich mit COROUTINE_SUSPENDED (381: invokevirtual transferExit;
         // 384: dup; 385: aload 16; 387: if_acmpne 406; ... 406: checkcast Either).
         Object transferExitResult = this.transferExit($continuation);
         if (transferExitResult == coroutineSuspended) {
            return coroutineSuspended;
         }

         eitherResult = (Either)transferExitResult;
         return eitherResult;
      }
   }

   @NotNull
   protected Either<ErrorResult, Unit> checkDataConsistency(@NotNull Bes2FlashData data) {
      Intrinsics.checkNotNullParameter(data, "data");
      Either eitherResult;
      if (data.getFblData() == null) {
         LOGGER.error("Flash data for {} is inconsistent: Flash driver missing", Reflection.getOrCreateKotlinClass(this.getBase().getClass()).getSimpleName());
         eitherResult = Either.left(AbstractBes2FlashAdapter.Error.DataConsistencyFailure.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n      LOGGER.error(\"Fl\u2026ConsistencyFailure)\n    }");
      } else {
         Bes2FlashDataSet fdsBoot = data.getFblData();
         Intrinsics.checkNotNull(fdsBoot);
         if (fdsBoot.getChecksum() == null) {
            LOGGER.error(
               "Flash data for {} is inconsistent: Flash driver checksum missing", Reflection.getOrCreateKotlinClass(this.getBase().getClass()).getSimpleName()
            );
            eitherResult = Either.left(AbstractBes2FlashAdapter.Error.DataConsistencyFailure.INSTANCE);
            Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n      LOGGER.error(\"Fl\u2026ConsistencyFailure)\n    }");
         } else if (data.getAppData().getChecksum() == null) {
            LOGGER.error(
               "Flash data for {} is inconsistent: Firmware checksum missing", Reflection.getOrCreateKotlinClass(this.getBase().getClass()).getSimpleName()
            );
            eitherResult = Either.left(AbstractBes2FlashAdapter.Error.DataConsistencyFailure.INSTANCE);
            Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n      LOGGER.error(\"Fl\u2026ConsistencyFailure)\n    }");
         } else {
            eitherResult = Either.right(Unit.INSTANCE);
            Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n      Either.right(Unit)\n    }");
         }
      }

      return eitherResult;
   }

   public static final Object access$programComponent(Bes2UdsFlashAdapter $this, Bes2Device type, Bes2FlashData data, Continuation $completion) {
      return $this.programComponent(type, data, $completion);
   }

   public static final Object access$loadFlashDriver(Bes2UdsFlashAdapter $this, Bes2FlashDataSet fdsBoot, Continuation $completion) {
      return $this.loadFlashDriver(fdsBoot, $completion);
   }

   public static final Object access$downloadFlashDataSet(
      Bes2UdsFlashAdapter $this, Bes2FlashDataSet flashData, double stepStart, double stepSize, Continuation $completion
   ) {
      return $this.downloadFlashDataSet(flashData, stepStart, stepSize, $completion);
   }

   public static final Object access$downloadDataSegment(
      Bes2UdsFlashAdapter $this, boolean encrypted, byte[] address, byte[] data, int size, double stepStart, double stepSize, Continuation $completion
   ) {
      return $this.downloadDataSegment(encrypted, address, data, size, stepStart, stepSize, $completion);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/programming/Bes2UdsFlashAdapter$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "MAX_RETRY",
            "",
            "TIMEOUT_HARD_RESET_MS",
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

   @DebugMetadata(
      f = "Bes2UdsFlashAdapter.kt",
      l = {182, 183, 184},
      i = {0, 0, 0, 0, 1},
      s = {"L$0", "L$1", "D$0", "D$1", "L$0"},
      n = {"this", "data", "stepStart", "stepSize", "this"},
      m = "downloadDataSegment",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2UdsFlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class downloadDataSegment$1<T extends Bes2ComponentAddresses> extends ContinuationImpl {
      Object L$0;
      Object L$1;
      double D$0;
      double D$1;
      Object result;
      final Bes2UdsFlashAdapter<T> this$0;
      int label;

      downloadDataSegment$1(Bes2UdsFlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2UdsFlashAdapter.access$downloadDataSegment(this.this$0, false, null, null, 0, 0.0, 0.0, this);
      }
   }

   @DebugMetadata(
      f = "Bes2UdsFlashAdapter.kt",
      l = 157,
      i = {0, 0, 0, 0, 0},
      s = {"L$0", "L$1", "D$0", "D$1", "D$2"},
      n = {"this", "flashData", "stepSize", "blockProgressStart", "blockProgressSize"},
      m = "downloadFlashDataSet",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2UdsFlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class downloadFlashDataSet$1<T extends Bes2ComponentAddresses> extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object L$2;
      double D$0;
      double D$1;
      double D$2;
      Object result;
      final Bes2UdsFlashAdapter<T> this$0;
      int label;

      downloadFlashDataSet$1(Bes2UdsFlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2UdsFlashAdapter.access$downloadFlashDataSet(this.this$0, null, 0.0, 0.0, this);
      }
   }

   @DebugMetadata(
      f = "Bes2UdsFlashAdapter.kt",
      l = {119, 121},
      i = {0, 0, 1},
      s = {"L$0", "L$1", "L$0"},
      n = {"this", "fdsBoot", "this"},
      m = "loadFlashDriver",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2UdsFlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class loadFlashDriver$1<T extends Bes2ComponentAddresses> extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object result;
      final Bes2UdsFlashAdapter<T> this$0;
      int label;

      loadFlashDriver$1(Bes2UdsFlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2UdsFlashAdapter.access$loadFlashDriver(this.this$0, null, this);
      }
   }

   @DebugMetadata(
      f = "Bes2UdsFlashAdapter.kt",
      l = {141, 143, 145},
      i = {0, 0, 1, 1, 2},
      s = {"L$0", "L$1", "L$0", "L$1", "L$0"},
      n = {"$this", "fdsApp", "$this", "fdsApp", "$this"},
      m = "programApplicationSoftware$suspendImpl",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2UdsFlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class programApplicationSoftware$1<T extends Bes2ComponentAddresses> extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object result;
      final Bes2UdsFlashAdapter<T> this$0;
      int label;

      programApplicationSoftware$1(Bes2UdsFlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2UdsFlashAdapter.programApplicationSoftware$suspendImpl(this.this$0, null, this);
      }
   }

   @DebugMetadata(
      f = "Bes2UdsFlashAdapter.kt",
      l = {43, 43},
      i = {0, 0, 0, 0, 1, 1, 1, 1},
      s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0"},
      n = {"$this", "type", "data", "retry", "$this", "type", "data", "retry"},
      m = "programComponent$suspendImpl",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2UdsFlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class programComponent$1<T extends Bes2ComponentAddresses> extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object L$2;
      int I$0;
      Object result;
      final Bes2UdsFlashAdapter<T> this$0;
      int label;

      programComponent$1(Bes2UdsFlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2UdsFlashAdapter.programComponent$suspendImpl(this.this$0, null, null, this);
      }
   }

   @DebugMetadata(
      f = "Bes2UdsFlashAdapter.kt",
      l = {56, 59, 63, 67, 71},
      i = {0, 0, 0, 1, 1, 1, 2, 2, 3, 4, 4},
      s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$0", "L$1"},
      n = {"this", "type", "data", "this", "type", "data", "this", "data", "this", "this", "result"},
      m = "programComponent",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2UdsFlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class programComponent$3<T extends Bes2ComponentAddresses> extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object L$2;
      Object result;
      final Bes2UdsFlashAdapter<T> this$0;
      int label;

      programComponent$3(Bes2UdsFlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2UdsFlashAdapter.access$programComponent(this.this$0, null, null, this);
      }
   }

   @DebugMetadata(
      f = "Bes2UdsFlashAdapter.kt",
      l = {83, 85},
      i = 0,
      s = "L$0",
      n = "$this",
      m = "restartAfterProgramming$suspendImpl",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2UdsFlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class restartAfterProgramming$1<T extends Bes2ComponentAddresses> extends ContinuationImpl {
      Object L$0;
      Object result;
      final Bes2UdsFlashAdapter<T> this$0;
      int label;

      restartAfterProgramming$1(Bes2UdsFlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2UdsFlashAdapter.restartAfterProgramming$suspendImpl(this.this$0, this);
      }
   }

   @DebugMetadata(
      f = "Bes2UdsFlashAdapter.kt",
      l = {91, 94, 99, 101},
      i = {0, 0, 1, 1, 2, 3},
      s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$0"},
      n = {"$this", "data", "$this", "data", "$this", "$this"},
      m = "updateComponent$suspendImpl",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2UdsFlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class updateComponent$1<T extends Bes2ComponentAddresses> extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object result;
      final Bes2UdsFlashAdapter<T> this$0;
      int label;

      updateComponent$1(Bes2UdsFlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2UdsFlashAdapter.updateComponent$suspendImpl(this.this$0, null, this);
      }
   }
}
