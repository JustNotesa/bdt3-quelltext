package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike;

import com.bosch.ebike.bes3.messagebus.DateDDMMYYYY;
import com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.MainUseCase;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Product;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.BikeConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.util.Crc16;
import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.Event;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.bus.WritableDataPoint;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import java.net.URI;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Regex;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u00c7\u0002\u0018\u00002\u00020\u0001:\u0004/012B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0017\u0010\u001a\u001a\u0004\u0018\u00010\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u00a2\u0006\u0002\u0010\u001dJ\u0017\u0010\u001e\u001a\u0004\u0018\u00010\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001f\u00a2\u0006\u0002\u0010 J\u0017\u0010!\u001a\u0004\u0018\u00010\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001f\u00a2\u0006\u0002\u0010 J\u0012\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010#H\u0007J\u000e\u0010%\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020&J\u000e\u0010%\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020'J\u000e\u0010%\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004J\u000e\u0010%\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020#J\u0012\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010$\u001a\u00020#H\u0007J\b\u0010*\u001a\u00020+H\u0007J\u0012\u0010,\u001a\u00020-2\b\u0010$\u001a\u0004\u0018\u00010#H\u0007J\u0012\u0010.\u001a\u00020-2\b\u0010$\u001a\u0004\u0018\u00010#H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0010\u001a\n \u0012*\u0004\u0018\u00010\u00110\u0011X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00063",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Bike;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "()V",
         "DEFAULT_KNOWN_CCF_BACKUP_SLOT_COUNT",
         "",
         "DataPoints",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Bike$BikeDataPoints;",
         "getDataPoints",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Bike$BikeDataPoints;",
         "DataPoints$delegate",
         "Lkotlin/Lazy;",
         "Methods",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Bike$BikeMethods;",
         "getMethods",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Bike$BikeMethods;",
         "Methods$delegate",
         "address",
         "Ljava/net/URI;",
         "kotlin.jvm.PlatformType",
         "getAddress",
         "()Ljava/net/URI;",
         "baseAddress",
         "getBaseAddress",
         "driveUnitWithoutHppRegex",
         "Lkotlin/text/Regex;",
         "mppDriveUnitApplicationRegex",
         "calculateBikeCategoryChecksum",
         "data",
         "Lcom/bosch/ebike/bes3/messagebus/BikeCategoryEnumType$BikeCategoryEnum;",
         "(Lcom/bosch/ebike/bes3/messagebus/BikeCategoryEnumType$BikeCategoryEnum;)Ljava/lang/Short;",
         "calculateFrontWheelCircumferenceChecksum",
         "",
         "(Ljava/lang/Double;)Ljava/lang/Short;",
         "calculateRearWheelCircumferenceChecksum",
         "convertProductCodeToRegex",
         "",
         "productCode",
         "getChecksum",
         "",
         "",
         "getComponent",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
         "getNowAsDateDDMMYYYY",
         "Lcom/bosch/ebike/bes3/messagebus/DateDDMMYYYY;",
         "hasMultiPurposePort",
         "",
         "hasNoHighPowerPort",
         "BikeDataPoints",
         "BikeMethods",
         "Errors",
         "Events",
         "domain-framework"
   }
)
@ExperimentalUnsignedTypes
public final class Bike extends AddressBook {
   @NotNull
   public static final Bike INSTANCE = new Bike();
   @NotNull
   private static final URI baseAddress = uri$init("/BikeData/*");
   private static final URI address = baseAddress.resolve("*");
   @NotNull
   private static final Regex mppDriveUnitApplicationRegex = new Regex("BDU31..");
   @NotNull
   private static final Regex driveUnitWithoutHppRegex = new Regex("BDU31..");
   public static final short DEFAULT_KNOWN_CCF_BACKUP_SLOT_COUNT = 4;
   @NotNull
   private static final Lazy Methods$delegate = LazyKt.lazy(Bike.Methods$2.INSTANCE);
   @NotNull
   private static final Lazy DataPoints$delegate = LazyKt.lazy(Bike.DataPoints$2.INSTANCE);

   private Bike() {
   }

   @NotNull
   public final URI getBaseAddress() {
      return baseAddress;
   }

   @Override
   public URI getAddress() {
      return address;
   }

   @JvmStatic
   @Nullable
   public static final Component getComponent(@NotNull String productCode) {
      Intrinsics.checkNotNullParameter(productCode, "productCode");
      if (KotlinBruecke.StringsKt_startsWith$default(productCode, "BRC", false, 2, null)) {
         return Components.RemoteControl.INSTANCE;
      } else if (KotlinBruecke.StringsKt_startsWith$default(productCode, "BDU", false, 2, null)) {
         return Components.DriveUnit.INSTANCE;
      } else if (KotlinBruecke.StringsKt_startsWith$default(productCode, "BBP", false, 2, null)) {
         return Components.INSTANCE.Battery(0);
      } else if (KotlinBruecke.StringsKt_startsWith$default(productCode, "BHU", false, 2, null)) {
         return Components.HeadUnit.INSTANCE;
      } else if (KotlinBruecke.StringsKt_startsWith$default(productCode, "BAS", false, 2, null)) {
         return Components.AntiLockBrakeSystem.INSTANCE;
      } else {
         return KotlinBruecke.StringsKt_startsWith$default(productCode, "BCM", false, 2, null) ? Components.ConnectModule.INSTANCE : null;
      }
   }

   @JvmStatic
   @NotNull
   public static final DateDDMMYYYY getNowAsDateDDMMYYYY() {
      SimpleDateFormat dateFormat = new SimpleDateFormat("dd.MM.yyyy");
      DateDDMMYYYY var10000 = DateDDMMYYYY.newBuilder().setValue(dateFormat.format(new Date())).build();
      Intrinsics.checkNotNullExpressionValue(var10000, "newBuilder().setValue(da\u2026t.format(Date())).build()");
      return var10000;
   }

   @JvmStatic
   @NotNull
   public static final String convertProductCodeToRegex(@Nullable String productCode) {
      if (productCode != null) {
         String var10000 = KotlinBruecke.StringsKt_replace$default(productCode, "X", ".", false, 4, null);
         if (var10000 != null) {
            var10000 = KotlinBruecke.StringsKt_replace$default(var10000, "x", ".", false, 4, null);
            if (var10000 != null) {
               return var10000;
            }
         }
      }

      return "";
   }

   @JvmStatic
   public static final boolean hasMultiPurposePort(@Nullable String productCode) {
      boolean var10000;
      if (productCode != null) {
         String it = productCode;
         int $i$a$$let$Bike$hasMultiPurposePort$1 = 0;
         var10000 = mppDriveUnitApplicationRegex.matches(it);
      } else {
         var10000 = false;
      }

      return var10000;
   }

   @JvmStatic
   public static final boolean hasNoHighPowerPort(@Nullable String productCode) {
      boolean var10000;
      if (productCode != null) {
         String it = productCode;
         int $i$a$$let$Bike$hasNoHighPowerPort$1 = 0;
         var10000 = driveUnitWithoutHppRegex.matches(it);
      } else {
         var10000 = false;
      }

      return var10000;
   }

   public final short getChecksum(@NotNull String data) {
      Intrinsics.checkNotNullParameter(data, "data");
      String var2 = data;
      Charset var10001 = StandardCharsets.UTF_8;
      Intrinsics.checkNotNullExpressionValue(StandardCharsets.UTF_8, "UTF_8");
      byte[] var3 = var2.getBytes(var10001);
      Intrinsics.checkNotNullExpressionValue(var3, "this as java.lang.String).getBytes(charset)");
      return this.getChecksum(var3);
   }

   public final short getChecksum(short data) {
      ByteBuffer bb = ByteBuffer.allocate(2);
      bb.putShort(data);
      byte[] buf = new byte[2];
      bb.rewind().get(buf);
      return this.getChecksum(buf);
   }

   public final short getChecksum(int data) {
      ByteBuffer bb = ByteBuffer.allocate(4);
      bb.putInt(data);
      byte[] buf = new byte[4];
      bb.rewind().get(buf);
      return this.getChecksum(buf);
   }

   public final short getChecksum(@NotNull byte[] data) {
      Intrinsics.checkNotNullParameter(data, "data");
      return Crc16.crc16(data);
   }

   @Nullable
   public final Short calculateRearWheelCircumferenceChecksum(@Nullable Double data) {
      Short var10000;
      if (data != null) {
         double it = data.doubleValue();
         int $i$a$$let$Bike$calculateRearWheelCircumferenceChecksum$1 = 0;
         var10000 = INSTANCE.getChecksum((short)(10 * it));
      } else {
         var10000 = null;
      }

      return var10000;
   }

   @Nullable
   public final Short calculateFrontWheelCircumferenceChecksum(@Nullable Double data) {
      Short var10000;
      if (data != null) {
         double it = data.doubleValue();
         int $i$a$$let$Bike$calculateFrontWheelCircumferenceChecksum$1 = 0;
         var10000 = INSTANCE.getChecksum((short)(10 * it));
      } else {
         var10000 = null;
      }

      return var10000;
   }

   @Nullable
   public final Short calculateBikeCategoryChecksum(@Nullable BikeCategoryEnum data) {
      Short var10000;
      if (data != null) {
         int $i$a$$let$Bike$calculateBikeCategoryChecksum$1 = 0;
         var10000 = INSTANCE.getChecksum(data.ordinal());
      } else {
         var10000 = null;
      }

      return var10000;
   }

   @NotNull
   public final Bike.BikeMethods getMethods() {
      Lazy var1 = Methods$delegate;
      return (Bike.BikeMethods)var1.getValue();
   }

   @NotNull
   public final Bike.BikeDataPoints getDataPoints() {
      Lazy var1 = DataPoints$delegate;
      return (Bike.BikeDataPoints)var1.getValue();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0007R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014\u00a8\u0006\u0015",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Bike$BikeDataPoints;",
            "",
            "()V",
            "AllIssuesReadOut",
            "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "",
            "getAllIssuesReadOut",
            "()Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "BikeConnectedAndReadOut",
            "getBikeConnectedAndReadOut",
            "CurrentUseCases",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase;",
            "getCurrentUseCases",
            "ID",
            "Ljava/util/UUID;",
            "getID",
            "MainUseCase",
            "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
            "getMainUseCase",
            "()Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
            "domain-framework"
      }
   )
   public static class BikeDataPoints {
      @NotNull
      private final DataPoint<UUID> ID = new Bike.BikeDataPoints.ID$1();
      @NotNull
      private final WritableDataPoint<MainUseCase> MainUseCase = new Bike.BikeDataPoints.MainUseCase$1();
      @NotNull
      private final DataPoint<Set<MainUseCase>> CurrentUseCases = (DataPoint)(new Bike.BikeDataPoints.CurrentUseCases$1());
      @NotNull
      private final DataPoint<Boolean> BikeConnectedAndReadOut = new Bike.BikeDataPoints.BikeConnectedAndReadOut$1();
      @NotNull
      private final DataPoint<Boolean> AllIssuesReadOut = new Bike.BikeDataPoints.AllIssuesReadOut$1();

      @NotNull
      public final DataPoint<UUID> getID() {
         return this.ID;
      }

      @NotNull
      public final WritableDataPoint<MainUseCase> getMainUseCase() {
         return this.MainUseCase;
      }

      @NotNull
      public final DataPoint<Set<MainUseCase>> getCurrentUseCases() {
         return this.CurrentUseCases;
      }

      @NotNull
      public final DataPoint<Boolean> getBikeConnectedAndReadOut() {
         return this.BikeConnectedAndReadOut;
      }

      @NotNull
      public final DataPoint<Boolean> getAllIssuesReadOut() {
         return this.AllIssuesReadOut;
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Bike$BikeDataPoints$AllIssuesReadOut$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class AllIssuesReadOut$1 extends DataPoint<Boolean> {
         private final URI baseAddress = Bike.INSTANCE.getBaseAddress().resolve("AllIssuesReadOut/");

         AllIssuesReadOut$1() {
         }

         @Override
         public URI getBaseAddress() {
            return this.baseAddress;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Bike$BikeDataPoints$BikeConnectedAndReadOut$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class BikeConnectedAndReadOut$1 extends DataPoint<Boolean> {
         private final URI baseAddress = Bike.INSTANCE.getBaseAddress().resolve("BikeConnectedAndReadOut/");

         BikeConnectedAndReadOut$1() {
         }

         @Override
         public URI getBaseAddress() {
            return this.baseAddress;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Bike$BikeDataPoints$CurrentUseCases$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class CurrentUseCases$1 extends DataPoint<Set<? extends MainUseCase>> {
         private final URI baseAddress = Bike.INSTANCE.getBaseAddress().resolve("CurrentUseCases/");

         CurrentUseCases$1() {
         }

         @Override
         public URI getBaseAddress() {
            return this.baseAddress;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Bike$BikeDataPoints$ID$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
               "Ljava/util/UUID;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class ID$1 extends DataPoint<UUID> {
         private final URI baseAddress = Bike.INSTANCE.getBaseAddress().resolve("ID/");

         ID$1() {
         }

         @Override
         public URI getBaseAddress() {
            return this.baseAddress;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Bike$BikeDataPoints$MainUseCase$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class MainUseCase$1 extends WritableDataPoint<MainUseCase> {
         private final URI baseAddress = Bike.INSTANCE.getBaseAddress().resolve("MainUseCase/");

         MainUseCase$1() {
         }

         @Override
         public URI getBaseAddress() {
            return this.baseAddress;
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 /2\u00020\u0001:\u0001/B\u0005\u00a2\u0006\u0002\u0010\u0002R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0019\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR#\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\bR#\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\bR\u0019\u0010\u0017\u001a\n \u000b*\u0004\u0018\u00010\n0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\rR#\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\bR#\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\bR#\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\bR\u0019\u0010\u001f\u001a\n \u000b*\u0004\u0018\u00010\n0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\rR\u0019\u0010!\u001a\n \u000b*\u0004\u0018\u00010\n0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\rR\u0019\u0010#\u001a\n \u000b*\u0004\u0018\u00010\n0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\rR\u001d\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\bR\u001d\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020(0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\bR\u001d\u0010*\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010\bR\u001d\u0010,\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u000f0\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010\b\u00a8\u00060",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Bike$BikeMethods;",
            "",
            "()V",
            "ConfigureBike",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/BikeConfigurationData;",
            "Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;",
            "getConfigureBike",
            "()Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "GetAntiLockBrakeSystem",
            "Ljava/net/URI;",
            "kotlin.jvm.PlatformType",
            "getGetAntiLockBrakeSystem",
            "()Ljava/net/URI;",
            "GetBatteries",
            "",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$Battery;",
            "getGetBatteries",
            "GetBikeComponents",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
            "getGetBikeComponents",
            "GetConnectModule",
            "getGetConnectModule",
            "GetConnectedBikeComponentsAll",
            "getGetConnectedBikeComponentsAll",
            "GetConnectedBikeComponentsInApplication",
            "getGetConnectedBikeComponentsInApplication",
            "GetConnectedBikeComponentsInBootloader",
            "getGetConnectedBikeComponentsInBootloader",
            "GetDriveUnit",
            "getGetDriveUnit",
            "GetHeadUnit",
            "getGetHeadUnit",
            "GetRemoteControl",
            "getGetRemoteControl",
            "ReadIbdConfiguration",
            "getReadIbdConfiguration",
            "ReadOemConfiguration",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/ConfigurationData;",
            "getReadOemConfiguration",
            "ReadOemConfigurationToExisting",
            "getReadOemConfigurationToExisting",
            "SetMainUseCaseAndWait",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase;",
            "getSetMainUseCaseAndWait",
            "Companion",
            "domain-framework"
      }
   )
   public static final class BikeMethods {
      @NotNull
      public static final Bike.BikeMethods.Companion Companion = new Bike.BikeMethods.Companion(null);
      private final URI GetRemoteControl = Bike.INSTANCE.getBaseAddress().resolve("RemoteControlData/");
      private final URI GetDriveUnit = Bike.INSTANCE.getBaseAddress().resolve("DriveUnitData/");
      private final URI GetHeadUnit = Bike.INSTANCE.getBaseAddress().resolve("HeadUnitData/");
      private final URI GetAntiLockBrakeSystem = Bike.INSTANCE.getBaseAddress().resolve("AntiLockBrakeSystemData/");
      private final URI GetConnectModule = Bike.INSTANCE.getBaseAddress().resolve("ConnectModuleData/");
      @NotNull
      private final Method<Unit, List<Components.Battery>> GetBatteries = (Method)(new Bike.BikeMethods.GetBatteries$1());
      @NotNull
      private final Method<Unit, List<Component>> GetBikeComponents = new Bike.BikeMethods.GetBikeComponents$1();
      @NotNull
      private final Method<Unit, List<Component>> GetConnectedBikeComponentsInApplication = new Bike.BikeMethods.GetConnectedBikeComponentsInApplication$1();
      @NotNull
      private final Method<Unit, List<Component>> GetConnectedBikeComponentsInBootloader = new Bike.BikeMethods.GetConnectedBikeComponentsInBootloader$1();
      @NotNull
      private final Method<Unit, List<Component>> GetConnectedBikeComponentsAll = new Bike.BikeMethods.GetConnectedBikeComponentsAll$1();
      @NotNull
      private final Method<Unit, ConfigurationData> ReadOemConfiguration = new Bike.BikeMethods.ReadOemConfiguration$1();
      @NotNull
      private final Method<ConfigurationData, ConfigurationData> ReadOemConfigurationToExisting = new Bike.BikeMethods.ReadOemConfigurationToExisting$1();
      @NotNull
      private final Method<Unit, BikeConfigurationData> ReadIbdConfiguration = new Bike.BikeMethods.ReadIbdConfiguration$1();
      @NotNull
      private final Method<MainUseCase, Unit> SetMainUseCaseAndWait = new Bike.BikeMethods.SetMainUseCaseAndWait$1();
      @NotNull
      private final Method<BikeConfigurationData, SubscribableProgress> ConfigureBike = new Bike.BikeMethods.ConfigureBike$1();
      @NotNull
      private static final Map<Integer, URI> batteryGetMethods = new LinkedHashMap<>();

      public final URI getGetRemoteControl() {
         return this.GetRemoteControl;
      }

      public final URI getGetDriveUnit() {
         return this.GetDriveUnit;
      }

      public final URI getGetHeadUnit() {
         return this.GetHeadUnit;
      }

      public final URI getGetAntiLockBrakeSystem() {
         return this.GetAntiLockBrakeSystem;
      }

      public final URI getGetConnectModule() {
         return this.GetConnectModule;
      }

      @NotNull
      public final Method<Unit, List<Components.Battery>> getGetBatteries() {
         return this.GetBatteries;
      }

      @NotNull
      public final Method<Unit, List<Component>> getGetBikeComponents() {
         return this.GetBikeComponents;
      }

      @NotNull
      public final Method<Unit, List<Component>> getGetConnectedBikeComponentsInApplication() {
         return this.GetConnectedBikeComponentsInApplication;
      }

      @NotNull
      public final Method<Unit, List<Component>> getGetConnectedBikeComponentsInBootloader() {
         return this.GetConnectedBikeComponentsInBootloader;
      }

      @NotNull
      public final Method<Unit, List<Component>> getGetConnectedBikeComponentsAll() {
         return this.GetConnectedBikeComponentsAll;
      }

      @NotNull
      public final Method<Unit, ConfigurationData> getReadOemConfiguration() {
         return this.ReadOemConfiguration;
      }

      @NotNull
      public final Method<ConfigurationData, ConfigurationData> getReadOemConfigurationToExisting() {
         return this.ReadOemConfigurationToExisting;
      }

      @NotNull
      public final Method<Unit, BikeConfigurationData> getReadIbdConfiguration() {
         return this.ReadIbdConfiguration;
      }

      @NotNull
      public final Method<MainUseCase, Unit> getSetMainUseCaseAndWait() {
         return this.SetMainUseCaseAndWait;
      }

      @NotNull
      public final Method<BikeConfigurationData, SubscribableProgress> getConfigureBike() {
         return this.ConfigureBike;
      }

      public static final Map access$getBatteryGetMethods$cp() {
         return batteryGetMethods;
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0005R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Bike$BikeMethods$Companion;",
               "",
               "()V",
               "batteryGetMethods",
               "",
               "",
               "Ljava/net/URI;",
               "GetBattery",
               "id",
               "domain-framework"
         }
      )
      public static final class Companion {
         private Companion() {
         }

         @NotNull
         public final URI GetBattery(int id) {
            Map $this$getOrPut$iv = Bike.BikeMethods.access$getBatteryGetMethods$cp();
            Object key$iv = id;
            int $i$f$getOrPut = 0;
            Object value$iv = $this$getOrPut$iv.get(key$iv);
            Object var8;
            if (value$iv == null) {
               int $i$a$$getOrPut$Bike$BikeMethods$Companion$GetBattery$1 = 0;
               URI var10000 = Bike.INSTANCE.getMethods().getGetBatteries().getBaseAddress().resolve("Get/" + id + "/");
               Intrinsics.checkNotNullExpressionValue(var10000, "Methods.GetBatteries.bas\u2026dress.resolve(\"Get/$id/\")");
               Object answer$iv = var10000;
               $this$getOrPut$iv.put(key$iv, answer$iv);
               var8 = answer$iv;
            } else {
               var8 = value$iv;
            }

            return (URI)var8;
         }

         public Companion(DefaultConstructorMarker $constructor_marker) {
            this();
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Bike$BikeMethods$ConfigureBike$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/BikeConfigurationData;",
               "Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class ConfigureBike$1 extends Method<BikeConfigurationData, SubscribableProgress> {
         private final URI baseAddress = Bike.INSTANCE.getBaseAddress().resolve("ConfigureBike/");

         ConfigureBike$1() {
         }

         @Override
         public URI getBaseAddress() {
            return this.baseAddress;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001R\u001c\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\u00a8\u0006\n",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Bike$BikeMethods$GetBatteries$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
               "",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Components$Battery;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class GetBatteries$1 extends Method<Unit, List<? extends Components.Battery>> {
         private final URI baseAddress = Bike.INSTANCE.getBaseAddress().resolve("Batteries/");

         GetBatteries$1() {
         }

         @Override
         public URI getBaseAddress() {
            return this.baseAddress;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001R\u001c\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\u00a8\u0006\n",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Bike$BikeMethods$GetBikeComponents$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
               "",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class GetBikeComponents$1 extends Method<Unit, List<Component>> {
         private final URI baseAddress = Bike.INSTANCE.getBaseAddress().resolve("Components/");

         GetBikeComponents$1() {
         }

         @Override
         public URI getBaseAddress() {
            return this.baseAddress;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001R\u001c\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\u00a8\u0006\n",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Bike$BikeMethods$GetConnectedBikeComponentsAll$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
               "",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class GetConnectedBikeComponentsAll$1 extends Method<Unit, List<Component>> {
         private final URI baseAddress = Bike.INSTANCE.getBaseAddress().resolve("ConnectedComponentsAll/");

         GetConnectedBikeComponentsAll$1() {
         }

         @Override
         public URI getBaseAddress() {
            return this.baseAddress;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001R\u001c\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\u00a8\u0006\n",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Bike$BikeMethods$GetConnectedBikeComponentsInApplication$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
               "",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class GetConnectedBikeComponentsInApplication$1 extends Method<Unit, List<Component>> {
         private final URI baseAddress = Bike.INSTANCE.getBaseAddress().resolve("ConnectedComponentsInApplication/");

         GetConnectedBikeComponentsInApplication$1() {
         }

         @Override
         public URI getBaseAddress() {
            return this.baseAddress;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001R\u001c\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\u00a8\u0006\n",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Bike$BikeMethods$GetConnectedBikeComponentsInBootloader$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
               "",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class GetConnectedBikeComponentsInBootloader$1 extends Method<Unit, List<Component>> {
         private final URI baseAddress = Bike.INSTANCE.getBaseAddress().resolve("ConnectedComponentsInBootloader/");

         GetConnectedBikeComponentsInBootloader$1() {
         }

         @Override
         public URI getBaseAddress() {
            return this.baseAddress;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Bike$BikeMethods$ReadIbdConfiguration$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/BikeConfigurationData;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class ReadIbdConfiguration$1 extends Method<Unit, BikeConfigurationData> {
         private final URI baseAddress = Bike.INSTANCE.getBaseAddress().resolve("ReadIbdConfiguration/");

         ReadIbdConfiguration$1() {
         }

         @Override
         public URI getBaseAddress() {
            return this.baseAddress;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Bike$BikeMethods$ReadOemConfiguration$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/ConfigurationData;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class ReadOemConfiguration$1 extends Method<Unit, ConfigurationData> {
         private final URI baseAddress = Bike.INSTANCE.getBaseAddress().resolve("ReadOemConfiguration/");

         ReadOemConfiguration$1() {
         }

         @Override
         public URI getBaseAddress() {
            return this.baseAddress;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Bike$BikeMethods$ReadOemConfigurationToExisting$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/ConfigurationData;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class ReadOemConfigurationToExisting$1 extends Method<ConfigurationData, ConfigurationData> {
         private final URI baseAddress = Bike.INSTANCE.getBaseAddress().resolve("ReadOemConfigurationToExisting/");

         ReadOemConfigurationToExisting$1() {
         }

         @Override
         public URI getBaseAddress() {
            return this.baseAddress;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Bike$BikeMethods$SetMainUseCaseAndWait$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class SetMainUseCaseAndWait$1 extends Method<MainUseCase, Unit> {
         private final URI baseAddress = Bike.INSTANCE.getBaseAddress().resolve("SetMainUseCaseAndWait/");

         SetMainUseCaseAndWait$1() {
         }

         @Override
         public URI getBaseAddress() {
            return this.baseAddress;
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Bike$BikeDataPoints;", "invoke"}
   )
   static final class DataPoints$2 extends Lambda<Bike.BikeDataPoints> implements Function0<Bike.BikeDataPoints> {
      public static final Bike.DataPoints$2 INSTANCE = new Bike.DataPoints$2();

      DataPoints$2() {
         super(0);
      }

      @NotNull
      public final Bike.BikeDataPoints invoke() {
         return new Bike.BikeDataPoints();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0001\u0004\u00a8\u0006\u0005",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Bike$Errors;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "()V",
            "ComponentDisconnected",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Bike$Errors$ComponentDisconnected;",
            "domain-framework"
      }
   )
   public abstract static sealed class Errors extends ErrorResult permits Bike.Errors.ComponentDisconnected {
      private Errors() {
      }

      public Errors(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Bike$Errors$ComponentDisconnected;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Bike$Errors;",
               "c",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Product;",
               "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Product;)V",
               "getC",
               "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Product;",
               "component1",
               "copy",
               "equals",
               "",
               "other",
               "",
               "hashCode",
               "",
               "toString",
               "",
               "domain-framework"
         }
      )
      public static final class ComponentDisconnected extends Bike.Errors {
         @NotNull
         private final Product c;

         public ComponentDisconnected(@NotNull Product c) {
            super(null);
            Intrinsics.checkNotNullParameter(c, "c");
            this.c = c;
         }

         @NotNull
         public final Product getC() {
            return this.c;
         }

         @NotNull
         public final Product component1() {
            return this.c;
         }

         @NotNull
         public final Bike.Errors.ComponentDisconnected copy(@NotNull Product c) {
            Intrinsics.checkNotNullParameter(c, "c");
            return new Bike.Errors.ComponentDisconnected(c);
         }

         public static Bike.Errors.ComponentDisconnected copy$default(Bike.Errors.ComponentDisconnected var0, Product var1, int var2, Object var3) {
            if ((var2 & 1) != 0) {
               var1 = var0.c;
            }

            return var0.copy(var1);
         }

         @NotNull
         @Override
         public String toString() {
            return "ComponentDisconnected(c=" + this.c + ")";
         }

         @Override
         public int hashCode() {
            return this.c.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof Bike.Errors.ComponentDisconnected var2) ? false : Intrinsics.areEqual(this.c, var2.c);
            }
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Bike$Events;",
            "PayloadType",
            "Lcom/bosch/ebike/diagnostic/common/bus/Event;",
            "()V",
            "domain-framework"
      }
   )
   public abstract static class Events<PayloadType> extends Event<PayloadType> {
      private Events() {
      }

      public Events(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Bike$BikeMethods;", "invoke"}
   )
   static final class Methods$2 extends Lambda<Bike.BikeMethods> implements Function0<Bike.BikeMethods> {
      public static final Bike.Methods$2 INSTANCE = new Bike.Methods$2();

      Methods$2() {
         super(0);
      }

      @NotNull
      public final Bike.BikeMethods invoke() {
         return new Bike.BikeMethods();
      }
   }

   // Kotlin kennt keine geprüften Ausnahmen: new URI(...) wirft URISyntaxException unverändert weiter (sneakyThrow)
   private static java.net.URI uri$init(String uri) {
      try {
         return new java.net.URI(uri);
      } catch (java.net.URISyntaxException e) {
         throw uri$sneakyThrow(e);
      }
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E uri$sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }
}
