package com.bosch.ebike.diagnostic.bdp.ui.common.control;

import com.bosch.ebike.diagnostic.base.ui.control.filecell.BdFileCell;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelTextReadOnly;
import com.bosch.ebike.diagnostic.base.ui.control.link.BdLink;
import com.bosch.ebike.diagnostic.base.ui.control.list.BdList;
import com.bosch.ebike.diagnostic.base.ui.control.list.BdListProperty;
import com.bosch.ebike.diagnostic.base.ui.property.BdFileCellProperty;
import com.bosch.ebike.diagnostic.base.ui.property.BdLabelTextReadOnlyProperty;
import com.bosch.ebike.diagnostic.base.ui.property.BdLinkProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetailsView;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetailsViewProperty;
import javafx.beans.property.Property;

public class BdControlPropertyBinder {
   private BdControlPropertyBinder() {
   }

   private static <T> void initPropertyFromControlValueAndBind(Property<T> propertyToBind, Property<T> property) {
      if (propertyToBind.getValue() != null) {
         T tmp = propertyToBind.getValue();
         propertyToBind.bind(property);
         property.setValue(tmp);
      } else {
         propertyToBind.bind(property);
      }
   }

   public static void bind(BdLabelTextReadOnly control, BdLabelTextReadOnlyProperty property) {
      control.labelTextProperty().titleTextProperty().bind(property.titleTextProperty());
      control.labelTextProperty().valueTextProperty().bind(property.valueTextProperty());
      control.visibleProperty().bindBidirectional(property.visibleProperty());
      control.disableProperty().bindBidirectional(property.disableProperty());
      control.managedProperty().bindBidirectional(property.managedProperty());
   }

   public static void bind(BdFileCell control, BdFileCellProperty property) {
      control.fileNameProperty().bind(property.fileNameProperty());
      control.fileCellStateProperty().bind(property.fileCellStateProperty());
      control.fileStateLabelProperty().bind(property.stateTextProperty());
      control.actionableIconVisibility().bind(property.actionableIconVisibility());
      control.progressProperty().bind(property.progressProperty());
   }

   public static void bind(BdLink bdLink, BdLinkProperty bdLinkPropertyObservable) {
      initPropertyFromControlValueAndBind(bdLink.typeProperty(), bdLinkPropertyObservable.typeProperty());
      initPropertyFromControlValueAndBind(bdLink.sizeProperty(), bdLinkPropertyObservable.sizeProperty());
      bdLink.linkProperty().visibleProperty().bindBidirectional(bdLinkPropertyObservable.visibleProperty());
      bdLink.linkProperty().disableProperty().bindBidirectional(bdLinkPropertyObservable.disableProperty());
      bdLink.linkProperty().managedProperty().bindBidirectional(bdLinkPropertyObservable.managedProperty());
      bdLink.linkProperty().textProperty().bind(bdLinkPropertyObservable.textProperty());
   }

   public static void bind(BdList bdList, BdListProperty bdListPropertyObservable) {
      initPropertyFromControlValueAndBind(bdList.typeProperty(), bdListPropertyObservable.typeProperty());
      initPropertyFromControlValueAndBind(bdList.textSizeProperty(), bdListPropertyObservable.textSizeProperty());
      bdList.listProperty().itemsProperty().bind(bdListPropertyObservable.itemsProperty());
      bdList.listProperty().visibleProperty().bindBidirectional(bdListPropertyObservable.visibleProperty());
      bdList.listProperty().disableProperty().bindBidirectional(bdListPropertyObservable.disableProperty());
      bdList.listProperty().managedProperty().bindBidirectional(bdListPropertyObservable.managedProperty());
   }

   public static void bind(BdDetailsView bdDetailsView, BdDetailsViewProperty bdDetailsViewPropertyObservable) {
      bdDetailsView.detailBundlesProperty().bind(bdDetailsViewPropertyObservable.detailBundlesProperty());
   }
}
