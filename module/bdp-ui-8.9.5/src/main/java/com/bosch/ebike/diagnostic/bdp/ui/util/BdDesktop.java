package com.bosch.ebike.diagnostic.bdp.ui.util;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;

public class BdDesktop {
   public void open(String path) throws IOException {
      Desktop.getDesktop().open(new File(path));
   }
}
