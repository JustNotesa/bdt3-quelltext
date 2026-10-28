package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Configuration;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationKt;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.ChildObject;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Field;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.AssistMode;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.Basic;
import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Transient;
import java.util.Comparator;
import java.util.Objects;
import java.util.Optional;
import org.hibernate.annotations.Proxy;

@Entity
@Proxy(lazy = false)
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class AssistModeData extends ChildObject {
   public static final Field<AssistModeData, Boolean> _availableOnBike = new Field<>("availableOnBike");
   public static final Field<AssistModeData, Boolean> _availableOnBrc = new Field<>("availableOnBrc");
   public static final Field<AssistModeData, String> _name = new Field<>("name");
   static final ObjectMapper checksumCalculator = mkChecksumCalculator();
   @Basic
   protected Boolean availableOnBike;
   @Basic
   protected Boolean availableOnBrc;
   @Basic
   protected String name;
   @Basic
   protected String idInProductionContainer;
   protected String shortName;
   protected Integer strength;
   protected Integer version;

   @JsonIgnore
   @Transient
   @Override
   public ObjectMapper getChecksumCalculator() {
      return checksumCalculator;
   }

   public static Comparator<AssistModeData> getComparer() {
      return Comparator.comparing(AssistModeData::getStrength, Comparator.nullsFirst(Comparator.naturalOrder()))
         .reversed()
         .thenComparing(AssistModeData::getName);
   }

   @Transient
   @JsonIgnore
   public Configuration getParent() {
      return ConfigurationKt.GetConfiguration(this.getParentId());
   }

   public AssistModeData() {
   }

   public AssistModeData(AssistModeData assistModeData) {
      this.copyFromOther(assistModeData);
   }

   protected void copyFromOther(AssistModeData assistModeData) {
      this.setName(assistModeData.getName());
      this.setAvailableOnBike(assistModeData.isAvailableOnBike());
      this.setAvailableOnBrc(assistModeData.isAvailableOnBrc());
      this.setIdInProductionContainer(assistModeData.getIdInProductionContainer());
      this.setShortName(assistModeData.getShortName());
      this.setStrength(assistModeData.getStrength());
      this.setVersion(assistModeData.getVersion());
   }

   public AssistModeData(String name, String idInProductionContainer) {
      this.name = name;
      this.idInProductionContainer = idInProductionContainer;
   }

   public Boolean isAvailableOnBike() {
      return this.availableOnBike;
   }

   public void setAvailableOnBike(Boolean availableOnBike) {
      this.availableOnBike = availableOnBike;
   }

   public Boolean isAvailableOnBrc() {
      return this.availableOnBrc;
   }

   public void setAvailableOnBrc(Boolean availableOnBrc) {
      this.availableOnBrc = availableOnBrc;
   }

   @Transient
   @JsonIgnore
   public Optional<AssistMode> getAssistMode(ProductionContainerData productionContainer) {
      return getAssistMode(productionContainer, this.getIdInProductionContainer());
   }

   public static Optional<AssistMode> getAssistMode(ProductionContainerData productionContainer, String assistModeId) {
      return productionContainer != null && assistModeId != null
         ? productionContainer.getApplications().getAssistModes().stream().filter(it -> assistModeId.equals(it.getId())).findAny()
         : Optional.empty();
   }

   public String getName() {
      return this.name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public String getIdInProductionContainer() {
      return this.idInProductionContainer;
   }

   public void setIdInProductionContainer(String idInProductionContainer) {
      this.idInProductionContainer = idInProductionContainer;
   }

   @Transient
   @JsonIgnore
   public String getShortName() {
      return this.shortName;
   }

   public void setShortName(String shortName) {
      this.shortName = shortName;
   }

   @Transient
   @JsonIgnore
   public Integer getStrength() {
      return this.strength;
   }

   public void setStrength(Integer strength) {
      this.strength = strength;
   }

   @Transient
   @JsonIgnore
   public Integer getVersion() {
      return this.version;
   }

   public void setVersion(Integer version) {
      this.version = version;
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else {
         return !(o instanceof AssistModeData that)
            ? false
            : Objects.equals(this.availableOnBike, that.availableOnBike)
               && Objects.equals(this.availableOnBrc, that.availableOnBrc)
               && Objects.equals(this.getName(), that.getName())
               && Objects.equals(this.getIdInProductionContainer(), that.getIdInProductionContainer());
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.availableOnBike, this.availableOnBrc, this.getName(), this.getIdInProductionContainer());
   }

   @Override
   public String toString() {
      return "AssistModeData{availableOnBike="
         + this.availableOnBike
         + ", availableOnBrc="
         + this.availableOnBrc
         + ", name='"
         + this.name
         + "', idInProductionContainer='"
         + this.idInProductionContainer
         + "'}";
   }
}
