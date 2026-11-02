package com.bosch.ebike.diagnostic.domain.reports;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentRuntimeState;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.Issue;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.IssueMetaData;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.domain.common.productname.ProductName;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailsGroup;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\u0014\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\r0\f0\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0002\u0010\u0011J\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\bH\u00c6\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\u0005H\u00c6\u0003J\u0017\u0010!\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\r0\f0\u0005H\u00c6\u0003J\t\u0010\"\u001a\u00020\u000fH\u00c6\u0003J\t\u0010#\u001a\u00020\u000fH\u00c6\u0003Ji\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\r0\f0\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u00c6\u0001J\u0013\u0010%\u001a\u00020\u000f2\b\u0010&\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010'\u001a\u00020(H\u00d6\u0001J\t\u0010)\u001a\u00020*H\u00d6\u0001R\u0011\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001f\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\r0\f0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013\u00a8\u0006+",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/reports/ReportComponentData;",
         "",
         "typeVariant",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "contentList",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailsGroup;",
         "productName",
         "Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName;",
         "runtimeStates",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState;",
         "issues",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/Issue;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/IssueMetaData;",
         "updateAvailable",
         "",
         "connected",
         "(Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;Ljava/util/List;Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName;Ljava/util/List;Ljava/util/List;ZZ)V",
         "getConnected",
         "()Z",
         "getContentList",
         "()Ljava/util/List;",
         "getIssues",
         "getProductName",
         "()Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName;",
         "getRuntimeStates",
         "getTypeVariant",
         "()Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "getUpdateAvailable",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "component7",
         "copy",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "eds-domain-reports"
   }
)
public final class ReportComponentData {
   @NotNull
   private final TYPE_VARIANT typeVariant;
   @NotNull
   private final List<DiagnosticDetailsGroup> contentList;
   @NotNull
   private final ProductName productName;
   @NotNull
   private final List<ComponentRuntimeState> runtimeStates;
   @NotNull
   private final List<Issue<? extends IssueMetaData>> issues;
   private final boolean updateAvailable;
   private final boolean connected;

   public ReportComponentData(
      @NotNull TYPE_VARIANT typeVariant,
      @NotNull List<DiagnosticDetailsGroup> contentList,
      @NotNull ProductName productName,
      @NotNull List<? extends ComponentRuntimeState> runtimeStates,
      @NotNull List<? extends Issue<? extends IssueMetaData>> issues,
      boolean updateAvailable,
      boolean connected
   ) {
      super();
      Intrinsics.checkNotNullParameter(typeVariant, "typeVariant");
      Intrinsics.checkNotNullParameter(contentList, "contentList");
      Intrinsics.checkNotNullParameter(productName, "productName");
      Intrinsics.checkNotNullParameter(runtimeStates, "runtimeStates");
      Intrinsics.checkNotNullParameter(issues, "issues");
      this.typeVariant = typeVariant;
      this.contentList = contentList;
      this.productName = productName;
      this.runtimeStates = (List)runtimeStates;
      this.issues = (List)issues;
      this.updateAvailable = updateAvailable;
      this.connected = connected;
   }

   @NotNull
   public final TYPE_VARIANT getTypeVariant() {
      return this.typeVariant;
   }

   @NotNull
   public final List<DiagnosticDetailsGroup> getContentList() {
      return this.contentList;
   }

   @NotNull
   public final ProductName getProductName() {
      return this.productName;
   }

   @NotNull
   public final List<ComponentRuntimeState> getRuntimeStates() {
      return this.runtimeStates;
   }

   @NotNull
   public final List<Issue<? extends IssueMetaData>> getIssues() {
      return this.issues;
   }

   public final boolean getUpdateAvailable() {
      return this.updateAvailable;
   }

   public final boolean getConnected() {
      return this.connected;
   }

   @NotNull
   public final TYPE_VARIANT component1() {
      return this.typeVariant;
   }

   @NotNull
   public final List<DiagnosticDetailsGroup> component2() {
      return this.contentList;
   }

   @NotNull
   public final ProductName component3() {
      return this.productName;
   }

   @NotNull
   public final List<ComponentRuntimeState> component4() {
      return this.runtimeStates;
   }

   @NotNull
   public final List<Issue<? extends IssueMetaData>> component5() {
      return this.issues;
   }

   public final boolean component6() {
      return this.updateAvailable;
   }

   public final boolean component7() {
      return this.connected;
   }

   @NotNull
   public final ReportComponentData copy(
      @NotNull TYPE_VARIANT typeVariant,
      @NotNull List<DiagnosticDetailsGroup> contentList,
      @NotNull ProductName productName,
      @NotNull List<? extends ComponentRuntimeState> runtimeStates,
      @NotNull List<? extends Issue<? extends IssueMetaData>> issues,
      boolean updateAvailable,
      boolean connected
   ) {
      Intrinsics.checkNotNullParameter(typeVariant, "typeVariant");
      Intrinsics.checkNotNullParameter(contentList, "contentList");
      Intrinsics.checkNotNullParameter(productName, "productName");
      Intrinsics.checkNotNullParameter(runtimeStates, "runtimeStates");
      Intrinsics.checkNotNullParameter(issues, "issues");
      return new ReportComponentData(typeVariant, contentList, productName, runtimeStates, issues, updateAvailable, connected);
   }

   public static ReportComponentData copy$default(
      ReportComponentData this$0,
      TYPE_VARIANT typeVariant,
      List contentList,
      ProductName productName,
      List runtimeStates,
      List issues,
      boolean updateAvailable,
      boolean connected,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         typeVariant = this$0.typeVariant;
      }

      if ((mask & 2) != 0) {
         contentList = this$0.contentList;
      }

      if ((mask & 4) != 0) {
         productName = this$0.productName;
      }

      if ((mask & 8) != 0) {
         runtimeStates = this$0.runtimeStates;
      }

      if ((mask & 16) != 0) {
         issues = this$0.issues;
      }

      if ((mask & 32) != 0) {
         updateAvailable = this$0.updateAvailable;
      }

      if ((mask & 64) != 0) {
         connected = this$0.connected;
      }

      return this$0.copy(typeVariant, contentList, productName, runtimeStates, issues, updateAvailable, connected);
   }

   @NotNull
   @Override
   public String toString() {
      return "ReportComponentData(typeVariant="
         + this.typeVariant
         + ", contentList="
         + this.contentList
         + ", productName="
         + this.productName
         + ", runtimeStates="
         + this.runtimeStates
         + ", issues="
         + this.issues
         + ", updateAvailable="
         + this.updateAvailable
         + ", connected="
         + this.connected
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.typeVariant.hashCode();
      result = result * 31 + this.contentList.hashCode();
      result = result * 31 + this.productName.hashCode();
      result = result * 31 + this.runtimeStates.hashCode();
      result = result * 31 + this.issues.hashCode();
      int resultTimes31 = result * 31;
      byte booleanFlag = (byte)(this.updateAvailable ? 1 : 0);

      result = resultTimes31 + booleanFlag;
      resultTimes31 = result * 31;
      booleanFlag = (byte)(this.connected ? 1 : 0);

      return resultTimes31 + booleanFlag;
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ReportComponentData otherReportComponentData)) {
         return false;
      } else if (this.typeVariant != otherReportComponentData.typeVariant) {
         return false;
      } else if (!Intrinsics.areEqual(this.contentList, otherReportComponentData.contentList)) {
         return false;
      } else if (!Intrinsics.areEqual(this.productName, otherReportComponentData.productName)) {
         return false;
      } else if (!Intrinsics.areEqual(this.runtimeStates, otherReportComponentData.runtimeStates)) {
         return false;
      } else if (!Intrinsics.areEqual(this.issues, otherReportComponentData.issues)) {
         return false;
      } else {
         return this.updateAvailable != otherReportComponentData.updateAvailable ? false : this.connected == otherReportComponentData.connected;
      }
   }
}
