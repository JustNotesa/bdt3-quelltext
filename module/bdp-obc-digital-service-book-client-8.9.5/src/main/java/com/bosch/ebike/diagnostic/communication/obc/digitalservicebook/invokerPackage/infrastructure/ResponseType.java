package com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.invokerPackage.infrastructure;

import kotlin.Metadata;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007\u00a8\u0006\b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/invokerPackage/infrastructure/ResponseType;",
         "",
         "(Ljava/lang/String;I)V",
         "Success",
         "Informational",
         "Redirection",
         "ClientError",
         "ServerError",
         "bdp-obc-digital-service-book-client"
   }
)
public enum ResponseType {
   Success,
   Informational,
   Redirection,
   ClientError,
   ServerError;

   private static final ResponseType[] $VALUES = $values();

   private static final ResponseType[] $values() {
      return new ResponseType[]{Success, Informational, Redirection, ClientError, ServerError};
   }
}
