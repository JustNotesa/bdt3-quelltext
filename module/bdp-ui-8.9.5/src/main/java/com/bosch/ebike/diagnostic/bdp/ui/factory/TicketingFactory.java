package com.bosch.ebike.diagnostic.bdp.ui.factory;

import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonBase.ButtonType;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.service.AbstractUiService;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.bosch.ebike.diagnostic.bdp.ui.view.ticketing.CreateNewServiceCaseAction;
import com.bosch.ebike.diagnostic.bdp.ui.view.ticketing.EditServiceCaseServicePartnerAction;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService;
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context;
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService;
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.concurrent.Callable;
import javafx.beans.Observable;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.value.ObservableBooleanValue;
import javafx.event.ActionEvent;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 +2\u00020\u0001:\u0002+,B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\b\u0010\u001d\u001a\u00020\u001eH\u0014J\u0018\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0002J \u0010$\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020!2\u0006\u0010\u0010\u001a\u00020%2\u0006\u0010\r\u001a\u00020%H\u0002J\u0018\u0010&\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020!2\u0006\u0010\u0010\u001a\u00020%H\u0002J\u000e\u0010'\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020!J\u000e\u0010)\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020!R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u00020\f8\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u00020\u00128\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u0015\u001a\u00020\u00168\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c\u00a8\u0006-",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/factory/TicketingFactory;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/service/AbstractUiService;",
         "bdPropertiesFactory",
         "Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;",
         "permissionsService",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/api/PermissionsService;",
         "systemStateService",
         "Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;",
         "(Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;Lcom/bosch/ebike/diagnostic/feature/permissions/api/PermissionsService;Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;)V",
         "diagtextProperties",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/factory/TicketingFactory$DiagnosticOverviewSharedTexts;",
         "editServiceCaseServicePartnerAction",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/ticketing/EditServiceCaseServicePartnerAction;",
         "isContextIbd",
         "Ljavafx/beans/property/SimpleBooleanProperty;",
         "isContextSp",
         "isLoggedIn",
         "languageWrapper",
         "Lcom/bosch/ebike/diagnostic/base/ui/style/LanguageWrapper;",
         "mayCreateServiceCases",
         "mayUpdateServiceCases",
         "newServiceCaseAction",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/ticketing/CreateNewServiceCaseAction;",
         "getPermissionsService",
         "()Lcom/bosch/ebike/diagnostic/feature/permissions/api/PermissionsService;",
         "sharedTextProperties",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$TxtProperties;",
         "getSystemStateService",
         "()Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;",
         "doInit",
         "",
         "initCommonServiceCaseButtonProperty",
         "bdButtonProperty",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/button/BdButtonProperty;",
         "deactivationTextProperty",
         "Ljavafx/beans/binding/StringBinding;",
         "initCreateServiceCaseButtonProperty",
         "Ljavafx/beans/value/ObservableBooleanValue;",
         "initEditServiceCaseButtonProperty",
         "initEditServiceCaseButtonPropertyForActionBar",
         "editServiceCase",
         "initNewServiceCaseButtonPropertyForActionBar",
         "newServiceCase",
         "Companion",
         "DiagnosticOverviewSharedTexts",
         "bdp-ui"
   }
)
public final class TicketingFactory extends AbstractUiService {
   @NotNull
   public static final TicketingFactory.Companion Companion = new TicketingFactory.Companion(null);
   @NotNull
   private final PermissionsService permissionsService;
   @NotNull
   private final SystemStateService systemStateService;
   @NotNull
   private final TxtProperties sharedTextProperties;
   @NotNull
   private final TicketingFactory.DiagnosticOverviewSharedTexts diagtextProperties;
   @NotNull
   private final SimpleBooleanProperty mayCreateServiceCases;
   @NotNull
   private final SimpleBooleanProperty mayUpdateServiceCases;
   @NotNull
   private final SimpleBooleanProperty isLoggedIn;
   @NotNull
   private final SimpleBooleanProperty isContextSp;
   @NotNull
   private final SimpleBooleanProperty isContextIbd;
   @Inject
   private CreateNewServiceCaseAction newServiceCaseAction;
   @Inject
   private EditServiceCaseServicePartnerAction editServiceCaseServicePartnerAction;
   @Inject
   private LanguageWrapper languageWrapper;
   @NotNull
   public static final String BTN_CREATE_SERVICE_CASE = "btnCreateServiceCase";
   @NotNull
   public static final String BTN_EDIT_SERVICE_CASE = "btnEditServiceCase";

   @Inject
   public TicketingFactory(
      @NotNull BdPropertiesFactory bdPropertiesFactory, @NotNull PermissionsService permissionsService, @NotNull SystemStateService systemStateService
   ) {
      super(CollectionsKt.listOf(checkConstructorParameters(bdPropertiesFactory, permissionsService, systemStateService)));
      this.permissionsService = permissionsService;
      this.systemStateService = systemStateService;
      this.mayCreateServiceCases = new SimpleBooleanProperty(false);
      this.mayUpdateServiceCases = new SimpleBooleanProperty(false);
      this.isLoggedIn = new SimpleBooleanProperty(false);
      this.isContextSp = new SimpleBooleanProperty(false);
      this.isContextIbd = new SimpleBooleanProperty(false);
      TextProperties textProperties = bdPropertiesFactory.createTextProperties(TxtProperties.class);
      Intrinsics.checkNotNullExpressionValue(textProperties, "bdPropertiesFactory.crea\u2026xtProperties::class.java)");
      this.sharedTextProperties = (TxtProperties)textProperties;
      textProperties = bdPropertiesFactory.createTextProperties(TicketingFactory.DiagnosticOverviewSharedTexts.class);
      Intrinsics.checkNotNullExpressionValue(textProperties, "bdPropertiesFactory.crea\u2026wSharedTexts::class.java)");
      this.diagtextProperties = (TicketingFactory.DiagnosticOverviewSharedTexts)textProperties;
   }

   /**
    * Die null-Prüfungen der Konstruktor-Parameter stehen im Bytecode vor dem Aufruf
    * des Super-Konstruktors, in Java muss der super()-Aufruf aber die erste Anweisung
    * sein. Der Hilfsaufruf wird deshalb als super()-Argument ausgewertet und hält so
    * die Reihenfolge (Prüfen, Array anlegen, listOf, super) bei.
    */
   private static IService[] checkConstructorParameters(
      BdPropertiesFactory bdPropertiesFactory, PermissionsService permissionsService, SystemStateService systemStateService
   ) {
      Intrinsics.checkNotNullParameter(bdPropertiesFactory, "bdPropertiesFactory");
      Intrinsics.checkNotNullParameter(permissionsService, "permissionsService");
      Intrinsics.checkNotNullParameter(systemStateService, "systemStateService");
      return new IService[]{permissionsService, systemStateService};
   }

   @NotNull
   public final PermissionsService getPermissionsService() {
      return this.permissionsService;
   }

   @NotNull
   public final SystemStateService getSystemStateService() {
      return this.systemStateService;
   }

   @Override
   protected void doInit() {
      FlowKt.launchIn(
         FlowKt.onEach(this.permissionsService.hasPermission(Permission.SERVICE_SERVICE_CASE_CREATE), new TicketingFactory.doInit$1(this, null)),
         this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(this.permissionsService.hasPermission(Permission.SERVICE_SERVICE_CASE_UPDATE), new TicketingFactory.doInit$2(this, null)),
         this.getScope()
      );
      FlowKt.launchIn(FlowKt.onEach(this.systemStateService.isLoggedIn(), new TicketingFactory.doInit$3(this, null)), this.getScope());
      FlowKt.launchIn(FlowKt.onEach(this.systemStateService.getCurrentContext(), new TicketingFactory.doInit$4(this, null)), this.getScope());
   }

   public final void initNewServiceCaseButtonPropertyForActionBar(@NotNull BdButtonProperty newServiceCase) {
      Intrinsics.checkNotNullParameter(newServiceCase, "newServiceCase");
      this.initCreateServiceCaseButtonProperty(newServiceCase, this.isLoggedIn, this.isContextIbd);
      newServiceCase.iconProperty().set(BdIcon.DOCUMENT_ADD);
      newServiceCase.labelTextProperty().bind(this.sharedTextProperties.createNewServiceCase());
      newServiceCase.setOnAction(event -> TicketingFactory.initNewServiceCaseButtonPropertyForActionBar$lambda$0(this, event));
      newServiceCase.idProperty().set("btnCreateServiceCase");
      newServiceCase.disableProperty().bind(this.isContextIbd.not());
      newServiceCase.visibleProperty().bind(this.mayCreateServiceCases);
      newServiceCase.managedProperty().bind(this.mayCreateServiceCases);
   }

   public final void initEditServiceCaseButtonPropertyForActionBar(@NotNull BdButtonProperty editServiceCase) {
      Intrinsics.checkNotNullParameter(editServiceCase, "editServiceCase");
      this.initEditServiceCaseButtonProperty(editServiceCase, this.isLoggedIn);
      editServiceCase.iconProperty().set(BdIcon.DOCUMENT_EDIT);
      editServiceCase.labelTextProperty().bind(this.sharedTextProperties.editServiceCase());
      editServiceCase.setOnAction(event -> TicketingFactory.initEditServiceCaseButtonPropertyForActionBar$lambda$1(this, event));
      editServiceCase.idProperty().set("btnEditServiceCase");
      editServiceCase.visibleProperty().bind(this.mayUpdateServiceCases.and(this.isContextSp));
      editServiceCase.managedProperty().bind(this.mayUpdateServiceCases.and(this.isContextSp));
   }

   private final void initCreateServiceCaseButtonProperty(
      BdButtonProperty bdButtonProperty, ObservableBooleanValue isLoggedIn, ObservableBooleanValue isContextIbd
   ) {
      Callable textSupplier = () -> TicketingFactory.initCreateServiceCaseButtonProperty$lambda$2(isContextIbd, this, isLoggedIn);
      Observable[] observables = new Observable[]{isLoggedIn, isContextIbd, null};
      LanguageWrapper languageWrapperValue = this.languageWrapper;
      if (this.languageWrapper == null) {
         Intrinsics.throwUninitializedPropertyAccessException("languageWrapper");
         languageWrapperValue = null;
      }

      observables[2] = languageWrapperValue.selectedLanguageProperty();
      StringBinding deactivationTextProperty = Bindings.createStringBinding(textSupplier, observables);
      Intrinsics.checkNotNullExpressionValue(deactivationTextProperty, "deactivationTextProperty");
      this.initCommonServiceCaseButtonProperty(bdButtonProperty, deactivationTextProperty);
   }

   private final void initEditServiceCaseButtonProperty(BdButtonProperty bdButtonProperty, ObservableBooleanValue isLoggedIn) {
      Callable textSupplier = () -> TicketingFactory.initEditServiceCaseButtonProperty$lambda$3(isLoggedIn, this);
      Observable[] observables = new Observable[]{isLoggedIn, null};
      LanguageWrapper languageWrapperValue = this.languageWrapper;
      if (this.languageWrapper == null) {
         Intrinsics.throwUninitializedPropertyAccessException("languageWrapper");
         languageWrapperValue = null;
      }

      observables[1] = languageWrapperValue.selectedLanguageProperty();
      StringBinding deactivationTextProperty = Bindings.createStringBinding(textSupplier, observables);
      Intrinsics.checkNotNullExpressionValue(deactivationTextProperty, "deactivationTextProperty");
      this.initCommonServiceCaseButtonProperty(bdButtonProperty, deactivationTextProperty);
   }

   private final void initCommonServiceCaseButtonProperty(BdButtonProperty bdButtonProperty, StringBinding deactivationTextProperty) {
      bdButtonProperty.backgroundTypeProperty().set(BdBackgroundType.SECONDARY);
      bdButtonProperty.typeProperty().set(ButtonType.TERTIARY);
      bdButtonProperty.managedProperty().bind(bdButtonProperty.visibleProperty());
      bdButtonProperty.deactivationTextProperty().bind(deactivationTextProperty);
   }

   private static final void initNewServiceCaseButtonPropertyForActionBar$lambda$0(TicketingFactory this$0, ActionEvent event) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      CreateNewServiceCaseAction createServiceCaseAction = this$0.newServiceCaseAction;
      if (this$0.newServiceCaseAction == null) {
         Intrinsics.throwUninitializedPropertyAccessException("newServiceCaseAction");
         createServiceCaseAction = null;
      }

      createServiceCaseAction.action();
   }

   private static final void initEditServiceCaseButtonPropertyForActionBar$lambda$1(TicketingFactory this$0, ActionEvent event) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      EditServiceCaseServicePartnerAction editServiceCaseAction = this$0.editServiceCaseServicePartnerAction;
      if (this$0.editServiceCaseServicePartnerAction == null) {
         Intrinsics.throwUninitializedPropertyAccessException("editServiceCaseServicePartnerAction");
         editServiceCaseAction = null;
      }

      editServiceCaseAction.action();
   }

   private static final String initCreateServiceCaseButtonProperty$lambda$2(
      ObservableBooleanValue $isContextIbd, TicketingFactory this$0, ObservableBooleanValue $isLoggedIn
   ) {
      Intrinsics.checkNotNullParameter($isContextIbd, "$isContextIbd");
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($isLoggedIn, "$isLoggedIn");
      return Boolean.FALSE.equals($isContextIbd.get())
         ? this$0.sharedTextProperties.notAvailable().get()
         : (Boolean.FALSE.equals($isLoggedIn.get()) ? this$0.diagtextProperties.txtNotLoggedIn().get() : (String)null);
   }

   private static final String initEditServiceCaseButtonProperty$lambda$3(ObservableBooleanValue $isLoggedIn, TicketingFactory this$0) {
      Intrinsics.checkNotNullParameter($isLoggedIn, "$isLoggedIn");
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      return Boolean.FALSE.equals($isLoggedIn.get()) ? this$0.diagtextProperties.txtNotLoggedIn().get() : (String)null;
   }

   public static final CoroutineDispatcher access$getJavaFx(TicketingFactory $this) {
      return $this.getJavaFx();
   }

   public static final SimpleBooleanProperty access$getMayCreateServiceCases$p(TicketingFactory $this) {
      return $this.mayCreateServiceCases;
   }

   public static final SimpleBooleanProperty access$getMayUpdateServiceCases$p(TicketingFactory $this) {
      return $this.mayUpdateServiceCases;
   }

   public static final SimpleBooleanProperty access$isLoggedIn$p(TicketingFactory $this) {
      return $this.isLoggedIn;
   }

   public static final SimpleBooleanProperty access$isContextSp$p(TicketingFactory $this) {
      return $this.isContextSp;
   }

   public static final SimpleBooleanProperty access$isContextIbd$p(TicketingFactory $this) {
      return $this.isContextIbd;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/factory/TicketingFactory$Companion;",
            "",
            "()V",
            "BTN_CREATE_SERVICE_CASE",
            "",
            "BTN_EDIT_SERVICE_CASE",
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

   @Bundle(tag = "diagnostic", prefix = "DiagnosticOverviewViewModel")
   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/factory/TicketingFactory$DiagnosticOverviewSharedTexts;",
            "Lcom/bosch/ebike/diagnostic/base/ui/i18n/TextProperties;",
            "txtNotLoggedIn",
            "Ljavafx/beans/binding/StringBinding;",
            "bdp-ui"
      }
   )
   public interface DiagnosticOverviewSharedTexts extends TextProperties {
      @NotNull
      StringBinding txtNotLoggedIn();
   }

   @DebugMetadata(
      f = "TicketingFactory.kt",
      l = 87,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.factory.TicketingFactory$doInit$1"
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
      final TicketingFactory this$0;

      doInit$1(TicketingFactory $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspendedResult = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean it = this.Z$0;
               CoroutineContext javaFxContext = TicketingFactory.access$getJavaFx(this.this$0);
               Function2 block = new TicketingFactory.doInit$1.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, continuation) == suspendedResult) {
                  // MAC-PORT FIX (Rückübersetzungsfehler): Original-Bytecode gibt COROUTINE_SUSPENDED
                  // ohne Cast zurück (aload_3; areturn). Der eingefügte Cast auf Continuation<Unit>
                  // wirft zur Laufzeit ClassCastException (CoroutineSingletons kann nicht zu
                  // Continuation gecastet werden) und beendet den Sammler sofort.
                  return suspendedResult;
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
         TicketingFactory.doInit$1 continuation = new TicketingFactory.doInit$1(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((TicketingFactory.doInit$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "TicketingFactory.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.factory.TicketingFactory$doInit$1$1"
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
         final TicketingFactory this$0;
         final boolean $it;

         $1(TicketingFactory $receiver, boolean $it, Continuation $completion) {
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
                  TicketingFactory.access$getMayCreateServiceCases$p(this.this$0).setValue(Boxing.boxBoolean(this.$it));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)(new TicketingFactory.doInit$1.$1(this.this$0, this.$it, $completion));
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((TicketingFactory.doInit$1.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "TicketingFactory.kt",
      l = 90,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.factory.TicketingFactory$doInit$2"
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
      final TicketingFactory this$0;

      doInit$2(TicketingFactory $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspendedResult = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean it = this.Z$0;
               CoroutineContext javaFxContext = TicketingFactory.access$getJavaFx(this.this$0);
               Function2 block = new TicketingFactory.doInit$2.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, continuation) == suspendedResult) {
                  // MAC-PORT FIX (Rückübersetzungsfehler): Original-Bytecode gibt COROUTINE_SUSPENDED
                  // ohne Cast zurück (aload_3; areturn). Der eingefügte Cast auf Continuation<Unit>
                  // wirft zur Laufzeit ClassCastException (CoroutineSingletons kann nicht zu
                  // Continuation gecastet werden) und beendet den Sammler sofort.
                  return suspendedResult;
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
         TicketingFactory.doInit$2 continuation = new TicketingFactory.doInit$2(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((TicketingFactory.doInit$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "TicketingFactory.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.factory.TicketingFactory$doInit$2$1"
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
         final TicketingFactory this$0;
         final boolean $it;

         $1(TicketingFactory $receiver, boolean $it, Continuation $completion) {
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
                  TicketingFactory.access$getMayUpdateServiceCases$p(this.this$0).setValue(Boxing.boxBoolean(this.$it));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)(new TicketingFactory.doInit$2.$1(this.this$0, this.$it, $completion));
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((TicketingFactory.doInit$2.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "TicketingFactory.kt",
      l = 92,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.factory.TicketingFactory$doInit$3"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$3 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      boolean Z$0;
      final TicketingFactory this$0;

      doInit$3(TicketingFactory $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspendedResult = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean it = this.Z$0;
               CoroutineContext javaFxContext = TicketingFactory.access$getJavaFx(this.this$0);
               Function2 block = new TicketingFactory.doInit$3.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, continuation) == suspendedResult) {
                  // MAC-PORT FIX (Rückübersetzungsfehler): Original-Bytecode gibt COROUTINE_SUSPENDED
                  // ohne Cast zurück (aload_3; areturn). Der eingefügte Cast auf Continuation<Unit>
                  // wirft zur Laufzeit ClassCastException (CoroutineSingletons kann nicht zu
                  // Continuation gecastet werden) und beendet den Sammler sofort.
                  return suspendedResult;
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
         TicketingFactory.doInit$3 continuation = new TicketingFactory.doInit$3(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((TicketingFactory.doInit$3)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "TicketingFactory.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.factory.TicketingFactory$doInit$3$1"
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
         final TicketingFactory this$0;
         final boolean $it;

         $1(TicketingFactory $receiver, boolean $it, Continuation $completion) {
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
                  TicketingFactory.access$isLoggedIn$p(this.this$0).setValue(Boxing.boxBoolean(this.$it));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)(new TicketingFactory.doInit$3.$1(this.this$0, this.$it, $completion));
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((TicketingFactory.doInit$3.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "TicketingFactory.kt",
      l = 94,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.factory.TicketingFactory$doInit$4"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;"}
   )
   static final class doInit$4 extends SuspendLambda implements Function2<Context, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final TicketingFactory this$0;

      doInit$4(TicketingFactory $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspendedResult = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Context it = (Context)this.L$0;
               CoroutineContext javaFxContext = TicketingFactory.access$getJavaFx(this.this$0);
               Function2 block = new TicketingFactory.doInit$4.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(javaFxContext, block, continuation) == suspendedResult) {
                  // MAC-PORT FIX (Rückübersetzungsfehler): Original-Bytecode gibt COROUTINE_SUSPENDED
                  // ohne Cast zurück (aload_3; areturn). Der eingefügte Cast auf Continuation<Unit>
                  // wirft zur Laufzeit ClassCastException (CoroutineSingletons kann nicht zu
                  // Continuation gecastet werden) und beendet den Sammler sofort.
                  return suspendedResult;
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
         TicketingFactory.doInit$4 continuation = new TicketingFactory.doInit$4(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull Context p1, @Nullable Continuation<? super Unit> p2) {
         return ((TicketingFactory.doInit$4)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "TicketingFactory.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.factory.TicketingFactory$doInit$4$1"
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
         final TicketingFactory this$0;
         final Context $it;

         $1(TicketingFactory $receiver, Context $it, Continuation $completion) {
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
                  TicketingFactory.access$isContextSp$p(this.this$0).setValue(Boxing.boxBoolean(this.$it == Context.SP));
                  TicketingFactory.access$isContextIbd$p(this.this$0).setValue(Boxing.boxBoolean(this.$it == Context.IBD));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)(new TicketingFactory.doInit$4.$1(this.this$0, this.$it, $completion));
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((TicketingFactory.doInit$4.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }
}
