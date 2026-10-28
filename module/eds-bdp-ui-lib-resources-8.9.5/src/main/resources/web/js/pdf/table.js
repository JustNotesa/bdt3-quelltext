function addTableHeader(header, offsetTop = currentYPosition, offsetLeft = 0, width, fontType = Font.LABEL) {
    setFont(fontType);
    let lines = getRows(header, width);
    let height = addTableCellLine(lines, offsetTop, offsetLeft, fontType);
    height += spaceBetweenRows;
    return height;
}

function getTableHeaderHeight(header, amountOfColumns, fontType = Font.LABEL) {
    let height = 0;
    let tmpHeight = 0;
    for (let i = 0; i < amountOfColumns; i++) {
        tmpHeight = addTableHeader(header[i], currentYPosition, 0, columnsWidth[amountOfColumns][i], fontType);
        if (tmpHeight > height)
            height = tmpHeight;
    }
    return height;
}

function addTableCell(content, offsetTop = currentYPosition, offsetLeft = 0, width, fontType = Font.VALUE) {
    let lines = getRows(content, width);
    return addTableCellLine(lines, offsetTop, offsetLeft, fontType);
}

function addTableCellLine(lines, offsetTop = currentYPosition, offsetLeft = 0, fontType = Font.VALUE) {
    const baseLine = getFontSizeToBaseline(fontType);
    setFont(fontType);
    let height = 0;
    if (lines instanceof Array) {
        if (lines[0] instanceof Array) {
            height += addTableCellLineArray(lines[0], offsetTop, offsetLeft, fontType)
        } else {
            height += addTableCellLineArray(lines, offsetTop, offsetLeft, fontType)
        }
    } else {
        doc.text(replaceTabWithWhitespace(lines), offsetLeft, offsetTop + baseLine);
        height += getFontSize(fontType);
        height += jsPDFSpaceBetweenRows; // the space jspdf puts between two lines
    }
    return height;
}

function addTableCellLineArray(linesArray, offsetTop, offsetLeft, fontType) {
    const baseLine = getFontSizeToBaseline(fontType);
    let height = 0;
    height += linesArray.length * getFontSize(fontType);
    height += linesArray.length * jsPDFSpaceBetweenRows; // the space jspdf puts between two lines
    for (let i = 0; i < linesArray.length; i++) {
        doc.text(replaceTabWithWhitespace(linesArray[i]), offsetLeft, offsetTop + baseLine + (i * getFontSize(fontType)) + (i * jsPDFSpaceBetweenRows));
    }
    return height;
}

function getRowHeight(row, amountOfColumns, fontType = Font.VALUE) {
    let height = 0;
    let tmpHeight = 0;
    for (let i = 0; i < amountOfColumns; i++) {
        if (row.columns[i].type === ViewElement.BATTERY_CHARGE_TABLE) {
            tmpHeight = getBatteryChargeHeight();
        } else if (row.columns[i].type === ViewElement.COLORED_TEXT_ICON) {
            tmpHeight = calculateColoredTextIconHeight(row.columns[i], columnsWidth[amountOfColumns][i], fontType);
        } else {
            tmpHeight = addTableCell(row.columns[i], currentYPosition, 0, columnsWidth[amountOfColumns][i], fontType);
        }
        if (tmpHeight > height)
            height = tmpHeight;
    }
    return height;
}

function addTable(table) {
    let amountOfColumns = 0;
    if (table.rows.length <= 0) {
        console.warn("Table has no rows");
    } else {
        amountOfColumns = table.rows[0].columns.length;
    }
    let headerHeight = 0;
    let currentHeight = 0;
    let offsetLeft = marginLeft;
    if (table.header) {
        for (let i = 0; i < amountOfColumns; i++) {
            currentHeight = addTableHeader(table.header[i], currentYPosition, offsetLeft, columnsWidth[amountOfColumns][i]);
            if (currentHeight > headerHeight) {
                headerHeight = currentHeight;
            }
            offsetLeft += columnsWidth[amountOfColumns][i] + spaceBetweenColumns[amountOfColumns];
        }
        headerHeight += spaceBetweenRows;
    }
    currentYPosition += headerHeight;
    if (amountOfColumns === 2) addTable2Columns(table);
    else if (amountOfColumns === 3) addTable3Columns(table);
    else if (amountOfColumns === 4) addTable4Columns(table);
}

function addTable2Columns(table) {
    let currentHeight = [];
    let width = [];
    width[0] = columnsWidth[2][0];
    width[1] = columnsWidth[2][1];
    for (let row of table.rows) {
        // write key
        setFont(Font.LABEL); // necessary to get the correct text width
        let key = getRows(row.columns[0], width[0]);
        let cntKeyElements = getCountOfNestedArrayElements(key);
        currentHeight[0] = addKeyToTableCellLine(key, currentYPosition, marginLeft);

        // write value
        setFont(Font.VALUE);
        const moreWidthIfRequested = row.moreWidth ? additionalWidth : 0;
        if (row.columns[1].type === ViewElement.BATTERY_CHARGE_TABLE) {
            currentHeight[1] = addBatteryChargeTable(row.columns[1], currentYPosition, marginLeft + columnsWidth[2][0] + spaceBetweenColumns[2]);
        } else if (row.columns[1].type === ViewElement.COLORED_TEXT_ICON) {
            currentHeight[1] = addColoredTextIcon(row.columns[1], currentYPosition, marginLeft + columnsWidth[2][0] + spaceBetweenColumns[2], width[1] + moreWidthIfRequested);
        } else {
            let value = getRows(row.columns[1], width[1] + moreWidthIfRequested);
            currentHeight[1] = addValueToTableCellLine(value, cntKeyElements, currentYPosition, marginLeft + columnsWidth[2][0] + spaceBetweenColumns[2]);
        }

        currentYPosition += Math.max.apply(Math, currentHeight) + spaceBetweenRows;
    }
}

function addTable3Columns(table) {
    let offsetLeft = marginLeft;
    let currentHeight = [];
    let width = [];
    width[0] = columnsWidth[3][0];
    width[1] = columnsWidth[3][1];
    width[2] = columnsWidth[3][2];
    for (let row of table.rows) {
        offsetLeft = marginLeft;

        setFont(Font.VALUE); // necessary to get the correct text width
        let key = getRows(row.columns[0], width[0]);
        currentHeight[0] = addKeyToTableCellLine(key, currentYPosition, offsetLeft, Font.VALUE);
        offsetLeft += width[0] + spaceBetweenColumns[3];

        setFont(Font.VALUE); // necessary to get the correct text width
        key = getRows(row.columns[1], width[1]);
        currentHeight[1] = addKeyToTableCellLine(key, currentYPosition, offsetLeft, Font.VALUE);
        offsetLeft += width[1] + spaceBetweenColumns[3];

        setFont(Font.VALUE); // necessary to get the correct text width
        key = getRows(row.columns[2], width[2]);
        currentHeight[2] = addKeyToTableCellLine(key, currentYPosition, offsetLeft, Font.VALUE);

        currentYPosition += Math.max.apply(Math, currentHeight) + spaceBetweenRows;
    }
}

function addTable4Columns(table) {
    let offsetLeft = marginLeft;
    let currentHeight = [];
    let width = [];
    width[0] = columnsWidth[4][0];
    width[1] = columnsWidth[4][1];
    width[2] = columnsWidth[4][2];
    width[3] = columnsWidth[4][3];
    for (let row of table.rows) {
        offsetLeft = marginLeft;

        setFont(Font.VALUE); // necessary to get the correct text width
        let key = getRows(row.columns[0], width[0]);
        currentHeight[0] = addKeyToTableCellLine(key, currentYPosition, offsetLeft, Font.VALUE);
        offsetLeft += width[0] + spaceBetweenColumns[4];

        setFont(Font.VALUE); // necessary to get the correct text width
        key = getRows(row.columns[1], width[1]);
        currentHeight[1] = addKeyToTableCellLine(key, currentYPosition, offsetLeft, Font.VALUE);
        offsetLeft += width[1] + spaceBetweenColumns[4];

        setFont(Font.VALUE); // necessary to get the correct text width
        key = getRows(row.columns[2], width[2]);
        currentHeight[2] = addKeyToTableCellLine(key, currentYPosition, offsetLeft, Font.VALUE);
        offsetLeft += width[2] + spaceBetweenColumns[4];

        setFont(Font.VALUE); // necessary to get the correct text width
        key = getRows(row.columns[3], width[3]);
        currentHeight[2] = addKeyToTableCellLine(key, currentYPosition, offsetLeft, Font.VALUE);

        currentYPosition += Math.max.apply(Math, currentHeight) + spaceBetweenRows;
    }
}

function getCountOfNestedArrayElements(array) {
    let cntMainArrayLength = 0;
    let cntElements = 0;
    if (array instanceof Array) {
        cntMainArrayLength = array.length > 1 ? array.length : 0;
        for (let element of array) {
            cntElements = (element.length > cntElements && element instanceof Array) ? element.length : cntElements;
        }
    }
    return (cntElements > 1 ? cntElements + cntMainArrayLength : cntMainArrayLength);
}

function addKeyToTableCellLine(keys, offsetTop, offsetLeft, fontType = Font.LABEL) {
    let height = 0;
    for (let key of keys) {
        height += addTableCellLine(key, offsetTop + height, offsetLeft, fontType);
    }
    return height;
}

function addValueToTableCellLine(value, cntKeyElements, offsetTop, offsetLeft) {
    // bottom align right side
    let height = 0;
    const length = value.length;
    for (let idx = 0; idx < length; idx++) {
        let valueShifted = value[idx] instanceof Array ? value[idx] : value;
        while (valueShifted.length < cntKeyElements) {
            valueShifted.unshift("");
        }
        height += addTableCellLine(valueShifted, offsetTop + height, offsetLeft, Font.VALUE);
    }
    return height;
}
