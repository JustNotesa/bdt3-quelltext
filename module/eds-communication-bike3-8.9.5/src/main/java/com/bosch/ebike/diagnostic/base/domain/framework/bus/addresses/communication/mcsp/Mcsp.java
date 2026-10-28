package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.mcsp;

import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.communication.bike3.mcsp.api.McspDataChannel;
import java.net.URI;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0003\t\n\u000bB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/mcsp/Mcsp;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "()V",
         "USB_PROTOCOL_CURRENT_VERSION",
         "",
         "address",
         "Ljava/net/URI;",
         "getAddress",
         "()Ljava/net/URI;",
         "DataPoints",
         "Errors",
         "Methods",
         "eds-communication-bike3"
   }
)
public final class Mcsp extends AddressBook {
   @NotNull
   public static final Mcsp INSTANCE = new Mcsp();
   public static final int USB_PROTOCOL_CURRENT_VERSION = 6;
   @NotNull
   private static final URI address;

   static {
      // Kotlin: geprüfte Ausnahme unverändert weiterwerfen (wie im Bytecode)
      try {
         address = new URI("/Mcsp/");
      } catch (java.net.URISyntaxException $e) {
         throw Mcsp.<RuntimeException>sneakyThrow($e);
      }
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }

   private Mcsp() {
   }

   @NotNull
   @Override
   public URI getAddress() {
      return address;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0002\b\tB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b\u00a8\u0006\f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/mcsp/Mcsp$DataPoints;",
            "T",
            "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "BrcUsbVersion",
            "Connected",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/mcsp/Mcsp$DataPoints$BrcUsbVersion;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/mcsp/Mcsp$DataPoints$Connected;",
            "eds-communication-bike3"
      }
   )
   public abstract static sealed class DataPoints<T> extends DataPoint<T> permits Mcsp.DataPoints.BrcUsbVersion, Mcsp.DataPoints.Connected {
      @NotNull
      private final URI baseAddress = Mcsp.INSTANCE.getAddress();

      private DataPoints() {
      }

      @NotNull
      @Override
      public URI getBaseAddress() {
         return this.baseAddress;
      }

      public DataPoints(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/mcsp/Mcsp$DataPoints$BrcUsbVersion;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/mcsp/Mcsp$DataPoints;",
               "",
               "()V",
               "eds-communication-bike3"
         }
      )
      public static final class BrcUsbVersion extends Mcsp.DataPoints<Integer> {
         @NotNull
         public static final Mcsp.DataPoints.BrcUsbVersion INSTANCE = new Mcsp.DataPoints.BrcUsbVersion();

         private BrcUsbVersion() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/mcsp/Mcsp$DataPoints$Connected;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/mcsp/Mcsp$DataPoints;",
               "",
               "()V",
               "eds-communication-bike3"
         }
      )
      public static final class Connected extends Mcsp.DataPoints<Boolean> {
         @NotNull
         public static final Mcsp.DataPoints.Connected INSTANCE = new Mcsp.DataPoints.Connected();

         private Connected() {
            super(null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0005",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/mcsp/Mcsp$Errors;",
            "",
            "()V",
            "SizeDifference",
            "UsbError",
            "eds-communication-bike3"
      }
   )
   public abstract static class Errors {
      private Errors() {
      }

      public Errors(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/mcsp/Mcsp$Errors$SizeDifference;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "()V",
               "eds-communication-bike3"
         }
      )
      public static final class SizeDifference extends ErrorResult {
         @NotNull
         public static final Mcsp.Errors.SizeDifference INSTANCE = new Mcsp.Errors.SizeDifference();

         private SizeDifference() {
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/mcsp/Mcsp$Errors$UsbError;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "()V",
               "eds-communication-bike3"
         }
      )
      public static final class UsbError extends ErrorResult {
         @NotNull
         public static final Mcsp.Errors.UsbError INSTANCE = new Mcsp.Errors.UsbError();

         private UsbError() {
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001\tB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0001\n\u00a8\u0006\u000b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/mcsp/Mcsp$Methods;",
            "RType",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "GetLbtpChannel",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/mcsp/Mcsp$Methods$GetLbtpChannel;",
            "eds-communication-bike3"
      }
   )
   public abstract static sealed class Methods<RType> extends Method<Unit, RType> permits Mcsp.Methods.GetLbtpChannel {
      @NotNull
      private final URI baseAddress = Mcsp.INSTANCE.getAddress();

      private Methods() {
      }

      @NotNull
      @Override
      public URI getBaseAddress() {
         return this.baseAddress;
      }

      public Methods(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/mcsp/Mcsp$Methods$GetLbtpChannel;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/mcsp/Mcsp$Methods;",
               "Lcom/bosch/ebike/diagnostic/communication/bike3/mcsp/api/McspDataChannel;",
               "()V",
               "eds-communication-bike3"
         }
      )
      public static final class GetLbtpChannel extends Mcsp.Methods<McspDataChannel> {
         @NotNull
         public static final Mcsp.Methods.GetLbtpChannel INSTANCE = new Mcsp.Methods.GetLbtpChannel();

         private GetLbtpChannel() {
            super(null);
         }
      }
   }
}
