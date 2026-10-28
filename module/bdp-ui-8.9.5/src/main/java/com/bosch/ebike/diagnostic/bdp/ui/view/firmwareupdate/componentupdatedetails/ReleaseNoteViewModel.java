package com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdatedetails;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfo;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.property.BdLabelProperty;
import com.bosch.ebike.diagnostic.bdp.ui.browser.BrowserStarter;
import com.google.common.base.Strings;
import com.google.inject.Inject;
import java.io.IOException;
import java.net.URI;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.nibor.autolink.LinkExtractor;
import org.nibor.autolink.LinkSpan;
import org.nibor.autolink.LinkType;
import org.nibor.autolink.Span;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ReleaseNoteViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(ReleaseNoteViewModel.class);
   private final BdLabelProperty updateVersion = new BdLabelProperty();
   private final ObservableList<ReleaseNoteViewModel.ReleaseNote> releaseNoteEntries = FXCollections.observableArrayList();
   private ReleaseNoteViewTexts textProperties;
   @Inject
   private BdPropertiesFactory bdPropertiesFactory;
   @Inject
   private BrowserStarter browserStarter;

   @Override
   public void init() {
      this.textProperties = this.bdPropertiesFactory.createTextProperties(ReleaseNoteViewTexts.class);
   }

   public void setIbdVersionInfo(IbdVersionInfo versionInfo) {
      this.createUpdateVersionInfo(versionInfo);
      this.createReleaseNodeDetails(versionInfo.getLocalizedReleaseNotes(), versionInfo);
   }

   public void setToolVersionInfo(String updateVersionText, String toolUpdateInfo) {
      this.updateVersion.setText(MessageFormat.format(this.textProperties.newSoftwareVersion().get(), updateVersionText));
      this.createReleaseNodeDetails(toolUpdateInfo, null);
   }

   private void createUpdateVersionInfo(IbdVersionInfo versionInfo) {
      // REKONSTRUIERT aus Bytecode: das Original war ein switch-Ausdruck mit "case null -> \"\""
      // (Java 21). Da mit --release 17 gebaut wird, steht die Null-Prüfung hier als Bedingung;
      // die unbekannte Enum-Konstante wirft wie im Original eine IncompatibleClassChangeError.
      IbdVersionInfo.Type type = versionInfo.getType();
      String text = type == null ? "" : switch (type) {
         case FIRMWARE -> MessageFormat.format(this.textProperties.newSoftwareVersion().get(), versionInfo.getVersionString());
         case BOOTLOADER -> MessageFormat.format(this.textProperties.newBootloaderVersion().get(), versionInfo.getVersionString());
         case APPLICATION -> MessageFormat.format(this.textProperties.newApplicationVersion().get(), versionInfo.getName(), versionInfo.getVersionString());
         default -> throw new IncompatibleClassChangeError();
      };
      this.updateVersion.setText(text);
   }

   private void createReleaseNodeDetails(String text, IbdVersionInfo versionInfo) {
      if (!Strings.isNullOrEmpty(text)) {
         List<ReleaseNoteViewModel.StringOrLink> notes = this.toNotes(text);
         ReleaseNoteViewModel.ReleaseNote entry = new ReleaseNoteViewModel.ReleaseNote(notes);
         this.releaseNoteEntries.add(entry);
      }

      if (Objects.nonNull(versionInfo) && !"prod".equalsIgnoreCase(versionInfo.getPki())) {
         ReleaseNoteViewModel.StringOrLink pkiNote = new ReleaseNoteViewModel.StringOrLink(
            MessageFormat.format(this.textProperties.pkiInfo().get(), versionInfo.getPki()), null
         );
         this.releaseNoteEntries.add(new ReleaseNoteViewModel.ReleaseNote(List.of(pkiNote)));
      }
   }

   @NotNull
   List<ReleaseNoteViewModel.StringOrLink> toNotes(String text) {
      ArrayList<ReleaseNoteViewModel.StringOrLink> notes = new ArrayList<>();
      LinkExtractor extractor = LinkExtractor.builder().linkTypes(Set.of(LinkType.URL, LinkType.WWW)).build();

      for (Span block : extractor.extractSpans(text)) {
         ReleaseNoteViewModel.StringOrLink note = this.toStringOrLink(text, block);
         notes.add(note);
      }

      return notes;
   }

   @NotNull
   private ReleaseNoteViewModel.StringOrLink toStringOrLink(String text, Span block) {
      String blockText = text.substring(block.getBeginIndex(), block.getEndIndex());
      if (block instanceof LinkSpan) {
         String linkText = this.textProperties.linkText().get();
         return new ReleaseNoteViewModel.StringOrLink(linkText, blockText);
      } else {
         return new ReleaseNoteViewModel.StringOrLink(blockText, null);
      }
   }

   public BdLabelProperty updateVersionProperty() {
      return this.updateVersion;
   }

   public ObservableList<ReleaseNoteViewModel.ReleaseNote> releaseNotesEntries() {
      return this.releaseNoteEntries;
   }

   void onReleaseNoteLinkClicked(String url) {
      try {
         URI uri = URI.create(url);
         this.browserStarter.browseTo(uri);
      } catch (IllegalArgumentException | IOException e) {
         LOGGER.error("Could not open browser at {}: {}", url, e.getMessage());
      }
   }

   record ReleaseNote(List<ReleaseNoteViewModel.StringOrLink> parts) {
   }

   record StringOrLink(@Nullable String text, @Nullable String url) {
   }
}
