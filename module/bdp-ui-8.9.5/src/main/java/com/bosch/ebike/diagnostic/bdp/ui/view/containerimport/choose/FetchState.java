package com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.choose;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import java.util.List;

public sealed interface FetchState<T> permits FetchState.Fetching, FetchState.FetchError, FetchState.FetchResult {
   static <T> FetchState<T> fetching() {
      return (FetchState<T>)FetchState.Fetching.INSTANCE;
   }

   record FetchError<T>(ErrorResult error) implements FetchState<T> {
   }

   record FetchResult<T>(List<T> result) implements FetchState<T> {
   }

   final class Fetching<T> implements FetchState<T> {
      private static final FetchState<Object> INSTANCE = new FetchState.Fetching<>();
   }
}
