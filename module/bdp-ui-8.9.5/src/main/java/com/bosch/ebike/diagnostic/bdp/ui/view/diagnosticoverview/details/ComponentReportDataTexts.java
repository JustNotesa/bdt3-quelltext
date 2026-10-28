package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details;

import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.diagnosticoverview.details.ComponentDetailsViewTexts;
import com.bosch.ebike.diagnostic.bdp.ui.data.BikeDataI18n;
import com.google.inject.Singleton;

@Singleton
public class ComponentReportDataTexts {
   @InjectTexts
   private ComponentDetailsViewTexts componentDetailsViewTexts;
   @InjectTexts
   private SystemDetailsViewTexts systemDetailsViewTexts;
   @InjectTexts
   private BikeDataI18n.Translation configurationDetaisI18n;
   @InjectTexts
   private BikeDataI18n.TranslationStartAssistModePositionEnum translationAssistMode;

   public ComponentDetailsViewTexts componentDetailsViewTexts() {
      return this.componentDetailsViewTexts;
   }

   public SystemDetailsViewTexts systemDetailsViewTexts() {
      return this.systemDetailsViewTexts;
   }

   public BikeDataI18n.Translation configurationDetailsI18n() {
      return this.configurationDetaisI18n;
   }

   public BikeDataI18n.TranslationStartAssistModePositionEnum translationAssistMode() {
      return this.translationAssistMode;
   }
}
