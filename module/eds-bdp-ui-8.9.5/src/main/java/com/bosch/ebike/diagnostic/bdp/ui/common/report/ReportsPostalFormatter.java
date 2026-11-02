package com.bosch.ebike.diagnostic.bdp.ui.common.report;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.IbdLogo;
import com.bosch.ebike.diagnostic.base.domain.framework.util.BdFiles;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.PostalInformationReportData;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.BdSwingFXUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.ImageFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import java.net.MalformedURLException;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import javafx.scene.image.Image;
import javax.inject.Inject;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB7\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u0016\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018J\n\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n \u0011*\u0004\u0018\u00010\u00100\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/ReportsPostalFormatter;",
         "",
         "bdSwingFXUtils",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/BdSwingFXUtils;",
         "pngImageConverter",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/PngImageConverter;",
         "postalInformationReportCollector",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/PostalInformationReportCollector;",
         "bdFiles",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/util/BdFiles;",
         "imageFactory",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/ImageFactory;",
         "mixin",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/BdSwingFXUtils;Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/PngImageConverter;Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/PostalInformationReportCollector;Lcom/bosch/ebike/diagnostic/base/domain/framework/util/BdFiles;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/ImageFactory;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;)V",
         "logger",
         "Lorg/slf4j/Logger;",
         "kotlin.jvm.PlatformType",
         "addCustomerData",
         "",
         "reportData",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/reportdata/PostalInformationReportData;",
         "addDealerInformation",
         "isIbd",
         "",
         "loadCompanyLogoImage",
         "Ljavafx/scene/image/Image;",
         "Companion",
         "eds-bdp-ui"
   }
)
@ExperimentalUnsignedTypes
public final class ReportsPostalFormatter {
   @NotNull
   public static final ReportsPostalFormatter.Companion Companion = new ReportsPostalFormatter.Companion(null);
   @NotNull
   private final BdSwingFXUtils bdSwingFXUtils;
   @NotNull
   private final PngImageConverter pngImageConverter;
   @NotNull
   private final PostalInformationReportCollector postalInformationReportCollector;
   @NotNull
   private final BdFiles bdFiles;
   @NotNull
   private final ImageFactory imageFactory;
   @NotNull
   private final UiParticipantMixin mixin;
   private final Logger logger;
   private static final int LOGO_IMAGE_WIDTH_PX = 300;
   private static final int LOGO_IMAGE_HEIGHT_PX = 300;

   @Inject
   private ReportsPostalFormatter(
      BdSwingFXUtils bdSwingFXUtils,
      PngImageConverter pngImageConverter,
      PostalInformationReportCollector postalInformationReportCollector,
      BdFiles bdFiles,
      ImageFactory imageFactory,
      UiParticipantMixin mixin
   ) {
      this.bdSwingFXUtils = bdSwingFXUtils;
      this.pngImageConverter = pngImageConverter;
      this.postalInformationReportCollector = postalInformationReportCollector;
      this.bdFiles = bdFiles;
      this.imageFactory = imageFactory;
      this.mixin = mixin;
      this.logger = LoggerFactory.getLogger(ReportsPostalFormatter.class);
   }

   public final void addCustomerData(@NotNull PostalInformationReportData reportData) {
      Intrinsics.checkNotNullParameter(reportData, "reportData");
      this.postalInformationReportCollector.addCustomerData(reportData);
   }

   public final void addDealerInformation(@NotNull PostalInformationReportData reportData, boolean isIbd) {
      Intrinsics.checkNotNullParameter(reportData, "reportData");
      this.postalInformationReportCollector.setHeader(reportData, isIbd);
      this.postalInformationReportCollector.setContactInfoLabels(reportData);
      if (isIbd) {
         this.postalInformationReportCollector.setDealerProfileAndAddress(reportData);
         Image companyLogoImage = this.loadCompanyLogoImage();
         if (companyLogoImage != null) {
            reportData.setImage(this.pngImageConverter.createBase64String(this.bdSwingFXUtils.fromFXImage(companyLogoImage, null)));
         } else {
            reportData.setImage(null);
         }
      } else {
         this.logger.debug("Do not fill in values as use is not IBD");
      }
   }

   private final Image loadCompanyLogoImage() {
      ObjectRef<Path> path = new ObjectRef<>();
      this.mixin
         .getBus()
         .rpcSync(IbdLogo.INSTANCE)
         .handle(errorResult -> loadCompanyLogoImage$lambda$0(this, errorResult), it -> loadCompanyLogoImage$lambda$1(path, it));
      Image image = null;
      if (path.element != null) {
         BdFiles files = this.bdFiles;
         Path logoPath = path.element;
         LinkOption[] ex = new LinkOption[]{LinkOption.NOFOLLOW_LINKS};
         if (files.exists(logoPath, ex)) {
            try {
               this.logger.debug("Load company logo from '{}'", path.element);
               ImageFactory factory = this.imageFactory;
               logoPath = path.element;
               Intrinsics.checkNotNull(path.element);
               image = factory.create(logoPath.toUri().toURL().toString(), 300.0, 300.0, true, false);
            } catch (MalformedURLException exx) {
               this.logger.warn("Loading Logo failed.", exx);
            }
         }
      }

      return image;
   }

   private static final void loadCompanyLogoImage$lambda$0(ReportsPostalFormatter this$0, ErrorResult errorResult) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(errorResult, "errorResult");
      this$0.logger.warn("Failed to receive location of company logo: '{}'", errorResult);
   }

   private static final void loadCompanyLogoImage$lambda$1(ObjectRef<Path> $path, Path it) {
      Intrinsics.checkNotNullParameter($path, "$path");
      $path.element = it;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/ReportsPostalFormatter$Companion;",
            "",
            "()V",
            "LOGO_IMAGE_HEIGHT_PX",
            "",
            "LOGO_IMAGE_WIDTH_PX",
            "eds-bdp-ui"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
