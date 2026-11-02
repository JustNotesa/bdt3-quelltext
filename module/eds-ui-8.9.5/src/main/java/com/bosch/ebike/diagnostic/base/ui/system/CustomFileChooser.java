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

   void setInitialDirectory(File initialDirectory);

   void setInitialFileName(String initialFileName);

   void setSelectedExtensionFilter(ExtensionFilter selectedExtensionFilter);

   void setTitle(String title);

   File showOpenDialog(Window owner);

   List<File> showOpenMultipleDialog(Window owner);

   File showSaveDialog(Window owner);

   StringProperty titleProperty();
}
