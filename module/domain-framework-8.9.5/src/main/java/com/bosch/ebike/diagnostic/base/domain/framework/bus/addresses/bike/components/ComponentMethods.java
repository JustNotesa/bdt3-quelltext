package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BikeComponentIssue;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import java.net.URI;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R/\u0010\u0005\u001a \u0012\u0004\u0012\u00020\u0007\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\t0\b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR5\u0010\r\u001a&\u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u000e\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fR'\u0010\u0013\u001a\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00150\u00140\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\fR\u001d\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00180\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\fR5\u0010\u001a\u001a&\u0012\u0004\u0012\u00020\u001b\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u000f0\t0\b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\f\u00a8\u0006\u001e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentMethods;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ProductMethods;",
         "c",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;)V",
         "DeleteAllIssues",
         "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
         "",
         "Ljava/util/concurrent/CompletableFuture;",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "getDeleteAllIssues",
         "()Lcom/bosch/ebike/diagnostic/common/bus/Method;",
         "DeleteIssues",
         "Lkotlin/Triple;",
         "",
         "",
         "Ljava/lang/Runnable;",
         "getDeleteIssues",
         "GetAllDatapoints",
         "",
         "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
         "getGetAllDatapoints",
         "GetIdentificationData",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/IdentificationData;",
         "getGetIdentificationData",
         "GetIssuesForRole",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/IssueRole;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/BikeComponentIssue;",
         "getGetIssuesForRole",
         "domain-framework"
   }
)
public class ComponentMethods extends ProductMethods {
   @NotNull
   private final Method<Triple<List<String>, Runnable, Runnable>, Unit> DeleteIssues;
   @NotNull
   private final Method<Unit, CompletableFuture<Either<ErrorResult, Unit>>> DeleteAllIssues;
   @NotNull
   private final Method<Unit, IdentificationData> GetIdentificationData;
   @NotNull
   private final Method<Unit, Set<DataPoint<?>>> GetAllDatapoints;
   @NotNull
   private final Method<IssueRole, CompletableFuture<Either<ErrorResult, List<BikeComponentIssue>>>> GetIssuesForRole;

   public ComponentMethods(@NotNull Component c) {
      super(c);
      Intrinsics.checkNotNullParameter(c, "c");
      this.DeleteIssues = (Method)(new ComponentMethods.DeleteIssues$1(c));
      this.DeleteAllIssues = new ComponentMethods.DeleteAllIssues$1(c);
      this.GetIdentificationData = new ComponentMethods.GetIdentificationData$1(c);
      this.GetAllDatapoints = (Method)(new ComponentMethods.GetAllDatapoints$1(c));
      this.GetIssuesForRole = (Method)(new ComponentMethods.GetIssuesForRole$1(c));
   }

   @NotNull
   public final Method<Triple<List<String>, Runnable, Runnable>, Unit> getDeleteIssues() {
      return this.DeleteIssues;
   }

   @NotNull
   public final Method<Unit, CompletableFuture<Either<ErrorResult, Unit>>> getDeleteAllIssues() {
      return this.DeleteAllIssues;
   }

   @NotNull
   public final Method<Unit, IdentificationData> getGetIdentificationData() {
      return this.GetIdentificationData;
   }

   @NotNull
   public final Method<Unit, Set<DataPoint<?>>> getGetAllDatapoints() {
      return this.GetAllDatapoints;
   }

   @NotNull
   public final Method<IssueRole, CompletableFuture<Either<ErrorResult, List<BikeComponentIssue>>>> getGetIssuesForRole() {
      return this.GetIssuesForRole;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002 \u0012\u0004\u0012\u00020\u0002\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00020\u00040\u00030\u0001R\u001c\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u000b",
      d2 = {
            "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentMethods$DeleteAllIssues$1",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "",
            "Ljava/util/concurrent/CompletableFuture;",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "baseAddress",
            "Ljava/net/URI;",
            "kotlin.jvm.PlatformType",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "domain-framework"
      }
   )
   public static final class DeleteAllIssues$1 extends Method<Unit, CompletableFuture<Either<ErrorResult, Unit>>> {
      private final URI baseAddress;

      DeleteAllIssues$1(Component $c) {
         this.baseAddress = $c.getBase().resolve("DeleteAllIssues/");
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
      d1 = "\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002&\u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0004\u0012\u00020\u00060\u0001R\u001c\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\f",
      d2 = {
            "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentMethods$DeleteIssues$1",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "Lkotlin/Triple;",
            "",
            "",
            "Ljava/lang/Runnable;",
            "",
            "baseAddress",
            "Ljava/net/URI;",
            "kotlin.jvm.PlatformType",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "domain-framework"
      }
   )
   public static final class DeleteIssues$1 extends Method<Triple<? extends List<? extends String>, ? extends Runnable, ? extends Runnable>, Unit> {
      private final URI baseAddress;

      DeleteIssues$1(Component $c) {
         this.baseAddress = $c.getBase().resolve("DeleteIssues/");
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
      d1 = "\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0018\u0012\u0004\u0012\u00020\u0002\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00030\u0001R\u001c\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\u00a8\u0006\n",
      d2 = {
            "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentMethods$GetAllDatapoints$1",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "",
            "",
            "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "baseAddress",
            "Ljava/net/URI;",
            "kotlin.jvm.PlatformType",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "domain-framework"
      }
   )
   public static final class GetAllDatapoints$1 extends Method<Unit, Set<? extends DataPoint<?>>> {
      private final URI baseAddress;

      GetAllDatapoints$1(Component $c) {
         this.baseAddress = $c.getBase().resolve("GetAllDatapoints/");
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
            "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentMethods$GetIdentificationData$1",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/IdentificationData;",
            "baseAddress",
            "Ljava/net/URI;",
            "kotlin.jvm.PlatformType",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "domain-framework"
      }
   )
   public static final class GetIdentificationData$1 extends Method<Unit, IdentificationData> {
      private final URI baseAddress;

      GetIdentificationData$1(Component $c) {
         this.baseAddress = $c.getBase().resolve("GetVersionInfo/");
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
      d1 = "\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002&\u0012\u0004\u0012\u00020\u0002\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00040\u00030\u0001R\u001c\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\r",
      d2 = {
            "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentMethods$GetIssuesForRole$1",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/IssueRole;",
            "Ljava/util/concurrent/CompletableFuture;",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/BikeComponentIssue;",
            "baseAddress",
            "Ljava/net/URI;",
            "kotlin.jvm.PlatformType",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "domain-framework"
      }
   )
   public static final class GetIssuesForRole$1 extends Method<IssueRole, CompletableFuture<Either<ErrorResult, List<? extends BikeComponentIssue>>>> {
      private final URI baseAddress;

      GetIssuesForRole$1(Component $c) {
         this.baseAddress = $c.getBase().resolve("GetIssuesForRole/");
      }

      @Override
      public URI getBaseAddress() {
         return this.baseAddress;
      }
   }
}
