package com.bosch.ebike.diagnostic.domain.service.pki;

import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.Method;
import java.net.URI;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u0007\bB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\t",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/service/pki/PkiAddress;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "()V",
         "address",
         "Ljava/net/URI;",
         "getAddress",
         "()Ljava/net/URI;",
         "DataPoints",
         "Methods",
         "eds-domain"
   }
)
public final class PkiAddress extends AddressBook {
   @NotNull
   public static final PkiAddress INSTANCE = new PkiAddress();
   @NotNull
   private static final URI address;

   static {
      // Kotlin: geprüfte Ausnahme unverändert weiterwerfen (wie im Bytecode)
      try {
         address = new URI("/PKI/");
      } catch (java.net.URISyntaxException $e) {
         throw PkiAddress.<RuntimeException>sneakyThrow($e);
      }
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }

   private PkiAddress() {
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
            "Lcom/bosch/ebike/diagnostic/domain/service/pki/PkiAddress$DataPoints;",
            "PayloadType",
            "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "CurrentPkis",
            "InconsistentPkiDetected",
            "Lcom/bosch/ebike/diagnostic/domain/service/pki/PkiAddress$DataPoints$CurrentPkis;",
            "Lcom/bosch/ebike/diagnostic/domain/service/pki/PkiAddress$DataPoints$InconsistentPkiDetected;",
            "eds-domain"
      }
   )
   public abstract static sealed class DataPoints<PayloadType>
      extends DataPoint<PayloadType>
      permits PkiAddress.DataPoints.CurrentPkis,
      PkiAddress.DataPoints.InconsistentPkiDetected {
      @NotNull
      private final URI baseAddress = PkiAddress.INSTANCE.getAddress();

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
         d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0005\u00a8\u0006\u0006",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/service/pki/PkiAddress$DataPoints$CurrentPkis;",
               "Lcom/bosch/ebike/diagnostic/domain/service/pki/PkiAddress$DataPoints;",
               "",
               "Lcom/bosch/ebike/diagnostic/domain/service/pki/PkiComponent;",
               "Lcom/bosch/ebike/diagnostic/domain/service/pki/Pki;",
               "()V",
               "eds-domain"
         }
      )
      public static final class CurrentPkis extends PkiAddress.DataPoints<Map<PkiComponent, ? extends Pki>> {
         @NotNull
         public static final PkiAddress.DataPoints.CurrentPkis INSTANCE = new PkiAddress.DataPoints.CurrentPkis();

         private CurrentPkis() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/service/pki/PkiAddress$DataPoints$InconsistentPkiDetected;",
               "Lcom/bosch/ebike/diagnostic/domain/service/pki/PkiAddress$DataPoints;",
               "",
               "()V",
               "eds-domain"
         }
      )
      public static final class InconsistentPkiDetected extends PkiAddress.DataPoints<Boolean> {
         @NotNull
         public static final PkiAddress.DataPoints.InconsistentPkiDetected INSTANCE = new PkiAddress.DataPoints.InconsistentPkiDetected();

         private InconsistentPkiDetected() {
            super(null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003:\u0002\t\nB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0002\u000b\f\u00a8\u0006\r",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/service/pki/PkiAddress$Methods;",
            "A",
            "R",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "CertificateToPkiString",
            "IsContainerPkiInconsistent",
            "Lcom/bosch/ebike/diagnostic/domain/service/pki/PkiAddress$Methods$CertificateToPkiString;",
            "Lcom/bosch/ebike/diagnostic/domain/service/pki/PkiAddress$Methods$IsContainerPkiInconsistent;",
            "eds-domain"
      }
   )
   public abstract static sealed class Methods<A, R>
      extends Method<A, R>
      permits PkiAddress.Methods.CertificateToPkiString,
      PkiAddress.Methods.IsContainerPkiInconsistent {
      @NotNull
      private final URI baseAddress = PkiAddress.INSTANCE.getAddress();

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
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/service/pki/PkiAddress$Methods$CertificateToPkiString;",
               "Lcom/bosch/ebike/diagnostic/domain/service/pki/PkiAddress$Methods;",
               "",
               "",
               "()V",
               "eds-domain"
         }
      )
      public static final class CertificateToPkiString extends PkiAddress.Methods<byte[], String> {
         @NotNull
         public static final PkiAddress.Methods.CertificateToPkiString INSTANCE = new PkiAddress.Methods.CertificateToPkiString();

         private CertificateToPkiString() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0005\u00a8\u0006\u0006",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/service/pki/PkiAddress$Methods$IsContainerPkiInconsistent;",
               "Lcom/bosch/ebike/diagnostic/domain/service/pki/PkiAddress$Methods;",
               "",
               "",
               "",
               "()V",
               "eds-domain"
         }
      )
      public static final class IsContainerPkiInconsistent extends PkiAddress.Methods<Set<? extends String>, Boolean> {
         @NotNull
         public static final PkiAddress.Methods.IsContainerPkiInconsistent INSTANCE = new PkiAddress.Methods.IsContainerPkiInconsistent();

         private IsContainerPkiInconsistent() {
            super(null);
         }
      }
   }
}
