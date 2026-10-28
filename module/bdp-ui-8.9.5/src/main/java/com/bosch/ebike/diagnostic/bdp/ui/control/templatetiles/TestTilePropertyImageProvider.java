package com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles;

import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.ActuatorTestImages;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.google.inject.Inject;
import java.util.List;
import javafx.scene.image.Image;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TestTilePropertyImageProvider {
   private static final Logger LOGGER = LoggerFactory.getLogger(TestTilePropertyImageProvider.class);
   private ActuatorTestImages actuatorTestImages;

   @Inject
   public TestTilePropertyImageProvider(SharedProperties sharedProperties) {
      this.actuatorTestImages = sharedProperties.getActuatorTestImages();
   }

   public Image getActuatorTestImage(@Nullable TestTileProperty.TestTypeVariant testTypeVariant, @Nullable TYPE_VARIANT componentTypeVariant, boolean lowRes) {
      return new Image(this.getActuatorTestImageUrl(testTypeVariant, componentTypeVariant, lowRes));
   }

   public String getActuatorTestImageUrl(
      @Nullable TestTileProperty.TestTypeVariant testTypeVariant, @Nullable TYPE_VARIANT componentTypeVariant, boolean lowRes
   ) {
      if (componentTypeVariant != null && testTypeVariant != null) {
         switch (testTypeVariant) {
            case LED:
               if (TYPE_VARIANT.REMOTE_CONTROL_BRC3100.equals(componentTypeVariant)) {
                  return lowRes ? this.actuatorTestImages.brc3100Led120() : this.actuatorTestImages.brc3100Led320();
               }

               if (TYPE.REMOTE_CONTROL.equals(componentTypeVariant.getType())) {
                  return lowRes ? this.actuatorTestImages.brcLed120() : this.actuatorTestImages.brcLed320();
               }

               if (TYPE.BATTERY.equals(componentTypeVariant.getType())) {
                  if (List.of(
                        TYPE_VARIANT.BATTERY_POWER_PACK_400_FRAME_BBP354X,
                        TYPE_VARIANT.BATTERY_POWER_PACK_500_FRAME_BBP355X,
                        TYPE_VARIANT.BATTERY_POWER_PACK_600_FRAME_BBP356X,
                        TYPE_VARIANT.BATTERY_POWER_PACK_725_FRAME_BBP357X,
                        TYPE_VARIANT.BATTERY_POWER_PACK_800_FRAME_BBP358X,
                        TYPE_VARIANT.BATTERY_POWER_PACK_FRAME_UNKNOWN
                     )
                     .contains(componentTypeVariant)) {
                     return lowRes ? this.actuatorTestImages.bbp35xxLed120() : this.actuatorTestImages.bbp35xxLed320();
                  }

                  return lowRes ? this.actuatorTestImages.bbpLed120() : this.actuatorTestImages.bbpLed320();
               }
               break;
            case LCD:
               if (TYPE_VARIANT.REMOTE_CONTROL_BRC3800.equals(componentTypeVariant)) {
                  return lowRes ? this.actuatorTestImages.brc3800Lcd120() : this.actuatorTestImages.brc3800Lcd320();
               }
               break;
            case KEYS:
               if (TYPE_VARIANT.REMOTE_CONTROL_BRC3100.equals(componentTypeVariant)) {
                  return lowRes ? this.actuatorTestImages.brc3100Buttons120() : this.actuatorTestImages.brc3100Buttons320();
               }

               if (TYPE_VARIANT.REMOTE_CONTROL_BRC3800.equals(componentTypeVariant)) {
                  return lowRes ? this.actuatorTestImages.brc3800Buttons120() : this.actuatorTestImages.brc3800Buttons320();
               }

               if (List.of(TYPE_VARIANT.BOSCH_BLE_DEVICE_BRC3300, TYPE_VARIANT.BOSCH_BLE_DEVICE_BRC3310).contains(componentTypeVariant)) {
                  return lowRes ? this.actuatorTestImages.brc3300Buttons120() : this.actuatorTestImages.brc3300Buttons320();
               }

               if (TYPE.REMOTE_CONTROL.equals(componentTypeVariant.getType())) {
                  return lowRes ? this.actuatorTestImages.brcButtons120() : this.actuatorTestImages.brcButtons320();
               }

               if (TYPE.BATTERY.equals(componentTypeVariant.getType())) {
                  if (List.of(
                        TYPE_VARIANT.BATTERY_POWER_PACK_400_FRAME_BBP354X,
                        TYPE_VARIANT.BATTERY_POWER_PACK_500_FRAME_BBP355X,
                        TYPE_VARIANT.BATTERY_POWER_PACK_600_FRAME_BBP356X,
                        TYPE_VARIANT.BATTERY_POWER_PACK_725_FRAME_BBP357X,
                        TYPE_VARIANT.BATTERY_POWER_PACK_800_FRAME_BBP358X,
                        TYPE_VARIANT.BATTERY_POWER_PACK_FRAME_UNKNOWN
                     )
                     .contains(componentTypeVariant)) {
                     return lowRes ? this.actuatorTestImages.bbp35xxButtons120() : this.actuatorTestImages.bbp35xxButtons320();
                  }

                  return lowRes ? this.actuatorTestImages.bbpButtons120() : this.actuatorTestImages.bbpButtons320();
               }
               break;
            case AMBIENT_LIGHT_SENSOR:
               if (TYPE_VARIANT.REMOTE_CONTROL_BRC3100.equals(componentTypeVariant)) {
                  return lowRes ? this.actuatorTestImages.brc3100AmbientLight120() : this.actuatorTestImages.brc3100AmbientLight320();
               }

               if (TYPE_VARIANT.REMOTE_CONTROL_BRC3800.equals(componentTypeVariant)) {
                  return lowRes ? this.actuatorTestImages.brc3800AmbientLight120() : this.actuatorTestImages.brc3800AmbientLight320();
               }

               if (TYPE.REMOTE_CONTROL.equals(componentTypeVariant.getType())) {
                  return lowRes ? this.actuatorTestImages.brcAmbientLight120() : this.actuatorTestImages.brcAmbientLight320();
               }
               break;
            case LIGHT_POWER_PORT:
               if (TYPE.DRIVE_UNIT.equals(componentTypeVariant.getType())) {
                  return lowRes ? this.actuatorTestImages.lightConnection120() : this.actuatorTestImages.lightConnection320();
               }
               break;
            case REED_SENSOR:
            case RIM_SENSOR:
               if (TYPE.DRIVE_UNIT.equals(componentTypeVariant.getType())) {
                  return lowRes ? this.actuatorTestImages.speedSensor120() : this.actuatorTestImages.speedSensor320();
               }
               break;
            case ABS_REAR_SENSOR:
               if (TYPE.ANTI_LOCK_BRAKE_SYSTEM.equals(componentTypeVariant.getType())) {
                  return lowRes ? this.actuatorTestImages.speedSensor120() : this.actuatorTestImages.speedSensor320();
               }
               break;
            case ABS_WSS:
               if (TYPE.ANTI_LOCK_BRAKE_SYSTEM.equals(componentTypeVariant.getType())) {
                  return lowRes ? this.actuatorTestImages.absWss120() : this.actuatorTestImages.absWss320();
               }
         }
      }

      LOGGER.error("Could not determine actuatorTestImage");
      return null;
   }
}
