package com.bosch.ebike.diagnostic.bdp.ui.data.errordialog;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public sealed interface ErrorDialogType
   permits ErrorDialogType.TicketNotFoundIbd,
   ErrorDialogType.TicketNotFoundOem,
   ErrorDialogType.TicketNotProcessed,
   ErrorDialogType.TicketRejected,
   ErrorDialogType.CrUnknownError,
   ErrorDialogType.CrNoValidEbikeInfo,
   ErrorDialogType.CrIbdLoadingError,
   ErrorDialogType.DeleteBrand,
   ErrorDialogType.BlockedHsmDongle {
   record BlockedHsmDongle() implements ErrorDialogType {
   }

   record CrIbdLoadingError(@NotNull String errorDescription) implements ErrorDialogType {
   }

   record CrNoValidEbikeInfo(@NotNull String subDescription) implements ErrorDialogType {
   }

   record CrUnknownError() implements ErrorDialogType {
   }

   record DeleteBrand() implements ErrorDialogType {
   }

   record TicketNotFoundIbd() implements ErrorDialogType {
   }

   record TicketNotFoundOem() implements ErrorDialogType {
   }

   record TicketNotProcessed(@Nullable String internalReference) implements ErrorDialogType {
   }

   record TicketRejected(@Nullable String internalReference, @Nullable String reason) implements ErrorDialogType {
   }
}
