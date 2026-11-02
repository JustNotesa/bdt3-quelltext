package com.bosch.ebike.diagnostic.bdp.ui.bct.control.problem.bct;

import com.bosch.ebike.diagnostic.bdp.ui.common.control.problem.common.AbstractProblemViewModel;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement;
import com.google.inject.Inject;
import com.google.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B#\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u00a2\u0006\u0002\u0010\tJ\u0011\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0096\u0002R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/control/problem/bct/ProblemViewModelLazyProvider;",
         "Lkotlin/Function1;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDomain$BctDomainElement;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/problem/common/AbstractProblemViewModel;",
         "bctProblemViewModelProvider",
         "Lcom/google/inject/Provider;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/control/problem/bct/BctProblemViewModel;",
         "bctActionProblemViewModelProvider",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/control/problem/bct/BctActionProblemViewModel;",
         "(Lcom/google/inject/Provider;Lcom/google/inject/Provider;)V",
         "invoke",
         "bctDomainElement",
         "eds-bdp-ui-bct"
   }
)
public final class ProblemViewModelLazyProvider implements Function1<BctDomainElement, AbstractProblemViewModel> {
   // REKONSTRUIERT aus Bytecode (Kotlin-WhenMappings, von Vineflower ausgelassen)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] enumSwitchMapping = new int[com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement.values().length];
         enumSwitchMapping[com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement.BCT.ordinal()] = 1;
         enumSwitchMapping[com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement.CAPACITY_TEST.ordinal()] = 2;
         enumSwitchMapping[com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement.WINTER_STORAGE.ordinal()] = 3;
         $EnumSwitchMapping$0 = enumSwitchMapping;
      }
   }

   @NotNull
   private final Provider<BctProblemViewModel> bctProblemViewModelProvider;
   @NotNull
   private final Provider<BctActionProblemViewModel> bctActionProblemViewModelProvider;

   @Inject
   public ProblemViewModelLazyProvider(
      @NotNull Provider<BctProblemViewModel> bctProblemViewModelProvider, @NotNull Provider<BctActionProblemViewModel> bctActionProblemViewModelProvider
   ) {
      super();
      Intrinsics.checkNotNullParameter(bctProblemViewModelProvider, "bctProblemViewModelProvider");
      Intrinsics.checkNotNullParameter(bctActionProblemViewModelProvider, "bctActionProblemViewModelProvider");
      this.bctProblemViewModelProvider = bctProblemViewModelProvider;
      this.bctActionProblemViewModelProvider = bctActionProblemViewModelProvider;
   }

   @NotNull
   public AbstractProblemViewModel invoke(@NotNull BctDomainElement bctDomainElement) {
      Intrinsics.checkNotNullParameter(bctDomainElement, "bctDomainElement");

      return switch (ProblemViewModelLazyProvider.WhenMappings.$EnumSwitchMapping$0[bctDomainElement.ordinal()]) {
         case 1 -> {
            Object bctProblemViewModel = this.bctProblemViewModelProvider.get();
            Intrinsics.checkNotNullExpressionValue(bctProblemViewModel, "bctProblemViewModelProvider.get()");
            yield (AbstractProblemViewModel)bctProblemViewModel;
         }
         case 2, 3 -> {
            Object bctActionProblemViewModel = this.bctActionProblemViewModelProvider.get();
            Intrinsics.checkNotNullExpressionValue(bctActionProblemViewModel, "bctActionProblemViewModelProvider.get()");
            yield (AbstractProblemViewModel)bctActionProblemViewModel;
         }
         default -> throw new UnsupportedOperationException("No such ProblemViewModel: " + bctDomainElement);
      };
   }
}
