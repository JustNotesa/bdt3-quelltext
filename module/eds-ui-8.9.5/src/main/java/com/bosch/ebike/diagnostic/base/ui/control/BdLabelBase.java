package com.bosch.ebike.diagnostic.base.ui.control;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.StringProperty;
import javafx.geometry.Pos;
import javafx.scene.paint.Paint;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;

public interface BdLabelBase {
   ObjectProperty<Pos> alignmentProperty();

   void setAlignment(Pos var1);

   Pos getAlignment();

   ObjectProperty<TextAlignment> textAlignmentProperty();

   void setTextAlignment(TextAlignment var1);

   TextAlignment getTextAlignment();

   BooleanProperty preferNoWordSplitProperty();

   void setPreferNoWordSplit(boolean var1);

   boolean getPreferNoWordSplit();

   BooleanProperty preferNoEllipsisProperty();

   void setPreferNoEllipsis(boolean var1);

   boolean getPreferNoEllipsis();

   IntegerProperty maxLinesProperty();

   void setMaxLines(int var1);

   int getMaxLines();

   ObjectProperty<Paint> fillProperty();

   ObjectProperty<Font> fontProperty();

   StringProperty textProperty();

   void setText(String var1);

   String getText();

   ReadOnlyBooleanProperty ellipsisShownProperty();
}
