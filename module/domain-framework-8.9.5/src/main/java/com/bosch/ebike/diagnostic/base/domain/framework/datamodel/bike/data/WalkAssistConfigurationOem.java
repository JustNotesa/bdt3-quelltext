package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data;

public class WalkAssistConfigurationOem {
   private com.bosch.ebike.bes3.messagebus.WalkAssistConfiguration walkAssistConfiguration;
   private Boolean isEditableByUserIbd;

   public WalkAssistConfigurationOem(com.bosch.ebike.bes3.messagebus.WalkAssistConfiguration walkAssistConfiguration, boolean isEditableByUserIbd) {
      this.walkAssistConfiguration = walkAssistConfiguration;
      this.isEditableByUserIbd = isEditableByUserIbd;
   }

   public com.bosch.ebike.bes3.messagebus.WalkAssistConfiguration getWalkAssistConfiguration() {
      return this.walkAssistConfiguration;
   }

   public Boolean isEditableByUserIbd() {
      return this.isEditableByUserIbd;
   }
}
