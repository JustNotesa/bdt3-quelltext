package com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests;

import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.Event;
import com.bosch.ebike.diagnostic.common.bus.Method;
import java.net.URI;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0003\u0007\b\tB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\n",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestsServiceAddress;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "()V",
         "address",
         "Ljava/net/URI;",
         "getAddress",
         "()Ljava/net/URI;",
         "DataPoints",
         "Events",
         "Methods",
         "bdp-domain"
   }
)
public final class ComponentTestsServiceAddress extends AddressBook {
   @NotNull
   public static final ComponentTestsServiceAddress INSTANCE = new ComponentTestsServiceAddress();
   @NotNull
   private static final URI address = uri$init("/ActuatorTestService/");

   private ComponentTestsServiceAddress() {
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
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestsServiceAddress$DataPoints;",
            "PayloadType",
            "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "ComponentTestResults",
            "ComponentTests",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestsServiceAddress$DataPoints$ComponentTestResults;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestsServiceAddress$DataPoints$ComponentTests;",
            "bdp-domain"
      }
   )
   public abstract static sealed class DataPoints<PayloadType>
      extends DataPoint<PayloadType>
      permits ComponentTestsServiceAddress.DataPoints.ComponentTestResults,
      ComponentTestsServiceAddress.DataPoints.ComponentTests {
      @NotNull
      private final URI baseAddress = ComponentTestsServiceAddress.INSTANCE.getAddress();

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
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestsServiceAddress$DataPoints$ComponentTestResults;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestsServiceAddress$DataPoints;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestResultList;",
               "()V",
               "bdp-domain"
         }
      )
      public static final class ComponentTestResults extends ComponentTestsServiceAddress.DataPoints<ComponentTestResultList> {
         @NotNull
         public static final ComponentTestsServiceAddress.DataPoints.ComponentTestResults INSTANCE = new ComponentTestsServiceAddress.DataPoints.ComponentTestResults();

         private ComponentTestResults() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestsServiceAddress$DataPoints$ComponentTests;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestsServiceAddress$DataPoints;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestList;",
               "()V",
               "bdp-domain"
         }
      )
      public static final class ComponentTests extends ComponentTestsServiceAddress.DataPoints<ComponentTestList> {
         @NotNull
         public static final ComponentTestsServiceAddress.DataPoints.ComponentTests INSTANCE = new ComponentTestsServiceAddress.DataPoints.ComponentTests();

         private ComponentTests() {
            super(null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001\u0004B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0003\u0082\u0001\u0001\u0005\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestsServiceAddress$Events;",
            "T",
            "Lcom/bosch/ebike/diagnostic/common/bus/Event;",
            "()V",
            "ComponentTestsHaveBeenReset",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestsServiceAddress$Events$ComponentTestsHaveBeenReset;",
            "bdp-domain"
      }
   )
   public abstract static sealed class Events<T> extends Event<T> permits ComponentTestsServiceAddress.Events.ComponentTestsHaveBeenReset {
      private Events() {
      }

      public Events(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestsServiceAddress$Events$ComponentTestsHaveBeenReset;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestsServiceAddress$Events;",
               "",
               "()V",
               "bdp-domain"
         }
      )
      public static final class ComponentTestsHaveBeenReset extends ComponentTestsServiceAddress.Events<Unit> {
         @NotNull
         public static final ComponentTestsServiceAddress.Events.ComponentTestsHaveBeenReset INSTANCE = new ComponentTestsServiceAddress.Events.ComponentTestsHaveBeenReset();

         private ComponentTestsHaveBeenReset() {
            super(null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003:\u0004\t\n\u000b\fB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0004\r\u000e\u000f\u0010\u00a8\u0006\u0011",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestsServiceAddress$Methods;",
            "ArgType",
            "RetType",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "ResetTestsAndResults",
            "SetProductName",
            "SetStepTestResult",
            "SetTestNote",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestsServiceAddress$Methods$ResetTestsAndResults;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestsServiceAddress$Methods$SetProductName;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestsServiceAddress$Methods$SetStepTestResult;",
            "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestsServiceAddress$Methods$SetTestNote;",
            "bdp-domain"
      }
   )
   public abstract static sealed class Methods<ArgType, RetType>
      extends Method<ArgType, RetType>
      permits ComponentTestsServiceAddress.Methods.ResetTestsAndResults,
      ComponentTestsServiceAddress.Methods.SetProductName,
      ComponentTestsServiceAddress.Methods.SetStepTestResult,
      ComponentTestsServiceAddress.Methods.SetTestNote {
      @NotNull
      private final URI baseAddress = ComponentTestsServiceAddress.INSTANCE.getAddress();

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
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestsServiceAddress$Methods$ResetTestsAndResults;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestsServiceAddress$Methods;",
               "",
               "()V",
               "bdp-domain"
         }
      )
      public static final class ResetTestsAndResults extends ComponentTestsServiceAddress.Methods<Unit, Unit> {
         @NotNull
         public static final ComponentTestsServiceAddress.Methods.ResetTestsAndResults INSTANCE = new ComponentTestsServiceAddress.Methods.ResetTestsAndResults();

         private ResetTestsAndResults() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestsServiceAddress$Methods$SetProductName;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestsServiceAddress$Methods;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/SetProductNameParams;",
               "",
               "()V",
               "bdp-domain"
         }
      )
      public static final class SetProductName extends ComponentTestsServiceAddress.Methods<SetProductNameParams, Unit> {
         @NotNull
         public static final ComponentTestsServiceAddress.Methods.SetProductName INSTANCE = new ComponentTestsServiceAddress.Methods.SetProductName();

         private SetProductName() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestsServiceAddress$Methods$SetStepTestResult;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestsServiceAddress$Methods;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/SetStepTestResultParams;",
               "",
               "()V",
               "bdp-domain"
         }
      )
      public static final class SetStepTestResult extends ComponentTestsServiceAddress.Methods<SetStepTestResultParams, Unit> {
         @NotNull
         public static final ComponentTestsServiceAddress.Methods.SetStepTestResult INSTANCE = new ComponentTestsServiceAddress.Methods.SetStepTestResult();

         private SetStepTestResult() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestsServiceAddress$Methods$SetTestNote;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ComponentTestsServiceAddress$Methods;",
               "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/SetTestNoteParams;",
               "",
               "()V",
               "bdp-domain"
         }
      )
      public static final class SetTestNote extends ComponentTestsServiceAddress.Methods<SetTestNoteParams, Unit> {
         @NotNull
         public static final ComponentTestsServiceAddress.Methods.SetTestNote INSTANCE = new ComponentTestsServiceAddress.Methods.SetTestNote();

         private SetTestNote() {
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
