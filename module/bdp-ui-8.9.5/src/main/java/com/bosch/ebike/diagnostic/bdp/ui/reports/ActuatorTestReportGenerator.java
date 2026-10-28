package com.bosch.ebike.diagnostic.bdp.ui.reports;

import com.bosch.ebike.diagnostic.base.domain.framework.util.BdFiles;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.CommonPdfReportUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.ImageFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.reports.componenttest.ComponentTestReportData;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.ComponentTestTextsProvider;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.ReportGeneratorBase;
import com.google.inject.Inject;
import java.time.ZonedDateTime;

public class ActuatorTestReportGenerator extends ReportGeneratorBase {
   @Inject
   private ComponentTestTextsProvider componentTestTextsProvider;
   @Inject
   private CommonPdfReportUtils commonPdfReportUtils;

   @Inject
   public ActuatorTestReportGenerator(UiParticipantMixin uiParticipantMixin, BdFiles files, ImageFactory imageFactory) {
      super(uiParticipantMixin, files, imageFactory);
   }

   public void addHeaderData(ComponentTestReportData data, ZonedDateTime createDate, String toolVersion) {
      data.setReportHeaderTexts(this.commonPdfReportUtils.getServiceBookReportHeaderTexts(createDate, toolVersion));
      data.setTitle(this.componentTestTextsProvider.componentTestTitle());
      data.setLabelSecondColumn(this.componentTestTextsProvider.testTableSecondColumn());
      data.setNoteLabel(this.componentTestTextsProvider.noteLabel());
   }

   public void addPostalInformation(ComponentTestReportData reportData) {
      this.addDealerData(reportData.getDealerInformation());
   }

   public String getExecutedOnValue(ZonedDateTime zonedDateTime, Long odometerValue) {
      return this.commonPdfReportUtils.createExecutedOnText(zonedDateTime, odometerValue);
   }

   public String getExecutedOnLabel() {
      return this.componentTestTextsProvider.executedOnLabel().get();
   }
}
