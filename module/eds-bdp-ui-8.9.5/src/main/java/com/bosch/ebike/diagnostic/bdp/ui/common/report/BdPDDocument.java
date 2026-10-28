package com.bosch.ebike.diagnostic.bdp.ui.common.report;

import java.io.File;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;

public class BdPDDocument {
   public PDDocument load(File file) throws IOException {
      return PDDocument.load(file);
   }
}
