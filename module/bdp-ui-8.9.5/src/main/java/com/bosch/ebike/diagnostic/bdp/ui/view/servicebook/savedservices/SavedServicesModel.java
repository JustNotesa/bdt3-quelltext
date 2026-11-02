package com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.savedservices;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.IsLoggedIn;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.DeactivatedServiceBookEntries;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookAddress.DataPoints.DeactivatedEntriesOfCurrentBike;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService;
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission;
import com.google.inject.Inject;
import java.time.OffsetDateTime;
import java.time.format.FormatStyle;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/servicebook/savedservices/SavedServicesModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/BdModel;",
         "permissionsService",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/api/PermissionsService;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "formatter",
         "Lcom/bosch/ebike/diagnostic/base/ui/style/BdFormatter;",
         "(Lcom/bosch/ebike/diagnostic/feature/permissions/api/PermissionsService;Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lcom/bosch/ebike/diagnostic/base/ui/style/BdFormatter;)V",
         "deactivatedServiceBookEntriesNextDeletionDate",
         "Ljavafx/beans/property/ObjectProperty;",
         "Ljavafx/beans/binding/StringBinding;",
         "getDeactivatedServiceBookEntriesNextDeletionDate",
         "()Ljavafx/beans/property/ObjectProperty;",
         "isLoggedIn",
         "Ljavafx/beans/property/BooleanProperty;",
         "()Ljavafx/beans/property/BooleanProperty;",
         "mayDeleteServiceBookEntry",
         "getMayDeleteServiceBookEntry",
         "startSubscriptions",
         "",
         "bdp-ui"
   }
)
public final class SavedServicesModel extends BdModel {
   @NotNull
   private final PermissionsService permissionsService;
   @NotNull
   private final Bus bus;
   @NotNull
   private final BdFormatter formatter;
   @NotNull
   private final BooleanProperty mayDeleteServiceBookEntry;
   @NotNull
   private final BooleanProperty isLoggedIn;
   @NotNull
   private final ObjectProperty<StringBinding> deactivatedServiceBookEntriesNextDeletionDate;

   @Inject
   private SavedServicesModel(PermissionsService permissionsService, Bus bus, BdFormatter formatter) {
      this.permissionsService = permissionsService;
      this.bus = bus;
      this.formatter = formatter;
      this.mayDeleteServiceBookEntry = new SimpleBooleanProperty(true);
      this.isLoggedIn = new SimpleBooleanProperty(true);
      this.deactivatedServiceBookEntriesNextDeletionDate = new SimpleObjectProperty<>();
   }

   @NotNull
   public final BooleanProperty getMayDeleteServiceBookEntry() {
      return this.mayDeleteServiceBookEntry;
   }

   @NotNull
   public final BooleanProperty isLoggedIn() {
      return this.isLoggedIn;
   }

   @NotNull
   public final ObjectProperty<StringBinding> getDeactivatedServiceBookEntriesNextDeletionDate() {
      return this.deactivatedServiceBookEntriesNextDeletionDate;
   }

   @Override
   public void startSubscriptions() {
      super.startSubscriptions();
      this.mayDeleteServiceBookEntry.setValue(true);
      FlowKt.launchIn(
         FlowKt.onEach(
            this.permissionsService.hasPermission(Permission.SERVICE_DIGITAL_SERVICE_BOOK_DELETE), new SavedServicesModel.startSubscriptions$1(this, null)
         ),
         CoroutineScopeKt.plus(this.getScope(), this.getJavaFx())
      );
      FlowKt.launchIn(
         FlowKt.onEach(BusFlowKt.busFlow(this.bus, IsLoggedIn.INSTANCE), new SavedServicesModel.startSubscriptions$2(this, null)),
         CoroutineScopeKt.plus(this.getScope(), this.getJavaFx())
      );
      FlowKt.launchIn(
         FlowKt.onEach(BusFlowKt.busFlow(this.bus, DeactivatedEntriesOfCurrentBike.INSTANCE), new SavedServicesModel.startSubscriptions$3(this, null)),
         CoroutineScopeKt.plus(this.getScope(), this.getJavaFx())
      );
   }

   public static final BdFormatter access$getFormatter$p(SavedServicesModel $this) {
      return $this.formatter;
   }

   @DebugMetadata(
      f = "SavedServicesModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.savedservices.SavedServicesModel$startSubscriptions$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class startSubscriptions$1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      boolean Z$0;
      final SavedServicesModel this$0;

      startSubscriptions$1(SavedServicesModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean it = this.Z$0;
               this.this$0.getMayDeleteServiceBookEntry().setValue(Boxing.boxBoolean(it));
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         SavedServicesModel.startSubscriptions$1 continuation = new SavedServicesModel.startSubscriptions$1(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((SavedServicesModel.startSubscriptions$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      public final Object invoke(Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return this.invoke(p1.booleanValue(), p2);
      }
   }

   @DebugMetadata(
      f = "SavedServicesModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.savedservices.SavedServicesModel$startSubscriptions$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class startSubscriptions$2 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final SavedServicesModel this$0;

      startSubscriptions$2(SavedServicesModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Boolean it = (Boolean)this.L$0;
               this.this$0.isLoggedIn().setValue(it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         SavedServicesModel.startSubscriptions$2 continuation = new SavedServicesModel.startSubscriptions$2(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((SavedServicesModel.startSubscriptions$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "SavedServicesModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.savedservices.SavedServicesModel$startSubscriptions$3"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/DeactivatedServiceBookEntries;"}
   )
   static final class startSubscriptions$3 extends SuspendLambda implements Function2<DeactivatedServiceBookEntries, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final SavedServicesModel this$0;

      startSubscriptions$3(SavedServicesModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ObjectProperty nextDeletionDateProperty;
               StringBinding nextDeletionDateBinding;
               label21: {
                  ResultKt.throwOnFailure($result);
                  DeactivatedServiceBookEntries it = (DeactivatedServiceBookEntries)this.L$0;
                  nextDeletionDateProperty = this.this$0.getDeactivatedServiceBookEntriesNextDeletionDate();
                  if (it != null && it.getNumber() != null) {
                     Integer number = it.getNumber();
                     Intrinsics.checkNotNull(number);
                     if (0 < number) {
                        if (it.getNextDeletionTime() != null) {
                           BdFormatter formatter = SavedServicesModel.access$getFormatter$p(this.this$0);
                           OffsetDateTime nextDeletionTime = it.getNextDeletionTime();
                           Intrinsics.checkNotNull(nextDeletionTime);
                           nextDeletionDateBinding = formatter.localizeDate(nextDeletionTime.toZonedDateTime(), FormatStyle.MEDIUM);
                        } else {
                           nextDeletionDateBinding = Bindings.createStringBinding(SavedServicesModel.startSubscriptions$3::invokeSuspend$lambda$0);
                        }
                        break label21;
                     }
                  }

                  nextDeletionDateBinding = (StringBinding)null;
               }

               nextDeletionDateProperty.set(nextDeletionDateBinding);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         SavedServicesModel.startSubscriptions$3 continuation = new SavedServicesModel.startSubscriptions$3(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable DeactivatedServiceBookEntries p1, @Nullable Continuation<? super Unit> p2) {
         return ((SavedServicesModel.startSubscriptions$3)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      private static final String invokeSuspend$lambda$0() {
         return "?";
      }
   }
}
