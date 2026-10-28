package com.bosch.ebike.diagnostic.bdp.ui.application.menu;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdUpdateReleaseSetBes3;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2DuApplication;
import com.bosch.ebike.diagnostic.bdp.domain.service.assistmode.AssistModeAddress.DataPoints.SelectedReleaseSet;
import com.bosch.ebike.diagnostic.bdp.domain.service.assistmode.AssistModeAddress.Methods.GetInstallableAssistModes;
import com.bosch.ebike.diagnostic.bdp.domain.service.releaseset.ComponentUpdateCheck;
import com.bosch.ebike.diagnostic.bdp.domain.service.releaseset.ComponentUpdateCheckStatus;
import com.bosch.ebike.diagnostic.bdp.domain.service.releaseset.ReleaseSetAddress.DataPoints.AvailableReleaseSets;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateReleaseSetInfoBes2;
import com.bosch.ebike.diagnostic.feature.releaseset.api.ReleaseSetServiceBes2;
import com.bosch.ebike.diagnostic.service.bes2.Bes2MotorInformationService;
import com.google.inject.Inject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.Consumer;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002J\b\u0010\u0011\u001a\u00020\u000eH\u0016J\b\u0010\u0012\u001a\u00020\u000eH\u0016J\"\u0010\u0013\u001a\u00020\u000e2\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u0015H\u0002J\u0012\u0010\u0019\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/application/menu/ApplicationMenuModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/BdModel;",
         "duInfoService",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorInformationService;",
         "releaseSetService",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/api/ReleaseSetServiceBes2;",
         "mixin",
         "Lcom/bosch/ebike/diagnostic/common/bus/ParticipantMixin;",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorInformationService;Lcom/bosch/ebike/diagnostic/feature/releaseset/api/ReleaseSetServiceBes2;Lcom/bosch/ebike/diagnostic/common/bus/ParticipantMixin;)V",
         "numberOfAvailableApplications",
         "Ljavafx/beans/property/IntegerProperty;",
         "getNumberOfAvailableApplications",
         "()Ljavafx/beans/property/IntegerProperty;",
         "handleComponentUpdateCheck",
         "",
         "update",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/releaseset/ComponentUpdateCheck;",
         "startSubscriptions",
         "stopSubscriptions",
         "updateNumberOfApplicationsBes2",
         "releaseSetResponse",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/releaseset/ComponentUpdateCheckStatus;",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfoBes2;",
         "updateNumberOfInstallableAssistModes",
         "selectedReleaseSet",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdUpdateReleaseSetBes3;",
         "bdp-ui"
   }
)
public final class ApplicationMenuModel extends BdModel {
   @NotNull
   private final Bes2MotorInformationService duInfoService;
   @NotNull
   private final ReleaseSetServiceBes2 releaseSetService;
   @NotNull
   private final ParticipantMixin mixin;
   @NotNull
   private final IntegerProperty numberOfAvailableApplications;

   @Inject
   private ApplicationMenuModel(Bes2MotorInformationService duInfoService, ReleaseSetServiceBes2 releaseSetService, ParticipantMixin mixin) {
      this.duInfoService = duInfoService;
      this.releaseSetService = releaseSetService;
      this.mixin = mixin;
      this.numberOfAvailableApplications = new SimpleIntegerProperty(0);
   }

   @NotNull
   public final IntegerProperty getNumberOfAvailableApplications() {
      return this.numberOfAvailableApplications;
   }

   @Override
   public void startSubscriptions() {
      super.startSubscriptions();
      FlowKt.launchIn(
         FlowKt.onEach(this.releaseSetService.getAvailableReleaseSets(), new ApplicationMenuModel.startSubscriptions$1(this, null)), this.getScope()
      );
      this.mixin.subscribeToDataPointAndRead(AvailableReleaseSets.INSTANCE, (Consumer<ComponentUpdateCheck>)(it -> ApplicationMenuModel.startSubscriptions$lambda$0(this, it)));
      this.mixin.subscribeToDataPointAndRead(SelectedReleaseSet.INSTANCE, (Consumer<IbdUpdateReleaseSetBes3>)(it -> ApplicationMenuModel.startSubscriptions$lambda$1(this, it)));
   }

   @Override
   public void stopSubscriptions() {
      super.stopSubscriptions();
      this.mixin.unsubscribeAllFromDataPoint(AvailableReleaseSets.INSTANCE);
      this.mixin.unsubscribeAllFromDataPoint(SelectedReleaseSet.INSTANCE);
   }

   private final void updateNumberOfApplicationsBes2(Either<ComponentUpdateCheckStatus, List<IbdUpdateReleaseSetInfoBes2>> releaseSetResponse) {
      IntegerProperty var10000 = this.numberOfAvailableApplications;
      Object var10001 = releaseSetResponse.mapRight(ApplicationMenuModel::updateNumberOfApplicationsBes2$lambda$3).orElse(CollectionsKt.emptyList());
      Intrinsics.checkNotNullExpressionValue(var10001, "releaseSetResponse.mapRi\u2026()\n    }.orElse(listOf())");
      Iterable $this$filter$iv = (Iterable)var10001;
      IntegerProperty var11 = var10000;
      int $i$f$filter = 0;
      Iterable $this$filterTo$iv$iv = $this$filter$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterTo = 0;

      for (Object element$iv$iv : $this$filterTo$iv$iv) {
         Bes2DuApplication it = (Bes2DuApplication)element$iv$iv;
         int $i$a$$filter$ApplicationMenuModel$updateNumberOfApplicationsBes2$2 = 0;
         if (!Intrinsics.areEqual(it.getName(), this.duInfoService.getApplicationId().getValue())
            && it.getProductLine() == this.duInfoService.getProductLine().getValue()) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      var11.setValue(((List)destination$iv$iv).size());
   }

   private final void handleComponentUpdateCheck(ComponentUpdateCheck update) {
      if (update != null && update.getStatus() == ComponentUpdateCheckStatus.UPDATE_CHECK_FINISHED) {
         IbdUpdateReleaseSetBes3 selectedReleaseSet = this.mixin.getBus().read(SelectedReleaseSet.INSTANCE);
         this.updateNumberOfInstallableAssistModes(selectedReleaseSet);
      } else {
         this.numberOfAvailableApplications.setValue(0);
      }
   }

   private final void updateNumberOfInstallableAssistModes(IbdUpdateReleaseSetBes3 selectedReleaseSet) {
      var availableAssistModes = new ArrayList();
      if (selectedReleaseSet != null) {
         IbdUpdateReleaseSetBes3 it = selectedReleaseSet;
         int $i$a$$let$ApplicationMenuModel$updateNumberOfInstallableAssistModes$1 = 0;
         availableAssistModes.addAll(it.getDuAssistModes());
      }

      Collection installableAssistModes = (Collection)this.mixin.getBus().rpcSync(GetInstallableAssistModes.INSTANCE, availableAssistModes).orElse(new ArrayList<>());
      this.numberOfAvailableApplications.setValue(installableAssistModes.size());
   }

   private static final void startSubscriptions$lambda$0(ApplicationMenuModel this$0, ComponentUpdateCheck it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.handleComponentUpdateCheck(it);
   }

   private static final void startSubscriptions$lambda$1(ApplicationMenuModel this$0, IbdUpdateReleaseSetBes3 it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.updateNumberOfInstallableAssistModes(it);
   }

   private static final List updateNumberOfApplicationsBes2$lambda$3(List it) {
      Intrinsics.checkNotNullExpressionValue(it, "it");
      Iterable $this$flatMap$iv = it;
      int $i$f$flatMap = 0;
      Iterable $this$filterIsInstanceTo$iv$iv = $this$flatMap$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$flatMapTo = 0;

      for (Object element$iv$iv : $this$filterIsInstanceTo$iv$iv) {
         IbdUpdateReleaseSetInfoBes2 itx = (IbdUpdateReleaseSetInfoBes2)element$iv$iv;
         int $i$a$$flatMap$ApplicationMenuModel$updateNumberOfApplicationsBes2$1$1 = 0;
         Iterable list$iv$iv = itx.getArtifacts();
         CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
      }

      $this$flatMap$iv = (Iterable & List)destination$iv$iv;
      $i$f$flatMap = 0;
      $this$filterIsInstanceTo$iv$iv = $this$flatMap$iv;
      destination$iv$iv = new ArrayList();
      $i$f$flatMapTo = 0;

      for (Object element$iv$iv : $this$filterIsInstanceTo$iv$iv) {
         if (element$iv$iv instanceof Bes2DuApplication) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      return (List)destination$iv$iv;
   }

   public static final void access$updateNumberOfApplicationsBes2(ApplicationMenuModel $this, Either releaseSetResponse) {
      $this.updateNumberOfApplicationsBes2(releaseSetResponse);
   }

   @DebugMetadata(
      f = "ApplicationMenuModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.application.menu.ApplicationMenuModel$startSubscriptions$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003H\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "it",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/releaseset/ComponentUpdateCheckStatus;",
            "",
            "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfoBes2;"
      }
   )
   static final class startSubscriptions$1
      extends SuspendLambda
      implements Function2<Either<ComponentUpdateCheckStatus, List<IbdUpdateReleaseSetInfoBes2>>, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final ApplicationMenuModel this$0;

      startSubscriptions$1(ApplicationMenuModel $receiver, Continuation $completion) {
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
               Either it = (Either)this.L$0;
               ApplicationMenuModel.access$updateNumberOfApplicationsBes2(this.this$0, it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         ApplicationMenuModel.startSubscriptions$1 var3 = new ApplicationMenuModel.startSubscriptions$1(this.this$0, $completion);
         var3.L$0 = value;
         return (Continuation<Unit>)(Object) var3;
      }

      @Nullable
      public final Object invoke(@NotNull Either<ComponentUpdateCheckStatus, List<IbdUpdateReleaseSetInfoBes2>> p1, @Nullable Continuation<? super Unit> p2) {
         return ((ApplicationMenuModel.startSubscriptions$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
