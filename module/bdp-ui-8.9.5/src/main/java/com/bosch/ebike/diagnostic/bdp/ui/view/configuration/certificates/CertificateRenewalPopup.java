package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.certificates;

import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.CertificateRenewalResult;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class CertificateRenewalPopup extends BdJavaViewPopup<CertificateRenewalView, CertificateRenewalViewModel, CompletableFuture<CertificateRenewalResult>> {
   private static final PopupPriority popupPriority = PopupPriority.CERTIFICATE_RENEWAL;

   @Inject
   public CertificateRenewalPopup(@Assisted Consumer<CompletableFuture<CertificateRenewalResult>> consumer) {
      super(consumer, popupPriority.getContext(), popupPriority.getPriority());
      this.getViewModel().setOnCloseAction(this::close);
   }

   public interface Provider {
      CertificateRenewalPopup get(Consumer<CompletableFuture<CertificateRenewalResult>> consumer);
   }
}
