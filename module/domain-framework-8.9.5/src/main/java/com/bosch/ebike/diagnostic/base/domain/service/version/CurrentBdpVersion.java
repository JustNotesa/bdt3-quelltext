package com.bosch.ebike.diagnostic.base.domain.service.version;

public class CurrentBdpVersion {
   /**
    * BDP-Version des Werkzeugs. Entspricht dem Attribut "Implementation-Version" im Manifest
    * des Original-Jars (META-INF/MANIFEST.MF, Implementation-Version: 8.9.5).
    *
    * Wird nur benutzt, wenn das Manifest-Attribut fehlt: bei selbst gebauten Jars uebernimmt
    * der Bau das Manifest des Moduls nicht, dann liefert getPackage().getImplementationVersion()
    * null (und die Aufrufer stuerzen mit einer NullPointerException ab).
    */
   private static final String VERSION_FALLBACK = "8.9.5";

   private CurrentBdpVersion() {
   }

   public static String getBdpVersion() {
      Package pkg = CurrentBdpVersion.class.getPackage();
      String version = pkg != null ? pkg.getImplementationVersion() : null;
      return version != null ? version : VERSION_FALLBACK;
   }
}
