package com.bosch.ebike.diagnostic.adapter.yubi;

import com.bosch.ebike.diagnostic.common.common.inject.OverridableModule;
import com.bosch.ebike.diagnostic.common.common.jna.NativeLoader;
import com.bosch.ebike.diagnostic.common.common.jna.NativeLoaderImpl;
import com.bosch.ebike.diagnostic.domain.hsm.HsmDriverProvider;
import com.google.inject.Key;
import com.google.inject.TypeLiteral;
import com.google.inject.binder.AnnotatedBindingBuilder;
import kotlin.Metadata;
import kotlin.collections.SetsKt;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0014\u00a8\u0006\u0005",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/yubi/YubiHsmModule;",
         "Lcom/bosch/ebike/diagnostic/common/common/inject/OverridableModule;",
         "()V",
         "configure",
         "",
         "eds-adapter-yubi"
   }
)
public final class YubiHsmModule extends OverridableModule {
   public YubiHsmModule() {
      super(HsmDriverProvider.class);
   }

   @Override
   protected void configure() {
      super.configure();
      this.bind(new YubiHsmModule.configure$1()).to(YubiHsmDriver.YubiHsmDriverProvider.class);
      AnnotatedBindingBuilder nativeLoaderBinding = this.bind(new YubiHsmModule.configure$2());
      String[] libraryNames = new String[]{"libyubihsm_http", "libyubihsm_usb", "libyubihsm"};
      nativeLoaderBinding.toInstance(new NativeLoaderImpl<>(YubiHsmBinding.class, SetsKt.setOf(libraryNames), "libyubihsm"));
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u000e\u0012\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00020\u0001\u00a8\u0006\u0003",
      d2 = {
            "com/bosch/ebike/diagnostic/adapter/yubi/YubiHsmModule$configure$1",
            "Lcom/google/inject/Key;",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/HsmDriverProvider;",
            "eds-adapter-yubi"
      }
   )
   public static final class configure$1 extends Key<HsmDriverProvider<?, ?>> {
      configure$1() {
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001\u00a8\u0006\u0004",
      d2 = {
            "com/bosch/ebike/diagnostic/adapter/yubi/YubiHsmModule$configure$2",
            "Lcom/google/inject/TypeLiteral;",
            "Lcom/bosch/ebike/diagnostic/common/common/jna/NativeLoader;",
            "Lcom/bosch/ebike/diagnostic/adapter/yubi/YubiHsmBinding;",
            "eds-adapter-yubi"
      }
   )
   public static final class configure$2 extends TypeLiteral<NativeLoader<YubiHsmBinding>> {
      configure$2() {
      }
   }
}
