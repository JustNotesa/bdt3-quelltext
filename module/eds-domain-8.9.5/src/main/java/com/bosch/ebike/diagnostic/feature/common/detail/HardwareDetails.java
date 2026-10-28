package com.bosch.ebike.diagnostic.feature.common.detail;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u0004\u0018\u00010\u0005X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0012\u0010\n\u001a\u00028\u0001X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0012\u0010\r\u001a\u00028\u0000X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u0005X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0010\u0010\u0007R\u0014\u0010\u0011\u001a\u0004\u0018\u00010\u0005X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0012\u0010\u0007\u00a8\u0006\u0013",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetails;",
         "N",
         "C",
         "",
         "hwVersion",
         "",
         "getHwVersion",
         "()Ljava/lang/String;",
         "partNumber",
         "getPartNumber",
         "productCode",
         "getProductCode",
         "()Ljava/lang/Object;",
         "productName",
         "getProductName",
         "serialNumber",
         "getSerialNumber",
         "swVersion",
         "getSwVersion",
         "eds-domain"
   }
)
public interface HardwareDetails<N, C> {
   N getProductName();

   C getProductCode();

   @Nullable
   String getPartNumber();

   @Nullable
   String getSerialNumber();

   @Nullable
   String getHwVersion();

   @Nullable
   String getSwVersion();
}
