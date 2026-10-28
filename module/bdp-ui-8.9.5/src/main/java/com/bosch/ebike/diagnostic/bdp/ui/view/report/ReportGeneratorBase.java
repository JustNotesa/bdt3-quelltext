package com.bosch.ebike.diagnostic.bdp.ui.view.report;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Diagnosable;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BleDevice;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.IbdLogo;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.IbdAssistMode;
import com.bosch.ebike.diagnostic.base.domain.framework.util.BdFiles;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.supportmode.SupportModeChartLegendTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.supportmode.SupportModeChartWithLegend;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.PostalInformationReportCollector;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.PostalInformationReportData;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.BdSwingFXUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.ImageFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.bosch.ebike.diagnostic.bdp.ui.control.ridestatistics.RideStatisticsTableTexts;
import com.bosch.ebike.diagnostic.bdp.ui.control.supportmodetable.BdSupportModeWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.control.supportmodetable.SupportModeTableTexts;
import com.bosch.ebike.diagnostic.bdp.ui.data.details.BdDetailDataWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.HtmlChartData;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.ReportData;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.SupportModeData;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService;
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context;
import com.google.inject.Inject;
import com.google.inject.Provider;
import java.net.MalformedURLException;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import javafx.scene.image.Image;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ReportGeneratorBase {
   private static final Logger LOGGER = LoggerFactory.getLogger(ReportGeneratorBase.class);
   private static final int LOGO_IMAGE_WIDTH_PX = 300;
   private static final int LOGO_IMAGE_HEIGHT_PX = 300;
   private final UiParticipantMixin uiParticipantMixin;
   private final BdFiles files;
   private final ImageFactory imageFactory;
   private Image companyLogoImage;
   @InjectTexts
   private ReportGeneratorSharedSystemWithHeadingTexts reportGeneratorSharedSystemTexts;
   @InjectTexts
   private RideStatisticsTableTexts rideStatisticsTableTexts;
   @InjectTexts
   private SupportModeTableTexts supportModeTexts;
   @InjectTexts
   private TxtProperties sharedTextProperties;
   @InjectTexts
   private SupportModeChartLegendTexts supportModeChartLegendTexts;
   @Inject
   private BdSwingFXUtils bdSwingFXUtils;
   @Inject
   private PngChartConverter converter;
   @Inject
   protected Provider<BdDetailDataWrapper> dataWrapperProvider;
   @Inject
   private ComponentTestTextsProvider componentTestTextsProvider;
   @Inject
   PostalInformationReportCollector postalInformationReportCollector;
   @Inject
   private SystemStateService systemStateService;
   private BdSupportModeWrapper supportModeWrapper;
   private SupportModeChartWithLegend supportModeChart;

   @Inject
   public ReportGeneratorBase(UiParticipantMixin uiParticipantMixin, BdFiles files, ImageFactory imageFactory) {
      this.uiParticipantMixin = uiParticipantMixin;
      this.files = files;
      this.imageFactory = imageFactory;
   }

   @NotNull
   protected List<Diagnosable> getBikeComponents() {
      ArrayList<Diagnosable> resultList = new ArrayList<>();
      this.uiParticipantMixin.getBus().rpcSync(Bike.INSTANCE.getMethods().getGetBikeComponents()).handle(EitherUtils.log(LOGGER), resultList::addAll);
      List<BleDevice> bleDevices = this.uiParticipantMixin.getBus().read(RemoteControl.INSTANCE.getDataPoints().getBleDevices());
      resultList.addAll(bleDevices);
      return resultList;
   }

   protected void createSupportModesData(ReportData reportData) {
      reportData.setSupportModeHeader(this.supportModeTexts.header().get());
      reportData.setSupportModesSettingHeader(this.supportModeTexts.setting().get());
      reportData.setSupportModesShortNameHeader(this.supportModeTexts.displayName().get());
      reportData.setSupportModesLongNameHeader(this.supportModeTexts.completeDescription().get());
      reportData.setSupportModesApplicationHeader(this.supportModeTexts.applicationNumber().get());
      List<SupportModeData> supportModeDataList = new ArrayList<>();
      this.supportModeWrapper
         .getActiveModes()
         .forEach(
            activeMode -> supportModeDataList.add(
               this.createSupportModeDataItem(activeMode, this.supportModeWrapper.getSupportModeTableTexts().active().get(), reportData)
            )
         );
      this.supportModeWrapper
         .getInactiveModes()
         .forEach(
            inactiveMode -> supportModeDataList.add(
               new SupportModeData(
                  this.supportModeWrapper.getSupportModeTableTexts().inactive().get(),
                  inactiveMode.getShortName(),
                  inactiveMode.getLongName(),
                  this.concatIdAndVersion(inactiveMode.getId(), inactiveMode.getVersion())
               )
            )
         );
      reportData.setSupportModesList(supportModeDataList);
   }

   private String concatIdAndVersion(String id, int version) {
      return id.concat(" (").concat(String.valueOf(version).concat(")"));
   }

   private SupportModeData createSupportModeDataItem(IbdAssistMode assistMode, String tableText, ReportData reportData) {
      int numberOfSupportModesAdjusted = 0;
      boolean userAdjusted = assistMode.getUserAdjusted();
      String shortName = assistMode.getShortName();
      if (userAdjusted) {
         shortName = shortName.concat("*");
         numberOfSupportModesAdjusted++;
      }

      if (numberOfSupportModesAdjusted > 0) {
         reportData.getSupportModeReportData().setSupportModeModifiedText(this.sharedTextProperties.supportModeModified().get());
      }

      return new SupportModeData(tableText, shortName, assistMode.getLongName(), this.concatIdAndVersion(assistMode.getId(), assistMode.getVersion()));
   }

   protected void createEbikeGeneralStatistics(ReportData reportData, boolean isDealerReport) {
      if (isDealerReport) {
         reportData.setStatisticsTitle(this.rideStatisticsTableTexts.header().get());
      } else {
         reportData.setStatisticsTitle(this.componentTestTextsProvider.eBikeStatisticTitle());
      }

      reportData.setStatisticsTotalKmLabel(this.rideStatisticsTableTexts.distance().get());
      reportData.setStatisticsTotalKm(this.supportModeWrapper.rideStatisticsTableProperty().distanceTotalProperty().getValueSafe());
      reportData.setStatisticsTotalEnergyLabel(this.rideStatisticsTableTexts.energy().get());
      reportData.setStatisticsTotalEnergy(this.supportModeWrapper.rideStatisticsTableProperty().energyTotalProperty().getValueSafe());
      reportData.setStatisticsEnergyWithoutMotorLabel(this.rideStatisticsTableTexts.energyWithoutDriveUnit().get());
      reportData.setStatisticsEnergyWithoutMotor(this.supportModeWrapper.rideStatisticsTableProperty().energyWithoutMotorProperty().getValueSafe());
      reportData.setStatisticsAverageRiderCadenceLabel(this.rideStatisticsTableTexts.averageRiderCadence().get());
      reportData.setStatisticsAverageRiderCadence(this.supportModeWrapper.rideStatisticsTableProperty().averageRiderCadenceProperty().getValueSafe());
      reportData.setStatisticsEnergyWithMotorLabel(this.rideStatisticsTableTexts.energyWithDriveUnit().get());
      reportData.setStatisticsEnergyWithMotor(this.supportModeWrapper.rideStatisticsTableProperty().energyWithMotorProperty().getValueSafe());
   }

   private void updateCompanyLogo() {
      this.uiParticipantMixin.getBus().rpcSync(IbdLogo.INSTANCE, null).handle(this::logLogoPathErrorAsWarning, this::setLogo);
   }

   private void logLogoPathErrorAsWarning(ErrorResult errorResult) {
      LOGGER.warn("Failed to receive location of company logo: '{}'", errorResult);
   }

   private void setLogo(Path path) {
      this.companyLogoImage = this.loadCompanyLogoImage(path);
   }

   protected Image loadCompanyLogoImage(Path path) {
      Image image = null;
      if (this.files.exists(path, LinkOption.NOFOLLOW_LINKS)) {
         try {
            LOGGER.debug("Load company logo from '{}'", path);
            image = this.imageFactory.create(path.toUri().toURL().toString(), 300.0, 300.0, true, false);
         } catch (MalformedURLException ex) {
            LOGGER.warn("Loading Logo failed.", ex);
         }
      }

      return image;
   }

   protected void addDealerData(PostalInformationReportData reportData) {
      Context currentContext = this.systemStateService.getCurrentContextNow();
      if (currentContext == Context.IBD) {
         this.postalInformationReportCollector.setDealerProfileAndAddress(reportData);
         this.postalInformationReportCollector.setHeader(reportData, true);
         this.postalInformationReportCollector.setContactInfoLabels(reportData);
         this.updateCompanyLogo();
         if (this.companyLogoImage != null) {
            reportData.setImage(this.converter.createBase64String(this.bdSwingFXUtils.fromFXImage(this.companyLogoImage, null)));
         } else {
            reportData.setImage(null);
         }
      } else {
         LOGGER.info("Do not fill in values as current context is {}", currentContext);
      }
   }

   protected void createEbikeInformationMap(ReportData reportData, Boolean isCustomerReport) {
      reportData.setEbikeInformationHeader(this.reportGeneratorSharedSystemTexts.eBikeInformation().get());
      EBikeInformationReportDataGenerator eBikeInformationReportGenerator = new EBikeInformationReportDataGenerator();
      eBikeInformationReportGenerator.createEBikeInformationForReport(reportData, this.getDataWrapper(), this.getCurrentRole(), isCustomerReport);
   }

   protected RoleType getCurrentRole() {
      return this.uiParticipantMixin.getBus().read(CurrentRole.INSTANCE);
   }

   public BdDetailDataWrapper getDataWrapper() {
      return this.dataWrapperProvider.get();
   }

   protected HtmlChartData createSupportModeWrapperChartData() {
      if (this.supportModeChart != null) {
         this.supportModeChart.cleanUp();
      }

      this.supportModeChart = new SupportModeChartWithLegend(this.supportModeWrapper.rideStatisticsChartProperty(), this.supportModeChartLegendTexts);
      return this.converter.getChartData(this.supportModeChart, 10);
   }

   public void setSupportModeWrapper(BdSupportModeWrapper supportModeWrapper) {
      this.supportModeWrapper = supportModeWrapper;
   }

   protected BdSupportModeWrapper getSupportModeWrapper() {
      return this.supportModeWrapper;
   }

   protected void unloadSupportModeWrapper() {
      if (this.supportModeWrapper != null) {
         this.supportModeWrapper.unload();
      }
   }

   protected void loadSupportModeWrapper() {
      if (this.supportModeWrapper != null) {
         this.supportModeWrapper.load();
      }
   }
}
