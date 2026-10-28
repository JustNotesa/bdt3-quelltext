package com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentStateWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.componenttile.ComponentTileTexts;
import javafx.beans.binding.StringBinding;

public class ComponentStateTextWrapper {
   private ComponentTileTexts componentTileTexts;

   public ComponentStateTextWrapper(ComponentTileTexts componentTileTexts) {
      this.componentTileTexts = componentTileTexts;
   }

   public StringBinding stateToTextBinding(ComponentStateWrapper stateWrapper) {
      if (stateWrapper.hasRuntimeState()) {
         return switch (stateWrapper.getComponentRuntimeState()) {
            case MISSING -> this.componentTileTexts.missing();
            case RECALLED -> this.componentTileTexts.recalled();
            case STOLEN -> this.componentTileTexts.stolen();
            case DEACTIVATED -> this.componentTileTexts.deactivated();
            case ID_CONFLICT -> this.componentTileTexts.idConflict();
            case LOCKED -> this.componentTileTexts.locked();
            case MANIPULATED -> this.componentTileTexts.manipulated();
            case UNPROGRAMMED -> this.componentTileTexts.unprogrammed();
            case NOT_CONFIGURED -> this.componentTileTexts.notConfigured();
            case SAMPLE_SW -> this.componentTileTexts.sampleSoftware();
            case SAMPLE_HW -> this.componentTileTexts.sampleHardware();
            case NOT_ACTIVATED -> this.componentTileTexts.notActivated();
            case FLIGHT_MODE -> this.componentTileTexts.flightMode();
            case NONE -> null;
         };
      } else if (stateWrapper.hasTestState()) {
         return switch (stateWrapper.getComponentTestState()) {
            case TESTS_COMPLETE -> this.componentTileTexts.testCompleted();
            case NOT_TESTED -> this.componentTileTexts.notTested();
            case TEST_RUNNING -> this.componentTileTexts.testRunning();
         };
      } else {
         return null;
      }
   }
}
