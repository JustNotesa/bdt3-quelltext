package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components;

import java.util.Objects;

public class ComponentStateWrapper {
   private ComponentRuntimeState componentRuntimeState;
   private ComponentTestState componentTestState;

   public ComponentStateWrapper(ComponentTestState componentTestState) {
      this.componentTestState = componentTestState;
   }

   public ComponentStateWrapper(ComponentRuntimeState componentRuntimeState) {
      this.componentRuntimeState = componentRuntimeState;
   }

   public ComponentRuntimeState getComponentRuntimeState() {
      return this.componentRuntimeState;
   }

   public ComponentTestState getComponentTestState() {
      return this.componentTestState;
   }

   public boolean hasRuntimeState() {
      return this.componentRuntimeState != null;
   }

   public boolean hasTestState() {
      return this.componentTestState != null;
   }

   public boolean hasState(ComponentRuntimeState otherComponentRuntimeState) {
      return otherComponentRuntimeState == this.componentRuntimeState;
   }

   public boolean hasState(ComponentTestState otherComponentTestState) {
      return otherComponentTestState == this.componentTestState;
   }

   public Enum<?> unwrapState() {
      return this.hasRuntimeState() ? this.componentRuntimeState : this.componentTestState;
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else if (o != null && this.getClass() == o.getClass()) {
         ComponentStateWrapper that = (ComponentStateWrapper)o;
         return this.unwrapState() == that.unwrapState();
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hashCode(this.unwrapState());
   }
}
