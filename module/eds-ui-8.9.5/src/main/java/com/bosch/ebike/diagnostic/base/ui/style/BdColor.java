package com.bosch.ebike.diagnostic.base.ui.style;

import java.util.Arrays;
import java.util.Objects;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Paint;
import javafx.scene.paint.Stop;

public enum BdColor {
   WHITE("#FFFFFF"),
   BLACK("#000000"),
   TRANSPARENT("#00000000"),
   RED("#EA0016"),
   FUCHSIA("#B90276"),
   VIOLET("#50237F"),
   DARK_BLUE("#005691"),
   LIGHT_BLUE("#008ECF"),
   TURQUOISE("#00A8B0"),
   LIGHT_GREEN("#78BE20"),
   DARK_GREEN("#006249"),
   LIGHT_GRAY("#BFC0C2"),
   DARK_GRAY("#525F6B"),
   YELLOW("#FCAF17"),
   WHITE_A95("rgba(255, 255, 255, 0.95)"),
   WHITE_A90("rgba(255, 255, 255, 0.90)"),
   WHITE_A85("rgba(255, 255, 255, 0.85)"),
   WHITE_A80("rgba(255, 255, 255, 0.80)"),
   WHITE_A75("rgba(255, 255, 255, 0.75)"),
   WHITE_A70("rgba(255, 255, 255, 0.70)"),
   WHITE_A65("rgba(255, 255, 255, 0.65)"),
   WHITE_A60("rgba(255, 255, 255, 0.60)"),
   WHITE_A55("rgba(255, 255, 255, 0.55)"),
   WHITE_A50("rgba(255, 255, 255, 0.50)"),
   WHITE_A45("rgba(255, 255, 255, 0.45)"),
   WHITE_A40("rgba(255, 255, 255, 0.40)"),
   WHITE_A35("rgba(255, 255, 255, 0.35)"),
   WHITE_A30("rgba(255, 255, 255, 0.30)"),
   WHITE_A25("rgba(255, 255, 255, 0.25)"),
   WHITE_A20("rgba(255, 255, 255, 0.20)"),
   WHITE_A15("rgba(255, 255, 255, 0.15)"),
   WHITE_A10("rgba(255, 255, 255, 0.10)"),
   WHITE_A05("rgba(255, 255, 255, 0.05)"),
   BLUE_95("#E8F1FF"),
   BLUE_90("#D1E4FF"),
   BLUE_85("#B8D6FF"),
   BLUE_80("#9DC9FF"),
   BLUE_75("#7EBDFF"),
   BLUE_70("#56B0FF"),
   BLUE_65("#00A4FD"),
   BLUE_60("#0096E8"),
   BLUE_55("#0088D4"),
   BLUE_50("#007BC0"),
   BLUE_45("#006EAD"),
   BLUE_40("#00629A"),
   BLUE_35("#005587"),
   BLUE_30("#004975"),
   BLUE_25("#003E64"),
   BLUE_20("#003253"),
   BLUE_15("#002742"),
   BLUE_10("#001D33"),
   BLUE_05("#001222"),
   GRAY_95("#EFF1F2"),
   GRAY_90("#E0E2E5"),
   GRAY_85("#D0D4D8"),
   GRAY_80("#C1C7CC"),
   GRAY_75("#B2B9C0"),
   GRAY_70("#A4ABB3"),
   GRAY_65("#979EA4"),
   GRAY_60("#8A9097"),
   GRAY_55("#7D8389"),
   GRAY_50("#71767C"),
   GRAY_45("#656A6F"),
   GRAY_40("#595E62"),
   GRAY_35("#4E5256"),
   GRAY_30("#43464A"),
   GRAY_25("#383B3E"),
   GRAY_20("#2E3033"),
   GRAY_15("#232628"),
   GRAY_10("#1A1C1D"),
   GRAY_05("#101112"),
   GREEN_95("#E2F5E7"),
   GREEN_90("#B8EFC9"),
   GREEN_85("#9BE4B3"),
   GREEN_80("#86D7A2"),
   GREEN_75("#72CA92"),
   GREEN_70("#5EBD82"),
   GREEN_65("#4AB073"),
   GREEN_60("#37A264"),
   GREEN_55("#219557"),
   GREEN_50("#00884A"),
   GREEN_45("#007A42"),
   GREEN_40("#006C3A"),
   GREEN_35("#005F32"),
   GREEN_30("#00512A"),
   GREEN_25("#004523"),
   GREEN_20("#00381B"),
   GREEN_15("#002C14"),
   GREEN_10("#00210E"),
   GREEN_05("#001507"),
   YELLOW_95("#FFEFD1"),
   YELLOW_90("#FFDF95"),
   YELLOW_85("#FFCF00"),
   YELLOW_80("#EEC100"),
   YELLOW_75("#DEB300"),
   YELLOW_70("#CDA600"),
   YELLOW_65("#BD9900"),
   YELLOW_60("#AD8C00"),
   YELLOW_55("#9E7F00"),
   YELLOW_50("#8F7300"),
   YELLOW_45("#806700"),
   YELLOW_40("#725B00"),
   YELLOW_35("#644F00"),
   YELLOW_30("#564400"),
   YELLOW_25("#493900"),
   YELLOW_20("#3C2E00"),
   YELLOW_15("#2F2400"),
   YELLOW_10("#231A00"),
   YELLOW_05("#171000"),
   RED_95("#FFECEC"),
   RED_90("#FFD9D9"),
   RED_85("#FFC6C6"),
   RED_80("#FFB2B2"),
   RED_75("#FF9D9D"),
   RED_70("#FF8787"),
   RED_65("#FF6E6F"),
   RED_60("#FF5152"),
   RED_55("#FF2124"),
   RED_50("#ED0007"),
   RED_45("#D50005"),
   RED_40("#BE0004"),
   RED_35("#A80003"),
   RED_30("#920002"),
   RED_25("#7D0002"),
   RED_20("#680001"),
   RED_15("#540001"),
   RED_10("#410000"),
   RED_05("#2D0000"),
   OK(GREEN_50),
   ERROR(RED_50),
   WARNING(YELLOW_85),
   INACTIVE(LIGHT_GRAY),
   LINE(GRAY_60),
   PRIMARY_BACKGROUND(WHITE),
   SECONDARY_BACKGROUND(GRAY_95),
   DARK__PRIMARY_BACKGROUND(GRAY_10),
   DARK__SECONDARY_BACKGROUND(GRAY_05),
   RED_TO_FUCHSIA(RED, FUCHSIA),
   FUCHSIA_TO_VIOLET(FUCHSIA, VIOLET),
   VIOLET_TO_DARK_BLUE(VIOLET, DARK_BLUE),
   DARK_BLUE_TO_LIGHT_BLUE(DARK_BLUE, LIGHT_BLUE),
   LIGHT_BLUE_TO_TURQUOISE(LIGHT_BLUE, TURQUOISE),
   TURQUOISE_TO_LIGHT_GREEN(TURQUOISE, LIGHT_GREEN),
   LIGHT_GREEN_TO_DARK_GREEN(LIGHT_GREEN, DARK_GREEN),
   YELLOW_85_TO_YELLOW_60(YELLOW_85, YELLOW_60);

   final Paint color;

   BdColor(String colorStr) {
      this.color = Color.web(colorStr);
   }

   BdColor(BdColor color) {
      this.color = color.get();
   }

   BdColor(BdColor fromColor, BdColor toColor) {
      this.color = new LinearGradient(
         0.0, 0.0, 1.0, 0.0, true, CycleMethod.NO_CYCLE, new Stop(0.0, (Color)fromColor.get()), new Stop(1.0, (Color)toColor.get())
      );
   }

   public Paint get() {
      return this.color;
   }

   public String getCssVariable() {
      return "bd-color--" + this.name().toLowerCase().replace("_", "-");
   }

   public String getBgStyleClass() {
      return "bd-bg--" + this.name().toLowerCase().replace("_", "-");
   }

   public String getFillStyleClass() {
      return "bd-fill--" + this.name().toLowerCase().replace("_", "-");
   }

   public static BdColor fromPaint(Paint paint) {
      return Arrays.stream(values()).filter(color -> Objects.equals(paint, color.get())).findAny().orElse(null);
   }
}
