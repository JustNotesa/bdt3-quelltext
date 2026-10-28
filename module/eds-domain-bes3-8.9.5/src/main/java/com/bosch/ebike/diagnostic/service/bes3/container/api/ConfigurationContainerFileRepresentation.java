package com.bosch.ebike.diagnostic.service.bes3.container.api;

import com.bosch.ebike.bes3.ConfigurationContainer;
import com.bosch.ebike.bes3.messagebus.Uuid;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.messagebus.MessageBusConversionsKt;
import com.bosch.ebike.diagnostic.common.common.container.Container;
import com.bosch.ebike.diagnostic.common.common.container.Header;
import java.util.List;
import java.util.UUID;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ConfigurationContainerFileRepresentation extends Container {
   @Nullable
   final ConfigurationContainer rawData;
   final List<ConfigurationContainerParser.DataPointAndValue<?>> values;

   public ConfigurationContainerFileRepresentation(
      Header header,
      @NotNull byte[] payload,
      @NotNull byte[] signature,
      @NotNull byte[] cvcChain,
      @Nullable ConfigurationContainer rawData,
      @NotNull List<ConfigurationContainerParser.DataPointAndValue<?>> values
   ) {
      super(header, payload, signature, cvcChain);
      this.rawData = rawData;
      this.values = values;
   }

   @Nullable
   public ConfigurationContainer getRawData() {
      return this.rawData;
   }

   public String getContainerId() {
      if (this.rawData != null) {
         UUID uuid = MessageBusConversionsKt.toUuid(Uuid.newBuilder().setValue(this.rawData.getMeta().getContainerId()).build());
         if (uuid != null) {
            return uuid.toString();
         }
      }

      return "";
   }

   public String getContainerType() {
      return this.rawData == null ? "" : this.rawData.getMeta().getContainerType().toString();
   }

   public String getProductCode() {
      return this.rawData == null ? "" : this.rawData.getMeta().getProductCode();
   }

   public int getMinimumReleaseId() {
      return this.rawData == null ? -1 : this.rawData.getMeta().getMinimumReleaseId();
   }

   public List<ConfigurationContainerParser.DataPointAndValue<?>> getValues() {
      return this.values;
   }
}
