package com.bosch.ebike.diagnostic.bdp.ui.view.remoteconfigurationchange.ticketinformation;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.textarea.BdTextAreaProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.google.inject.Inject;
import java.time.ZonedDateTime;
import java.time.format.FormatStyle;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyStringProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class RequestDetailsTileViewModel implements BdViewModel {
   private final ObjectProperty<ZonedDateTime> dateProperty = new SimpleObjectProperty<>();
   private final StringProperty dateStringProperty = new SimpleStringProperty();
   private final BdTextAreaProperty detailsTextAreaProperty = new BdTextAreaProperty();
   private final StringProperty detailsTextAreaTextProperty = new SimpleStringProperty();
   private final RequestDetailsTileViewTexts textProperties;

   @Inject
   private RequestDetailsTileViewModel(BdPropertiesFactory propertiesFactory, BdFormatter formatter) {
      this.textProperties = propertiesFactory.createTextProperties(RequestDetailsTileViewTexts.class);
      this.initControls();
      this.dateProperty.addListener((observable, oldValue, newValue) -> this.dateStringProperty.bind(formatter.localizeDate(newValue, FormatStyle.SHORT)));
   }

   private void initControls() {
      this.detailsTextAreaProperty.editableProperty().set(false);
   }

   public RequestDetailsTileViewTexts textProperties() {
      return this.textProperties;
   }

   public ObjectProperty<ZonedDateTime> dateProperty() {
      return this.dateProperty;
   }

   public ReadOnlyStringProperty dateStringProperty() {
      return this.dateStringProperty;
   }

   public BdTextAreaProperty detailsTextAreaProperty() {
      return this.detailsTextAreaProperty;
   }

   public StringProperty detailsTextAreaTextProperty() {
      return this.detailsTextAreaTextProperty;
   }
}
