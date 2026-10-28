package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.production.data;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelTextProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import com.google.inject.Inject;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class ProductionDataTileViewModel implements BdViewModel {
   private final BdLabelTextProperty batteryKeyLockNumberLabelTextProperty = new BdLabelTextProperty();
   private final BdLabelTextProperty eBikeIdLabelTextProperty = new BdLabelTextProperty();
   private final BdLabelTextProperty oemNoteLabelTextProperty = new BdLabelTextProperty();
   private final BdLabelTextProperty articleNumberValueProperty = new BdLabelTextProperty();
   private final ObservableList<String> articleNumberItems = FXCollections.observableArrayList();
   private final ProductionDataTileViewTexts textProperties;

   @Inject
   public ProductionDataTileViewModel(BdPropertiesFactory propertiesFactory) {
      this.textProperties = propertiesFactory.createTextProperties(ProductionDataTileViewTexts.class);
      this.bindTexts();
      this.articleNumberValueProperty.setBackgroundType(BdBackgroundType.SECONDARY);
   }

   private void bindTexts() {
      this.batteryKeyLockNumberLabelTextProperty.labelTextProperty().bind(this.textProperties.batteryKeyLockNumberSelectionHeading());
      this.eBikeIdLabelTextProperty.labelTextProperty().bind(this.textProperties.eBikeIdSelectionHeading());
      this.oemNoteLabelTextProperty.labelTextProperty().bind(this.textProperties.oemNoteSelectionHeading());
      this.articleNumberValueProperty.labelTextProperty().bind(this.textProperties.oemBikeModelIdHeading());
   }

   public BdLabelTextProperty batteryKeyLockNumberLabelTextProperty() {
      return this.batteryKeyLockNumberLabelTextProperty;
   }

   public BdLabelTextProperty eBikeIdLabelTextProperty() {
      return this.eBikeIdLabelTextProperty;
   }

   public BdLabelTextProperty oemNoteLabelTextProperty() {
      return this.oemNoteLabelTextProperty;
   }

   public ProductionDataTileViewTexts textProperties() {
      return this.textProperties;
   }

   public BdLabelTextProperty getArticleNumberValueProperty() {
      return this.articleNumberValueProperty;
   }

   public ObservableList<String> getArticleNumberItems() {
      return this.articleNumberItems;
   }
}
