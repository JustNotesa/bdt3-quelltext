package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.base;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.HasDirty;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlValidation;
import com.bosch.ebike.diagnostic.base.ui.control.dropdown.BdDropDownProperty;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.property.BdSwitchProperty;
import com.bosch.ebike.diagnostic.base.ui.util.BindingUtils;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javafx.beans.InvalidationListener;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.BooleanExpression;
import javafx.beans.binding.StringBinding;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ChangeListener;
import javafx.collections.ObservableList;
import org.jetbrains.annotations.NotNull;

public abstract class BaseController<M extends HasDirty, W extends Wrapper<M>> {
   private W wrapper;
   protected final ObjectProperty<ProductionContainerData> productionContainer = new SimpleObjectProperty<>();
   protected final BooleanProperty selfIsValid = new SimpleBooleanProperty(true);
   protected final BooleanProperty spRole = new SimpleBooleanProperty(false);
   protected final BooleanProperty spApplicationRenderWithId = new SimpleBooleanProperty(false);
   protected final BooleanProperty limitedViewActive = new SimpleBooleanProperty(false);
   private final StringProperty containerProductCode = new SimpleStringProperty(null);
   private final StringProperty liveProductCode = new SimpleStringProperty(null);
   private final StringBinding productCode = Bindings.when(this.liveProductCode.isNotEmpty()).then(this.liveProductCode).otherwise(this.containerProductCode);
   private final BooleanProperty hasMultiPurposePort = new SimpleBooleanProperty(false);
   private ListenerTrampoline trampoline = new ListenerTrampoline();

   protected static <T> void synchronizeListContent(ObservableList<T> oldItems, List<T> newItems) {
      int oldIdx = 0;

      for (T newItem : newItems) {
         boolean oldIdxInListRange = oldIdx < oldItems.size();
         if (oldIdxInListRange && Objects.equals(newItem, oldItems.get(oldIdx))) {
            oldIdx++;
         } else {
            int foundIdx = oldItems.indexOf(newItem);
            if (foundIdx >= oldIdx) {
               oldItems.remove(oldIdx, foundIdx);
            } else if (oldIdxInListRange) {
               oldItems.remove(oldIdx);
               oldItems.add(oldIdx, newItem);
            } else {
               oldItems.add(newItem);
            }

            oldIdx++;
         }
      }

      oldItems.remove(oldIdx, oldItems.size());
   }

   protected abstract List<? extends BaseController<M, W>> getChildren();

   protected void initBindings() {
      ListenerHandle.<String>createReadableFor(this.productCodeProperty(), p -> this.hasMultiPurposePort.set(this.productHasMultiPurposePort(p)))
         .readAndSubscribe();
      this.getChildren().forEach(it -> {
         it.setWrapper(this.getWrapper());
         it.productionContainerProperty().bindBidirectional(this.productionContainerProperty());
         it.spRoleProperty().bind(this.spRoleProperty());
         it.spApplicationRenderWithIdProperty().bindBidirectional(this.spApplicationRenderWithIdProperty());
         it.limitedViewActiveProperty().bind(this.limitedViewActiveProperty());
         it.containerProductCodeProperty().bindBidirectional(this.containerProductCodeProperty());
         it.liveProductCodeProperty().bind(this.liveProductCodeProperty());
         it.setTrampoline(this.getTrampoline());
         it.initBindings();
      });
   }

   protected void save() {
      this.getWrapper().getModelWrapper().commit();
      this.getChildren().forEach(BaseController::save);
   }

   protected void setWrapper(W wrapper) {
      this.wrapper = wrapper;
   }

   protected W getWrapper() {
      return this.wrapper;
   }

   private ListenerTrampoline getTrampoline() {
      return this.trampoline;
   }

   void setTrampoline(ListenerTrampoline trampoline) {
      this.trampoline = trampoline;
   }

   protected ProductionContainerData getProductionContainer() {
      return this.productionContainerProperty().get();
   }

   protected ObjectProperty<ProductionContainerData> productionContainerProperty() {
      return this.productionContainer;
   }

   protected void setProductionContainer(ProductionContainerData productionContainer) {
      this.productionContainerProperty().set(productionContainer);
   }

   protected <T> void createBooleanToObjectBinding(BdSwitchProperty switchProperty, ObjectProperty<T> valueProperty, T ifTrue, T ifFalseOrNull) {
      ListenerHandle.<Boolean>createReadableFor(switchProperty.selectedProperty(), newValue -> {
         if (Boolean.TRUE.equals(newValue)) {
            valueProperty.setValue(ifTrue);
         } else {
            valueProperty.setValue(ifFalseOrNull);
         }
      }).subscribe();
      ListenerHandle.<T>createReadableFor(valueProperty, newValue -> {
         if (ifTrue.equals(newValue)) {
            switchProperty.selectedProperty().set(true);
         } else if (newValue == null || ifFalseOrNull.equals(newValue)) {
            switchProperty.selectedProperty().set(false);
         }
      }).readAndSubscribe();
   }

   protected <S, T> void addListenerForFilteredItems(ObservableList<T> itemDependency, BdDropDownProperty<S> dropDownProperty, Function<T, S> extractor) {
      this.addListenerForFilteredItems(itemDependency, dropDownProperty, extractor, false);
   }

   protected InvalidationListener createNonBlockingListener(Runnable action) {
      return this.trampoline.createInvalidationListener(action);
   }

   protected <T> ChangeListener<T> createNonBlockingListener(BiConsumer<T, T> action) {
      return this.trampoline.createChangeListener(action);
   }

   protected <S, T> void addListenerForFilteredItems(
      ObservableList<T> itemDependency, BdDropDownProperty<S> dropDownProperty, Function<T, S> extractor, boolean keepOldValue
   ) {
      InvalidationListener invalidationListener = this.createNonBlockingListener(() -> {
         S oldValue = dropDownProperty.valueProperty().get();
         ObservableList<S> dropDownItems = dropDownProperty.itemsProperty().get();
         HashSet<S> oldItems = new HashSet<>(dropDownItems);
         HashSet<S> newItems = itemDependency.stream().map(extractor).collect(Collectors.toCollection(HashSet::new));
         HashSet<S> itemsToRemove = new HashSet<>(oldItems);
         itemsToRemove.removeAll(newItems);
         HashSet<S> itemsToAdd = new HashSet<>(newItems);
         itemsToAdd.removeAll(oldItems);
         if (keepOldValue && oldValue != null) {
            itemsToRemove.remove(oldValue);
         }

         dropDownItems.addAll(itemsToAdd);
         itemsToRemove.forEach(dropDownItems::remove);
         if (!keepOldValue && !dropDownItems.contains(dropDownProperty.valueProperty().get())) {
            dropDownProperty.valueProperty().set(null);
         }

         this.sortItemsByShownText(dropDownProperty);
      });
      itemDependency.addListener(invalidationListener);
      InvalidationListener sortAgainListener = this.createNonBlockingListener(() -> this.sortItemsByShownText(dropDownProperty));
      this.spApplicationRenderWithIdProperty().addListener(sortAgainListener);
      this.spRoleProperty().addListener(sortAgainListener);
      if (keepOldValue) {
         dropDownProperty.valueProperty().addListener(this.createNonBlockingListener((oldValue, newValue) -> {
            if (newValue != null && oldValue != newValue && itemDependency.stream().noneMatch(it -> Objects.equals(extractor.apply((T)it), oldValue))) {
               dropDownProperty.itemsProperty().get().remove(oldValue);
            }
         }));
      }
   }

   private <S> void sortItemsByShownText(BdDropDownProperty<S> dropDownProperty) {
      ObservableList<S> items = dropDownProperty.itemsProperty().get();
      if (items != null) {
         items.sort(Comparator.comparing(dropDownProperty.getItemTranslator().andThen(StringBinding::get), String.CASE_INSENSITIVE_ORDER));
      }
   }

   public BooleanBinding isValidBinding() {
      ArrayList<BooleanExpression> dependencies = Stream.concat(Stream.of(this.selfIsValid), this.getChildren().stream().map(BaseController::isValidBinding))
         .collect(Collectors.toCollection(ArrayList::new));
      return BindingUtils.createAndBinding(dependencies);
   }

   protected BooleanExpression addInvalidInputListener(ControlValidation controlValidation, BooleanExpression isValid, @NotNull StringExpression binding) {
      return this.addInvalidInputListener(controlValidation, Map.of(isValid, binding));
   }

   protected BooleanExpression addInputWarningListener(ControlValidation controlValidation, BooleanExpression isValid, @NotNull StringExpression binding) {
      return this.setupAndReturnListener(controlValidation, Map.of(isValid, binding), BaseController.VALIDATION_TYPE.WARNING);
   }

   protected BooleanExpression addInvalidInputListener(ControlValidation controlToValidate, Map<BooleanExpression, StringExpression> checksAndMessages) {
      return this.setupAndReturnListener(controlToValidate, checksAndMessages, BaseController.VALIDATION_TYPE.ERROR);
   }

   protected BooleanBinding setupAndReturnListener(
      ControlValidation controlToValidate, Map<BooleanExpression, StringExpression> checksAndMessages, BaseController.VALIDATION_TYPE validationType
   ) {
      BooleanBinding booleanBinding = BindingUtils.createAndBinding(checksAndMessages.keySet());
      Consumer<Boolean> consumer = isValid -> {
         if (!Boolean.TRUE.equals(isValid)) {
            StringExpression binding = checksAndMessages.entrySet()
               .stream()
               .filter(it -> !it.getKey().getValue())
               .findAny()
               .map(Entry::getValue)
               .orElseGet(() -> Bindings.createStringBinding(() -> ""));
            if (validationType == BaseController.VALIDATION_TYPE.WARNING) {
               controlToValidate.warningTextProperty().unbind();
               controlToValidate.warningTextProperty().bind(binding);
            } else {
               controlToValidate.errorTextProperty().unbind();
               controlToValidate.errorTextProperty().bind(binding);
            }
         } else {
            controlToValidate.errorTextProperty().unbind();
            controlToValidate.errorTextProperty().set(null);
            controlToValidate.warningTextProperty().unbind();
            controlToValidate.warningTextProperty().set(null);
         }
      };
      checksAndMessages.keySet()
         .forEach(
            booleanExpression -> ListenerHandle.<Boolean>createReadableFor(booleanExpression, () -> consumer.accept(booleanBinding.getValue()))
               .readAndSubscribe()
         );
      return booleanBinding;
   }

   private boolean productHasMultiPurposePort(String productCode) {
      return Bike.hasMultiPurposePort(productCode);
   }

   public boolean isLimitedViewActive() {
      return this.limitedViewActive.get();
   }

   public BooleanProperty limitedViewActiveProperty() {
      return this.limitedViewActive;
   }

   public void setLimitedViewActive(boolean limitedViewActive) {
      this.limitedViewActive.set(limitedViewActive);
   }

   public boolean getSpRole() {
      return this.spRole.get();
   }

   public BooleanProperty spRoleProperty() {
      return this.spRole;
   }

   public void setSpRole(boolean spRole) {
      this.spRole.set(spRole);
   }

   public boolean getSpApplicationRenderWithId() {
      return this.spApplicationRenderWithId.get();
   }

   public BooleanProperty spApplicationRenderWithIdProperty() {
      return this.spApplicationRenderWithId;
   }

   public void setSpApplicationRenderWithId(boolean spApplicationRenderWithId) {
      this.spApplicationRenderWithId.set(spApplicationRenderWithId);
   }

   public String getContainerProductCode() {
      return this.containerProductCode.get();
   }

   public StringProperty containerProductCodeProperty() {
      return this.containerProductCode;
   }

   public void setContainerProductCode(String containerProductCode) {
      this.containerProductCode.set(containerProductCode);
   }

   public String getLiveProductCode() {
      return this.liveProductCode.get();
   }

   public StringProperty liveProductCodeProperty() {
      return this.liveProductCode;
   }

   public void setLiveProductCode(String liveProductCode) {
      this.liveProductCode.set(liveProductCode);
   }

   public String getProductCode() {
      return this.productCode.get();
   }

   public StringBinding productCodeProperty() {
      return this.productCode;
   }

   public boolean hasMultiPurposePort() {
      return this.hasMultiPurposePort.get();
   }

   public ReadOnlyBooleanProperty hasMultiPurposePortProperty() {
      return this.hasMultiPurposePort;
   }

   protected enum VALIDATION_TYPE {
      ERROR,
      WARNING;
   }
}
