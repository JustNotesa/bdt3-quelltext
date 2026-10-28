package com.bosch.ebike.diagnostic.bdp.domain.service.bes2.interaction;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bes2.interaction.Bes2Interaction;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bes2.interaction.Bes2Interaction.Methods.IsToolInstalled;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bes2.interaction.Bes2Interaction.Methods.IsToolRunning;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bes2.interaction.Bes2Interaction.Methods.StartTool;
import com.bosch.ebike.diagnostic.common.bus.AbstractParticipant;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import java.util.List;
import kotlin.Unit;

public abstract class Bes2InteractionParticipant extends AbstractParticipant {
   public Bes2InteractionParticipant() {
      super(Bes2Interaction.INSTANCE, List.of());
   }

   @Override
   protected void doInit() {
      this.registerMethod(IsToolInstalled.INSTANCE, this::isToolInstalled);
      this.registerMethod(IsToolRunning.INSTANCE, this::isToolRunning);
      this.registerMethod(StartTool.INSTANCE, this::startToolPrivate);
   }

   private Either<ErrorResult, Unit> startToolPrivate(Unit u) {
      try {
         this.startToolPrivate();
         return Either.right(Unit.INSTANCE);
      } catch (Bes2InteractionException e) {
         return Either.left(new ExceptionThrown(e));
      }
   }

   private Either<ErrorResult, Boolean> isToolRunning(Unit u) {
      try {
         boolean result = this.isToolRunning();
         return Either.right(result);
      } catch (Bes2InteractionException e) {
         return Either.left(new ExceptionThrown(e));
      }
   }

   private Either<ErrorResult, Boolean> isToolInstalled(Unit u) {
      return Either.right(this.isToolInstalled());
   }

   protected abstract boolean isToolInstalled();

   protected abstract boolean isToolRunning() throws Bes2InteractionException;

   protected abstract void startToolPrivate() throws Bes2InteractionException;
}
