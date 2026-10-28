package com.bosch.ebike.diagnostic.domain.securitymodule.impl;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.domain.crypto.SecurityModuleDriver;
import com.bosch.ebike.diagnostic.domain.crypto.SecurityModuleDriverProvider;
import com.bosch.ebike.diagnostic.domain.crypto.SecurityModuleModule;
import com.bosch.ebike.diagnostic.domain.securitymodule.api.SecurityModuleRegistry;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0003J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0007H\u0016J\u0014\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\n0\t8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/securitymodule/impl/SecurityModuleRegistryImpl;",
         "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/SecurityModuleRegistry;",
         "Lcom/bosch/ebike/diagnostic/domain/crypto/SecurityModuleDriverProvider;",
         "()V",
         "_implementations",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "",
         "Lcom/bosch/ebike/diagnostic/domain/crypto/SecurityModuleModule;",
         "implementations",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "",
         "getImplementations$eds_domain_securitymodule",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "implementationsOrdered",
         "Ljava/util/TreeSet;",
         "addSecurityModuleModule",
         "",
         "module",
         "get",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Lcom/bosch/ebike/diagnostic/domain/crypto/SecurityModuleDriver;",
         "eds-domain-securitymodule"
   }
)
public final class SecurityModuleRegistryImpl implements SecurityModuleRegistry, SecurityModuleDriverProvider {
   @NotNull
   private final TreeSet<SecurityModuleModule> implementationsOrdered = new TreeSet<>(
      Comparator.comparing(SecurityModuleRegistryImpl::implementationsOrdered$lambda$0)
   );
   @NotNull
   private final MutableStateFlow<List<SecurityModuleModule>> _implementations = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());

   @NotNull
   public final StateFlow<Collection<SecurityModuleModule>> getImplementations$eds_domain_securitymodule() {
      // Kotlin: StateFlow<out T> ist covariant, MutableStateFlow<List<..>> erfüllt StateFlow<Collection<..>>
      return (StateFlow<Collection<SecurityModuleModule>>)(Object)this._implementations;
   }

   @Override
   public synchronized void addSecurityModuleModule(@NotNull SecurityModuleModule module) {
      Intrinsics.checkNotNullParameter(module, "module");
      this.implementationsOrdered.add(module);
      this._implementations.setValue(CollectionsKt.toList(this.implementationsOrdered));
   }

   @NotNull
   @Override
   public Either<ErrorResult, SecurityModuleDriver> get() {
      Iterable $this$fold$iv = this.implementationsOrdered;
      Either initial$iv = Either.left(new ErrorMessage("No security modules known"));
      int $i$f$fold = 0;
      Object accumulator$iv = initial$iv;

      for (Object element$iv : $this$fold$iv) {
         SecurityModuleModule nextProvider = (SecurityModuleModule)element$iv;
         Either result = (Either)accumulator$iv;
         int $i$a$$fold$SecurityModuleRegistryImpl$get$1 = 0;
         accumulator$iv = result.orElseTry(() -> SecurityModuleRegistryImpl.get$lambda$2$lambda$1(nextProvider));
      }

      Intrinsics.checkNotNullExpressionValue(accumulator$iv, "implementationsOrdered.f\u2026extProvider.get() }\n    }");
      return (Either<ErrorResult, SecurityModuleDriver>)accumulator$iv;
   }

   private static final Integer implementationsOrdered$lambda$0(SecurityModuleModule it) {
      return it.getPriority();
   }

   private static final Either get$lambda$2$lambda$1(SecurityModuleModule $nextProvider) {
      Intrinsics.checkNotNullParameter($nextProvider, "$nextProvider");
      return $nextProvider.get();
   }
}
