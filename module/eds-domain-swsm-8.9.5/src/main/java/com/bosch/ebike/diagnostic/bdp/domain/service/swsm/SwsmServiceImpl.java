package com.bosch.ebike.diagnostic.bdp.domain.service.swsm;

import com.bosch.ebike.diagnostic.base.domain.swsm.SwsmDriver;
import com.bosch.ebike.diagnostic.base.domain.swsm.SwsmRole;
import com.bosch.ebike.diagnostic.base.domain.swsm.SwsmSecurityModuleModule;
import com.bosch.ebike.diagnostic.base.domain.swsm.SwsmService;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Interrupted;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.domain.crypto.ValidationResult;
import com.bosch.ebike.diagnostic.domain.securitymodule.api.SecurityModuleRegistry;
import com.bosch.obc.bes.commons.cvc.model.Bes3Certificate;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.time.ZonedDateTime;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000 \u001f2\u00020\u00012\u00020\u0002:\u0001\u001fB\u0017\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\b\u0010\u0017\u001a\u00020\u0018H\u0014J\u0014\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001aH\u0016J\u0014\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001e0\u001aH\u0016R\u0016\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00108VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00108VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00108VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006 ",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/swsm/SwsmServiceImpl;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmService;",
         "swsmDriver",
         "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmDriver;",
         "securityModuleRegistry",
         "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/SecurityModuleRegistry;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmDriver;Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/SecurityModuleRegistry;)V",
         "_expirationDate",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "Ljava/time/ZonedDateTime;",
         "_role",
         "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmRole;",
         "_serialNumber",
         "",
         "expirationDate",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getExpirationDate",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "role",
         "getRole",
         "serialNumber",
         "getSerialNumber",
         "doInit",
         "",
         "getCurrentCertificate",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Lcom/bosch/obc/bes/commons/cvc/model/Bes3Certificate;",
         "validateCertificate",
         "Lcom/bosch/ebike/diagnostic/domain/crypto/ValidationResult;",
         "Companion",
         "eds-domain-swsm"
   }
)
public class SwsmServiceImpl extends AbstractService implements SwsmService {
   @NotNull
   public static final SwsmServiceImpl.Companion Companion = new SwsmServiceImpl.Companion(null);
   @NotNull
   private final SwsmDriver swsmDriver;
   @NotNull
   private final SecurityModuleRegistry securityModuleRegistry;
   @NotNull
   private final MutableStateFlow<SwsmRole> _role;
   @NotNull
   private final MutableStateFlow<String> _serialNumber;
   @NotNull
   private final MutableStateFlow<ZonedDateTime> _expirationDate;
   @NotNull
   private static final Logger LOGGER;

   @Inject
   public SwsmServiceImpl(@NotNull SwsmDriver swsmDriver, @NotNull SecurityModuleRegistry securityModuleRegistry) {
      super(CollectionsKt.emptyList());
      Intrinsics.checkNotNullParameter(swsmDriver, "swsmDriver");
      Intrinsics.checkNotNullParameter(securityModuleRegistry, "securityModuleRegistry");
      this.swsmDriver = swsmDriver;
      this.securityModuleRegistry = securityModuleRegistry;
      this._role = AbstractService.Companion.state();
      this._serialNumber = AbstractService.Companion.state();
      this._expirationDate = AbstractService.Companion.state();
   }

   @NotNull
   public StateFlow<SwsmRole> getRole() {
      return FlowKt.asStateFlow(this._role);
   }

   @NotNull
   @Override
   public StateFlow<String> getSerialNumber() {
      return FlowKt.asStateFlow(this._serialNumber);
   }

   @NotNull
   @Override
   public StateFlow<ZonedDateTime> getExpirationDate() {
      return FlowKt.asStateFlow(this._expirationDate);
   }

   @Override
   protected void doInit() {
      this.securityModuleRegistry.addSecurityModuleModule(new SwsmSecurityModuleModule(this, this.swsmDriver));
      SwsmRole role = this.swsmDriver.getRole().orElse(null);
      LOGGER.info("Swsm role is {}", role);
      this._role.setValue(role);
      String serialNumber = this.swsmDriver.getSerialNumber().orElse(null);
      LOGGER.info("Swsm serial number is {}", serialNumber);
      this._serialNumber.setValue(serialNumber);
      ZonedDateTime expirationDate = this.swsmDriver.getExpirationDate().orElse(null);
      LOGGER.info("Swsm expiration date is {}", expirationDate);
      this._expirationDate.setValue(expirationDate);
   }

   @NotNull
   @Override
   public Either<ErrorResult, ValidationResult> validateCertificate() {
      AbstractService this_$iv = this;
      int $i$f$safeWrap = 0;
      int $i$f$safe = 0;

      Either var10;
      try {
         if (false) throw (InterruptedException)null; // Kotlin: ungeprüfte Ausnahme, kein Bytecode
         boolean var16;
         label27: {
            int $i$a$$safe$AbstractService$safeWrap$1$iv = 0;
            int $i$a$$safeWrap$SwsmServiceImpl$validateCertificate$1 = 0;
            Either certificateChainValidationResult = this.swsmDriver.validateChain();
            LOGGER.info("chain validation result of SwSM: {}", certificateChainValidationResult);
            Either certificateSignatureValidationResult = this.swsmDriver.verifySignature();
            LOGGER.info("signature validation result of SwSM: {}", certificateSignatureValidationResult);
            if (certificateChainValidationResult.isRight() && certificateSignatureValidationResult.isRight()) {
               Object var15 = certificateSignatureValidationResult.getRight();
               Intrinsics.checkNotNullExpressionValue(var15, "certificateSignatureValidationResult.right");
               if ((Boolean)var15) {
                  var16 = true;
                  break label27;
               }
            }

            var16 = false;
         }

         boolean certificateValid = var16;
         Either var17 = Either.right(certificateValid ? ValidationResult.VALID : ValidationResult.INVALID);
         Intrinsics.checkNotNullExpressionValue(var17, "right(actual())");
         var10 = var17;
      } catch (InterruptedException e$iv$iv) {
         Thread.currentThread().interrupt();
         String msg$iv$iv = "call was interrupted";
         AbstractService.Companion.getLOGGER().warn(msg$iv$iv, e$iv$iv);
         Either var14 = Either.left(new Interrupted(msg$iv$iv));
         Intrinsics.checkNotNullExpressionValue(var14, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
         var10 = var14;
      } catch (Throwable e$iv$iv) {
         AbstractService.Companion.getLOGGER().error("call threw {}", e$iv$iv.getClass().getSimpleName(), e$iv$iv);
         Either var10000 = Either.left(new ExceptionThrown(e$iv$iv));
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
         var10 = var10000;
      }

      return var10;
   }

   @NotNull
   @Override
   public Either<ErrorResult, Bes3Certificate> getCurrentCertificate() {
      return this.swsmDriver.getCertificate();
   }

   static {
      Logger var10000 = LoggerFactory.getLogger(SwsmServiceImpl.class);
      Intrinsics.checkNotNullExpressionValue(var10000, "getLogger(SwsmServiceImpl::class.java)");
      LOGGER = var10000;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005",
      d2 = {"Lcom/bosch/ebike/diagnostic/bdp/domain/service/swsm/SwsmServiceImpl$Companion;", "", "()V", "LOGGER", "Lorg/slf4j/Logger;", "eds-domain-swsm"}
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
