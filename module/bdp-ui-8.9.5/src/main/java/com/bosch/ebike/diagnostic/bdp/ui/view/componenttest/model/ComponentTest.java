package com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.model;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import java.util.ArrayList;
import java.util.List;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class ComponentTest {
   private final TYPE componentType;
   private final TYPE_VARIANT subtypeVariant;
   private final ObservableList<ActuatorTestModel> actuatorTestModelList = FXCollections.observableList(new ArrayList<>());
   private final Component component;

   public ComponentTest(Component component, TYPE componentType, TYPE_VARIANT subtypeVariant, List<ActuatorTestModel> actuatorTestModelList) {
      this.component = component;
      this.componentType = componentType;
      this.subtypeVariant = subtypeVariant;
      this.actuatorTestModelList.setAll(actuatorTestModelList);
   }

   public Component getComponent() {
      return this.component;
   }

   public TYPE getComponentType() {
      return this.componentType;
   }

   public TYPE_VARIANT getSubtypeVariant() {
      return this.subtypeVariant;
   }

   public String getTypeVariantDisplayName() {
      return this.componentType.name();
   }

   public String getSubtypeVariantDisplayName() {
      return this.subtypeVariant.name();
   }

   public List<ActuatorTestModel> getActuatorTestModelList() {
      return this.actuatorTestModelList;
   }

   @Override
   public String toString() {
      return String.format("%s: %s (%d tests)", this.componentType, this.subtypeVariant, this.actuatorTestModelList.size());
   }
}
