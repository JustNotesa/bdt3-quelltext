package com.bosch.ebike.diagnostic.bdp.ui.view.help;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.bdp.ui.browser.BrowserStarter;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel;
import com.bosch.ebike.diagnostic.bdp.ui.util.ExternalSystemUrlResolver;
import com.bosch.ebike.diagnostic.common.common.language.BdLanguage;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService;
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context;
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService;
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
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
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 %2\u00020\u0001:\u0001%B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u0006\u0010\u0017\u001a\u00020\u0018J\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020!J\u000e\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\u001eJ\b\u0010$\u001a\u00020\u001cH\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0011\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0013\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\u0015\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006&",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/help/HelpModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/BdModuleModel;",
         "permissionsService",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/api/PermissionsService;",
         "systemStateService",
         "Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "browserStarter",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/browser/BrowserStarter;",
         "externalSystemUrlResolver",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/util/ExternalSystemUrlResolver;",
         "(Lcom/bosch/ebike/diagnostic/feature/permissions/api/PermissionsService;Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;Lcom/bosch/ebike/diagnostic/bdp/ui/browser/BrowserStarter;Lcom/bosch/ebike/diagnostic/bdp/ui/util/ExternalSystemUrlResolver;)V",
         "isInWorkerModeProperty",
         "Ljavafx/beans/property/BooleanProperty;",
         "()Ljavafx/beans/property/BooleanProperty;",
         "isLoggedInProperty",
         "maySeeIssuesPdfsProperty",
         "getMaySeeIssuesPdfsProperty",
         "mayUseSearchProperty",
         "getMayUseSearchProperty",
         "mayUseServiceScreenShareProperty",
         "getMayUseServiceScreenShareProperty",
         "getCurrentContextNow",
         "Lcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;",
         "getLanguageSetting",
         "Lcom/bosch/ebike/diagnostic/common/common/language/BdLanguage;",
         "search",
         "",
         "searchText",
         "",
         "showLegalNotes",
         "path",
         "Ljava/nio/file/Path;",
         "showPrivacyNotes",
         "privacyNotesURL",
         "startSubscriptions",
         "Companion",
         "bdp-ui"
   }
)
// ABWEICHUNG von der Original-Hierarchie (Java kann den Original-Bytecode nicht ausdrücken):
// Im Original-Bytecode existieren zwei Methoden mit demselben Namen und unterschiedlichem
// Deskriptor – die geerbte `BdModuleModel.isLoggedInProperty()LReadOnlyObjectProperty;` und die
// eigene (aus dem Kotlin-Original `val isLoggedInProperty: BooleanProperty`)
// `HelpModel.isLoggedInProperty()LBooleanProperty;`. Die JVM erlaubt das (der Rückgabetyp gehört
// zum Deskriptor), Java nicht: Java erlaubt keine zwei Methoden, die sich nur im Rückgabetyp
// unterscheiden, und eine Überschreibung verlangt einen subtype Rückgabetyp. In JavaFX 17 ist
// `BooleanProperty` außerdem KEIN `ReadOnlyObjectProperty<Boolean>` (seit JavaFX 9 erweitert
// `Property<T>` nur noch `ReadOnlyProperty<T>`), die Vererbung von `BdModuleModel` also auch keine
// kovariante Überschreibung. Deshalb erbt HelpModel hier von `BdModel` (der Elternklasse von
// `BdModuleModel`) statt von `BdModuleModel` selbst; die eigene API bleibt unverändert
// (`isLoggedInProperty()` liefert wie im Original-Bytecode ein `BooleanProperty`).
// Verlust: die von `BdModuleModel` geerbten Member `isLoggedIn()`, `currentRoleProperty()`,
// `getCurrentRole()` sowie dessen Abonnements auf die Datenpunkte `CurrentRole`/`IsLoggedIn`
// (HelpModel nutzt diese nicht – der Login-Zustand kommt laut Kotlin-Original aus
// `systemStateService.isLoggedIn` in die eigene Property).
public final class HelpModel extends BdModel {
   @NotNull
   public static final HelpModel.Companion Companion = new HelpModel.Companion(null);
   @NotNull
   private final PermissionsService permissionsService;
   @NotNull
   private final SystemStateService systemStateService;
   @NotNull
   private final Settings settings;
   @NotNull
   private final BrowserStarter browserStarter;
   @NotNull
   private final ExternalSystemUrlResolver externalSystemUrlResolver;
   @NotNull
   private final BooleanProperty maySeeIssuesPdfsProperty;
   @NotNull
   private final BooleanProperty mayUseSearchProperty;
   @NotNull
   private final BooleanProperty mayUseServiceScreenShareProperty;
   @NotNull
   private final BooleanProperty isLoggedInProperty;
   @NotNull
   private final BooleanProperty isInWorkerModeProperty;
   private static final Logger LOGGER = LoggerFactory.getLogger(HelpModel.class);

   @Inject
   public HelpModel(
      @NotNull PermissionsService permissionsService,
      @NotNull SystemStateService systemStateService,
      @NotNull Settings settings,
      @NotNull BrowserStarter browserStarter,
      @NotNull ExternalSystemUrlResolver externalSystemUrlResolver
   ) {
      super();
      Intrinsics.checkNotNullParameter(permissionsService, "permissionsService");
      Intrinsics.checkNotNullParameter(systemStateService, "systemStateService");
      Intrinsics.checkNotNullParameter(settings, "settings");
      Intrinsics.checkNotNullParameter(browserStarter, "browserStarter");
      Intrinsics.checkNotNullParameter(externalSystemUrlResolver, "externalSystemUrlResolver");
      this.permissionsService = permissionsService;
      this.systemStateService = systemStateService;
      this.settings = settings;
      this.browserStarter = browserStarter;
      this.externalSystemUrlResolver = externalSystemUrlResolver;
      this.maySeeIssuesPdfsProperty = new SimpleBooleanProperty(false);
      this.mayUseSearchProperty = new SimpleBooleanProperty(false);
      this.mayUseServiceScreenShareProperty = new SimpleBooleanProperty(false);
      this.isLoggedInProperty = new SimpleBooleanProperty(false);
      this.isInWorkerModeProperty = new SimpleBooleanProperty(false);
   }

   @NotNull
   public final BooleanProperty getMaySeeIssuesPdfsProperty() {
      return this.maySeeIssuesPdfsProperty;
   }

   @NotNull
   public final BooleanProperty getMayUseSearchProperty() {
      return this.mayUseSearchProperty;
   }

   @NotNull
   public final BooleanProperty getMayUseServiceScreenShareProperty() {
      return this.mayUseServiceScreenShareProperty;
   }

   /**
    * Eigenes Property aus dem Kotlin-Original ({@code val isLoggedInProperty: BooleanProperty}).
    * Name, Parameter, Sichtbarkeit und Deskriptor
    * ({@code ()Ljavafx/beans/property/BooleanProperty;}) entsprechen dem Original-Bytecode.
    * Zum Namenskonflikt mit der geerbten {@code BdModuleModel.isLoggedInProperty()} siehe die
    * Bemerkung an der Klassendeklaration.
    */
   @NotNull
   public final BooleanProperty isLoggedInProperty() {
      return this.isLoggedInProperty;
   }

   @NotNull
   public final BooleanProperty isInWorkerModeProperty() {
      return this.isInWorkerModeProperty;
   }

   @Override
   public void startSubscriptions() {
      super.startSubscriptions();
      FlowKt.launchIn(
         FlowKt.onEach(this.permissionsService.hasPermission(Permission.SERVICE_ERRORS), new HelpModel.startSubscriptions$1(this, null)), this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(this.permissionsService.hasPermission(Permission.GENERAL_SEARCH), new HelpModel.startSubscriptions$2(this, null)), this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(this.permissionsService.hasPermission(Permission.SERVICE_SCREEN_SHARE), new HelpModel.startSubscriptions$3(this, null)), this.getScope()
      );
      FlowKt.launchIn(FlowKt.onEach(this.systemStateService.isLoggedIn(), new HelpModel.startSubscriptions$4(this, null)), this.getScope());
      FlowKt.launchIn(FlowKt.onEach(this.systemStateService.isInOemWorkerMode(), new HelpModel.startSubscriptions$5(this, null)), this.getScope());
   }

   @Nullable
   public final BdLanguage getLanguageSetting() {
      return this.settings.get(Setting.Language);
   }

   @NotNull
   public final Context getCurrentContextNow() {
      return this.systemStateService.getCurrentContextNow();
   }

   public final void showLegalNotes(@NotNull Path path) {
      Intrinsics.checkNotNullParameter(path, "path");

      try {
         Path legalNotesPath = Path.of(path + "/licenses.html");
         InputStream legalNotesResourceInputStream = this.getClass().getResourceAsStream("/licenses/licenses.html");
         if (legalNotesResourceInputStream != null) {
            CopyOption[] copyOptions = new CopyOption[]{StandardCopyOption.REPLACE_EXISTING};
            Files.copy(legalNotesResourceInputStream, legalNotesPath, copyOptions);
            this.browserStarter.browseTo(legalNotesPath.toUri());
            LOGGER.info("Show HTML page '{}'", legalNotesPath);
         } else {
            LOGGER.error("Could not open HTML page, resource stream was null");
         }
      } catch (IOException ex) {
         LOGGER.warn("Showing 'licenses.html' failed!", ex);
      }
   }

   public final void showPrivacyNotes(@NotNull String privacyNotesURL) {
      Intrinsics.checkNotNullParameter(privacyNotesURL, "privacyNotesURL");

      try {
         this.browserStarter.browseTo(URI.create(privacyNotesURL));
         LOGGER.info("Show HTML page '{}'", privacyNotesURL);
      } catch (IOException e) {
         LOGGER.error("Showing privacy notes failed!", e);
      }
   }

   public final void search(@NotNull String searchText) {
      Intrinsics.checkNotNullParameter(searchText, "searchText");

      try {
         URL url = new URL(
            this.externalSystemUrlResolver.getUrl(ExternalSystemUrl.DEALER_PORTAL_SEARCH).toString() + URLEncoder.encode(searchText, StandardCharsets.UTF_8)
         );
         this.browserStarter.browseTo(url.toURI());
      } catch (URISyntaxException e) {
         LOGGER.error("Error opening search portal: URI Syntax malformed", e);
      } catch (MalformedURLException e) {
         LOGGER.error("URL malformed", e);
      } catch (IOException e) {
         LOGGER.error("Could not open browser", e);
      }
   }

   public static final CoroutineDispatcher access$getJavaFx(HelpModel $this) {
      return $this.getJavaFx();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {"Lcom/bosch/ebike/diagnostic/bdp/ui/view/help/HelpModel$Companion;", "", "()V", "LOGGER", "Lorg/slf4j/Logger;", "kotlin.jvm.PlatformType", "bdp-ui"}
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @DebugMetadata(
      f = "HelpModel.kt",
      l = 64,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.help.HelpModel$startSubscriptions$1"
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
      final HelpModel this$0;

      startSubscriptions$1(HelpModel $receiver, Continuation $completion) {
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
               CoroutineContext context = HelpModel.access$getJavaFx(this.this$0);
               Function2 block = new HelpModel.startSubscriptions$1.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(context, block, continuation) == suspended) {
                  return (Continuation<Unit>)(Object)suspended;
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
         HelpModel.startSubscriptions$1 continuation = new HelpModel.startSubscriptions$1(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((HelpModel.startSubscriptions$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "HelpModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.help.HelpModel$startSubscriptions$1$1"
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
         final HelpModel this$0;
         final boolean $it;

         $1(HelpModel $receiver, boolean $it, Continuation $completion) {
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
                  this.this$0.getMaySeeIssuesPdfsProperty().setValue(Boxing.boxBoolean(this.$it));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)(new HelpModel.startSubscriptions$1.$1(this.this$0, this.$it, $completion));
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((HelpModel.startSubscriptions$1.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "HelpModel.kt",
      l = 68,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.help.HelpModel$startSubscriptions$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class startSubscriptions$2 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      boolean Z$0;
      final HelpModel this$0;

      startSubscriptions$2(HelpModel $receiver, Continuation $completion) {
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
               CoroutineContext context = HelpModel.access$getJavaFx(this.this$0);
               Function2 block = new HelpModel.startSubscriptions$2.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(context, block, continuation) == suspended) {
                  return (Continuation<Unit>)(Object)suspended;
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
         HelpModel.startSubscriptions$2 continuation = new HelpModel.startSubscriptions$2(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((HelpModel.startSubscriptions$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "HelpModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.help.HelpModel$startSubscriptions$2$1"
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
         final HelpModel this$0;
         final boolean $it;

         $1(HelpModel $receiver, boolean $it, Continuation $completion) {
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
                  this.this$0.getMayUseSearchProperty().setValue(Boxing.boxBoolean(this.$it));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)(new HelpModel.startSubscriptions$2.$1(this.this$0, this.$it, $completion));
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((HelpModel.startSubscriptions$2.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "HelpModel.kt",
      l = 72,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.help.HelpModel$startSubscriptions$3"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class startSubscriptions$3 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      boolean Z$0;
      final HelpModel this$0;

      startSubscriptions$3(HelpModel $receiver, Continuation $completion) {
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
               CoroutineContext context = HelpModel.access$getJavaFx(this.this$0);
               Function2 block = new HelpModel.startSubscriptions$3.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(context, block, continuation) == suspended) {
                  return (Continuation<Unit>)(Object)suspended;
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
         HelpModel.startSubscriptions$3 continuation = new HelpModel.startSubscriptions$3(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((HelpModel.startSubscriptions$3)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "HelpModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.help.HelpModel$startSubscriptions$3$1"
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
         final HelpModel this$0;
         final boolean $it;

         $1(HelpModel $receiver, boolean $it, Continuation $completion) {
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
                  this.this$0.getMayUseServiceScreenShareProperty().setValue(Boxing.boxBoolean(this.$it));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)(new HelpModel.startSubscriptions$3.$1(this.this$0, this.$it, $completion));
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((HelpModel.startSubscriptions$3.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "HelpModel.kt",
      l = 75,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.help.HelpModel$startSubscriptions$4"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class startSubscriptions$4 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      boolean Z$0;
      final HelpModel this$0;

      startSubscriptions$4(HelpModel $receiver, Continuation $completion) {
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
               CoroutineContext context = HelpModel.access$getJavaFx(this.this$0);
               Function2 block = new HelpModel.startSubscriptions$4.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(context, block, continuation) == suspended) {
                  return (Continuation<Unit>)(Object)suspended;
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
         HelpModel.startSubscriptions$4 continuation = new HelpModel.startSubscriptions$4(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((HelpModel.startSubscriptions$4)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "HelpModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.help.HelpModel$startSubscriptions$4$1"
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
         final HelpModel this$0;
         final boolean $it;

         $1(HelpModel $receiver, boolean $it, Continuation $completion) {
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
                  this.this$0.isLoggedInProperty().setValue(Boxing.boxBoolean(this.$it));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)(new HelpModel.startSubscriptions$4.$1(this.this$0, this.$it, $completion));
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((HelpModel.startSubscriptions$4.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "HelpModel.kt",
      l = 77,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.help.HelpModel$startSubscriptions$5"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class startSubscriptions$5 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      boolean Z$0;
      final HelpModel this$0;

      startSubscriptions$5(HelpModel $receiver, Continuation $completion) {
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
               CoroutineContext context = HelpModel.access$getJavaFx(this.this$0);
               Function2 block = new HelpModel.startSubscriptions$5.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(context, block, continuation) == suspended) {
                  return (Continuation<Unit>)(Object)suspended;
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
         HelpModel.startSubscriptions$5 continuation = new HelpModel.startSubscriptions$5(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((HelpModel.startSubscriptions$5)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "HelpModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.help.HelpModel$startSubscriptions$5$1"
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
         final HelpModel this$0;
         final boolean $it;

         $1(HelpModel $receiver, boolean $it, Continuation $completion) {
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
                  this.this$0.isInWorkerModeProperty().setValue(Boxing.boxBoolean(this.$it));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)(new HelpModel.startSubscriptions$5.$1(this.this$0, this.$it, $completion));
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((HelpModel.startSubscriptions$5.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }
}
