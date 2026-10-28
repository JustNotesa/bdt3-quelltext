package com.bosch.ebike.diagnostic.base.ui.system;

import java.io.File;
import java.util.List;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.ObservableList;
import javafx.stage.Window;
import javafx.stage.FileChooser.ExtensionFilter;

public interface CustomFileChooser {
   ObservableList<ExtensionFilter> getExtensionFilters();

   File getInitialDirectory();

   String getInitialFileName();

   ExtensionFilter getSelectedExtensionFilter();

   String getTitle();

   ObjectProperty<File> initialDirectoryProperty();

   ObjectProperty<String> initialFileNameProperty();

   ObjectProperty<ExtensionFilter> selectedExtensionFilterProperty();

   void setInitialDirectory(File var1);

   void setInitialFileName(String var1);

   void setSelectedExtensionFilter(ExtensionFilter var1);

   void setTitle(String var1);

   File showOpenDialog(Window var1);

   List<File> showOpenMultipleDialog(Window var1);

   File showSaveDialog(Window var1);

   StringProperty titleProperty();
}
