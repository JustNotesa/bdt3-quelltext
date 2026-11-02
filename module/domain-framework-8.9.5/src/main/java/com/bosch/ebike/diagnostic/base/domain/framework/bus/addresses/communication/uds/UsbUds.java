package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds;

import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import java.net.URI;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0003\u0007\b\tB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\n",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UsbUds;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "()V",
         "address",
         "Ljava/net/URI;",
         "getAddress",
         "()Ljava/net/URI;",
         "DataPoints",
         "Errors",
         "Methods",
         "domain-framework"
   }
)
public final class UsbUds extends AddressBook {
   @NotNull
   public static final UsbUds INSTANCE = new UsbUds();
   @NotNull
   private static final URI address = uri$init("/UsbUds/");

   private UsbUds() {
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
      d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001\bB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\t\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UsbUds$DataPoints;",
            "T",
            "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "ConnectedDevice",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UsbUds$DataPoints$ConnectedDevice;",
            "domain-framework"
      }
   )
   public abstract static sealed class DataPoints<T> extends DataPoint<T> permits UsbUds.DataPoints.ConnectedDevice {
      @NotNull
      private final URI baseAddress = UsbUds.INSTANCE.getAddress();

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
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UsbUds$DataPoints$ConnectedDevice;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UsbUds$DataPoints;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/BuiDevice;",
               "()V",
               "domain-framework"
         }
      )
      public static final class ConnectedDevice extends UsbUds.DataPoints<BuiDevice> {
         @NotNull
         public static final UsbUds.DataPoints.ConnectedDevice INSTANCE = new UsbUds.DataPoints.ConnectedDevice();

         private ConnectedDevice() {
            super(null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b6\u0018\u00002\u00020\u0001:\f\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000eB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u000f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UsbUds$Errors;",
            "",
            "()V",
            "ConditionsNotCorrect",
            "ConnectError",
            "NegativeResponse",
            "ProtocolError",
            "RequestOutOfRange",
            "SecurityAccessDenied",
            "ServiceNotSupported",
            "ServiceNotSupportedInActiveSession",
            "SubfunctionNotSupported",
            "SubfunctionNotSupportedInActiveSession",
            "TransmissionFailure",
            "TransmissionTimeout",
            "domain-framework"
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
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UsbUds$Errors$ConditionsNotCorrect;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "()V",
               "domain-framework"
         }
      )
      public static final class ConditionsNotCorrect extends ErrorResult {
         @NotNull
         public static final UsbUds.Errors.ConditionsNotCorrect INSTANCE = new UsbUds.Errors.ConditionsNotCorrect();

         private ConditionsNotCorrect() {
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\n\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UsbUds$Errors$ConnectError;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "pid",
               "",
               "(S)V",
               "getPid",
               "()S",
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
      public static final class ConnectError extends ErrorResult {
         private final short pid;

         public ConnectError(short pid) {
            this.pid = pid;
         }

         public final short getPid() {
            return this.pid;
         }

         public final short component1() {
            return this.pid;
         }

         @NotNull
         public final UsbUds.Errors.ConnectError copy(short pid) {
            return new UsbUds.Errors.ConnectError(pid);
         }

         public static UsbUds.Errors.ConnectError copy$default(UsbUds.Errors.ConnectError original, short pid, int mask, Object marker) {
            if ((mask & 1) != 0) {
               pid = original.pid;
            }

            return original.copy(pid);
         }

         @NotNull
         @Override
         public String toString() {
            return "ConnectError(pid=" + this.pid + ")";
         }

         @Override
         public int hashCode() {
            return Short.hashCode(this.pid);
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof UsbUds.Errors.ConnectError connectError) ? false : this.pid == connectError.pid;
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UsbUds$Errors$NegativeResponse;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "errorCode",
               "",
               "(B)V",
               "getErrorCode",
               "()B",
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
      public static final class NegativeResponse extends ErrorResult {
         private final byte errorCode;

         public NegativeResponse(byte errorCode) {
            this.errorCode = errorCode;
         }

         public final byte getErrorCode() {
            return this.errorCode;
         }

         public final byte component1() {
            return this.errorCode;
         }

         @NotNull
         public final UsbUds.Errors.NegativeResponse copy(byte errorCode) {
            return new UsbUds.Errors.NegativeResponse(errorCode);
         }

         public static UsbUds.Errors.NegativeResponse copy$default(UsbUds.Errors.NegativeResponse original, byte errorCode, int mask, Object marker) {
            if ((mask & 1) != 0) {
               errorCode = original.errorCode;
            }

            return original.copy(errorCode);
         }

         @NotNull
         @Override
         public String toString() {
            return "NegativeResponse(errorCode=" + this.errorCode + ")";
         }

         @Override
         public int hashCode() {
            return Byte.hashCode(this.errorCode);
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof UsbUds.Errors.NegativeResponse negativeResponse) ? false : this.errorCode == negativeResponse.errorCode;
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UsbUds$Errors$ProtocolError;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "id",
               "",
               "(I)V",
               "getId",
               "()I",
               "component1",
               "copy",
               "equals",
               "",
               "other",
               "",
               "hashCode",
               "toString",
               "",
               "domain-framework"
         }
      )
      public static final class ProtocolError extends ErrorResult {
         private final int id;

         public ProtocolError(int id) {
            this.id = id;
         }

         public final int getId() {
            return this.id;
         }

         public final int component1() {
            return this.id;
         }

         @NotNull
         public final UsbUds.Errors.ProtocolError copy(int id) {
            return new UsbUds.Errors.ProtocolError(id);
         }

         public static UsbUds.Errors.ProtocolError copy$default(UsbUds.Errors.ProtocolError original, int id, int mask, Object marker) {
            if ((mask & 1) != 0) {
               id = original.id;
            }

            return original.copy(id);
         }

         @NotNull
         @Override
         public String toString() {
            return "ProtocolError(id=" + this.id + ")";
         }

         @Override
         public int hashCode() {
            return Integer.hashCode(this.id);
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof UsbUds.Errors.ProtocolError protocolError) ? false : this.id == protocolError.id;
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UsbUds$Errors$RequestOutOfRange;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "()V",
               "domain-framework"
         }
      )
      public static final class RequestOutOfRange extends ErrorResult {
         @NotNull
         public static final UsbUds.Errors.RequestOutOfRange INSTANCE = new UsbUds.Errors.RequestOutOfRange();

         private RequestOutOfRange() {
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UsbUds$Errors$SecurityAccessDenied;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "()V",
               "domain-framework"
         }
      )
      public static final class SecurityAccessDenied extends ErrorResult {
         @NotNull
         public static final UsbUds.Errors.SecurityAccessDenied INSTANCE = new UsbUds.Errors.SecurityAccessDenied();

         private SecurityAccessDenied() {
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UsbUds$Errors$ServiceNotSupported;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "()V",
               "domain-framework"
         }
      )
      public static final class ServiceNotSupported extends ErrorResult {
         @NotNull
         public static final UsbUds.Errors.ServiceNotSupported INSTANCE = new UsbUds.Errors.ServiceNotSupported();

         private ServiceNotSupported() {
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UsbUds$Errors$ServiceNotSupportedInActiveSession;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "()V",
               "domain-framework"
         }
      )
      public static final class ServiceNotSupportedInActiveSession extends ErrorResult {
         @NotNull
         public static final UsbUds.Errors.ServiceNotSupportedInActiveSession INSTANCE = new UsbUds.Errors.ServiceNotSupportedInActiveSession();

         private ServiceNotSupportedInActiveSession() {
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UsbUds$Errors$SubfunctionNotSupported;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "()V",
               "domain-framework"
         }
      )
      public static final class SubfunctionNotSupported extends ErrorResult {
         @NotNull
         public static final UsbUds.Errors.SubfunctionNotSupported INSTANCE = new UsbUds.Errors.SubfunctionNotSupported();

         private SubfunctionNotSupported() {
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UsbUds$Errors$SubfunctionNotSupportedInActiveSession;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "()V",
               "domain-framework"
         }
      )
      public static final class SubfunctionNotSupportedInActiveSession extends ErrorResult {
         @NotNull
         public static final UsbUds.Errors.SubfunctionNotSupportedInActiveSession INSTANCE = new UsbUds.Errors.SubfunctionNotSupportedInActiveSession();

         private SubfunctionNotSupportedInActiveSession() {
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UsbUds$Errors$TransmissionFailure;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "()V",
               "domain-framework"
         }
      )
      public static final class TransmissionFailure extends ErrorResult {
         @NotNull
         public static final UsbUds.Errors.TransmissionFailure INSTANCE = new UsbUds.Errors.TransmissionFailure();

         private TransmissionFailure() {
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UsbUds$Errors$TransmissionTimeout;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "request",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UdsRequest;",
               "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UdsRequest;)V",
               "getRequest",
               "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UdsRequest;",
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
      public static final class TransmissionTimeout extends ErrorResult {
         @NotNull
         private final UdsRequest request;

         public TransmissionTimeout(@NotNull UdsRequest request) {
            super();
            Intrinsics.checkNotNullParameter(request, "request");
            this.request = request;
         }

         @NotNull
         public final UdsRequest getRequest() {
            return this.request;
         }

         @NotNull
         public final UdsRequest component1() {
            return this.request;
         }

         @NotNull
         public final UsbUds.Errors.TransmissionTimeout copy(@NotNull UdsRequest request) {
            Intrinsics.checkNotNullParameter(request, "request");
            return new UsbUds.Errors.TransmissionTimeout(request);
         }

         public static UsbUds.Errors.TransmissionTimeout copy$default(UsbUds.Errors.TransmissionTimeout original, UdsRequest request, int mask, Object marker) {
            if ((mask & 1) != 0) {
               request = original.request;
            }

            return original.copy(request);
         }

         @NotNull
         @Override
         public String toString() {
            return "TransmissionTimeout(request=" + this.request + ")";
         }

         @Override
         public int hashCode() {
            return this.request.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof UsbUds.Errors.TransmissionTimeout transmissionTimeout) ? false : Intrinsics.areEqual(this.request, transmissionTimeout.request);
            }
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003:\u0005\t\n\u000b\f\rB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0005\u000e\u000f\u0010\u0011\u0012\u00a8\u0006\u0013",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UsbUds$Methods;",
            "A",
            "R",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "ConnectDevice",
            "DisconnectDevice",
            "SelectProtocol",
            "SendRequest",
            "SendRequestNoResponse",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UsbUds$Methods$ConnectDevice;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UsbUds$Methods$DisconnectDevice;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UsbUds$Methods$SelectProtocol;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UsbUds$Methods$SendRequest;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UsbUds$Methods$SendRequestNoResponse;",
            "domain-framework"
      }
   )
   public abstract static sealed class Methods<A, R>
      extends Method<A, R>
      permits UsbUds.Methods.ConnectDevice,
      UsbUds.Methods.DisconnectDevice,
      UsbUds.Methods.SelectProtocol,
      UsbUds.Methods.SendRequest,
      UsbUds.Methods.SendRequestNoResponse {
      @NotNull
      private final URI baseAddress = UsbUds.INSTANCE.getAddress();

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
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UsbUds$Methods$ConnectDevice;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UsbUds$Methods;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/BuiDevice;",
               "()V",
               "domain-framework"
         }
      )
      public static final class ConnectDevice extends UsbUds.Methods<Short, BuiDevice> {
         @NotNull
         public static final UsbUds.Methods.ConnectDevice INSTANCE = new UsbUds.Methods.ConnectDevice();

         private ConnectDevice() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UsbUds$Methods$DisconnectDevice;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UsbUds$Methods;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class DisconnectDevice extends UsbUds.Methods<Unit, Unit> {
         @NotNull
         public static final UsbUds.Methods.DisconnectDevice INSTANCE = new UsbUds.Methods.DisconnectDevice();

         private DisconnectDevice() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UsbUds$Methods$SelectProtocol;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UsbUds$Methods;",
               "",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class SelectProtocol extends UsbUds.Methods<Integer, Unit> {
         @NotNull
         public static final UsbUds.Methods.SelectProtocol INSTANCE = new UsbUds.Methods.SelectProtocol();

         private SelectProtocol() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UsbUds$Methods$SendRequest;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UsbUds$Methods;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UdsRequest;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class SendRequest extends UsbUds.Methods<UdsRequest, byte[]> {
         @NotNull
         public static final UsbUds.Methods.SendRequest INSTANCE = new UsbUds.Methods.SendRequest();

         private SendRequest() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UsbUds$Methods$SendRequestNoResponse;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UsbUds$Methods;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/uds/UdsRequest;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class SendRequestNoResponse extends UsbUds.Methods<UdsRequest, Unit> {
         @NotNull
         public static final UsbUds.Methods.SendRequestNoResponse INSTANCE = new UsbUds.Methods.SendRequestNoResponse();

         private SendRequestNoResponse() {
            super(null);
         }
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
