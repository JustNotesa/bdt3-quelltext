/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 *  This source code is copyright protected and proprietary
 *  to Robert Bosch GmbH. Only those rights that have been
 *  explicitly granted to you by Robert Bosch GmbH in written
 *  form may be exercised. All other rights remain with
 *  Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.serviceinspection

import com.bosch.ebike.diagnostic.data.serviceinspection.InspectionCategory
import com.bosch.ebike.diagnostic.feature.serviceinspection.data.BikeIdentifier

data class BikeInspectionCategories(val inspectionCategories: List<InspectionCategory>,
  val bikeIdentifier: BikeIdentifier)