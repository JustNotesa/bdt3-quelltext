package com.bosch.ebike.diagnostic.base.domain.framework.util;

import com.vdurmont.semver4j.Semver;
import java.util.Objects;
import org.jetbrains.annotations.Nullable;

public class Artifact {
   protected String locale;
   protected Object identifier;
   protected Semver version;

   public Artifact(@Nullable String locale, @Nullable Object identifier, @Nullable Semver version) {
      this.locale = locale;
      this.identifier = identifier;
      this.version = version;
   }

   public String getLocale() {
      return this.locale;
   }

   public Object getIdentifier() {
      return this.identifier;
   }

   public Semver getVersion() {
      return this.version;
   }

   public boolean equals(@Nullable Object other, boolean ignoreVersion) {
      return other instanceof Artifact
         && Objects.equals(this.getLocale(), ((Artifact)other).getLocale())
         && Objects.equals(this.getIdentifier(), ((Artifact)other).getIdentifier())
         && (ignoreVersion || Objects.equals(this.getVersion(), ((Artifact)other).getVersion()));
   }

   protected String toString(String additionalAttributes) {
      return "Artifact (locale: "
         + this.locale
         + ", role: "
         + this.identifier
         + ", version: "
         + this.version
         + (additionalAttributes != null && !additionalAttributes.isEmpty() ? ", " + additionalAttributes + ")" : ")");
   }
}
