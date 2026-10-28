package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

@JsonDeserialize(using = TableComponentBlockColumnDeserializer.class)
public interface TableComponentColumnBase {
}
