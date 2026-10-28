package com.bosch.ebike.diagnostic.bdp.ui.view.biketransfer;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.bdp.ui.view.biketransfer.data.BikeTransferDetail;
import com.bosch.ebike.diagnostic.bdp.ui.view.biketransfer.data.BikeTransferDetails;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.value.ObservableValue;
import javafx.geometry.Insets;
import javafx.scene.layout.VBox;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0005\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/biketransfer/BikeTransferDetailsBox;",
         "Ljavafx/scene/layout/VBox;",
         "()V",
         "bikeTransferDetailsProperty",
         "Ljavafx/beans/property/ObjectProperty;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/biketransfer/data/BikeTransferDetails;",
         "getBikeTransferDetailsProperty",
         "()Ljavafx/beans/property/ObjectProperty;",
         "updateDetails",
         "",
         "transferDetails",
         "Companion",
         "bdp-ui"
   }
)
public final class BikeTransferDetailsBox extends VBox {
   @NotNull
   public static final BikeTransferDetailsBox.Companion Companion = new BikeTransferDetailsBox.Companion(null);
   @NotNull
   private final ObjectProperty<BikeTransferDetails> bikeTransferDetailsProperty = new SimpleObjectProperty<>();
   @NotNull
   public static final String HEADING_STYLECLASS = "bd-bike-transfer-view--details-heading";
   @NotNull
   public static final String DETAIL_DESCRIPTION_STYLECLASS = "bd-bike-transfer-view--detail-description";
   @NotNull
   public static final String DETAIL_VALUE_STYLECLASS = "bd-bike-transfer-view--details-value";
   @NotNull
   public static final String DETAIL_VALUE_FONT_STYLECLASS = "bd-font-weight--bold";
   private static final Logger LOGGER = LoggerFactory.getLogger(BikeTransferDetailsBox.class);

   public BikeTransferDetailsBox() {
      this.bikeTransferDetailsProperty.addListener(BikeTransferDetailsBox::_init_$lambda$0);
   }

   @NotNull
   public final ObjectProperty<BikeTransferDetails> getBikeTransferDetailsProperty() {
      return this.bikeTransferDetailsProperty;
   }

   private final void updateDetails(BikeTransferDetails transferDetails) {
      this.getChildren().clear();
      if (transferDetails == null) {
         LOGGER.warn("Bike transfer detail data is null");
      } else {
         LOGGER.debug("Show bike transfer update data " + transferDetails);
         BdText heading = new BdText();
         heading.textProperty().bind(transferDetails.heading());
         VBox.setMargin(heading, new Insets(20.0, 0.0, 0.0, 15.0));
         heading.getStyleClass().add("bd-bike-transfer-view--details-heading");
         this.getChildren().add(heading);

         for (BikeTransferDetail detail : transferDetails.details()) {
            BdText description = new BdText();
            description.textProperty().bind(detail.description());
            VBox.setMargin(description, new Insets(15.0, 0.0, 0.0, 15.0));
            description.getStyleClass().add("bd-bike-transfer-view--detail-description");
            this.getChildren().add(description);
            BdText value = new BdText();
            value.textProperty().bind(detail.value());
            VBox.setMargin(value, new Insets(0.0, 0.0, 0.0, 15.0));
            value.getStyleClass().add("bd-bike-transfer-view--details-value");
            value.getStyleClass().add("bd-font-weight--bold");
            this.getChildren().add(value);
         }
      }
   }

   private static final void _init_$lambda$0(BikeTransferDetailsBox this$0, ObservableValue var1, BikeTransferDetails var2, BikeTransferDetails newValue) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.updateDetails(newValue);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/biketransfer/BikeTransferDetailsBox$Companion;",
            "",
            "()V",
            "DETAIL_DESCRIPTION_STYLECLASS",
            "",
            "DETAIL_VALUE_FONT_STYLECLASS",
            "DETAIL_VALUE_STYLECLASS",
            "HEADING_STYLECLASS",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "bdp-ui"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
