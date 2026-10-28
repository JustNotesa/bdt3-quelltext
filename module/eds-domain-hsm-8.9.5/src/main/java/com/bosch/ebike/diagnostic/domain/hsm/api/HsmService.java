package com.bosch.ebike.diagnostic.domain.hsm.api;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.domain.crypto.ValidationResult;
import com.bosch.ebike.diagnostic.domain.crypto.CertificateVerifier.KnownRoot;
import com.bosch.ebike.diagnostic.domain.hsm.Dongle;
import com.bosch.ebike.diagnostic.domain.hsm.impl.HsmServiceImpl;
import com.bosch.ebike.diagnostic.domain.securitymodule.api.UpdateableSecurityModule;
import com.bosch.obc.bes.commons.cvc.model.Bes3Certificate;
import com.google.inject.ImplementedBy;
import java.time.ZonedDateTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;

@ImplementedBy(HsmServiceImpl.class)
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u0000 *2\u00020\u0001:\u0001*J\u0014\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017H&J\u0014\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u001b0\u0017H&J\u0014\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u000e0\u0017H&J\u0014\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u000e0\u0017H&J\u0014\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00140\u0017H&J\u0014\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017H&J\u0014\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020!0\u0017H&J\u0014\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\b0\u0017H&J\u001a\u0010#\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0$0\u0017H&J\u0014\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00140\u0017H&J\u0014\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020'0\u0017H&J\u0014\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020)0\u0017H&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\u0006R\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\u0006R\u001a\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\rX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\rX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0015\u0010\u0010\u00a8\u0006+",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/hsm/api/HsmService;",
         "Lcom/bosch/ebike/diagnostic/common/service/IService;",
         "clearDongles",
         "Lkotlinx/coroutines/flow/SharedFlow;",
         "",
         "getClearDongles",
         "()Lkotlinx/coroutines/flow/SharedFlow;",
         "dongleAdded",
         "Lcom/bosch/ebike/diagnostic/domain/hsm/Dongle;",
         "getDongleAdded",
         "dongleRemoved",
         "getDongleRemoved",
         "expirationDate",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "Ljava/time/ZonedDateTime;",
         "getExpirationDate",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "role",
         "getRole",
         "serialNumber",
         "",
         "getSerialNumber",
         "getCertificateSerialNumber",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "getCurrentDongleCertificate",
         "Lcom/bosch/obc/bes/commons/cvc/model/Bes3Certificate;",
         "getDongleCreationDate",
         "getDongleExpirationDate",
         "getDongleOwnerId",
         "getDonglePermissionList",
         "getDongleRoot",
         "Lcom/bosch/ebike/diagnostic/domain/crypto/CertificateVerifier$KnownRoot;",
         "getDongleType",
         "getDongles",
         "",
         "getSerialNumber1",
         "getUpdateableSm",
         "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/UpdateableSecurityModule;",
         "validateCertificate",
         "Lcom/bosch/ebike/diagnostic/domain/crypto/ValidationResult;",
         "Companion",
         "eds-domain-hsm"
   }
)
public interface HsmService extends IService {
   @NotNull
   HsmService.Companion Companion = HsmService.Companion.$$INSTANCE;
   short YUBI_VID = 4176;
   short YUBI_PID = 48;

   @NotNull
   StateFlow<Dongle> getRole();

   @NotNull
   StateFlow<String> getSerialNumber();

   @NotNull
   StateFlow<ZonedDateTime> getExpirationDate();

   @NotNull
   SharedFlow<Dongle> getDongleAdded();

   @NotNull
   SharedFlow<Dongle> getDongleRemoved();

   @NotNull
   SharedFlow<Unit> getClearDongles();

   @NotNull
   Either<ErrorResult, List<Dongle>> getDongles();

   @NotNull
   Either<ErrorResult, String> getSerialNumber1();

   @NotNull
   Either<ErrorResult, ZonedDateTime> getDongleExpirationDate();

   @NotNull
   Either<ErrorResult, byte[]> getCertificateSerialNumber();

   @NotNull
   Either<ErrorResult, Dongle> getDongleType();

   @NotNull
   Either<ErrorResult, KnownRoot> getDongleRoot();

   @NotNull
   Either<ErrorResult, ZonedDateTime> getDongleCreationDate();

   @NotNull
   Either<ErrorResult, byte[]> getDonglePermissionList();

   @NotNull
   Either<ErrorResult, ValidationResult> validateCertificate();

   @NotNull
   Either<ErrorResult, Bes3Certificate> getCurrentDongleCertificate();

   @NotNull
   Either<ErrorResult, String> getDongleOwnerId();

   @NotNull
   Either<ErrorResult, UpdateableSecurityModule> getUpdateableSm();

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {"Lcom/bosch/ebike/diagnostic/domain/hsm/api/HsmService$Companion;", "", "()V", "YUBI_PID", "", "YUBI_VID", "eds-domain-hsm"}
   )
   final class Companion {
      static final HsmService.Companion $$INSTANCE = new HsmService.Companion();
      public static final short YUBI_VID = 4176;
      public static final short YUBI_PID = 48;

      private Companion() {
      }
   }
}
