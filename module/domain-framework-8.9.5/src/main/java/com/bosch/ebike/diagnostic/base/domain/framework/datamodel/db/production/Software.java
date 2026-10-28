package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Embeddable;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Transient;
import java.nio.file.Path;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

@Embeddable
public class Software implements HasFiles {
   private Set<Bootloader> bootloader;
   private Set<Firmware> firmware;

   @JsonIgnore
   @Transient
   @Override
   public Set<Path> getFilePaths() {
      return Stream.of(this.bootloader, this.firmware)
         .flatMap(Collection::stream)
         .map(rec$ -> ((HasFiles)rec$).getFilePaths())
         .flatMap(Collection::stream)
         .collect(Collectors.toSet());
   }

   @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
   @Fetch(FetchMode.SUBSELECT)
   public Set<Bootloader> getBootloader() {
      return this.bootloader;
   }

   @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
   @Fetch(FetchMode.SUBSELECT)
   public Set<Firmware> getFirmware() {
      return this.firmware;
   }

   public void setBootloader(Set<Bootloader> bootloader) {
      this.bootloader = bootloader;
   }

   public void setFirmware(Set<Firmware> firmware) {
      this.firmware = firmware;
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else {
         return !(o instanceof Software software)
            ? false
            : Objects.equals(this.getBootloader(), software.getBootloader()) && Objects.equals(this.getFirmware(), software.getFirmware());
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.getBootloader(), this.getFirmware());
   }

   @Override
   public String toString() {
      return "Software(bootloader=" + this.bootloader + ", firmware=" + this.firmware + ")";
   }
}
