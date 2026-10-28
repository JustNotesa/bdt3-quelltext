package com.bosch.ebike.diagnostic.bdp.ui.reports;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.PostalInformationReportCollector;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata.EBikeInformationReportData;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.ComponentTestTextsProvider;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration;
import com.bosch.ebike.diagnostic.service.GenerationService;
import com.google.common.base.Strings;
import com.google.inject.Inject;
import java.util.LinkedHashMap;
import java.util.Objects;

public class EBikeInformationReportCollector {
   public static final String BLANK = " ";
   @Inject
   BikeDataCollector bikeDataCollector;
   @Inject
   ComponentTestTextsProvider componentTestTextsProvider;
   @Inject
   PostalInformationReportCollector postalInformationReportCollector;
   @Inject
   private ParticipantMixin mixin;
   @Inject
   private GenerationService generationService;

   public EBikeInformationReportData getEBikeInformation(String oemBikeId, String brandName, String systemId) {
      EBikeInformationReportData eBikeInformationReportData = new EBikeInformationReportData();
      LinkedHashMap<String, String> eBikeInformationMap = new LinkedHashMap<>();
      eBikeInformationMap.put(this.componentTestTextsProvider.oemBikeID(), this.orElseNotAvailable(oemBikeId));
      eBikeInformationMap.put(this.componentTestTextsProvider.oemBrandIdentifier(), this.orElseNotAvailable(brandName));
      eBikeInformationMap.put(this.componentTestTextsProvider.systemID(), this.orElseNotAvailable(systemId));
      eBikeInformationReportData.setEBikeInformationsMap(eBikeInformationMap);
      eBikeInformationReportData.setEBikeInformationHeader(this.componentTestTextsProvider.ebikeInfoHeader());
      return eBikeInformationReportData;
   }

   private String orElseNotAvailable(String s) {
      return Strings.isNullOrEmpty(s) ? this.componentTestTextsProvider.notAvailable() : s;
   }

   public EBikeInformationReportData getEBikeInformationFromBikeDataCollector() {
      EBikeInformationReportData reportData = new EBikeInformationReportData();
      LinkedHashMap<String, String> eBikeInformationMap = new LinkedHashMap<>();
      String oemBikeId = Objects.requireNonNullElse(this.bikeDataCollector.getLastOemBikeId(), " ");
      eBikeInformationMap.put(this.componentTestTextsProvider.oemBikeID(), oemBikeId);
      if (this.generationService.getGeneration().getValue() == BikeGeneration.BES3) {
         String brandName = Objects.requireNonNullElse(this.bikeDataCollector.getLastBrandName(), " ");
         String systemId = Objects.requireNonNullElse(this.bikeDataCollector.getLastSystemIdAsString(), " ");
         eBikeInformationMap.put(this.componentTestTextsProvider.oemBrandIdentifier(), brandName);
         eBikeInformationMap.put(this.componentTestTextsProvider.systemID(), systemId);
      }

      reportData.setEBikeInformationsMap(eBikeInformationMap);
      reportData.setEBikeInformationHeader(this.componentTestTextsProvider.ebikeInfoHeader());
      return reportData;
   }

   public Long getOdometerValue() {
      return this.mixin.getBus().read(DriveUnit.INSTANCE.getDataPoints().getOdometer());
   }
}
