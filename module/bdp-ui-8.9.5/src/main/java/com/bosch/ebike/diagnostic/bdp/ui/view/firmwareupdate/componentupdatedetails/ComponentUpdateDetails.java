package com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdatedetails;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfo;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateComponentId;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

public class ComponentUpdateDetails {
   private final TYPE_VARIANT component;
   private final List<IbdVersionInfo> versionsList;
   private final List<ComponentUpdateParameter> updateParameters;
   private final IbdUpdateComponentId ibdUpdateComponentId;

   public ComponentUpdateDetails(IbdUpdateComponentId ibdUpdateComponentId, TYPE_VARIANT component, List<IbdVersionInfo> updateVersionsList) {
      this(ibdUpdateComponentId, component, updateVersionsList, new LinkedList<>());
   }

   public ComponentUpdateDetails(
      IbdUpdateComponentId ibdUpdateComponentId, TYPE_VARIANT component, List<IbdVersionInfo> versionsList, List<ComponentUpdateParameter> updateParameters
   ) {
      this.component = component;
      this.versionsList = versionsList;
      this.updateParameters = updateParameters;
      this.ibdUpdateComponentId = ibdUpdateComponentId;
   }

   public IbdUpdateComponentId getIbdUpdateComponentId() {
      return this.ibdUpdateComponentId;
   }

   public TYPE_VARIANT getComponent() {
      return this.component;
   }

   public List<ComponentUpdateParameter> getUpdateParameters() {
      return this.updateParameters;
   }

   public int getVersionInfoNumber() {
      return this.versionsList.size();
   }

   @Override
   public boolean equals(Object o) {
      if (o == null) {
         return false;
      } else if (this == o) {
         return true;
      } else {
         return !(o instanceof ComponentUpdateDetails that)
            ? false
            : Objects.equals(this.getComponent(), that.getComponent())
               && Objects.equals(this.versionsList, that.versionsList)
               && Objects.equals(this.getUpdateParameters(), that.getUpdateParameters());
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.getComponent(), this.versionsList, this.getUpdateParameters());
   }

   public List<IbdVersionInfo> getIbdVersion() {
      return this.versionsList;
   }
}
