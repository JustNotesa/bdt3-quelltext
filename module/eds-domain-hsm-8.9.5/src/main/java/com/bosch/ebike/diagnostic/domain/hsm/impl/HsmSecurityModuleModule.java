package com.bosch.ebike.diagnostic.domain.hsm.impl;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.domain.crypto.SecurityModuleDriver;
import com.bosch.ebike.diagnostic.domain.crypto.SecurityModuleModule;
import com.bosch.ebike.diagnostic.domain.crypto.SecurityModuleRole;
import com.bosch.ebike.diagnostic.domain.crypto.ValidationResult;
import com.bosch.ebike.diagnostic.domain.hsm.Dongle;
import com.bosch.ebike.diagnostic.domain.hsm.HsmDriver;
import com.bosch.ebike.diagnostic.domain.hsm.HsmDriverProvider;
import com.bosch.ebike.diagnostic.domain.hsm.Session;
import com.bosch.ebike.diagnostic.domain.hsm.api.HsmService;
import com.bosch.obc.bes.commons.cvc.model.Bes3Certificate;
import java.time.ZonedDateTime;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ\u0014\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001dH\u0016J\u0014\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020!0\u001dH\u0016J\u0014\u0010\"\u001a\u0004\u0018\u00010\u00162\b\u0010#\u001a\u0004\u0018\u00010$H\u0002J\u0014\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020&0\u001dH\u0016R\u0016\u0010\u0004\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00078VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\bX\u0096D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00158VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00078VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001b\u0010\u000f\u00a8\u0006'",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/hsm/impl/HsmSecurityModuleModule;",
         "Lcom/bosch/ebike/diagnostic/domain/crypto/SecurityModuleModule;",
         "hsmService",
         "Lcom/bosch/ebike/diagnostic/domain/hsm/api/HsmService;",
         "driverProvider",
         "Lcom/bosch/ebike/diagnostic/domain/hsm/HsmDriverProvider;",
         "isAvailable",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "",
         "priority",
         "",
         "(Lcom/bosch/ebike/diagnostic/domain/hsm/api/HsmService;Lcom/bosch/ebike/diagnostic/domain/hsm/HsmDriverProvider;Lkotlinx/coroutines/flow/StateFlow;I)V",
         "expirationDate",
         "Ljava/time/ZonedDateTime;",
         "getExpirationDate",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "isSoftwareSecurityModule",
         "()Z",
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
         "Lcom/bosch/ebike/diagnostic/domain/hsm/Dongle;",
         "validateCertificate",
         "Lcom/bosch/ebike/diagnostic/domain/crypto/ValidationResult;",
         "eds-domain-hsm"
   }
)
public final class HsmSecurityModuleModule implements SecurityModuleModule {
   @NotNull
   private final HsmService hsmService;
   @NotNull
   private final HsmDriverProvider<?, ?> driverProvider;
   @NotNull
   private final StateFlow<Boolean> isAvailable;
   private final int priority;
   // REKONSTRUIERT aus Bytecode: das Original schreibt dieses Feld nie (bleibt immer false)
   private boolean isSoftwareSecurityModule;

   public HsmSecurityModuleModule(
      @NotNull HsmService hsmService, @NotNull HsmDriverProvider<?, ?> driverProvider, @NotNull StateFlow<Boolean> isAvailable, int priority
   ) {
      super();
      Intrinsics.checkNotNullParameter(hsmService, "hsmService");
      Intrinsics.checkNotNullParameter(driverProvider, "driverProvider");
      Intrinsics.checkNotNullParameter(isAvailable, "isAvailable");
      this.hsmService = hsmService;
      this.driverProvider = driverProvider;
      this.isAvailable = isAvailable;
      this.priority = priority;
   }

   public HsmSecurityModuleModule(HsmService hsmService, HsmDriverProvider driverProvider, StateFlow isAvailable, int priority, int mask, DefaultConstructorMarker marker) {
      this(hsmService, driverProvider, isAvailable, ((mask & 8) != 0 ? 1000 : priority));
   }

   @NotNull
   @Override
   public StateFlow<Boolean> isAvailable() {
      return this.isAvailable;
   }

   @Override
   public int getPriority() {
      return this.priority;
   }

   @NotNull
   @Override
   public Either<ErrorResult, SecurityModuleDriver> get() {
      Either driverResult = this.driverProvider.get(null);
      Function1 withBaseSession = HsmSecurityModuleModule.get$1.INSTANCE;
      driverResult = driverResult.<Object>andThen(new HsmSecurityModuleModule.sam$java_util_function_Function$0(withBaseSession))
         .mapRight(new HsmSecurityModuleModule.sam$java_util_function_Function$0(HsmSecurityModuleModule.get$2.INSTANCE));
      Intrinsics.checkNotNullExpressionValue(driverResult, "driverProvider.get(null)\u2026ssion() }.mapRight { it }");
      return driverResult;
   }

   @Override
   public boolean isSoftwareSecurityModule() {
      return this.isSoftwareSecurityModule;
   }

   @NotNull
   @Override
   public StateFlow<String> getSerialNumber() {
      return this.hsmService.getSerialNumber();
   }

   @NotNull
   @Override
   public StateFlow<ZonedDateTime> getExpirationDate() {
      return this.hsmService.getExpirationDate();
   }

   @NotNull
   @Override
   public Flow<SecurityModuleRole> getRole() {
      Flow $this$map$iv = this.hsmService.getRole();
      Flow $this$unsafeTransform$iv$iv = $this$map$iv;
      return new HsmSecurityModuleModule$special$$inlined$map$1($this$unsafeTransform$iv$iv, this);
   }

   private final SecurityModuleRole mapRole(Dongle swsmRole) {
      return switch (swsmRole == null ? -1 : HsmSecurityModuleModule.WhenMappings.$EnumSwitchMapping$0[swsmRole.ordinal()]) {
         case 1 -> SecurityModuleRole.OEM;
         case 2 -> SecurityModuleRole.SP;
         default -> null;
      };
   }

   @NotNull
   @Override
   public Either<ErrorResult, ValidationResult> validateCertificate() {
      return this.hsmService.validateCertificate();
   }

   @NotNull
   @Override
   public Either<ErrorResult, Bes3Certificate> getCurrentCertificate() {
      return this.hsmService.getCurrentDongleCertificate();
   }

   private static final SecurityModuleDriver get$lambda$0(Function1 $tmp0, Object p0) {
      Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
      return (SecurityModuleDriver)$tmp0.invoke(p0);
   }

   public static final SecurityModuleRole access$mapRole(HsmSecurityModuleModule $this, Dongle swsmRole) {
      return $this.mapRole(swsmRole);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0096\u0001\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u00126\b\u0001\u00122 \u0003*\u0018\u0018\u00010\u0004R\u0012\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00060\u00060\u00050\u0004R\u0012\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00060\u00060\u0005 \u0003*J\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u00126\b\u0001\u00122 \u0003*\u0018\u0018\u00010\u0004R\u0012\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00060\u00060\u00050\u0004R\u0012\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00060\u00060\u0005\u0018\u00010\u00010\u00012\u0016\u0010\u0007\u001a\u0012\u0012\u0002\b\u0003 \u0003*\b\u0012\u0002\b\u0003\u0018\u00010\u00050\u0005H\n\u00a2\u0006\u0002\b\b",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "kotlin.jvm.PlatformType",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/HsmDriver$WithSession;",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/HsmDriver;",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/Session;",
            "it",
            "invoke"
      }
   )
   static final class get$1
      extends Lambda<Either<ErrorResult, ? extends HsmDriver<? extends Session>.WithSession>>
      implements Function1<HsmDriver<?>, Either<ErrorResult, ? extends HsmDriver<? extends Session>.WithSession>> {
      public static final HsmSecurityModuleModule.get$1 INSTANCE = new HsmSecurityModuleModule.get$1();

      get$1() {
         super(1);
      }

      public final Either<ErrorResult, ? extends HsmDriver<? extends Session>.WithSession> invoke(HsmDriver<?> it) {
         return it.withBaseSession();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u000126\u0010\u0003\u001a2 \u0002*\u0018\u0018\u00010\u0004R\u0012\u0012\u000e\b\u0001\u0012\n \u0002*\u0004\u0018\u00010\u00060\u00060\u00050\u0004R\u0012\u0012\u000e\b\u0001\u0012\n \u0002*\u0004\u0018\u00010\u00060\u00060\u0005H\n\u00a2\u0006\u0002\b\u0007",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/domain/crypto/SecurityModuleDriver;",
            "kotlin.jvm.PlatformType",
            "it",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/HsmDriver$WithSession;",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/HsmDriver;",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/Session;",
            "invoke"
      }
   )
   static final class get$2 extends Lambda<SecurityModuleDriver> implements Function1<HsmDriver<? extends Session>.WithSession, SecurityModuleDriver> {
      public static final HsmSecurityModuleModule.get$2 INSTANCE = new HsmSecurityModuleModule.get$2();

      get$2() {
         super(1);
      }

      public final SecurityModuleDriver invoke(HsmDriver<? extends Session>.WithSession it) {
         return it;
      }
   }

   // REKONSTRUIERT aus Bytecode (Kotlin-SAM-Adapter, von Vineflower ausgelassen)
   static final class sam$java_util_function_Function$0 implements java.util.function.Function {
      private final kotlin.jvm.functions.Function1 function;

      sam$java_util_function_Function$0(kotlin.jvm.functions.Function1 function) {
         this.function = function;
      }

      @Override
      public final Object apply(Object p0) {
         return this.function.invoke(p0);
      }
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] enumSwitchMapping = new int[com.bosch.ebike.diagnostic.domain.hsm.Dongle.values().length];
         enumSwitchMapping[com.bosch.ebike.diagnostic.domain.hsm.Dongle.OEM.ordinal()] = 1;
         enumSwitchMapping[com.bosch.ebike.diagnostic.domain.hsm.Dongle.SP.ordinal()] = 2;
         $EnumSwitchMapping$0 = enumSwitchMapping;
      }
   }
}
