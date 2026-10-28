package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc;

import com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage.IbdUserProfileDto;
import com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage.OemUserProfileDto;
import com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage.ServicePartnerDto;
import java.util.Objects;

public class UserProfileData {
   private IbdUserProfileDto ibd = null;
   private OemUserProfileDto oem = null;
   private ServicePartnerDto sp = null;

   public boolean hasAnyData() {
      return this.ibd != null || this.oem != null || this.sp != null;
   }

   public IbdUserProfileDto getIbd() {
      return this.ibd;
   }

   public void setIbd(IbdUserProfileDto ibd) {
      this.ibd = ibd;
   }

   public OemUserProfileDto getOem() {
      return this.oem;
   }

   public void setOem(OemUserProfileDto oem) {
      this.oem = oem;
   }

   public ServicePartnerDto getSp() {
      return this.sp;
   }

   public void setSp(ServicePartnerDto sp) {
      this.sp = sp;
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else {
         return !(o instanceof UserProfileData that)
            ? false
            : Objects.equals(this.getIbd(), that.getIbd()) && Objects.equals(this.getOem(), that.getOem()) && Objects.equals(this.getSp(), that.getSp());
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.getIbd(), this.getOem(), this.getSp());
   }
}
