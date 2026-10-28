package com.bosch.ebike.diagnostic.bdp.ui.common.control.problem.common;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.Issue;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.ModuleId;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.google.inject.Inject;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.FormatStyle;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class ProblemDiagnosticDetailViewModel extends BdModuleViewModel {
   public static final Instant YEAR_2000 = Instant.ofEpochSecond(946684800L);
   public static final String ISSUE_TIMESTAMP_TOO_OLD_TEXT = "-";
   private final BdFormatter formatter;
   private final BdPropertiesFactory propertiesFactory;
   private SharedProperties.TxtProperties translation;
   private final StringProperty description = new SimpleStringProperty();
   private final StringProperty occurenceCount = new SimpleStringProperty();
   private final StringProperty lastOccurence = new SimpleStringProperty();
   private final StringProperty measures = new SimpleStringProperty();
   private final BooleanProperty isAllowedToDelete = new SimpleBooleanProperty(true);
   private final BooleanProperty lastOccurrenceVisible = new SimpleBooleanProperty(true);
   private final BooleanProperty detailsVisible = new SimpleBooleanProperty(true);

   @Inject
   ProblemDiagnosticDetailViewModel(BdPropertiesFactory propertiesFactory, Bus bus, UIExecutor uiExecutor, BdFormatter formatter) {
      super(bus, uiExecutor, ModuleId.PROBLEM_DIAGNOSTIC_DETAIL);
      this.propertiesFactory = propertiesFactory;
      this.formatter = formatter;
   }

   @Override
   public void init() {
      super.init();
      this.translation = this.propertiesFactory.createTextProperties(SharedProperties.TxtProperties.class);
   }

   public StringBinding descriptionLabelProperty() {
      return this.translation.description();
   }

   public StringProperty descriptionProperty() {
      return this.description;
   }

   public StringBinding occurenceCountLabelProperty() {
      return this.translation.occurrencePossibilityLabel();
   }

   public StringProperty occurenceCountProperty() {
      return this.occurenceCount;
   }

   public StringBinding lastOccurrenceLabelProperty() {
      return this.translation.lastOccurrenceLabel();
   }

   public StringProperty lastOccurenceProperty() {
      return this.lastOccurence;
   }

   public StringBinding measuresLabelProperty() {
      return this.translation.suggestedSolutionsAndActions();
   }

   public StringBinding cannotDeleteHintLabelProperty() {
      return this.translation.deleteNotPossible();
   }

   public StringProperty measuresProperty() {
      return this.measures;
   }

   public BooleanProperty isAllowedToDeleteProperty() {
      return this.isAllowedToDelete;
   }

   public BooleanProperty lastOccurrenceVisibleProperty() {
      return this.lastOccurrenceVisible;
   }

   public BooleanProperty detailsVisibleProperty() {
      return this.detailsVisible;
   }

   public void setIssue(Issue<?> issue) {
      if (this.isUnknownIssue(issue)) {
         this.description.set(this.translation.unknownErrorDescription().getValue());
         this.measures.set(this.translation.noMeasuresAvailable().getValue());
         this.occurenceCount.set(String.valueOf(issue.getNoOccurrences()));
      } else {
         this.description.set(issue.getDescription());
         this.measures.set(issue.getMeasures());
         this.occurenceCount.set(String.valueOf(issue.getNoOccurrences()));
      }

      this.isAllowedToDeleteProperty().setValue(Boolean.TRUE.equals(issue.isAllowedToDelete()));
      if (issue.getLastOccurrence() != null && !issue.getLastOccurrence().isBefore(YEAR_2000)) {
         Instant instant = issue.getLastOccurrence();
         ZonedDateTime dateTime = ZonedDateTime.ofInstant(instant, ZoneId.systemDefault());
         StringBinding stringBinding = this.formatter.localizeDateAndTime(dateTime, FormatStyle.SHORT);
         this.lastOccurence.unbind();
         this.lastOccurence.bind(stringBinding);
      } else {
         this.lastOccurence.unbind();
         this.lastOccurence.set("-");
      }
   }

   private boolean isUnknownIssue(Issue<?> issue) {
      return "-".equals(issue.getDescription());
   }
}
