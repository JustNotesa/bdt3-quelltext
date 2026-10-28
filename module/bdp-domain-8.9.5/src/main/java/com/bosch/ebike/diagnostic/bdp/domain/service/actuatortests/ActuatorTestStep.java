package com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests;

import java.util.Objects;

public class ActuatorTestStep {
   private final ActuatorTestStepId id;

   public ActuatorTestStep(ActuatorTestStepId stepId) {
      this.id = stepId;
   }

   public ActuatorTestStepId getId() {
      return this.id;
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else if (o != null && this.getClass() == o.getClass()) {
         ActuatorTestStep that = (ActuatorTestStep)o;
         return Objects.equals(this.id, that.id);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.id);
   }
}
