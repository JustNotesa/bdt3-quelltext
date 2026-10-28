package com.bosch.ebike.diagnostic.bdp.ui.popup.ble.guide;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.container.BdScrollPane;
import com.bosch.ebike.diagnostic.bdp.ui.application.menu.menubutton.BdMenuButton;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewBase;
import java.util.List;
import javafx.beans.binding.StringBinding;
import javafx.geometry.Insets;
import javafx.scene.control.Separator;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.util.Pair;

public class BluetoothGuideView extends BdSimplePopupViewBase<BluetoothGuideViewModel> {
   protected static final String FONT_WEIGHT_BOLD = "bd-font-weight--bold";

   @Override
   protected void extend() {
      VBox lstExtendContent = new VBox();
      lstExtendContent.setId("lstExtendContent");
      HBox pnlButtons = new HBox();
      pnlButtons.setSpacing(40.0);
      pnlButtons.setId("pnlButtons");
      BdScrollPane pnlScrollCommon = this.createBdScrollPane(this.viewModel.titleCommon(), "Common", this.viewModel.commonContent(), null);
      BdScrollPane pnlScrollBhu = this.createBdScrollPane(this.viewModel.titleBhu(), "Bhu", this.viewModel.bhuContent(), this.viewModel.imageBhu());
      BdScrollPane pnlScrollBrc = this.createBdScrollPane(this.viewModel.titleBrc(), "Brc", this.viewModel.brcContent(), this.viewModel.imageBrc());
      BdScrollPane pnlScrollEShift = this.createBdScrollPane(
         this.viewModel.titleEShift(), "eShift", this.viewModel.eShiftContent(), this.viewModel.imageEShift()
      );
      this.createAndAddMenuButton("btnCommon", this.viewModel.titleCommon(), pnlButtons, pnlScrollCommon).setSelected(true);
      this.createAndAddMenuButton("btnBhu", this.viewModel.titleBhu(), pnlButtons, pnlScrollBhu);
      this.createAndAddMenuButton("btnBrc", this.viewModel.titleBrc(), pnlButtons, pnlScrollBrc);
      this.createAndAddMenuButton("btnEShift", this.viewModel.titleEShift(), pnlButtons, pnlScrollEShift);
      lstExtendContent.getChildren().addAll(pnlButtons);
      this.createAndAddSeparator(lstExtendContent);
      lstExtendContent.getChildren().addAll(pnlScrollCommon, pnlScrollBhu, pnlScrollBrc, pnlScrollEShift);
      this.createAndAddSeparator(lstExtendContent);
      this.contentRegionProperty().set(lstExtendContent);
   }

   private BdScrollPane createBdScrollPane(StringBinding titleText, String id, List<Pair<StringBinding, StringBinding>> content, Image image) {
      BdScrollPane bdScrollPane = new BdScrollPane();
      bdScrollPane.setId("pnl" + id);
      bdScrollPane.fitToWidthProperty().set(true);
      bdScrollPane.setMaxWidth(800.0);
      bdScrollPane.setMinWidth(800.0);
      bdScrollPane.setMaxHeight(500.0);
      bdScrollPane.setMinHeight(500.0);
      VBox.setMargin(bdScrollPane, new Insets(20.0, 0.0, 20.0, 0.0));
      bdScrollPane.managedProperty().bind(bdScrollPane.visibleProperty());
      VBox lstTexts = new VBox();
      lstTexts.setId("lst" + id);
      lstTexts.setSpacing(20.0);
      BdLabel title = new BdLabel(titleText);
      title.setStyle("-fx-font-size: 28; -fx-text-alignment: LEFT; -bd-max-lines: 2");
      title.getStyleClass().addAll("bd-font-weight--light");
      lstTexts.getChildren().add(title);
      content.forEach(pair -> lstTexts.getChildren().add(this.createSubtitleAndContentPair((Pair<StringBinding, StringBinding>)pair)));
      if (image != null) {
         HBox hBox = new HBox(lstTexts);
         hBox.setSpacing(30.0);
         hBox.getChildren().add(new ImageView(image));
         bdScrollPane.setContent(hBox);
      } else {
         bdScrollPane.setContent(lstTexts);
      }

      return bdScrollPane;
   }

   private VBox createSubtitleAndContentPair(Pair<StringBinding, StringBinding> pair) {
      BdLabel subtitle = new BdLabel(pair.getKey());
      BdLabel text = new BdLabel(pair.getValue());
      subtitle.getStyleClass().addAll("popup-subdescription-text", "bd-font-weight--bold");
      text.getStyleClass().addAll("popup-subdescription-text", "bd-font-weight--light");
      VBox lstContent = new VBox(subtitle, text);
      lstContent.setSpacing(20.0);
      VBox.setMargin(subtitle, new Insets(10.0, 0.0, 0.0, 0.0));
      return lstContent;
   }

   private void createAndAddSeparator(VBox parent) {
      parent.getChildren().add(new Separator());
   }

   private BdMenuButton createAndAddMenuButton(String id, StringBinding text, HBox buttonContainer, BdScrollPane pnlContent) {
      BdMenuButton bdMenuButton = new BdMenuButton(null, null, 0);
      bdMenuButton.labelTextProperty().bind(text);
      bdMenuButton.setId(id);
      bdMenuButton.getStyleClass().add("main-navigation");
      bdMenuButton.setOnAction(event -> {
         buttonContainer.getChildren().filtered(BdMenuButton.class::isInstance).forEach(node -> ((BdMenuButton)node).setSelected(false));
         bdMenuButton.setSelected(true);
      });
      pnlContent.visibleProperty().bind(bdMenuButton.selectedProperty());
      buttonContainer.getChildren().add(bdMenuButton);
      return bdMenuButton;
   }
}
