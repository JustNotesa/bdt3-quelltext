package com.bosch.ebike.diagnostic.domain.bct.datamodel;

import com.bosch.ebike.diagnostic.common.common.util.SemverUtils;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetail;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetailId;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctHardwareDetails;
import com.bosch.ebike.diagnostic.feature.common.detail.DetailGroup;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetails;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.HardwareVersion;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.PartNumber;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.ProductCode;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.SerialNumber;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.SoftwareVersion;
import com.google.common.collect.LinkedListMultimap;
import com.google.common.collect.ListMultimap;
import com.vdurmont.semver4j.Semver;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u0016\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004J\u0019\u0010\u0005\u001a\u00020\u00032\u000e\u0010\u0006\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0002H\u0096\u0002\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/bct/datamodel/HardwareDetailsToBctHardwareDetailsMapper;",
         "Lkotlin/Function1;",
         "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetails;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctHardwareDetails;",
         "()V",
         "invoke",
         "hardwareDetails",
         "eds-domain-bct"
   }
)
public final class HardwareDetailsToBctHardwareDetailsMapper implements Function1<HardwareDetails<?, ?>, BctHardwareDetails> {
   @NotNull
   public static final HardwareDetailsToBctHardwareDetailsMapper INSTANCE = new HardwareDetailsToBctHardwareDetailsMapper();

   private HardwareDetailsToBctHardwareDetailsMapper() {
   }

   @NotNull
   public BctHardwareDetails invoke(@NotNull HardwareDetails<?, ?> hardwareDetails) {
      Intrinsics.checkNotNullParameter(hardwareDetails, "hardwareDetails");
      ListMultimap var10000 = LinkedListMultimap.create();
      Intrinsics.checkNotNullExpressionValue(var10000, "create()");
      ListMultimap groups = var10000;
      var10000 = groups;
      DetailGroup var10001 = DetailGroup.MANUFACTURE_INFO;
      BctDetail[] var3 = new BctDetail[5];
      var3[0] = new BctDetail<>(new BctDetailId.WrappedHardwareDetailId<>(PartNumber.INSTANCE), hardwareDetails.getPartNumber());
      BctDetailId var10006 = new BctDetailId.WrappedHardwareDetailId<>(ProductCode.INSTANCE);
      Object var10007 = hardwareDetails.getProductCode();
      var3[1] = new BctDetail<>(var10006, var10007 != null ? var10007.toString() : null);
      var3[2] = new BctDetail<>(new BctDetailId.WrappedHardwareDetailId<>(SerialNumber.INSTANCE), hardwareDetails.getSerialNumber());
      BctDetail[] var10002 = var3;
      byte var10003 = 3;
      BctDetailId var10004 = new BctDetailId.WrappedHardwareDetailId<>(HardwareVersion.INSTANCE);
      String var10005 = hardwareDetails.getHwVersion();
      Semver var30;
      if (var10005 != null) {
         String var4 = var10005;
         String p0 = var4;
         BctDetailId var11 = var10004;
         byte var10 = 3;
         BctDetail[] var9 = var3;
         DetailGroup var8 = var10001;
         ListMultimap var7 = groups;
         int $i$a$$let$HardwareDetailsToBctHardwareDetailsMapper$invoke$1 = 0;
         Semver var12 = SemverUtils.tryParseVersionSafe$default(p0, null, 2, null);
         var10000 = var7;
         var10001 = var8;
         var10002 = var9;
         var10003 = var10;
         var10004 = var11;
         var30 = var12;
      } else {
         var30 = null;
      }

      Semver var13 = var30;
      BctDetailId var14 = var10004;
      var10002[var10003] = new BctDetail<>(var14, var13);
      var10002 = var3;
      var10003 = 4;
      var10004 = new BctDetailId.WrappedHardwareDetailId<>(SoftwareVersion.INSTANCE);
      var10005 = hardwareDetails.getSwVersion();
      Semver var32;
      if (var10005 != null) {
         String var17 = var10005;
         String var18 = var17;
         BctDetailId var24 = var10004;
         byte var23 = 4;
         BctDetail[] var22 = var3;
         DetailGroup var21 = var10001;
         ListMultimap var20 = var10000;
         int $i$a$$let$HardwareDetailsToBctHardwareDetailsMapper$invoke$2 = 0;
         Semver var25 = SemverUtils.tryParseVersionSafe$default(var18, null, 2, null);
         var10000 = var20;
         var10001 = var21;
         var10002 = var22;
         var10003 = var23;
         var10004 = var24;
         var32 = var25;
      } else {
         var32 = null;
      }

      Semver var15 = var32;
      BctDetailId var16 = var10004;
      var10002[var10003] = new BctDetail<>(var16, var15);
      var10000.putAll(var10001, CollectionsKt.listOf(var3));
      return new BctHardwareDetails(groups);
   }
}
