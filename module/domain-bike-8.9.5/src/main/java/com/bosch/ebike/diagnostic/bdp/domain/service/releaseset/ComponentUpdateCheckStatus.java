package com.bosch.ebike.diagnostic.bdp.domain.service.releaseset;

public enum ComponentUpdateCheckStatus {
   PENDING,
   NO_BIKE_CONNECTED,
   COLLECTING_BIKE_DATA,
   NOT_IN_DIAGNOSIS_MODE,
   NOT_LOGGED_IN,
   CHECKING_FOR_UPDATES,
   INCOMPATIBLE_BIKE,
   UPDATE_CHECK_FAILED,
   UPDATE_CHECK_FINISHED;
}
