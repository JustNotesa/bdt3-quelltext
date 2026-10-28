package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.teamviewer;

import com.bosch.ebike.diagnostic.common.bus.AddressBook;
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
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\u0007B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/teamviewer/TeamViewerInteraction;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "()V",
         "address",
         "Ljava/net/URI;",
         "getAddress",
         "()Ljava/net/URI;",
         "Methods",
         "domain-framework"
   }
)
public final class TeamViewerInteraction extends AddressBook {
   @NotNull
   public static final TeamViewerInteraction INSTANCE = new TeamViewerInteraction();
   @NotNull
   private static final URI address = uri$init("/TeamViewerInteraction/");

   private TeamViewerInteraction() {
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
      d1 = "\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u0002H\u00010\u0002:\u0002\t\nB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0002\u000b\f\u00a8\u0006\r",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/teamviewer/TeamViewerInteraction$Methods;",
            "RType",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "IsToolInstalled",
            "StartTool",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/teamviewer/TeamViewerInteraction$Methods$IsToolInstalled;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/teamviewer/TeamViewerInteraction$Methods$StartTool;",
            "domain-framework"
      }
   )
   public abstract static sealed class Methods<RType>
      extends Method<Unit, RType>
      permits TeamViewerInteraction.Methods.IsToolInstalled,
      TeamViewerInteraction.Methods.StartTool {
      @NotNull
      private final URI baseAddress = TeamViewerInteraction.INSTANCE.getAddress();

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
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/teamviewer/TeamViewerInteraction$Methods$IsToolInstalled;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/teamviewer/TeamViewerInteraction$Methods;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class IsToolInstalled extends TeamViewerInteraction.Methods<Boolean> {
         @NotNull
         public static final TeamViewerInteraction.Methods.IsToolInstalled INSTANCE = new TeamViewerInteraction.Methods.IsToolInstalled();

         private IsToolInstalled() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/teamviewer/TeamViewerInteraction$Methods$StartTool;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/teamviewer/TeamViewerInteraction$Methods;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class StartTool extends TeamViewerInteraction.Methods<Unit> {
         @NotNull
         public static final TeamViewerInteraction.Methods.StartTool INSTANCE = new TeamViewerInteraction.Methods.StartTool();

         private StartTool() {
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
