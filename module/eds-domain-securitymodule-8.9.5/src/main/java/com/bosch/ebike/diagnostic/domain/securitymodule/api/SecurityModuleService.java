package com.bosch.ebike.diagnostic.domain.securitymodule.api;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.domain.crypto.SecurityModuleRole;
import com.bosch.ebike.diagnostic.domain.crypto.ValidationResult;
import com.bosch.obc.bes.commons.cvc.model.Bes3Certificate;
import java.time.ZonedDateTime;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010H&J\u0014\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00140\u0010H&R\u001a\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0007\u0010\u0006R\u001a\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\u0006R\u001a\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\u0006\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/SecurityModuleService;",
         "Lcom/bosch/ebike/diagnostic/common/service/IService;",
         "expirationDate",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "Ljava/time/ZonedDateTime;",
         "getExpirationDate",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "isSoftwareSecurityModule",
         "",
         "role",
         "Lcom/bosch/ebike/diagnostic/domain/crypto/SecurityModuleRole;",
         "getRole",
         "serialNumber",
         "",
         "getSerialNumber",
         "getCurrentCertificate",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Lcom/bosch/obc/bes/commons/cvc/model/Bes3Certificate;",
         "validateCertificate",
         "Lcom/bosch/ebike/diagnostic/domain/crypto/ValidationResult;",
         "eds-domain-securitymodule"
   }
)
public interface SecurityModuleService extends IService {
   @NotNull
   StateFlow<Boolean> isSoftwareSecurityModule();

   @NotNull
   StateFlow<String> getSerialNumber();

   @NotNull
   StateFlow<ZonedDateTime> getExpirationDate();

   @NotNull
   StateFlow<SecurityModuleRole> getRole();

   @NotNull
   Either<ErrorResult, ValidationResult> validateCertificate();

   @NotNull
   Either<ErrorResult, Bes3Certificate> getCurrentCertificate();
}
