package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.DeviceIdentifier;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.textarea.BdTextAreaProperty;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ActuatorTestId;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.TestTileProperty;
import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.TestTilePropertyImageProvider;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ActuatorBasicTable;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ActuatorBasicTableRow;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ActuatorTableViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ActuatorTableViewModelImpl;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ActuatorTestBasicViewModelTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.model.ActuatorTestModel;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.google.inject.Inject;
import de.saxsys.mvvmfx.utils.commands.Action;
import de.saxsys.mvvmfx.utils.commands.Command;
import de.saxsys.mvvmfx.utils.commands.DelegateCommand;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableBooleanValue;
import javafx.beans.value.ObservableStringValue;
import javafx.collections.ListChangeListener;
import javafx.collections.ListChangeListener.Change;
import javafx.scene.Node;
import javafx.scene.image.Image;
import org.jetbrains.annotations.Nullable;

public abstract class ActuatorTestBasicViewModel<TABLE extends ActuatorBasicTable<ROW>, ROW extends ActuatorBasicTableRow> implements ActuatorTestViewModel {
   private Optional<Command> closeClicked = Optional.empty();
   private Optional<Command> buttonTestClicked = Optional.empty();
   private final ObjectProperty<Node> optionalContent = new SimpleObjectProperty<>(null);
   private StringBinding buttonText = null;
   private final StringProperty productName = new SimpleStringProperty("");
   @InjectTexts
   private ActuatorTestTexts textProperties;
   @InjectTexts
   private TestTileProperty.TestTypeVariantProperties testTypeVariantProperties;
   private final TestTileProperty.TestTypeVariant testTypeVariant;
   private final TYPE_VARIANT componentTypeVariant;
   private final ActuatorTableViewModelImpl<TABLE, ROW> tableViewModel;
   private final ActuatorTestModel actuatorTestModel;
   private Image image = null;
   private final StringBinding buttonIcon;
   private final ObservableBooleanValue startStopTestButtonDisabledBinding;
   protected final BooleanProperty someTestIsActiveProperty = new SimpleBooleanProperty(false);
   private final BooleanProperty forceDisableProperty = new SimpleBooleanProperty(false);
   private final BooleanProperty isTestEnabledProperty = new SimpleBooleanProperty(true);
   private final ObjectProperty<ActuatorTestModel.ComponentTestState> componentTestStateProperty;
   private final ChangeListener<ActuatorBasicTableRow.TestResult> testResultChangeListener;
   private final BdTextAreaProperty textAreaProperty = new BdTextAreaProperty();
   @Inject
   private BdPopupProvider popupProvider;
   @Inject
   private TestTilePropertyImageProvider testTilePropertyImageProvider;
   @Inject
   protected ParticipantMixin mixin;

   @Inject
   protected ActuatorTestBasicViewModel(
      TestTileProperty.TestTypeVariant testTypeVariant, TYPE_VARIANT componentVariant, TABLE tableData, ActuatorTestModel actuatorTestModel
   ) {
      this.testTypeVariant = testTypeVariant;
      this.componentTypeVariant = componentVariant;
      this.actuatorTestModel = actuatorTestModel;
      this.tableViewModel = new ActuatorTableViewModelImpl<>();
      this.tableViewModel.tableProperty().set(tableData);
      this.buttonIcon = Bindings.createStringBinding(this::buttonIconBind, this.tableViewModel.tableProperty().get().testIsRunningProperty());
      this.componentTestStateProperty = new SimpleObjectProperty<>(ActuatorTestModel.ComponentTestState.NOT_YET_TESTED);
      this.textAreaProperty.textProperty().set("");
      ListChangeListener<ActuatorBasicTableRow> changeListener = c -> this.tableRowsChangedUpdate(c);
      // (ListChangeListener.onChanged liefert Change<? extends ActuatorBasicTableRow>)
      this.tableViewModel.tableProperty().get().tableRows().addListener(changeListener);
      this.testResultChangeListener = (observable, oldValue, newValue) -> this.updateComponentTestStateProperty();
      this.isTestActive().addListener((observable, oldValue, newValue) -> this.updateComponentTestStateProperty());
      this.updateComponentTestStateProperty();
      this.startStopTestButtonDisabledBinding = this.isTestActive()
         .not()
         .and(this.someTestIsActiveProperty.or(this.forceDisableProperty).or(this.isTestEnabledProperty.not()));
      this.isTestEnabledProperty.bind(actuatorTestModel.isComponentConnectedProperty());
      ListenerHandle.createReadableFor(actuatorTestModel.isComponentConnectedProperty(), this::onIsConnectedChange).subscribe();
   }

   @Override
   public void load() {
      this.productName.bind(this.actuatorTestModel.productNameObservable());
   }

   @Override
   public void unload() {
      this.productName.unbind();
   }

   public abstract ActuatorTestBasicViewModelTexts getBasicTexts();

   private void tableRowsChangedUpdate(Change<? extends ActuatorBasicTableRow> c) {
      while (c.next()) {
         if (c.wasRemoved()) {
            c.getRemoved().forEach(row -> row.testResultProperty().removeListener(this.testResultChangeListener));
         }

         if (c.wasAdded()) {
            c.getAddedSubList().forEach(row -> row.testResultProperty().addListener(this.testResultChangeListener));
         }
      }
   }

   protected void updateComponentTestStateProperty() {
      this.componentTestStateProperty.set(this.calculateComponentTestState());
   }

   protected ActuatorTestModel.ComponentTestState calculateComponentTestState() {
      if (this.isTestActive().get()) {
         return ActuatorTestModel.ComponentTestState.TEST_RUNNING;
      } else if (this.getTableData().tableRows().isEmpty()) {
         return ActuatorTestModel.ComponentTestState.NOT_YET_TESTED;
      } else {
         AtomicBoolean allSuccessfull = new AtomicBoolean(true);
         AtomicBoolean oneFailed = new AtomicBoolean();
         this.getTableData().tableRows().forEach(row -> {
            ActuatorBasicTableRow.TestResult testResult = row.testResultProperty().get();
            if (testResult.equals(ActuatorBasicTableRow.TestResult.ERROR)) {
               allSuccessfull.set(false);
               oneFailed.set(true);
            } else if (testResult.equals(ActuatorBasicTableRow.TestResult.INITIAL)) {
               allSuccessfull.set(false);
            }
         });
         if (oneFailed.get()) {
            return ActuatorTestModel.ComponentTestState.TEST_FAILED;
         } else {
            return allSuccessfull.get() ? ActuatorTestModel.ComponentTestState.TEST_SUCCESSFUL : ActuatorTestModel.ComponentTestState.NOT_YET_TESTED;
         }
      }
   }

   private String buttonIconBind() {
      return this.getTableData().testIsRunningProperty().get() ? BdIcon.STOP_FRAME.name() : BdIcon.START_PLAY_FRAME.name();
   }

   @Override
   public StringBinding title() {
      return this.testTypeVariantProperties.translate(this.testTypeVariant);
   }

   @Override
   public ObservableStringValue subtitle() {
      return this.productName;
   }

   protected abstract ActuatorTestId getActuatorTestId();

   @Nullable
   protected DeviceIdentifier getDeviceId() {
      return null;
   }

   @Override
   public Image image() {
      if (Objects.isNull(this.image)) {
         this.image = this.testTilePropertyImageProvider.getActuatorTestImage(this.testTypeVariant, this.componentTypeVariant, false);
      }

      return this.image;
   }

   @Override
   public StringBinding testButtonText() {
      if (Objects.isNull(this.buttonText)) {
         this.buttonText = Bindings.when(this.getActuatorTableViewModel().tableProperty().get().testIsRunningProperty())
            .then(this.getBasicTexts().stopTest())
            .otherwise(this.getBasicTexts().startTest());
      }

      return this.buttonText;
   }

   @Override
   public StringBinding testButtonIcon() {
      return this.buttonIcon;
   }

   @Override
   public StringBinding noteTitle() {
      return this.textProperties.note();
   }

   @Override
   public StringBinding tooltipDisabledStartTestButton() {
      return !this.isTestEnabledProperty.get() ? this.textProperties.tooltipComponentNotAvailable() : this.textProperties.tooltipDisabledStartTestButton();
   }

   public StringBinding tooltipComponentNotAvailable() {
      return this.textProperties.tooltipComponentNotAvailable();
   }

   @Override
   public void setOnCloseAction(Action closeAction) {
      this.closeClicked = Optional.of(new DelegateCommand(() -> closeAction));
   }

   @Override
   public void setOnTestButtonAction(Action buttonAction) {
      this.buttonTestClicked = Optional.of(new DelegateCommand(() -> buttonAction));
   }

   @Override
   public BdTextAreaProperty note() {
      return this.textAreaProperty;
   }

   @Override
   public void onClose() {
      this.closeClicked.ifPresent(Command::execute);
   }

   @Override
   public void onTest() {
      this.getTableData().testIsRunningProperty().set(!this.getTableData().testIsRunningProperty().getValue());
      if (this.getTableData().testIsRunningProperty().get()) {
         this.getTableData().tableRows().forEach(row -> row.testResultProperty().set(ActuatorBasicTableRow.TestResult.INITIAL));
      }

      this.buttonTestClicked.ifPresent(Command::execute);
   }

   @Override
   public ActuatorTableViewModel getActuatorTableViewModel() {
      return this.tableViewModel;
   }

   public TABLE getTableData() {
      return this.tableViewModel.tableProperty().get();
   }

   @Override
   public ObservableBooleanValue startStopTestButtonDisabledProperty() {
      return this.startStopTestButtonDisabledBinding;
   }

   @Override
   public BooleanProperty someTestIsActiveProperty() {
      return this.someTestIsActiveProperty;
   }

   @Override
   public ReadOnlyBooleanProperty isTestActive() {
      return this.tableViewModel.tableProperty().get().testIsRunningProperty();
   }

   protected TYPE_VARIANT getComponentTypeVariant() {
      return this.componentTypeVariant;
   }

   @Override
   public ObjectProperty<Node> nodeBetweenTestButtonAndTable() {
      return this.optionalContent;
   }

   @Override
   public ObjectProperty<ActuatorTestModel.ComponentTestState> getComponentTestStateProperty() {
      return this.componentTestStateProperty;
   }

   @Override
   public void showGeneralWarningTestCouldNotStarted() {
      BdPopupControl<Void> popup = this.createErrorPopupWithoutTextBindings();
      popup.show();
   }

   private BdPopupControl<Void> createErrorPopupWithoutTextBindings() {
      return this.popupProvider.getActuatorTestExecutionError();
   }

   public BooleanProperty forceDisableProperty() {
      return this.forceDisableProperty;
   }

   @Override
   public ReadOnlyBooleanProperty isTestEnabledProperty() {
      return this.isTestEnabledProperty;
   }

   private void onIsConnectedChange(boolean newValue) {
      if (!newValue && this.isTestActive().get()) {
         this.onTest();
      }
   }
}
