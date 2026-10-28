package com.bosch.ebike.diagnostic.bdp.ui.common.service;

import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.google.inject.Inject;
import com.google.inject.name.Named;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005R \u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078\u0004@BX\u0085.\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u000b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/service/AbstractUiService;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "dependencies",
         "",
         "Lcom/bosch/ebike/diagnostic/common/service/IService;",
         "(Ljava/util/List;)V",
         "<set-?>",
         "Lkotlinx/coroutines/CoroutineDispatcher;",
         "javaFx",
         "getJavaFx",
         "()Lkotlinx/coroutines/CoroutineDispatcher;",
         "eds-bdp-ui"
   }
)
public abstract class AbstractUiService extends AbstractService {
   @Inject
   @Named("Dispatcher_JavaFX")
   private CoroutineDispatcher javaFx;

   public AbstractUiService(@NotNull List<? extends IService> dependencies) {
      super(dependencies);
      Intrinsics.checkNotNullParameter(dependencies, "dependencies");
   }

   public AbstractUiService(List var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = CollectionsKt.emptyList();
      }

      this(var1);
   }

   @NotNull
   protected final CoroutineDispatcher getJavaFx() {
      if (this.javaFx != null) {
         return this.javaFx;
      }

      Intrinsics.throwUninitializedPropertyAccessException("javaFx");
      return null;
   }

   public AbstractUiService() {
      this(null, 1, null);
   }
}
