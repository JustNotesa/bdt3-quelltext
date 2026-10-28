package com.bosch.ebike.diagnostic.feature.diagnostic.overview;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentRuntimeState;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BikeComponentIssue;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.domain.common.productname.ProductName;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f\u0012\u0006\u0010\u0013\u001a\u00020\t\u0012\u0006\u0010\u0014\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0015J\u0013\u0010*\u001a\u00020\t2\b\u0010+\u001a\u0004\u0018\u00010,H\u0096\u0002J\u0012\u0010-\u001a\u00020\t2\b\u0010+\u001a\u0004\u0018\u00010\u0001H\u0016J\b\u0010.\u001a\u00020/H\u0016J\u001a\u00100\u001a\u00020\t2\b\u0010+\u001a\u0004\u0018\u00010\u00012\u0006\u00101\u001a\u00020\tH\u0002J\b\u00102\u001a\u00020\tH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u001bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\tX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0014\u0010\f\u001a\u00020\rX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\"R\u0014\u0010\u0014\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001fR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0014\u0010\u0013\u001a\u00020\tX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0019\u00a8\u00063",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/Bes2DiagnosticOverviewComponent;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponent;",
         "base",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component;",
         "idStr",
         "",
         "type",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "connected",
         "",
         "removeAction",
         "Lkotlin/Function0;",
         "productName",
         "Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName;",
         "runtimeStates",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState;",
         "issues",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/BikeComponentIssue;",
         "updateAvailable",
         "serialNumber",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;ZLkotlin/jvm/functions/Function0;Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName;Ljava/util/List;Ljava/util/List;ZLjava/lang/String;)V",
         "getBase",
         "()Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component;",
         "getConnected",
         "()Z",
         "idObj",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponentIdBes2;",
         "getIdObj",
         "()Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponentIdBes2;",
         "getIdStr",
         "()Ljava/lang/String;",
         "isRemovable",
         "getIssues",
         "()Ljava/util/List;",
         "getProductName",
         "()Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName;",
         "getRuntimeStates",
         "getSerialNumber",
         "getType",
         "()Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "getUpdateAvailable",
         "equals",
         "other",
         "",
         "equalsIgnoringProductName",
         "hashCode",
         "",
         "isEqualIgnoringProductName",
         "ignoreProductName",
         "remove",
         "bdp-feature"
   }
)
public final class Bes2DiagnosticOverviewComponent implements DiagnosticOverviewComponent {
   @NotNull
   private final Bes2Component base;
   @NotNull
   private final String idStr;
   @NotNull
   private final TYPE_VARIANT type;
   private final boolean connected;
   @Nullable
   private final Function0<Boolean> removeAction;
   @NotNull
   private final ProductName productName;
   @NotNull
   private final List<ComponentRuntimeState> runtimeStates;
   @NotNull
   private final List<BikeComponentIssue> issues;
   private final boolean updateAvailable;
   @NotNull
   private final String serialNumber;
   @NotNull
   private final DiagnosticOverviewComponentIdBes2 idObj;
   private final boolean isRemovable;

   public Bes2DiagnosticOverviewComponent(
      @NotNull Bes2Component base,
      @NotNull String idStr,
      @NotNull TYPE_VARIANT type,
      boolean connected,
      @Nullable Function0<Boolean> removeAction,
      @NotNull ProductName productName,
      @NotNull List<? extends ComponentRuntimeState> runtimeStates,
      @NotNull List<BikeComponentIssue> issues,
      boolean updateAvailable,
      @NotNull String serialNumber
   ) {
      super();
      Intrinsics.checkNotNullParameter(base, "base");
      Intrinsics.checkNotNullParameter(idStr, "idStr");
      Intrinsics.checkNotNullParameter(type, "type");
      Intrinsics.checkNotNullParameter(productName, "productName");
      Intrinsics.checkNotNullParameter(runtimeStates, "runtimeStates");
      Intrinsics.checkNotNullParameter(issues, "issues");
      Intrinsics.checkNotNullParameter(serialNumber, "serialNumber");
      this.base = base;
      this.idStr = idStr;
      this.type = type;
      this.connected = connected;
      this.removeAction = removeAction;
      this.productName = productName;
      this.runtimeStates = runtimeStates;
      this.issues = issues;
      this.updateAvailable = updateAvailable;
      this.serialNumber = serialNumber;
      this.idObj = new DiagnosticOverviewComponentIdBes2(this.base);
      this.isRemovable = this.removeAction != null;
   }

   @NotNull
   public final Bes2Component getBase() {
      return this.base;
   }

   @NotNull
   @Override
   public String getIdStr() {
      return this.idStr;
   }

   @NotNull
   @Override
   public TYPE_VARIANT getType() {
      return this.type;
   }

   @Override
   public boolean getConnected() {
      return this.connected;
   }

   @NotNull
   @Override
   public ProductName getProductName() {
      return this.productName;
   }

   @NotNull
   @Override
   public List<ComponentRuntimeState> getRuntimeStates() {
      return this.runtimeStates;
   }

   @NotNull
   @Override
   public List<BikeComponentIssue> getIssues() {
      return this.issues;
   }

   @Override
   public boolean getUpdateAvailable() {
      return this.updateAvailable;
   }

   @NotNull
   @Override
   public String getSerialNumber() {
      return this.serialNumber;
   }

   @NotNull
   public DiagnosticOverviewComponentIdBes2 getIdObj() {
      return this.idObj;
   }

   @Override
   public boolean isRemovable() {
      return this.isRemovable;
   }

   @Override
   public boolean remove() {
      return this.removeAction != null ? this.removeAction.invoke() : false;
   }

   @Override
   public boolean equals(@Nullable Object other) {
      return this.isEqualIgnoringProductName(other instanceof Bes2DiagnosticOverviewComponent ? (Bes2DiagnosticOverviewComponent)other : null, false);
   }

   @Override
   public boolean equalsIgnoringProductName(@Nullable DiagnosticOverviewComponent other) {
      return this.isEqualIgnoringProductName(other, true);
   }

   private final boolean isEqualIgnoringProductName(DiagnosticOverviewComponent other, boolean ignoreProductName) {
      if (this == other) {
         return true;
      } else if (!Intrinsics.areEqual(this.getClass(), other != null ? other.getClass() : null)) {
         return false;
      } else {
         Intrinsics.checkNotNull(
            other, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.feature.diagnostic.overview.Bes2DiagnosticOverviewComponent"
         );
         if (!Intrinsics.areEqual(this.base, ((Bes2DiagnosticOverviewComponent)other).base)) {
            return false;
         } else if (!Intrinsics.areEqual(this.getIdStr(), ((Bes2DiagnosticOverviewComponent)other).getIdStr())) {
            return false;
         } else if (this.getType() != ((Bes2DiagnosticOverviewComponent)other).getType()) {
            return false;
         } else if (this.getConnected() != ((Bes2DiagnosticOverviewComponent)other).getConnected()) {
            return false;
         } else if (!ignoreProductName && !Intrinsics.areEqual(this.getProductName(), ((Bes2DiagnosticOverviewComponent)other).getProductName())) {
            return false;
         } else if (!Intrinsics.areEqual(this.getRuntimeStates(), ((Bes2DiagnosticOverviewComponent)other).getRuntimeStates())) {
            return false;
         } else if (!Intrinsics.areEqual(this.getIssues(), ((Bes2DiagnosticOverviewComponent)other).getIssues())) {
            return false;
         } else if (this.getUpdateAvailable() != ((Bes2DiagnosticOverviewComponent)other).getUpdateAvailable()) {
            return false;
         } else if (!Intrinsics.areEqual(this.getSerialNumber(), ((Bes2DiagnosticOverviewComponent)other).getSerialNumber())) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.getIdObj(), ((Bes2DiagnosticOverviewComponent)other).getIdObj())
               ? false
               : this.isRemovable() == ((Bes2DiagnosticOverviewComponent)other).isRemovable();
         }
      }
   }

   @Override
   public int hashCode() {
      int result = this.base.hashCode();
      result = 31 * result + this.getIdStr().hashCode();
      result = 31 * result + this.getType().hashCode();
      result = 31 * result + Boolean.hashCode(this.getConnected());
      result = 31 * result + this.getProductName().hashCode();
      result = 31 * result + this.getRuntimeStates().hashCode();
      result = 31 * result + this.getIssues().hashCode();
      result = 31 * result + Boolean.hashCode(this.getUpdateAvailable());
      result = 31 * result + this.getSerialNumber().hashCode();
      result = 31 * result + this.getIdObj().hashCode();
      return 31 * result + Boolean.hashCode(this.isRemovable());
   }
}
