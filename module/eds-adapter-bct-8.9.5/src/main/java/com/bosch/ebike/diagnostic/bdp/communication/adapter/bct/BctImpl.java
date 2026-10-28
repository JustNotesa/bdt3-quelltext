package com.bosch.ebike.diagnostic.bdp.communication.adapter.bct;

import com.bosch.ebike.diagnostic.base.domain.framework.util.threading.Sleeper;
import com.bosch.ebike.diagnostic.base.domain.service.common.issues.IssueIdToComponentIssueMapper;
import com.bosch.ebike.diagnostic.communication.bct.bes3.Bes3BctProtocol;
import com.bosch.ebike.diagnostic.communication.bct.bes3.connectionstate.Bes3BctConnectionState;
import com.bosch.ebike.diagnostic.communication.bct.bes3.connectionstate.Bes3BctConnectionStateListener;
import com.bosch.ebike.diagnostic.communication.bct.bes3.connectionstate.Bes3BctConnectionStateProvider;
import com.bosch.ebike.diagnostic.domain.bct.api.adapter.BctConnectionState;
import com.bosch.ebike.diagnostic.domain.bct.api.adapter.BctConnectionStateListener;
import com.bosch.ebike.diagnostic.domain.bct.api.adapter.BctConnectionStateProvider;
import com.google.inject.Inject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ExperimentalStdlibApi;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0010H\u0016J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0012H\u0016J\b\u0010\u0018\u001a\u00020\u0012H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/bct/BctImpl;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/adapter/BctConnectionStateProvider;",
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/connectionstate/Bes3BctConnectionStateListener;",
         "bctConnectionStateProvider",
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/connectionstate/Bes3BctConnectionStateProvider;",
         "issueIdToComponentIssueMapper",
         "Lcom/bosch/ebike/diagnostic/base/domain/service/common/issues/IssueIdToComponentIssueMapper;",
         "sleeper",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/util/threading/Sleeper;",
         "(Lcom/bosch/ebike/diagnostic/communication/bct/bes3/connectionstate/Bes3BctConnectionStateProvider;Lcom/bosch/ebike/diagnostic/base/domain/service/common/issues/IssueIdToComponentIssueMapper;Lcom/bosch/ebike/diagnostic/base/domain/framework/util/threading/Sleeper;)V",
         "bes3BctAdapters",
         "",
         "",
         "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/bct/Bes3BctAdapter;",
         "connectionStateListener",
         "",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/adapter/BctConnectionStateListener;",
         "addBctConnectionStateListener",
         "",
         "bctConnectionStateListener",
         "bctConnectionStateChanged",
         "bctConnectionState",
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/connectionstate/Bes3BctConnectionState;",
         "doInit",
         "shutdown",
         "eds-adapter-bct"
   }
)
@ExperimentalUnsignedTypes
@ExperimentalStdlibApi
public final class BctImpl implements BctConnectionStateProvider, Bes3BctConnectionStateListener {
   @NotNull
   private final Bes3BctConnectionStateProvider bctConnectionStateProvider;
   @NotNull
   private final IssueIdToComponentIssueMapper issueIdToComponentIssueMapper;
   @NotNull
   private final Sleeper sleeper;
   @NotNull
   private final Map<String, Bes3BctAdapter> bes3BctAdapters;
   @NotNull
   private final List<BctConnectionStateListener> connectionStateListener;

   @Inject
   public BctImpl(
      @NotNull Bes3BctConnectionStateProvider bctConnectionStateProvider,
      @NotNull IssueIdToComponentIssueMapper issueIdToComponentIssueMapper,
      @NotNull Sleeper sleeper
   ) {
      super();
      Intrinsics.checkNotNullParameter(bctConnectionStateProvider, "bctConnectionStateProvider");
      Intrinsics.checkNotNullParameter(issueIdToComponentIssueMapper, "issueIdToComponentIssueMapper");
      Intrinsics.checkNotNullParameter(sleeper, "sleeper");
      this.bctConnectionStateProvider = bctConnectionStateProvider;
      this.issueIdToComponentIssueMapper = issueIdToComponentIssueMapper;
      this.sleeper = sleeper;
      this.bes3BctAdapters = new LinkedHashMap<>();
      this.connectionStateListener = new ArrayList<>();
      this.bctConnectionStateProvider.addBctConnectionStateListener(this);
   }

   @Override
   public void addBctConnectionStateListener(@NotNull BctConnectionStateListener bctConnectionStateListener) {
      Intrinsics.checkNotNullParameter(bctConnectionStateListener, "bctConnectionStateListener");
      this.connectionStateListener.add(bctConnectionStateListener);
   }

   @Override
   public void doInit() {
      this.bctConnectionStateProvider.init();
   }

   @Override
   public void shutdown() {
      this.bctConnectionStateProvider.shutdown();
   }

   @Override
   public void bctConnectionStateChanged(@NotNull Bes3BctConnectionState bctConnectionState) {
      Intrinsics.checkNotNullParameter(bctConnectionState, "bctConnectionState");
      Bes3BctAdapter bes3Adapter = null;
      if (bctConnectionState.getConnected()) {
         bes3Adapter = new Bes3BctAdapter(
            new Bes3BctProtocol(bctConnectionState.getSimpleProtocolTransport()), this.issueIdToComponentIssueMapper, this.sleeper
         );
         this.bes3BctAdapters.put(bctConnectionState.getDevicePath(), bes3Adapter);
      } else {
         Object var10000 = this.bes3BctAdapters.remove(bctConnectionState.getDevicePath());
         Intrinsics.checkNotNull(var10000);
         bes3Adapter = (Bes3BctAdapter)var10000;
      }

      Iterable $this$forEach$iv = this.connectionStateListener;
      int $i$f$forEach = 0;

      for (Object element$iv : $this$forEach$iv) {
         BctConnectionStateListener it = (BctConnectionStateListener)element$iv;
         int $i$a$$forEach$BctImpl$bctConnectionStateChanged$1 = 0;
         it.bctConnectionStateChanged(new BctConnectionState(bctConnectionState.getConnected(), bes3Adapter));
      }
   }
}
