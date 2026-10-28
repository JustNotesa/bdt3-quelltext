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
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: invalid constant type: Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfo$Type; with value 1
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.toJava(ConstExprent.java:364)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:105)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1054)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.AssignmentExprent.toJava(AssignmentExprent.java:161)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:925)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:87)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SequenceStatement.toJava(SequenceStatement.java:107)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.RootStatement.toJava(RootStatement.java:36)
      //   at org.jetbrains.java.decompiler.main.ClassWriter.writeMethod(ClassWriter.java:1351)
      //
      // Bytecode:
      // 00: aload 1
      // 01: invokeinterface com/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfo.getType ()Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfo$Type; 1
      // 06: astore 3
      // 07: aload 3
      // 08: ifnull 16
      // 0b: getstatic com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdatedetails/ReleaseNoteViewModel$1.$SwitchMap$com$bosch$ebike$diagnostic$base$domain$framework$datamodel$obc$IbdVersionInfo$Type [I
      // 0e: aload 3
      // 0f: invokevirtual com/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfo$Type.ordinal ()I
      // 12: iaload
      // 13: goto 17
      // 16: bipush -1
      // 17: tableswitch 33 -1 3 143 33 41 72 103
      // 38: new java/lang/IncompatibleClassChangeError
      // 3b: dup
      // 3c: invokespecial java/lang/IncompatibleClassChangeError.<init> ()V
      // 3f: athrow
      // 40: aload 0
      // 41: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdatedetails/ReleaseNoteViewModel.textProperties Lcom/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdatedetails/ReleaseNoteViewTexts;
      // 44: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdatedetails/ReleaseNoteViewTexts.newSoftwareVersion ()Ljavafx/beans/binding/StringBinding; 1
      // 49: invokevirtual javafx/beans/binding/StringBinding.get ()Ljava/lang/String;
      // 4c: bipush 1
      // 4d: anewarray 4
      // 50: dup
      // 51: bipush 0
      // 52: aload 1
      // 53: invokeinterface com/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfo.getVersionString ()Ljava/lang/String; 1
      // 58: aastore
      // 59: invokestatic java/text/MessageFormat.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 5c: goto a8
      // 5f: aload 0
      // 60: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdatedetails/ReleaseNoteViewModel.textProperties Lcom/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdatedetails/ReleaseNoteViewTexts;
      // 63: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdatedetails/ReleaseNoteViewTexts.newBootloaderVersion ()Ljavafx/beans/binding/StringBinding; 1
      // 68: invokevirtual javafx/beans/binding/StringBinding.get ()Ljava/lang/String;
      // 6b: bipush 1
      // 6c: anewarray 4
      // 6f: dup
      // 70: bipush 0
      // 71: aload 1
      // 72: invokeinterface com/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfo.getVersionString ()Ljava/lang/String; 1
      // 77: aastore
      // 78: invokestatic java/text/MessageFormat.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 7b: goto a8
      // 7e: aload 0
      // 7f: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdatedetails/ReleaseNoteViewModel.textProperties Lcom/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdatedetails/ReleaseNoteViewTexts;
      // 82: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdatedetails/ReleaseNoteViewTexts.newApplicationVersion ()Ljavafx/beans/binding/StringBinding; 1
      // 87: invokevirtual javafx/beans/binding/StringBinding.get ()Ljava/lang/String;
      // 8a: bipush 2
      // 8b: anewarray 4
      // 8e: dup
      // 8f: bipush 0
      // 90: aload 1
      // 91: invokeinterface com/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfo.getName ()Ljava/lang/String; 1
      // 96: aastore
      // 97: dup
      // 98: bipush 1
      // 99: aload 1
      // 9a: invokeinterface com/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfo.getVersionString ()Ljava/lang/String; 1
      // 9f: aastore
      // a0: invokestatic java/text/MessageFormat.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // a3: goto a8
      // a6: ldc ""
      // a8: astore 2
      // a9: aload 0
      // aa: getfield com/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdatedetails/ReleaseNoteViewModel.updateVersion Lcom/bosch/ebike/diagnostic/base/ui/property/BdLabelProperty;
      // ad: aload 2
      // ae: invokevirtual com/bosch/ebike/diagnostic/base/ui/property/BdLabelProperty.setText (Ljava/lang/String;)V
      // b1: return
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
