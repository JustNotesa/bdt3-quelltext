package com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdatedetails;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.link.BdLink;
import javafx.collections.ListChangeListener;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.jetbrains.annotations.NotNull;

public class ReleaseNoteView extends BdView<ReleaseNoteViewModel> {
   public static final String RELEASE_NOTE_VIEW = "releaseNoteView";
   public static final String RELEASE_NOTE_VBOX = "releaseNoteVbox";
   public static final String TXT_UPDATE_VERSION_LABEL = "txtUpdateVersionLabel";
   @FXML
   VBox releaseNoteVbox;
   @FXML
   BdLabel txtUpdateVersionLabel;

   @Override
   protected void doInitialize() {
      this.viewModel.updateVersionProperty().assign(this.txtUpdateVersionLabel);
      this.viewModel.releaseNotesEntries().addListener((ListChangeListener<ReleaseNoteViewModel.ReleaseNote>) c -> {
         while (c.next()) {
            c.getAddedSubList().forEach(this::createReleaseNoteItem);
         }
      });
      this.viewModel.releaseNotesEntries().forEach(this::createReleaseNoteItem);
   }

   private void createReleaseNoteItem(ReleaseNoteViewModel.ReleaseNote releaseNote) {
      BdLabel headingBullet = new BdLabel("\u25cf");
      HBox boxHeading = new HBox(headingBullet);
      releaseNote.parts().forEach(stringOrLink -> {
         Node element = this.createLabelOrLink(stringOrLink);
         element.getStyleClass().add("heading--text");
         boxHeading.getChildren().add(element);
      });
      headingBullet.getStyleClass().add("heading--bullet");
      boxHeading.setAlignment(Pos.CENTER_LEFT);
      this.releaseNoteVbox.getChildren().add(boxHeading);
   }

   @NotNull
   private Node createLabelOrLink(ReleaseNoteViewModel.StringOrLink stringOrLink) {
      return stringOrLink.url() != null ? this.createBdLink(stringOrLink) : new BdLabel(stringOrLink.text());
   }

   @NotNull
   private BdLink createBdLink(ReleaseNoteViewModel.StringOrLink stringOrLink) {
      BdLink link = new BdLink();
      link.setText(stringOrLink.text());
      link.setOnAction(e -> this.viewModel.onReleaseNoteLinkClicked(stringOrLink.url()));
      return link;
   }
}
