package com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.google.inject.Inject;
import com.vdurmont.semver4j.Semver;
import javafx.beans.binding.StringBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u0013J\u001a\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u0013J\u001a\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u0013J\u001a\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u00102\u0006\u0010\u0012\u001a\u00020\u0013J\u001a\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u00102\u0006\u0010\u0012\u001a\u00020\u0013J\u001a\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u00102\u0006\u0010\u0012\u001a\u00020\u0013J\u001a\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u00102\u0006\u0010\u0012\u001a\u00020\u0013J\u001a\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u0013R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0005X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u001c",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BdDetailInfoListBase;",
         "",
         "propertiesFactory",
         "Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;",
         "formatter",
         "Lcom/bosch/ebike/diagnostic/base/ui/style/BdFormatter;",
         "(Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;Lcom/bosch/ebike/diagnostic/base/ui/style/BdFormatter;)V",
         "bdDetailsSharedComponentDetailsTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BdDetailsSharedComponentDetailsTexts;",
         "getBdDetailsSharedComponentDetailsTexts",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BdDetailsSharedComponentDetailsTexts;",
         "getFormatter",
         "()Lcom/bosch/ebike/diagnostic/base/ui/style/BdFormatter;",
         "getPropertiesFactory",
         "()Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;",
         "getBootloaderSoftwareVersion",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BdDetailInfo;",
         "Lcom/vdurmont/semver4j/Semver;",
         "c",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
         "getHardwareSoftwareVersion",
         "getHardwareVersion",
         "getManufacturingDate",
         "",
         "getPartNumber",
         "getProductCode",
         "getSerialNumber",
         "getSoftwareVersion",
         "eds-bdp-ui"
   }
)
public class BdDetailInfoListBase {
   @NotNull
   private final BdPropertiesFactory propertiesFactory;
   @NotNull
   private final BdFormatter formatter;
   @NotNull
   private final BdDetailsSharedComponentDetailsTexts bdDetailsSharedComponentDetailsTexts;

   @Inject
   public BdDetailInfoListBase(@NotNull BdPropertiesFactory propertiesFactory, @NotNull BdFormatter formatter) {
      super();
      Intrinsics.checkNotNullParameter(propertiesFactory, "propertiesFactory");
      Intrinsics.checkNotNullParameter(formatter, "formatter");
      this.propertiesFactory = propertiesFactory;
      this.formatter = formatter;
      TextProperties textProperties = this.propertiesFactory.createTextProperties(BdDetailsSharedComponentDetailsTexts.class);
      Intrinsics.checkNotNullExpressionValue(textProperties, "propertiesFactory.create\u2026DetailsTexts::class.java)");
      this.bdDetailsSharedComponentDetailsTexts = (BdDetailsSharedComponentDetailsTexts)textProperties;
   }

   @NotNull
   protected final BdPropertiesFactory getPropertiesFactory() {
      return this.propertiesFactory;
   }

   @NotNull
   protected final BdFormatter getFormatter() {
      return this.formatter;
   }

   @NotNull
   public final BdDetailsSharedComponentDetailsTexts getBdDetailsSharedComponentDetailsTexts() {
      return this.bdDetailsSharedComponentDetailsTexts;
   }

   @NotNull
   public final BdDetailInfo<String, String> getPartNumber(@NotNull Component c) {
      Intrinsics.checkNotNullParameter(c, "c");
      BdDetailInfoBuilder.Companion builderCompanion = BdDetailInfoBuilder.Companion;
      StringBinding textBinding = this.bdDetailsSharedComponentDetailsTexts.partNumber();
      Intrinsics.checkNotNullExpressionValue(textBinding, "bdDetailsSharedComponentDetailsTexts.partNumber()");
      return builderCompanion.create(textBinding, c.getDataPoints().getPartNumber()).setConverter(new BdDetailInfoListBase.getPartNumber$1(this)).build();
   }

   @NotNull
   public final BdDetailInfo<String, String> getProductCode(@NotNull Component c) {
      Intrinsics.checkNotNullParameter(c, "c");
      BdDetailInfoBuilder.Companion builderCompanion = BdDetailInfoBuilder.Companion;
      StringBinding textBinding = this.bdDetailsSharedComponentDetailsTexts.productCode();
      Intrinsics.checkNotNullExpressionValue(textBinding, "bdDetailsSharedComponentDetailsTexts.productCode()");
      return builderCompanion.simple(textBinding, c.getDataPoints().getProductCode());
   }

   @NotNull
   public final BdDetailInfo<String, String> getSerialNumber(@NotNull Component c) {
      Intrinsics.checkNotNullParameter(c, "c");
      BdDetailInfoBuilder.Companion builderCompanion = BdDetailInfoBuilder.Companion;
      StringBinding textBinding = this.bdDetailsSharedComponentDetailsTexts.serialNumber();
      Intrinsics.checkNotNullExpressionValue(textBinding, "bdDetailsSharedComponent\u2026tailsTexts.serialNumber()");
      return builderCompanion.simple(textBinding, c.getDataPoints().getSerialNumber());
   }

   @NotNull
   public final BdDetailInfo<String, String> getManufacturingDate(@NotNull Component c) {
      Intrinsics.checkNotNullParameter(c, "c");
      BdDetailInfoBuilder.Companion builderCompanion = BdDetailInfoBuilder.Companion;
      StringBinding textBinding = this.bdDetailsSharedComponentDetailsTexts.dateOfManufacture();
      Intrinsics.checkNotNullExpressionValue(textBinding, "bdDetailsSharedComponent\u2026Texts.dateOfManufacture()");
      return builderCompanion.simple(textBinding, c.getDataPoints().getManufacturingDate());
   }

   @NotNull
   public final BdDetailInfo<Semver, Semver> getHardwareVersion(@NotNull Component c) {
      Intrinsics.checkNotNullParameter(c, "c");
      BdDetailInfoBuilder.Companion builderCompanion = BdDetailInfoBuilder.Companion;
      StringBinding textBinding = this.bdDetailsSharedComponentDetailsTexts.hwVersion();
      Intrinsics.checkNotNullExpressionValue(textBinding, "bdDetailsSharedComponentDetailsTexts.hwVersion()");
      return builderCompanion.simple(textBinding, c.getDataPoints().getHardwareVersion());
   }

   @NotNull
   public final BdDetailInfo<Semver, Semver> getHardwareSoftwareVersion(@NotNull Component c) {
      Intrinsics.checkNotNullParameter(c, "c");
      BdDetailInfoBuilder.Companion builderCompanion = BdDetailInfoBuilder.Companion;
      StringBinding textBinding = this.bdDetailsSharedComponentDetailsTexts.hwSwVersion();
      Intrinsics.checkNotNullExpressionValue(textBinding, "bdDetailsSharedComponentDetailsTexts.hwSwVersion()");
      return builderCompanion.simple(textBinding, c.getDataPoints().getHardwareSoftwareVersion());
   }

   @NotNull
   public final BdDetailInfo<Semver, Semver> getBootloaderSoftwareVersion(@NotNull Component c) {
      Intrinsics.checkNotNullParameter(c, "c");
      BdDetailInfoBuilder.Companion builderCompanion = BdDetailInfoBuilder.Companion;
      StringBinding textBinding = this.bdDetailsSharedComponentDetailsTexts.blSwVersion();
      Intrinsics.checkNotNullExpressionValue(textBinding, "bdDetailsSharedComponentDetailsTexts.blSwVersion()");
      return builderCompanion.simple(textBinding, c.getDataPoints().getBootloaderSoftwareVersion());
   }

   @NotNull
   public final BdDetailInfo<Semver, Semver> getSoftwareVersion(@NotNull Component c) {
      Intrinsics.checkNotNullParameter(c, "c");
      BdDetailInfoBuilder.Companion builderCompanion = BdDetailInfoBuilder.Companion;
      StringBinding textBinding = this.bdDetailsSharedComponentDetailsTexts.swVersion();
      Intrinsics.checkNotNullExpressionValue(textBinding, "bdDetailsSharedComponentDetailsTexts.swVersion()");
      return builderCompanion.simple(textBinding, c.getDataPoints().getSoftwareVersion());
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "value", "invoke"}
   )
   static final class getPartNumber$1 extends Lambda<String> implements Function1<String, String> {
      final BdDetailInfoListBase this$0;

      getPartNumber$1(BdDetailInfoListBase $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      public final String invoke(@NotNull String value) {
         Intrinsics.checkNotNullParameter(value, "value");
         return this.this$0.getFormatter().formatPartNumber(value);
      }
   }
}
