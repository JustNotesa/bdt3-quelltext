package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.certificates;

import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel;
import com.bosch.ebike.diagnostic.bdp.ui.data.licensing.LicenseRenewState;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.domain.hsm.api.HsmService;
import com.bosch.ebike.diagnostic.domain.securitymodule.api.UpdateableSecurityModule;
import com.bosch.ebike.diagnostic.domain.securitymodule.obc.api.SmUpdateService;
import com.bosch.ebike.diagnostic.domain.securitymodule.obc.api.SmUpdateService.Blacklisted;
import com.bosch.ebike.diagnostic.domain.securitymodule.obc.api.SmUpdateService.ObcError;
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService;
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission;
import com.google.inject.Inject;
import java.util.function.Consumer;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\b\u0010\r\u001a\u00020\u000eH\u0016J\u0014\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/configuration/certificates/CertificateRenewalModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/BdModel;",
         "permissionsService",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/api/PermissionsService;",
         "hsmService",
         "Lcom/bosch/ebike/diagnostic/domain/hsm/api/HsmService;",
         "smUpdateService",
         "Lcom/bosch/ebike/diagnostic/domain/securitymodule/obc/api/SmUpdateService;",
         "(Lcom/bosch/ebike/diagnostic/feature/permissions/api/PermissionsService;Lcom/bosch/ebike/diagnostic/domain/hsm/api/HsmService;Lcom/bosch/ebike/diagnostic/domain/securitymodule/obc/api/SmUpdateService;)V",
         "mayRenewCertificate",
         "Ljavafx/beans/property/BooleanProperty;",
         "getMayRenewCertificate",
         "()Ljavafx/beans/property/BooleanProperty;",
         "startSubscriptions",
         "",
         "updateHsm",
         "onDone",
         "Ljava/util/function/Consumer;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/licensing/LicenseRenewState;",
         "Companion",
         "bdp-ui"
   }
)
public final class CertificateRenewalModel extends BdModel {
   @NotNull
   public static final CertificateRenewalModel.Companion Companion = new CertificateRenewalModel.Companion(null);
   @NotNull
   private final PermissionsService permissionsService;
   @NotNull
   private final HsmService hsmService;
   @NotNull
   private final SmUpdateService smUpdateService;
   @NotNull
   private final BooleanProperty mayRenewCertificate;
   private static final Logger LOGGER = LoggerFactory.getLogger(CertificateRenewalModel.class);

   @Inject
   public CertificateRenewalModel(@NotNull PermissionsService permissionsService, @NotNull HsmService hsmService, @NotNull SmUpdateService smUpdateService) {
      super();
      Intrinsics.checkNotNullParameter(permissionsService, "permissionsService");
      Intrinsics.checkNotNullParameter(hsmService, "hsmService");
      Intrinsics.checkNotNullParameter(smUpdateService, "smUpdateService");
      this.permissionsService = permissionsService;
      this.hsmService = hsmService;
      this.smUpdateService = smUpdateService;
      this.mayRenewCertificate = new SimpleBooleanProperty(false);
   }

   @NotNull
   public final BooleanProperty getMayRenewCertificate() {
      return this.mayRenewCertificate;
   }

   @Override
   public void startSubscriptions() {
      super.startSubscriptions();
      FlowKt.launchIn(
         FlowKt.onEach(this.permissionsService.hasPermission(Permission.SECURITY_HSM_UPDATE), new CertificateRenewalModel.startSubscriptions$1(this, null)),
         CoroutineScopeKt.plus(this.getScope(), this.getJavaFx())
      );
   }

   public final void updateHsm(@NotNull Consumer<LicenseRenewState> onDone) {
      Intrinsics.checkNotNullParameter(onDone, "onDone");
      KotlinBruecke.BuildersKt_launch$default(this.getScope(), null, null, new CertificateRenewalModel.updateHsm$1(this, onDone, null), 3, null);
   }

   public static final HsmService access$getHsmService$p(CertificateRenewalModel $this) {
      return $this.hsmService;
   }

   public static final CoroutineDispatcher access$getJavaFx(CertificateRenewalModel $this) {
      return $this.getJavaFx();
   }

   // Original: public static final access$getLOGGER$cp() – in Java nicht möglich (verdeckt static final aus AbstractService)
   private static final Logger access$getLOGGER$cp$CertificateRenewalModel() {
      return LOGGER;
   }

   public static final SmUpdateService access$getSmUpdateService$p(CertificateRenewalModel $this) {
      return $this.smUpdateService;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/configuration/certificates/CertificateRenewalModel$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "bdp-ui"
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
      f = "CertificateRenewalModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.configuration.certificates.CertificateRenewalModel$startSubscriptions$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class startSubscriptions$1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      boolean Z$0;
      final CertificateRenewalModel this$0;

      startSubscriptions$1(CertificateRenewalModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean it = this.Z$0;
               this.this$0.getMayRenewCertificate().setValue(Boxing.boxBoolean(it));
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         CertificateRenewalModel.startSubscriptions$1 continuation = new CertificateRenewalModel.startSubscriptions$1(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((CertificateRenewalModel.startSubscriptions$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "CertificateRenewalModel.kt",
      l = 53,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.configuration.certificates.CertificateRenewalModel$updateHsm$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class updateHsm$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final CertificateRenewalModel this$0;
      final Consumer<LicenseRenewState> $onDone;

      updateHsm$1(CertificateRenewalModel $receiver, Consumer $onDone, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$onDone = $onDone;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Either result = CertificateRenewalModel.access$getHsmService$p(this.this$0)
                  .getUpdateableSm()
                  .andThen(sm -> CertificateRenewalModel.updateHsm$1.invokeSuspend$lambda$1(this.this$0, sm));
               CoroutineContext javaFxContext = CertificateRenewalModel.access$getJavaFx(this.this$0);
               Function2 block = new CertificateRenewalModel.updateHsm$1.$1(result, this.$onDone, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, continuation) == coroutineSuspended) {
                  return coroutineSuspended;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation<Unit>)(Object)new CertificateRenewalModel.updateHsm$1(this.this$0, this.$onDone, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((CertificateRenewalModel.updateHsm$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      private static final Either<ErrorResult, Unit> invokeSuspend$lambda$1(CertificateRenewalModel this$0, UpdateableSecurityModule it) {
         var updateableSm = it;
         Throwable throwable = null;

         try {
            UpdateableSecurityModule itx = (UpdateableSecurityModule)updateableSm;
            SmUpdateService smUpdateService = CertificateRenewalModel.access$getSmUpdateService$p(this$0);
            Intrinsics.checkNotNullExpressionValue(itx, "it");
            return smUpdateService.updateHsm(itx);
         } catch (Throwable caughtThrowable) {
            throwable = caughtThrowable;
            throw caughtThrowable;
         } finally {
            AutoCloseableKt.closeFinally(updateableSm, throwable);
         }
      }

      @DebugMetadata(
         f = "CertificateRenewalModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.configuration.certificates.CertificateRenewalModel$updateHsm$1$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final Either<ErrorResult, Unit> $result;
         final Consumer<LicenseRenewState> $onDone;

         $1(Either $result, Consumer $onDone, Continuation $completion) {
            super(2, $completion);
            this.$result = $result;
            this.$onDone = $onDone;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  this.$result.handle(
                     e -> CertificateRenewalModel.updateHsm$1.$1.invokeSuspend$lambda$0(this.$onDone, e),
                     it -> CertificateRenewalModel.updateHsm$1.$1.invokeSuspend$lambda$1(this.$onDone, it)
                  );
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new CertificateRenewalModel.updateHsm$1.$1(this.$result, this.$onDone, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((CertificateRenewalModel.updateHsm$1.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }

         private static final void invokeSuspend$lambda$0(Consumer $onDone, ErrorResult e) {
            CertificateRenewalModel.access$getLOGGER$cp$CertificateRenewalModel().error("Could not update HSM: {}", e);
            LicenseRenewState renewState = e instanceof Blacklisted
               ? LicenseRenewState.DONGLE_STOLEN
               : (e instanceof ObcError ? LicenseRenewState.CLOUD_FAILED : LicenseRenewState.HSM_ERROR);
            $onDone.accept(renewState);
         }

         private static final void invokeSuspend$lambda$1(Consumer $onDone, Unit it) {
            CertificateRenewalModel.access$getLOGGER$cp$CertificateRenewalModel().info("Successfully updated HSM");
            $onDone.accept(LicenseRenewState.SUCCESS);
         }
      }
   }
}
