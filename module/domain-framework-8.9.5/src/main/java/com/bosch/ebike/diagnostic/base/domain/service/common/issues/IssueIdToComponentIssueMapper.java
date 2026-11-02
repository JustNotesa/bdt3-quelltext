package com.bosch.ebike.diagnostic.base.domain.service.common.issues;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BctIssue;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BctIssueMetaData;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J;\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\f\"\u00020\u0001\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\r\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b\u0019\u00a8\u0006\u0010",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/service/common/issues/IssueIdToComponentIssueMapper;",
         "",
         "issueDetailsProvider",
         "Lcom/bosch/ebike/diagnostic/base/domain/service/common/issues/IssueDetailsProvider;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/service/common/issues/IssueDetailsProvider;)V",
         "map",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/BctIssue;",
         "issueId",
         "Lkotlin/UInt;",
         "occurrenceCounter",
         "Lkotlin/UShort;",
         "arguments",
         "",
         "map-VpqY9s0",
         "(IS[Ljava/lang/Object;)Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/BctIssue;",
         "Companion",
         "domain-framework"
   }
)
public final class IssueIdToComponentIssueMapper {
   @NotNull
   public static final IssueIdToComponentIssueMapper.Companion Companion = new IssueIdToComponentIssueMapper.Companion(null);
   @NotNull
   private final IssueDetailsProvider issueDetailsProvider;
   @JvmField
   @NotNull
   public static final Logger LOGGER;

   @Inject
   public IssueIdToComponentIssueMapper(@NotNull IssueDetailsProvider issueDetailsProvider) {
      super();
      Intrinsics.checkNotNullParameter(issueDetailsProvider, "issueDetailsProvider");
      this.issueDetailsProvider = issueDetailsProvider;
   }

   @Nullable
   public final BctIssue map$VpqY9s0(int issueId, short occurrenceCounter, @NotNull Object... arguments) {
      Intrinsics.checkNotNullParameter(arguments, "arguments");

      BctIssue id;
      try {
         String issueIdHex = KotlinBruecke.UStringsKt_toString$V7xB4Y4(issueId, 16).toUpperCase(Locale.ROOT);
         Intrinsics.checkNotNullExpressionValue(issueIdHex, "this as java.lang.String).toUpperCase(Locale.ROOT)");
         String idx = issueIdHex;
         BctIssueMetaData metaData = new BctIssueMetaData(idx, occurrenceCounter & 65535, arguments);
         id = this.issueDetailsProvider.createBctIssue(metaData);
      } catch (UnsupportedOperationException e) {
         LOGGER.warn("Missing rights to access issue, will skip it.", e);
         id = (BctIssue)null;
      }

      return id;
   }

   public static BctIssue map$VpqY9s0$default(IssueIdToComponentIssueMapper this$0, int issueId, short occurrenceCounter, Object[] arguments, int mask, Object marker) {
      if ((mask & 2) != 0) {
         occurrenceCounter = 1;
      }

      return this$0.map$VpqY9s0(issueId, occurrenceCounter, arguments);
   }

   static {
      Logger logger = LoggerFactory.getLogger(IssueIdToComponentIssueMapper.class);
      Intrinsics.checkNotNullExpressionValue(logger, "getLogger(IssueIdToCompo\u2026tIssueMapper::class.java)");
      LOGGER = logger;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/service/common/issues/IssueIdToComponentIssueMapper$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "domain-framework"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
