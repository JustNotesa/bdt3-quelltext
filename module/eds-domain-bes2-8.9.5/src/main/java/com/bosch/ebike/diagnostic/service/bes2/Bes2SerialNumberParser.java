package com.bosch.ebike.diagnostic.service.bes2;

import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\"\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010?\u001a\u00020'2\u0006\u0010@\u001a\u00020'H\u0002J\u0012\u0010A\u001a\u0004\u0018\u00010'2\u0006\u0010@\u001a\u00020'H\u0002J\u0018\u0010B\u001a\u00020'2\u0006\u0010C\u001a\u00020\u00042\u0006\u0010D\u001a\u00020\u0004H\u0002J \u0010E\u001a\u00020'2\u0006\u0010C\u001a\u00020\u00042\u0006\u0010D\u001a\u00020\u00042\u0006\u0010F\u001a\u00020\u0004H\u0002J\u0010\u0010G\u001a\u00020'2\u0006\u0010H\u001a\u00020'H\u0002J\u0010\u0010I\u001a\u00020'2\u0006\u0010H\u001a\u00020'H\u0002J\u0018\u0010J\u001a\u00020'2\u0006\u0010D\u001a\u00020\u00042\u0006\u0010F\u001a\u00020\u0004H\u0002J\u0010\u0010K\u001a\u00020'2\u0006\u0010D\u001a\u00020\u0004H\u0002J\u0014\u0010L\u001a\u00060Mj\u0002`N2\u0006\u0010H\u001a\u00020'H\u0002J\u0010\u0010O\u001a\u0004\u0018\u00010'2\u0006\u0010P\u001a\u00020'J\u0010\u0010Q\u001a\u0004\u0018\u00010'2\u0006\u0010P\u001a\u00020'J\u000e\u0010R\u001a\u00020'2\u0006\u0010P\u001a\u00020'J\u000e\u0010S\u001a\u00020'2\u0006\u0010P\u001a\u00020'J\u0010\u0010T\u001a\u0004\u0018\u00010'2\u0006\u0010P\u001a\u00020'J\u0010\u0010U\u001a\u0004\u0018\u00010'2\u0006\u0010P\u001a\u00020'J\u0010\u0010V\u001a\u0004\u0018\u00010'2\u0006\u0010P\u001a\u00020'J\u000e\u0010W\u001a\u00020'2\u0006\u0010P\u001a\u00020'J\u000e\u0010X\u001a\u00020'2\u0006\u0010P\u001a\u00020'J\u000e\u0010Y\u001a\u00020'2\u0006\u0010P\u001a\u00020'J\u000e\u0010Z\u001a\u00020'2\u0006\u0010P\u001a\u00020'R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020'X\u0082T\u00a2\u0006\u0002\n\u0000R\u0016\u0010/\u001a\n 1*\u0004\u0018\u00010000X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006[",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2SerialNumberParser;",
         "",
         "()V",
         "BAS_HEX_STRING_LEN",
         "",
         "BAS_START_TO_WRITE",
         "BAS_STOP_TO_WRITE",
         "BCT_DAILY_COUNTER_START",
         "BCT_DATE_DAY_START",
         "BCT_DATE_YEAR_START",
         "BCT_HEX_STRING_LEN",
         "BCT_TESTER_START",
         "BMS_DAILY_COUNTER_START",
         "BMS_DATE_DAY_START",
         "BMS_DATE_MONTH_START",
         "BMS_DATE_YEAR_START",
         "BMS_HEX_STRING_LEN",
         "BMS_PRODUCTION_PLANT_START",
         "BMS_TESTER_START",
         "BUI27X_DAILY_COUNTER_START",
         "BUI27X_DATE_YEAR_START",
         "BUI27X_HEX_STRING_LEN",
         "BUI27X_NOT_USED_START",
         "BUI27X_PRODUCT_LINE_START",
         "DATE_YYMM_APRIL2014",
         "DATE_YYMM_JULY2015",
         "DU_DAILY_COUNTER_START",
         "DU_DAILY_COUNTER_START_CLASSIC",
         "DU_DATE_DAY_START",
         "DU_DATE_DAY_START_CLASSIC",
         "DU_DATE_YEAR_START",
         "DU_DATE_YEAR_START_CLASSIC",
         "DU_HEX_STRING_LEN_CLASSIC",
         "DU_HEX_STRING_LEN_VICTOR",
         "DU_PRODUCTION_PLANT_START",
         "DU_PRODUCTION_PLANT_START_CLASSIC",
         "DU_TESTER_START",
         "DU_TESTER_START_CLASSIC",
         "ERROR_PARSING_SERIAL_NUMBER",
         "",
         "ESHIFT_HEX_STRING_LEN",
         "ESHIFT_SHIMANO_HEX_STRING_LEN",
         "ESHIFT_SHIMANO_START_TO_WRITE",
         "ESHIFT_SHIMANO_STOP_TO_WRITE",
         "ESHIFT_START_TO_WRITE",
         "ESHIFT_STOP_TO_WRITE",
         "HEX_PREFIX",
         "LOGGER",
         "Lorg/slf4j/Logger;",
         "kotlin.jvm.PlatformType",
         "MONTH_DECISION",
         "MONTH_OFFSET_16",
         "MONTH_OFFSET_36",
         "MONTH_OFFSET_48",
         "MONTH_OFFSET_68",
         "MONTH_OFFSET_80",
         "YEAR_07",
         "YEAR_10",
         "YEAR_14",
         "YEAR_20",
         "YEAR_30",
         "YEAR_90",
         "YEAR_MULTIPLIER",
         "cryptDateDUymmdd",
         "dateDdmmyy",
         "cryptDateYmmdd",
         "getProductlineBmsClassic",
         "productPlant",
         "tester",
         "getProductlineBmsVictor",
         "dateYymm",
         "getProductlineDuClassic",
         "serialNumber",
         "getProductlineDuVictor",
         "getProductlineForPlant0",
         "getProductlineForPlant7971",
         "getSerialNumberHeaderVictor",
         "Ljava/lang/StringBuilder;",
         "Lkotlin/text/StringBuilder;",
         "getSerialnumberBas100",
         "hexSerialNumber",
         "getSerialnumberBct",
         "getSerialnumberBmsClassic",
         "getSerialnumberBmsVictor",
         "getSerialnumberBui21x",
         "getSerialnumberBui27x",
         "getSerialnumberBui33x",
         "getSerialnumberDuClassic",
         "getSerialnumberDuVictor",
         "getSerialnumberEShiftGeneral",
         "getSerialnumberEShiftShimano",
         "eds-domain-bes2"
   }
)
public final class Bes2SerialNumberParser {
   @NotNull
   public static final Bes2SerialNumberParser INSTANCE = new Bes2SerialNumberParser();
   private static final int YEAR_07 = 7;
   private static final int YEAR_10 = 10;
   private static final int YEAR_14 = 14;
   private static final int YEAR_20 = 20;
   private static final int YEAR_30 = 30;
   private static final int YEAR_90 = 90;
   private static final int YEAR_MULTIPLIER = 100;
   private static final int MONTH_DECISION = 5;
   private static final int MONTH_OFFSET_16 = 16;
   private static final int MONTH_OFFSET_48 = 48;
   private static final int MONTH_OFFSET_36 = 36;
   private static final int MONTH_OFFSET_68 = 68;
   private static final int MONTH_OFFSET_80 = 80;
   @NotNull
   private static final String HEX_PREFIX = "0x";
   private static final int DATE_YYMM_APRIL2014 = 1404;
   private static final int DATE_YYMM_JULY2015 = 1507;
   private static final int DU_HEX_STRING_LEN_CLASSIC = 24;
   private static final int DU_HEX_STRING_LEN_VICTOR = 26;
   private static final int DU_PRODUCTION_PLANT_START = 0;
   private static final int DU_TESTER_START = 3;
   private static final int DU_DAILY_COUNTER_START = 7;
   private static final int DU_DATE_DAY_START = 11;
   private static final int DU_DATE_YEAR_START = 15;
   private static final int DU_PRODUCTION_PLANT_START_CLASSIC = 1;
   private static final int DU_TESTER_START_CLASSIC = 4;
   private static final int DU_DAILY_COUNTER_START_CLASSIC = 8;
   private static final int DU_DATE_DAY_START_CLASSIC = 12;
   private static final int DU_DATE_YEAR_START_CLASSIC = 16;
   private static final int BMS_HEX_STRING_LEN = 24;
   private static final int BMS_PRODUCTION_PLANT_START = 0;
   private static final int BMS_TESTER_START = 4;
   private static final int BMS_DAILY_COUNTER_START = 8;
   private static final int BMS_DATE_DAY_START = 12;
   private static final int BMS_DATE_MONTH_START = 14;
   private static final int BMS_DATE_YEAR_START = 16;
   private static final int BUI27X_HEX_STRING_LEN = 11;
   private static final int BUI27X_DATE_YEAR_START = 0;
   private static final int BUI27X_DAILY_COUNTER_START = 5;
   private static final int BUI27X_PRODUCT_LINE_START = 9;
   private static final int BUI27X_NOT_USED_START = 11;
   private static final int BAS_HEX_STRING_LEN = 24;
   private static final int BAS_START_TO_WRITE = 0;
   private static final int BAS_STOP_TO_WRITE = 24;
   private static final int BCT_HEX_STRING_LEN = 26;
   private static final int BCT_TESTER_START = 4;
   private static final int BCT_DAILY_COUNTER_START = 8;
   private static final int BCT_DATE_DAY_START = 12;
   private static final int BCT_DATE_YEAR_START = 16;
   private static final int ESHIFT_SHIMANO_HEX_STRING_LEN = 12;
   private static final int ESHIFT_SHIMANO_START_TO_WRITE = 0;
   private static final int ESHIFT_SHIMANO_STOP_TO_WRITE = 12;
   private static final int ESHIFT_HEX_STRING_LEN = 8;
   private static final int ESHIFT_START_TO_WRITE = 0;
   private static final int ESHIFT_STOP_TO_WRITE = 8;
   private static final Logger LOGGER = LoggerFactory.getLogger(Bes2SerialNumberParser.class);
   @NotNull
   private static final String ERROR_PARSING_SERIAL_NUMBER = "Error parsing serial number {}";

   private Bes2SerialNumberParser() {
   }

   @NotNull
   public final String getSerialnumberDuVictor(@NotNull String hexSerialNumber) {
      Intrinsics.checkNotNullParameter(hexSerialNumber, "hexSerialNumber");
      String serialNumber = StringUtils.replace(hexSerialNumber, "0x", "");

      try {
         if (StringUtils.length(serialNumber) >= 26) {
            Intrinsics.checkNotNullExpressionValue(serialNumber, "serialNumber");
            String dateOrTester = serialNumber.substring(11, 17);
            Intrinsics.checkNotNullExpressionValue(dateOrTester, "this as java.lang.String\u2026ing(startIndex, endIndex)");
            String encryptedDate = this.cryptDateDUymmdd(dateOrTester);
            dateOrTester = serialNumber.substring(7, 11);
            Intrinsics.checkNotNullExpressionValue(dateOrTester, "this as java.lang.String\u2026ing(startIndex, endIndex)");
            return encryptedDate + " " + dateOrTester + this.getProductlineDuVictor(serialNumber);
         }
      } catch (NumberFormatException e) {
         LOGGER.error("Error parsing serial number {}", serialNumber, e);
      }

      Intrinsics.checkNotNullExpressionValue(serialNumber, "serialNumber");
      return serialNumber;
   }

   @NotNull
   public final String getSerialnumberDuClassic(@NotNull String hexSerialNumber) {
      Intrinsics.checkNotNullParameter(hexSerialNumber, "hexSerialNumber");
      String serialNumber = StringUtils.replace(hexSerialNumber, "0x", "");

      try {
         if (StringUtils.length(serialNumber) >= 24) {
            Intrinsics.checkNotNullExpressionValue(serialNumber, "serialNumber");
            String dateOrTester = serialNumber.substring(12, 18);
            Intrinsics.checkNotNullExpressionValue(dateOrTester, "this as java.lang.String\u2026ing(startIndex, endIndex)");
            String encryptedDate = this.cryptDateDUymmdd(dateOrTester);
            dateOrTester = serialNumber.substring(8, 12);
            Intrinsics.checkNotNullExpressionValue(dateOrTester, "this as java.lang.String\u2026ing(startIndex, endIndex)");
            return encryptedDate + " " + dateOrTester + this.getProductlineDuClassic(serialNumber);
         }
      } catch (NumberFormatException e) {
         LOGGER.error("Error parsing serial number {}", serialNumber, e);
      }

      Intrinsics.checkNotNullExpressionValue(serialNumber, "serialNumber");
      return serialNumber;
   }

   private final String getProductlineDuVictor(String serialNumber) {
      String productlineOrTester = serialNumber.substring(0, 3);
      Intrinsics.checkNotNullExpressionValue(productlineOrTester, "this as java.lang.String\u2026ing(startIndex, endIndex)");
      if (StringUtils.equals(productlineOrTester, "300")) {
         productlineOrTester = serialNumber.substring(3, 7);
         Intrinsics.checkNotNullExpressionValue(productlineOrTester, "this as java.lang.String\u2026ing(startIndex, endIndex)");
         int tester = Integer.parseInt(productlineOrTester, CharsKt.checkRadix(10));
         switch (tester) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
               String formatString = " %s";
               Object[] formatArgs = new Object[]{tester};
               formatArgs = formatArgs;
               productlineOrTester = String.format(formatString, Arrays.copyOf(formatArgs, formatArgs.length));
               Intrinsics.checkNotNullExpressionValue(productlineOrTester, "format(format, *args)");
               return productlineOrTester;
            case 5039:
               return " 1";
            case 5043:
               return " 2";
            case 5047:
               return " 3";
         }
      }

      return "";
   }

   private final String getProductlineDuClassic(String serialNumber) {
      String productlineOrTester = serialNumber.substring(1, 4);
      Intrinsics.checkNotNullExpressionValue(productlineOrTester, "this as java.lang.String\u2026ing(startIndex, endIndex)");
      String productlineCode = productlineOrTester;
      switch (productlineCode.hashCode()) {
         case 47757:
            if (!productlineCode.equals("030")) {
               return "";
            }
            break;
         case 49624:
            if (productlineCode.equals("217")) {
               return " 9";
            }

            return "";
         case 49741:
            if (productlineCode.equals("250")) {
               return " 9";
            }

            return "";
         case 50547:
            if (!productlineCode.equals("300")) {
               return "";
            }
            break;
         case 50738:
            if (productlineCode.equals("365")) {
               return " 8";
            }

            return "";
         case 56441:
            if (!productlineCode.equals("944")) {
               return "";
            }
            break;
         default:
            return "";
      }

      productlineOrTester = serialNumber.substring(4, 8);
      Intrinsics.checkNotNullExpressionValue(productlineOrTester, "this as java.lang.String\u2026ing(startIndex, endIndex)");
      int tester = Integer.parseInt(productlineOrTester, CharsKt.checkRadix(10));
      switch (tester) {
         case 1:
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
            String formatString = " %s";
            Object[] formatArgs = new Object[]{tester};
            formatArgs = formatArgs;
            productlineOrTester = String.format(formatString, Arrays.copyOf(formatArgs, formatArgs.length));
            Intrinsics.checkNotNullExpressionValue(productlineOrTester, "format(format, *args)");
            return productlineOrTester;
         case 5039:
            return " 1";
         case 5043:
            return " 2";
         case 5047:
            return " 3";
         default:
            return "";
      }
   }

   @NotNull
   public final String getSerialnumberBmsClassic(@NotNull String hexSerialNumber) {
      Intrinsics.checkNotNullParameter(hexSerialNumber, "hexSerialNumber");
      String serialNumber = StringUtils.replace(hexSerialNumber, "0x", "");

      try {
         if (StringUtils.length(serialNumber) >= 24) {
            Intrinsics.checkNotNullExpressionValue(serialNumber, "serialNumber");
            StringBuilder serialNoBuilder = this.getSerialNumberHeaderVictor(serialNumber);
            String serialNumberText = serialNumber.substring(0, 4);
            Intrinsics.checkNotNullExpressionValue(serialNumberText, "this as java.lang.String\u2026ing(startIndex, endIndex)");
            int productPlant = Integer.parseInt(serialNumberText, CharsKt.checkRadix(10));
            serialNumberText = serialNumber.substring(4, 8);
            Intrinsics.checkNotNullExpressionValue(serialNumberText, "this as java.lang.String\u2026ing(startIndex, endIndex)");
            int tester = Integer.parseInt(serialNumberText, CharsKt.checkRadix(10));
            String productLine = this.getProductlineBmsClassic(productPlant, tester);
            if (StringUtils.isNotBlank(productLine)) {
               serialNoBuilder.append(" ").append(productLine);
            }

            serialNumberText = serialNoBuilder.toString();
            Intrinsics.checkNotNullExpressionValue(serialNumberText, "serialNoBuilder.toString()");
            return serialNumberText;
         }
      } catch (NumberFormatException e) {
         LOGGER.error("Error parsing serial number {}", serialNumber, e);
      }

      Intrinsics.checkNotNullExpressionValue(serialNumber, "serialNumber");
      return serialNumber;
   }

   @NotNull
   public final String getSerialnumberBmsVictor(@NotNull String hexSerialNumber) {
      Intrinsics.checkNotNullParameter(hexSerialNumber, "hexSerialNumber");
      String serialNumber = StringUtils.replace(hexSerialNumber, "0x", "");

      try {
         if (StringUtils.length(serialNumber) >= 24) {
            Intrinsics.checkNotNullExpressionValue(serialNumber, "serialNumber");
            StringBuilder serialNoBuilder = this.getSerialNumberHeaderVictor(serialNumber);
            String serialNumberText = serialNumber.substring(0, 4);
            Intrinsics.checkNotNullExpressionValue(serialNumberText, "this as java.lang.String\u2026ing(startIndex, endIndex)");
            int productPlant = Integer.parseInt(serialNumberText, CharsKt.checkRadix(10));
            serialNumberText = serialNumber.substring(4, 8);
            Intrinsics.checkNotNullExpressionValue(serialNumberText, "this as java.lang.String\u2026ing(startIndex, endIndex)");
            int tester = Integer.parseInt(serialNumberText, CharsKt.checkRadix(10));
            serialNumberText = serialNumber.substring(16, 18);
            Intrinsics.checkNotNullExpressionValue(serialNumberText, "this as java.lang.String\u2026ing(startIndex, endIndex)");
            String yearPart = serialNumber.substring(14, 16);
            Intrinsics.checkNotNullExpressionValue(yearPart, "this as java.lang.String\u2026ing(startIndex, endIndex)");
            int date = Integer.parseInt(serialNumberText + yearPart);
            String productLine = this.getProductlineBmsVictor(productPlant, tester, date);
            if (StringUtils.isNotBlank(productLine)) {
               serialNoBuilder.append(" ").append(productLine);
            }

            serialNumberText = serialNoBuilder.toString();
            Intrinsics.checkNotNullExpressionValue(serialNumberText, "serialNoBuilder.toString()");
            return serialNumberText;
         }
      } catch (NumberFormatException e) {
         LOGGER.error("Error parsing serial number {}", serialNumber, e);
      }

      Intrinsics.checkNotNullExpressionValue(serialNumber, "serialNumber");
      return serialNumber;
   }

   private final StringBuilder getSerialNumberHeaderVictor(String serialNumber) {
      StringBuilder serialNoBuilder = new StringBuilder();
      String datePart = serialNumber.substring(12, 18);
      Intrinsics.checkNotNullExpressionValue(datePart, "this as java.lang.String\u2026ing(startIndex, endIndex)");
      serialNoBuilder.append(this.cryptDateYmmdd(datePart)).append(" ").append(serialNumber, 8, 12);
      return serialNoBuilder;
   }

   @Nullable
   public final String getSerialnumberBui21x(@NotNull String hexSerialNumber) {
      Intrinsics.checkNotNullParameter(hexSerialNumber, "hexSerialNumber");
      return this.getSerialnumberBui27x(hexSerialNumber);
   }

   @Nullable
   public final String getSerialnumberBui33x(@NotNull String hexSerialNumber) {
      Intrinsics.checkNotNullParameter(hexSerialNumber, "hexSerialNumber");
      return this.getSerialnumberBui27x(hexSerialNumber);
   }

   @Nullable
   public final String getSerialnumberBui27x(@NotNull String hexSerialNumber) {
      Intrinsics.checkNotNullParameter(hexSerialNumber, "hexSerialNumber");
      String serialNumber = StringUtils.replace(hexSerialNumber, "0x", "");
      String serialNumberText;
      if (StringUtils.length(serialNumber) >= 11) {
         Intrinsics.checkNotNullExpressionValue(serialNumber, "serialNumber");
         serialNumberText = serialNumber.substring(0, 5);
         Intrinsics.checkNotNullExpressionValue(serialNumberText, "this as java.lang.String\u2026ing(startIndex, endIndex)");
         String dailyCounterPart = serialNumber.substring(5, 9);
         Intrinsics.checkNotNullExpressionValue(dailyCounterPart, "this as java.lang.String\u2026ing(startIndex, endIndex)");
         String productlinePart = serialNumber.substring(9, 11);
         Intrinsics.checkNotNullExpressionValue(productlinePart, "this as java.lang.String\u2026ing(startIndex, endIndex)");
         serialNumberText = serialNumberText + " " + dailyCounterPart + " " + productlinePart;
      } else {
         serialNumberText = serialNumber;
      }

      return serialNumberText;
   }

   @Nullable
   public final String getSerialnumberBas100(@NotNull String hexSerialNumber) {
      Intrinsics.checkNotNullParameter(hexSerialNumber, "hexSerialNumber");
      String serialNumber = StringUtils.removeStart(hexSerialNumber, "0x");
      return StringUtils.length(serialNumber) >= 24 ? StringUtils.substring(serialNumber, 0, 24) : hexSerialNumber;
   }

   @Nullable
   public final String getSerialnumberBct(@NotNull String hexSerialNumber) {
      Intrinsics.checkNotNullParameter(hexSerialNumber, "hexSerialNumber");
      String serialNumber = StringUtils.replace(hexSerialNumber, "0x", "");

      try {
         if (StringUtils.length(serialNumber) >= 26) {
            Intrinsics.checkNotNullExpressionValue(serialNumber, "serialNumber");
            String dateOrTester = serialNumber.substring(12, 18);
            Intrinsics.checkNotNullExpressionValue(dateOrTester, "this as java.lang.String\u2026ing(startIndex, endIndex)");
            String encryptedDate = this.cryptDateYmmdd(dateOrTester);
            dateOrTester = serialNumber.substring(8, 12);
            Intrinsics.checkNotNullExpressionValue(dateOrTester, "this as java.lang.String\u2026ing(startIndex, endIndex)");
            String plantPart = serialNumber.substring(4, 8);
            Intrinsics.checkNotNullExpressionValue(plantPart, "this as java.lang.String\u2026ing(startIndex, endIndex)");
            return encryptedDate + " " + dateOrTester + " " + plantPart;
         }
      } catch (NumberFormatException e) {
         LOGGER.error("Error parsing serial number {}", serialNumber, e);
      }

      return serialNumber;
   }

   @NotNull
   public final String getSerialnumberEShiftShimano(@NotNull String hexSerialNumber) {
      Intrinsics.checkNotNullParameter(hexSerialNumber, "hexSerialNumber");
      String serialNumber = StringUtils.replace(hexSerialNumber, "0x", "");
      serialNumber = StringUtils.replace(serialNumber, " ", "");
      if (StringUtils.length(serialNumber) >= 12) {
         serialNumber = StringUtils.lowerCase(serialNumber);
         String shimanoSerialNumber = StringUtils.substring(serialNumber, 0, 12);
         Intrinsics.checkNotNullExpressionValue(shimanoSerialNumber, "substring(serialNumber, \u2026FT_SHIMANO_STOP_TO_WRITE)");
         return shimanoSerialNumber;
      } else {
         return hexSerialNumber;
      }
   }

   @NotNull
   public final String getSerialnumberEShiftGeneral(@NotNull String hexSerialNumber) {
      Intrinsics.checkNotNullParameter(hexSerialNumber, "hexSerialNumber");
      String serialNumber = StringUtils.replace(hexSerialNumber, "0x", "");
      serialNumber = StringUtils.replace(serialNumber, " ", "");
      if (StringUtils.length(serialNumber) >= 8) {
         serialNumber = StringUtils.substring(serialNumber, 0, 8);

         String serialNumberText;
         try {
            Intrinsics.checkNotNullExpressionValue(serialNumber, "serialNumber");
            serialNumberText = serialNumber;
            byte e = 16;
            int serialNumberValue = Integer.parseInt(serialNumberText, CharsKt.checkRadix(e));
            e = 10;
            String decimalSerialNumber = Integer.toString(serialNumberValue, CharsKt.checkRadix(e));
            Intrinsics.checkNotNullExpressionValue(decimalSerialNumber, "toString(this, checkRadix(radix))");
            serialNumberText = decimalSerialNumber;
         } catch (NumberFormatException e) {
            serialNumberText = hexSerialNumber;
         }

         return serialNumberText;
      } else {
         return hexSerialNumber;
      }
   }

   private final String getProductlineBmsClassic(int productPlant, int tester) {
      String productline = "";
      if (productPlant == 944 && tester == 5011) {
         productline = "1";
      } else if (productPlant == 0 && tester == 5011) {
         productline = "2";
      } else if (productPlant == 944 && tester == 5044) {
         productline = "3";
      }

      return productline;
   }

   private final String getProductlineBmsVictor(int productPlant, int tester, int dateYymm) {
      String productline = "";
      switch (productPlant) {
         case 0:
            productline = this.getProductlineForPlant0(tester, dateYymm);
            break;
         case 944:
            if (dateYymm < 1404) {
               productline = "1";
            } else if (dateYymm < 1507) {
               productline = "01";
            }
            break;
         case 7971:
            if (dateYymm >= 1507) {
               productline = this.getProductlineForPlant7971(tester);
            }
      }

      return productline;
   }

   private final String getProductlineForPlant7971(int tester) {
      String productline = "";
      switch (tester) {
         case 10:
         case 20:
         case 30:
         case 40:
         case 50:
         case 60:
         case 70:
            String formatString = "1%d";
            Object[] formatArgs = new Object[]{tester / 10};
            formatArgs = formatArgs;
            String formattedProductline = String.format(formatString, Arrays.copyOf(formatArgs, formatArgs.length));
            Intrinsics.checkNotNullExpressionValue(formattedProductline, "format(format, *args)");
            productline = formattedProductline;
         default:
            return productline;
      }
   }

   private final String getProductlineForPlant0(int tester, int dateYymm) {
      String productline = "";
      switch (tester) {
         case 10:
            productline = dateYymm < 1404 ? "4" : "04";
            break;
         case 20:
         case 30:
            String productlineValue;
            if (dateYymm >= 1507) {
               String formatString = "0%d";
               Object[] formatArgs = new Object[]{tester / 10};
               formatArgs = formatArgs;
               productlineValue = String.format(formatString, Arrays.copyOf(formatArgs, formatArgs.length));
               Intrinsics.checkNotNullExpressionValue(productlineValue, "format(format, *args)");
            } else {
               productlineValue = "";
            }

            productline = productlineValue;
            break;
         case 40:
         case 50:
         case 60:
         case 70:
         case 80:
            String productlineOffsetValue;
            if (dateYymm >= 1507) {
               String formatString = "0%d";
               Object[] formatArgs = new Object[]{tester / 10 + 1};
               formatArgs = formatArgs;
               productlineOffsetValue = String.format(formatString, Arrays.copyOf(formatArgs, formatArgs.length));
               Intrinsics.checkNotNullExpressionValue(productlineOffsetValue, "format(format, *args)");
            } else {
               productlineOffsetValue = "";
            }

            productline = productlineOffsetValue;
            break;
         case 5011:
            if (dateYymm < 1404) {
               productline = "2";
            } else if (dateYymm < 1507) {
               productline = "02";
            }
            break;
         case 5044:
            if (dateYymm < 1404) {
               productline = "3";
            } else if (dateYymm < 1507) {
               productline = "03";
            }
      }

      return productline;
   }

   private final String cryptDateYmmdd(String dateDdmmyy) {
      if (StringUtils.length(dateDdmmyy) >= 6) {
         String datePart = dateDdmmyy.substring(4, 6);
         Intrinsics.checkNotNullExpressionValue(datePart, "this as java.lang.String\u2026ing(startIndex, endIndex)");
         int year = Integer.parseInt(datePart, CharsKt.checkRadix(10));
         datePart = dateDdmmyy.substring(2, 4);
         Intrinsics.checkNotNullExpressionValue(datePart, "this as java.lang.String\u2026ing(startIndex, endIndex)");
         int month = Integer.parseInt(datePart, CharsKt.checkRadix(10));
         int date = 0;
         if (year < 10) {
            date = year * 100 + month + 80;
         } else if (year < 14) {
            date = (year - 10) * 100 + month;
         } else if (year < 20) {
            date = (year - 10) * 100;
            date = month < 5 ? date + month + 16 : date + month + 48;
         } else {
            date = (year - 20) * 100;
            date = month < 5 ? date + month + 36 : date + month + 68;
         }

         String formatString = "%03d";
         Object[] formatArgs = new Object[]{date};
         formatArgs = formatArgs;
         datePart = String.format(formatString, Arrays.copyOf(formatArgs, formatArgs.length));
         Intrinsics.checkNotNullExpressionValue(datePart, "format(format, *args)");
         String code = datePart;
         String dayPart = dateDdmmyy.substring(0, 2);
         Intrinsics.checkNotNullExpressionValue(dayPart, "this as java.lang.String\u2026ing(startIndex, endIndex)");
         return code + dayPart;
      } else {
         return null;
      }
   }

   private final String cryptDateDUymmdd(String dateDdmmyy) {
      String datePart = dateDdmmyy.substring(4, 6);
      Intrinsics.checkNotNullExpressionValue(datePart, "this as java.lang.String\u2026ing(startIndex, endIndex)");
      int year = Integer.parseInt(datePart, CharsKt.checkRadix(10));
      datePart = dateDdmmyy.substring(2, 4);
      Intrinsics.checkNotNullExpressionValue(datePart, "this as java.lang.String\u2026ing(startIndex, endIndex)");
      int month = Integer.parseInt(datePart, CharsKt.checkRadix(10));
      int date = 0;
      if (30 <= year ? year < 90 : false) {
         char[] yearCharArrayRaw = String.valueOf(year).toCharArray();
         Intrinsics.checkNotNullExpressionValue(yearCharArrayRaw, "this as java.lang.String).toCharArray()");
         char[] yearCharArray = yearCharArrayRaw;
         int secondDigit = Character.getNumericValue(yearCharArray[0]) + 7;
         String yearMonth = yearCharArray[1] + Integer.toHexString(secondDigit) + Integer.toHexString(month);
         String yearMonthValue = yearMonth;
         Locale locale = Locale.getDefault();
         Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
         datePart = yearMonthValue.toUpperCase(locale);
         Intrinsics.checkNotNullExpressionValue(datePart, "this as java.lang.String).toUpperCase(locale)");
         String dayPart = dateDdmmyy.substring(0, 2);
         Intrinsics.checkNotNullExpressionValue(dayPart, "this as java.lang.String\u2026ing(startIndex, endIndex)");
         return datePart + dayPart;
      }

      if (7 <= year ? year < 10 : false) {
         date = year * 100 + 80 + month;
      }

      if (10 <= year ? year < 14 : false) {
         date = (year - 10) * 100 + month;
      }

      if (14 <= year ? year < 20 : false) {
         date = (year - 10) * 100;
         date += (month < 5 ? 16 : 48) + month;
      }

      if (20 <= year ? year < 30 : false) {
         date = (year - 20) * 100;
         date += (month < 5 ? 36 : 68) + month;
      }

      String yearMonth = "%03d";
      Object[] formatArgs = new Object[]{date};
      formatArgs = formatArgs;
      datePart = String.format(yearMonth, Arrays.copyOf(formatArgs, formatArgs.length));
      Intrinsics.checkNotNullExpressionValue(datePart, "format(format, *args)");
      String code = datePart;
      String dayPart = dateDdmmyy.substring(0, 2);
      Intrinsics.checkNotNullExpressionValue(dayPart, "this as java.lang.String\u2026ing(startIndex, endIndex)");
      return code + dayPart;
   }
}
