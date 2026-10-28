package com.bosch.ebike.diagnostic.bdp.domain.service.teamviewer;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.teamviewer.TeamViewerInteraction;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.teamviewer.TeamViewerInteraction.Methods.IsToolInstalled;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.teamviewer.TeamViewerInteraction.Methods.StartTool;
import com.bosch.ebike.diagnostic.common.bus.AbstractParticipant;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import java.util.List;
import kotlin.Unit;

public abstract class TeamViewerInteractionParticipant extends AbstractParticipant {
   public TeamViewerInteractionParticipant() {
      super(TeamViewerInteraction.INSTANCE, List.of());
   }

   @Override
   protected void doInit() {
      this.registerMethod(IsToolInstalled.INSTANCE, this::isToolInstalled);
      this.registerMethod(StartTool.INSTANCE, this::startTool);
   }

   private Either<ErrorResult, Boolean> isToolInstalled(Unit u) {
      return Either.right(this.isToolInstalled());
   }

   private Either<ErrorResult, Unit> startTool(Unit u) {
      try {
         this.startTool();
         return Either.right(Unit.INSTANCE);
      } catch (TeamViewerInteractionException ex) {
         return Either.left(new ExceptionThrown(ex));
      }
   }

   protected abstract boolean isToolInstalled();

   protected abstract void startTool() throws TeamViewerInteractionException;
}
