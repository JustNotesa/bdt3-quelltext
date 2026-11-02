package com.bosch.ebike.diagnostic.bdp.communication.adapter.bct;

import com.bosch.ebike.diagnostic.communication.bct.bes3.query.Bes3BctDatamining;
import com.bosch.ebike.diagnostic.domain.bct.api.adapter.BctDatamining;
import java.util.EnumMap;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0004",
   d2 = {"Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/bct/Bes3BctDataminingMapper;", "", "()V", "Companion", "eds-adapter-bct"}
)
public final class Bes3BctDataminingMapper {
   @NotNull
   public static final Bes3BctDataminingMapper.Companion Companion = new Bes3BctDataminingMapper.Companion(null);
   @NotNull
   private static final EnumMap<Bes3BctDatamining, BctDatamining> dataminingMap = new EnumMap<>(
      MapsKt.toMap(ArraysKt.zip(Bes3BctDatamining.values(), BctDatamining.values()))
   );

   public static final EnumMap access$getDataminingMap$cp() {
      return dataminingMap;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005R*\u0010\u0003\u001a\u001e\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00070\u00070\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/bct/Bes3BctDataminingMapper$Companion;",
            "",
            "()V",
            "dataminingMap",
            "Ljava/util/EnumMap;",
            "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/query/Bes3BctDatamining;",
            "kotlin.jvm.PlatformType",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/adapter/BctDatamining;",
            "getDatamining",
            "bes3BctDatamining",
            "eds-adapter-bct"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final BctDatamining getDatamining(@NotNull Bes3BctDatamining bes3BctDatamining) {
         Intrinsics.checkNotNullParameter(bes3BctDatamining, "bes3BctDatamining");
         BctDatamining datamining = (BctDatamining)Bes3BctDataminingMapper.access$getDataminingMap$cp().get(bes3BctDatamining);
         if (datamining == null) {
            datamining = BctDatamining.UNKNOWN;
         }

         return datamining;
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
