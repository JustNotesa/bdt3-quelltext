package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.base;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.HasDirty;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData;
import javafx.beans.property.ObjectProperty;

public abstract class RootController<M extends HasDirty, W extends Wrapper<M>> extends BaseController<M, W> {
   protected RootController() {
      this.setWrapper(this.newWrapper());
   }

   protected abstract W newWrapper();

   protected abstract M newModel();

   @Override
   public void initBindings() {
      super.initBindings();
   }

   @Override
   public void save() {
      super.save();
   }

   @Override
   public W getWrapper() {
      return super.getWrapper();
   }

   @Override
   public ProductionContainerData getProductionContainer() {
      return super.getProductionContainer();
   }

   @Override
   public ObjectProperty<ProductionContainerData> productionContainerProperty() {
      return super.productionContainerProperty();
   }

   @Override
   public void setProductionContainer(ProductionContainerData productionContainer) {
      super.setProductionContainer(productionContainer);
   }

   public M extractConfiguration() {
      boolean wasDirty = this.getWrapper().getModelWrapper().isDirty();
      M model = this.newModel();
      model.setDirty(wasDirty);
      this.getWrapper().getModelWrapper().copyValuesTo(model);
      if (wasDirty) {
         this.getWrapper().makeDirty();
      }

      return model;
   }
}
