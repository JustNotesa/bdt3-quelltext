package com.bosch.ebike.diagnostic.bdp.communication.adapter.servicebook;

import com.bosch.ebike.bes3.messagebus.DriveUnitFeaturePropertiesRelease1;
import com.bosch.ebike.bes3.messagebus.MaximumAvailableMotorTorque;
import com.bosch.ebike.bes3.messagebus.Nonce;
import com.bosch.ebike.bes3.messagebus.RemoteControlFeaturePropertiesRelease2;
import com.bosch.ebike.bes3.messagebus.RideStatistics;
import com.bosch.ebike.bes3.messagebus.Timestamp;
import com.bosch.ebike.bes3.messagebus.TransportationModeConfiguration;
import com.bosch.ebike.diagnostic.service.bes3.data.Bes3BikeLightConfiguration;
import com.bosch.ebike.diagnostic.service.bes3.data.Bes3BikeLightConfigurationEnum;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.vdurmont.semver4j.Semver;
import java.io.IOException;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H\u0002J\u0010\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007H\u0002J\u0010\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0004H\u0002J\u0010\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0004H\u0002J\u0010\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0007H\u0002J\u0010\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0004H\u0002J\u0010\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0007H\u0002J\u0010\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0004H\u0002J\u0010\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0007H\u0002J\u0010\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0007H\u0002J\u0010\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0004H\u0002J\u0010\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0007H\u0002\u00a8\u0006\u0018",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/ServiceBookCustomerReportDeserializer;",
         "Lcom/fasterxml/jackson/databind/module/SimpleModule;",
         "()V",
         "bduFeaturePropertiesRelease1Deserializer",
         "Lcom/fasterxml/jackson/databind/JsonDeserializer;",
         "Lcom/bosch/ebike/bes3/messagebus/DriveUnitFeaturePropertiesRelease1;",
         "bduFeaturePropertiesRelease1Serializer",
         "Lcom/fasterxml/jackson/databind/JsonSerializer;",
         "bikeLightDeserializer",
         "Lcom/bosch/ebike/diagnostic/service/bes3/data/Bes3BikeLightConfiguration;",
         "maximumAvailableMotorTorqueDeserializer",
         "Lcom/bosch/ebike/bes3/messagebus/MaximumAvailableMotorTorque;",
         "maximumAvailableMotorTorqueSerializer",
         "remoteControlFeaturePropertiesRelease2Deserializer",
         "Lcom/bosch/ebike/bes3/messagebus/RemoteControlFeaturePropertiesRelease2;",
         "remoteControlFeaturePropertiesRelease2Serializer",
         "rideStatisticsDeserializer",
         "Lcom/bosch/ebike/bes3/messagebus/RideStatistics;",
         "rideStatisticsSerializer",
         "semverSerializer",
         "Lcom/vdurmont/semver4j/Semver;",
         "transportationModeConfigurationDeserializer",
         "Lcom/bosch/ebike/bes3/messagebus/TransportationModeConfiguration;",
         "transportationModeConfigurationSerializer",
         "bdp-communication-adapter"
   }
)
@ExperimentalUnsignedTypes
public final class ServiceBookCustomerReportDeserializer extends SimpleModule {
   public ServiceBookCustomerReportDeserializer() {
      this.addDeserializer(Bes3BikeLightConfiguration.class, this.bikeLightDeserializer())
         .addDeserializer(RideStatistics.class, this.rideStatisticsDeserializer())
         .addSerializer(RideStatistics.class, this.rideStatisticsSerializer())
         .addSerializer(Semver.class, this.semverSerializer())
         .addDeserializer(DriveUnitFeaturePropertiesRelease1.class, this.bduFeaturePropertiesRelease1Deserializer())
         .addSerializer(DriveUnitFeaturePropertiesRelease1.class, this.bduFeaturePropertiesRelease1Serializer())
         .addDeserializer(RemoteControlFeaturePropertiesRelease2.class, this.remoteControlFeaturePropertiesRelease2Deserializer())
         .addSerializer(RemoteControlFeaturePropertiesRelease2.class, this.remoteControlFeaturePropertiesRelease2Serializer())
         .addSerializer(MaximumAvailableMotorTorque.class, this.maximumAvailableMotorTorqueSerializer())
         .addDeserializer(MaximumAvailableMotorTorque.class, this.maximumAvailableMotorTorqueDeserializer())
         .addSerializer(TransportationModeConfiguration.class, this.transportationModeConfigurationSerializer())
         .addDeserializer(TransportationModeConfiguration.class, this.transportationModeConfigurationDeserializer());
   }

   private final JsonSerializer<Semver> semverSerializer() {
      return new ServiceBookCustomerReportDeserializer.semverSerializer$1();
   }

   private final JsonDeserializer<Bes3BikeLightConfiguration> bikeLightDeserializer() {
      return new ServiceBookCustomerReportDeserializer.bikeLightDeserializer$1();
   }

   private final JsonDeserializer<RideStatistics> rideStatisticsDeserializer() {
      return new ServiceBookCustomerReportDeserializer.rideStatisticsDeserializer$1();
   }

   private final JsonSerializer<RideStatistics> rideStatisticsSerializer() {
      return new ServiceBookCustomerReportDeserializer.rideStatisticsSerializer$1();
   }

   private final JsonDeserializer<DriveUnitFeaturePropertiesRelease1> bduFeaturePropertiesRelease1Deserializer() {
      return new ServiceBookCustomerReportDeserializer.bduFeaturePropertiesRelease1Deserializer$1();
   }

   private final JsonSerializer<DriveUnitFeaturePropertiesRelease1> bduFeaturePropertiesRelease1Serializer() {
      return new ServiceBookCustomerReportDeserializer.bduFeaturePropertiesRelease1Serializer$1();
   }

   private final JsonDeserializer<RemoteControlFeaturePropertiesRelease2> remoteControlFeaturePropertiesRelease2Deserializer() {
      return new ServiceBookCustomerReportDeserializer.remoteControlFeaturePropertiesRelease2Deserializer$1();
   }

   private final JsonSerializer<RemoteControlFeaturePropertiesRelease2> remoteControlFeaturePropertiesRelease2Serializer() {
      return new ServiceBookCustomerReportDeserializer.remoteControlFeaturePropertiesRelease2Serializer$1();
   }

   private final JsonSerializer<MaximumAvailableMotorTorque> maximumAvailableMotorTorqueSerializer() {
      return new ServiceBookCustomerReportDeserializer.maximumAvailableMotorTorqueSerializer$1();
   }

   private final JsonDeserializer<MaximumAvailableMotorTorque> maximumAvailableMotorTorqueDeserializer() {
      return new ServiceBookCustomerReportDeserializer.maximumAvailableMotorTorqueDeserializer$1();
   }

   private final JsonSerializer<TransportationModeConfiguration> transportationModeConfigurationSerializer() {
      return new ServiceBookCustomerReportDeserializer.transportationModeConfigurationSerializer$1();
   }

   private final JsonDeserializer<TransportationModeConfiguration> transportationModeConfigurationDeserializer() {
      return new ServiceBookCustomerReportDeserializer.transportationModeConfigurationDeserializer$1();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0018\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016\u00a8\u0006\b",
      d2 = {
            "com/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/ServiceBookCustomerReportDeserializer$bduFeaturePropertiesRelease1Deserializer$1",
            "Lcom/fasterxml/jackson/databind/JsonDeserializer;",
            "Lcom/bosch/ebike/bes3/messagebus/DriveUnitFeaturePropertiesRelease1;",
            "deserialize",
            "jsonParser",
            "Lcom/fasterxml/jackson/core/JsonParser;",
            "deserializationContext",
            "Lcom/fasterxml/jackson/databind/DeserializationContext;",
            "bdp-communication-adapter"
      }
   )
   public static final class bduFeaturePropertiesRelease1Deserializer$1 extends JsonDeserializer<DriveUnitFeaturePropertiesRelease1> {
      bduFeaturePropertiesRelease1Deserializer$1() {
      }

      @NotNull
      public DriveUnitFeaturePropertiesRelease1 deserialize(@NotNull JsonParser jsonParser, @NotNull DeserializationContext deserializationContext) throws IOException {
         Intrinsics.checkNotNullParameter(jsonParser, "jsonParser");
         Intrinsics.checkNotNullParameter(deserializationContext, "deserializationContext");
         JsonNode node = jsonParser.getCodec().readTree(jsonParser);
         boolean walkAssist = node.get("walkAssist").asBoolean();
         boolean componentLockingSupport = node.get("componentLockingSupport").asBoolean();
         boolean bikeLightSupplier = node.get("bikeLightSupplier").asBoolean();
         boolean userDataStorage = node.get("userDataStorage").asBoolean();
         boolean crashDetection = node.get("crashDetection").asBoolean();
         DriveUnitFeaturePropertiesRelease1 featureProperties = DriveUnitFeaturePropertiesRelease1.newBuilder()
            .setBikeLightSupplier(bikeLightSupplier)
            .setUserDataStorage(userDataStorage)
            .setCrashDetection(crashDetection)
            .setWalkAssist(walkAssist)
            .setComponentLockingSupport(componentLockingSupport)
            .build();
         Intrinsics.checkNotNullExpressionValue(featureProperties, "newBuilder()\n          .\u2026pport)\n          .build()");
         return featureProperties;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J&\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016\u00a8\u0006\n",
      d2 = {
            "com/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/ServiceBookCustomerReportDeserializer$bduFeaturePropertiesRelease1Serializer$1",
            "Lcom/fasterxml/jackson/databind/JsonSerializer;",
            "Lcom/bosch/ebike/bes3/messagebus/DriveUnitFeaturePropertiesRelease1;",
            "serialize",
            "",
            "featurePropertiesRelease1",
            "gen",
            "Lcom/fasterxml/jackson/core/JsonGenerator;",
            "serializers",
            "Lcom/fasterxml/jackson/databind/SerializerProvider;",
            "bdp-communication-adapter"
      }
   )
   public static final class bduFeaturePropertiesRelease1Serializer$1 extends JsonSerializer<DriveUnitFeaturePropertiesRelease1> {
      bduFeaturePropertiesRelease1Serializer$1() {
      }

      public void serialize(
         @Nullable DriveUnitFeaturePropertiesRelease1 featurePropertiesRelease1, @Nullable JsonGenerator gen, @Nullable SerializerProvider serializers
      ) throws IOException {
         if (gen != null && featurePropertiesRelease1 != null) {
            gen.writeStartObject();
            gen.writeBooleanField("walkAssist", featurePropertiesRelease1.getWalkAssist());
            gen.writeBooleanField("componentLockingSupport", featurePropertiesRelease1.getComponentLockingSupport());
            gen.writeBooleanField("bikeLightSupplier", featurePropertiesRelease1.getBikeLightSupplier());
            gen.writeBooleanField("userDataStorage", featurePropertiesRelease1.getUserDataStorage());
            gen.writeBooleanField("crashDetection", featurePropertiesRelease1.getCrashDetection());
            gen.writeEndObject();
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0018\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016\u00a8\u0006\b",
      d2 = {
            "com/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/ServiceBookCustomerReportDeserializer$bikeLightDeserializer$1",
            "Lcom/fasterxml/jackson/databind/JsonDeserializer;",
            "Lcom/bosch/ebike/diagnostic/service/bes3/data/Bes3BikeLightConfiguration;",
            "deserialize",
            "jsonParser",
            "Lcom/fasterxml/jackson/core/JsonParser;",
            "deserializationContext",
            "Lcom/fasterxml/jackson/databind/DeserializationContext;",
            "bdp-communication-adapter"
      }
   )
   public static final class bikeLightDeserializer$1 extends JsonDeserializer<Bes3BikeLightConfiguration> {
      bikeLightDeserializer$1() {
      }

      @NotNull
      public Bes3BikeLightConfiguration deserialize(@NotNull JsonParser jsonParser, @NotNull DeserializationContext deserializationContext) throws IOException {
         Intrinsics.checkNotNullParameter(jsonParser, "jsonParser");
         Intrinsics.checkNotNullParameter(deserializationContext, "deserializationContext");
         JsonNode node = jsonParser.getCodec().readTree(jsonParser);
         boolean lightAvailable = node.get("lightAvailable").asBoolean();
         String value = node.get("value").asText();
         Intrinsics.checkNotNullExpressionValue(value, "node.get(\"value\").asText()");
         Bes3BikeLightConfigurationEnum lightConfig = Bes3BikeLightConfigurationEnum.valueOf(value);
         return new Bes3BikeLightConfiguration(lightAvailable, lightConfig);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0018\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016\u00a8\u0006\b",
      d2 = {
            "com/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/ServiceBookCustomerReportDeserializer$maximumAvailableMotorTorqueDeserializer$1",
            "Lcom/fasterxml/jackson/databind/JsonDeserializer;",
            "Lcom/bosch/ebike/bes3/messagebus/MaximumAvailableMotorTorque;",
            "deserialize",
            "jsonParser",
            "Lcom/fasterxml/jackson/core/JsonParser;",
            "deserializationContext",
            "Lcom/fasterxml/jackson/databind/DeserializationContext;",
            "bdp-communication-adapter"
      }
   )
   public static final class maximumAvailableMotorTorqueDeserializer$1 extends JsonDeserializer<MaximumAvailableMotorTorque> {
      maximumAvailableMotorTorqueDeserializer$1() {
      }

      @NotNull
      public MaximumAvailableMotorTorque deserialize(@NotNull JsonParser jsonParser, @NotNull DeserializationContext deserializationContext) throws IOException {
         Intrinsics.checkNotNullParameter(jsonParser, "jsonParser");
         Intrinsics.checkNotNullParameter(deserializationContext, "deserializationContext");
         JsonNode node = jsonParser.getCodec().readTree(jsonParser);
         int availableAssistModes = node.get("availableAssistModes").asInt();
         int selectedAssistMode = node.get("selectedAssistMode").asInt();
         int productLine = node.get("productLine").asInt();
         MaximumAvailableMotorTorque motorTorque = MaximumAvailableMotorTorque.newBuilder()
            .setAvailableAssistModes(availableAssistModes)
            .setSelectedAssistMode(selectedAssistMode)
            .setProductLine(productLine)
            .build();
         Intrinsics.checkNotNullExpressionValue(motorTorque, "newBuilder()\n          .\u2026tLine)\n          .build()");
         return motorTorque;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J&\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016\u00a8\u0006\n",
      d2 = {
            "com/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/ServiceBookCustomerReportDeserializer$maximumAvailableMotorTorqueSerializer$1",
            "Lcom/fasterxml/jackson/databind/JsonSerializer;",
            "Lcom/bosch/ebike/bes3/messagebus/MaximumAvailableMotorTorque;",
            "serialize",
            "",
            "maximumAvailableMotorTorque",
            "gen",
            "Lcom/fasterxml/jackson/core/JsonGenerator;",
            "serializers",
            "Lcom/fasterxml/jackson/databind/SerializerProvider;",
            "bdp-communication-adapter"
      }
   )
   public static final class maximumAvailableMotorTorqueSerializer$1 extends JsonSerializer<MaximumAvailableMotorTorque> {
      maximumAvailableMotorTorqueSerializer$1() {
      }

      public void serialize(
         @Nullable MaximumAvailableMotorTorque maximumAvailableMotorTorque, @Nullable JsonGenerator gen, @Nullable SerializerProvider serializers
      ) throws IOException {
         if (gen != null && maximumAvailableMotorTorque != null) {
            gen.writeStartObject();
            gen.writeNumberField("availableAssistModes", maximumAvailableMotorTorque.getAvailableAssistModes());
            gen.writeNumberField("selectedAssistMode", maximumAvailableMotorTorque.getSelectedAssistMode());
            gen.writeNumberField("productLine", maximumAvailableMotorTorque.getProductLine());
            gen.writeEndObject();
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0018\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016\u00a8\u0006\b",
      d2 = {
            "com/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/ServiceBookCustomerReportDeserializer$remoteControlFeaturePropertiesRelease2Deserializer$1",
            "Lcom/fasterxml/jackson/databind/JsonDeserializer;",
            "Lcom/bosch/ebike/bes3/messagebus/RemoteControlFeaturePropertiesRelease2;",
            "deserialize",
            "jsonParser",
            "Lcom/fasterxml/jackson/core/JsonParser;",
            "deserializationContext",
            "Lcom/fasterxml/jackson/databind/DeserializationContext;",
            "bdp-communication-adapter"
      }
   )
   public static final class remoteControlFeaturePropertiesRelease2Deserializer$1 extends JsonDeserializer<RemoteControlFeaturePropertiesRelease2> {
      remoteControlFeaturePropertiesRelease2Deserializer$1() {
      }

      @NotNull
      public RemoteControlFeaturePropertiesRelease2 deserialize(@NotNull JsonParser jsonParser, @NotNull DeserializationContext deserializationContext) throws IOException {
         Intrinsics.checkNotNullParameter(jsonParser, "jsonParser");
         Intrinsics.checkNotNullParameter(deserializationContext, "deserializationContext");
         JsonNode node = jsonParser.getCodec().readTree(jsonParser);
         boolean systemLocking = node.get("systemLocking").asBoolean();
         RemoteControlFeaturePropertiesRelease2 featureProperties = RemoteControlFeaturePropertiesRelease2.newBuilder().setSystemLocking(systemLocking).build();
         Intrinsics.checkNotNullExpressionValue(featureProperties, "newBuilder().setSystemLo\u2026ng(systemLocking).build()");
         return featureProperties;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J&\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016\u00a8\u0006\n",
      d2 = {
            "com/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/ServiceBookCustomerReportDeserializer$remoteControlFeaturePropertiesRelease2Serializer$1",
            "Lcom/fasterxml/jackson/databind/JsonSerializer;",
            "Lcom/bosch/ebike/bes3/messagebus/RemoteControlFeaturePropertiesRelease2;",
            "serialize",
            "",
            "featurePropertiesRelease2",
            "gen",
            "Lcom/fasterxml/jackson/core/JsonGenerator;",
            "serializers",
            "Lcom/fasterxml/jackson/databind/SerializerProvider;",
            "bdp-communication-adapter"
      }
   )
   public static final class remoteControlFeaturePropertiesRelease2Serializer$1 extends JsonSerializer<RemoteControlFeaturePropertiesRelease2> {
      remoteControlFeaturePropertiesRelease2Serializer$1() {
      }

      public void serialize(
         @Nullable RemoteControlFeaturePropertiesRelease2 featurePropertiesRelease2, @Nullable JsonGenerator gen, @Nullable SerializerProvider serializers
      ) throws IOException {
         if (gen != null && featurePropertiesRelease2 != null) {
            gen.writeStartObject();
            gen.writeBooleanField("systemLocking", featurePropertiesRelease2.getSystemLocking());
            gen.writeEndObject();
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0018\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016\u00a8\u0006\b",
      d2 = {
            "com/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/ServiceBookCustomerReportDeserializer$rideStatisticsDeserializer$1",
            "Lcom/fasterxml/jackson/databind/JsonDeserializer;",
            "Lcom/bosch/ebike/bes3/messagebus/RideStatistics;",
            "deserialize",
            "jsonParser",
            "Lcom/fasterxml/jackson/core/JsonParser;",
            "deserializationContext",
            "Lcom/fasterxml/jackson/databind/DeserializationContext;",
            "bdp-communication-adapter"
      }
   )
   public static final class rideStatisticsDeserializer$1 extends JsonDeserializer<RideStatistics> {
      rideStatisticsDeserializer$1() {
      }

      @NotNull
      public RideStatistics deserialize(@NotNull JsonParser jsonParser, @NotNull DeserializationContext deserializationContext) throws IOException {
         Intrinsics.checkNotNullParameter(jsonParser, "jsonParser");
         Intrinsics.checkNotNullParameter(deserializationContext, "deserializationContext");
         JsonNode node = jsonParser.getCodec().readTree(jsonParser);
         int consumedEnergyMotorSupport = node.get("consumedEnergyMotorSupportWh").asInt();
         int consumedEnergyOthers = node.get("consumedEnergyOthersWh").asInt();
         int totalDistance = node.get("totalDistanceMeter").asInt();
         int totalDistanceInOffMode = node.get("totalDistanceInOffModeMeter").asInt();
         long lastReset = node.get("lastReset").asLong();
         RideStatistics rideStatistics = RideStatistics.newBuilder()
            .setConsumedEnergyMotorSupport(consumedEnergyMotorSupport)
            .setConsumedEnergyOthers(consumedEnergyOthers)
            .setTotalDistance(totalDistance)
            .setLastResetTimestamp(Timestamp.newBuilder().setValue(lastReset).build())
            .setTotalDistanceInOffMode(totalDistanceInOffMode)
            .build();
         Intrinsics.checkNotNullExpressionValue(rideStatistics, "newBuilder()\n          .\u2026fMode)\n          .build()");
         return rideStatistics;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J&\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016\u00a8\u0006\n",
      d2 = {
            "com/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/ServiceBookCustomerReportDeserializer$rideStatisticsSerializer$1",
            "Lcom/fasterxml/jackson/databind/JsonSerializer;",
            "Lcom/bosch/ebike/bes3/messagebus/RideStatistics;",
            "serialize",
            "",
            "rideStatistics",
            "gen",
            "Lcom/fasterxml/jackson/core/JsonGenerator;",
            "serializers",
            "Lcom/fasterxml/jackson/databind/SerializerProvider;",
            "bdp-communication-adapter"
      }
   )
   public static final class rideStatisticsSerializer$1 extends JsonSerializer<RideStatistics> {
      rideStatisticsSerializer$1() {
      }

      public void serialize(@Nullable RideStatistics rideStatistics, @Nullable JsonGenerator gen, @Nullable SerializerProvider serializers) throws IOException {
         if (gen != null && rideStatistics != null) {
            gen.writeStartObject();
            gen.writeNumberField("consumedEnergyMotorSupportWh", rideStatistics.getConsumedEnergyMotorSupport());
            gen.writeNumberField("consumedEnergyOthersWh", rideStatistics.getConsumedEnergyOthers());
            gen.writeNumberField("lastReset", rideStatistics.getLastResetTimestamp().getValue());
            gen.writeNumberField("totalDistanceMeter", rideStatistics.getTotalDistance());
            gen.writeNumberField("totalDistanceInOffModeMeter", rideStatistics.getTotalDistanceInOffMode());
            gen.writeEndObject();
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J&\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016\u00a8\u0006\n",
      d2 = {
            "com/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/ServiceBookCustomerReportDeserializer$semverSerializer$1",
            "Lcom/fasterxml/jackson/databind/JsonSerializer;",
            "Lcom/vdurmont/semver4j/Semver;",
            "serialize",
            "",
            "semver",
            "gen",
            "Lcom/fasterxml/jackson/core/JsonGenerator;",
            "serializers",
            "Lcom/fasterxml/jackson/databind/SerializerProvider;",
            "bdp-communication-adapter"
      }
   )
   public static final class semverSerializer$1 extends JsonSerializer<Semver> {
      semverSerializer$1() {
      }

      public void serialize(@Nullable Semver semver, @Nullable JsonGenerator gen, @Nullable SerializerProvider serializers) throws IOException {
         if (gen != null && semver != null) {
            gen.writeString(semver.getValue());
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0018\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016\u00a8\u0006\b",
      d2 = {
            "com/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/ServiceBookCustomerReportDeserializer$transportationModeConfigurationDeserializer$1",
            "Lcom/fasterxml/jackson/databind/JsonDeserializer;",
            "Lcom/bosch/ebike/bes3/messagebus/TransportationModeConfiguration;",
            "deserialize",
            "jsonParser",
            "Lcom/fasterxml/jackson/core/JsonParser;",
            "deserializationContext",
            "Lcom/fasterxml/jackson/databind/DeserializationContext;",
            "bdp-communication-adapter"
      }
   )
   public static final class transportationModeConfigurationDeserializer$1 extends JsonDeserializer<TransportationModeConfiguration> {
      transportationModeConfigurationDeserializer$1() {
      }

      @NotNull
      public TransportationModeConfiguration deserialize(@NotNull JsonParser jsonParser, @NotNull DeserializationContext deserializationContext) throws IOException {
         Intrinsics.checkNotNullParameter(jsonParser, "jsonParser");
         Intrinsics.checkNotNullParameter(deserializationContext, "deserializationContext");
         JsonNode node = jsonParser.getCodec().readTree(jsonParser);
         boolean transportationMode = node.get("transportationMode").asBoolean();
         long nonce = node.get("nonce").asLong();
         TransportationModeConfiguration transportationModeConfiguration = TransportationModeConfiguration.newBuilder()
            .setTransportationMode(transportationMode)
            .setNonce(Nonce.newBuilder().setValue(nonce).build())
            .build();
         Intrinsics.checkNotNullExpressionValue(transportationModeConfiguration, "newBuilder()\n          .\u2026ild())\n          .build()");
         return transportationModeConfiguration;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J&\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016\u00a8\u0006\n",
      d2 = {
            "com/bosch/ebike/diagnostic/bdp/communication/adapter/servicebook/ServiceBookCustomerReportDeserializer$transportationModeConfigurationSerializer$1",
            "Lcom/fasterxml/jackson/databind/JsonSerializer;",
            "Lcom/bosch/ebike/bes3/messagebus/TransportationModeConfiguration;",
            "serialize",
            "",
            "transportationModeConfiguration",
            "gen",
            "Lcom/fasterxml/jackson/core/JsonGenerator;",
            "serializers",
            "Lcom/fasterxml/jackson/databind/SerializerProvider;",
            "bdp-communication-adapter"
      }
   )
   public static final class transportationModeConfigurationSerializer$1 extends JsonSerializer<TransportationModeConfiguration> {
      transportationModeConfigurationSerializer$1() {
      }

      public void serialize(
         @Nullable TransportationModeConfiguration transportationModeConfiguration, @Nullable JsonGenerator gen, @Nullable SerializerProvider serializers
      ) throws IOException {
         if (gen != null && transportationModeConfiguration != null) {
            gen.writeStartObject();
            gen.writeBooleanField("transportationMode", transportationModeConfiguration.getTransportationMode());
            gen.writeNumberField("nonce", transportationModeConfiguration.getNonce().getValue());
            gen.writeEndObject();
         }
      }
   }
}
