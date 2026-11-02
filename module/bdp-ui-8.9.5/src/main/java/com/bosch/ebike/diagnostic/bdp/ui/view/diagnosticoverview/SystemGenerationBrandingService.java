package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview;

import com.bosch.ebike.diagnostic.base.ui.i18n.BdProperties;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.ImageProperties;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.service.AbstractUiService;
import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration;
import com.bosch.ebike.diagnostic.service.GenerationService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.ReadOnlyStringProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.image.Image;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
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
   d1 = "\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u001a\u001bB\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\u0018\u001a\u00020\u0019H\u0014R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u000f8F\u00a2\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00158F\u00a2\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017\u00a8\u0006\u001c",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/diagnosticoverview/SystemGenerationBrandingService;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/service/AbstractUiService;",
         "bikeGenerationService",
         "Lcom/bosch/ebike/diagnostic/service/GenerationService;",
         "propertiesFactory",
         "Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;",
         "(Lcom/bosch/ebike/diagnostic/service/GenerationService;Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;)V",
         "_systemHeading",
         "Ljavafx/beans/property/SimpleStringProperty;",
         "_systemImage",
         "Ljavafx/beans/property/SimpleObjectProperty;",
         "Ljavafx/scene/image/Image;",
         "productImages",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/diagnosticoverview/SystemGenerationBrandingService$SystemImages;",
         "systemHeadingProperty",
         "Ljavafx/beans/property/ReadOnlyStringProperty;",
         "getSystemHeadingProperty",
         "()Ljavafx/beans/property/ReadOnlyStringProperty;",
         "systemHeadingTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/diagnosticoverview/SystemGenerationBrandingService$SystemHeadingTexts;",
         "systemImageProperty",
         "Ljavafx/beans/property/ReadOnlyObjectProperty;",
         "getSystemImageProperty",
         "()Ljavafx/beans/property/ReadOnlyObjectProperty;",
         "doInit",
         "",
         "SystemHeadingTexts",
         "SystemImages",
         "bdp-ui"
   }
)
public final class SystemGenerationBrandingService extends AbstractUiService {
   @NotNull
   private final GenerationService bikeGenerationService;
   @NotNull
   private final BdPropertiesFactory propertiesFactory;
   private SystemGenerationBrandingService.SystemHeadingTexts systemHeadingTexts;
   private SystemGenerationBrandingService.SystemImages productImages;
   @NotNull
   private final SimpleStringProperty _systemHeading;
   @NotNull
   private final SimpleObjectProperty<Image> _systemImage;

   @Inject
   public SystemGenerationBrandingService(@NotNull GenerationService bikeGenerationService, @NotNull BdPropertiesFactory propertiesFactory) {
      super(CollectionsKt.listOf(bikeGenerationService));
      Intrinsics.checkNotNullParameter(bikeGenerationService, "bikeGenerationService");
      Intrinsics.checkNotNullParameter(propertiesFactory, "propertiesFactory");
      this.bikeGenerationService = bikeGenerationService;
      this.propertiesFactory = propertiesFactory;
      this._systemHeading = new SimpleStringProperty();
      this._systemImage = new SimpleObjectProperty<>();
   }

   @NotNull
   public final ReadOnlyStringProperty getSystemHeadingProperty() {
      SimpleStringProperty systemHeading = this._systemHeading;
      Intrinsics.checkNotNull(this._systemHeading, "null cannot be cast to non-null type javafx.beans.property.ReadOnlyStringProperty");
      return systemHeading;
   }

   @NotNull
   public final ReadOnlyObjectProperty<Image> getSystemImageProperty() {
      SimpleObjectProperty systemImage = this._systemImage;
      Intrinsics.checkNotNull(this._systemImage, "null cannot be cast to non-null type javafx.beans.property.ReadOnlyObjectProperty<javafx.scene.image.Image?>");
      return systemImage;
   }

   @Override
   protected void doInit() {
      BdProperties properties = this.propertiesFactory.create(SystemGenerationBrandingService.SystemHeadingTexts.class);
      Intrinsics.checkNotNullExpressionValue(properties, "propertiesFactory.create\u2026HeadingTexts::class.java)");
      this.systemHeadingTexts = (SystemGenerationBrandingService.SystemHeadingTexts)properties;
      properties = this.propertiesFactory.create(SystemGenerationBrandingService.SystemImages.class);
      Intrinsics.checkNotNullExpressionValue(properties, "propertiesFactory.create(SystemImages::class.java)");
      this.productImages = (SystemGenerationBrandingService.SystemImages)properties;
      FlowKt.launchIn(FlowKt.onEach(this.bikeGenerationService.getGeneration(), new SystemGenerationBrandingService.doInit$1(this, null)), this.getScope());
   }

   public static final CoroutineDispatcher access$getJavaFx(SystemGenerationBrandingService $this) {
      return $this.getJavaFx();
   }

   public static final SimpleObjectProperty access$get_systemImage$p(SystemGenerationBrandingService $this) {
      return $this._systemImage;
   }

   public static final SystemGenerationBrandingService.SystemImages access$getProductImages$p(SystemGenerationBrandingService $this) {
      return $this.productImages;
   }

   public static final SimpleStringProperty access$get_systemHeading$p(SystemGenerationBrandingService $this) {
      return $this._systemHeading;
   }

   public static final SystemGenerationBrandingService.SystemHeadingTexts access$getSystemHeadingTexts$p(SystemGenerationBrandingService $this) {
      return $this.systemHeadingTexts;
   }

   public static final CoroutineScope access$getScope(SystemGenerationBrandingService $this) {
      return $this.getScope();
   }

   @Bundle(tag = "diagnostic", prefix = "SystemHeading")
   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&\u00a8\u0006\u0005",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/diagnosticoverview/SystemGenerationBrandingService$SystemHeadingTexts;",
            "Lcom/bosch/ebike/diagnostic/base/ui/i18n/TextProperties;",
            "bes2System",
            "Ljavafx/beans/binding/StringBinding;",
            "smartSystem",
            "bdp-ui"
      }
   )
   public interface SystemHeadingTexts extends TextProperties {
      @NotNull
      StringBinding smartSystem();

      @NotNull
      StringBinding bes2System();
   }

   @Bundle(tag = "image", prefix = "ProductImage")
   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&\u00a8\u0006\u0005",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/diagnosticoverview/SystemGenerationBrandingService$SystemImages;",
            "Lcom/bosch/ebike/diagnostic/base/ui/i18n/ImageProperties;",
            "bes2System",
            "",
            "smartSystem",
            "bdp-ui"
      }
   )
   public interface SystemImages extends ImageProperties {
      @NotNull
      String bes2System();

      @NotNull
      String smartSystem();
   }

   @DebugMetadata(
      f = "SystemGenerationBrandingService.kt",
      l = {58, 65},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.SystemGenerationBrandingService$doInit$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "generation", "Lcom/bosch/ebike/diagnostic/common/common/data/BikeGeneration;"}
   )
   static final class doInit$1 extends SuspendLambda implements Function2<BikeGeneration, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final SystemGenerationBrandingService this$0;

      doInit$1(SystemGenerationBrandingService $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               BikeGeneration generation = (BikeGeneration)this.L$0;
               BikeGeneration generationValue = generation;
               // REKONSTRUIERT aus Bytecode: doInit$1$WhenMappings.$EnumSwitchMapping$0 (BikeGeneration) -> BES2=1, BES3=2
               if (generationValue == BikeGeneration.BES2) {
                  CoroutineContext bes2JavaFxContext = SystemGenerationBrandingService.access$getJavaFx(this.this$0);
                  Function2 bes2Block = new SystemGenerationBrandingService.doInit$1.$1(this.this$0, null);
                  Continuation bes2Completion = this;
                  this.label = 1;
                  if (BuildersKt.withContext(bes2JavaFxContext, bes2Block, bes2Completion) == coroutineSuspended) {
                     return coroutineSuspended;
                  }

                  return Unit.INSTANCE;
               } else if (generationValue == BikeGeneration.BES3) {
                  CoroutineContext bes3JavaFxContext = SystemGenerationBrandingService.access$getJavaFx(this.this$0);
                  Function2 bes3Block = new SystemGenerationBrandingService.doInit$1.$2(this.this$0, null);
                  Continuation bes3Completion = this;
                  this.label = 2;
                  if (BuildersKt.withContext(bes3JavaFxContext, bes3Block, bes3Completion) == coroutineSuspended) {
                     return coroutineSuspended;
                  }

                  return Unit.INSTANCE;
               } else {
                  KotlinBruecke.BuildersKt_launch$default(
                     SystemGenerationBrandingService.access$getScope(this.this$0),
                     SystemGenerationBrandingService.access$getJavaFx(this.this$0),
                     null,
                     new SystemGenerationBrandingService.doInit$1.$3(this.this$0, null),
                     2,
                     null
                  );
                  return Unit.INSTANCE;
               }
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            case 2:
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
         SystemGenerationBrandingService.doInit$1 continuation = new SystemGenerationBrandingService.doInit$1(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull BikeGeneration p1, @Nullable Continuation<? super Unit> p2) {
         return ((SystemGenerationBrandingService.doInit$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "SystemGenerationBrandingService.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.SystemGenerationBrandingService$doInit$1$1"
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
         final SystemGenerationBrandingService this$0;

         $1(SystemGenerationBrandingService $receiver, Continuation $completion) {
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
                  SimpleObjectProperty systemImage = SystemGenerationBrandingService.access$get_systemImage$p(this.this$0);
                  Image image;
                  SystemGenerationBrandingService.SystemImages productImages = SystemGenerationBrandingService.access$getProductImages$p(this.this$0);
                  if (productImages == null) {
                     Intrinsics.throwUninitializedPropertyAccessException("productImages");
                     productImages = null;
                  }

                  image = new Image(productImages.bes2System());
                  systemImage.set(image);
                  SimpleStringProperty systemHeading = SystemGenerationBrandingService.access$get_systemHeading$p(this.this$0);
                  SystemGenerationBrandingService.SystemHeadingTexts systemHeadingTexts = SystemGenerationBrandingService.access$getSystemHeadingTexts$p(this.this$0);
                  if (systemHeadingTexts == null) {
                     Intrinsics.throwUninitializedPropertyAccessException("systemHeadingTexts");
                     systemHeadingTexts = null;
                  }

                  systemHeading.bind(systemHeadingTexts.bes2System());
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new SystemGenerationBrandingService.doInit$1.$1(this.this$0, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((SystemGenerationBrandingService.doInit$1.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }

      @DebugMetadata(
         f = "SystemGenerationBrandingService.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.SystemGenerationBrandingService$doInit$1$2"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final SystemGenerationBrandingService this$0;

         $2(SystemGenerationBrandingService $receiver, Continuation $completion) {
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
                  SimpleObjectProperty systemImage = SystemGenerationBrandingService.access$get_systemImage$p(this.this$0);
                  Image image;
                  SystemGenerationBrandingService.SystemImages productImages = SystemGenerationBrandingService.access$getProductImages$p(this.this$0);
                  if (productImages == null) {
                     Intrinsics.throwUninitializedPropertyAccessException("productImages");
                     productImages = null;
                  }

                  image = new Image(productImages.smartSystem());
                  systemImage.set(image);
                  SimpleStringProperty systemHeading = SystemGenerationBrandingService.access$get_systemHeading$p(this.this$0);
                  SystemGenerationBrandingService.SystemHeadingTexts systemHeadingTexts = SystemGenerationBrandingService.access$getSystemHeadingTexts$p(this.this$0);
                  if (systemHeadingTexts == null) {
                     Intrinsics.throwUninitializedPropertyAccessException("systemHeadingTexts");
                     systemHeadingTexts = null;
                  }

                  systemHeading.bind(systemHeadingTexts.smartSystem());
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new SystemGenerationBrandingService.doInit$1.$2(this.this$0, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((SystemGenerationBrandingService.doInit$1.$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }

      @DebugMetadata(
         f = "SystemGenerationBrandingService.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.SystemGenerationBrandingService$doInit$1$3"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final SystemGenerationBrandingService this$0;

         $3(SystemGenerationBrandingService $receiver, Continuation $completion) {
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
                  SystemGenerationBrandingService.access$get_systemImage$p(this.this$0).set(null);
                  SystemGenerationBrandingService.access$get_systemHeading$p(this.this$0).unbind();
                  SystemGenerationBrandingService.access$get_systemHeading$p(this.this$0).set((String)null);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new SystemGenerationBrandingService.doInit$1.$3(this.this$0, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((SystemGenerationBrandingService.doInit$1.$3)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }
}
