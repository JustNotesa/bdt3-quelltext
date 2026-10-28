package com.bosch.ebike.diagnostic.bdp.ui.control.supportmodetable;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.IbdAssistMode;
import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.table.BdTable;
import com.bosch.ebike.diagnostic.base.ui.control.table.BdTableColumnPrefWidthManager;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import java.util.function.Function;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.ReadOnlyDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.control.TableColumn;

public class SupportModeTable extends BdTable<IbdAssistMode> {
   private final SupportModeTableTexts textProperties;
   private BdTableColumnPrefWidthManager<IbdAssistMode> columnPrefWidthManager;

   public SupportModeTable(BdPropertiesFactory propertiesFactory) {
      this.textProperties = propertiesFactory.createTextProperties(SupportModeTableTexts.class);
      this.placeholderProperty().set(new BdText(this.textProperties.noContentPlaceholder()));
      this.columnPrefWidthManager = new BdTableColumnPrefWidthManager<>(this);
      this.createAndAddColumn(
         this.textProperties.setting(), tableItem -> tableItem.getActive() ? this.textProperties.active().get() : this.textProperties.inactive().get(), false
      );
      this.createAndAddColumn(this.textProperties.displayName(), item -> {
         String name = item.getShortName();
         if (item.getUserAdjusted()) {
            name = name.concat("*");
         }

         return name;
      }, false);
      this.createAndAddColumn(this.textProperties.completeDescription(), IbdAssistMode::getLongName, false);
      this.createAndAddColumn(
         this.textProperties.applicationNumber(), item -> item.getId().concat(" (").concat(String.valueOf(item.getVersion())).concat(")"), true
      );
      this.setNoBorderAtLastRowProperty(true);
      this.setDisableSelection(true);
   }

   void createAndAddColumn(StringExpression columnText, Function<IbdAssistMode, String> stringProvider, boolean fillWidth) {
      TableColumn<IbdAssistMode, String> column = new TableColumn<>();
      BdLabel columnLabel = getHeaderLabel(column);
      columnLabel.textProperty().bind(columnText);
      columnLabel.setPreferNoEllipsis(true);
      columnLabel.setMaxLines(2);
      column.setCellFactory(BdTable.createLabelCellFactory(label -> {
         label.setPreferNoEllipsis(true);
         label.setMaxLines(1);
      }));
      column.setCellValueFactory(cellData -> new SimpleStringProperty(stringProvider.apply(cellData.getValue())));
      column.setReorderable(false);
      column.setSortable(false);
      this.getColumns().add(column);
      column.minWidthProperty().bind(this.evaluatedColumnMinWidthProperty(column));
      ReadOnlyDoubleProperty columnPrefWidthProperty = this.evaluatedColumnPrefWidthProperty(column);
      this.columnPrefWidthManager.setTargetPrefWidthProperty(column, columnPrefWidthProperty);
      if (!fillWidth) {
         column.maxWidthProperty().bind(columnPrefWidthProperty);
      }
   }

   public StringExpression getHeaderText() {
      return this.textProperties.header();
   }
}
