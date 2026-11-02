package com.bosch.ebike.diagnostic.bdp.ui.common.control.problem.common;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.Issue;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.google.inject.Inject;
import java.util.List;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

public abstract class AbstractProblemViewModel implements BdViewModel {
   private final ProblemDetailsProperty problemDetailsProperty = new ProblemDetailsProperty();
   private final BooleanProperty deletableIssueExistsProperty = new SimpleBooleanProperty(false);
   private final SharedProperties.TxtProperties textProperties;
   @Inject
   protected UiParticipantMixin uiParticipantMixin;
   @Inject
   protected ProblemModel model;
   private final BooleanProperty lastOccurrenceVisible = new SimpleBooleanProperty(true);

   @Inject
   protected AbstractProblemViewModel(BdPropertiesFactory propertiesFactory) {
      this.textProperties = propertiesFactory.createTextProperties(SharedProperties.TxtProperties.class);
      this.problemDetailsProperty().isAllowedToDeleteIssueProperty().set(this::isAllowedToDeleteIssue);
      this.bindDeletableIssueExistsProperty();
   }

   @Override
   public void load() {
      BdViewModel.super.load();
      this.model.startSubscriptions();
   }

   @Override
   public void unload() {
      BdViewModel.super.unload();
      this.model.stopSubscriptions();
   }

   private void bindDeletableIssueExistsProperty() {
      ListenerHandle.createReadableFor(this.problemDetailsProperty().errorList(), this::updateDeletableIssuesExistProperty).subscribe();
   }

   public StringBinding headerOfIssuesTable() {
      return this.textProperties().diagnostic();
   }

   private void updateDeletableIssuesExistProperty() {
      boolean doEnableButton = this.problemDetailsProperty().errorList().stream().anyMatch(Issue::isAllowedToDelete);
      this.deletableIssueExistsProperty.setValue(doEnableButton);
   }

   public ProblemDetailsProperty problemDetailsProperty() {
      return this.problemDetailsProperty;
   }

   public SharedProperties.TxtProperties textProperties() {
      return this.textProperties;
   }

   public boolean isAllowedToDeleteIssue(Issue<?> issue) {
      return issue != null && issue.isAllowedToDelete();
   }

   public void deleteAllIssuesHandler(Runnable onSuccess, Runnable onError) {
      List<Issue<?>> issues = List.copyOf(this.problemDetailsProperty().errorList());
      this.deleteIssues(issues, onSuccess, onError);
   }

   public abstract void deleteIssues(List<Issue<?>> issues, Runnable onSuccess, Runnable onError);

   public BooleanProperty deletableIssueExistsProperty() {
      return this.deletableIssueExistsProperty;
   }

   public BooleanBinding deleteIssuesButtonVisibilityBinding() {
      return this.model.getDeleteIssuesButtonVisibilityBinding();
   }

   public BooleanProperty lastOccurrenceVisibleProperty() {
      return this.lastOccurrenceVisible;
   }

   public boolean isIssueTypeVisible() {
      return !this.model.isBes2Issue();
   }
}
