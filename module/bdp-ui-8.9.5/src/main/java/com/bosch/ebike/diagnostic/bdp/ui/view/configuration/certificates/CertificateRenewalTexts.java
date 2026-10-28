package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.certificates;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle.Key;
import javafx.beans.binding.StringBinding;

@Bundle(tag = "diagnostic", prefix = "CertificateRenewalTexts")
public interface CertificateRenewalTexts extends TextProperties {
   StringBinding expiresStatus();

   StringBinding expiredStatus();

   StringBinding loginInstruction();

   StringBinding txtWarning();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding certificateRenewal();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding hsm();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding ssm();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding close();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding closeProgram();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding signIn();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding softwareCertificate();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding swsmNotRenewable();

   @Key(tag = "shared", prefix = "SharedProperties")
   StringBinding renewCertificate();
}
