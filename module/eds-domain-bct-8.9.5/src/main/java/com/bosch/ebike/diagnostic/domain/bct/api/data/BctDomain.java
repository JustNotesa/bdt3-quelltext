package com.bosch.ebike.diagnostic.domain.bct.api.data;

public class BctDomain {
   public enum BctDomainElement {
      UNKNOWN(BctDomain.BctDomainType.UNKNOWN),
      BCT(BctDomain.BctDomainType.COMPONENT),
      BATTERY(BctDomain.BctDomainType.COMPONENT),
      CAPACITY_TEST(BctDomain.BctDomainType.ACTION),
      WINTER_STORAGE(BctDomain.BctDomainType.ACTION);

      private final BctDomain.BctDomainType bctDomainType;

      BctDomainElement(BctDomain.BctDomainType bctDomainType) {
         this.bctDomainType = bctDomainType;
      }

      public BctDomain.BctDomainType getBctDomainType() {
         return this.bctDomainType;
      }
   }

   public enum BctDomainType {
      UNKNOWN,
      COMPONENT,
      ACTION;
   }

   public enum BctProductCode {
      BCT3990;
   }
}
