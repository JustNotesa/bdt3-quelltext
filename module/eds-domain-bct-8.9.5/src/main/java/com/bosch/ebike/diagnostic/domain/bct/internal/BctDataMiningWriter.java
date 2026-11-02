package com.bosch.ebike.diagnostic.domain.bct.internal;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.FieldData;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.domain.bct.api.adapter.BctDatamining;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.google.inject.Inject;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ@\u0010\t\u001a\u00020\u00062\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u000b2\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/bct/internal/BctDataMiningWriter;",
         "",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;)V",
         "writeBikeId",
         "",
         "bikeId",
         "",
         "writeDataMining",
         "dataMiningMap",
         "",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/adapter/BctDatamining;",
         "",
         "batteryMap",
         "bctSerialNumber",
         "Companion",
         "eds-domain-bct"
   }
)
public final class BctDataMiningWriter {
   @NotNull
   public static final BctDataMiningWriter.Companion Companion = new BctDataMiningWriter.Companion(null);
   @NotNull
   private final Bus bus;
   @NotNull
   private static final String BCT_BIKE_ID_JSONFILE = "bctBikeId.json";
   @NotNull
   private static final String BCT_DATA_MINING_JSONFILE = "bctDataMining.json";
   @NotNull
   private static final String programData;
   @NotNull
   private static final String KEY_BIKE_ID = "BikeId";
   @NotNull
   private static final String jsonFilePathBctBikeId;
   @NotNull
   private static final String jsonFilePathBctDataMining;
   private static final Logger LOGGER = LoggerFactory.getLogger(BctDataMiningWriter.class);
   @NotNull
   private static final ObjectMapper jacksonObjectMapper = new ObjectMapper();

   @Inject
   private BctDataMiningWriter(Bus bus) {
      this.bus = bus;
   }

   public final void writeBikeId(@Nullable String bikeId) {
      if (bikeId == null) {
         LOGGER.error("BikeId to write should not be null");
      } else {
         this.bus.rpcSync(FieldData.INSTANCE);
         Object jsonData = null;
         jsonData = "";

         int $i$a$$runCatching$BctDataMiningWriter$writeBikeId$resultWriting$1;
         try {
            $i$a$$runCatching$BctDataMiningWriter$writeBikeId$resultWriting$1 = 0;
            String jsonDataRaw = jacksonObjectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(MapsKt.mapOf(TuplesKt.to("BikeId", bikeId)));
            Intrinsics.checkNotNullExpressionValue(jsonDataRaw, "jacksonObjectMapper.writ\u2026f(KEY_BIKE_ID to bikeId))");
            jsonData = jsonDataRaw;
            $i$a$$runCatching$BctDataMiningWriter$writeBikeId$resultWriting$1 = (int)KotlinBruecke.Result_constructor$impl(
               Files.writeString(Paths.get(jsonFilePathBctBikeId), (CharSequence)jsonData)
            );
         } catch (Throwable caughtThrowable) {
            $i$a$$runCatching$BctDataMiningWriter$writeBikeId$resultWriting$1 = (int)KotlinBruecke.Result_constructor$impl(ResultKt.createFailure(caughtThrowable));
         }

         Object resultWriting = $i$a$$runCatching$BctDataMiningWriter$writeBikeId$resultWriting$1;
         if (KotlinBruecke.Result_isSuccess$impl(resultWriting)) {
            LOGGER.debug("BikeId {} was written to JSON file {} successfully.", jsonData, jsonFilePathBctBikeId);
         } else {
            $i$a$$runCatching$BctDataMiningWriter$writeBikeId$resultWriting$1 = (int)resultWriting;
            Throwable exceptionOrNull = KotlinBruecke.Result_exceptionOrNull$impl($i$a$$runCatching$BctDataMiningWriter$writeBikeId$resultWriting$1);
            if (exceptionOrNull != null) {
               Throwable nonNullException = exceptionOrNull;
               Throwable exception = nonNullException;
               LOGGER.error(exception.toString());
            }

            LOGGER.error("Error writing BikeId {} to file {}", jsonData, jsonFilePathBctBikeId);
         }
      }
   }

   public final void writeDataMining(
      @Nullable Map<BctDatamining, Integer> dataMiningMap, @Nullable Map<String, ? extends Object> batteryMap, @Nullable String bctSerialNumber
   ) {
      if (dataMiningMap != null && batteryMap != null && bctSerialNumber != null) {
         this.bus.rpcSync(FieldData.INSTANCE);
         Object jsonData = null;
         jsonData = "";

         int $i$a$$runCatching$BctDataMiningWriter$writeDataMining$resultWriting$1;
         try {
            $i$a$$runCatching$BctDataMiningWriter$writeDataMining$resultWriting$1 = 0;
            ObjectNode jsonObjectRaw = jacksonObjectMapper.createObjectNode();
            ObjectNode $this$writeDataMining_u24lambda_u2d3_u24lambda_u2d2 = jsonObjectRaw;
            $this$writeDataMining_u24lambda_u2d3_u24lambda_u2d2.set("BCT_SERIAL_NUMBER", jacksonObjectMapper.valueToTree(bctSerialNumber));
            $this$writeDataMining_u24lambda_u2d3_u24lambda_u2d2.set("BCT_DATA_MINING", jacksonObjectMapper.valueToTree(dataMiningMap));
            $this$writeDataMining_u24lambda_u2d3_u24lambda_u2d2.set("BBP_DATA", jacksonObjectMapper.valueToTree(batteryMap));
            Intrinsics.checkNotNullExpressionValue(jsonObjectRaw, "jacksonObjectMapper.crea\u2026 // @formatter:on\n      }");
            ObjectNode jsonObject = jsonObjectRaw;
            String jsonDataRaw = jacksonObjectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(jsonObject);
            Intrinsics.checkNotNullExpressionValue(jsonDataRaw, "jacksonObjectMapper.writ\u2026ValueAsString(jsonObject)");
            jsonData = jsonDataRaw;
            $i$a$$runCatching$BctDataMiningWriter$writeDataMining$resultWriting$1 = (int)KotlinBruecke.Result_constructor$impl(
               Files.writeString(Paths.get(jsonFilePathBctDataMining), (CharSequence)jsonData)
            );
         } catch (Throwable caughtThrowable) {
            $i$a$$runCatching$BctDataMiningWriter$writeDataMining$resultWriting$1 = (int)KotlinBruecke.Result_constructor$impl(ResultKt.createFailure(caughtThrowable));
         }

         Object resultWriting = $i$a$$runCatching$BctDataMiningWriter$writeDataMining$resultWriting$1;
         if (KotlinBruecke.Result_isSuccess$impl(resultWriting)) {
            LOGGER.debug("DataMining data {} was written to JSON file {} successfully.", jsonData, jsonFilePathBctDataMining);
         } else {
            $i$a$$runCatching$BctDataMiningWriter$writeDataMining$resultWriting$1 = (int)resultWriting;
            Throwable exceptionOrNull = KotlinBruecke.Result_exceptionOrNull$impl($i$a$$runCatching$BctDataMiningWriter$writeDataMining$resultWriting$1);
            if (exceptionOrNull != null) {
               Throwable nonNullException = exceptionOrNull;
               Throwable exception = nonNullException;
               LOGGER.error(exception.toString());
            }

            LOGGER.error("Error writing DataMining data {} to file {}", jsonData, jsonFilePathBctDataMining);
         }
      } else {
         LOGGER.error("Data to write should not be null. No DataMining Data is written.");
      }
   }

   public static final String access$getJsonFilePathBctBikeId$cp() {
      return jsonFilePathBctBikeId;
   }

   public static final String access$getJsonFilePathBctDataMining$cp() {
      return jsonFilePathBctDataMining;
   }

   public static final ObjectMapper access$getJacksonObjectMapper$cp() {
      return jacksonObjectMapper;
   }

   static {
      String basePath = System.getenv("ProgramData");
      String[] pathSegments = new String[]{"BoschDiagnosticTool3", "data"};
      programData = Path.of(basePath, pathSegments).toString();
      basePath = programData;
      pathSegments = new String[]{"bctBikeId.json"};
      jsonFilePathBctBikeId = Path.of(basePath, pathSegments).toString();
      basePath = programData;
      pathSegments = new String[]{"bctDataMining.json"};
      jsonFilePathBctDataMining = Path.of(basePath, pathSegments).toString();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u000e\u0010\u0013\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/bct/internal/BctDataMiningWriter$Companion;",
            "",
            "()V",
            "BCT_BIKE_ID_JSONFILE",
            "",
            "BCT_DATA_MINING_JSONFILE",
            "KEY_BIKE_ID",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "jacksonObjectMapper",
            "Lcom/fasterxml/jackson/databind/ObjectMapper;",
            "getJacksonObjectMapper",
            "()Lcom/fasterxml/jackson/databind/ObjectMapper;",
            "jsonFilePathBctBikeId",
            "getJsonFilePathBctBikeId",
            "()Ljava/lang/String;",
            "jsonFilePathBctDataMining",
            "getJsonFilePathBctDataMining",
            "programData",
            "eds-domain-bct"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final String getJsonFilePathBctBikeId() {
         return BctDataMiningWriter.access$getJsonFilePathBctBikeId$cp();
      }

      @NotNull
      public final String getJsonFilePathBctDataMining() {
         return BctDataMiningWriter.access$getJsonFilePathBctDataMining$cp();
      }

      @NotNull
      public final ObjectMapper getJacksonObjectMapper() {
         return BctDataMiningWriter.access$getJacksonObjectMapper$cp();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
