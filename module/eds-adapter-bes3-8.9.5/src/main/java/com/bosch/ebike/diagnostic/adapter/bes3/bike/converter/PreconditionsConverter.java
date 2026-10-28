package com.bosch.ebike.diagnostic.adapter.bes3.bike.converter;

import com.bosch.ebike.diagnostic.service.bes3.bike.data.Precondition;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\b\u0010\t\u0082\u0002\u000b\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b\u0019\u00a8\u0006\n",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/converter/PreconditionsConverter;",
         "",
         "()V",
         "fromMessageBusToMissingPreconditions",
         "",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Precondition;",
         "preconditionsRegister",
         "Lkotlin/UShort;",
         "fromMessageBusToMissingPreconditions-xj2QHRw",
         "(S)Ljava/util/Set;",
         "eds-adapter-bes3"
   }
)
public final class PreconditionsConverter {
   @NotNull
   public static final PreconditionsConverter INSTANCE = new PreconditionsConverter();

   private PreconditionsConverter() {
   }

   @NotNull
   public final Set<Precondition> fromMessageBusToMissingPreconditions$xj2QHRw(short preconditionsRegister) {
      if (preconditionsRegister == KotlinBruecke.UShort_constructor$impl((short)65535)) {
         return SetsKt.emptySet();
      }

      Object[] $this$filter$iv = Precondition.values();
      int $i$f$filter = 0;
      Object[] $this$filterTo$iv$iv = $this$filter$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterTo = 0;
      int var7 = 0;

      for (int var8 = $this$filterTo$iv$iv.length; var7 < var8; var7++) {
         Object element$iv$iv = $this$filterTo$iv$iv[var7];
         Precondition it = (Precondition)element$iv$iv;
         int $i$a$$filter$PreconditionsConverter$fromMessageBusToMissingPreconditions$1 = 0;
         if (KotlinBruecke.UShort_constructor$impl((short)(preconditionsRegister & it.getMask$Mh2AYeg())) == KotlinBruecke.UShort_constructor$impl((short)0)) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      return CollectionsKt.toSet(destination$iv$iv);
   }
}
