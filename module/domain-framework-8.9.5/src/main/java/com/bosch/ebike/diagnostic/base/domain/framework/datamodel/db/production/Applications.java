package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.production.CompatibilityHashKey;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Embeddable;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Transient;
import java.nio.file.Path;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import kotlin.Pair;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

@Embeddable
public class Applications implements HasFiles {
   private Set<AssistMode> assistModes;
   private Set<Compatibility> compatibility;
   private Set<Gear> gear;
   private Set<Product> product;
   private Set<SpeedRegion> speedRegion;
   private volatile Map<CompatibilityHashKey, Compatibility> compatibilityMap;

   @JsonIgnore
   @Transient
   @Override
   public Set<Path> getFilePaths() {
      return Stream.of(this.assistModes, this.gear, this.product, this.speedRegion)
         .flatMap(Collection::stream)
         .map(rec$ -> ((HasFiles)rec$).getFilePaths())
         .flatMap(Collection::stream)
         .collect(Collectors.toSet());
   }

   @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
   @Fetch(FetchMode.SUBSELECT)
   public Set<AssistMode> getAssistModes() {
      return this.assistModes;
   }

   @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
   @Fetch(FetchMode.SUBSELECT)
   public Set<Compatibility> getCompatibility() {
      return this.compatibility;
   }

   @Transient
   @JsonIgnore
   public Map<CompatibilityHashKey, Compatibility> getCompatibilityMap() {
      if (this.compatibilityMap == null) {
         synchronized (this) {
            if (this.compatibilityMap == null) {
               this.compatibilityMap = this.getCompatibility()
                  .stream()
                  .flatMap(
                     it -> it.getGearIds()
                        .stream()
                        .map(gearId -> new Pair<>(new CompatibilityHashKey(it.getCategory(), it.getProductId(), gearId, it.getSpeedRegionId()), it))
                  )
                  .collect(Collectors.toMap(Pair::getFirst, Pair::getSecond));
            }
         }
      }

      return this.compatibilityMap;
   }

   @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
   @Fetch(FetchMode.SUBSELECT)
   public Set<Gear> getGear() {
      return this.gear;
   }

   @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
   @Fetch(FetchMode.SUBSELECT)
   public Set<Product> getProduct() {
      return this.product;
   }

   @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
   @Fetch(FetchMode.SUBSELECT)
   public Set<SpeedRegion> getSpeedRegion() {
      return this.speedRegion;
   }

   public void setAssistModes(Set<AssistMode> assistModes) {
      this.assistModes = assistModes;
   }

   public void setCompatibility(Set<Compatibility> compatibility) {
      this.compatibility = compatibility;
   }

   public void setGear(Set<Gear> gear) {
      this.gear = gear;
   }

   public void setProduct(Set<Product> product) {
      this.product = product;
   }

   public void setSpeedRegion(Set<SpeedRegion> speedRegion) {
      this.speedRegion = speedRegion;
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else {
         return !(o instanceof Applications that)
            ? false
            : Objects.equals(this.getAssistModes(), that.getAssistModes())
               && Objects.equals(this.getCompatibility(), that.getCompatibility())
               && Objects.equals(this.getGear(), that.getGear())
               && Objects.equals(this.getProduct(), that.getProduct())
               && Objects.equals(this.getSpeedRegion(), that.getSpeedRegion());
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.getAssistModes(), this.getCompatibility(), this.getGear(), this.getProduct(), this.getSpeedRegion());
   }

   @Override
   public String toString() {
      return "Applications(assistModes="
         + this.assistModes
         + ", compatibility="
         + this.compatibility
         + ", gear="
         + this.gear
         + ", product="
         + this.product
         + ", speedRegion="
         + this.speedRegion
         + ")";
   }
}
