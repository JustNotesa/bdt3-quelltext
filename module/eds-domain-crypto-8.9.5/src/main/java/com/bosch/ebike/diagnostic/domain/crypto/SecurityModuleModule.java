package com.bosch.ebike.diagnostic.domain.crypto;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.obc.bes.commons.cvc.model.Bes3Certificate;
import java.time.ZonedDateTime;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0018H&J\u0014\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001c0\u0018H&R\u001a\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0007\u0010\u0006R\u0012\u0010\t\u001a\u00020\bX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0012\u0010\u000b\u001a\u00020\fX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0016\u0010\u0006\u00a8\u0006\u001d",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/crypto/SecurityModuleModule;",
         "Lcom/bosch/ebike/diagnostic/domain/crypto/SecurityModuleDriverProvider;",
         "expirationDate",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "Ljava/time/ZonedDateTime;",
         "getExpirationDate",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "isAvailable",
         "",
         "isSoftwareSecurityModule",
         "()Z",
         "priority",
         "",
         "getPriority",
         "()I",
         "role",
         "Lkotlinx/coroutines/flow/Flow;",
         "Lcom/bosch/ebike/diagnostic/domain/crypto/SecurityModuleRole;",
         "getRole",
         "()Lkotlinx/coroutines/flow/Flow;",
         "serialNumber",
         "",
         "getSerialNumber",
         "getCurrentCertificate",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Lcom/bosch/obc/bes/commons/cvc/model/Bes3Certificate;",
         "validateCertificate",
         "Lcom/bosch/ebike/diagnostic/domain/crypto/ValidationResult;",
         "eds-domain-crypto"
   }
)
public interface SecurityModuleModule extends SecurityModuleDriverProvider {
   int getPriority();

   boolean isSoftwareSecurityModule();

   @NotNull
   StateFlow<Boolean> isAvailable();

   @NotNull
   StateFlow<String> getSerialNumber();

   @NotNull
   StateFlow<ZonedDateTime> getExpirationDate();

   @NotNull
   Flow<SecurityModuleRole> getRole();

   @NotNull
   Either<ErrorResult, ValidationResult> validateCertificate();

   @NotNull
   Either<ErrorResult, Bes3Certificate> getCurrentCertificate();
}
