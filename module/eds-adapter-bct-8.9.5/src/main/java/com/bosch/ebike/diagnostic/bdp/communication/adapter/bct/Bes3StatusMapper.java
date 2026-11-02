package com.bosch.ebike.diagnostic.bdp.communication.adapter.bct;

import com.bosch.ebike.diagnostic.communication.bct.bes3.error.Bes3BctError;
import com.bosch.ebike.diagnostic.communication.bct.bes3.error.Bes3BctGeneralStatus;
import com.bosch.ebike.diagnostic.communication.bct.bes3.error.Bes3BctOperationStatus;
import com.bosch.ebike.diagnostic.communication.bct.bes3.error.Bes3BctStatus;
import com.bosch.ebike.diagnostic.domain.bct.api.adapter.BctProtocolError;
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctStatusInfo;
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctGeneralStatus;
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus;
import java.util.EnumMap;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0004",
   d2 = {"Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/bct/Bes3StatusMapper;", "", "()V", "Companion", "eds-adapter-bct"}
)
public final class Bes3StatusMapper {
   @NotNull
   public static final Bes3StatusMapper.Companion Companion = new Bes3StatusMapper.Companion(null);
   @NotNull
   private static final EnumMap<Bes3BctError, BctProtocolError> errorMap = new EnumMap<>(
      MapsKt.toMap(ArraysKt.zip(Bes3BctError.values(), BctProtocolError.values()))
   );
   @NotNull
   private static final EnumMap<Bes3BctGeneralStatus, BctGeneralStatus> generalStatusMap = new EnumMap<>(
      MapsKt.toMap(ArraysKt.zip(Bes3BctGeneralStatus.values(), BctGeneralStatus.values()))
   );
   @NotNull
   private static final EnumMap<Bes3BctOperationStatus, BctOperationStatus> operationStatusMap = new EnumMap<>(
      MapsKt.toMap(ArraysKt.zip(Bes3BctOperationStatus.values(), BctOperationStatus.values()))
   );

   public static final EnumMap access$getErrorMap$cp() {
      return errorMap;
   }

   public static final EnumMap access$getGeneralStatusMap$cp() {
      return generalStatusMap;
   }

   public static final EnumMap access$getOperationStatusMap$cp() {
      return operationStatusMap;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0005J\u000e\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\tJ\u000e\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\fR*\u0010\u0003\u001a\u001e\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00070\u00070\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R*\u0010\b\u001a\u001e\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\t0\t\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\n0\n0\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R*\u0010\u000b\u001a\u001e\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\f0\f\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\r0\r0\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/bct/Bes3StatusMapper$Companion;",
            "",
            "()V",
            "errorMap",
            "Ljava/util/EnumMap;",
            "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/error/Bes3BctError;",
            "kotlin.jvm.PlatformType",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/adapter/BctProtocolError;",
            "generalStatusMap",
            "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/error/Bes3BctGeneralStatus;",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/status/BctGeneralStatus;",
            "operationStatusMap",
            "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/error/Bes3BctOperationStatus;",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/status/BctOperationStatus;",
            "getCompleteStatus",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;",
            "bes3Status",
            "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/error/Bes3BctStatus;",
            "getError",
            "bes3BctError",
            "getGeneralStatus",
            "bes3BctGeneralStatus",
            "getOperationStatus",
            "bes3BctOperationStatus",
            "eds-adapter-bct"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final BctProtocolError getError(@NotNull Bes3BctError bes3BctError) {
         Intrinsics.checkNotNullParameter(bes3BctError, "bes3BctError");
         BctProtocolError protocolError = (BctProtocolError)Bes3StatusMapper.access$getErrorMap$cp().get(bes3BctError);
         if (protocolError == null) {
            protocolError = BctProtocolError.UNKNOWN_HW_ERROR;
         }

         return protocolError;
      }

      @NotNull
      public final BctGeneralStatus getGeneralStatus(@NotNull Bes3BctGeneralStatus bes3BctGeneralStatus) {
         Intrinsics.checkNotNullParameter(bes3BctGeneralStatus, "bes3BctGeneralStatus");
         BctGeneralStatus generalStatus = (BctGeneralStatus)Bes3StatusMapper.access$getGeneralStatusMap$cp().get(bes3BctGeneralStatus);
         if (generalStatus == null) {
            generalStatus = BctGeneralStatus.UNKNOWN_HW_STATUS;
         }

         return generalStatus;
      }

      @NotNull
      public final BctOperationStatus getOperationStatus(@NotNull Bes3BctOperationStatus bes3BctOperationStatus) {
         Intrinsics.checkNotNullParameter(bes3BctOperationStatus, "bes3BctOperationStatus");
         BctOperationStatus operationStatus = (BctOperationStatus)Bes3StatusMapper.access$getOperationStatusMap$cp().get(bes3BctOperationStatus);
         if (operationStatus == null) {
            operationStatus = BctOperationStatus.UNKNOWN_HW_STATUS;
         }

         return operationStatus;
      }

      @NotNull
      public final BctStatusInfo getCompleteStatus(@NotNull Bes3BctStatus bes3Status) {
         Intrinsics.checkNotNullParameter(bes3Status, "bes3Status");
         return new BctStatusInfo(
            this.getGeneralStatus(bes3Status.getGeneralStatus()),
            this.getOperationStatus(bes3Status.getOperationStatus()),
            this.getError(bes3Status.getBctError()),
            null,
            8,
            null
         );
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
