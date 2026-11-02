package com.bosch.ebike.diagnostic.bdp.ui.view.toolupdatemanager;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.application.menu.Menu;
import com.bosch.ebike.diagnostic.bdp.ui.application.menu.menubutton.BdMenuButton;
import com.bosch.ebike.diagnostic.bdp.ui.application.menu.menubutton.BdMenuButtonFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.type.MenuItem;
import com.bosch.ebike.diagnostic.bdp.ui.common.service.AbstractUiService;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.toolupdatemanager.menu.ToolUpdateManagerMetaNavigationButtonView;
import com.bosch.ebike.diagnostic.bdp.ui.view.toolupdatemanager.menu.ToolUpdateManagerMetaNavigationButtonViewModel;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService;
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService;
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission;
import com.google.inject.Inject;
import de.saxsys.mvvmfx.ViewTuple;
import java.util.function.Consumer;
import java.util.function.Supplier;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.StringProperty;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u001a\u0010\u0016\u001a\u00020\u00172\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u0019J\b\u0010\u001c\u001a\u00020\u0017H\u0015R\u0014\u0010\r\u001a\u00020\u000eX\u0086D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u0014\u001a\u00020\u00158\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/toolupdatemanager/ToolUpdateButtonProvider;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/service/AbstractUiService;",
         "menuButtonFactory",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/application/menu/menubutton/BdMenuButtonFactory;",
         "menu",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/application/menu/Menu;",
         "viewLoader",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/bdview/BdFluentViewLoader;",
         "permissionsService",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/api/PermissionsService;",
         "systemStateService",
         "Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/application/menu/menubutton/BdMenuButtonFactory;Lcom/bosch/ebike/diagnostic/bdp/ui/application/menu/Menu;Lcom/bosch/ebike/diagnostic/base/ui/control/bdview/BdFluentViewLoader;Lcom/bosch/ebike/diagnostic/feature/permissions/api/PermissionsService;Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;)V",
         "TOOL_UPDATE_META_BUTTON_SORT_ORDER",
         "",
         "getTOOL_UPDATE_META_BUTTON_SORT_ORDER",
         "()I",
         "isLoggedIn",
         "Ljavafx/beans/property/SimpleBooleanProperty;",
         "mayUpdateBdp",
         "toolUpdateTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/toolupdatemanager/ToolUpdateTexts;",
         "createUpdateButton",
         "",
         "popupSupplier",
         "Ljava/util/function/Supplier;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/contract/popup/BdPopupControl;",
         "Ljava/lang/Void;",
         "doInit",
         "bdp-ui"
   }
)
public final class ToolUpdateButtonProvider extends AbstractUiService {
   @NotNull
   private final BdMenuButtonFactory menuButtonFactory;
   @NotNull
   private final Menu menu;
   @NotNull
   private final BdFluentViewLoader viewLoader;
   @NotNull
   private final PermissionsService permissionsService;
   @NotNull
   private final SystemStateService systemStateService;
   private final int TOOL_UPDATE_META_BUTTON_SORT_ORDER;
   @InjectTexts
   private ToolUpdateTexts toolUpdateTexts;
   @NotNull
   private final SimpleBooleanProperty mayUpdateBdp;
   @NotNull
   private final SimpleBooleanProperty isLoggedIn;

   @Inject
   public ToolUpdateButtonProvider(
      @NotNull BdMenuButtonFactory menuButtonFactory,
      @NotNull Menu menu,
      @NotNull BdFluentViewLoader viewLoader,
      @NotNull PermissionsService permissionsService,
      @NotNull SystemStateService systemStateService
   ) {
      super(CollectionsKt.listOf(checkConstructorParameters(menuButtonFactory, menu, viewLoader, permissionsService, systemStateService)));
      this.menuButtonFactory = menuButtonFactory;
      this.menu = menu;
      this.viewLoader = viewLoader;
      this.permissionsService = permissionsService;
      this.systemStateService = systemStateService;
      this.TOOL_UPDATE_META_BUTTON_SORT_ORDER = 5;
      this.mayUpdateBdp = new SimpleBooleanProperty(true);
      this.isLoggedIn = new SimpleBooleanProperty(true);
   }

   /**
    * Die null-Prüfungen der Konstruktor-Parameter stehen im Bytecode vor dem Aufruf
    * des Super-Konstruktors, in Java muss der super()-Aufruf aber die erste Anweisung
    * sein. Der Hilfsaufruf wird deshalb als super()-Argument ausgewertet und hält so
    * die Reihenfolge (Prüfen, Array anlegen, listOf, super) bei.
    */
   private static IService[] checkConstructorParameters(
      BdMenuButtonFactory menuButtonFactory,
      Menu menu,
      BdFluentViewLoader viewLoader,
      PermissionsService permissionsService,
      SystemStateService systemStateService
   ) {
      Intrinsics.checkNotNullParameter(menuButtonFactory, "menuButtonFactory");
      Intrinsics.checkNotNullParameter(menu, "menu");
      Intrinsics.checkNotNullParameter(viewLoader, "viewLoader");
      Intrinsics.checkNotNullParameter(permissionsService, "permissionsService");
      Intrinsics.checkNotNullParameter(systemStateService, "systemStateService");
      return new IService[]{permissionsService, systemStateService};
   }

   public final int getTOOL_UPDATE_META_BUTTON_SORT_ORDER() {
      return this.TOOL_UPDATE_META_BUTTON_SORT_ORDER;
   }

   @Inject
   @Override
   protected void doInit() {
      FlowKt.launchIn(
         FlowKt.onEach(this.permissionsService.hasPermission(Permission.GENERAL_BDP_UPDATE), new ToolUpdateButtonProvider.doInit$1(this, null)),
         this.getScope()
      );
      FlowKt.launchIn(FlowKt.onEach(this.systemStateService.isLoggedIn(), new ToolUpdateButtonProvider.doInit$2(this, null)), this.getScope());
   }

   public final void createUpdateButton(@NotNull Supplier<BdPopupControl<Void>> popupSupplier) {
      Intrinsics.checkNotNullParameter(popupSupplier, "popupSupplier");
      ViewTuple viewTuple = this.viewLoader.load(ToolUpdateManagerMetaNavigationButtonView.class);
      ((ToolUpdateManagerMetaNavigationButtonViewModel)viewTuple.getViewModel()).setToolUpdateManagerPopupSupplier(popupSupplier);
      BooleanBinding visibilityBinding = this.mayUpdateBdp.and(((ToolUpdateManagerMetaNavigationButtonViewModel)viewTuple.getViewModel()).isAnyIconVisible());
      BdMenuButton updateButton = this.menuButtonFactory
         .createButton(MenuItem.TOOL_UPDATE, this.TOOL_UPDATE_META_BUTTON_SORT_ORDER, "btnToolUpdate", null, null, visibilityBinding);
      updateButton.graphicProperty().setValue(viewTuple.getView());
      ListenerHandle.createReadableFor(this.isLoggedIn, (Consumer<Boolean>)(loggedIn) -> createUpdateButton$lambda$0(updateButton, this, loggedIn))
         .readAndSubscribe();
      this.menu.addMetaNavigationItem(updateButton);
   }

   private static final void createUpdateButton$lambda$0(BdMenuButton $updateButton, ToolUpdateButtonProvider this$0, Boolean loggedIn) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      if (!loggedIn) {
         StringProperty deactivationTextProperty = $updateButton.deactivationTextProperty();
         ToolUpdateTexts toolUpdateTextsValue = this$0.toolUpdateTexts;
         if (this$0.toolUpdateTexts == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolUpdateTexts");
            toolUpdateTextsValue = null;
         }

         deactivationTextProperty.bind(toolUpdateTextsValue.youAreNotLoggedIn());
      } else {
         $updateButton.deactivationTextProperty().unbind();
         $updateButton.deactivationTextProperty().setValue((String)null);
      }
   }

   public static final CoroutineDispatcher access$getJavaFx(ToolUpdateButtonProvider $this) {
      return $this.getJavaFx();
   }

   public static final SimpleBooleanProperty access$getMayUpdateBdp$p(ToolUpdateButtonProvider $this) {
      return $this.mayUpdateBdp;
   }

   public static final SimpleBooleanProperty access$isLoggedIn$p(ToolUpdateButtonProvider $this) {
      return $this.isLoggedIn;
   }

   @DebugMetadata(
      f = "ToolUpdateButtonProvider.kt",
      l = 59,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.toolupdatemanager.ToolUpdateButtonProvider$doInit$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      boolean Z$0;
      final ToolUpdateButtonProvider this$0;

      doInit$1(ToolUpdateButtonProvider $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean it = this.Z$0;
               CoroutineContext context = ToolUpdateButtonProvider.access$getJavaFx(this.this$0);
               Function2 block = new ToolUpdateButtonProvider.doInit$1.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(context, block, continuation) == suspended) {
                  return suspended;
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
         ToolUpdateButtonProvider.doInit$1 continuation = new ToolUpdateButtonProvider.doInit$1(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((ToolUpdateButtonProvider.doInit$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @Nullable
      @Override
      public final Object invoke(Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return this.invoke(p1.booleanValue(), p2);
      }

      @DebugMetadata(
         f = "ToolUpdateButtonProvider.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.toolupdatemanager.ToolUpdateButtonProvider$doInit$1$1"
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
         final ToolUpdateButtonProvider this$0;
         final boolean $it;

         $1(ToolUpdateButtonProvider $receiver, boolean $it, Continuation $completion) {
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
                  ToolUpdateButtonProvider.access$getMayUpdateBdp$p(this.this$0).setValue(Boxing.boxBoolean(this.$it));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new ToolUpdateButtonProvider.doInit$1.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((ToolUpdateButtonProvider.doInit$1.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "ToolUpdateButtonProvider.kt",
      l = 61,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.toolupdatemanager.ToolUpdateButtonProvider$doInit$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$2 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      boolean Z$0;
      final ToolUpdateButtonProvider this$0;

      doInit$2(ToolUpdateButtonProvider $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean it = this.Z$0;
               CoroutineContext context = ToolUpdateButtonProvider.access$getJavaFx(this.this$0);
               Function2 block = new ToolUpdateButtonProvider.doInit$2.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(context, block, continuation) == suspended) {
                  return suspended;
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
         ToolUpdateButtonProvider.doInit$2 continuation = new ToolUpdateButtonProvider.doInit$2(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((ToolUpdateButtonProvider.doInit$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @Nullable
      @Override
      public final Object invoke(Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return this.invoke(p1.booleanValue(), p2);
      }

      @DebugMetadata(
         f = "ToolUpdateButtonProvider.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.toolupdatemanager.ToolUpdateButtonProvider$doInit$2$1"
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
         final ToolUpdateButtonProvider this$0;
         final boolean $it;

         $1(ToolUpdateButtonProvider $receiver, boolean $it, Continuation $completion) {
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
                  ToolUpdateButtonProvider.access$isLoggedIn$p(this.this$0).setValue(Boxing.boxBoolean(this.$it));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new ToolUpdateButtonProvider.doInit$2.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((ToolUpdateButtonProvider.doInit$2.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }
}
