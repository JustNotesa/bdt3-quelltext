/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.bct.control.problem.bct

import com.bosch.ebike.diagnostic.bdp.ui.common.control.problem.common.AbstractProblemViewModel
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement.BCT
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement.CAPACITY_TEST
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement.WINTER_STORAGE
import com.google.inject.Inject
import com.google.inject.Provider

/**
 * Simple aggregating provider lazy providing, i.e. mapping the given [BctDomain.BctDomainElement] into the
 * corresponding [AbstractProblemViewModel], thus instantiating it only when needed.
 */
class ProblemViewModelLazyProvider @Inject constructor(
  private val bctProblemViewModelProvider: Provider<BctProblemViewModel>,
  private val bctActionProblemViewModelProvider: Provider<BctActionProblemViewModel>):
  (BctDomain.BctDomainElement) -> AbstractProblemViewModel {

  override fun invoke(bctDomainElement: BctDomain.BctDomainElement): AbstractProblemViewModel {
    return when (bctDomainElement) {
      BCT -> bctProblemViewModelProvider.get();
      CAPACITY_TEST, WINTER_STORAGE -> bctActionProblemViewModelProvider.get();
      else -> throw UnsupportedOperationException("No such ProblemViewModel: $bctDomainElement")
    }
  }
}