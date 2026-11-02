package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.manufacturelog.LogEntry;
import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import java.io.File;
import java.net.URI;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.Pair;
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
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ManufacturingLog;",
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
public final class ManufacturingLog extends AddressBook {
   @NotNull
   public static final ManufacturingLog INSTANCE = new ManufacturingLog();
   @NotNull
   private static final URI address = uri$init("/ManufacturingLog/");

   private ManufacturingLog() {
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
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ManufacturingLog$DataPoints;",
            "T",
            "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "UnexportedCloudEntries",
            "UnexportedLocalEntries",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ManufacturingLog$DataPoints$UnexportedCloudEntries;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ManufacturingLog$DataPoints$UnexportedLocalEntries;",
            "domain-framework"
      }
   )
   public abstract static sealed class DataPoints<T>
      extends DataPoint<T>
      permits ManufacturingLog.DataPoints.UnexportedCloudEntries,
      ManufacturingLog.DataPoints.UnexportedLocalEntries {
      @NotNull
      private final URI baseAddress = ManufacturingLog.INSTANCE.getAddress();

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
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ManufacturingLog$DataPoints$UnexportedCloudEntries;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ManufacturingLog$DataPoints;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class UnexportedCloudEntries extends ManufacturingLog.DataPoints<Integer> {
         @NotNull
         public static final ManufacturingLog.DataPoints.UnexportedCloudEntries INSTANCE = new ManufacturingLog.DataPoints.UnexportedCloudEntries();

         private UnexportedCloudEntries() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ManufacturingLog$DataPoints$UnexportedLocalEntries;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ManufacturingLog$DataPoints;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class UnexportedLocalEntries extends ManufacturingLog.DataPoints<Integer> {
         @NotNull
         public static final ManufacturingLog.DataPoints.UnexportedLocalEntries INSTANCE = new ManufacturingLog.DataPoints.UnexportedLocalEntries();

         private UnexportedLocalEntries() {
            super(null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0005\b\t\n\u000b\f\u00a8\u0006\r",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ManufacturingLog$Errors;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "()V",
            "CloudExportFailed",
            "LocalExportFailed",
            "LogfileParseError",
            "LogfileUploadError",
            "NotLoggedIn",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ManufacturingLog$Errors$CloudExportFailed;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ManufacturingLog$Errors$LocalExportFailed;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ManufacturingLog$Errors$LogfileParseError;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ManufacturingLog$Errors$LogfileUploadError;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ManufacturingLog$Errors$NotLoggedIn;",
            "domain-framework"
      }
   )
   public abstract static sealed class Errors
      extends ErrorResult
      permits ManufacturingLog.Errors.CloudExportFailed,
      ManufacturingLog.Errors.LocalExportFailed,
      ManufacturingLog.Errors.LogfileParseError,
      ManufacturingLog.Errors.LogfileUploadError,
      ManufacturingLog.Errors.NotLoggedIn {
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
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ManufacturingLog$Errors$CloudExportFailed;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ManufacturingLog$Errors;",
               "inner",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "(Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;)V",
               "getInner",
               "()Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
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
      public static final class CloudExportFailed extends ManufacturingLog.Errors {
         @NotNull
         private final ErrorResult inner;

         public CloudExportFailed(@NotNull ErrorResult inner) {
            super(null);
            Intrinsics.checkNotNullParameter(inner, "inner");
            this.inner = inner;
         }

         @NotNull
         public final ErrorResult getInner() {
            return this.inner;
         }

         @NotNull
         public final ErrorResult component1() {
            return this.inner;
         }

         @NotNull
         public final ManufacturingLog.Errors.CloudExportFailed copy(@NotNull ErrorResult inner) {
            Intrinsics.checkNotNullParameter(inner, "inner");
            return new ManufacturingLog.Errors.CloudExportFailed(inner);
         }

         public static ManufacturingLog.Errors.CloudExportFailed copy$default(
            ManufacturingLog.Errors.CloudExportFailed this$0, ErrorResult inner, int mask, Object marker
         ) {
            if ((mask & 1) != 0) {
               inner = this$0.inner;
            }

            return this$0.copy(inner);
         }

         @NotNull
         @Override
         public String toString() {
            return "CloudExportFailed(inner=" + this.inner + ")";
         }

         @Override
         public int hashCode() {
            return this.inner.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof ManufacturingLog.Errors.CloudExportFailed otherCloudExportFailed) ? false : Intrinsics.areEqual(this.inner, otherCloudExportFailed.inner);
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ManufacturingLog$Errors$LocalExportFailed;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ManufacturingLog$Errors;",
               "inner",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "(Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;)V",
               "getInner",
               "()Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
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
      public static final class LocalExportFailed extends ManufacturingLog.Errors {
         @NotNull
         private final ErrorResult inner;

         public LocalExportFailed(@NotNull ErrorResult inner) {
            super(null);
            Intrinsics.checkNotNullParameter(inner, "inner");
            this.inner = inner;
         }

         @NotNull
         public final ErrorResult getInner() {
            return this.inner;
         }

         @NotNull
         public final ErrorResult component1() {
            return this.inner;
         }

         @NotNull
         public final ManufacturingLog.Errors.LocalExportFailed copy(@NotNull ErrorResult inner) {
            Intrinsics.checkNotNullParameter(inner, "inner");
            return new ManufacturingLog.Errors.LocalExportFailed(inner);
         }

         public static ManufacturingLog.Errors.LocalExportFailed copy$default(
            ManufacturingLog.Errors.LocalExportFailed this$0, ErrorResult inner, int mask, Object marker
         ) {
            if ((mask & 1) != 0) {
               inner = this$0.inner;
            }

            return this$0.copy(inner);
         }

         @NotNull
         @Override
         public String toString() {
            return "LocalExportFailed(inner=" + this.inner + ")";
         }

         @Override
         public int hashCode() {
            return this.inner.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof ManufacturingLog.Errors.LocalExportFailed otherLocalExportFailed) ? false : Intrinsics.areEqual(this.inner, otherLocalExportFailed.inner);
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ManufacturingLog$Errors$LogfileParseError;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ManufacturingLog$Errors;",
               "()V",
               "domain-framework"
         }
      )
      public static final class LogfileParseError extends ManufacturingLog.Errors {
         @NotNull
         public static final ManufacturingLog.Errors.LogfileParseError INSTANCE = new ManufacturingLog.Errors.LogfileParseError();

         private LogfileParseError() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ManufacturingLog$Errors$LogfileUploadError;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ManufacturingLog$Errors;",
               "()V",
               "domain-framework"
         }
      )
      public static final class LogfileUploadError extends ManufacturingLog.Errors {
         @NotNull
         public static final ManufacturingLog.Errors.LogfileUploadError INSTANCE = new ManufacturingLog.Errors.LogfileUploadError();

         private LogfileUploadError() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ManufacturingLog$Errors$NotLoggedIn;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ManufacturingLog$Errors;",
               "()V",
               "domain-framework"
         }
      )
      public static final class NotLoggedIn extends ManufacturingLog.Errors {
         @NotNull
         public static final ManufacturingLog.Errors.NotLoggedIn INSTANCE = new ManufacturingLog.Errors.NotLoggedIn();

         private NotLoggedIn() {
            super(null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003:\u0003\t\n\u000bB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0003\f\r\u000e\u00a8\u0006\u000f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ManufacturingLog$Methods;",
            "A",
            "R",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "AddLogEntry",
            "ProcessPendingExports",
            "UploadLogEntriesWithProgressConsumer",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ManufacturingLog$Methods$AddLogEntry;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ManufacturingLog$Methods$ProcessPendingExports;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ManufacturingLog$Methods$UploadLogEntriesWithProgressConsumer;",
            "domain-framework"
      }
   )
   public abstract static sealed class Methods<A, R>
      extends Method<A, R>
      permits ManufacturingLog.Methods.AddLogEntry,
      ManufacturingLog.Methods.ProcessPendingExports,
      ManufacturingLog.Methods.UploadLogEntriesWithProgressConsumer {
      @NotNull
      private final URI baseAddress = ManufacturingLog.INSTANCE.getAddress();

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
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ManufacturingLog$Methods$AddLogEntry;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ManufacturingLog$Methods;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/manufacturelog/LogEntry;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class AddLogEntry extends ManufacturingLog.Methods<LogEntry, Unit> {
         @NotNull
         public static final ManufacturingLog.Methods.AddLogEntry INSTANCE = new ManufacturingLog.Methods.AddLogEntry();

         private AddLogEntry() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ManufacturingLog$Methods$ProcessPendingExports;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ManufacturingLog$Methods;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class ProcessPendingExports extends ManufacturingLog.Methods<Unit, Unit> {
         @NotNull
         public static final ManufacturingLog.Methods.ProcessPendingExports INSTANCE = new ManufacturingLog.Methods.ProcessPendingExports();

         private ProcessPendingExports() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002 \u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0002\u0012\u0004\u0012\u00020\u00060\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ManufacturingLog$Methods$UploadLogEntriesWithProgressConsumer;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ManufacturingLog$Methods;",
               "Lkotlin/Pair;",
               "Ljava/io/File;",
               "Ljava/util/function/Consumer;",
               "",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class UploadLogEntriesWithProgressConsumer extends ManufacturingLog.Methods<Pair<? extends File, ? extends Consumer<Double>>, Unit> {
         @NotNull
         public static final ManufacturingLog.Methods.UploadLogEntriesWithProgressConsumer INSTANCE = new ManufacturingLog.Methods.UploadLogEntriesWithProgressConsumer();

         private UploadLogEntriesWithProgressConsumer() {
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
