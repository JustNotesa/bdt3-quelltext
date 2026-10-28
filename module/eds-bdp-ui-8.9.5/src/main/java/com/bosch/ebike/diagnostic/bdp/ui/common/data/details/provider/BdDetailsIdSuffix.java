package com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider;

public class BdDetailsIdSuffix {
   public static final BdDetailsIdSuffix EMPTY = new BdDetailsIdSuffix("");
   public static final BdDetailsIdSuffix HIGH_POWER_PORT_ACTIVE = new BdDetailsIdSuffix("HighActive");
   public static final BdDetailsIdSuffix LOW_POWER_PORT_ACTIVE = new BdDetailsIdSuffix("LowActive");
   public static final BdDetailsIdSuffix HIGH_POWER_PORT_CONFIGURABLE = new BdDetailsIdSuffix("HighConfigurable");
   public static final BdDetailsIdSuffix LOW_POWER_PORT_CONFIGURABLE = new BdDetailsIdSuffix("LowConfigurable");
   public static final BdDetailsIdSuffix MULTI_PURPOSE_PORT_CONFIGURABLE = new BdDetailsIdSuffix("MppConfigurable");
   public static final BdDetailsIdSuffix CONFIG_NAME = new BdDetailsIdSuffix("ConfigName");
   public static final BdDetailsIdSuffix CONFIG_ID = new BdDetailsIdSuffix("ConfigId");
   public static final BdDetailsIdSuffix IS_LOCK_FEATURE_ENABLED = new BdDetailsIdSuffix("LockFeatureEnabled");
   public static final BdDetailsIdSuffix LOCK_NONCE_VALUE = new BdDetailsIdSuffix("NonceValue");
   public static final BdDetailsIdSuffix MOTION_ALARM = new BdDetailsIdSuffix("MotionAlarm");
   public static final BdDetailsIdSuffix SIGNIFICANT_MOTION_ALARM = new BdDetailsIdSuffix("SignificantMotionAlarm");
   public static final BdDetailsIdSuffix WALK_ASSIST_CONFIGURABLE = new BdDetailsIdSuffix("WalkAssistConfigurable");
   public static final BdDetailsIdSuffix WALK_ASSIST_ENABLED = new BdDetailsIdSuffix("WalkAssistEnabled");
   private final String value;

   private BdDetailsIdSuffix(String value) {
      this.value = value;
   }

   public String getValue() {
      return this.value;
   }
}
