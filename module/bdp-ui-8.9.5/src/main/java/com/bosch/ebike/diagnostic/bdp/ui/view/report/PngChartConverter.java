package com.bosch.ebike.diagnostic.bdp.ui.view.report;

import com.bosch.ebike.diagnostic.bdp.ui.common.report.PngImageConverter;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.HtmlChartData;
import javafx.scene.Node;

public interface PngChartConverter extends PngImageConverter {
   HtmlChartData getChartData(Node node, int margin);
}
