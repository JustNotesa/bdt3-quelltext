package com.bosch.ebike.diagnostic.bdp.domain.service.application.configuration;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.AssistModeData;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0007\u00a8\u0006\b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/application/configuration/AssistModeDataUtil;",
         "",
         "()V",
         "getFirstNonNullName",
         "",
         "assistModeDatas",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/AssistModeData;",
         "bdp-domain"
   }
)
public final class AssistModeDataUtil {
   @NotNull
   public static final AssistModeDataUtil INSTANCE = new AssistModeDataUtil();

   private AssistModeDataUtil() {
   }

   @JvmStatic
   @Nullable
   public static final String getFirstNonNullName(@NotNull List<? extends AssistModeData> assistModeDatas) {
      Intrinsics.checkNotNullParameter(assistModeDatas, "assistModeDatas");
      List $this$foldRight$iv = assistModeDatas;
      Object initial$iv = (String)null;
      int $i$f$foldRight = 0;
      Object accumulator$iv = initial$iv;
      if (!$this$foldRight$iv.isEmpty()) {
         ListIterator iterator$iv = $this$foldRight$iv.listIterator($this$foldRight$iv.size());

         while (iterator$iv.hasPrevious()) {
            Object var10000 = iterator$iv.previous();
            Object name = accumulator$iv;
            AssistModeData data = (AssistModeData)var10000;
            int $i$a$$foldRight$AssistModeDataUtil$getFirstNonNullName$1 = 0;
            var10000 = name;
            if (name == null) {
               var10000 = data != null ? data.getName() : null;
            }

            accumulator$iv = var10000;
         }
      }

      return (String)accumulator$iv;
   }
}
