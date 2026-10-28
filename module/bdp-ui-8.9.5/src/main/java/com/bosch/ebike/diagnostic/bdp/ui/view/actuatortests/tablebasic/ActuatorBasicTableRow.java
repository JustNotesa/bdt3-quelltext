package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic;

import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonBase.ButtonType;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.table.cells.ButtonCellProperties;
import com.bosch.ebike.diagnostic.base.ui.control.table.cells.IconTextCellProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import java.util.Objects;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class ActuatorBasicTableRow {
   private static final Logger LOGGER = LoggerFactory.getLogger(ActuatorBasicTableRow.class);
   private static final StringBinding EMPTY_TEXT_BINDING = Bindings.createStringBinding(() -> "");
   public static final String FONT_SIZE_TEXT = "bd-font-size--16";
   public static final String FONT_SIZE_ICON = "bd-font-size--26";
   private final IconTextCellProperties firstColumnProperties = new IconTextCellProperties();
   private final StringProperty errorHintText = new SimpleStringProperty("");
   private final BooleanProperty errorHintVisible = new SimpleBooleanProperty(false);
   private final ButtonCellProperties errorHintCellProperties = new ButtonCellProperties();
   private final ObjectProperty<ActuatorBasicTableRow.TestResult> testResult = new SimpleObjectProperty<>(ActuatorBasicTableRow.TestResult.INITIAL);
   private boolean wasTestSuccessful = false;
   protected final StringProperty testResultTextStyleProperty = new SimpleStringProperty();
   protected final StringProperty testResultIconStyleProperty = new SimpleStringProperty();
   protected final StringProperty testResultTextProperty = new SimpleStringProperty();

   protected ActuatorBasicTableRow(StringBinding resultTextInitial, StringBinding resultTextOk, StringBinding resultTextError, BdPopupProvider bdPopupProvider) {
      this.errorHintCellProperties.buttonProperty().visibleProperty().bind(this.errorHintVisible);
      this.errorHintCellProperties.buttonProperty().setIcon(BdIcon.I_CIRCLE);
      this.errorHintCellProperties.buttonProperty().setType(ButtonType.TERTIARY);
      this.errorHintCellProperties.buttonProperty().setOnAction(actionEvent -> {
         BdPopupControl<Void> simpleOk = bdPopupProvider.getActuatorTestErrorHint(this.errorHintText);
         simpleOk.show();
      });
      this.errorHintCellProperties.tooltipText().bind(this.errorHintText);
      this.errorHintCellProperties.tooltipVisible().bind(this.errorHintVisible);
      this.testResult.addListener((observable, oldValue, newValue) -> {
         this.updateTestSuccessful();
         this.updateUiToTestResult();
      });
      this.testResultTextStyleProperty.bind(Bindings.createStringBinding(this::getTestResultTextStyleBind, this.testResult));
      this.testResultIconStyleProperty.bind(Bindings.createStringBinding(this::getTestResultIconStyleBind, this.testResult));
      if (Objects.isNull(resultTextInitial)) {
         resultTextInitial = EMPTY_TEXT_BINDING;
      }

      if (Objects.isNull(resultTextOk)) {
         resultTextOk = EMPTY_TEXT_BINDING;
      }

      if (Objects.isNull(resultTextError)) {
         resultTextError = EMPTY_TEXT_BINDING;
      }

      this.testResultTextProperty
         .bind(
            Bindings.when(this.testResult.isNotNull())
               .then(
                  Bindings.when(this.testResult.isEqualTo(ActuatorBasicTableRow.TestResult.INITIAL))
                     .then(resultTextInitial)
                     .otherwise(Bindings.when(this.testResult.isEqualTo(ActuatorBasicTableRow.TestResult.ERROR)).then(resultTextError).otherwise(resultTextOk))
               )
               .otherwise("")
         );
   }

   public IconTextCellProperties firstColumnProperties() {
      return this.firstColumnProperties;
   }

   public abstract Object secondColumnProperties();

   public abstract Object thirdColumnProperties();

   public StringProperty errorHintTextProperty() {
      return this.errorHintText;
   }

   public BooleanProperty errorHintVisibleProperty() {
      return this.errorHintVisible;
   }

   protected ButtonCellProperties errorHintCellProperties() {
      return this.errorHintCellProperties;
   }

   public ObjectProperty<ActuatorBasicTableRow.TestResult> testResultProperty() {
      return this.testResult;
   }

   public StringProperty getTestResultTextStyleProperty() {
      return this.testResultTextStyleProperty;
   }

   public StringProperty getTestResultIconStyleProperty() {
      return this.testResultIconStyleProperty;
   }

   public StringProperty getTestResultTextProperty() {
      return this.testResultTextProperty;
   }

   protected boolean wasTestSuccessfulBefore() {
      return this.wasTestSuccessful;
   }

   protected abstract void updateUiToTestResult();

   private void updateTestSuccessful() {
      if (!Objects.isNull(this.testResult.get())) {
         switch ((ActuatorBasicTableRow.TestResult)this.testResult.get()) {
            case INITIAL:
               this.wasTestSuccessful = false;
               break;
            case OK:
               this.wasTestSuccessful = true;
            case ERROR:
         }
      }
   }

   private String getTestResultTextStyleBind() {
      String text = "bd-font-size--16";
      if (Objects.isNull(this.testResult.get())) {
         LOGGER.warn("The testResult is null and could not get handled correctly.");
      } else {
         if (this.testResult.get().shouldTextBeItalic()) {
            text = text + ",bd-font-style--italic";
         }

         text = text + "," + this.testResult.get().getFillColor();
      }

      return text;
   }

   private String getTestResultIconStyleBind() {
      if (Objects.isNull(this.testResult.get())) {
         LOGGER.warn("The testResult is null and could not get handled correctly.");
         return "bd-font-size--26";
      } else {
         return "bd-font-size--26," + this.testResult.get().getFillColor() + "," + this.testResult.get().getIcon();
      }
   }

   public enum TestResult {
      INITIAL("bd-fill--black", BdIcon.QUESTION_FRAME.getStyleClass()),
      OK("bd-fill--light-green", BdIcon.ALERT_SUCCESS_FILLED.getStyleClass()),
      ERROR("bd-fill--red", BdIcon.ALERT_ERROR_FILLED.getStyleClass());

      private final String fillColor;
      private final String icon;

      TestResult(String fillColor, String icon) {
         this.fillColor = fillColor;
         this.icon = icon;
      }

      public String getFillColor() {
         return this.fillColor;
      }

      public String getIcon() {
         return this.icon;
      }

      public boolean shouldTextBeItalic() {
         return INITIAL.equals(this);
      }
   }
}
