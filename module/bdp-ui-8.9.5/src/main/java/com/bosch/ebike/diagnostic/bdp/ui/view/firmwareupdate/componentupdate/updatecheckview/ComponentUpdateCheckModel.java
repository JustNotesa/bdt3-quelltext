package com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.updatecheckview;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.Methods.GetCurrentBdpVersion;
import com.bosch.ebike.diagnostic.bdp.domain.service.releaseset.ComponentUpdateCheckStatus;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.feature.bikeupdate.api.BikeUpdateBikeInformationService;
import com.bosch.ebike.diagnostic.feature.bikeupdate.api.IbdBikeUpdateService;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateComponentId;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateReleaseSetInfo;
import com.google.inject.Inject;
import com.vdurmont.semver4j.Semver;
import java.util.List;
import java.util.function.Consumer;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u001f\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000e\u0010\u0016\u001a\n \f*\u0004\u0018\u00010\u00170\u0017J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bJ\b\u0010\u001c\u001a\u00020\u001dH\u0016R5\u0010\t\u001a&\u0012\f\u0012\n \f*\u0004\u0018\u00010\u000b0\u000b \f*\u0012\u0012\f\u0012\n \f*\u0004\u0018\u00010\u000b0\u000b\u0018\u00010\n0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001f\u0010\u0011\u001a\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00010\u00130\u00130\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015\u00a8\u0006\u001f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/BdModel;",
         "ibdBikeUpdateService",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/api/IbdBikeUpdateService;",
         "ibdBikeUpdateBikeInformationService",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/api/BikeUpdateBikeInformationService;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "(Lcom/bosch/ebike/diagnostic/feature/bikeupdate/api/IbdBikeUpdateService;Lcom/bosch/ebike/diagnostic/feature/bikeupdate/api/BikeUpdateBikeInformationService;Lcom/bosch/ebike/diagnostic/common/bus/Bus;)V",
         "availableReleaseSets",
         "Ljavafx/collections/ObservableList;",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfo;",
         "kotlin.jvm.PlatformType",
         "getAvailableReleaseSets",
         "()Ljavafx/collections/ObservableList;",
         "getBus",
         "()Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "updateCheckStatus",
         "Ljavafx/beans/property/SimpleObjectProperty;",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/releaseset/ComponentUpdateCheckStatus;",
         "getUpdateCheckStatus",
         "()Ljavafx/beans/property/SimpleObjectProperty;",
         "getBdpVersion",
         "Lcom/vdurmont/semver4j/Semver;",
         "getTypeVariant",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "component",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateComponentId;",
         "startSubscriptions",
         "",
         "Companion",
         "bdp-ui"
   }
)
public final class ComponentUpdateCheckModel extends BdModel {
   @NotNull
   public static final ComponentUpdateCheckModel.Companion Companion = new ComponentUpdateCheckModel.Companion(null);
   @NotNull
   private final IbdBikeUpdateService ibdBikeUpdateService;
   @NotNull
   private final BikeUpdateBikeInformationService ibdBikeUpdateBikeInformationService;
   @NotNull
   private final Bus bus;
   @NotNull
   private final SimpleObjectProperty<ComponentUpdateCheckStatus> updateCheckStatus;
   private final ObservableList<IbdUpdateReleaseSetInfo> availableReleaseSets;
   private static final Logger LOGGER = LoggerFactory.getLogger(ComponentUpdateCheckModel.class);

   @Inject
   private ComponentUpdateCheckModel(IbdBikeUpdateService ibdBikeUpdateService, BikeUpdateBikeInformationService ibdBikeUpdateBikeInformationService, Bus bus) {
      this.ibdBikeUpdateService = ibdBikeUpdateService;
      this.ibdBikeUpdateBikeInformationService = ibdBikeUpdateBikeInformationService;
      this.bus = bus;
      this.updateCheckStatus = new SimpleObjectProperty<>(ComponentUpdateCheckStatus.PENDING);
      this.availableReleaseSets = FXCollections.observableArrayList();
   }

   @NotNull
   public final Bus getBus() {
      return this.bus;
   }

   @NotNull
   public final SimpleObjectProperty<ComponentUpdateCheckStatus> getUpdateCheckStatus() {
      return this.updateCheckStatus;
   }

   public final ObservableList<IbdUpdateReleaseSetInfo> getAvailableReleaseSets() {
      return this.availableReleaseSets;
   }

   @Override
   public void startSubscriptions() {
      super.startSubscriptions();
      this.availableReleaseSets.clear();
      this.updateCheckStatus.setValue(ComponentUpdateCheckStatus.PENDING);
      FlowKt.launchIn(
         FlowKt.onEach(this.ibdBikeUpdateService.getAvailableReleaseSets(), new ComponentUpdateCheckModel.startSubscriptions$1(this, null)), this.getScope()
      );
   }

   public final Semver getBdpVersion() {
      return this.bus
         .rpcSync(GetCurrentBdpVersion.INSTANCE)
         .observeLeft(EitherUtils.log(LOGGER, "Error getting BDP version"))
         .orElse(new Semver("0.0.0"))
         .withClearedSuffixAndBuild();
   }

   @NotNull
   public final TYPE_VARIANT getTypeVariant(@NotNull IbdUpdateComponentId component) {
      Intrinsics.checkNotNullParameter(component, "component");
      return this.ibdBikeUpdateBikeInformationService.getComponentInfoNow(component).getTypeVariant();
   }

   public static final CoroutineScope access$getScope(ComponentUpdateCheckModel $this) {
      return $this.getScope();
   }

   public static final CoroutineDispatcher access$getJavaFx(ComponentUpdateCheckModel $this) {
      return $this.getJavaFx();
   }

   // Original: public static final access$getLOGGER$cp() – in Java nicht möglich (verdeckt static final aus AbstractService)
   private static final Logger access$getLOGGER$cp$ComponentUpdateCheckModel() {
      return LOGGER;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/updatecheckview/ComponentUpdateCheckModel$Companion;",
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
      f = "ComponentUpdateCheckModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.updatecheckview.ComponentUpdateCheckModel$startSubscriptions$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003H\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "it",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/releaseset/ComponentUpdateCheckStatus;",
            "",
            "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfo;"
      }
   )
   static final class startSubscriptions$1
      extends SuspendLambda
      implements Function2<Either<ComponentUpdateCheckStatus, ? extends List<? extends IbdUpdateReleaseSetInfo>>, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final ComponentUpdateCheckModel this$0;

      startSubscriptions$1(ComponentUpdateCheckModel $receiver, Continuation $completion) {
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
               it.handle(
                  (Consumer<ComponentUpdateCheckStatus>) status -> ComponentUpdateCheckModel.startSubscriptions$1.invokeSuspend$lambda$0(this.this$0, status),
                  new ComponentUpdateCheckModel.startSubscriptions$1.$2(this.this$0)
               );
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         ComponentUpdateCheckModel.startSubscriptions$1 continuation = new ComponentUpdateCheckModel.startSubscriptions$1(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object) continuation;
      }

      @Nullable
      public final Object invoke(
         @NotNull Either<ComponentUpdateCheckStatus, ? extends List<? extends IbdUpdateReleaseSetInfo>> p1, @Nullable Continuation<? super Unit> p2
      ) {
         return ((ComponentUpdateCheckModel.startSubscriptions$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      private static final void invokeSuspend$lambda$0(ComponentUpdateCheckModel this$0, ComponentUpdateCheckStatus it) {
         KotlinBruecke.BuildersKt_launch$default(
            ComponentUpdateCheckModel.access$getScope(this$0),
            ComponentUpdateCheckModel.access$getJavaFx(this$0),
            null,
            new ComponentUpdateCheckModel.startSubscriptions$1.$1$1(this$0, it, null),
            2,
            null
         );
         ComponentUpdateCheckModel.access$getLOGGER$cp$ComponentUpdateCheckModel().info("Update check status: {}", it);
      }

      @DebugMetadata(
         f = "ComponentUpdateCheckModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.updatecheckview.ComponentUpdateCheckModel$startSubscriptions$1$1$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final ComponentUpdateCheckModel this$0;
         final ComponentUpdateCheckStatus $it;

         $1$1(ComponentUpdateCheckModel $receiver, ComponentUpdateCheckStatus $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  this.this$0.getAvailableReleaseSets().clear();
                  this.this$0.getUpdateCheckStatus().setValue(this.$it);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object) new ComponentUpdateCheckModel.startSubscriptions$1.$1$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((ComponentUpdateCheckModel.startSubscriptions$1.$1$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0002\b\u0006",
         d2 = {"<anonymous>", "", "it", "", "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfo;", "kotlin.jvm.PlatformType", "accept"}
      )
      static final class $2<T> implements Consumer {
         final ComponentUpdateCheckModel this$0;

         $2(ComponentUpdateCheckModel $receiver) {
            this.this$0 = $receiver;
         }

         public final void accept(List<? extends IbdUpdateReleaseSetInfo> it) {
            KotlinBruecke.BuildersKt_launch$default(
               ComponentUpdateCheckModel.access$getScope(this.this$0),
               ComponentUpdateCheckModel.access$getJavaFx(this.this$0),
               null,
               new ComponentUpdateCheckModel.startSubscriptions$1.$2.$1(this.this$0, it, null),
               2,
               null
            );
            ComponentUpdateCheckModel.access$getLOGGER$cp$ComponentUpdateCheckModel().info("Update check status: UPDATE_CHECK_FINISHED");
         }

         // Original: Brücke Object accept(Object) -> List; in Java eine zweite Überladung
         public void accept(Object it) {
            this.accept((List<? extends IbdUpdateReleaseSetInfo>)it);
         }

         @DebugMetadata(
            f = "ComponentUpdateCheckModel.kt",
            l = {},
            i = {},
            s = {},
            n = {},
            m = "invokeSuspend",
            c = "com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.updatecheckview.ComponentUpdateCheckModel$startSubscriptions$1$2$1"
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
            final ComponentUpdateCheckModel this$0;
            final List<IbdUpdateReleaseSetInfo> $it;

            $1(ComponentUpdateCheckModel $receiver, List $it, Continuation $completion) {
               super(2, $completion);
               this.this$0 = $receiver;
               this.$it = $it;
            }

            @Nullable
            @Override
            public final Object invokeSuspend(@NotNull Object $result) {
               IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     this.this$0.getAvailableReleaseSets().setAll(this.$it);
                     this.this$0.getUpdateCheckStatus().setValue(ComponentUpdateCheckStatus.UPDATE_CHECK_FINISHED);
                     return Unit.INSTANCE;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }
            }

            @NotNull
            @Override
            public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
               return (Continuation<Unit>)(Object) new ComponentUpdateCheckModel.startSubscriptions$1.$2.$1(this.this$0, this.$it, $completion);
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
               return ((ComponentUpdateCheckModel.startSubscriptions$1.$2.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
         }
      }
   }
}
