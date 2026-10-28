package com.bosch.ebike.diagnostic.bdp.ui.bct.control.bct;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconViewProperty;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.property.BdLabelProperty;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.base.ui.util.BindingUtils;
import com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctBbpModel;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.BctDomainElementMapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.polygon.BdTilePolygonProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctBatterySpecialState;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainType;
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus;
import java.util.Optional;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.ObjectBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.scene.image.Image;
import javax.inject.Inject;
import kotlin.Pair;

public abstract class AbstractBctTileViewModel implements BdViewModel {
   private final BooleanProperty componentStateVisibility = new SimpleBooleanProperty();
   private final BooleanProperty isInactiveProperty = new SimpleBooleanProperty(false);
   private final BooleanProperty imageVisibility = new SimpleBooleanProperty(true);
   private final StringProperty batterySpecialStateLocalization = new SimpleStringProperty();
   private final StringProperty productNameProperty = new SimpleStringProperty("");
   private final StringProperty productCodeProperty = new SimpleStringProperty("");
   private final StringProperty txtStateProperty = new SimpleStringProperty();
   private final BdLabelProperty titleProperty = new BdLabelProperty();
   private ObjectBinding<Image> imageBinding;
   private final BdTilePolygonProperty statePolygonProperty = new BdTilePolygonProperty();
   private final BdIconViewProperty icoStateProperty = new BdIconViewProperty();
   protected BctDomainElement bctDomainElement = BctDomainElement.UNKNOWN;
   @Inject
   private SharedProperties sharedProperties;
   @Inject
   protected BctDomainElementMapper bctDomainElementMapper;
   @Inject
   private BctBbpModel bctBbpModel;

   @Override
   public void init() {
      this.titleProperty.textProperty().bind(this.bctDomainElementMapper.getNameMapper().invoke(this.bctDomainElement));
      this.bindProductNameAndProductCode();
      this.imageBinding = Bindings.createObjectBinding(this::imageBind, this.bctBbpModel.getBbpTypeVariant());
      this.imageVisibility.bind(this.imageBinding.isNotNull());
      if (this.bctDomainElement == BctDomainElement.BATTERY) {
         ListenerHandle.createReadableFor(this.bctBbpModel.getSpecialState(), this::updateBatterySpecialStates).readAndSubscribe();
      }
   }

   public void updateBatterySpecialStates(BctBatterySpecialState state) {
      switch (state) {
         case STORED_DATA:
            this.statePolygonProperty.fillProperty().set(BdColor.BLUE_80.get());
            this.icoStateProperty.setIcon(BdIcon.SAVE);
            this.txtStateProperty.bind(this.sharedProperties.getTextProperty().savedData());
            this.getComponentStateVisibilityProperty().set(true);
            break;
         case LIVE_DATA:
            this.statePolygonProperty.fillProperty().set(BdColor.TRANSPARENT.get());
            this.icoStateProperty.setIcon(BdIcon.INFO_I);
            this.txtStateProperty.unbind();
            this.getComponentStateVisibilityProperty().set(false);
            break;
         case NOT_CONNECTED:
            this.statePolygonProperty.fillProperty().set(BdColor.TRANSPARENT.get());
            this.icoStateProperty.setIcon(BdIcon.DENIED);
            this.txtStateProperty.bind(this.sharedProperties.getTextProperty().noData());
            this.getComponentStateVisibilityProperty().set(true);
      }
   }

   @Override
   public void load() {
      this.bctBbpModel.startSubscriptions();
   }

   @Override
   public void unload() {
      this.bctBbpModel.stopSubscriptions();
   }

   public boolean isBctAction() {
      return this.bctDomainElement.getBctDomainType() == BctDomainType.ACTION;
   }

   private Image imageBind() {
      TYPE_VARIANT typeVariant = this.bctBbpModel.getBbpTypeVariant().get();
      return Optional.ofNullable(this.getBctDomainElement())
         .map(this.bctDomainElementMapper.getImageMapper()::invoke)
         .orElseGet(() -> typeVariant == null ? this.sharedProperties.getBatteryUnknownImage() : this.sharedProperties.typeVariantToIcon(typeVariant));
   }

   private void bindProductNameAndProductCode() {
      if (this.bctDomainElement == BctDomainElement.BATTERY || this.isBctAction()) {
         this.productNameProperty.bind(BindingUtils.defaultIfBlank(this.bctBbpModel.getBbpProductName(), ""));
         this.productCodeProperty.bind(BindingUtils.defaultIfBlank(this.bctBbpModel.getBbpProductCode(), ""));
      } else if (this.bctDomainElement == BctDomainElement.BCT) {
         String unknownName = this.sharedProperties.getTextProperty().unknownName().get();
         this.productNameProperty.bind(BindingUtils.defaultIfBlank(this.bctBbpModel.getBctProductName(), unknownName));
         this.productCodeProperty.bind(BindingUtils.defaultIfBlank(this.bctBbpModel.getBctProductCode(), unknownName));
      }
   }

   public BctDomainElement getBctDomainElement() {
      return this.bctDomainElement;
   }

   public void setBctDomainElement(BctDomainElement bctDomainElements) {
      this.bctDomainElement = bctDomainElements;
   }

   public BooleanProperty getComponentStateVisibilityProperty() {
      return this.componentStateVisibility;
   }

   public BctBatterySpecialState getBatterySpecialState() {
      return this.bctBbpModel.getSpecialState().get();
   }

   public StringProperty getBatterySpecialStateTextProperty() {
      return this.batterySpecialStateLocalization;
   }

   public BdLabelProperty getTitleProperty() {
      return this.titleProperty;
   }

   public ObjectBinding<Image> getImageBinding() {
      return this.imageBinding;
   }

   public ReadOnlyBooleanProperty imageVisibility() {
      return this.imageVisibility;
   }

   public StringProperty getProductCodeProperty() {
      return this.productCodeProperty;
   }

   public StringProperty getProductNameProperty() {
      return this.productNameProperty;
   }

   public StringProperty getSubtitleProperty() {
      return BctDomainElement.BCT == this.getBctDomainElement() ? this.getProductCodeProperty() : this.getProductNameProperty();
   }

   public BdTilePolygonProperty getStatePolygonProperty() {
      return this.statePolygonProperty;
   }

   public BdIconViewProperty getIcoStateProperty() {
      return this.icoStateProperty;
   }

   public ObjectProperty<Pair<BctOperationStatus, Boolean>> getOperationState() {
      return this.bctBbpModel.getOperationState();
   }

   public StringProperty getTxtStateProperty() {
      return this.txtStateProperty;
   }

   public BooleanProperty getIsInactiveProperty() {
      return this.isInactiveProperty;
   }
}
