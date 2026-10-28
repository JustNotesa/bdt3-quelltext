package com.bosch.ebike.diagnostic.bdp.ui.bct.view;

import com.google.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u000f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/BctDomainElementMapper;",
         "",
         "nameMapper",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/BctDomainElementToNameMapper;",
         "imageMapper",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/BctDomainElementToImageMapper;",
         "bctActionStringBindingMapper",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/BctActionToBctActionStringBindingMapper;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/BctDomainElementToNameMapper;Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/BctDomainElementToImageMapper;Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/BctActionToBctActionStringBindingMapper;)V",
         "getBctActionStringBindingMapper",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/BctActionToBctActionStringBindingMapper;",
         "getImageMapper",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/BctDomainElementToImageMapper;",
         "getNameMapper",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/BctDomainElementToNameMapper;",
         "eds-bdp-ui-bct"
   }
)
public final class BctDomainElementMapper {
   @NotNull
   private final BctDomainElementToNameMapper nameMapper;
   @NotNull
   private final BctDomainElementToImageMapper imageMapper;
   @NotNull
   private final BctActionToBctActionStringBindingMapper bctActionStringBindingMapper;

   @Inject
   public BctDomainElementMapper(
      @NotNull BctDomainElementToNameMapper nameMapper,
      @NotNull BctDomainElementToImageMapper imageMapper,
      @NotNull BctActionToBctActionStringBindingMapper bctActionStringBindingMapper
   ) {
      super();
      Intrinsics.checkNotNullParameter(nameMapper, "nameMapper");
      Intrinsics.checkNotNullParameter(imageMapper, "imageMapper");
      Intrinsics.checkNotNullParameter(bctActionStringBindingMapper, "bctActionStringBindingMapper");
      this.nameMapper = nameMapper;
      this.imageMapper = imageMapper;
      this.bctActionStringBindingMapper = bctActionStringBindingMapper;
   }

   @NotNull
   public final BctDomainElementToNameMapper getNameMapper() {
      return this.nameMapper;
   }

   @NotNull
   public final BctDomainElementToImageMapper getImageMapper() {
      return this.imageMapper;
   }

   @NotNull
   public final BctActionToBctActionStringBindingMapper getBctActionStringBindingMapper() {
      return this.bctActionStringBindingMapper;
   }
}
