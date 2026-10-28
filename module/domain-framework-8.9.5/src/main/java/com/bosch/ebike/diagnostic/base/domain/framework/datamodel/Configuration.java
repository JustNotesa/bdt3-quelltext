package com.bosch.ebike.diagnostic.base.domain.framework.datamodel;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonSubTypes.Type;
import com.fasterxml.jackson.annotation.JsonTypeInfo.As;
import com.fasterxml.jackson.annotation.JsonTypeInfo.Id;
import java.beans.ConstructorProperties;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.Optional;

@JsonTypeInfo(use = Id.NAME, include = As.PROPERTY)
@JsonSubTypes(
   {
         @Type(value = Configuration.Leaf.class, name = "Leaf"),
         @Type(value = Configuration.Lst.class, name = "Lst"),
         @Type(value = Configuration.Composite.class, name = "Composite")
   }
)
public interface Configuration {
   default Optional<Configuration.Composite> asComposite() {
      return this instanceof Configuration.Composite ? Optional.of((Configuration.Composite)this) : Optional.empty();
   }

   default Optional<Configuration.Leaf> asLeaf() {
      return this instanceof Configuration.Leaf ? Optional.of((Configuration.Leaf)this) : Optional.empty();
   }

   default Optional<Configuration.Lst> asLst() {
      return this instanceof Configuration.Lst ? Optional.of((Configuration.Lst)this) : Optional.empty();
   }

   class Composite extends HashMap<String, Configuration> implements Configuration {
      private static final long serialVersionUID = 5193500437021998330L;
   }

   class Leaf implements Configuration {
      protected final String value;

      @ConstructorProperties("value")
      public Leaf(String value) {
         this.value = value;
      }

      public String getValue() {
         return this.value;
      }

      @Override
      public String toString() {
         return "Leaf [value=" + this.value + "]";
      }

      @Override
      public int hashCode() {
         return Objects.hash(this.value);
      }

      @Override
      public boolean equals(Object obj) {
         if (this == obj) {
            return true;
         }

         if (obj == null) {
            return false;
         }

         if (this.getClass() != obj.getClass()) {
            return false;
         }

         Configuration.Leaf other = (Configuration.Leaf)obj;
         return Objects.equals(this.value, other.value);
      }
   }

   class Lst extends ArrayList<Configuration> implements Configuration {
      private static final long serialVersionUID = 6768683405224269869L;
   }
}
