package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.manufacturelog;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum BikeComponent {
   @JsonProperty
   REMOTE_CONTROL,
   @JsonProperty
   DRIVE_UNIT,
   @JsonProperty
   BATTERY_1,
   @JsonProperty
   BATTERY_2,
   @JsonProperty
   BATTERY_3,
   @JsonProperty
   DISPLAY,
   @JsonProperty
   ANTI_LOCK_BRAKE_SYSTEM,
   @JsonProperty
   CONNECT_MODULE;
}
