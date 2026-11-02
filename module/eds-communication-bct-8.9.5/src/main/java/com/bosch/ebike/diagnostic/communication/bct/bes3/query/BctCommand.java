package com.bosch.ebike.diagnostic.communication.bct.bes3.query;

import com.google.common.base.CaseFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b \b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B%\b\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J\u0006\u0010\u0011\u001a\u00020\u0003J\u0006\u0010\u0012\u001a\u00020\u0013R\"\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fj\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2\u00a8\u00063",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/query/BctCommand;",
         "",
         "responsePayloadSize",
         "",
         "queryPayloadClass",
         "Lkotlin/reflect/KClass;",
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/query/QueryPayload;",
         "(Ljava/lang/String;ILjava/lang/Integer;Lkotlin/reflect/KClass;)V",
         "getQueryPayloadClass",
         "()Lkotlin/reflect/KClass;",
         "setQueryPayloadClass",
         "(Lkotlin/reflect/KClass;)V",
         "getResponsePayloadSize",
         "()Ljava/lang/Integer;",
         "setResponsePayloadSize",
         "(Ljava/lang/Integer;)V",
         "Ljava/lang/Integer;",
         "asInt",
         "pretty",
         "",
         "GET_PART_NUMBER_BBP",
         "GET_SERIAL_NUMBER_BBP",
         "GET_PRODUCT_CODE_BBP",
         "GET_PRODUCT_NAME_BBP",
         "GET_BOOTLOADER_VERSION_BBP",
         "GET_APPLICATION_VERSION_BBP",
         "GET_HARDWARE_VERSION_BBP",
         "GET_MANUFACTURING_DATE_BBP",
         "GET_LAST_BIKE_ID",
         "GET_FULL_CHARGE_CYCLES",
         "GET_NOM_CAPACITY",
         "GET_MEAS_CAPACITY",
         "GET_SOC",
         "GET_SERIAL_NUMBER_BCT",
         "GET_HARDWARE_VERSION_BCT",
         "GET_SOFTWARE_VERSION_BCT",
         "GET_PART_NUMBER_BCT",
         "TRIGGER",
         "GET_RUNTIME",
         "GET_STATUS",
         "GET_ERROR_STRING",
         "GET_NUMBER_OF_ISSUES",
         "READ_ISSUE",
         "DELETE_ISSUE",
         "READ_BCT_MINING_DATA",
         "ENABLE_EOL_MODE",
         "EOL_TESTER_COMMAND",
         "EASTER_EGG",
         "DEBUG_COMMAND",
         "GET_DISPLAY_SOC",
         "UNKNOWN",
         "eds-communication-bct"
   }
)
public enum BctCommand {
   GET_PART_NUMBER_BBP(null, null, 3, null),
   GET_SERIAL_NUMBER_BBP(null, null, 3, null),
   GET_PRODUCT_CODE_BBP(null, null, 3, null),
   GET_PRODUCT_NAME_BBP(null, null, 3, null),
   GET_BOOTLOADER_VERSION_BBP(null, null, 3, null),
   GET_APPLICATION_VERSION_BBP(null, null, 3, null),
   GET_HARDWARE_VERSION_BBP(null, null, 3, null),
   GET_MANUFACTURING_DATE_BBP(null, null, 3, null),
   GET_LAST_BIKE_ID(16, null, 2, null),
   GET_FULL_CHARGE_CYCLES(2, null, 2, null),
   GET_NOM_CAPACITY(2, null, 2, null),
   GET_MEAS_CAPACITY(2, null, 2, null),
   GET_SOC(1, null, 2, null),
   GET_SERIAL_NUMBER_BCT(null, null, 3, null),
   GET_HARDWARE_VERSION_BCT(null, null, 3, null),
   GET_SOFTWARE_VERSION_BCT(null, null, 3, null),
   GET_PART_NUMBER_BCT(null, null, 3, null),
   TRIGGER(0, Reflection.getOrCreateKotlinClass(BctTrigger.class)),
   GET_RUNTIME(2, Reflection.getOrCreateKotlinClass(BctRuntime.class)),
   GET_STATUS(3, null, 2, null),
   GET_ERROR_STRING(null, null, 3, null),
   GET_NUMBER_OF_ISSUES(1, null, 2, null),
   READ_ISSUE(6, Reflection.getOrCreateKotlinClass(IntQueryPayload.class)),
   DELETE_ISSUE(0, Reflection.getOrCreateKotlinClass(IntQueryPayload.class)),
   READ_BCT_MINING_DATA(5, Reflection.getOrCreateKotlinClass(Bes3BctDatamining.class)),
   ENABLE_EOL_MODE(0, null, 2, null),
   EOL_TESTER_COMMAND(null, null, 3, null),
   EASTER_EGG(null, null, 3, null),
   DEBUG_COMMAND(null, null, 3, null),
   GET_DISPLAY_SOC(1, null, 2, null),
   UNKNOWN(null, null, 3, null);

   @Nullable
   private Integer responsePayloadSize;
   @NotNull
   private KClass<? extends QueryPayload> queryPayloadClass;
   private static final BctCommand[] $VALUES = $values();

   BctCommand(Integer responsePayloadSize, KClass<? extends QueryPayload> queryPayloadClass) {
      this.responsePayloadSize = responsePayloadSize;
      this.queryPayloadClass = queryPayloadClass;
   }

   BctCommand(Integer responsePayloadSize, KClass queryPayloadClass, int mask, DefaultConstructorMarker marker) {
      // Kotlin-Standardargumente in den Aufruf gezogen (Java verlangt this/super zuerst)
      this(((mask & 1) != 0 ? null : responsePayloadSize), ((mask & 2) != 0 ? Reflection.getOrCreateKotlinClass(EmptyQueryPayload.class) : queryPayloadClass));
   }

   @Nullable
   public final Integer getResponsePayloadSize() {
      return this.responsePayloadSize;
   }

   public final void setResponsePayloadSize(@Nullable Integer $set$$$) {
      this.responsePayloadSize = $set$$$;
   }

   @NotNull
   public final KClass<? extends QueryPayload> getQueryPayloadClass() {
      return this.queryPayloadClass;
   }

   public final void setQueryPayloadClass(@NotNull KClass<? extends QueryPayload> $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.queryPayloadClass = $set$$$;
   }

   @NotNull
   public final String pretty() {
      String prettyName = CaseFormat.UPPER_UNDERSCORE
         .to(CaseFormat.LOWER_CAMEL, KotlinBruecke.StringsKt_substringAfter$default(this.name(), "GET_", null, 2, null));
      Intrinsics.checkNotNullExpressionValue(prettyName, "UPPER_UNDERSCORE.to(LOWE\u2026e.substringAfter(\"GET_\"))");
      return prettyName;
   }

   public final int asInt() {
      return this.ordinal();
   }

   private static final BctCommand[] $values() {
      return new BctCommand[]{
         GET_PART_NUMBER_BBP,
         GET_SERIAL_NUMBER_BBP,
         GET_PRODUCT_CODE_BBP,
         GET_PRODUCT_NAME_BBP,
         GET_BOOTLOADER_VERSION_BBP,
         GET_APPLICATION_VERSION_BBP,
         GET_HARDWARE_VERSION_BBP,
         GET_MANUFACTURING_DATE_BBP,
         GET_LAST_BIKE_ID,
         GET_FULL_CHARGE_CYCLES,
         GET_NOM_CAPACITY,
         GET_MEAS_CAPACITY,
         GET_SOC,
         GET_SERIAL_NUMBER_BCT,
         GET_HARDWARE_VERSION_BCT,
         GET_SOFTWARE_VERSION_BCT,
         GET_PART_NUMBER_BCT,
         TRIGGER,
         GET_RUNTIME,
         GET_STATUS,
         GET_ERROR_STRING,
         GET_NUMBER_OF_ISSUES,
         READ_ISSUE,
         DELETE_ISSUE,
         READ_BCT_MINING_DATA,
         ENABLE_EOL_MODE,
         EOL_TESTER_COMMAND,
         EASTER_EGG,
         DEBUG_COMMAND,
         GET_DISPLAY_SOC,
         UNKNOWN
      };
   }
}
