package com.bosch.ebike.diagnostic.bdp.ui.data.details.provider;

import com.bosch.ebike.bes3.messagebus.ComponentLockConfiguration;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context;
import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId.ProductCode;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetail;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.BduComponentLockNonce;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.ConnectModuleReady;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.EbikeRecoveryIdentifier;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.HighPowerPortActive;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.HighPowerPortConfigurableByIbd;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.LowPowerPortActive;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.LowPowerPortConfigurableByIbd;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MultiPurposePortConfigurableByIbd;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.MultiPurposePowerPort;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.WalkAssistEnabledIbd;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.WalkAssistanceMaxSpeed;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId.WrappedHardwareDetailId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.Bes3MultiPurposePortConfiguration;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.Bes3OemPortConfiguration;
import java.util.Iterator;
import java.util.List;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \r2\u00020\u0001:\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016B7\b\u0004\u0012.\u0010\u0002\u001a*\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u0003\u00a2\u0006\u0002\u0010\tR9\u0010\u0002\u001a*\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u0082\u0001\n\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f \u00a8\u0006!",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailVisibilityDefinition;",
         "",
         "condition",
         "Lkotlin/Function4;",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;",
         "",
         "Lcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "(Lkotlin/jvm/functions/Function4;)V",
         "getCondition",
         "()Lkotlin/jvm/functions/Function4;",
         "AlwaysVisible",
         "Companion",
         "ComponentLockFeatureEnabledVisibility",
         "ConnectModuleReadyVisibility",
         "EBikeRecoveryIdentifierVisibility",
         "HighPowerPortFilterVisibility",
         "LowHighPowerPortVisibilityOld",
         "LowPowerPortFilterVisibility",
         "MultiPurposePortVisibility",
         "MultiPurposePortVisibilityOld",
         "WalkAssistanceMaxSpeedVisibility",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailVisibilityDefinition$AlwaysVisible;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailVisibilityDefinition$ComponentLockFeatureEnabledVisibility;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailVisibilityDefinition$ConnectModuleReadyVisibility;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailVisibilityDefinition$EBikeRecoveryIdentifierVisibility;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailVisibilityDefinition$HighPowerPortFilterVisibility;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailVisibilityDefinition$LowHighPowerPortVisibilityOld;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailVisibilityDefinition$LowPowerPortFilterVisibility;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailVisibilityDefinition$MultiPurposePortVisibility;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailVisibilityDefinition$MultiPurposePortVisibilityOld;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailVisibilityDefinition$WalkAssistanceMaxSpeedVisibility;",
         "bdp-ui"
   }
)
@ExperimentalUnsignedTypes
public abstract sealed class BdDetailVisibilityDefinition
   permits BdDetailVisibilityDefinition.AlwaysVisible,
   BdDetailVisibilityDefinition.ComponentLockFeatureEnabledVisibility,
   BdDetailVisibilityDefinition.ConnectModuleReadyVisibility,
   BdDetailVisibilityDefinition.EBikeRecoveryIdentifierVisibility,
   BdDetailVisibilityDefinition.HighPowerPortFilterVisibility,
   BdDetailVisibilityDefinition.LowHighPowerPortVisibilityOld,
   BdDetailVisibilityDefinition.LowPowerPortFilterVisibility,
   BdDetailVisibilityDefinition.MultiPurposePortVisibility,
   BdDetailVisibilityDefinition.MultiPurposePortVisibilityOld,
   BdDetailVisibilityDefinition.WalkAssistanceMaxSpeedVisibility {
   @NotNull
   public static final BdDetailVisibilityDefinition.Companion Companion = new BdDetailVisibilityDefinition.Companion(null);
   @NotNull
   private final Function4<List<? extends DiagnosticDetail<?>>, Boolean, Context, Settings, Boolean> condition;

   private BdDetailVisibilityDefinition(
      Function4<List<? extends DiagnosticDetail<?>>, Boolean, Context, Settings, Boolean> condition
   ) {
      this.condition = condition;
   }

   @NotNull
   public final Function4<List<? extends DiagnosticDetail<?>>, Boolean, Context, Settings, Boolean> getCondition() {
      return this.condition;
   }

   public BdDetailVisibilityDefinition(Function4 condition, DefaultConstructorMarker $constructor_marker) {
      this(condition);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailVisibilityDefinition$AlwaysVisible;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailVisibilityDefinition;",
            "()V",
            "bdp-ui"
      }
   )
   public static final class AlwaysVisible extends BdDetailVisibilityDefinition {
      @NotNull
      public static final BdDetailVisibilityDefinition.AlwaysVisible INSTANCE = new BdDetailVisibilityDefinition.AlwaysVisible();

      private AlwaysVisible() {
         super(BdDetailVisibilityDefinition.AlwaysVisible.$1.INSTANCE, null);
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\"\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\n\u00a2\u0006\u0004\b\n\u0010\u000b",
         d2 = {
               "<anonymous>",
               "",
               "<anonymous parameter 0>",
               "",
               "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;",
               "<anonymous parameter 1>",
               "<anonymous parameter 2>",
               "Lcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;",
               "<anonymous parameter 3>",
               "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
               "invoke",
               "(Ljava/util/List;ZLcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;)Ljava/lang/Boolean;"
         }
      )
      static final class $1 extends Lambda<Boolean> implements Function4<List<? extends DiagnosticDetail<?>>, Boolean, Context, Settings, Boolean> {
         public static final BdDetailVisibilityDefinition.AlwaysVisible.$1 INSTANCE = new BdDetailVisibilityDefinition.AlwaysVisible.$1();

         $1() {
            super(4);
         }

         @NotNull
         public final Boolean invoke(@NotNull List<? extends DiagnosticDetail<?>> diagnosticDetailList, @Nullable Boolean isCustomerReport, @NotNull Context context, @NotNull Settings settings) {
            Intrinsics.checkNotNullParameter(diagnosticDetailList, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(context, "<anonymous parameter 2>");
            Intrinsics.checkNotNullParameter(settings, "<anonymous parameter 3>");
            return true;
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u00020\u00042\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0002J<\u0010\u0007\u001a\u00020\b2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00062\u0010\u0010\t\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b0\n2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010\u00a8\u0006\u0011",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailVisibilityDefinition$Companion;",
            "",
            "()V",
            "getVisibilityDefinition",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailVisibilityDefinition;",
            "detailId",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
            "isDetailVisible",
            "",
            "diagnosticDetailList",
            "",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;",
            "isCustomerReport",
            "context",
            "Lcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;",
            "settings",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
            "bdp-ui"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public final boolean isDetailVisible(
         @NotNull DiagnosticDetailId<?> detailId,
         @NotNull List<? extends DiagnosticDetail<?>> diagnosticDetailList,
         boolean isCustomerReport,
         @NotNull Context context,
         @NotNull Settings settings
      ) {
         Intrinsics.checkNotNullParameter(detailId, "detailId");
         Intrinsics.checkNotNullParameter(diagnosticDetailList, "diagnosticDetailList");
         Intrinsics.checkNotNullParameter(context, "context");
         Intrinsics.checkNotNullParameter(settings, "settings");
         return this.getVisibilityDefinition(detailId).getCondition().invoke(diagnosticDetailList, isCustomerReport, context, settings);
      }

      private final BdDetailVisibilityDefinition getVisibilityDefinition(DiagnosticDetailId<?> detailId) {
         DiagnosticDetailId comparedDetailId = detailId;
         return Intrinsics.areEqual(comparedDetailId, HighPowerPortActive.INSTANCE)
            ? BdDetailVisibilityDefinition.LowHighPowerPortVisibilityOld.INSTANCE
            : (
               Intrinsics.areEqual(comparedDetailId, LowPowerPortActive.INSTANCE)
                  ? BdDetailVisibilityDefinition.LowHighPowerPortVisibilityOld.INSTANCE
                  : (
                     Intrinsics.areEqual(comparedDetailId, MultiPurposePowerPort.INSTANCE)
                        ? BdDetailVisibilityDefinition.MultiPurposePortVisibilityOld.INSTANCE
                        : (
                           Intrinsics.areEqual(comparedDetailId, MultiPurposePortConfigurableByIbd.INSTANCE)
                              ? BdDetailVisibilityDefinition.MultiPurposePortVisibility.INSTANCE
                              : (
                                 Intrinsics.areEqual(comparedDetailId, BduComponentLockNonce.INSTANCE)
                                    ? BdDetailVisibilityDefinition.ComponentLockFeatureEnabledVisibility.INSTANCE
                                    : (
                                       Intrinsics.areEqual(comparedDetailId, HighPowerPortConfigurableByIbd.INSTANCE)
                                          ? BdDetailVisibilityDefinition.HighPowerPortFilterVisibility.INSTANCE
                                          : (
                                             Intrinsics.areEqual(comparedDetailId, LowPowerPortConfigurableByIbd.INSTANCE)
                                                ? BdDetailVisibilityDefinition.LowPowerPortFilterVisibility.INSTANCE
                                                : (
                                                   Intrinsics.areEqual(comparedDetailId, ConnectModuleReady.INSTANCE)
                                                      ? BdDetailVisibilityDefinition.ConnectModuleReadyVisibility.INSTANCE
                                                      : (
                                                         Intrinsics.areEqual(comparedDetailId, EbikeRecoveryIdentifier.INSTANCE)
                                                            ? BdDetailVisibilityDefinition.EBikeRecoveryIdentifierVisibility.INSTANCE
                                                            : (
                                                               Intrinsics.areEqual(comparedDetailId, WalkAssistanceMaxSpeed.INSTANCE)
                                                                  ? BdDetailVisibilityDefinition.WalkAssistanceMaxSpeedVisibility.INSTANCE
                                                                  : BdDetailVisibilityDefinition.AlwaysVisible.INSTANCE
                                                            )
                                                      )
                                                )
                                          )
                                    )
                              )
                        )
                  )
            );
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailVisibilityDefinition$ComponentLockFeatureEnabledVisibility;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailVisibilityDefinition;",
            "()V",
            "bdp-ui"
      }
   )
   public static final class ComponentLockFeatureEnabledVisibility extends BdDetailVisibilityDefinition {
      @NotNull
      public static final BdDetailVisibilityDefinition.ComponentLockFeatureEnabledVisibility INSTANCE = new BdDetailVisibilityDefinition.ComponentLockFeatureEnabledVisibility();

      private ComponentLockFeatureEnabledVisibility() {
         super(BdDetailVisibilityDefinition.ComponentLockFeatureEnabledVisibility.$1.INSTANCE, null);
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\"\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\n\u00a2\u0006\u0004\b\n\u0010\u000b",
         d2 = {
               "<anonymous>",
               "",
               "diagnosticDetailList",
               "",
               "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;",
               "<anonymous parameter 1>",
               "<anonymous parameter 2>",
               "Lcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;",
               "<anonymous parameter 3>",
               "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
               "invoke",
               "(Ljava/util/List;ZLcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;)Ljava/lang/Boolean;"
         }
      )
      static final class $1 extends Lambda<Boolean> implements Function4<List<? extends DiagnosticDetail<?>>, Boolean, Context, Settings, Boolean> {
         public static final BdDetailVisibilityDefinition.ComponentLockFeatureEnabledVisibility.$1 INSTANCE = new BdDetailVisibilityDefinition.ComponentLockFeatureEnabledVisibility.$1();

         $1() {
            super(4);
         }

         @NotNull
         public final Boolean invoke(
            @NotNull List<? extends DiagnosticDetail<?>> diagnosticDetailList, @Nullable Boolean isCustomerReport, @NotNull Context context, @NotNull Settings settings
         ) {
            Intrinsics.checkNotNullParameter(diagnosticDetailList, "diagnosticDetailList");
            Intrinsics.checkNotNullParameter(context, "<anonymous parameter 2>");
            Intrinsics.checkNotNullParameter(settings, "<anonymous parameter 3>");
            Iterable detailList = diagnosticDetailList;
            Iterator detailIterator = detailList.iterator();

            Object matchedDetailRaw;
            while (true) {
               if (detailIterator.hasNext()) {
                  Object currentDetailRaw = detailIterator.next();
                  DiagnosticDetail it = (DiagnosticDetail)currentDetailRaw;
                  if (!Intrinsics.areEqual(it.getDetail(), BduComponentLockNonce.INSTANCE)) {
                     continue;
                  }

                  matchedDetailRaw = currentDetailRaw;
                  break;
               }

               matchedDetailRaw = null;
               break;
            }

            DiagnosticDetail matchedDetail = (DiagnosticDetail)matchedDetailRaw;
            Object matchedValue = matchedDetail != null ? matchedDetail.getValue() : null;
            ComponentLockConfiguration componentLockConfiguration = matchedValue instanceof ComponentLockConfiguration ? (ComponentLockConfiguration)matchedValue : null;
            return componentLockConfiguration != null ? componentLockConfiguration.getComponentLockFeatureEnabled() : false;
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailVisibilityDefinition$ConnectModuleReadyVisibility;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailVisibilityDefinition;",
            "()V",
            "bdp-ui"
      }
   )
   public static final class ConnectModuleReadyVisibility extends BdDetailVisibilityDefinition {
      @NotNull
      public static final BdDetailVisibilityDefinition.ConnectModuleReadyVisibility INSTANCE = new BdDetailVisibilityDefinition.ConnectModuleReadyVisibility();

      private ConnectModuleReadyVisibility() {
         super(BdDetailVisibilityDefinition.ConnectModuleReadyVisibility.$1.INSTANCE, null);
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\"\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\n\u00a2\u0006\u0004\b\n\u0010\u000b",
         d2 = {
               "<anonymous>",
               "",
               "diagnosticDetailList",
               "",
               "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;",
               "isCustomerReport",
               "context",
               "Lcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;",
               "<anonymous parameter 3>",
               "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
               "invoke",
               "(Ljava/util/List;ZLcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;)Ljava/lang/Boolean;"
         }
      )
      static final class $1 extends Lambda<Boolean> implements Function4<List<? extends DiagnosticDetail<?>>, Boolean, Context, Settings, Boolean> {
         public static final BdDetailVisibilityDefinition.ConnectModuleReadyVisibility.$1 INSTANCE = new BdDetailVisibilityDefinition.ConnectModuleReadyVisibility.$1();

         $1() {
            super(4);
         }

         @NotNull
         public final Boolean invoke(
            @NotNull List<? extends DiagnosticDetail<?>> diagnosticDetailList, @Nullable Boolean isCustomerReport, @NotNull Context context, @NotNull Settings settings
         ) {
            Intrinsics.checkNotNullParameter(diagnosticDetailList, "diagnosticDetailList");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(settings, "<anonymous parameter 3>");
            Iterable detailList = diagnosticDetailList;
            Iterator detailIterator = detailList.iterator();

            Object matchedDetailRaw;
            while (true) {
               if (detailIterator.hasNext()) {
                  Object currentDetailRaw = detailIterator.next();
                  DiagnosticDetail it = (DiagnosticDetail)currentDetailRaw;
                  if (!Intrinsics.areEqual(it.getDetail(), ConnectModuleReady.INSTANCE)) {
                     continue;
                  }

                  matchedDetailRaw = currentDetailRaw;
                  break;
               }

               matchedDetailRaw = null;
               break;
            }

            Object matchedValue = (DiagnosticDetail)matchedDetailRaw != null ? ((DiagnosticDetail)matchedDetailRaw).getValue() : null;
            boolean connectModuleReady = (matchedValue instanceof Boolean ? (Boolean)matchedValue : null) != null ? matchedValue instanceof Boolean ? (Boolean)matchedValue : null : false;
            return !isCustomerReport && context != Context.IBD || connectModuleReady;
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailVisibilityDefinition$EBikeRecoveryIdentifierVisibility;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailVisibilityDefinition;",
            "()V",
            "bdp-ui"
      }
   )
   public static final class EBikeRecoveryIdentifierVisibility extends BdDetailVisibilityDefinition {
      @NotNull
      public static final BdDetailVisibilityDefinition.EBikeRecoveryIdentifierVisibility INSTANCE = new BdDetailVisibilityDefinition.EBikeRecoveryIdentifierVisibility();

      private EBikeRecoveryIdentifierVisibility() {
         super(BdDetailVisibilityDefinition.EBikeRecoveryIdentifierVisibility.$1.INSTANCE, null);
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\"\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\n\u00a2\u0006\u0004\b\n\u0010\u000b",
         d2 = {
               "<anonymous>",
               "",
               "diagnosticDetailList",
               "",
               "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;",
               "<anonymous parameter 1>",
               "<anonymous parameter 2>",
               "Lcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;",
               "<anonymous parameter 3>",
               "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
               "invoke",
               "(Ljava/util/List;ZLcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;)Ljava/lang/Boolean;"
         }
      )
      static final class $1 extends Lambda<Boolean> implements Function4<List<? extends DiagnosticDetail<?>>, Boolean, Context, Settings, Boolean> {
         public static final BdDetailVisibilityDefinition.EBikeRecoveryIdentifierVisibility.$1 INSTANCE = new BdDetailVisibilityDefinition.EBikeRecoveryIdentifierVisibility.$1();

         $1() {
            super(4);
         }

         @NotNull
         public final Boolean invoke(
            @NotNull List<? extends DiagnosticDetail<?>> diagnosticDetailList, @Nullable Boolean isCustomerReport, @NotNull Context context, @NotNull Settings settings
         ) {
            Intrinsics.checkNotNullParameter(diagnosticDetailList, "diagnosticDetailList");
            Intrinsics.checkNotNullParameter(context, "<anonymous parameter 2>");
            Intrinsics.checkNotNullParameter(settings, "<anonymous parameter 3>");
            Iterable detailList = diagnosticDetailList;
            Iterator detailIterator = detailList.iterator();

            Object matchedDetailRaw;
            while (true) {
               if (detailIterator.hasNext()) {
                  Object currentDetailRaw = detailIterator.next();
                  DiagnosticDetail it = (DiagnosticDetail)currentDetailRaw;
                  if (!Intrinsics.areEqual(it.getDetail(), EbikeRecoveryIdentifier.INSTANCE)) {
                     continue;
                  }

                  matchedDetailRaw = currentDetailRaw;
                  break;
               }

               matchedDetailRaw = null;
               break;
            }

            Object matchedValue = (DiagnosticDetail)matchedDetailRaw != null ? ((DiagnosticDetail)matchedDetailRaw).getValue() : null;
            String recoveryIdentifier = matchedValue instanceof String ? (String)matchedValue : null;
            return recoveryIdentifier == null || recoveryIdentifier.length() > 0;
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailVisibilityDefinition$HighPowerPortFilterVisibility;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailVisibilityDefinition;",
            "()V",
            "bdp-ui"
      }
   )
   public static final class HighPowerPortFilterVisibility extends BdDetailVisibilityDefinition {
      @NotNull
      public static final BdDetailVisibilityDefinition.HighPowerPortFilterVisibility INSTANCE = new BdDetailVisibilityDefinition.HighPowerPortFilterVisibility();

      private HighPowerPortFilterVisibility() {
         super(BdDetailVisibilityDefinition.HighPowerPortFilterVisibility.$1.INSTANCE, null);
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\"\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\n\u00a2\u0006\u0004\b\n\u0010\u000b",
         d2 = {
               "<anonymous>",
               "",
               "diagnosticDetailList",
               "",
               "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;",
               "<anonymous parameter 1>",
               "<anonymous parameter 2>",
               "Lcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;",
               "<anonymous parameter 3>",
               "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
               "invoke",
               "(Ljava/util/List;ZLcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;)Ljava/lang/Boolean;"
         }
      )
      static final class $1 extends Lambda<Boolean> implements Function4<List<? extends DiagnosticDetail<?>>, Boolean, Context, Settings, Boolean> {
         public static final BdDetailVisibilityDefinition.HighPowerPortFilterVisibility.$1 INSTANCE = new BdDetailVisibilityDefinition.HighPowerPortFilterVisibility.$1();

         $1() {
            super(4);
         }

         @NotNull
         public final Boolean invoke(
            @NotNull List<? extends DiagnosticDetail<?>> diagnosticDetailList, @Nullable Boolean isCustomerReport, @NotNull Context context, @NotNull Settings settings
         ) {
            Intrinsics.checkNotNullParameter(diagnosticDetailList, "diagnosticDetailList");
            Intrinsics.checkNotNullParameter(context, "<anonymous parameter 2>");
            Intrinsics.checkNotNullParameter(settings, "<anonymous parameter 3>");
            Iterable detailList = diagnosticDetailList;
            Iterator detailIterator = detailList.iterator();

            Object matchedDetailRaw;
            while (true) {
               if (detailIterator.hasNext()) {
                  Object currentDetailRaw = detailIterator.next();
                  DiagnosticDetail it = (DiagnosticDetail)currentDetailRaw;
                  if (!Intrinsics.areEqual(it.getDetail(), HighPowerPortConfigurableByIbd.INSTANCE)) {
                     continue;
                  }

                  matchedDetailRaw = currentDetailRaw;
                  break;
               }

               matchedDetailRaw = null;
               break;
            }

            DiagnosticDetail matchedDetail = (DiagnosticDetail)matchedDetailRaw;
            Object matchedValue = matchedDetail != null ? matchedDetail.getValue() : null;
            Bes3OemPortConfiguration oemPortConfiguration = matchedValue instanceof Bes3OemPortConfiguration ? (Bes3OemPortConfiguration)matchedValue : null;
            return !Bike.hasMultiPurposePort(oemPortConfiguration != null ? oemPortConfiguration.getProductCode() : null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailVisibilityDefinition$LowHighPowerPortVisibilityOld;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailVisibilityDefinition;",
            "()V",
            "bdp-ui"
      }
   )
   public static final class LowHighPowerPortVisibilityOld extends BdDetailVisibilityDefinition {
      @NotNull
      public static final BdDetailVisibilityDefinition.LowHighPowerPortVisibilityOld INSTANCE = new BdDetailVisibilityDefinition.LowHighPowerPortVisibilityOld();

      private LowHighPowerPortVisibilityOld() {
         super(BdDetailVisibilityDefinition.LowHighPowerPortVisibilityOld.$1.INSTANCE, null);
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\"\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\n\u00a2\u0006\u0004\b\n\u0010\u000b",
         d2 = {
               "<anonymous>",
               "",
               "diagnosticDetailList",
               "",
               "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;",
               "<anonymous parameter 1>",
               "<anonymous parameter 2>",
               "Lcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;",
               "<anonymous parameter 3>",
               "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
               "invoke",
               "(Ljava/util/List;ZLcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;)Ljava/lang/Boolean;"
         }
      )
      static final class $1 extends Lambda<Boolean> implements Function4<List<? extends DiagnosticDetail<?>>, Boolean, Context, Settings, Boolean> {
         public static final BdDetailVisibilityDefinition.LowHighPowerPortVisibilityOld.$1 INSTANCE = new BdDetailVisibilityDefinition.LowHighPowerPortVisibilityOld.$1();

         $1() {
            super(4);
         }

         @NotNull
         public final Boolean invoke(
            @NotNull List<? extends DiagnosticDetail<?>> diagnosticDetailList, @Nullable Boolean isCustomerReport, @NotNull Context context, @NotNull Settings settings
         ) {
            Intrinsics.checkNotNullParameter(diagnosticDetailList, "diagnosticDetailList");
            Intrinsics.checkNotNullParameter(context, "<anonymous parameter 2>");
            Intrinsics.checkNotNullParameter(settings, "<anonymous parameter 3>");
            Iterable detailList = diagnosticDetailList;
            Iterator detailIterator = detailList.iterator();

            Object matchedDetailRaw;
            boolean isDriveUnitMatch;
            while (true) {
               if (!detailIterator.hasNext()) {
                  matchedDetailRaw = null;
                  break;
               }

               Object currentDetailRaw;
               label45: {
                  currentDetailRaw = detailIterator.next();
                  DiagnosticDetail it = (DiagnosticDetail)currentDetailRaw;
                  if (Intrinsics.areEqual(it.getDetail(), new WrappedHardwareDetailId<>(ProductCode.INSTANCE))) {
                     Object productCodeRaw = it.getValue();
                     String productCode = productCodeRaw instanceof String ? (String)productCodeRaw : null;
                     if ((productCodeRaw instanceof String ? (String)productCodeRaw : null) == null) {
                        productCode = "";
                     }

                     if (Intrinsics.areEqual(Bike.getComponent(productCode), DriveUnit.INSTANCE)) {
                        isDriveUnitMatch = true;
                        break label45;
                     }
                  }

                  isDriveUnitMatch = false;
               }

               if (isDriveUnitMatch) {
                  matchedDetailRaw = currentDetailRaw;
                  break;
               }
            }

            DiagnosticDetail matchedDetail = (DiagnosticDetail)matchedDetailRaw;
            Object matchedProductCode = matchedDetail != null ? matchedDetail.getValue() : null;
            return !Bike.hasMultiPurposePort(matchedProductCode instanceof String ? (String)matchedProductCode : null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailVisibilityDefinition$LowPowerPortFilterVisibility;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailVisibilityDefinition;",
            "()V",
            "bdp-ui"
      }
   )
   public static final class LowPowerPortFilterVisibility extends BdDetailVisibilityDefinition {
      @NotNull
      public static final BdDetailVisibilityDefinition.LowPowerPortFilterVisibility INSTANCE = new BdDetailVisibilityDefinition.LowPowerPortFilterVisibility();

      private LowPowerPortFilterVisibility() {
         super(BdDetailVisibilityDefinition.LowPowerPortFilterVisibility.$1.INSTANCE, null);
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\"\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\n\u00a2\u0006\u0004\b\n\u0010\u000b",
         d2 = {
               "<anonymous>",
               "",
               "diagnosticDetailList",
               "",
               "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;",
               "<anonymous parameter 1>",
               "<anonymous parameter 2>",
               "Lcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;",
               "<anonymous parameter 3>",
               "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
               "invoke",
               "(Ljava/util/List;ZLcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;)Ljava/lang/Boolean;"
         }
      )
      static final class $1 extends Lambda<Boolean> implements Function4<List<? extends DiagnosticDetail<?>>, Boolean, Context, Settings, Boolean> {
         public static final BdDetailVisibilityDefinition.LowPowerPortFilterVisibility.$1 INSTANCE = new BdDetailVisibilityDefinition.LowPowerPortFilterVisibility.$1();

         $1() {
            super(4);
         }

         @NotNull
         public final Boolean invoke(
            @NotNull List<? extends DiagnosticDetail<?>> diagnosticDetailList, @Nullable Boolean isCustomerReport, @NotNull Context context, @NotNull Settings settings
         ) {
            Intrinsics.checkNotNullParameter(diagnosticDetailList, "diagnosticDetailList");
            Intrinsics.checkNotNullParameter(context, "<anonymous parameter 2>");
            Intrinsics.checkNotNullParameter(settings, "<anonymous parameter 3>");
            Iterable detailList = diagnosticDetailList;
            Iterator detailIterator = detailList.iterator();

            Object matchedDetailRaw;
            while (true) {
               if (detailIterator.hasNext()) {
                  Object currentDetailRaw = detailIterator.next();
                  DiagnosticDetail it = (DiagnosticDetail)currentDetailRaw;
                  if (!Intrinsics.areEqual(it.getDetail(), LowPowerPortConfigurableByIbd.INSTANCE)) {
                     continue;
                  }

                  matchedDetailRaw = currentDetailRaw;
                  break;
               }

               matchedDetailRaw = null;
               break;
            }

            DiagnosticDetail matchedDetail = (DiagnosticDetail)matchedDetailRaw;
            Object matchedValue = matchedDetail != null ? matchedDetail.getValue() : null;
            Bes3OemPortConfiguration oemPortConfiguration = matchedValue instanceof Bes3OemPortConfiguration ? (Bes3OemPortConfiguration)matchedValue : null;
            return !Bike.hasMultiPurposePort(oemPortConfiguration != null ? oemPortConfiguration.getProductCode() : null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailVisibilityDefinition$MultiPurposePortVisibility;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailVisibilityDefinition;",
            "()V",
            "bdp-ui"
      }
   )
   public static final class MultiPurposePortVisibility extends BdDetailVisibilityDefinition {
      @NotNull
      public static final BdDetailVisibilityDefinition.MultiPurposePortVisibility INSTANCE = new BdDetailVisibilityDefinition.MultiPurposePortVisibility();

      private MultiPurposePortVisibility() {
         super(BdDetailVisibilityDefinition.MultiPurposePortVisibility.$1.INSTANCE, null);
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\"\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\n\u00a2\u0006\u0004\b\n\u0010\u000b",
         d2 = {
               "<anonymous>",
               "",
               "diagnosticDetailList",
               "",
               "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;",
               "<anonymous parameter 1>",
               "<anonymous parameter 2>",
               "Lcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;",
               "<anonymous parameter 3>",
               "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
               "invoke",
               "(Ljava/util/List;ZLcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;)Ljava/lang/Boolean;"
         }
      )
      static final class $1 extends Lambda<Boolean> implements Function4<List<? extends DiagnosticDetail<?>>, Boolean, Context, Settings, Boolean> {
         public static final BdDetailVisibilityDefinition.MultiPurposePortVisibility.$1 INSTANCE = new BdDetailVisibilityDefinition.MultiPurposePortVisibility.$1();

         $1() {
            super(4);
         }

         @NotNull
         public final Boolean invoke(
            @NotNull List<? extends DiagnosticDetail<?>> diagnosticDetailList, @Nullable Boolean isCustomerReport, @NotNull Context context, @NotNull Settings settings
         ) {
            Intrinsics.checkNotNullParameter(diagnosticDetailList, "diagnosticDetailList");
            Intrinsics.checkNotNullParameter(context, "<anonymous parameter 2>");
            Intrinsics.checkNotNullParameter(settings, "<anonymous parameter 3>");
            Iterable detailList = diagnosticDetailList;
            Iterator detailIterator = detailList.iterator();

            Object matchedDetailRaw;
            while (true) {
               if (detailIterator.hasNext()) {
                  Object currentDetailRaw = detailIterator.next();
                  DiagnosticDetail it = (DiagnosticDetail)currentDetailRaw;
                  if (!Intrinsics.areEqual(it.getDetail(), MultiPurposePortConfigurableByIbd.INSTANCE)) {
                     continue;
                  }

                  matchedDetailRaw = currentDetailRaw;
                  break;
               }

               matchedDetailRaw = null;
               break;
            }

            DiagnosticDetail matchedDetail = (DiagnosticDetail)matchedDetailRaw;
            Object matchedValue = matchedDetail != null ? matchedDetail.getValue() : null;
            Bes3MultiPurposePortConfiguration multiPurposePortConfiguration = matchedValue instanceof Bes3MultiPurposePortConfiguration ? (Bes3MultiPurposePortConfiguration)matchedValue : null;
            return Bike.hasMultiPurposePort(multiPurposePortConfiguration != null ? multiPurposePortConfiguration.getProductCode() : null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailVisibilityDefinition$MultiPurposePortVisibilityOld;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailVisibilityDefinition;",
            "()V",
            "bdp-ui"
      }
   )
   public static final class MultiPurposePortVisibilityOld extends BdDetailVisibilityDefinition {
      @NotNull
      public static final BdDetailVisibilityDefinition.MultiPurposePortVisibilityOld INSTANCE = new BdDetailVisibilityDefinition.MultiPurposePortVisibilityOld();

      private MultiPurposePortVisibilityOld() {
         super(BdDetailVisibilityDefinition.MultiPurposePortVisibilityOld.$1.INSTANCE, null);
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\"\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\n\u00a2\u0006\u0004\b\n\u0010\u000b",
         d2 = {
               "<anonymous>",
               "",
               "diagnosticDetailList",
               "",
               "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;",
               "<anonymous parameter 1>",
               "<anonymous parameter 2>",
               "Lcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;",
               "<anonymous parameter 3>",
               "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
               "invoke",
               "(Ljava/util/List;ZLcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;)Ljava/lang/Boolean;"
         }
      )
      static final class $1 extends Lambda<Boolean> implements Function4<List<? extends DiagnosticDetail<?>>, Boolean, Context, Settings, Boolean> {
         public static final BdDetailVisibilityDefinition.MultiPurposePortVisibilityOld.$1 INSTANCE = new BdDetailVisibilityDefinition.MultiPurposePortVisibilityOld.$1();

         $1() {
            super(4);
         }

         @NotNull
         public final Boolean invoke(
            @NotNull List<? extends DiagnosticDetail<?>> diagnosticDetailList, @Nullable Boolean isCustomerReport, @NotNull Context context, @NotNull Settings settings
         ) {
            Intrinsics.checkNotNullParameter(diagnosticDetailList, "diagnosticDetailList");
            Intrinsics.checkNotNullParameter(context, "<anonymous parameter 2>");
            Intrinsics.checkNotNullParameter(settings, "<anonymous parameter 3>");
            Iterable detailList = diagnosticDetailList;
            Iterator detailIterator = detailList.iterator();

            Object matchedDetailRaw;
            boolean isDriveUnitMatch;
            while (true) {
               if (!detailIterator.hasNext()) {
                  matchedDetailRaw = null;
                  break;
               }

               Object currentDetailRaw;
               label40: {
                  currentDetailRaw = detailIterator.next();
                  DiagnosticDetail it = (DiagnosticDetail)currentDetailRaw;
                  if (Intrinsics.areEqual(it.getDetail(), new WrappedHardwareDetailId<>(ProductCode.INSTANCE))) {
                     Object productCodeRaw = it.getValue();
                     String productCode = productCodeRaw instanceof String ? (String)productCodeRaw : null;
                     if ((productCodeRaw instanceof String ? (String)productCodeRaw : null) == null) {
                        productCode = "";
                     }

                     if (Intrinsics.areEqual(Bike.getComponent(productCode), DriveUnit.INSTANCE)) {
                        isDriveUnitMatch = true;
                        break label40;
                     }
                  }

                  isDriveUnitMatch = false;
               }

               if (isDriveUnitMatch) {
                  matchedDetailRaw = currentDetailRaw;
                  break;
               }
            }

            DiagnosticDetail matchedDetail = (DiagnosticDetail)matchedDetailRaw;
            Object matchedProductCode = matchedDetail != null ? matchedDetail.getValue() : null;
            return Bike.hasMultiPurposePort(matchedProductCode instanceof String ? (String)matchedProductCode : null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailVisibilityDefinition$WalkAssistanceMaxSpeedVisibility;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/details/provider/BdDetailVisibilityDefinition;",
            "()V",
            "bdp-ui"
      }
   )
   public static final class WalkAssistanceMaxSpeedVisibility extends BdDetailVisibilityDefinition {
      @NotNull
      public static final BdDetailVisibilityDefinition.WalkAssistanceMaxSpeedVisibility INSTANCE = new BdDetailVisibilityDefinition.WalkAssistanceMaxSpeedVisibility();

      private WalkAssistanceMaxSpeedVisibility() {
         super(BdDetailVisibilityDefinition.WalkAssistanceMaxSpeedVisibility.$1.INSTANCE, null);
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\"\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\n\u00a2\u0006\u0004\b\n\u0010\u000b",
         d2 = {
               "<anonymous>",
               "",
               "diagnosticDetailList",
               "",
               "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;",
               "isCustomerReport",
               "<anonymous parameter 2>",
               "Lcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;",
               "<anonymous parameter 3>",
               "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
               "invoke",
               "(Ljava/util/List;ZLcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;)Ljava/lang/Boolean;"
         }
      )
      static final class $1 extends Lambda<Boolean> implements Function4<List<? extends DiagnosticDetail<?>>, Boolean, Context, Settings, Boolean> {
         public static final BdDetailVisibilityDefinition.WalkAssistanceMaxSpeedVisibility.$1 INSTANCE = new BdDetailVisibilityDefinition.WalkAssistanceMaxSpeedVisibility.$1();

         $1() {
            super(4);
         }

         @NotNull
         public final Boolean invoke(
            @NotNull List<? extends DiagnosticDetail<?>> diagnosticDetailList, @Nullable Boolean isCustomerReport, @NotNull Context context, @NotNull Settings settings
         ) {
            Intrinsics.checkNotNullParameter(diagnosticDetailList, "diagnosticDetailList");
            Intrinsics.checkNotNullParameter(context, "<anonymous parameter 2>");
            Intrinsics.checkNotNullParameter(settings, "<anonymous parameter 3>");
            Iterable detailList = diagnosticDetailList;
            Iterator detailIterator = detailList.iterator();

            Object matchedDetailRaw;
            while (true) {
               if (detailIterator.hasNext()) {
                  Object currentDetailRaw = detailIterator.next();
                  DiagnosticDetail it = (DiagnosticDetail)currentDetailRaw;
                  if (!Intrinsics.areEqual(it.getDetail(), WalkAssistEnabledIbd.INSTANCE)) {
                     continue;
                  }

                  matchedDetailRaw = currentDetailRaw;
                  break;
               }

               matchedDetailRaw = null;
               break;
            }

            Object matchedValue = (DiagnosticDetail)matchedDetailRaw != null ? ((DiagnosticDetail)matchedDetailRaw).getValue() : null;
            boolean walkAssistEnabled = (matchedValue instanceof Boolean ? (Boolean)matchedValue : null) != null ? matchedValue instanceof Boolean ? (Boolean)matchedValue : null : false;
            return !isCustomerReport || walkAssistEnabled;
         }
      }
   }
}
