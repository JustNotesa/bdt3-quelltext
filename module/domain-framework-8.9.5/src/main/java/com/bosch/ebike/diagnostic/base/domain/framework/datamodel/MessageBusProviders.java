package com.bosch.ebike.diagnostic.base.domain.framework.datamodel;

import com.bosch.ebike.bes3.messagebus.SoftwareVersion;
import com.bosch.ebike.messagebus.AppBrokerImpl;
import com.bosch.ebike.messagebus.Broker;
import com.bosch.ebike.messagebus.MessageBus;
import com.bosch.ebike.messagebus.ReadableDataPointProvider;
import com.bosch.ebike.messagebus.MessageBus.AntiLockBrakeSystem;
import com.bosch.ebike.messagebus.MessageBus.Battery;
import com.bosch.ebike.messagebus.MessageBus.Battery2;
import com.bosch.ebike.messagebus.MessageBus.ConnectModule;
import com.bosch.ebike.messagebus.MessageBus.DriveUnit;
import com.bosch.ebike.messagebus.MessageBus.HeadUnit;
import com.bosch.ebike.messagebus.MessageBus.RemoteControl;
import com.bosch.ebike.messagebus.constants.AddressesKt;
import com.bosch.ebike.messagebus.constants.BoschDiagnoseAppGatewaysAddresses;
import com.bosch.ebike.messagebus.gateway.AppGateway;
import com.bosch.ebike.messagebus.gateway.SequenceNumberStore;
import com.bosch.ebike.messagebus.internal.Address;
import com.bosch.ebike.messagebus.logging.Logger;
import com.google.inject.Inject;
import com.google.inject.Provider;
import com.google.inject.Singleton;
import com.google.inject.name.Named;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\u0007B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0006H\u0007\u00a8\u0006\b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/MessageBusProviders;",
         "",
         "()V",
         "getMessageBusLogger",
         "Lcom/bosch/ebike/messagebus/logging/Logger;",
         "appBrokerClass",
         "Ljava/lang/Class;",
         "MessageBusProvider",
         "domain-framework"
   }
)
public final class MessageBusProviders {
   @NotNull
   public static final MessageBusProviders INSTANCE = new MessageBusProviders();

   private MessageBusProviders() {
   }

   @JvmStatic
   @NotNull
   public static final Logger getMessageBusLogger(@Nullable Class<?> appBrokerClass) {
      return new MessageBusProviders.getMessageBusLogger$1(appBrokerClass);
   }

   @Singleton
   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\t\b\t\n\u000b\f\r\u000e\u000f\u0010B\u0005\u00a2\u0006\u0002\u0010\u0003J\b\u0010\u0007\u001a\u00020\u0002H\u0016R\u0012\u0010\u0004\u001a\u00020\u00058\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0002X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/MessageBusProviders$MessageBusProvider;",
            "Lcom/google/inject/Provider;",
            "Lcom/bosch/ebike/messagebus/MessageBus;",
            "()V",
            "appGateway",
            "Lcom/bosch/ebike/messagebus/gateway/AppGateway;",
            "instance",
            "get",
            "AppGatewayProvider",
            "BrokerProvider",
            "MessageBusAntiLockBrakeSystemProvider",
            "MessageBusBattery0Provider",
            "MessageBusBattery1Provider",
            "MessageBusConnectModuleProvider",
            "MessageBusDriveUnitProvider",
            "MessageBusHeadUnitProvider",
            "MessageBusRemoteControlProvider",
            "domain-framework"
      }
   )
   public static final class MessageBusProvider implements Provider<MessageBus> {
      @Inject
      private AppGateway appGateway;
      @Nullable
      private MessageBus instance;

      @NotNull
      public MessageBus get() {
         if (this.instance == null) {
            MessageBus newMessageBus;
            AppGateway appGatewayValue = this.appGateway;
            if (this.appGateway == null) {
               Intrinsics.throwUninitializedPropertyAccessException("appGateway");
               appGatewayValue = null;
            }

            newMessageBus = new MessageBus(appGatewayValue);
            this.instance = newMessageBus;
            MessageBus messageBus = this.instance;
            Intrinsics.checkNotNull(this.instance);
            messageBus.getBoschDiagnoseApp().getDataModelVersion().setProvider(new MessageBusProviders.MessageBusProvider.get$1());
         }

         MessageBus result = this.instance;
         Intrinsics.checkNotNull(this.instance);
         return result;
      }

      @Singleton
      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\b\u0010\r\u001a\u00020\u0002H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\u00028BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/MessageBusProviders$MessageBusProvider$AppGatewayProvider;",
               "Lcom/google/inject/Provider;",
               "Lcom/bosch/ebike/messagebus/gateway/AppGateway;",
               "scope",
               "Lkotlinx/coroutines/CoroutineScope;",
               "broker",
               "Lcom/bosch/ebike/messagebus/Broker;",
               "(Lkotlinx/coroutines/CoroutineScope;Lcom/bosch/ebike/messagebus/Broker;)V",
               "instance",
               "getInstance",
               "()Lcom/bosch/ebike/messagebus/gateway/AppGateway;",
               "instance$delegate",
               "Lkotlin/Lazy;",
               "get",
               "domain-framework"
         }
      )
      public static final class AppGatewayProvider implements Provider<AppGateway> {
         @NotNull
         private final CoroutineScope scope;
         @NotNull
         private final Broker broker;
         @NotNull
         private final Lazy instance$delegate;

         @Inject
         public AppGatewayProvider(@Named("CoroutineScope_DefaultScope") @NotNull CoroutineScope scope, @NotNull Broker broker) {
            super();
            Intrinsics.checkNotNullParameter(scope, "scope");
            Intrinsics.checkNotNullParameter(broker, "broker");
            this.scope = scope;
            this.broker = broker;
            this.instance$delegate = LazyKt.lazy(new MessageBusProviders.MessageBusProvider.AppGatewayProvider.instance$2(this));
         }

         private final AppGateway getInstance() {
            Lazy instanceDelegate = this.instance$delegate;
            return (AppGateway)instanceDelegate.getValue();
         }

         @NotNull
         public AppGateway get() {
            return this.getInstance();
         }

         public static final Broker access$getBroker$p(MessageBusProviders.MessageBusProvider.AppGatewayProvider $this) {
            return $this.broker;
         }

         public static final CoroutineScope access$getScope$p(MessageBusProviders.MessageBusProvider.AppGatewayProvider $this) {
            return $this.scope;
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 3,
            xi = 48,
            d1 = "\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002",
            d2 = {"<anonymous>", "Lcom/bosch/ebike/messagebus/gateway/AppGateway;", "invoke"}
         )
         static final class instance$2 extends Lambda<AppGateway> implements Function0<AppGateway> {
            final MessageBusProviders.MessageBusProvider.AppGatewayProvider this$0;

            instance$2(MessageBusProviders.MessageBusProvider.AppGatewayProvider $receiver) {
               super(0);
               this.this$0 = $receiver;
            }

            @NotNull
            public final AppGateway invoke() {
               return new AppGateway(
                  MessageBusProviders.MessageBusProvider.AppGatewayProvider.access$getBroker$p(this.this$0),
                  MessageBusProviders.MessageBusProvider.AppGatewayProvider.access$getScope$p(this.this$0),
                  BoschDiagnoseAppGatewaysAddresses.INTERNAL_GATEWAY.getAddress(),
                  new SequenceNumberStore(),
                  MessageBusProviders.getMessageBusLogger(AppGateway.class),
                  null,
                  null,
                  96,
                  null
               );
            }
         }
      }

      @Singleton
      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0003J\b\u0010\u000b\u001a\u00020\u0002H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0002X\u0082\u000e\u00a2\u0006\u0002\n\u0000R \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0004@\u0004X\u0085\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n\u00a8\u0006\f",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/MessageBusProviders$MessageBusProvider$BrokerProvider;",
               "Lcom/google/inject/Provider;",
               "Lcom/bosch/ebike/messagebus/Broker;",
               "()V",
               "instance",
               "sequenceNumberStore",
               "Lcom/bosch/ebike/messagebus/gateway/SequenceNumberStore;",
               "getSequenceNumberStore",
               "()Lcom/bosch/ebike/messagebus/gateway/SequenceNumberStore;",
               "setSequenceNumberStore",
               "(Lcom/bosch/ebike/messagebus/gateway/SequenceNumberStore;)V",
               "get",
               "domain-framework"
         }
      )
      public static final class BrokerProvider implements Provider<Broker> {
         @Nullable
         private Broker instance;
         @Inject
         @Nullable
         private SequenceNumberStore sequenceNumberStore;

         @Nullable
         protected final SequenceNumberStore getSequenceNumberStore() {
            return this.sequenceNumberStore;
         }

         protected final void setSequenceNumberStore(@Nullable SequenceNumberStore $set$$$) {
            this.sequenceNumberStore = $set$$$;
         }

         @NotNull
         public Broker get() {
            if (this.instance == null) {
               Address appBrokerAddress = AddressesKt.getBoschDiagnoseAppBrokerAddress();
               Address eBikeGatewayAddress = BoschDiagnoseAppGatewaysAddresses.E_BIKE.getAddress();
               SequenceNumberStore sequenceNumberStoreValue = this.sequenceNumberStore;
               Intrinsics.checkNotNull(this.sequenceNumberStore);
               this.instance = new AppBrokerImpl(appBrokerAddress, eBikeGatewayAddress, sequenceNumberStoreValue, MessageBusProviders.getMessageBusLogger(AppBrokerImpl.class));
            }

            Broker broker = this.instance;
            Intrinsics.checkNotNull(this.instance);
            return broker;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0002H\u0016R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/MessageBusProviders$MessageBusProvider$MessageBusAntiLockBrakeSystemProvider;",
               "Lcom/google/inject/Provider;",
               "Lcom/bosch/ebike/messagebus/MessageBus$AntiLockBrakeSystem;",
               "()V",
               "messageBus",
               "Lcom/bosch/ebike/messagebus/MessageBus;",
               "get",
               "domain-framework"
         }
      )
      public static final class MessageBusAntiLockBrakeSystemProvider implements Provider<AntiLockBrakeSystem> {
         @Inject
         @Nullable
         // final entfernt: Kotlin setzt das Feld nie (Guice injiziert per Reflexion); javac verlangt sonst eine Zuweisung
         private MessageBus messageBus;

         @NotNull
         public AntiLockBrakeSystem get() {
            MessageBus messageBusValue = this.messageBus;
            Intrinsics.checkNotNull(this.messageBus);
            return messageBusValue.getAntiLockBrakeSystem();
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0002H\u0016R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/MessageBusProviders$MessageBusProvider$MessageBusBattery0Provider;",
               "Lcom/google/inject/Provider;",
               "Lcom/bosch/ebike/messagebus/MessageBus$Battery;",
               "()V",
               "messageBus",
               "Lcom/bosch/ebike/messagebus/MessageBus;",
               "get",
               "domain-framework"
         }
      )
      public static final class MessageBusBattery0Provider implements Provider<Battery> {
         @Inject
         @Nullable
         // final entfernt: Kotlin setzt das Feld nie (Guice injiziert per Reflexion); javac verlangt sonst eine Zuweisung
         private MessageBus messageBus;

         @NotNull
         public Battery get() {
            MessageBus messageBusValue = this.messageBus;
            Intrinsics.checkNotNull(this.messageBus);
            return messageBusValue.getBattery();
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0002H\u0016R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/MessageBusProviders$MessageBusProvider$MessageBusBattery1Provider;",
               "Lcom/google/inject/Provider;",
               "Lcom/bosch/ebike/messagebus/MessageBus$Battery2;",
               "()V",
               "messageBus",
               "Lcom/bosch/ebike/messagebus/MessageBus;",
               "get",
               "domain-framework"
         }
      )
      public static final class MessageBusBattery1Provider implements Provider<Battery2> {
         @Inject
         @Nullable
         // final entfernt: Kotlin setzt das Feld nie (Guice injiziert per Reflexion); javac verlangt sonst eine Zuweisung
         private MessageBus messageBus;

         @NotNull
         public Battery2 get() {
            MessageBus messageBusValue = this.messageBus;
            Intrinsics.checkNotNull(this.messageBus);
            return messageBusValue.getBattery2();
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0002H\u0016R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/MessageBusProviders$MessageBusProvider$MessageBusConnectModuleProvider;",
               "Lcom/google/inject/Provider;",
               "Lcom/bosch/ebike/messagebus/MessageBus$ConnectModule;",
               "()V",
               "messageBus",
               "Lcom/bosch/ebike/messagebus/MessageBus;",
               "get",
               "domain-framework"
         }
      )
      public static final class MessageBusConnectModuleProvider implements Provider<ConnectModule> {
         @Inject
         @Nullable
         // final entfernt: Kotlin setzt das Feld nie (Guice injiziert per Reflexion); javac verlangt sonst eine Zuweisung
         private MessageBus messageBus;

         @NotNull
         public ConnectModule get() {
            MessageBus messageBusValue = this.messageBus;
            Intrinsics.checkNotNull(this.messageBus);
            return messageBusValue.getConnectModule();
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0002H\u0016R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/MessageBusProviders$MessageBusProvider$MessageBusDriveUnitProvider;",
               "Lcom/google/inject/Provider;",
               "Lcom/bosch/ebike/messagebus/MessageBus$DriveUnit;",
               "()V",
               "messageBus",
               "Lcom/bosch/ebike/messagebus/MessageBus;",
               "get",
               "domain-framework"
         }
      )
      public static final class MessageBusDriveUnitProvider implements Provider<DriveUnit> {
         @Inject
         @Nullable
         // final entfernt: Kotlin setzt das Feld nie (Guice injiziert per Reflexion); javac verlangt sonst eine Zuweisung
         private MessageBus messageBus;

         @NotNull
         public DriveUnit get() {
            MessageBus messageBusValue = this.messageBus;
            Intrinsics.checkNotNull(this.messageBus);
            return messageBusValue.getDriveUnit();
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0002H\u0016R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/MessageBusProviders$MessageBusProvider$MessageBusHeadUnitProvider;",
               "Lcom/google/inject/Provider;",
               "Lcom/bosch/ebike/messagebus/MessageBus$HeadUnit;",
               "()V",
               "messageBus",
               "Lcom/bosch/ebike/messagebus/MessageBus;",
               "get",
               "domain-framework"
         }
      )
      public static final class MessageBusHeadUnitProvider implements Provider<HeadUnit> {
         @Inject
         @Nullable
         // final entfernt: Kotlin setzt das Feld nie (Guice injiziert per Reflexion); javac verlangt sonst eine Zuweisung
         private MessageBus messageBus;

         @NotNull
         public HeadUnit get() {
            MessageBus messageBusValue = this.messageBus;
            Intrinsics.checkNotNull(this.messageBus);
            return messageBusValue.getHeadUnit();
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0002H\u0016R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/MessageBusProviders$MessageBusProvider$MessageBusRemoteControlProvider;",
               "Lcom/google/inject/Provider;",
               "Lcom/bosch/ebike/messagebus/MessageBus$RemoteControl;",
               "()V",
               "messageBus",
               "Lcom/bosch/ebike/messagebus/MessageBus;",
               "get",
               "domain-framework"
         }
      )
      public static final class MessageBusRemoteControlProvider implements Provider<RemoteControl> {
         @Inject
         @Nullable
         // final entfernt: Kotlin setzt das Feld nie (Guice injiziert per Reflexion); javac verlangt sonst eine Zuweisung
         private MessageBus messageBus;

         @NotNull
         public RemoteControl get() {
            MessageBus messageBusValue = this.messageBus;
            Intrinsics.checkNotNull(this.messageBus);
            return messageBusValue.getRemoteControl();
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0011\u0010\u0003\u001a\u00020\u0002H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0004\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0005",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/datamodel/MessageBusProviders$MessageBusProvider$get$1",
               "Lcom/bosch/ebike/messagebus/ReadableDataPointProvider;",
               "Lcom/bosch/ebike/bes3/messagebus/SoftwareVersion;",
               "getValue",
               "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
               "domain-framework"
         }
      )
      public static final class get$1 implements ReadableDataPointProvider<SoftwareVersion> {
         get$1() {
         }

         @Nullable
         @Override
         public Object getValue(@NotNull Continuation<? super SoftwareVersion> $completion) {
            SoftwareVersion softwareVersion = SoftwareVersion.newBuilder().setValue("102.1.1").build();
            Intrinsics.checkNotNullExpressionValue(softwareVersion, "newBuilder().setValue(Ve\u2026nsFile.dataModel).build()");
            return softwareVersion;
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0018\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0018\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0018\u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0018\u0010\u0013\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016R\u0019\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014",
      d2 = {
            "com/bosch/ebike/diagnostic/base/domain/framework/datamodel/MessageBusProviders$getMessageBusLogger$1",
            "Lcom/bosch/ebike/messagebus/logging/Logger;",
            "delegate",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "getDelegate",
            "()Lorg/slf4j/Logger;",
            "logSensitiveInformation",
            "",
            "getLogSensitiveInformation",
            "()Z",
            "d",
            "",
            "tag",
            "",
            "message",
            "e",
            "i",
            "v",
            "w",
            "domain-framework"
      }
   )
   public static final class getMessageBusLogger$1 implements Logger {
      private final org.slf4j.Logger delegate;

      getMessageBusLogger$1(Class $appBrokerClass) {
         this.delegate = LoggerFactory.getLogger($appBrokerClass);
      }

      public final org.slf4j.Logger getDelegate() {
         return this.delegate;
      }

      @Override
      public boolean getLogSensitiveInformation() {
         return false;
      }

      @Override
      public void v(@NotNull String tag, @NotNull String message) {
         Intrinsics.checkNotNullParameter(tag, "tag");
         Intrinsics.checkNotNullParameter(message, "message");
         this.delegate.trace(message);
      }

      @Override
      public void d(@NotNull String tag, @NotNull String message) {
         Intrinsics.checkNotNullParameter(tag, "tag");
         Intrinsics.checkNotNullParameter(message, "message");
         this.delegate.debug(message);
      }

      @Override
      public void i(@NotNull String tag, @NotNull String message) {
         Intrinsics.checkNotNullParameter(tag, "tag");
         Intrinsics.checkNotNullParameter(message, "message");
         this.delegate.info(message);
      }

      @Override
      public void w(@NotNull String tag, @NotNull String message) {
         Intrinsics.checkNotNullParameter(tag, "tag");
         Intrinsics.checkNotNullParameter(message, "message");
         this.delegate.warn(message);
      }

      @Override
      public void e(@NotNull String tag, @NotNull String message) {
         Intrinsics.checkNotNullParameter(tag, "tag");
         Intrinsics.checkNotNullParameter(message, "message");
         this.delegate.error(message);
      }
   }
}
