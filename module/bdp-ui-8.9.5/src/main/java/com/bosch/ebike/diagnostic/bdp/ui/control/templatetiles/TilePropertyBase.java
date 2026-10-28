package com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentStateWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.service.productname.ProductNameService;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.ObjectBinding;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.ReadOnlyStringProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.image.Image;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.Nullable;

public abstract class TilePropertyBase<T> {
   private final ObjectProperty<ComponentStateWrapper> tileStateProperty = new SimpleObjectProperty<>();
   private final ObservableList<ComponentStateWrapper> tileStatesProperty = FXCollections.observableArrayList();
   private final StringBinding subtitleBinding;
   private final StringProperty alternateSubtitleProperty = new SimpleStringProperty("");
   protected final ObjectProperty<TYPE_VARIANT> componentTypeVariantProperty = new SimpleObjectProperty<>();
   private final StringProperty idProperty = new SimpleStringProperty();
   private T diagnosable;
   private final ProductNameService componentProductNameService;

   public TilePropertyBase(T diagnosable, ProductNameService componentProductNaming, @Nullable TYPE_VARIANT typeVariant, @Nullable String id) {
      this.diagnosable = diagnosable;
      this.componentProductNameService = componentProductNaming;
      this.subtitleBinding = Bindings.createStringBinding(this::subtitleBind, this.componentProductNameService.productName(), this.alternateSubtitleProperty);
      if (typeVariant != null) {
         this.componentTypeVariantProperty.set(typeVariant);
      }

      if (id != null) {
         this.idProperty.set(id);
      }
   }

   public void startSubscriptions() {
      this.componentProductNameService.startSubscriptions();
   }

   public void stopSubscriptions() {
      this.componentProductNameService.stopSubscriptions();
   }

   public final ObjectProperty<ComponentStateWrapper> tileState() {
      return this.tileStateProperty;
   }

   public ObservableList<ComponentStateWrapper> tileStates() {
      return this.tileStatesProperty;
   }

   public abstract StringBinding title();

   public StringBinding subtitle() {
      return this.subtitleBinding;
   }

   public abstract ObjectBinding<Image> image();

   public final ReadOnlyObjectProperty<TYPE_VARIANT> componentTypeVariantProperty() {
      return this.componentTypeVariantProperty;
   }

   public final ReadOnlyStringProperty componentIdProperty() {
      return this.idProperty;
   }

   public StringProperty alternateSubtitleProperty() {
      return this.alternateSubtitleProperty;
   }

   protected void setDiagnosable(T newValue) {
      this.diagnosable = newValue;
   }

   @Nullable
   public T getDiagnosable() {
      return this.diagnosable;
   }

   private synchronized String subtitleBind() {
      return StringUtils.getIfEmpty(this.alternateSubtitleProperty.get(), () -> this.componentProductNameService.productName().get());
   }
}
