package com.bosch.ebike.diagnostic.bdp.communication.adapter.servicebook;

import com.bosch.ebike.diagnostic.bdp.domain.service.bikeidchange.BikeIdChangeInformation;
import com.bosch.ebike.diagnostic.bdp.domain.service.bikeidchange.BikeIdChangeResult;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.DealerInformation;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryDetail.BikeIdChangeDetails;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.BikeInformation;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.EntryDetails;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.EntryDetailsBikeIdChange;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceBookTypeVariantBrc;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceRecordIbd;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.ServiceRecordResponseItem;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.UpdateBikeIdRequestBody;
import com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage.UpdateBikeIdRequestBodyData;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0002J\u0010\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0012H\u0014J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J.\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001bH\u0016J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006R \u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\u00a8\u0006\u001f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/BikeIdChangeDetailsConverter;",
         "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/DetailsConverter;",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/EntryDetail$BikeIdChangeDetails;",
         "()V",
         "bdpTypeVariantToObcTypeVariantBrc",
         "",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookTypeVariantBrc;",
         "getBdpTypeVariantToObcTypeVariantBrc$bdp_communication_adapter",
         "()Ljava/util/Map;",
         "convertBikeIdChangeInfo",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/UpdateBikeIdRequestBody;",
         "bikeIdChangeInformation",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/bikeidchange/BikeIdChangeInformation;",
         "fromObcTypeVariantBrc",
         "typeVariant",
         "toBdpDetailsFromVersionOne",
         "item",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceRecordResponseItem;",
         "toObcBikeIdChange",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsBikeIdChange;",
         "bikeIdChangeResult",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/bikeidchange/BikeIdChangeResult;",
         "toObcDetails",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetails;",
         "entryDetails",
         "bdpVersion",
         "",
         "brandName",
         "oemBikeId",
         "toObcTypeVariantBrc",
         "bdp-communication-adapter"
   }
)
@ExperimentalUnsignedTypes
public final class BikeIdChangeDetailsConverter extends DetailsConverter<BikeIdChangeDetails> {
   @NotNull
   private final Map<TYPE_VARIANT, ServiceBookTypeVariantBrc> bdpTypeVariantToObcTypeVariantBrc;

   public BikeIdChangeDetailsConverter() {
      Pair[] typeVariantPairs = new Pair[]{
         TuplesKt.to(TYPE_VARIANT.REMOTE_CONTROL_BRC3600, ServiceBookTypeVariantBrc.bRC3600),
         TuplesKt.to(TYPE_VARIANT.REMOTE_CONTROL_BRC3100, ServiceBookTypeVariantBrc.bRC3100),
         TuplesKt.to(TYPE_VARIANT.REMOTE_CONTROL_BRC3800, ServiceBookTypeVariantBrc.bRC3800),
         TuplesKt.to(TYPE_VARIANT.REMOTE_CONTROL_UNKNOWN, ServiceBookTypeVariantBrc.uNKNOWN)
      };
      this.bdpTypeVariantToObcTypeVariantBrc = MapsKt.mapOf(typeVariantPairs);
   }

   @NotNull
   public EntryDetails toObcDetails(
      @NotNull BikeIdChangeDetails entryDetails, @Nullable String bdpVersion, @Nullable String brandName, @Nullable String oemBikeId
   ) {
      Intrinsics.checkNotNullParameter(entryDetails, "entryDetails");
      BikeIdChangeResult bikeIdChangeResult = entryDetails.getBikeIdChangeResult();
      EntryDetailsBikeIdChange bikeIdChange = this.toObcBikeIdChange(bikeIdChangeResult);
      return new EntryDetails(2, bdpVersion, new BikeInformation(oemBikeId, brandName), null, null, null, null, null, bikeIdChange, 248, null);
   }

   @NotNull
   protected BikeIdChangeDetails toBdpDetailsFromVersionOne(@NotNull ServiceRecordResponseItem item) {
      Intrinsics.checkNotNullParameter(item, "item");
      EntryDetailsBikeIdChange bikeIdChangeRaw = item.getAttributes().getDetails().getBikeIdChange();
      Intrinsics.checkNotNull(bikeIdChangeRaw);
      EntryDetailsBikeIdChange bikeIdChange = bikeIdChangeRaw;
      TYPE_VARIANT typeVariantValue = this.fromObcTypeVariantBrc(bikeIdChange.getTypeVariantBrc());
      if (typeVariantValue == null) {
         typeVariantValue = TYPE_VARIANT.REMOTE_CONTROL_UNKNOWN;
      }

      TYPE_VARIANT typeVariant = typeVariantValue;
      BikeIdChangeResult bikeIdChangeResult = new BikeIdChangeResult(bikeIdChange.getBrcBikeId(), bikeIdChange.getNewBikeId(), typeVariant);
      return new BikeIdChangeDetails(bikeIdChangeResult);
   }

   @NotNull
   public final UpdateBikeIdRequestBody convertBikeIdChangeInfo(@NotNull BikeIdChangeInformation bikeIdChangeInformation) {
      Intrinsics.checkNotNullParameter(bikeIdChangeInformation, "bikeIdChangeInformation");
      EntryDetailsBikeIdChange bikeIdChange = this.toObcBikeIdChange(bikeIdChangeInformation.getBikeIdChangeResult());
      DealerInformation dealerInfo = bikeIdChangeInformation.getDealerInformation();
      ServiceRecordIbd dealerInfoObcRaw;
      String dealerNameValue = dealerInfo.getName();
      if (dealerNameValue == null) {
         dealerNameValue = "";
      }

      dealerInfoObcRaw = new ServiceRecordIbd(dealerNameValue, dealerInfo.getStreet(), dealerInfo.getCity());
      ServiceRecordIbd dealerInfoObc = dealerInfoObcRaw;
      BikeInformation bikeInfo = new BikeInformation(bikeIdChangeInformation.getOemBikeId(), bikeIdChangeInformation.getBrandId());
      UpdateBikeIdRequestBodyData bodyData = new UpdateBikeIdRequestBodyData(
         bikeIdChange, bikeIdChangeInformation.getOdometerValue(), dealerInfoObc, bikeInfo, bikeIdChangeInformation.getToolVersion()
      );
      return new UpdateBikeIdRequestBody(bodyData);
   }

   @NotNull
   public final Map<TYPE_VARIANT, ServiceBookTypeVariantBrc> getBdpTypeVariantToObcTypeVariantBrc$bdp_communication_adapter() {
      return this.bdpTypeVariantToObcTypeVariantBrc;
   }

   @Nullable
   public final ServiceBookTypeVariantBrc toObcTypeVariantBrc(@Nullable TYPE_VARIANT typeVariant) {
      return this.bdpTypeVariantToObcTypeVariantBrc.get(typeVariant);
   }

   private final TYPE_VARIANT fromObcTypeVariantBrc(ServiceBookTypeVariantBrc typeVariant) {
      Iterable $this$firstOrNull$iv = this.bdpTypeVariantToObcTypeVariantBrc.entrySet();
      Iterator iterator = $this$firstOrNull$iv.iterator();

      Object matchingEntry;
      while (true) {
         if (iterator.hasNext()) {
            Object element$iv = iterator.next();
            Entry it = (Entry)element$iv;
            if (it.getValue() != typeVariant) {
               continue;
            }

            matchingEntry = element$iv;
            break;
         }

         matchingEntry = null;
         break;
      }

      return (Entry)matchingEntry != null ? (TYPE_VARIANT)((Entry)matchingEntry).getKey() : null;
   }

   private final EntryDetailsBikeIdChange toObcBikeIdChange(BikeIdChangeResult bikeIdChangeResult) {
      UUID oldBrcBikeId = bikeIdChangeResult.getOldBrcBikeId();
      UUID newBrcBikeId = bikeIdChangeResult.getNewBrcBikeId();
      ServiceBookTypeVariantBrc typeVariantBrc = this.toObcTypeVariantBrc(bikeIdChangeResult.getTypeVariantBrc());
      return new EntryDetailsBikeIdChange(newBrcBikeId, oldBrcBikeId, typeVariantBrc);
   }
}
