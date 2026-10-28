package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.google.common.collect.Iterables;
import jakarta.persistence.Access;
import jakarta.persistence.AccessType;
import jakarta.persistence.Basic;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.Transient;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.sql.Timestamp;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.apache.commons.codec.digest.DigestUtils;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@MappedSuperclass
@Access(AccessType.PROPERTY)
public abstract class DatabaseObject {
   public static final Field<DatabaseObject, Long> _dbId = new Field<>("dbId");
   public static final Field<DatabaseObject, Timestamp> _created = new Field<>("created");
   public static final Field<DatabaseObject, Timestamp> _modified = new Field<>("modified");
   private static final Logger LOGGER = LoggerFactory.getLogger(DatabaseObject.class);
   protected Long dbId;
   protected Long dbChecksum;
   protected Timestamp created;
   protected Timestamp modified;

   @JsonIgnore
   @Transient
   protected abstract ObjectMapper getChecksumCalculator();

   @JsonIgnore
   @Transient
   protected static ObjectMapper mkChecksumCalculator() {
      ObjectMapper mapper = new ObjectMapper();
      mapper.addMixIn(DatabaseObject.class, DatabaseObject.IgnoreChecksum.class);
      mapper.enable(SerializationFeature.ORDER_MAP_ENTRIES_BY_KEYS);
      mapper.enable(MapperFeature.SORT_PROPERTIES_ALPHABETICALLY);
      SimpleModule module = new SimpleModule();
      DatabaseObject.SortedSetSerializer setSorter = new DatabaseObject.SortedSetSerializer(mapper);
      module.addSerializer(Set.class, setSorter);
      mapper.registerModule(module);
      return mapper;
   }

   @Id
   @JsonIgnore
   @GeneratedValue(strategy = GenerationType.SEQUENCE)
   public Long getDbId() {
      return this.dbId;
   }

   public void setDbId(Long dbId) {
      this.dbId = dbId;
   }

   @Basic
   public Long getDbChecksum() {
      return this.dbChecksum;
   }

   public void setDbChecksum(Long dbChecksum) {
      this.dbChecksum = dbChecksum;
   }

   @JsonIgnore
   @Basic
   @CreationTimestamp
   public Timestamp getCreated() {
      return this.created;
   }

   public void setCreated(Timestamp created) {
      this.created = created;
   }

   @JsonIgnore
   @Basic
   @UpdateTimestamp
   public Timestamp getModified() {
      return this.modified;
   }

   public void setModified(Timestamp modified) {
      this.modified = modified;
   }

   @Transient
   public Long generateChecksum() {
      try {
         byte[] bytes = this.getChecksumCalculator().writeValueAsBytes(this);
         byte[] checksum = DigestUtils.sha256(bytes);
         ByteBuffer buffer = ByteBuffer.wrap(checksum);
         return buffer.rewind().getLong();
      } catch (JsonProcessingException e) {
         LOGGER.error(e.getMessage(), e);
         return null;
      }
   }

   @Transient
   public boolean checkChecksum(long value) {
      return Objects.equals(value, this.generateChecksum());
   }

   @Transient
   @JsonIgnore
   public final Stream<DatabaseObject> getAllChildren() {
      return this.getDirectChildren().flatMap(child -> Stream.concat(Stream.of((DatabaseObject)child), child.getAllChildren()));
   }

   @Transient
   @JsonIgnore
   protected Stream<? extends DatabaseObject> getDirectChildren() {
      return Stream.of();
   }

   @Override
   public String toString() {
      return "DatabaseObject{dbId=" + this.dbId + ", created=" + this.created + ", modified=" + this.modified + "}";
   }

   public interface IgnoreChecksum {
      @JsonIgnore
      Long getDbChecksum();
   }

   private static class SortedSetSerializer<T> extends JsonSerializer<Set<T>> {
      private final ObjectMapper checksumCalculator;

      private SortedSetSerializer(ObjectMapper checksumCalculator) {
         this.checksumCalculator = checksumCalculator;
      }

      public void serialize(Set<T> values, JsonGenerator gen, SerializerProvider serializers) throws IOException {
         if (values == null) {
            gen.writeNull();
         } else {
            SortedSet<T> sortedSet;
            if (values instanceof SortedSet) {
               sortedSet = (SortedSet<T>)values;
            } else {
               if (values.isEmpty()) {
                  sortedSet = Collections.emptySortedSet();
               } else {
                  if (!(Iterables.get(values, 0) instanceof Comparable)) {
                     gen.writeStartArray();

                     for (String v : values.stream().map(it -> {
                        try {
                           return this.checksumCalculator.writeValueAsString(it);
                        } catch (JsonProcessingException e) {
                           DatabaseObject.LOGGER.error(e.getMessage(), e);
                           return "";
                        }
                     }).sorted().collect(Collectors.toList())) {
                        gen.writeRawValue(v);
                     }

                     gen.writeEndArray();
                     return;
                  }

                  sortedSet = new TreeSet<>(values);
               }
            }

            gen.writeStartArray();

            for (T o : sortedSet) {
               gen.writeObject(o);
            }

            gen.writeEndArray();
         }
      }
   }
}
