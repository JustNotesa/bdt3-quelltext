package com.bosch.ebike.diagnostic.bdp.ui.bct.view.componentpanel;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.base.ui.util.BindingUtils;
import com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctMeasurementModel;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.BctOverviewTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.UnitHint;
import com.bosch.ebike.diagnostic.common.common.util.MathUtilsKt;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails;
import com.google.inject.Inject;
import java.math.RoundingMode;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.value.ObservableValue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0014H\u0016J\b\u0010\u0016\u001a\u00020\u0014H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00020\b8\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u000f\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/componentpanel/BctCapacityTestOutcomeSuccessfulViewModel;",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/bdview/BdViewModel;",
         "bctMeasurementModel",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/common/bct/BctMeasurementModel;",
         "languageWrapper",
         "Lcom/bosch/ebike/diagnostic/base/ui/style/LanguageWrapper;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/bct/common/bct/BctMeasurementModel;Lcom/bosch/ebike/diagnostic/base/ui/style/LanguageWrapper;)V",
         "bctOverviewTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/BctOverviewTexts;",
         "measuredCapacityProperty",
         "Ljavafx/beans/property/SimpleIntegerProperty;",
         "getMeasuredCapacityProperty",
         "()Ljavafx/beans/property/SimpleIntegerProperty;",
         "nominalCapacityProperty",
         "getNominalCapacityProperty",
         "percentProperty",
         "getPercentProperty",
         "getFormattedBctCapacityTestFinishedValue",
         "Ljavafx/beans/binding/StringExpression;",
         "init",
         "",
         "load",
         "unload",
         "eds-bdp-ui-bct"
   }
)
public final class BctCapacityTestOutcomeSuccessfulViewModel implements BdViewModel {
   @NotNull
   private final BctMeasurementModel bctMeasurementModel;
   @NotNull
   private final LanguageWrapper languageWrapper;
   @InjectTexts
   private BctOverviewTexts bctOverviewTexts;
   @NotNull
   private final SimpleIntegerProperty nominalCapacityProperty;
   @NotNull
   private final SimpleIntegerProperty measuredCapacityProperty;
   @NotNull
   private final SimpleIntegerProperty percentProperty;

   @Inject
   public BctCapacityTestOutcomeSuccessfulViewModel(@NotNull BctMeasurementModel bctMeasurementModel, @NotNull LanguageWrapper languageWrapper) {
      super();
      Intrinsics.checkNotNullParameter(bctMeasurementModel, "bctMeasurementModel");
      Intrinsics.checkNotNullParameter(languageWrapper, "languageWrapper");
      this.bctMeasurementModel = bctMeasurementModel;
      this.languageWrapper = languageWrapper;
      this.nominalCapacityProperty = new SimpleIntegerProperty();
      this.measuredCapacityProperty = new SimpleIntegerProperty();
      this.percentProperty = new SimpleIntegerProperty();
   }

   @NotNull
   public final SimpleIntegerProperty getNominalCapacityProperty() {
      return this.nominalCapacityProperty;
   }

   @NotNull
   public final SimpleIntegerProperty getMeasuredCapacityProperty() {
      return this.measuredCapacityProperty;
   }

   @NotNull
   public final SimpleIntegerProperty getPercentProperty() {
      return this.percentProperty;
   }

   @Override
   public void init() {
      this.measuredCapacityProperty.bind(this.bctMeasurementModel.getMeasuredCapacity());
      ListenerHandle.createReadableFor(this.bctMeasurementModel.getCalculatedPercentage(), newPercentage -> BctCapacityTestOutcomeSuccessfulViewModel.init$lambda$0(this, newPercentage))
         .readAndSubscribe();
      ListenerHandle.createReadableFor(this.bctMeasurementModel.getBbpDetails(), bbpDetails -> BctCapacityTestOutcomeSuccessfulViewModel.init$lambda$1(this, bbpDetails)).readAndSubscribe();
   }

   @Override
   public void load() {
      this.bctMeasurementModel.startSubscriptions();
   }

   @Override
   public void unload() {
      this.bctMeasurementModel.stopSubscriptions();
   }

   @Nullable
   public final StringExpression getFormattedBctCapacityTestFinishedValue() {
      BctOverviewTexts bctOverviewTextsValue = this.bctOverviewTexts;
      if (this.bctOverviewTexts == null) {
         Intrinsics.throwUninitializedPropertyAccessException("bctOverviewTexts");
         bctOverviewTextsValue = null;
      }

      ObservableValue formatProperty = bctOverviewTextsValue.bctCapacityTestFinishedValue();
      ObjectProperty languageProperty = this.languageWrapper.selectedLanguageProperty();
      Object[] args = new Object[4];
      args[0] = BindingUtils.createMappedBinding(
         this.bctMeasurementModel.getCalculatedPercentage(), BctCapacityTestOutcomeSuccessfulViewModel::getFormattedBctCapacityTestFinishedValue$lambda$2
      );
      Object[] concatArgs = new Object[]{this.measuredCapacityProperty, UnitHint.WATT_HOURS.getUnitString()};
      args[1] = Bindings.concat(concatArgs);
      args[2] = 1.0;
      concatArgs = new Object[]{this.nominalCapacityProperty, UnitHint.WATT_HOURS.getUnitString()};
      args[3] = Bindings.concat(concatArgs);
      return BindingUtils.messageFormat(formatProperty, languageProperty, args);
   }

   private static final void init$lambda$0(BctCapacityTestOutcomeSuccessfulViewModel this$0, Number newPercentage) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.percentProperty.set((int)(MathUtilsKt.decimalRound$default(newPercentage.doubleValue(), RoundingMode.HALF_DOWN, 0, 4, null) * 100));
   }

   private static final void init$lambda$1(BctCapacityTestOutcomeSuccessfulViewModel this$0, BbpDetails bbpDetails) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      SimpleIntegerProperty nominalCapacityProperty = this$0.nominalCapacityProperty;
      Integer nominalCapacity = bbpDetails.getNominalCapacity();
      nominalCapacityProperty.set(nominalCapacity != null ? nominalCapacity : 0);
   }

   private static final Double getFormattedBctCapacityTestFinishedValue$lambda$2(Number it) {
      return MathUtilsKt.decimalRound$default(it.doubleValue(), RoundingMode.HALF_DOWN, 0, 4, null);
   }
}
