/*
 * Copyright 2022 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle
import com.bosch.ebike.diagnostic.base.ui.i18n.ImageProperties
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties
import com.bosch.ebike.diagnostic.bdp.ui.common.service.AbstractUiService
import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration
import com.bosch.ebike.diagnostic.service.GenerationService
import com.google.inject.Inject
import com.google.inject.Singleton
import javafx.beans.binding.StringBinding
import javafx.beans.property.ReadOnlyObjectProperty
import javafx.beans.property.ReadOnlyStringProperty
import javafx.beans.property.SimpleObjectProperty
import javafx.beans.property.SimpleStringProperty
import javafx.scene.image.Image
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Singleton
class SystemGenerationBrandingService @Inject constructor(
  private val bikeGenerationService: GenerationService,
  private val propertiesFactory: BdPropertiesFactory,
): AbstractUiService(listOf(bikeGenerationService)) {

  private lateinit var systemHeadingTexts: SystemHeadingTexts
  private lateinit var productImages: SystemImages
  private val _systemHeading = SimpleStringProperty()
  private val _systemImage = SimpleObjectProperty<Image?>()


  val systemHeadingProperty
    get() = _systemHeading as ReadOnlyStringProperty

  val systemImageProperty
    get() = _systemImage as ReadOnlyObjectProperty<Image?>

  override fun doInit() {
    systemHeadingTexts = propertiesFactory.create(SystemHeadingTexts::class.java)
    productImages = propertiesFactory.create(SystemImages::class.java)

    bikeGenerationService.generation.onEach { generation ->
      when (generation) {
        BikeGeneration.BES2 -> {
          withContext(javaFx) {
            _systemImage.set(Image(productImages.bes2System()))
            _systemHeading.bind(systemHeadingTexts.bes2System())
          }
        }

        BikeGeneration.BES3 -> {
          withContext(javaFx) {
            _systemImage.set(Image(productImages.smartSystem()))
            _systemHeading.bind(systemHeadingTexts.smartSystem())
          }
        }

        else -> {
          scope.launch(javaFx) {
            _systemImage.set(null)
            _systemHeading.unbind()
            _systemHeading.set(null)
          }
        }
      }
    }.launchIn(scope)
  }

  @Bundle(tag = "image", prefix = "ProductImage")
  interface SystemImages: ImageProperties {
    fun bes2System(): String
    fun smartSystem(): String
  }

  @Bundle(tag = "diagnostic", prefix = "SystemHeading")
  interface SystemHeadingTexts: TextProperties {
    fun smartSystem(): StringBinding
    fun bes2System(): StringBinding
  }
}