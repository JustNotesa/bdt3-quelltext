/***********************************************************************
 * A kind of precalculation to put the pagebreaks at the right position.
 * The view elements or rather their parts are allocated to pages.
 ***********************************************************************/
let currentPage = 0;
let lastSubheadlineHeight = 0;
let lastSubheadline = null;

function breakInPages(viewElement) {
    if (viewElement.type === ViewElement.TITLE) {
        allocateTitleToPages(viewElement);
    } else if (viewElement.type === SubElement.HALF_PAGE) {
        allocateHalfpageToPages(viewElement);
    } else if (viewElement.type === ViewElement.TABLE) {
        if (hasNested(viewElement)) {
            breakInPages(createHalfPageObject(viewElement));
            return;
        } else {
            if (!(viewElement.rows[0] && viewElement.rows[0].columns && viewElement.rows[0].columns.length > 0)) {
                lastSubheadlineHeight = 0;
                lastSubheadline = null;
                return;
            }
            allocateTablePages(viewElement);
        }
    } else if (viewElement.type === ViewElement.COMPONENT) {
        allocateComponentToPages(viewElement);
    } else if (viewElement.type === ViewElement.UPDATE_BLOCK) {
        allocateUpdateblockPages(viewElement);
    } else if (viewElement.type === ViewElement.STATISTICS) {
        allocateStatisticsToPages(viewElement);
    } else if (viewElement.type === ViewElement.INSPECTION_RESULT) {
        allocateInspectionresultToPages(viewElement);
    } else if (viewElement.type === ViewElement.TEST_PROTOCOL) {
        allocateTestProtocolToPages(viewElement);
    } else if (viewElement.type === ViewElement.TEXT_BLOCK) {
        allocateTextblockToPages(viewElement);
    } else if (viewElement.type === ViewElement.TEXT_NOTE) {
        allocateTextNoteToPages(viewElement);
    } else if (viewElement.type === ViewElement.SUPPORT_MODES) {
        allocateSupportModesToPages(viewElement);
    } else if (viewElement.type === ViewElement.CALLOUT) {
        allocateCalloutToPages(viewElement);
    } else if (viewElement.type === ViewElement.BATTERY_CHARGE || viewElement.type === ViewElement.BATTERY_CHARGE_TABLE) {
        allocateBatteryChargeToPages(viewElement);
    } else if (viewElement.type === ViewElement.COLORED_TEXT_ICON) {
        allocateColoredTextIconToPages(viewElement);
    } else if (viewElement.type === ViewElement.FLOW_APP) {
        allocateFooterToPages(viewElement);
    }
    lastViewElement = viewElement.type;
}

function newSimulatedPage() {
    currentPage++;
    pages[currentPage] = [];
    addNewPage();
}

function allocateTitleToPages(viewElement) {
    // always start a new page in case of title element
    if (currentYPosition !== marginTop + headerHeight + spaceBetweenViewElements) {
        newSimulatedPage();
    }
    pages[currentPage].push(viewElement);
    addTitle(viewElement);
    currentYPosition += spaceBetweenViewElements;
}

function cacheSubheadline(subheadline) {
    if (subheadline.image_left || subheadline.image_right) {
        lastSubheadlineHeight = subHeadlineHeightWithImg;
    } else {
        lastSubheadlineHeight = subHeadlineHeight;
    }
    lastSubheadline = subheadline;
}

function allocateSubheadlineToPages() {
    currentYPosition += lastSubheadlineHeight;
    pages[currentPage].push(lastSubheadline);
    lastSubheadlineHeight = 0;
    lastSubheadline = null;
}

function allocateHalfpageToPages(viewElement) {
    if (viewElement.rows.length <= 4) {
        let rowsHeight = 0;
        for (let i = 0; i < viewElement.rows.length; i++) {
            rowsHeight += getRowHeightNestedTable(viewElement.rows[i], i);
        }
        rowsHeight += (viewElement.rows.length - 1) * spaceBetweenRows;
        if (currentYPosition + lastSubheadlineHeight + rowsHeight > maxYPosition) {
            newSimulatedPage();
        }
    } else if (getRowHeightNestedTable(viewElement.rows[0], 0) + getRowHeightNestedTable(viewElement.rows[1], 1) + spaceBetweenRows + currentYPosition + lastSubheadlineHeight > maxYPosition) {
        newSimulatedPage();
    } else if (viewElement.rows.length > 2 && (viewElement.rows[0].columns[0].type === ViewElement.SUBHEADLINE || viewElement.rows[0].columns[1].type === ViewElement.SUBHEADLINE)
        && (getRowHeightNestedTable(viewElement.rows[0], 0) + getRowHeightNestedTable(viewElement.rows[1], 1) + getRowHeightNestedTable(viewElement.rows[2], 2) + 2 * spaceBetweenRows + currentYPosition > maxYPosition)) {
        newSimulatedPage();
    }

    if (lastSubheadline) {
        allocateSubheadlineToPages();
    }

    let currentTable = {
        type: SubElement.HALF_PAGE,
        rows: []
    }
    for (let i = 0; i < viewElement.rows.length; i++) {
        let rowHeight = getRowHeightNestedTable(viewElement.rows[i], i);
        if (currentYPosition + rowHeight > maxYPosition) {
            pages[currentPage].push(currentTable);
            newSimulatedPage();
            currentTable = {
                type: SubElement.HALF_PAGE,
                rows: []
            }
            if (viewElement.rows[i].columns[0].type === SubElement.ROW_SEPERATOR) {
                continue;
            }
        }
        currentTable.rows.push(viewElement.rows[i]);
        currentYPosition += rowHeight;

        if ((viewElement.rows[i].columns[0].type !== ViewElement.SUBHEADLINE && viewElement.rows[i].columns[1].type !== ViewElement.SUBHEADLINE
                && viewElement.rows[i].columns[0].type !== SubElement.ROW_SEPERATOR && viewElement.rows[i].columns[1].type !== SubElement.ROW_SEPERATOR)
            && i < viewElement.rows.length - 1) {
            currentYPosition += spaceBetweenRows;
        }
    }
    pages[currentPage].push(currentTable);
    currentYPosition += spaceBetweenViewElements;
}

function allocateTablePages(viewElement) {
    let headerHeight = 0;
    let amountOfColumns = viewElement.rows[0].columns.length;
    let currentTable = {
        type: ViewElement.TABLE,
        rows: []
    }
    if (viewElement.header && viewElement.header.length !== 0) {
        headerHeight = getTableHeaderHeight(viewElement.header, amountOfColumns);
        headerHeight += spaceBetweenRows;
        currentTable['header'] = viewElement.header;
    }
    if (viewElement.rows.length <= 4) {
        let rowsHeight = 0;
        for (let row of viewElement.rows) {
            rowsHeight += getRowHeight(row, amountOfColumns);
        }
        rowsHeight += (viewElement.rows.length - 1) * spaceBetweenRows;
        if (currentYPosition + lastSubheadlineHeight + headerHeight + rowsHeight > maxYPosition) {
            newSimulatedPage();
        }
    } else if (getRowHeight(viewElement.rows[0], amountOfColumns)
        + getRowHeight(viewElement.rows[1], amountOfColumns)
        + lastSubheadlineHeight + headerHeight
        + spaceBetweenRows + currentYPosition > maxYPosition) {
        newSimulatedPage();
    }
    if (lastSubheadline) {
        allocateSubheadlineToPages();
    }
    currentYPosition += headerHeight;

    for (let i = 0; i < viewElement.rows.length; i++) {
        let rowHeight = getRowHeight(viewElement.rows[i], amountOfColumns);
        if (currentYPosition + rowHeight > maxYPosition) {
            pages[currentPage].push(currentTable);
            newSimulatedPage();
            currentTable = {
                type: ViewElement.TABLE,
                rows: []
            }
        }
        currentTable.rows.push(viewElement.rows[i]);
        currentYPosition += rowHeight;
        if (i < viewElement.rows.length - 1)
            currentYPosition += spaceBetweenRows;
    }
    pages[currentPage].push(currentTable);
    currentYPosition += spaceBetweenViewElements;
}

function allocateComponentToPages(viewElement) {
    if (viewElement.pageBreakBeforeComponent) {
        newSimulatedPage();
    }
    if (viewElement.properties) {
        allocateComponent(viewElement.properties);
    }
}

function allocateComponent(viewElementProperty) {
    for (let i = 0; i < viewElementProperty.length; i++) {
        let property = viewElementProperty[i];
        if (property.type === ViewElement.SUBHEADLINE) {
            cacheSubheadline(property);
        } else if (property.type === ViewElement.TABLE) {
            if (viewElementProperty[i - 1] && viewElementProperty[i - 1].type === ViewElement.TABLE) {
                currentYPosition += spaceBetweenTables;
            }
            breakInPages(property);
        } else if (property.type === ViewElement.UPDATE_BLOCK) {
            breakInPages(property);
        }
    }
}

function allocateSupportModesToPages(viewElement) {
    if (viewElement.supportModeTable) {
        allocateComponent(viewElement.supportModeTable);
    }
    if (viewElement.supportModeTextNote) {
        let textNote = viewElement.supportModeTextNote;
        if (textNote.type === ViewElement.TEXT_NOTE) {
            breakInPages(textNote);
        }
    }
    if (viewElement.miscellaneous) {
        allocateComponent(viewElement.miscellaneous);
    }
}

function allocateUpdateblockPages(viewElement) {
    // subheadline remark
    cacheSubheadline(viewElement.subheadline);
    // table
    if (!(viewElement.table.rows[0] && viewElement.table.rows[0].columns && viewElement.table.rows[0].columns.length > 0)) {
        lastSubheadlineHeight = 0;
        lastSubheadline = null;
        return;
    }
    let headerHeight = 0;
    let currentTable = {
        type: ViewElement.UPDATE_BLOCK,
        rows: []
    }
    if (viewElement.table.header && viewElement.table.header.length !== 0) {
        headerHeight = getUpdatetableHeaderHeight(viewElement.table.header);
        headerHeight += spaceBetweenRows;
        currentTable['header'] = viewElement.table.header;
    }
    if (viewElement.table.rows.length <= 4) {
        let rowsHeight = 0;
        for (let row of viewElement.table.rows) {
            rowsHeight += getUpdatetableRowHeight(row);
        }
        rowsHeight += (viewElement.table.rows.length - 1) * spaceBetweenRows;
        if (currentYPosition + lastSubheadlineHeight + headerHeight + rowsHeight > maxYPosition) {
            newSimulatedPage();
        }
    } else if (getUpdatetableRowHeight(viewElement.table.rows[0])
        + getUpdatetableRowHeight(viewElement.table.rows[1])
        + lastSubheadlineHeight + headerHeight
        + spaceBetweenRows + currentYPosition > maxYPosition) {
        newSimulatedPage();
    }
    if (lastSubheadline) {
        allocateSubheadlineToPages();
    }
    currentYPosition += headerHeight;

    for (let i = 0; i < viewElement.table.rows.length; i++) {
        let rowHeight = getUpdatetableRowHeight(viewElement.table.rows[i]);
        if (currentYPosition + rowHeight > maxYPosition) {
            pages[currentPage].push(currentTable);
            newSimulatedPage();
            currentTable = {
                type: ViewElement.UPDATE_BLOCK,
                rows: []
            }
        }
        currentTable.rows.push(viewElement.table.rows[i]);
        currentYPosition += rowHeight;
        if (i < viewElement.table.rows.length - 1)
            currentYPosition += spaceBetweenRows;
    }
    pages[currentPage].push(currentTable);
    currentYPosition += spaceBetweenViewElements;
}

function allocateStatisticsToPages(viewElement) {
    let chartHeight = viewElement.chart.image_height
    // subheadline
    cacheSubheadline(viewElement.subheadline);
    // text
    let textHeight = 0;
    if (viewElement.text) {
        textHeight = addFreeText(viewElement.text.text);
        textHeight += spaceBetweenTables;
    }
    // table
    if (viewElement.table && !(viewElement.table.rows[0] && viewElement.table.rows[0].columns && viewElement.table.rows[0].columns.length > 0)) {
        delete viewElement.table;
    }
    if (viewElement.table) {
        let headerHeight = 0;
        let amountOfColumns = viewElement.table.rows[0].columns.length;
        let currentStatistics = {
            type: ViewElement.STATISTICS
        };
        let currentTable = {
            type: ViewElement.TABLE,
            rows: []
        }
        if (viewElement.table.header && viewElement.table.header.length !== 0) {
            headerHeight = getRowHeight(viewElement.table.header, amountOfColumns);
            headerHeight += spaceBetweenTables;
            currentTable['header'] = viewElement.table.header;
        }
        if (viewElement.table.rows.length <= 4) {
            let rowsHeight = 0;
            for (let row of viewElement.table.rows) {
                rowsHeight += getRowHeight(row, amountOfColumns);
            }
            rowsHeight += (viewElement.table.rows.length - 1) * spaceBetweenRows;
            if (currentYPosition + lastSubheadlineHeight + textHeight + headerHeight + rowsHeight > maxYPosition) {
                newSimulatedPage();
            }
        } else if (getRowHeight(viewElement.table.rows[0], amountOfColumns)
            + getRowHeight(viewElement.table.rows[1], amountOfColumns)
            + lastSubheadlineHeight + textHeight + headerHeight
            + spaceBetweenRows + currentYPosition > maxYPosition) {
            newSimulatedPage();
        }
        // add elements to page after pagebreak check
        if (lastSubheadline) {
            currentYPosition += lastSubheadlineHeight;
            currentStatistics[ViewElement.SUBHEADLINE] = lastSubheadline;
            lastSubheadlineHeight = 0;
            lastSubheadline = null;
        }

        if (viewElement.text) {
            currentYPosition += textHeight;
            currentStatistics[SubElement.TEXT] = viewElement.text;
        }

        currentYPosition += headerHeight;

        for (let i = 0; i < viewElement.table.rows.length; i++) {
            let rowHeight = getRowHeight(viewElement.table.rows[i], amountOfColumns);
            if (currentYPosition + rowHeight > maxYPosition) {
                currentStatistics[ViewElement.TABLE] = currentTable;
                pages[currentPage].push(currentStatistics);
                newSimulatedPage();
                currentStatistics = {
                    type: ViewElement.STATISTICS
                };
                currentTable = {
                    type: ViewElement.TABLE,
                    rows: []
                }
            }
            currentTable.rows.push(viewElement.table.rows[i]);
            currentYPosition += rowHeight;
            if (i < viewElement.table.rows.length - 1)
                currentYPosition += spaceBetweenRows;
        }
        currentStatistics[ViewElement.TABLE] = currentTable;
        currentYPosition += spaceBetweenTables;

        if (chartHeight + currentYPosition > maxYPosition) {
            pages[currentPage].push(currentStatistics);
            newSimulatedPage();
            currentStatistics = {
                type: ViewElement.STATISTICS
            };
        }
        currentStatistics[SubElement.CHART] = viewElement.chart;
        pages[currentPage].push(currentStatistics);
        currentYPosition += chartHeight;
    } else {
        if (currentYPosition + subHeadlineHeight + textHeight + chartHeight > maxYPosition) {
            newSimulatedPage();
        }
        let currentStatistics = {
            type: ViewElement.STATISTICS
        };
        if (lastSubheadline) {
            currentYPosition += lastSubheadlineHeight;
            currentStatistics[ViewElement.SUBHEADLINE] = lastSubheadline;
            lastSubheadlineHeight = 0;
            lastSubheadline = null;
        }

        if (viewElement.text) {
            currentYPosition += textHeight;
            currentStatistics[SubElement.TEXT] = viewElement.text;
        }

        currentStatistics[SubElement.CHART] = viewElement.chart;
        pages[currentPage].push(currentStatistics);
        currentYPosition += chartHeight;
    }

    currentYPosition += spaceBetweenViewElements;
}

function allocateInspectionresultToPages(viewElement) {
    if (lastViewElement && lastViewElement !== ViewElement.TITLE && lastViewElement !== ViewElement.INSPECTION_RESULT && lastViewElement !== ViewElement.ADDRESS && lastViewElement !== ViewElement.COMPONENT) {
        newSimulatedPage();
    }

    cacheSubheadline(viewElement.subheadline);

    if (viewElement.checktable.rows.length <= 4) {
        let rowsHeight = 0;
        for (let row of viewElement.checktable.rows) {
            rowsHeight += addInspectionresultRow(row, currentYPosition);
            rowsHeight += inspectionSpaceBetweenRows;
        }
        if (currentYPosition + lastSubheadlineHeight + inspectionHeaderHeight + rowsHeight > maxYPosition) {
            newSimulatedPage();
        }
    } else {
        let rowsHeight = addInspectionresultRow(viewElement.checktable.rows[0], currentYPosition);
        rowsHeight += addInspectionresultRow(viewElement.checktable.rows[1], currentYPosition);
        if (currentYPosition + lastSubheadlineHeight + inspectionHeaderHeight + rowsHeight > maxYPosition) {
            newSimulatedPage();
        }
    }

    if (lastSubheadline) {
        allocateSubheadlineToPages();
    }

    let currentChecktable = {
        type: SubElement.CHECK_TABLE,
        header: viewElement.checktable.header,
        rows: []
    };

    currentYPosition += inspectionHeaderHeight;

    for (let i = 0; i < viewElement.checktable.rows.length; i++) {
        let rowHeight = addInspectionresultRow(viewElement.checktable.rows[i], currentYPosition);
        if (currentYPosition + rowHeight > maxYPosition) {
            pages[currentPage].push(currentChecktable);
            newSimulatedPage();
            currentChecktable = {
                type: SubElement.CHECK_TABLE,
                header: viewElement.checktable.header,
                rows: []
            };
            currentYPosition += inspectionHeaderHeight;
        }

        currentChecktable.rows.push(viewElement.checktable.rows[i]);
        currentYPosition += rowHeight;
        if (i < viewElement.checktable.rows.length - 1)
            currentYPosition += inspectionSpaceBetweenRows;
    }
    pages[currentPage].push(currentChecktable);
    currentYPosition += spaceBetweenViewElements;
}

function allocateTestProtocolToPages(viewElement) {
    if (viewElement.tests.length === 0) return;

    cacheSubheadline(viewElement.subheadline);

    // iterate through all test elements
    let dividingLine = false;
    // NOTE: at the time of writing, there is only one such element due to the desired design:
    for (let test of viewElement.tests) {
        if (test.testtable.rows.length === 0) continue;

        let currentTable = {
            type: SubElement.TEST_TABLE,
            header: [],
            rows: []
        }

        // a dashed dividing line only exists, if there is a test element before on the same page
        let dividingLineHeight = 0;
        if (dividingLine) {
            dividingLineHeight = testProtocolSpaceBetweenTests + testTableSpaceBetweenElements;
        }

        // No pagebreaks within a test block (aligned with Selina on September 28, 2021)
        // --> either display full test block including header, description, testtable, note on
        // current page or, if no space available, create new page and display it on top:
        let descriptionHeight = 0;
        if (test.testDescription) {
            descriptionHeight = addDescription(test.testDescription);
            descriptionHeight += testTableSpaceBetweenElements;
        }

        let headerHeight = getTestTableHeaderHeight(test.testtable[0]); // testtable must be non-empty
        headerHeight += (test.testtable.header.length - 1) * spaceBetweenRows;

        let rowsHeight = 0;
        for (let row of test.testtable.rows) {
            rowsHeight += getTesttableRowHeight(row);
        }
        rowsHeight += (test.testtable.rows.length - 1) * spaceBetweenRows;

        let noteHeight = 0;
        if (test.note) {
            noteHeight = addNote(test.note);
            noteHeight += testTableSpaceBetweenElements;
        }

        let testElementHeight = lastSubheadlineHeight + dividingLineHeight + descriptionHeight + headerHeight +
            rowsHeight + noteHeight;

        if (currentYPosition + testElementHeight > maxYPosition) {
            newSimulatedPage();
            dividingLine = false;
            dividingLineHeight = 0;
        }

        if (lastSubheadline) {
            allocateSubheadlineToPages();
        }

        currentTable[SubElement.DIVIDING_LINE] = dividingLine;
        currentYPosition += dividingLineHeight;
        currentYPosition += headerHeight;

        // test description
        if (descriptionHeight > 0) {
            currentTable[SubElement.TEST_DESCRIPTION] = test.testDescription;
            currentYPosition += testTableSpaceBetweenElements;
            currentYPosition += descriptionHeight;
        }

        // header of table
        for (let header of test.testtable.header) {
            let rowHeight = getTestTableHeaderHeight(header);
            currentTable.header.push(header);
            currentYPosition += rowHeight;
            currentYPosition += spaceBetweenRows;
        }

        // rows of table
        for (let i = 0; i < test.testtable.rows.length; i++) {
            let rowHeight = getTesttableRowHeight(test.testtable.rows[i]);
            currentTable.rows.push(test.testtable.rows[i]);
            currentYPosition += rowHeight;
            if (i < test.testtable.rows.length - 1)
                currentYPosition += spaceBetweenRows;
        }

        // note
        if (noteHeight > 0) {
            currentTable[SubElement.NOTE] = test.note;
            currentYPosition += testTableSpaceBetweenElements;
            currentYPosition += noteHeight;
        }

        pages[currentPage].push(currentTable);
        dividingLine = true;
    }

    currentYPosition += spaceBetweenViewElements;
}

function allocateTextblockToPages(viewElement) {
    cacheSubheadline(viewElement.subheadline);

    const rows = getRows(viewElement.text.text)
    const lineHeight = getFontSize(Font.LABEL) + jsPDFSpaceBetweenRows
    let fittingText = ""
    for (let row of rows) {
        if (currentYPosition + lastSubheadlineHeight + lineHeight > maxYPosition) {
            if (fittingText.length > 0) {
                pages[currentPage].push({
                    type: SubElement.TEXT,
                    text: fittingText
                })
            }
            newSimulatedPage()
            fittingText = "";
        }
        if (lastSubheadline) {
            allocateSubheadlineToPages();
        }
        fittingText += fittingText.length > 0 ? ("\n" + row) : row
        currentYPosition += addFreeText(row)
    }
    if (fittingText.length > 0) {
        pages[currentPage].push({
            type: SubElement.TEXT,
            text: fittingText
        })
    }
}

function allocateTextNoteToPages(viewElement) {
    const rows = getRows(viewElement.text.text)
    const lineHeight = getFontSize(Font.LABEL) + jsPDFSpaceBetweenRows
    let fittingText = ""
    for (let row of rows) {
        if (currentYPosition + lineHeight > maxYPosition) {
            if (fittingText.length > 0) {
                pages[currentPage].push({
                    type: SubElement.TEXT,
                    text: fittingText
                })
            }
            newSimulatedPage()
            fittingText = "";
        }
        fittingText += fittingText.length > 0 ? ("\n" + row) : row
        currentYPosition += addTextNote(row)
    }
    if (fittingText.length > 0) {
        pages[currentPage].push({
            type: SubElement.TEXT,
            text: fittingText
        })
    }
}

function allocateCalloutToPages(viewElement) {
    const height = calculateCalloutHeight(viewElement)
    if (currentYPosition + height > maxYPosition) {
        newSimulatedPage()
    }

    pages[currentPage].push(viewElement)
    currentYPosition += height
}

function allocateBatteryChargeToPages(viewElement) {
    const height = getBatteryChargeHeight()
    if (currentYPosition + height > maxYPosition) {
        newSimulatedPage()
    }

    pages[currentPage].push(viewElement)
    currentYPosition += height
}

function allocateColoredTextIconToPages(viewElement) {
    const height = calculateColoredTextIconHeight(viewElement);
    if (currentYPosition + height > maxYPosition) {
        newSimulatedPage()
    }

    pages[currentPage].push(viewElement)
    currentYPosition += height
}

function allocateFooterToPages(viewElement) {
    const height = calculateFooterHeight(viewElement);
    if (currentYPosition + height > maxYPosition) {
        newSimulatedPage()
    }

    pages[currentPage].push(viewElement)
    currentYPosition += height
}
