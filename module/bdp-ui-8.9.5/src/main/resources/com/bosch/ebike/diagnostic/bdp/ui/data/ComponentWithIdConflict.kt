/*
 *  Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 *  This source code is copyright protected and proprietary
 *  to Robert Bosch GmbH. Only those rights that have been
 *  explicitly granted to you by Robert Bosch GmbH in written
 *  form may be exercised. All other rights remain with
 *  Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.view.idconflict

import javafx.scene.image.Image
import java.util.UUID

class ComponentWithIdConflict(val componentImage: Image?, val componentName: String?, val oldBikeId:UUID?, val newBikeId: UUID?)