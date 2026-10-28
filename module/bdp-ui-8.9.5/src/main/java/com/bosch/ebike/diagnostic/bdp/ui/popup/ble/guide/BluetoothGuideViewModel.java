package com.bosch.ebike.diagnostic.bdp.ui.popup.ble.guide;

import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModelBase;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.google.inject.Inject;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.List;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.scene.image.Image;
import javafx.util.Pair;

public class BluetoothGuideViewModel extends BdSimplePopupViewModelBase {
   static final int BHU_PAIRING_TIME = 30;
   static final int ESHIFT_PAIRING_TIME = 5;
   @InjectTexts
   private BluetoothGuidePopupTexts texts;
   @Inject
   private SharedProperties sharedProperties;

   @Override
   protected void extend() {
   }

   Image imageBhu() {
      return this.sharedProperties.typeVariantToIcon(TYPE_VARIANT.BOSCH_BLE_DEVICE_BHU3200);
   }

   Image imageBrc() {
      return this.sharedProperties.typeVariantToIcon(TYPE_VARIANT.BOSCH_BLE_DEVICE_BRC3300);
   }

   Image imageEShift() {
      return this.sharedProperties.typeVariantToIcon(TYPE_VARIANT.BLE_E_SHIFT_DEVICE);
   }

   StringBinding titleCommon() {
      return this.texts.common();
   }

   StringBinding titleBhu() {
      return this.texts.bhu();
   }

   StringBinding titleBrc() {
      return this.texts.brc();
   }

   StringBinding titleEShift() {
      return this.texts.eShift();
   }

   List<Pair<StringBinding, StringBinding>> commonContent() {
      ArrayList<Pair<StringBinding, StringBinding>> pairs = new ArrayList<>();
      pairs.add(new Pair<>(this.texts.commonHeadline1(), this.texts.commonContent1()));
      return pairs;
   }

   List<Pair<StringBinding, StringBinding>> bhuContent() {
      ArrayList<Pair<StringBinding, StringBinding>> pairs = new ArrayList<>();
      pairs.add(new Pair<>(this.texts.bhuHeadline1(), this.texts.bhuContent1()));
      pairs.add(new Pair<>(this.texts.bhuHeadline2(), Bindings.createStringBinding(() -> MessageFormat.format(this.texts.bhuContent2().get(), 30))));
      pairs.add(new Pair<>(this.texts.bhuHeadline3(), this.texts.bhuContent3()));
      return pairs;
   }

   List<Pair<StringBinding, StringBinding>> brcContent() {
      ArrayList<Pair<StringBinding, StringBinding>> pairs = new ArrayList<>();
      pairs.add(new Pair<>(this.texts.brcHeadline1(), this.texts.brcContent1()));
      pairs.add(new Pair<>(this.texts.brcHeadline2(), this.texts.brcContent2()));
      pairs.add(new Pair<>(this.texts.brcHeadline3(), this.texts.brcContent3()));
      return pairs;
   }

   List<Pair<StringBinding, StringBinding>> eShiftContent() {
      ArrayList<Pair<StringBinding, StringBinding>> pairs = new ArrayList<>();
      pairs.add(new Pair<>(this.texts.eShiftHeadline1(), this.texts.eShiftContent1()));
      pairs.add(
         new Pair<>(this.texts.eShiftHeadline2(), Bindings.createStringBinding(() -> this.texts.eShiftContent2().get().replace("{0}", Integer.toString(5))))
      );
      pairs.add(new Pair<>(this.texts.eShiftHeadline3(), this.texts.eShiftContent3()));
      return pairs;
   }
}
