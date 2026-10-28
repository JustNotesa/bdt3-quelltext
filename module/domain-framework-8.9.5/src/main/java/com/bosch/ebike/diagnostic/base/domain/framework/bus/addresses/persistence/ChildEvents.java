package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence;

import com.bosch.ebike.diagnostic.common.bus.Event;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\f\b\u0000\u0010\u0001*\u0006\u0012\u0002\b\u00030\u00022\u00020\u0003B\u0005\u00a2\u0006\u0002\u0010\u0004R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u000b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/ChildEvents;",
         "ChildBook",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbChildClientAddressBook;",
         "",
         "()V",
         "Added",
         "Lcom/bosch/ebike/diagnostic/common/bus/Event;",
         "getAdded",
         "()Lcom/bosch/ebike/diagnostic/common/bus/Event;",
         "Removed",
         "getRemoved",
         "domain-framework"
   }
)
public final class ChildEvents<ChildBook extends DbChildClientAddressBook<?>> {
   @NotNull
   private final Event<ChildBook> Added = new ChildEvents.Added$1<>();
   @NotNull
   private final Event<ChildBook> Removed = new ChildEvents.Removed$1<>();

   @NotNull
   public final Event<ChildBook> getAdded() {
      return this.Added;
   }

   @NotNull
   public final Event<ChildBook> getRemoved() {
      return this.Removed;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001\u00a8\u0006\u0002",
      d2 = {
            "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/ChildEvents$Added$1",
            "Lcom/bosch/ebike/diagnostic/common/bus/Event;",
            "domain-framework"
      }
   )
   public static final class Added$1<ChildBook extends DbChildClientAddressBook<?>> extends Event<ChildBook> {
      Added$1() {
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001\u00a8\u0006\u0002",
      d2 = {
            "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/ChildEvents$Removed$1",
            "Lcom/bosch/ebike/diagnostic/common/bus/Event;",
            "domain-framework"
      }
   )
   public static final class Removed$1<ChildBook extends DbChildClientAddressBook<?>> extends Event<ChildBook> {
      Removed$1() {
      }
   }
}
