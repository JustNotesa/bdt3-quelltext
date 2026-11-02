package com.bosch.ebike.diagnostic.bdp.ui.bct.view.componentpanel;

import com.bosch.ebike.diagnostic.bdp.ui.bct.control.bct.AbstractBctTileViewModel;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctAction;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement;
import com.bosch.ebike.diagnostic.domain.bct.api.mapper.BctDomainElementToBctActionMapper;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BctComponentTileViewModel extends AbstractBctTileViewModel {
   protected static final Logger LOGGER = LoggerFactory.getLogger(BctComponentTileViewModel.class);
   private final BctComponentTileModel bctComponentTileModel;
   private final BooleanProperty descriptionVisibility;
   private final BooleanProperty bctActionBoxVisibility;
   private final StringProperty bctActionButtonText;

   @Inject
   private BctComponentTileViewModel(@Assisted BctDomainElement bctDomainElement, BctComponentTileModel.Provider bctComponentTileModelProvider) {
      this.bctDomainElement = bctDomainElement;
      this.bctComponentTileModel = bctComponentTileModelProvider.get();
      this.descriptionVisibility = new SimpleBooleanProperty(false);
      this.bctActionBoxVisibility = new SimpleBooleanProperty(false);
      this.bctActionButtonText = new SimpleStringProperty();
   }

   @Override
   public void init() {
      super.init();
      if (this.isBctAction()) {
         this.initBctAction();
      }
   }

   @Override
   public void load() {
      super.load();
      if (this.isBctAction()) {
         this.bctComponentTileModel.startSubscriptions();
      }
   }

   @Override
   public void unload() {
      super.unload();
      if (this.isBctAction()) {
         this.bctComponentTileModel.stopSubscriptions();
      }
   }

   private void initBctAction() {
      BctAction bctAction = BctDomainElementToBctActionMapper.INSTANCE.invoke(this.getBctDomainElement());
      this.descriptionVisibility.set(true);
      this.bctActionBoxVisibility.set(true);
      this.bctActionButtonText.bind(this.bctDomainElementMapper.getBctActionStringBindingMapper().button(bctAction));
   }

   public void startBctAction() {
      BctAction bctAction = BctDomainElementToBctActionMapper.INSTANCE.invoke(this.getBctDomainElement());
      this.bctComponentTileModel.checkSavedDataAndStartBctAction(bctAction);
   }

   public BooleanProperty getDescriptionVisibility() {
      return this.descriptionVisibility;
   }

   public BooleanProperty getBctActionBoxVisibility() {
      return this.bctActionBoxVisibility;
   }

   public StringProperty getBctActionButtonText() {
      return this.bctActionButtonText;
   }

   public StringBinding getBctActionDescription() {
      BctAction bctAction = BctDomainElementToBctActionMapper.INSTANCE.invoke(this.getBctDomainElement());
      return this.bctDomainElementMapper.getBctActionStringBindingMapper().description(bctAction);
   }

   public interface Provider {
      BctComponentTileViewModel get(BctDomainElement bctDomainElement);
   }
}
