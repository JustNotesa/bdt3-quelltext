/*
 * Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 * This source code is copyright protected and proprietary
 * to Robert Bosch GmbH. Only those rights that have been
 * explicitly granted to you by Robert Bosch GmbH in written
 * form may be exercised. All other rights remain with
 * Robert Bosch GmbH.
 */

package com.bosch.ebike.diagnostic.bdp.ui.popup.assistmode.bes2

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel
import com.bosch.ebike.diagnostic.base.ui.control.BdText
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCallout
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView
import com.bosch.ebike.diagnostic.base.ui.control.table.BdTable
import com.bosch.ebike.diagnostic.base.ui.control.table.BdTableColumnPrefWidthManager
import com.bosch.ebike.diagnostic.bdp.ui.popup.assistmode.AssistModeAction
import javafx.beans.binding.StringExpression
import javafx.collections.ListChangeListener
import javafx.fxml.FXML
import javafx.scene.control.TableColumn
import javafx.scene.input.MouseEvent

class Bes2AssistModeTransferSummaryView: BdView<Bes2AssistModeTransferSummaryViewModel>() {

  @FXML
  private lateinit var txtTitle: BdText

  @FXML
  private lateinit var icoClose: BdIconView

  @FXML
  private lateinit var tblModes: BdTable<Bes2AssistModeTransfer>

  @FXML
  private lateinit var calInfo: BdCallout

  @FXML
  private lateinit var btnCancel: BdButton

  @FXML
  private lateinit var btnStartTransfer: BdButton

  private val columnOne = TableColumn<Bes2AssistModeTransfer, String>()
  private val columnTwo = TableColumn<Bes2AssistModeTransfer, String>()
  private val columnThree = TableColumn<Bes2AssistModeTransfer, String>()

  private var columnPrefWidthManager: BdTableColumnPrefWidthManager<Bes2AssistModeTransfer>? = null


  override fun doInitialize() {
    columnPrefWidthManager = BdTableColumnPrefWidthManager(tblModes)
    viewModel.btnCancelProperty.assign(btnCancel)
    viewModel.btnStartTransferProperty.assign(btnStartTransfer)
    icoClose.addEventHandler(MouseEvent.MOUSE_CLICKED) {
      viewModel.btnCancelProperty.getOnAction().handle(null)
    }
    txtTitle.textProperty().bind(viewModel.titleTextBinding())
    viewModel.calInfoProperty.assign(calInfo)
    calInfo.labelTextProperty().bind(viewModel.infoText())
    initTable()
  }

  private fun initTable() {
    initializeLabelColumn(columnOne, viewModel.firstColumTitle(), 1)
    initializeLabelColumn(columnTwo, viewModel.secondColumnTitle(), 1)
    initializeLabelColumn(columnThree, viewModel.thirdColumnTitle(), 3)
    columnOne.setCellValueFactory { cellData: TableColumn.CellDataFeatures<Bes2AssistModeTransfer, String?> ->
      if (AssistModeAction.INSTALL == cellData.value.mode) viewModel.actionInstallText() else viewModel.actionDeinstallText()
    }
    columnTwo.setCellValueFactory { cellData: TableColumn.CellDataFeatures<Bes2AssistModeTransfer, String?> ->
      cellData.value.applicationName
    }
    columnThree.setCellValueFactory { cellData: TableColumn.CellDataFeatures<Bes2AssistModeTransfer, String?> ->
      cellData.value.description
    }
    listOf(
      columnOne,
      columnTwo,
      columnThree,
    ).forEach {
      tblModes.columns.add(it)
      it.isResizable = false
    }
    tblModes.setItems(viewModel.assistModeTransferList)
    viewModel.assistModeTransferList.addListener(ListChangeListener<Bes2AssistModeTransfer> { tblModes.refreshLater() })
    tblModes.disableSelection = true
    tblModes.autoRowHeight = true
    tblModes.maxHeight = 320.0
    tblModes.minHeight = 320.0
  }

  private fun initializeLabelColumn(column: TableColumn<Bes2AssistModeTransfer, String>,
    columnHeaderStringExpression: StringExpression, maxLines: Int) {
    BdTable.getHeaderLabel(column).textProperty().bind(columnHeaderStringExpression)
    column.cellFactory = BdTable.createLabelCellFactory { label: BdLabel ->
      label.preferNoEllipsis = true
      label.preferNoWordSplit = false
      label.maxLines = maxLines
    }
    column.isReorderable = false
    column.isSortable = false
    column.minWidthProperty().bind(tblModes.evaluatedColumnMinWidthProperty(column))
    val columnPrefWidthProperty = tblModes.evaluatedColumnPrefWidthProperty(column)
    columnPrefWidthManager!!.setTargetPrefWidthProperty(column, columnPrefWidthProperty)
    column.maxWidthProperty().bind(columnPrefWidthProperty)
  }

}