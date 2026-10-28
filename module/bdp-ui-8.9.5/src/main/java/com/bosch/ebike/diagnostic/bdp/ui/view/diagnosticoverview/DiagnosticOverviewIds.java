package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview;

import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;

public class DiagnosticOverviewIds {
   public static final String DIAGNOSTIC_OVERVIEW_VIEW = "diagnosticOverviewView";
   public static final String BOSCH_COMPONENT_TILE_PANE = "boschComponentTilePane";
   public static final String OVERVIEW_PANE = "overviewPane";
   public static final String OVERVIEW_VBOX = "overviewVBox";
   public static final String DETAILS_PANE = "detailsPane";
   public static final String COMPONENT_PANE = "componentDetails";
   public static final String BTN_CLOSE = "btnClose";
   public static final String BTN_FIRMWARE_UPDATE = "btnFirmwareUpdate";
   public static final String BTN_RESET_STATISTICS = "btnResetStatistics";
   public static final String BTN_RESET_BIKE_LOCK = "btnResetBikeLock";
   public static final String BTN_RESET_MANIPULATION = "btnResetManipulation";
   public static final String BTN_CREATE_SERVICE_CASE = "btnCreateServiceCase";
   public static final String BTN_EDIT_SERVICE_CASE = "btnEditServiceCase";
   public static final String BTN_MANAGE_BLUETOOTH_COMPONENTS = "btnManageBluetoothComponents";
   public static final String SYSTEM_OVERVIEW_TILE = "systemOverviewTile";
   public static final String COMPONENT_TILE_SIDEBAR_BASE = "componentTile-";
   public static final String COMPONENT_TILE_SIDEBAR_SYSTEM = "componentTile-SYSTEM";
   public static final String COMPONENT_TILE_SIDEBAR_BRC = "componentTile-REMOTECONTROL";
   public static final String COMPONENT_TILE_SIDEBAR_BDU = "componentTile-DRIVEUNIT";
   public static final String COMPONENT_TILE_SIDEBAR_BBP0 = "componentTile-BATTERY-0";
   public static final String COMPONENT_TILE_SIDEBAR_BBP1 = "componentTile-BATTERY-1";
   public static final String COMPONENT_TILE_SIDEBAR_BHU = "componentTile-HEADUNIT";
   public static final String COMPONENT_TILE_SIDEBAR_ABS = "componentTile-ANTILOCKBRAKESYSTEM";
   public static final String COMPONENT_TILE_SIDEBAR_BCM = "componentTile-CONNECTMODULE";
   public static final String COMPONENT_TILE_SIDEBAR_THIRD_PARTY = "componentTile-THIRD_PARTY";
   public static final String COMPONENT_TILE_SIDEBAR_BLE = "componentTile-BLE-";
   public static final String CREATE_COMPONENT_TILE = "createComponentTile";

   public String getBoschComponentTilePane() {
      return "boschComponentTilePane";
   }

   public String getOverviewPane() {
      return "overviewPane";
   }

   public String getOverviewVBox() {
      return "overviewVBox";
   }

   public String getDetailsPane() {
      return "detailsPane";
   }

   public String getComponentPane() {
      return "componentDetails";
   }

   public String getBtnClose() {
      return "btnClose";
   }

   public static String getComponentTileId(TYPE_VARIANT typeVariant) {
      return "componentTile" + switch (typeVariant.getType()) {
         case BATTERY -> "BATTERY-0";
         case DISPLAY -> "HEADUNIT";
         case BOSCH_BLE_DEVICE -> "BLE-1";
         default -> typeVariant.getType().name().replace("_", "");
      };
   }
}
