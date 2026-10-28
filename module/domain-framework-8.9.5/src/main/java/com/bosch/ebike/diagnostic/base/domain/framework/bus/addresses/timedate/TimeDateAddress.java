package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.timedate;

import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.WritableDataPoint;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import java.net.URI;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0003\u0007\b\tB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\n",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/timedate/TimeDateAddress;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "()V",
         "address",
         "Ljava/net/URI;",
         "getAddress",
         "()Ljava/net/URI;",
         "BrcClockState",
         "DataPoints",
         "Errors",
         "domain-framework"
   }
)
public final class TimeDateAddress extends AddressBook {
   @NotNull
   public static final TimeDateAddress INSTANCE = new TimeDateAddress();
   @NotNull
   private static final URI address = uri$init("/TimeDateAddress/");

   private TimeDateAddress() {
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
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/timedate/TimeDateAddress$BrcClockState;",
            "",
            "(Ljava/lang/String;I)V",
            "NOT_CHECKED",
            "OK",
            "BRC_IN_PAST_OR_AT_MOST_1_DAY_IN_FUTURE",
            "BRC_BETWEEN_1_AND_7_DAYS_IN_FUTURE",
            "BRC_AT_LEAST_7_DAYS_IN_FUTURE",
            "domain-framework"
      }
   )
   public enum BrcClockState {
      NOT_CHECKED,
      OK,
      BRC_IN_PAST_OR_AT_MOST_1_DAY_IN_FUTURE,
      BRC_BETWEEN_1_AND_7_DAYS_IN_FUTURE,
      BRC_AT_LEAST_7_DAYS_IN_FUTURE;

      private static final TimeDateAddress.BrcClockState[] $VALUES = $values();

      private static final TimeDateAddress.BrcClockState[] $values() {
         return new TimeDateAddress.BrcClockState[]{
            NOT_CHECKED, OK, BRC_IN_PAST_OR_AT_MOST_1_DAY_IN_FUTURE, BRC_BETWEEN_1_AND_7_DAYS_IN_FUTURE, BRC_AT_LEAST_7_DAYS_IN_FUTURE
         };
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001\bB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\t\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/timedate/TimeDateAddress$DataPoints;",
            "T",
            "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "BrcTimeState",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/timedate/TimeDateAddress$DataPoints$BrcTimeState;",
            "domain-framework"
      }
   )
   public abstract static sealed class DataPoints<T> extends WritableDataPoint<T> permits TimeDateAddress.DataPoints.BrcTimeState {
      @NotNull
      private final URI baseAddress = TimeDateAddress.INSTANCE.getAddress();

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
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/timedate/TimeDateAddress$DataPoints$BrcTimeState;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/timedate/TimeDateAddress$DataPoints;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/timedate/TimeDateAddress$BrcClockState;",
               "()V",
               "domain-framework"
         }
      )
      public static final class BrcTimeState extends TimeDateAddress.DataPoints<TimeDateAddress.BrcClockState> {
         @NotNull
         public static final TimeDateAddress.DataPoints.BrcTimeState INSTANCE = new TimeDateAddress.DataPoints.BrcTimeState();

         private BrcTimeState() {
            super(null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b6\u0018\u00002\u00020\u0001B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/timedate/TimeDateAddress$Errors;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "()V",
            "domain-framework"
      }
   )
   public abstract static class Errors extends ErrorResult {
      private Errors() {
      }

      public Errors(DefaultConstructorMarker $constructor_marker) {
         this();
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
