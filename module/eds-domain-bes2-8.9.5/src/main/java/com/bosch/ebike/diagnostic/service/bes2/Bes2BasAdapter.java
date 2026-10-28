package com.bosch.ebike.diagnostic.service.bes2;

import com.bosch.ebike.diagnostic.service.bes2.data.Bes2AbsSpeedCounter;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2AbsWssTestData;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BduAbsVariantData;
import kotlin.Metadata;
import kotlin.UShort;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003X\u00a6\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\u0006R\u001a\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\u0006R\u001a\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0014\u0010\u0006R\u001a\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0016\u0010\u0006R\u001a\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0019\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u001a",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BasAdapter;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ComponentAdapter;",
         "absVariant",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduAbsVariantData;",
         "getAbsVariant",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "numberOfSoftwareUpdates",
         "Lkotlin/UShort;",
         "getNumberOfSoftwareUpdates",
         "partNumberHydraulicUnit",
         "",
         "getPartNumberHydraulicUnit",
         "partNumberKit",
         "getPartNumberKit",
         "silaOffOccurred",
         "",
         "getSilaOffOccurred",
         "speedEventCounter",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2AbsSpeedCounter;",
         "getSpeedEventCounter",
         "wssMountingTestResult",
         "getWssMountingTestResult",
         "wssTestStatus",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2AbsWssTestData;",
         "getWssTestStatus",
         "eds-domain-bes2"
   }
)
public interface Bes2BasAdapter extends Bes2ComponentAdapter {
   @NotNull
   StateFlow<String> getPartNumberKit();

   @NotNull
   StateFlow<String> getPartNumberHydraulicUnit();

   @NotNull
   StateFlow<Bes2AbsSpeedCounter> getSpeedEventCounter();

   @NotNull
   StateFlow<Boolean> getSilaOffOccurred();

   @NotNull
   StateFlow<Boolean> getWssMountingTestResult();

   @NotNull
   StateFlow<UShort> getNumberOfSoftwareUpdates();

   @NotNull
   StateFlow<Bes2BduAbsVariantData> getAbsVariant();

   @NotNull
   StateFlow<Bes2AbsWssTestData> getWssTestStatus();
}
