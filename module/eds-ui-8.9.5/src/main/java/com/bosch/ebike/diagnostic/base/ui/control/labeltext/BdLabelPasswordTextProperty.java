package com.bosch.ebike.diagnostic.base.ui.control.labeltext;

import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;

public class BdLabelPasswordTextProperty extends BdLabelTextProperty {
   public BdLabelPasswordTextProperty() {
      this.enableObfuscationProperty().set(true);
      BdLabelTextButtonProperty buttonProperty = this.addButton(
         null, () -> this.enableObfuscationProperty().set(!Boolean.TRUE.equals(this.enableObfuscationProperty().get()))
      );
      ListenerHandle.<Boolean>createReadableFor(
            this.enableObfuscationProperty(),
            obfuscated -> buttonProperty.iconProperty().set(Boolean.TRUE.equals(obfuscated) ? BdIcon.WATCH_ON : BdIcon.WATCH_OFF_DISABLED_LIGHT)
         )
         .readAndSubscribe();
   }
}
