package com.bosch.ebike.diagnostic.bdp.ui.view.report.formatter;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.Issue;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;

@Metadata(
   mv = {1, 7, 1},
   k = 3,
   xi = 48,
   d1 = "\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
   d2 = {
         "<anonymous>",
         "",
         "T",
         "a",
         "kotlin.jvm.PlatformType",
         "b",
         "compare",
         "(Ljava/lang/Object;Ljava/lang/Object;)I",
         "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"
   }
)
public final class ReportsErrorCodesFormatter$createErrorCodeData$$inlined$sortedBy$1<T> implements Comparator<T> {
   @Override
   public final int compare(T a, T b) {
      Issue obj = (Issue)a;
      int $i$a$$sortedBy$ReportsErrorCodesFormatter$createErrorCodeData$1 = 0;
      Comparable var10000 = obj.getSeverity();
      obj = (Issue)b;
      Comparable var5 = var10000;
      $i$a$$sortedBy$ReportsErrorCodesFormatter$createErrorCodeData$1 = 0;
      return ComparisonsKt.compareValues(var5, obj.getSeverity());
   }
}
