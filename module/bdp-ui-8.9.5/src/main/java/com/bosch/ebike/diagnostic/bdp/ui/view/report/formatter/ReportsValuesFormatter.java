package com.bosch.ebike.diagnostic.bdp.ui.view.report.formatter;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentStateWrapper;
import com.bosch.ebike.diagnostic.base.domain.framework.util.SpecialStateUtils;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.componenttile.ComponentTileTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.ComponentReportData;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.BdSwingFXUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.ComponentStateTextWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailInfoNew;
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailVisibilityDefinition;
import com.bosch.ebike.diagnostic.bdp.ui.view.common.details.formatter.HardwareDetailFormatterNew;
import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details.formatter.DiagnosticDetailFormatterListNew;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.PngChartConverter;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.domain.common.productname.ProductName;
import com.bosch.ebike.diagnostic.domain.common.productname.ProductName.Given;
import com.bosch.ebike.diagnostic.domain.reports.ReportComponentData;
import com.bosch.ebike.diagnostic.domain.reports.ReportData;
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetail;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailsGroup;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import javafx.beans.binding.StringBinding;
import javafx.scene.image.Image;
import javax.inject.Inject;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001BG\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\u0002\u0010\u0012JP\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u0016\"\u0004\b\u0000\u0010\u00182\u0010\u0010\u0019\u001a\f\u0012\u0004\u0012\u0002H\u0018\u0012\u0002\b\u00030\u001a2\u0010\u0010\u001b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001d0\u001c2\u0010\u0010\u001e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001d0\u001cH\u0002JN\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u00160\u001c2\u0010\u0010\u001b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001d0\u001c2\u0010\u0010\u001e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001d0\u001c2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0002J$\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u001c2\u0006\u0010&\u001a\u00020'2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#J*\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170)2\u0006\u0010*\u001a\u00020'2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#J\u0018\u0010+\u001a\u00020\u00172\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020!H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006/",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsValuesFormatter;",
         "",
         "hardwareDetailFormatter",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/common/details/formatter/HardwareDetailFormatterNew;",
         "errorCodesFormatter",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsErrorCodesFormatter;",
         "detailList",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/diagnosticoverview/details/formatter/DiagnosticDetailFormatterListNew;",
         "sharedProperties",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties;",
         "bdSwingFXUtils",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/BdSwingFXUtils;",
         "pngChartConverter",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/PngChartConverter;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "propertiesFactory",
         "Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/view/common/details/formatter/HardwareDetailFormatterNew;Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsErrorCodesFormatter;Lcom/bosch/ebike/diagnostic/bdp/ui/view/diagnosticoverview/details/formatter/DiagnosticDetailFormatterListNew;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/BdSwingFXUtils;Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/PngChartConverter;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;)V",
         "componentTileTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/componenttile/ComponentTileTexts;",
         "formatDetail",
         "Lkotlin/Pair;",
         "",
         "T",
         "detailInfo",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailInfoNew;",
         "details",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;",
         "dependencies",
         "formatDetailList",
         "isCustomerReport",
         "",
         "context",
         "Lcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;",
         "getComponentReportData",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/reportdata/ComponentReportData;",
         "reportData",
         "Lcom/bosch/ebike/diagnostic/domain/reports/ReportData;",
         "getEBikeInformationMap",
         "",
         "data",
         "getTypeVariantName",
         "typeVariant",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "hasProductName",
         "bdp-ui"
   }
)
@ExperimentalUnsignedTypes
public final class ReportsValuesFormatter {
   @NotNull
   private final HardwareDetailFormatterNew hardwareDetailFormatter;
   @NotNull
   private final ReportsErrorCodesFormatter errorCodesFormatter;
   @NotNull
   private final DiagnosticDetailFormatterListNew detailList;
   @NotNull
   private final SharedProperties sharedProperties;
   @NotNull
   private final BdSwingFXUtils bdSwingFXUtils;
   @NotNull
   private final PngChartConverter pngChartConverter;
   @NotNull
   private final Settings settings;
   @NotNull
   private ComponentTileTexts componentTileTexts;

   @Inject
   private ReportsValuesFormatter(
      HardwareDetailFormatterNew hardwareDetailFormatter,
      ReportsErrorCodesFormatter errorCodesFormatter,
      DiagnosticDetailFormatterListNew detailList,
      SharedProperties sharedProperties,
      BdSwingFXUtils bdSwingFXUtils,
      PngChartConverter pngChartConverter,
      Settings settings,
      BdPropertiesFactory propertiesFactory
   ) {
      this.hardwareDetailFormatter = hardwareDetailFormatter;
      this.errorCodesFormatter = errorCodesFormatter;
      this.detailList = detailList;
      this.sharedProperties = sharedProperties;
      this.bdSwingFXUtils = bdSwingFXUtils;
      this.pngChartConverter = pngChartConverter;
      this.settings = settings;
      TextProperties componentTileTextsRaw = propertiesFactory.createTextProperties(ComponentTileTexts.class);
      Intrinsics.checkNotNullExpressionValue(componentTileTextsRaw, "propertiesFactory.create\u2026entTileTexts::class.java)");
      this.componentTileTexts = (ComponentTileTexts)componentTileTextsRaw;
   }

   @NotNull
   public final List<ComponentReportData> getComponentReportData(@NotNull ReportData reportData, boolean isCustomerReport, @NotNull Context context) {
      Intrinsics.checkNotNullParameter(reportData, "reportData");
      Intrinsics.checkNotNullParameter(context, "context");
      List result = new ArrayList();
      ComponentStateTextWrapper componentStateTextWrapper = new ComponentStateTextWrapper(this.componentTileTexts);
      Iterable $this$forEach$iv = reportData.getComponentDataList();

      for (Object element$iv : $this$forEach$iv) {
         ReportComponentData it;
         String textValue;
         label41: {
            it = (ReportComponentData)element$iv;
            ProductName componentName = it.getProductName();
            Given givenProductName = componentName instanceof Given ? (Given)componentName : null;
            if ((componentName instanceof Given ? (Given)componentName : null) != null) {
               textValue = givenProductName.getName();
               if (textValue != null) {
                  break label41;
               }
            }

            textValue = "";
         }

         String productName = textValue;
         String typeVariantName = this.getTypeVariantName(it.getTypeVariant(), !StringsKt.isBlank(productName));
         String componentName = StringsKt.trim(typeVariantName + " " + productName).toString();
         ComponentReportData componentReportData = new ComponentReportData(componentName);
         if (it.getConnected()) {
            Map componentDataMapRaw = componentReportData.getComponentDataMap();
            Intrinsics.checkNotNullExpressionValue(componentDataMapRaw, "componentReportData.componentDataMap");
            List contentDetailsRaw = it.getContentList().stream().flatMap(ReportsValuesFormatter::getComponentReportData$lambda$1$lambda$0).toList();
            Intrinsics.checkNotNullExpressionValue(contentDetailsRaw, "it.contentList.stream().\u2026tails.stream() }.toList()");
            MapsKt.putAll(componentDataMapRaw, this.formatDetailList(contentDetailsRaw, reportData.getDependencyList(), isCustomerReport, context));
         }

         TYPE_VARIANT typeVariant = it.getTypeVariant();
         Image componentImage = this.sharedProperties.typeVariantToIcon(typeVariant);
         componentReportData.setEncodedComponentImage(this.pngChartConverter.createBase64String(this.bdSwingFXUtils.fromFXImage(componentImage, null)));
         componentReportData.setUpdateAvailable(it.getUpdateAvailable() ? this.componentTileTexts.updates().get() : "");
         ComponentStateWrapper worstComponentState = SpecialStateUtils.getWorstComponentState(it.getRuntimeStates());
         String componentStateText = "";
         if (worstComponentState != null) {
            StringBinding componentStateTextBinding = componentStateTextWrapper.stateToTextBinding(worstComponentState);
            if (componentStateTextBinding != null) {
               textValue = componentStateTextBinding.get();
               Intrinsics.checkNotNullExpressionValue(textValue, "componentStateTextBinding.get()");
               componentStateText = textValue;
            }
         }

         componentReportData.setSpecialState(componentStateText);
         componentReportData.setErrorCodeReportData(this.errorCodesFormatter.createErrorCodeData(it.getIssues(), isCustomerReport, context));
         result.add(componentReportData);
      }

      return result;
   }

   private final String getTypeVariantName(TYPE_VARIANT typeVariant, boolean hasProductName) {
      String typeVariantName;
      if (hasProductName && typeVariant == TYPE_VARIANT.BOSCH_BLE_DEVICE_UNKNOWN) {
         typeVariantName = "";
      } else {
         typeVariantName = this.sharedProperties.typeToProperty(typeVariant).get();
         Intrinsics.checkNotNullExpressionValue(typeVariantName, "{\n      sharedProperties\u2026(typeVariant).get()\n    }");
      }

      return typeVariantName;
   }

   @NotNull
   public final Map<String, String> getEBikeInformationMap(@NotNull ReportData data, boolean isCustomerReport, @NotNull Context context) {
      Intrinsics.checkNotNullParameter(data, "data");
      Intrinsics.checkNotNullParameter(context, "context");
      LinkedHashMap eBikeInformationMap = new LinkedHashMap();
      MapsKt.putAll(eBikeInformationMap, this.formatDetailList(data.getSystemDataList(), data.getDependencyList(), isCustomerReport, context));
      return eBikeInformationMap;
   }

   private final List<Pair<String, String>> formatDetailList(
      List<? extends DiagnosticDetail<?>> details, List<? extends DiagnosticDetail<?>> dependencies, boolean isCustomerReport, Context context
   ) {
      List formattedDetails = details.stream()
         .filter(it -> formatDetailList$lambda$2(details, isCustomerReport, context, this, it))
         .map(it -> formatDetailList$lambda$3(this, it))
         .map(it -> formatDetailList$lambda$4(this, details, dependencies, it))
         .toList();
      Intrinsics.checkNotNullExpressionValue(formattedDetails, "details\n      .stream()\n\u2026encies) }\n      .toList()");
      return formattedDetails;
   }

   private final <T> Pair<String, String> formatDetail(
      BdDetailInfoNew<T, ?> detailInfo, List<? extends DiagnosticDetail<?>> details, List<? extends DiagnosticDetail<?>> dependencies
   ) {
      String labelText = this.hardwareDetailFormatter.getDescription(detailInfo);
      String formattedValue = this.hardwareDetailFormatter.formatDetailInfo(detailInfo, details, dependencies);
      return new Pair<>(labelText, formattedValue);
   }

   private static final Stream getComponentReportData$lambda$1$lambda$0(DiagnosticDetailsGroup group) {
      return group.getDetails().stream();
   }

   private static final boolean formatDetailList$lambda$2(
      List $details, boolean $isCustomerReport, Context $context, ReportsValuesFormatter this$0, DiagnosticDetail it
   ) {
      Intrinsics.checkNotNullParameter($details, "$details");
      Intrinsics.checkNotNullParameter($context, "$context");
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      return BdDetailVisibilityDefinition.Companion.isDetailVisible(it.getDetail(), $details, $isCustomerReport, $context, this$0.settings);
   }

   private static final BdDetailInfoNew formatDetailList$lambda$3(ReportsValuesFormatter this$0, DiagnosticDetail it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      DiagnosticDetailFormatterListNew detailListFormatter = this$0.detailList;
      Intrinsics.checkNotNullExpressionValue(it, "it");
      return detailListFormatter.getDetailInfo(it);
   }

   private static final Pair formatDetailList$lambda$4(ReportsValuesFormatter this$0, List $details, List $dependencies, BdDetailInfoNew it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($details, "$details");
      Intrinsics.checkNotNullParameter($dependencies, "$dependencies");
      Intrinsics.checkNotNullExpressionValue(it, "it");
      return this$0.formatDetail(it, $details, $dependencies);
   }
}
