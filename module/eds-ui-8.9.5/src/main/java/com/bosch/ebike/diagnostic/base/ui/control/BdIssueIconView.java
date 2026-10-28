package com.bosch.ebike.diagnostic.base.ui.control;

import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.css.PseudoClass;

public class BdIssueIconView extends BdIconView {
   private ObjectProperty<BdIssueIconView.Severity> severityProperty = new SimpleObjectProperty<>();

   private ObjectProperty<BdIssueIconView.Severity> severityProperty() {
      return this.severityProperty;
   }

   public void setSeverity(BdIssueIconView.Severity severity) {
      this.severityProperty().set(severity);
   }

   public BdIssueIconView.Severity getSeverity() {
      return this.severityProperty().get();
   }

   public BdIssueIconView() {
      ListenerHandle.<BdIssueIconView.Severity>createReadableFor(
            this.severityProperty,
            severity -> {
               // $VF: Couldn't be decompiled
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               // java.lang.RuntimeException: invalid constant type: Lcom/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView$Severity; with value 5
               //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.toJava(ConstExprent.java:364)
               //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:169)
               //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
               //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SequenceStatement.toJava(SequenceStatement.java:107)
               //   at org.jetbrains.java.decompiler.modules.decompiler.stats.RootStatement.toJava(RootStatement.java:36)
               //   at org.jetbrains.java.decompiler.main.ClassWriter.methodLambdaToJava(ClassWriter.java:1017)
               //
               // Bytecode:
               // 00: aload 1
               // 01: astore 2
               // 02: aload 2
               // 03: ifnull 11
               // 06: getstatic com/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView$1.$SwitchMap$com$bosch$ebike$diagnostic$base$ui$control$BdIssueIconView$Severity [I
               // 09: aload 2
               // 0a: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView$Severity.ordinal ()I
               // 0d: iaload
               // 0e: goto 12
               // 11: bipush -1
               // 12: tableswitch 137 -1 5 132 137 42 62 82 102 112
               // 3c: aload 0
               // 3d: getstatic com/bosch/ebike/diagnostic/base/ui/style/BdColor.BLACK Lcom/bosch/ebike/diagnostic/base/ui/style/BdColor;
               // 40: invokevirtual com/bosch/ebike/diagnostic/base/ui/style/BdColor.get ()Ljavafx/scene/paint/Paint;
               // 43: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView.setFill (Ljavafx/scene/paint/Paint;)V
               // 46: aload 0
               // 47: getstatic com/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon.ALERT_ERROR_FILLED Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;
               // 4a: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView.setIcon (Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;)V
               // 4d: goto 9b
               // 50: aload 0
               // 51: getstatic com/bosch/ebike/diagnostic/base/ui/style/BdColor.ERROR Lcom/bosch/ebike/diagnostic/base/ui/style/BdColor;
               // 54: invokevirtual com/bosch/ebike/diagnostic/base/ui/style/BdColor.get ()Ljavafx/scene/paint/Paint;
               // 57: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView.setFill (Ljavafx/scene/paint/Paint;)V
               // 5a: aload 0
               // 5b: getstatic com/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon.ALERT_ERROR_FILLED Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;
               // 5e: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView.setIcon (Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;)V
               // 61: goto 9b
               // 64: aload 0
               // 65: getstatic com/bosch/ebike/diagnostic/base/ui/style/BdColor.WARNING Lcom/bosch/ebike/diagnostic/base/ui/style/BdColor;
               // 68: invokevirtual com/bosch/ebike/diagnostic/base/ui/style/BdColor.get ()Ljavafx/scene/paint/Paint;
               // 6b: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView.setFill (Ljavafx/scene/paint/Paint;)V
               // 6e: aload 0
               // 6f: getstatic com/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon.ALERT_FLASH_FILLED Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;
               // 72: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView.setIcon (Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;)V
               // 75: goto 9b
               // 78: aload 0
               // 79: getstatic com/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon.ALERT_WARNING_FILLED Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;
               // 7c: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView.setIcon (Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;)V
               // 7f: goto 9b
               // 82: aload 0
               // 83: getstatic com/bosch/ebike/diagnostic/base/ui/style/BdColor.BLACK Lcom/bosch/ebike/diagnostic/base/ui/style/BdColor;
               // 86: invokevirtual com/bosch/ebike/diagnostic/base/ui/style/BdColor.get ()Ljavafx/scene/paint/Paint;
               // 89: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView.setFill (Ljavafx/scene/paint/Paint;)V
               // 8c: aload 0
               // 8d: getstatic com/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon.ALERT_INFO Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;
               // 90: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView.setIcon (Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;)V
               // 93: goto 9b
               // 96: aload 0
               // 97: aconst_null
               // 98: invokevirtual com/bosch/ebike/diagnostic/base/ui/control/BdIssueIconView.setIcon (Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;)V
               // 9b: return
            }
         )
         .subscribe();
      this.severityProperty.addListener((observable, oldValue, newValue) -> {
         if (oldValue != null) {
            this.pseudoClassStateChanged(PseudoClass.getPseudoClass(oldValue.name()), false);
         }

         if (newValue != null) {
            this.pseudoClassStateChanged(PseudoClass.getPseudoClass(newValue.name()), true);
         }
      });
   }

   public enum Severity {
      INFO,
      WARNING,
      FLASH_WARNING,
      ERROR,
      CRITICAL_ERROR;
   }
}
