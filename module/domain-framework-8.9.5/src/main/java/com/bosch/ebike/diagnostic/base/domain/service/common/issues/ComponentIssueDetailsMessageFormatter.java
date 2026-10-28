package com.bosch.ebike.diagnostic.base.domain.service.common.issues;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.ComponentIssueDetails;
import java.text.MessageFormat;
import java.util.Locale;
import java.util.function.UnaryOperator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\u0002\u0010\bJ\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002H\u0016R\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/service/common/issues/ComponentIssueDetailsMessageFormatter;",
         "Ljava/util/function/UnaryOperator;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/ComponentIssueDetails;",
         "locale",
         "Ljava/util/Locale;",
         "issueArguments",
         "",
         "",
         "(Ljava/util/Locale;[Ljava/lang/Object;)V",
         "[Ljava/lang/Object;",
         "apply",
         "issueDetails",
         "domain-framework"
   }
)
public final class ComponentIssueDetailsMessageFormatter implements UnaryOperator<ComponentIssueDetails> {
   @NotNull
   private final Locale locale;
   @NotNull
   private final Object[] issueArguments;

   public ComponentIssueDetailsMessageFormatter(@NotNull Locale locale, @NotNull Object[] issueArguments) {
      super();
      Intrinsics.checkNotNullParameter(locale, "locale");
      Intrinsics.checkNotNullParameter(issueArguments, "issueArguments");
      this.locale = locale;
      this.issueArguments = issueArguments;
   }

   @NotNull
   public ComponentIssueDetails apply(@NotNull ComponentIssueDetails issueDetails) {
      Intrinsics.checkNotNullParameter(issueDetails, "issueDetails");
      if (this.issueArguments.length == 0) {
         return issueDetails;
      }

      ComponentIssueDetails formattedIssueDetails = new ComponentIssueDetails();
      formattedIssueDetails.setSeverity(issueDetails.getSeverity());
      formattedIssueDetails.setIsAllowedToDelete(issueDetails.getIsAllowedToDelete());
      formattedIssueDetails.setName(new MessageFormat(issueDetails.getName(), this.locale).format(this.issueArguments));
      formattedIssueDetails.setDescription(new MessageFormat(issueDetails.getDescription(), this.locale).format(this.issueArguments));
      formattedIssueDetails.setMeasures(new MessageFormat(issueDetails.getMeasures(), this.locale).format(this.issueArguments));
      return formattedIssueDetails;
   }
}
