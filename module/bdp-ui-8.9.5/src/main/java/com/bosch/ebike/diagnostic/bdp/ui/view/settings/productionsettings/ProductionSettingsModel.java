package com.bosch.ebike.diagnostic.bdp.ui.view.settings.productionsettings;

import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel;
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService;
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission;
import com.google.inject.Inject;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\t\u001a\u00020\nH\u0016R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/settings/productionsettings/ProductionSettingsModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/BdModel;",
         "permissionsService",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/api/PermissionsService;",
         "(Lcom/bosch/ebike/diagnostic/feature/permissions/api/PermissionsService;)V",
         "maySeeProductionSettings",
         "Ljavafx/beans/property/BooleanProperty;",
         "getMaySeeProductionSettings",
         "()Ljavafx/beans/property/BooleanProperty;",
         "startSubscriptions",
         "",
         "bdp-ui"
   }
)
public final class ProductionSettingsModel extends BdModel {
   @NotNull
   private final PermissionsService permissionsService;
   @NotNull
   private final BooleanProperty maySeeProductionSettings;

   @Inject
   public ProductionSettingsModel(@NotNull PermissionsService permissionsService) {
      super();
      Intrinsics.checkNotNullParameter(permissionsService, "permissionsService");
      this.permissionsService = permissionsService;
      this.maySeeProductionSettings = new SimpleBooleanProperty(false);
   }

   @NotNull
   public final BooleanProperty getMaySeeProductionSettings() {
      return this.maySeeProductionSettings;
   }

   @Override
   public void startSubscriptions() {
      super.startSubscriptions();
      FlowKt.launchIn(
         FlowKt.onEach(this.permissionsService.hasPermission(Permission.PRODUCTION_PRODUCE_BIKE), new ProductionSettingsModel.startSubscriptions$1(this, null)),
         CoroutineScopeKt.plus(this.getScope(), this.getJavaFx())
      );
   }

   @DebugMetadata(
      f = "ProductionSettingsModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.settings.productionsettings.ProductionSettingsModel$startSubscriptions$1"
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
      final ProductionSettingsModel this$0;

      startSubscriptions$1(ProductionSettingsModel $receiver, Continuation $completion) {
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
               this.this$0.getMaySeeProductionSettings().setValue(Boxing.boxBoolean(it));
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         ProductionSettingsModel.startSubscriptions$1 continuation = new ProductionSettingsModel.startSubscriptions$1(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((ProductionSettingsModel.startSubscriptions$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @Nullable
      @Override
      public final Object invoke(Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return this.invoke(p1.booleanValue(), p2);
      }
   }
}
