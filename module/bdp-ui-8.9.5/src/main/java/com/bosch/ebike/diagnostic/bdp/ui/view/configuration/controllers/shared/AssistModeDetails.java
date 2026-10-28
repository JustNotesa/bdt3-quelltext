package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.shared;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.AssistModeData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.AssistMode;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details.AssistModeDetailsI18n;
import com.bosch.ebike.diagnostic.common.common.language.BdLanguage;
import java.util.Comparator;
import javafx.beans.binding.ObjectExpression;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.value.ChangeListener;
import kotlin.Pair;

public class AssistModeDetails extends AssistModeData {
   private final ObjectProperty<String> nameProperty = new SimpleObjectProperty<>();
   private final ObjectProperty<Boolean> availableOnBikeProperty = new SimpleObjectProperty<>(false);
   private final ObjectProperty<Boolean> availableOnBrcProperty = new SimpleObjectProperty<>(false);
   private final ObjectProperty<Integer> modeStrength = new SimpleObjectProperty<>(0);
   private final ObjectProperty<String> shortNameProperty = new SimpleObjectProperty<>();
   private ChangeListener<Boolean> availableOnBikeListenerGcRef;

   public AssistModeDetails() {
   }

   public AssistModeDetails(AssistModeData assistModeData) {
      this.copyFromOther(assistModeData);
   }

   public AssistModeDetails(ObjectExpression<BdLanguage> selectedLanguageProperty, AssistMode containerAssistMode) {
      StringBinding translation = AssistModeDetailsI18n.getTranslation(selectedLanguageProperty, containerAssistMode);
      this.nameProperty().bind(translation);
      this.setIdInProductionContainer(containerAssistMode.getId());
      this.setStrength((int)containerAssistMode.getModeStrength());
      this.setVersion((int)containerAssistMode.getVersion());
      this.setShortName(containerAssistMode.getShortName());
   }

   @Override
   public Boolean isAvailableOnBike() {
      return this.availableOnBikeProperty().get();
   }

   public ObjectProperty<Boolean> availableOnBikeProperty() {
      return this.availableOnBikeProperty;
   }

   @Override
   public void setAvailableOnBike(Boolean value) {
      super.setAvailableOnBike(value);
      this.availableOnBikeProperty().set(value);
   }

   @Override
   public Boolean isAvailableOnBrc() {
      return this.availableOnBrcProperty().get();
   }

   public ObjectProperty<Boolean> availableOnBrcProperty() {
      return this.availableOnBrcProperty;
   }

   @Override
   public void setAvailableOnBrc(Boolean value) {
      super.setAvailableOnBrc(value);
      this.availableOnBrcProperty().set(value);
   }

   @Override
   public String getName() {
      return this.nameProperty().get();
   }

   public ObjectProperty<String> nameProperty() {
      return this.nameProperty;
   }

   @Override
   public void setName(String name) {
      super.setName(name);
      this.nameProperty().set(name);
   }

   @Override
   public Integer getStrength() {
      return this.modeStrengthProperty().get();
   }

   public ObjectProperty<Integer> modeStrengthProperty() {
      return this.modeStrength;
   }

   @Override
   public void setStrength(Integer strength) {
      this.modeStrengthProperty().set(strength);
   }

   @Override
   public String getShortName() {
      return this.shortNameProperty().get();
   }

   public ObjectProperty<String> shortNameProperty() {
      return this.shortNameProperty;
   }

   @Override
   public void setShortName(String shortName) {
      this.shortNameProperty().set(shortName);
   }

   public static Comparator<? super Pair<AssistModeDetails, Boolean>> getPairComparator() {
      return (o1, o2) -> {
         Integer o1Strength = o1.getFirst().getStrength();
         Integer o2Strength = o2.getFirst().getStrength();
         if (o1Strength.equals(o2Strength)) {
            String o1Name = o1.getFirst().getName();
            String o2Name = o2.getFirst().getName();
            return o1Name.compareTo(o2Name);
         } else {
            return o2Strength - o1Strength;
         }
      };
   }

   public ChangeListener<Boolean> getAvailableOnBikeListenerGcRef() {
      return this.availableOnBikeListenerGcRef;
   }

   public void setAvailableOnBikeListenerGcRef(ChangeListener<Boolean> availableOnBikeListenerGcRef) {
      this.availableOnBikeListenerGcRef = availableOnBikeListenerGcRef;
   }
}
