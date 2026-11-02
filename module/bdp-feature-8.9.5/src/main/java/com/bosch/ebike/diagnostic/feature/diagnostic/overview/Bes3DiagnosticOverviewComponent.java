package com.bosch.ebike.diagnostic.feature.diagnostic.overview;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Diagnosable;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentRuntimeState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.Battery;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BleDevice;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BikeComponentIssue;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.domain.common.productname.ProductName;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0007\u0012\u0006\u0010\u0014\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\u0015J\u0013\u0010,\u001a\u00020\u00072\b\u0010-\u001a\u0004\u0018\u00010.H\u0096\u0002J\u0012\u0010/\u001a\u00020\u00072\b\u0010-\u001a\u0004\u0018\u00010\u0001H\u0016J\b\u00100\u001a\u000201H\u0016J\u001a\u00102\u001a\u00020\u00072\b\u0010-\u001a\u0004\u0018\u00010\u00012\u0006\u00103\u001a\u00020\u0007H\u0002J\b\u00104\u001a\u00020\u0007H\u0016J\b\u00105\u001a\u00020\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u001bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u000bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010 R\u0014\u0010\f\u001a\u00020\rX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010#R\u0014\u0010\u0014\u001a\u00020\u000bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010 R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0014\u0010\u0013\u001a\u00020\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0019\u00a8\u00066",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/Bes3DiagnosticOverviewComponent;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponent;",
         "base",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Diagnosable;",
         "type",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "connected",
         "",
         "removeAction",
         "Lkotlin/Function0;",
         "productCode",
         "",
         "productName",
         "Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName;",
         "runtimeStates",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState;",
         "issues",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/BikeComponentIssue;",
         "updateAvailable",
         "serialNumber",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Diagnosable;Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;ZLkotlin/jvm/functions/Function0;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName;Ljava/util/List;Ljava/util/List;ZLjava/lang/String;)V",
         "getBase",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Diagnosable;",
         "getConnected",
         "()Z",
         "idObj",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponentIdBes3;",
         "getIdObj",
         "()Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponentIdBes3;",
         "idStr",
         "getIdStr",
         "()Ljava/lang/String;",
         "isRemovable",
         "getIssues",
         "()Ljava/util/List;",
         "getProductCode",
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
         "toString",
         "bdp-feature"
   }
)
public final class Bes3DiagnosticOverviewComponent implements DiagnosticOverviewComponent {
   @NotNull
   private final Diagnosable base;
   @NotNull
   private final TYPE_VARIANT type;
   private final boolean connected;
   @Nullable
   private final Function0<Boolean> removeAction;
   @Nullable
   private final String productCode;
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
   private final DiagnosticOverviewComponentIdBes3 idObj;
   @NotNull
   private final String idStr;
   private final boolean isRemovable;

   public Bes3DiagnosticOverviewComponent(
      @NotNull Diagnosable base,
      @NotNull TYPE_VARIANT type,
      boolean connected,
      @Nullable Function0<Boolean> removeAction,
      @Nullable String productCode,
      @NotNull ProductName productName,
      @NotNull List<? extends ComponentRuntimeState> runtimeStates,
      @NotNull List<BikeComponentIssue> issues,
      boolean updateAvailable,
      @NotNull String serialNumber
   ) {
      super();
      Intrinsics.checkNotNullParameter(base, "base");
      Intrinsics.checkNotNullParameter(type, "type");
      Intrinsics.checkNotNullParameter(productName, "productName");
      Intrinsics.checkNotNullParameter(runtimeStates, "runtimeStates");
      Intrinsics.checkNotNullParameter(issues, "issues");
      Intrinsics.checkNotNullParameter(serialNumber, "serialNumber");
      this.base = base;
      this.type = type;
      this.connected = connected;
      this.removeAction = removeAction;
      this.productCode = productCode;
      this.productName = productName;
      this.runtimeStates = (List)runtimeStates;
      this.issues = issues;
      this.updateAvailable = updateAvailable;
      this.serialNumber = serialNumber;
      this.idObj = new DiagnosticOverviewComponentIdBes3(this.base);
      Diagnosable baseComponent = this.base;
      String idStrValue;
      if (baseComponent instanceof BleDevice) {
         idStrValue = "BLE-" + ((BleDevice)this.base).getId();
      } else if (baseComponent instanceof Battery) {
         idStrValue = "BATTERY-" + ((Battery)this.base).getId();
      } else if (baseComponent instanceof Component) {
         idStrValue = ((Component)this.base).getIdentifier().toUpperCase(Locale.ROOT);
         Intrinsics.checkNotNullExpressionValue(idStrValue, "this as java.lang.String).toUpperCase(Locale.ROOT)");
      } else {
         idStrValue = "UNKNOWN_COMPONENT";
      }

      this.idStr = idStrValue;
      this.isRemovable = !this.getConnected() && this.removeAction != null;
   }

   @NotNull
   public final Diagnosable getBase() {
      return this.base;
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

   @Nullable
   public final String getProductCode() {
      return this.productCode;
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
   public List getIssues() {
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
   public DiagnosticOverviewComponentIdBes3 getIdObj() {
      return this.idObj;
   }

   @NotNull
   @Override
   public String getIdStr() {
      return this.idStr;
   }

   @Override
   public boolean isRemovable() {
      return this.isRemovable;
   }

   @Override
   public boolean remove() {
      return this.removeAction != null ? this.removeAction.invoke() : false;
   }

   @NotNull
   @Override
   public String toString() {
      return "Bes3DiagnosticOverviewComponent(base="
         + this.base
         + ", type="
         + this.getType()
         + ", connected="
         + this.getConnected()
         + ", removeAction="
         + this.removeAction
         + ", productCode="
         + this.productCode
         + ", productName="
         + this.getProductName()
         + ", runtimeStates="
         + this.getRuntimeStates()
         + ", issues="
         + this.getIssues()
         + ", updateAvailable="
         + this.getUpdateAvailable()
         + ", idObj="
         + this.getIdObj()
         + ", idStr='"
         + this.getIdStr()
         + "', isRemovable="
         + this.isRemovable()
         + ")";
   }

   @Override
   public boolean equals(@Nullable Object other) {
      return this.isEqualIgnoringProductName(other instanceof Bes3DiagnosticOverviewComponent ? (Bes3DiagnosticOverviewComponent)other : null, false);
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
            other, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.feature.diagnostic.overview.Bes3DiagnosticOverviewComponent"
         );
         if (!Intrinsics.areEqual(this.base, ((Bes3DiagnosticOverviewComponent)other).base)) {
            return false;
         } else if (this.getType() != ((Bes3DiagnosticOverviewComponent)other).getType()) {
            return false;
         } else if (this.getConnected() != ((Bes3DiagnosticOverviewComponent)other).getConnected()) {
            return false;
         } else if (!Intrinsics.areEqual(this.productCode, ((Bes3DiagnosticOverviewComponent)other).productCode)) {
            return false;
         } else if (!ignoreProductName && !Intrinsics.areEqual(this.getProductName(), ((Bes3DiagnosticOverviewComponent)other).getProductName())) {
            return false;
         } else if (!Intrinsics.areEqual(this.getRuntimeStates(), ((Bes3DiagnosticOverviewComponent)other).getRuntimeStates())) {
            return false;
         } else if (!Intrinsics.areEqual(this.getIssues(), ((Bes3DiagnosticOverviewComponent)other).getIssues())) {
            return false;
         } else if (this.getUpdateAvailable() != ((Bes3DiagnosticOverviewComponent)other).getUpdateAvailable()) {
            return false;
         } else if (!Intrinsics.areEqual(this.getSerialNumber(), ((Bes3DiagnosticOverviewComponent)other).getSerialNumber())) {
            return false;
         } else if (!Intrinsics.areEqual(this.getIdObj(), ((Bes3DiagnosticOverviewComponent)other).getIdObj())) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.getIdStr(), ((Bes3DiagnosticOverviewComponent)other).getIdStr())
               ? false
               : this.isRemovable() == ((Bes3DiagnosticOverviewComponent)other).isRemovable();
         }
      }
   }

   @Override
   public int hashCode() {
      int result = this.base.hashCode();
      result = 31 * result + this.getType().hashCode();
      result = 31 * result + Boolean.hashCode(this.getConnected());
      result = 31 * result + (this.productCode != null ? this.productCode.hashCode() : 0);
      result = 31 * result + this.getProductName().hashCode();
      result = 31 * result + this.getRuntimeStates().hashCode();
      result = 31 * result + this.getIssues().hashCode();
      result = 31 * result + Boolean.hashCode(this.getUpdateAvailable());
      result = 31 * result + this.getSerialNumber().hashCode();
      result = 31 * result + this.getIdObj().hashCode();
      result = 31 * result + this.getIdStr().hashCode();
      return 31 * result + Boolean.hashCode(this.isRemovable());
   }
}
