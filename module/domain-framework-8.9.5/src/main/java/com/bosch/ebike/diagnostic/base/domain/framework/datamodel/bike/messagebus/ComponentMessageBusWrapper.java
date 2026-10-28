package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.messagebus;

import com.bosch.ebike.bes3.messagebus.DateDDMMYYYY;
import com.bosch.ebike.bes3.messagebus.ExecuteInformationManagerCommandParameters;
import com.bosch.ebike.bes3.messagebus.ExecuteInformationManagerCommandReturn;
import com.bosch.ebike.bes3.messagebus.PartNumber;
import com.bosch.ebike.bes3.messagebus.ProductCode;
import com.bosch.ebike.bes3.messagebus.ProductName;
import com.bosch.ebike.bes3.messagebus.SerialNumber;
import com.bosch.ebike.bes3.messagebus.ShortVersion;
import com.bosch.ebike.bes3.messagebus.SoftwareVersion;
import com.bosch.ebike.messagebus.CallableDataPoint;
import com.bosch.ebike.messagebus.DataPoint;
import com.bosch.ebike.messagebus.ReadableDataPoint;
import com.bosch.ebike.messagebus.internal.Address;
import java.util.List;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 62\u00020\u0001:\u00016B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0019\u00101\u001a\u000202*\u000203H\u0005\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b4\u00105R\u0018\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R \u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n0\tX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u001e\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012R\u001e\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0018\u0010\u0012R\u0018\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001b\u0010\u0007R\u0018\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001d\u0010\u0007R\u0018\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001e\u0010\u0007R\u0018\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\"\u0010\u0007R\u0018\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b%\u0010\u0007R\u0018\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b(\u0010\u0007R\u0018\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b+\u0010\u0007R\u0018\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b.\u0010\u0007R\u0018\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b0\u0010\u0007\u0082\u0002\u000b\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b\u0019\u00a8\u00067",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/ComponentMessageBusWrapper;",
         "",
         "()V",
         "bootloaderSoftwareVersion",
         "Lcom/bosch/ebike/messagebus/ReadableDataPoint;",
         "Lcom/bosch/ebike/bes3/messagebus/SoftwareVersion;",
         "getBootloaderSoftwareVersion",
         "()Lcom/bosch/ebike/messagebus/ReadableDataPoint;",
         "dataPoints",
         "",
         "Lcom/bosch/ebike/messagebus/DataPoint;",
         "getDataPoints",
         "()Ljava/util/List;",
         "executeInformationManagerCommandBosch",
         "Lcom/bosch/ebike/messagebus/CallableDataPoint;",
         "Lcom/bosch/ebike/bes3/messagebus/ExecuteInformationManagerCommandParameters;",
         "Lcom/bosch/ebike/bes3/messagebus/ExecuteInformationManagerCommandReturn;",
         "getExecuteInformationManagerCommandBosch",
         "()Lcom/bosch/ebike/messagebus/CallableDataPoint;",
         "executeInformationManagerCommandIbd",
         "getExecuteInformationManagerCommandIbd",
         "executeInformationManagerCommandOem",
         "getExecuteInformationManagerCommandOem",
         "executeInformationManagerCommandSp",
         "getExecuteInformationManagerCommandSp",
         "hardwareSoftwareVersion",
         "Lcom/bosch/ebike/bes3/messagebus/ShortVersion;",
         "getHardwareSoftwareVersion",
         "hardwareVersion",
         "getHardwareVersion",
         "isSampleSoftware",
         "",
         "manufacturingDate",
         "Lcom/bosch/ebike/bes3/messagebus/DateDDMMYYYY;",
         "getManufacturingDate",
         "partNumber",
         "Lcom/bosch/ebike/bes3/messagebus/PartNumber;",
         "getPartNumber",
         "productCode",
         "Lcom/bosch/ebike/bes3/messagebus/ProductCode;",
         "getProductCode",
         "productName",
         "Lcom/bosch/ebike/bes3/messagebus/ProductName;",
         "getProductName",
         "serialNumber",
         "Lcom/bosch/ebike/bes3/messagebus/SerialNumber;",
         "getSerialNumber",
         "softwareVersion",
         "getSoftwareVersion",
         "mockAddress",
         "Lcom/bosch/ebike/messagebus/internal/Address;",
         "Lkotlin/UInt;",
         "mockAddress-WZ4Q5Ns",
         "(I)Lcom/bosch/ebike/messagebus/internal/Address;",
         "Companion",
         "domain-framework"
   }
)
public abstract class ComponentMessageBusWrapper {
   @NotNull
   public static final ComponentMessageBusWrapper.Companion Companion = new ComponentMessageBusWrapper.Companion(null);
   @NotNull
   private static final Logger LOGGER;
   public static final int MOCK_BASE = 65280;

   @ExperimentalCoroutinesApi
   @ExperimentalUnsignedTypes
   @NotNull
   protected final Address mockAddress$WZ4Q5Ns(int $this$mockAddress_u2dWZ4Q5Ns) {
      return Address.Companion
         .fromRawAddress$xj2QHRw(KotlinBruecke.UShort_constructor$impl((short)KotlinBruecke.UInt_constructor$impl(0xFF00 | $this$mockAddress_u2dWZ4Q5Ns)));
   }

   @NotNull
   public abstract ReadableDataPoint<ProductCode> getProductCode();

   @NotNull
   public abstract ReadableDataPoint<SoftwareVersion> getSoftwareVersion();

   @NotNull
   public abstract ReadableDataPoint<ShortVersion> getHardwareSoftwareVersion();

   @NotNull
   public abstract ReadableDataPoint<ShortVersion> getHardwareVersion();

   @NotNull
   public abstract ReadableDataPoint<SoftwareVersion> getBootloaderSoftwareVersion();

   @NotNull
   public abstract ReadableDataPoint<SerialNumber> getSerialNumber();

   @NotNull
   public abstract ReadableDataPoint<DateDDMMYYYY> getManufacturingDate();

   @NotNull
   public abstract ReadableDataPoint<ProductName> getProductName();

   @NotNull
   public abstract ReadableDataPoint<PartNumber> getPartNumber();

   @NotNull
   public abstract ReadableDataPoint<Boolean> isSampleSoftware();

   @NotNull
   public abstract List<DataPoint<Object>> getDataPoints();

   @NotNull
   public abstract CallableDataPoint<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> getExecuteInformationManagerCommandBosch();

   @NotNull
   public abstract CallableDataPoint<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> getExecuteInformationManagerCommandIbd();

   @NotNull
   public abstract CallableDataPoint<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> getExecuteInformationManagerCommandOem();

   @NotNull
   public abstract CallableDataPoint<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> getExecuteInformationManagerCommandSp();

   // final entfernt: Java verbietet das Verdecken finaler statischer Methoden (JVM erlaubt es)
   public static Logger access$getLOGGER$cp() {
      return LOGGER;
   }

   static {
      Logger var10000 = LoggerFactory.getLogger(Companion.getClass());
      Intrinsics.checkNotNullExpressionValue(var10000, "getLogger(this::class.java)");
      LOGGER = var10000;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0007\u001a\u00020\bX\u0086T\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0004\n\u0002\u0010\t\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/ComponentMessageBusWrapper$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "getLOGGER",
            "()Lorg/slf4j/Logger;",
            "MOCK_BASE",
            "Lkotlin/UInt;",
            "I",
            "domain-framework"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Logger getLOGGER() {
         return ComponentMessageBusWrapper.access$getLOGGER$cp();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
