package com.bosch.ebike.diagnostic.bdp.ui.bct.view.statusarea;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BctIssue;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.ComponentIssueDetails.Severity;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctBbpModel;
import com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctDomainElementSelectionHolder;
import com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctIssuesModel;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.BctOverviewTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.componenttile.ComponentTileIconsVisibility;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.componenttile.SeverityIconVisibility;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.ComponentUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.statusarea.StatusAreaTexts;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctBatterySpecialState;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement;
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ObservableBooleanValue;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Pair;

@Singleton
public class BctStatusAreaViewModel implements BdViewModel {
   private final BdButtonProperty backButtonProperty = new BdButtonProperty();
   private final List<String> styleClasses = new ArrayList<>();
   private final ObjectProperty<BctBatterySpecialState> bctBatterySpecialState = new SimpleObjectProperty<>();
   private final ObjectProperty<BctOperationStatus> operationState = new SimpleObjectProperty<>();
   private Runnable redrawRunnable = () -> {};
   @Inject
   private BctDomainElementSelectionHolder bctDomainElementSelectionHolder;
   @InjectTexts
   private BctOverviewTexts bctOverviewTexts;
   @InjectTexts
   private TxtProperties sharedTexts;
   @InjectTexts
   private StatusAreaTexts statusAreaTexts;
   @Inject
   private BctStatusAreaModel model;
   @Inject
   private BctIssuesModel bctIssuesModel;
   @Inject
   private BctBbpModel bctBbpModel;

   public BdButtonProperty getBackButtonProperty() {
      return this.backButtonProperty;
   }

   @Override
   public void init() {
      ListenerHandle.createReadableFor(this.bctBbpModel.getSpecialState(), this::redrawOnBatterySpecialStateChange).readAndSubscribe();
      ListenerHandle.createReadableFor(this.bctBbpModel.getOperationState(), this::redrawOnOperationStateChange).readAndSubscribe();
      ListenerHandle.createReadableFor(this.bctIssuesModel.getIssues(), this::evaluateStyleClassesAndRedraw).readAndSubscribe();
   }

   @Override
   public void load() {
      this.forceRedraw();
      this.model.startSubscriptions();
      this.bctBbpModel.startSubscriptions();
      this.bctIssuesModel.startSubscriptions();
   }

   @Override
   public void unload() {
      this.bctIssuesModel.stopSubscriptions();
      this.model.stopSubscriptions();
      this.bctBbpModel.stopSubscriptions();
   }

   void setSelectedComponent(BctDomainElement selectedComponent) {
      this.bctDomainElementSelectionHolder.selectedBctDomainElement.set(selectedComponent);
      this.bctIssuesModel.loadIssues();
   }

   private void forceRedraw() {
      this.redrawRunnable.run();
   }

   public SimpleObjectProperty<BctDomainElement> selectedComponentProperty() {
      return this.bctDomainElementSelectionHolder.selectedBctDomainElement;
   }

   public TxtProperties getSharedTexts() {
      return this.sharedTexts;
   }

   public BctOverviewTexts getBctOverviewTexts() {
      return this.bctOverviewTexts;
   }

   public StatusAreaTexts getStatusAreaTexts() {
      return this.statusAreaTexts;
   }

   public StringProperty getBbpProductCode() {
      return this.model.getBbpProductName();
   }

   BctBatterySpecialState getBatterySpecialStates() {
      return this.bctBatterySpecialState.get();
   }

   public BctOperationStatus getOperationState() {
      return this.operationState.get();
   }

   List<String> getStateIconStyleClasses() {
      return this.styleClasses;
   }

   void evaluateStyleClassesAndRedraw(List<BctIssue> componentIssues) {
      this.evaluateStyleClasses(componentIssues);
      this.forceRedraw();
   }

   private void evaluateStyleClasses(List<BctIssue> componentIssues) {
      ArrayList<String> addedClasses = new ArrayList<>();
      BiConsumer<ObservableBooleanValue, String> styles = (obs, clazz) -> {
         if (obs.get()) {
            addedClasses.add(clazz);
         }
      };
      Severity worstIssueSeverity = ComponentUtils.evaluateWorstIssueSeverity(componentIssues);
      ComponentTileIconsVisibility componentTileIconsVisibility = new ComponentTileIconsVisibility();
      componentTileIconsVisibility.setIconVisibilities(worstIssueSeverity, null);
      SeverityIconVisibility severityIconVisibility = componentTileIconsVisibility.getSeverityIconVisibility();
      styles.accept(componentTileIconsVisibility.getOkIconVisible(), "navigation-tile-state-ok");
      styles.accept(severityIconVisibility.getIconVisibility(Severity.CRITICAL_ERROR), "navigation-tile-state-critical");
      styles.accept(severityIconVisibility.getIconVisibility(Severity.ERROR), "navigation-tile-state-error");
      styles.accept(severityIconVisibility.getIconVisibility(Severity.WARNING), "navigation-tile-state-warning");
      styles.accept(severityIconVisibility.getIconVisibility(Severity.INFO), "navigation-tile-state-information");
      this.styleClasses.clear();
      this.styleClasses.addAll(addedClasses);
   }

   private void redrawOnBatterySpecialStateChange(BctBatterySpecialState specialState) {
      this.bctBatterySpecialState.set(specialState);
      this.forceRedraw();
   }

   private void redrawOnOperationStateChange(Pair<BctOperationStatus, Boolean> pair) {
      this.operationState.set(pair.component1());
      this.forceRedraw();
   }

   public void setOnRedraw(Runnable onRedraw) {
      this.redrawRunnable = onRedraw;
   }
}
