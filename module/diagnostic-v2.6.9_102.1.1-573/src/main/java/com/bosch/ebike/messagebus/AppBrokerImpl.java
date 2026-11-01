package com.bosch.ebike.messagebus;

import com.bosch.ebike.messagebus.constants.ResponseMessageStatusCode;
import com.bosch.ebike.messagebus.gateway.Gateway;
import com.bosch.ebike.messagebus.gateway.SequenceNumberStore;
import com.bosch.ebike.messagebus.internal.Address;
import com.bosch.ebike.messagebus.logging.Logger;
import com.bosch.ebike.messagebus.logging.PrintLogger;
import com.bosch.ebike.messagebus.message.Directed;
import com.bosch.ebike.messagebus.message.Message;
import com.bosch.ebike.messagebus.message.NotifyMessage;
import com.bosch.ebike.messagebus.message.SubscribeMessage;
import com.bosch.ebike.messagebus.message.SubscribeResponseMessage;
import com.bosch.ebike.messagebus.message.UnSubscribeMessage;
import com.bosch.ebike.messagebus.message.UnSubscribeResponseMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\u0019\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u00102\u0006\u0010\u001a\u001a\u00020\u0003H\u0002J\u0019\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u001cH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u001fH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010 J\u0019\u0010!\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\"H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010#J\u0010\u0010$\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u000eH\u0016J\u0019\u0010&\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020'H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010(J\u0019\u0010)\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020*H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010+R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00100\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006,",
   d2 = {
         "Lcom/bosch/ebike/messagebus/AppBrokerImpl;",
         "Lcom/bosch/ebike/messagebus/Broker;",
         "address",
         "Lcom/bosch/ebike/messagebus/internal/Address;",
         "defaultGateway",
         "sequenceNumberStore",
         "Lcom/bosch/ebike/messagebus/gateway/SequenceNumberStore;",
         "log",
         "Lcom/bosch/ebike/messagebus/logging/Logger;",
         "(Lcom/bosch/ebike/messagebus/internal/Address;Lcom/bosch/ebike/messagebus/internal/Address;Lcom/bosch/ebike/messagebus/gateway/SequenceNumberStore;Lcom/bosch/ebike/messagebus/logging/Logger;)V",
         "getAddress",
         "()Lcom/bosch/ebike/messagebus/internal/Address;",
         "gateways",
         "",
         "Lcom/bosch/ebike/messagebus/gateway/Gateway;",
         "subscriptions",
         "",
         "tag",
         "",
         "createSubscription",
         "",
         "message",
         "Lcom/bosch/ebike/messagebus/message/SubscribeMessage;",
         "(Lcom/bosch/ebike/messagebus/message/SubscribeMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "getGatewayName",
         "getSubscriptionsForDataPoint",
         "destination",
         "handleMessageFromGateway",
         "Lcom/bosch/ebike/messagebus/message/Message;",
         "(Lcom/bosch/ebike/messagebus/message/Message;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "handleSubscribeResponse",
         "Lcom/bosch/ebike/messagebus/message/SubscribeResponseMessage;",
         "(Lcom/bosch/ebike/messagebus/message/SubscribeResponseMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "handleUnSubscribeResponse",
         "Lcom/bosch/ebike/messagebus/message/UnSubscribeResponseMessage;",
         "(Lcom/bosch/ebike/messagebus/message/UnSubscribeResponseMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "registerGateway",
         "gateway",
         "removeSubscription",
         "Lcom/bosch/ebike/messagebus/message/UnSubscribeMessage;",
         "(Lcom/bosch/ebike/messagebus/message/UnSubscribeMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "routeMessageToDestination",
         "Lcom/bosch/ebike/messagebus/message/Directed;",
         "(Lcom/bosch/ebike/messagebus/message/Directed;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "MessageBus"
   }
)
public final class AppBrokerImpl implements Broker {
   @NotNull
   private final Address address;
   @NotNull
   private final Address defaultGateway;
   @NotNull
   private final SequenceNumberStore sequenceNumberStore;
   @NotNull
   private final Logger log;
   @NotNull
   private final Map<Address, Gateway> gateways;
   @NotNull
   private final Map<Address, Set<Address>> subscriptions;
   @NotNull
   private final String tag;

   public AppBrokerImpl(@NotNull Address address, @NotNull Address defaultGateway, @NotNull SequenceNumberStore sequenceNumberStore, @NotNull Logger log) {
      super();
      Intrinsics.checkNotNullParameter(address, "address");
      Intrinsics.checkNotNullParameter(defaultGateway, "defaultGateway");
      Intrinsics.checkNotNullParameter(sequenceNumberStore, "sequenceNumberStore");
      Intrinsics.checkNotNullParameter(log, "log");
      // REKONSTRUIERT: Vineflower-Emissionsartefakt "$this$TAG$iv" -> Zuweisung an this
      this.address = address;
      this.defaultGateway = defaultGateway;
      this.sequenceNumberStore = sequenceNumberStore;
      this.log = log;
      this.gateways = new LinkedHashMap<>();
      this.subscriptions = new ConcurrentHashMap<>();
      String simpleName = AppBrokerImpl.class.getSimpleName();
      Intrinsics.checkNotNullExpressionValue(simpleName, "T::class.java.simpleName");
      this.tag = simpleName;
   }

   public AppBrokerImpl(Address address, Address defaultGateway, SequenceNumberStore sequenceNumberStore, Logger log, int mask, DefaultConstructorMarker marker) {
      // Kotlin-Standardargumente in den Aufruf gezogen (Java verlangt this/super zuerst)
      this(address, defaultGateway, ((mask & 4) != 0 ? new SequenceNumberStore() : sequenceNumberStore), ((mask & 8) != 0 ? new PrintLogger() : log));
   }

   @NotNull
   @Override
   public Address getAddress() {
      return this.address;
   }

   @Override
   public void registerGateway(@NotNull Gateway gateway) {
      Intrinsics.checkNotNullParameter(gateway, "gateway");
      if (this.gateways.get(gateway.getAddress()) != null) {
         String failureMessage = "Failed requirement.";
         throw new IllegalArgumentException(failureMessage.toString());
      }

      this.gateways.put(gateway.getAddress(), gateway);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Nullable
   @Override
   public Object handleMessageFromGateway(@NotNull Message message, @NotNull Continuation<? super Unit> $completion) {
      AppBrokerImpl.handleMessageFromGateway$1 $continuation;
      label110: {
         if ($completion instanceof AppBrokerImpl.handleMessageFromGateway$1) {
            $continuation = (AppBrokerImpl.handleMessageFromGateway$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label110;
            }
         }

         $continuation = new AppBrokerImpl.handleMessageFromGateway$1(this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Iterator iterator;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            Message currentMessage = message;
            if (currentMessage instanceof SubscribeMessage) {
               SubscribeMessage subscribeMessage = (SubscribeMessage)message;
               $continuation.label = 1;
               if (this.createSubscription(subscribeMessage, $continuation) == coroutineSuspended) {
                  return coroutineSuspended;
               }

               return Unit.INSTANCE;
            }

            if (currentMessage instanceof SubscribeResponseMessage) {
               SubscribeResponseMessage subscribeResponseMessage = (SubscribeResponseMessage)message;
               $continuation.label = 2;
               if (this.handleSubscribeResponse(subscribeResponseMessage, $continuation) == coroutineSuspended) {
                  return coroutineSuspended;
               }

               return Unit.INSTANCE;
            }

            if (currentMessage instanceof UnSubscribeMessage) {
               UnSubscribeMessage unSubscribeMessage = (UnSubscribeMessage)message;
               $continuation.label = 3;
               if (this.removeSubscription(unSubscribeMessage, $continuation) == coroutineSuspended) {
                  return coroutineSuspended;
               }

               return Unit.INSTANCE;
            }

            if (currentMessage instanceof UnSubscribeResponseMessage) {
               UnSubscribeResponseMessage unSubscribeResponseMessage = (UnSubscribeResponseMessage)message;
               $continuation.label = 4;
               if (this.handleUnSubscribeResponse(unSubscribeResponseMessage, $continuation) == coroutineSuspended) {
                  return coroutineSuspended;
               }

               return Unit.INSTANCE;
            }

            if (!(currentMessage instanceof NotifyMessage)) {
               if (currentMessage instanceof Directed) {
                  Directed directedMessage = (Directed)message;
                  $continuation.label = 6;
                  if (this.routeMessageToDestination(directedMessage, $continuation) == coroutineSuspended) {
                     return coroutineSuspended;
                  }

                  return Unit.INSTANCE;
               }

               return Unit.INSTANCE;
            }

            Iterable $this$forEach$iv = this.getSubscriptionsForDataPoint(message.getSource());
            iterator = $this$forEach$iv.iterator();
            break;
         case 1:
            ResultKt.throwOnFailure($result);
            return Unit.INSTANCE;
         case 2:
            ResultKt.throwOnFailure($result);
            return Unit.INSTANCE;
         case 3:
            ResultKt.throwOnFailure($result);
            return Unit.INSTANCE;
         case 4:
            ResultKt.throwOnFailure($result);
            return Unit.INSTANCE;
         case 5:
            iterator = (Iterator)$continuation.L$2;
            message = (Message)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            break;
         case 6:
            ResultKt.throwOnFailure($result);
            return Unit.INSTANCE;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      while (iterator.hasNext()) {
         Object element$iv = iterator.next();
         Address it = (Address)element$iv;
         Gateway gateway = this.gateways.get(it);
         if (gateway != null) {
            $continuation.L$0 = this;
            $continuation.L$1 = message;
            $continuation.L$2 = iterator;
            $continuation.label = 5;
            if (gateway.handleMessageFromBroker(message, $continuation) == coroutineSuspended) {
               return coroutineSuspended;
            }
         }
      }

      return Unit.INSTANCE;
   }

   private final Object createSubscription(SubscribeMessage message, Continuation<? super Unit> $completion) {
      AppBrokerImpl.createSubscription$1 $continuation;
      label39: {
         if ($completion instanceof AppBrokerImpl.createSubscription$1) {
            $continuation = (AppBrokerImpl.createSubscription$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label39;
            }
         }

         $continuation = new AppBrokerImpl.createSubscription$1(this, $completion);
      }

      Address sourceAddress;
      Object coroutineSuspended;
      Object freeSequenceNumber;
      label31: {
         Object $result = $continuation.result;
         coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch ($continuation.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               this.getSubscriptionsForDataPoint(message.getDestination()).add(message.getSource());
               Directed responseMessage = message.createResponse(ResponseMessageStatusCode.SUCCESS);
               $continuation.L$0 = this;
               $continuation.L$1 = message;
               $continuation.label = 1;
               if (this.routeMessageToDestination(responseMessage, $continuation) == coroutineSuspended) {
                  return coroutineSuspended;
               }
               break;
            case 1:
               message = (SubscribeMessage)$continuation.L$1;

               ResultKt.throwOnFailure($result);
               break;
            case 2:
               sourceAddress = (Address)$continuation.L$2;
               message = (SubscribeMessage)$continuation.L$1;

               ResultKt.throwOnFailure($result);
               freeSequenceNumber = $result;
               break label31;
            case 3:
               ResultKt.throwOnFailure($result);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         sourceAddress = this.getAddress();
         SequenceNumberStore sequenceNumberStore = this.sequenceNumberStore;
         Address destination = message.getDestination();
         $continuation.L$0 = this;
         $continuation.L$1 = message;
         $continuation.L$2 = sourceAddress;
         $continuation.label = 2;
         freeSequenceNumber = sequenceNumberStore.getFreeSequenceNumber(destination, $continuation);
         if (freeSequenceNumber == coroutineSuspended) {
            return coroutineSuspended;
         }
      }

      byte sequenceNumber = KotlinBruecke.UByte_constructor$impl((byte)((Number)freeSequenceNumber).intValue());
      SubscribeMessage subscribeMessage = SubscribeMessage.copy$Zo7BePA$default(message, null, (byte)sequenceNumber, sourceAddress, 1, null);
      Directed directedMessage = subscribeMessage;
      $continuation.L$0 = null;
      $continuation.L$1 = null;
      $continuation.L$2 = null;
      $continuation.label = 3;
      return this.routeMessageToDestination(directedMessage, $continuation) == coroutineSuspended ? coroutineSuspended : Unit.INSTANCE;
   }

   private final Object handleSubscribeResponse(SubscribeResponseMessage message, Continuation<? super Unit> $completion) {
      return this.sequenceNumberStore.releaseSequenceNumber(message.getSource(), message.getSequenceNumber$w2LRezQ() & 255, $completion);
   }

   private final Object removeSubscription(UnSubscribeMessage message, Continuation<? super Unit> $completion) {
      AppBrokerImpl.removeSubscription$1 $continuation;
      label43: {
         if ($completion instanceof AppBrokerImpl.removeSubscription$1) {
            $continuation = (AppBrokerImpl.removeSubscription$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label43;
            }
         }

         $continuation = new AppBrokerImpl.removeSubscription$1(this, $completion);
      }

      Address sourceAddress;
      Object coroutineSuspended;
      Object freeSequenceNumber;
      label46: {
         Object $result = $continuation.result;
         coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch ($continuation.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               this.getSubscriptionsForDataPoint(message.getDestination()).remove(message.getSource());
               Directed responseMessage = message.createResponse(ResponseMessageStatusCode.SUCCESS);
               $continuation.L$0 = this;
               $continuation.L$1 = message;
               $continuation.label = 1;
               if (this.routeMessageToDestination(responseMessage, $continuation) == coroutineSuspended) {
                  return coroutineSuspended;
               }
               break;
            case 1:
               message = (UnSubscribeMessage)$continuation.L$1;

               ResultKt.throwOnFailure($result);
               break;
            case 2:
               sourceAddress = (Address)$continuation.L$2;
               message = (UnSubscribeMessage)$continuation.L$1;

               ResultKt.throwOnFailure($result);
               freeSequenceNumber = $result;
               break label46;
            case 3:
               ResultKt.throwOnFailure($result);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         if (!this.getSubscriptionsForDataPoint(message.getDestination()).isEmpty()) {
            this.log
               .v(
                  this.tag,
                  "NOT removing upstream subscription for address: "
                     + KotlinBruecke.UShort_toString$impl(message.getDestination().build$Mh2AYeg())
                     + " as we still have other subscriptions for it"
               );
            return Unit.INSTANCE;
         }

         sourceAddress = this.getAddress();
         SequenceNumberStore sequenceNumberStore = this.sequenceNumberStore;
         Address destination = message.getDestination();
         $continuation.L$0 = this;
         $continuation.L$1 = message;
         $continuation.L$2 = sourceAddress;
         $continuation.label = 2;
         freeSequenceNumber = sequenceNumberStore.getFreeSequenceNumber(destination, $continuation);
         if (freeSequenceNumber == coroutineSuspended) {
            return coroutineSuspended;
         }
      }

      byte sequenceNumber = KotlinBruecke.UByte_constructor$impl((byte)((Number)freeSequenceNumber).intValue());
      UnSubscribeMessage unSubscribeMessage = UnSubscribeMessage.copy$Zo7BePA$default(message, null, (byte)sequenceNumber, sourceAddress, 1, null);
      Directed directedMessage = unSubscribeMessage;
      $continuation.L$0 = null;
      $continuation.L$1 = null;
      $continuation.L$2 = null;
      $continuation.label = 3;
      return this.routeMessageToDestination(directedMessage, $continuation) == coroutineSuspended ? coroutineSuspended : Unit.INSTANCE;
   }

   private final Object handleUnSubscribeResponse(UnSubscribeResponseMessage message, Continuation<? super Unit> $completion) {
      return this.sequenceNumberStore.releaseSequenceNumber(message.getSource(), message.getSequenceNumber$w2LRezQ() & 255, $completion);
   }

   private final Set<Address> getSubscriptionsForDataPoint(Address destination) {
      Map $this$getOrPut$iv = this.subscriptions;
      Object value$iv = $this$getOrPut$iv.get(destination);
      Set<Address> subscriptionsForDataPoint;
      if (value$iv == null) {
         subscriptionsForDataPoint = ConcurrentHashMap.newKeySet();
         Intrinsics.checkNotNullExpressionValue(subscriptionsForDataPoint, "newKeySet()");
         Object answer$iv = subscriptionsForDataPoint;
         $this$getOrPut$iv.put(destination, answer$iv);
         subscriptionsForDataPoint = (Set)answer$iv;
      } else {
         subscriptionsForDataPoint = (Set)value$iv;
      }

      return subscriptionsForDataPoint;
   }

   private final Object routeMessageToDestination(Directed message, Continuation<? super Unit> $completion) {
      Iterable $this$firstOrNull$iv = this.gateways.entrySet();
      Iterable $this$mapTo$iv$iv = $this$firstOrNull$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$firstOrNull$iv, 10));

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Entry it = (Entry)item$iv$iv;
         Collection addresses = destination$iv$iv;
         addresses.add((Address)it.getKey());
      }

      $this$firstOrNull$iv = (Iterable & List)destination$iv$iv;
      $this$firstOrNull$iv = CollectionsKt.sortedWith($this$firstOrNull$iv, new AppBrokerImpl$routeMessageToDestination$$inlined$sortedByDescending$1());
      Iterator iterator = $this$firstOrNull$iv.iterator();

      Address matchingGatewayAddress;
      while (true) {
         if (iterator.hasNext()) {
            Object element$iv = iterator.next();
            Address gatewayAddress = (Address)element$iv;
            if (KotlinBruecke.UShort_constructor$impl((short)(message.getDestination().build$Mh2AYeg() & gatewayAddress.build$Mh2AYeg()))
               != gatewayAddress.build$Mh2AYeg()) {
               continue;
            }

            matchingGatewayAddress = (Address)element$iv;
            break;
         }

         matchingGatewayAddress = null;
         break;
      }

      matchingGatewayAddress = matchingGatewayAddress;
      if (matchingGatewayAddress == null) {
         matchingGatewayAddress = this.defaultGateway;
      }

      Address nextHopAddress = matchingGatewayAddress;
      this.log.v(this.tag, "Routing " + message.toString(this.log.getLogSensitiveInformation()) + " to " + this.getGatewayName(nextHopAddress));
      Gateway gateway = this.gateways.get(nextHopAddress);
      if (gateway != null) {
         Object result = gateway.handleMessageFromBroker(message, $completion);
         return result == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
      } else {
         return Unit.INSTANCE;
      }
   }

   private final String getGatewayName(Address address) {
      Gateway gateway = this.gateways.get(address);
      if (gateway != null) {
         Class gatewayClass = gateway.getClass();
         if (gatewayClass != null) {
            return gatewayClass.getSimpleName();
         }
      }

      return null;
   }

   public static final Object access$createSubscription(AppBrokerImpl $this, SubscribeMessage message, Continuation $completion) {
      return $this.createSubscription(message, $completion);
   }

   public static final Object access$handleSubscribeResponse(AppBrokerImpl $this, SubscribeResponseMessage message, Continuation $completion) {
      return $this.handleSubscribeResponse(message, $completion);
   }

   public static final Object access$removeSubscription(AppBrokerImpl $this, UnSubscribeMessage message, Continuation $completion) {
      return $this.removeSubscription(message, $completion);
   }

   public static final Object access$handleUnSubscribeResponse(AppBrokerImpl $this, UnSubscribeResponseMessage message, Continuation $completion) {
      return $this.handleUnSubscribeResponse(message, $completion);
   }

   public static final Object access$routeMessageToDestination(AppBrokerImpl $this, Directed message, Continuation $completion) {
      return $this.routeMessageToDestination(message, $completion);
   }

   @DebugMetadata(
      f = "Broker.kt",
      l = {74, 79, 81},
      i = {0, 0, 1, 1},
      s = {"L$0", "L$1", "L$0", "L$1"},
      n = {"this", "message", "this", "message"},
      m = "createSubscription",
      c = "com.bosch.ebike.messagebus.AppBrokerImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class createSubscription$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object L$2;
      Object result;
      final AppBrokerImpl this$0;
      int label;

      createSubscription$1(AppBrokerImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return AppBrokerImpl.access$createSubscription(this.this$0, null, this);
      }
   }

   @DebugMetadata(
      f = "Broker.kt",
      l = {60, 61, 62, 63, 65, 67},
      i = {4, 4},
      s = {"L$0", "L$1"},
      n = {"this", "message"},
      m = "handleMessageFromGateway",
      c = "com.bosch.ebike.messagebus.AppBrokerImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class handleMessageFromGateway$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object L$2;
      Object result;
      final AppBrokerImpl this$0;
      int label;

      handleMessageFromGateway$1(AppBrokerImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.handleMessageFromGateway(null, this);
      }
   }

   @DebugMetadata(
      f = "Broker.kt",
      l = {91, 97, 99},
      i = {0, 0, 1, 1},
      s = {"L$0", "L$1", "L$0", "L$1"},
      n = {"this", "message", "this", "message"},
      m = "removeSubscription",
      c = "com.bosch.ebike.messagebus.AppBrokerImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class removeSubscription$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object L$2;
      Object result;
      final AppBrokerImpl this$0;
      int label;

      removeSubscription$1(AppBrokerImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return AppBrokerImpl.access$removeSubscription(this.this$0, null, this);
      }
   }
}
