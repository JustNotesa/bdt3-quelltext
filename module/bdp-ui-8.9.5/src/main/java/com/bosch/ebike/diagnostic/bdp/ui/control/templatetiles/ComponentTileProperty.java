package com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentRuntimeState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentStateWrapper;
import com.bosch.ebike.diagnostic.base.domain.framework.util.SpecialStateUtils;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.service.productname.DiagnosableProductNameProvider;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponent;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.ObjectBinding;
import javafx.beans.binding.StringBinding;
import javafx.scene.image.Image;
import javax.annotation.Nullable;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;

public class ComponentTileProperty extends TilePropertyBase<DiagnosticOverviewComponent> {
   private final SharedProperties sharedProperties;
   private final StringBinding titleBinding;
   private final ObjectBinding<Image> imageBinding;

   @Inject
   private ComponentTileProperty(
      @Assisted @Nullable DiagnosticOverviewComponent firstDiagnosableValue,
      @Assisted @Nullable Flow<DiagnosticOverviewComponent> diagnosableFlow,
      DiagnosableProductNameProvider componentProductNaming,
      LanguageWrapper language,
      SharedProperties sharedProperties
   ) {
      super(
         firstDiagnosableValue,
         componentProductNaming.get(diagnosableFlow),
         firstDiagnosableValue == null ? null : firstDiagnosableValue.getType(),
         firstDiagnosableValue == null ? null : firstDiagnosableValue.getIdStr()
      );
      this.sharedProperties = sharedProperties;
      this.titleBinding = Bindings.createStringBinding(this::titleBind, this.componentTypeVariantProperty(), language.selectedLanguageProperty());
      this.imageBinding = Bindings.createObjectBinding(this::imageBind, this.componentTypeVariantProperty());
   }

   @Override
   public StringBinding title() {
      return this.titleBinding;
   }

   @Override
   public ObjectBinding<Image> image() {
      return this.imageBinding;
   }

   private String titleBind() {
      return Optional.ofNullable(this.componentTypeVariantProperty().get()).map(this.sharedProperties::typeToProperty).map(StringBinding::get).orElse("");
   }

   private Image imageBind() {
      return Optional.ofNullable(this.componentTypeVariantProperty().get()).map(this.sharedProperties::typeVariantToIcon).orElse(null);
   }

   public void updateContent(@NotNull DiagnosticOverviewComponent diagnosable) {
      this.setDiagnosable(diagnosable);
      this.componentTypeVariantProperty.set(diagnosable.getType());
      List<ComponentRuntimeState> states = diagnosable.getRuntimeStates();
      List<ComponentStateWrapper> tileStates = states.stream()
         .sorted(ComponentRuntimeState.getPriorityComparator())
         .map(ComponentStateWrapper::new)
         .collect(Collectors.toList());
      ComponentStateWrapper mostImportantState = SpecialStateUtils.getWorstComponentState(states);
      this.tileStates().setAll(tileStates);
      this.tileState().setValue(mostImportantState);
   }

   public interface Provider {
      ComponentTileProperty get(@Nullable DiagnosticOverviewComponent firstDiagnosableValue, @Nullable Flow<DiagnosticOverviewComponent> diagnosableFlow);
   }
}
