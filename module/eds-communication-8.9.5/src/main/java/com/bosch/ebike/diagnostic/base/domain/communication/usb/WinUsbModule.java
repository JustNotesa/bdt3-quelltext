package com.bosch.ebike.diagnostic.base.domain.communication.usb;

import com.bosch.ebike.diagnostic.base.domain.communication.usb.impl.winusb.WinUsbJna;
import com.bosch.ebike.diagnostic.common.common.jna.NativeLoader;
import com.bosch.ebike.diagnostic.common.common.jna.NativeLoaderImpl;
import com.google.inject.AbstractModule;
import com.google.inject.TypeLiteral;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0014\u00a8\u0006\u0006",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/WinUsbModule;",
         "Lcom/google/inject/AbstractModule;",
         "()V",
         "configure",
         "",
         "Companion",
         "eds-communication"
   }
)
public final class WinUsbModule extends AbstractModule {
   @NotNull
   public static final WinUsbModule.Companion Companion = new WinUsbModule.Companion(null);
   @NotNull
   private static final String WIN_USB_JNA_LIBRARY_NAME = "BdWinUsb";

   @Override
   protected void configure() {
      super.configure();
      this.bind(new WinUsbModule.configure$1()).toInstance(new NativeLoaderImpl<>(WinUsbJna.class, SetsKt.emptySet(), "BdWinUsb"));
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005",
      d2 = {"Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/WinUsbModule$Companion;", "", "()V", "WIN_USB_JNA_LIBRARY_NAME", "", "eds-communication"}
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001\u00a8\u0006\u0004",
      d2 = {
            "com/bosch/ebike/diagnostic/base/domain/communication/usb/WinUsbModule$configure$1",
            "Lcom/google/inject/TypeLiteral;",
            "Lcom/bosch/ebike/diagnostic/common/common/jna/NativeLoader;",
            "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/impl/winusb/WinUsbJna;",
            "eds-communication"
      }
   )
   public static final class configure$1 extends TypeLiteral<NativeLoader<WinUsbJna>> {
      configure$1() {
      }
   }
}
