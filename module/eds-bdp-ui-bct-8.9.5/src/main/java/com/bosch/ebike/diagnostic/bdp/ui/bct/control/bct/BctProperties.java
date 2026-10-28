package com.bosch.ebike.diagnostic.bdp.ui.bct.control.bct;

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.ImageProperties;
import com.google.inject.Singleton;
import javafx.scene.image.Image;
import javax.inject.Inject;

@Singleton
public class BctProperties {
   private BctProperties.BctImages bctImages;
   private final BdPropertiesFactory propertiesFactory;

   @Inject
   public BctProperties(BdPropertiesFactory propertiesFactory) {
      this.propertiesFactory = propertiesFactory;
   }

   @Inject
   public void init() {
      this.bctImages = this.propertiesFactory.createImageProperties(BctProperties.BctImages.class);
   }

   public Image getStartCapacityTestImage() {
      return new Image(this.bctImages.startCapacityTest());
   }

   public Image getStartWinterStorageImage() {
      return new Image(this.bctImages.startWinterStorage());
   }

   @Bundle(tag = "bct_images", prefix = "BctOverviewView")
   public interface BctImages extends ImageProperties {
      String startCapacityTest();

      String startWinterStorage();
   }
}
