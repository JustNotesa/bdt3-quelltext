package com.bosch.ebike.diagnostic.base.domain.swsm;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.domain.crypto.SecurityModuleDriver;
import com.bosch.ebike.diagnostic.domain.crypto.SecurityModuleModule;
import com.bosch.ebike.diagnostic.domain.crypto.SecurityModuleRole;
import com.bosch.ebike.diagnostic.domain.crypto.ValidationResult;
import com.bosch.obc.bes.commons.cvc.model.Bes3Certificate;
import java.time.ZonedDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001dH\u0016J\u0014\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020!0\u001dH\u0016J\u0014\u0010\"\u001a\u0004\u0018\u00010\u00162\b\u0010#\u001a\u0004\u0018\u00010$H\u0002J\u0014\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020&0\u001dH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\rX\u0096D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00158VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001b\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006'",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmSecurityModuleModule;",
         "Lcom/bosch/ebike/diagnostic/domain/crypto/SecurityModuleModule;",
         "swsmService",
         "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmService;",
         "driver",
         "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmDriver;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmService;Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmDriver;)V",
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
         "get",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Lcom/bosch/ebike/diagnostic/domain/crypto/SecurityModuleDriver;",
         "getCurrentCertificate",
         "Lcom/bosch/obc/bes/commons/cvc/model/Bes3Certificate;",
         "mapRole",
         "swsmRole",
         "Lcom/bosch/ebike/diagnostic/base/domain/swsm/SwsmRole;",
         "validateCertificate",
         "Lcom/bosch/ebike/diagnostic/domain/crypto/ValidationResult;",
         "eds-domain-swsm"
   }
)
public final class SwsmSecurityModuleModule implements SecurityModuleModule {
   @NotNull
   private final SwsmService swsmService;
   @NotNull
   private final SwsmDriver driver;
   private final int priority;
   private final boolean isSoftwareSecurityModule;

   public SwsmSecurityModuleModule(@NotNull SwsmService swsmService, @NotNull SwsmDriver driver) {
      super();
      Intrinsics.checkNotNullParameter(swsmService, "swsmService");
      Intrinsics.checkNotNullParameter(driver, "driver");
      this.swsmService = swsmService;
      this.driver = driver;
      // Original-Bytecode: das Feld 'priority' wird nie geschrieben, ist also immer 0
      this.priority = 0;
      this.isSoftwareSecurityModule = true;
   }

   @NotNull
   @Override
   public Either<ErrorResult, SecurityModuleDriver> get() {
      Either var10000;
      if (this.driver.isConnected()) {
         var10000 = Either.right(this.driver);
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n      Either.right(driver)\n    }");
      } else {
         var10000 = Either.left(new ErrorMessage("No SW security certificate available"));
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n      Either.left(Erro\u2026ficate available\"))\n    }");
      }

      return var10000;
   }

   @Override
   public int getPriority() {
      return this.priority;
   }

   @Override
   public boolean isSoftwareSecurityModule() {
      return this.isSoftwareSecurityModule;
   }

   @NotNull
   @Override
   public StateFlow<String> getSerialNumber() {
      return this.swsmService.getSerialNumber();
   }

   @NotNull
   @Override
   public StateFlow<ZonedDateTime> getExpirationDate() {
      return this.swsmService.getExpirationDate();
   }

   @NotNull
   @Override
   public StateFlow<Boolean> isAvailable() {
      return StateFlowKt.MutableStateFlow(this.driver.isConnected());
   }

   @NotNull
   @Override
   public Flow<SecurityModuleRole> getRole() {
      Flow $this$map$iv = this.swsmService.getRole();
      int $i$f$map = 0;
      Flow $this$unsafeTransform$iv$iv = $this$map$iv;
      int $i$f$unsafeTransform = 0;
      int $i$f$unsafeFlow = 0;
      return new SwsmSecurityModuleModule$special$$inlined$map$1($this$unsafeTransform$iv$iv, this);
   }

   private final SecurityModuleRole mapRole(SwsmRole swsmRole) {
      return switch (swsmRole == null ? -1 : SwsmSecurityModuleModule.WhenMappings.$EnumSwitchMapping$0[swsmRole.ordinal()]) {
         case 1 -> SecurityModuleRole.OEM;
         case 2 -> SecurityModuleRole.SP;
         default -> null;
      };
   }

   @NotNull
   @Override
   public Either<ErrorResult, ValidationResult> validateCertificate() {
      return this.swsmService.validateCertificate();
   }

   @NotNull
   @Override
   public Either<ErrorResult, Bes3Certificate> getCurrentCertificate() {
      return this.swsmService.getCurrentCertificate();
   }

   public static final SecurityModuleRole access$mapRole(SwsmSecurityModuleModule $this, SwsmRole swsmRole) {
      return $this.mapRole(swsmRole);
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[com.bosch.ebike.diagnostic.base.domain.swsm.SwsmRole.values().length];
         var0[com.bosch.ebike.diagnostic.base.domain.swsm.SwsmRole.OEM.ordinal()] = 1;
         var0[com.bosch.ebike.diagnostic.base.domain.swsm.SwsmRole.SP.ordinal()] = 2;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
