package com.bosch.ebike.diagnostic.bdp.ui.popup.assistmode.bes3;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.domain.service.assistmode.AssistMode;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.popup.assistmode.AssistModeAction;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public class Bes3AssistModeTransferSummaryPopup extends BdViewPopup<Bes3AssistModeTransferSummaryView, Bes3AssistModeTransferSummaryViewModel, Set<AssistMode>> {
   private static final PopupPriority popupPriority = PopupPriority.ASSIST_MODE_TRANSFER_SUMMERY;
   private final ArrayList<Bes3AssistModeTransfer> assistModes = new ArrayList<>();

   @Inject
   public Bes3AssistModeTransferSummaryPopup(
      @Assisted("install") List<AssistMode> installables,
      @Assisted("remove") List<AssistMode> removables,
      @Assisted Consumer<Set<AssistMode>> toTransfer,
      BdFluentViewLoader loader
   ) {
      super(toTransfer, popupPriority.getContext(), popupPriority.getPriority(), loader);
      installables.forEach(assistMode -> this.assistModes.add(new Bes3AssistModeTransfer(assistMode, AssistModeAction.INSTALL)));
      removables.forEach(assistMode -> this.assistModes.add(new Bes3AssistModeTransfer(assistMode, AssistModeAction.DELETE)));
      this.getViewModel().getAssistModeList().setAll(this.assistModes);
   }

   @Override
   protected void bindActions() {
      this.getViewModel().setCancelAction(() -> this.close(Set.of()));
      this.getViewModel().setTransferAction(() -> this.close(this.assistModes.stream().map(Bes3AssistModeTransfer::getAssistMode).collect(Collectors.toSet())));
   }

   public interface Provider {
      Bes3AssistModeTransferSummaryPopup get(
         @Assisted("install") List<AssistMode> installables, @Assisted("remove") List<AssistMode> removables, Consumer<Set<AssistMode>> toTransfer
      );
   }
}
