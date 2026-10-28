function addKeyValueCell(key = "", value = "", valueColor = "black", offsetTop = currentYPosition, offsetLeft = 0, width) {
    if (!valueColor || (valueColor && valueColor === "black")) {
        return addTableCell(key + " " + value, offsetTop, offsetLeft, width);
    }
    const baseLine = getFontSizeToBaseline(Font.VALUE);
    setFont(Font.VALUE);
    let keyLines = getRows(key, width);
    let lastKeyLine = keyLines[keyLines.length - 1].trim();
    let lastKeyLinePxLength = doc.getTextWidth(lastKeyLine);
    let valueLines = getRows(lastKeyLine + " " + value, width);
    let firstValueLine = valueLines.shift().slice(lastKeyLine.length);
    // write key part
    doc.text(keyLines, offsetLeft, offsetTop + baseLine);
    let height = (keyLines.length - 1) * getFontSize(Font.VALUE);
    if (keyLines.length > 1) height += keyLines.length * jsPDFSpaceBetweenRows;
    // write value part
    let rgbColor = getRGBColor(valueColor);
    doc.setTextColor(rgbColor[0], rgbColor[1], rgbColor[2]);
    doc.text(firstValueLine, offsetLeft + lastKeyLinePxLength, offsetTop + height + baseLine);
    height += getFontSize(Font.VALUE);

    if (valueLines.length > 0) {
        height += jsPDFSpaceBetweenRows;
        doc.text(valueLines, offsetLeft, offsetTop + height + baseLine);
        height += valueLines.length * getFontSize(Font.VALUE);
        height += valueLines.length * jsPDFSpaceBetweenRows;
    }
    rgbColor = getRGBColor("black");
    doc.setTextColor(rgbColor[0], rgbColor[1], rgbColor[2]);
    return height;
}

function addTestTable(table) {
    let headerHeight = 0;

    if (table.dividingLine) {
        currentYPosition -= spaceBetweenViewElements; // was added in writePage function
        currentYPosition += testProtocolSpaceBetweenTests;
        addLine('dashed', marginLeft, currentYPosition, contentWidth);
        currentYPosition += testTableSpaceBetweenElements;
    }

    if (table.testDescription) {
        currentYPosition += addDescription(table.testDescription);
        currentYPosition += testTableSpaceBetweenElements;
    }

    let tmpHeaderHeight = 0;
    offsetLeft = marginLeft;
    if(table.header) {
      for(let header of table.header) {
        if (header && header !== " ") {
          tmpHeaderHeight = addTableHeader(header, currentYPosition, offsetLeft, testTableColumnsWidth[1], Font.LABEL);
          if(tmpHeaderHeight > headerHeight) headerHeight = tmpHeaderHeight;
          offsetLeft += testTableColumnsWidth[1] + testTableSpaceBetweenColumns;
        }
        headerHeight += spaceBetweenRows;
      }
    }
    currentYPosition += headerHeight;

    let currentHeight = [];
    for (let i = 0; i < table.rows.length; i++) {
        offsetLeft = marginLeft;
        let nextIndex = 0;
        if (table.rows[i].label && table.rows[i].label !== " ") {
            currentHeight[0] = addTableCell(table.rows[i].label, currentYPosition, offsetLeft, testTableColumnsWidth[1], Font.LABEL);
            offsetLeft += testTableColumnsWidth[1] + testTableSpaceBetweenColumns;
            nextIndex = 1;
        }

        const color = resultToColor(table.rows[i].result);
        currentHeight[nextIndex] = addKeyValueCell(table.rows[i].key, table.rows[i].value, color, currentYPosition, offsetLeft, testTableColumnsWidth[1]);
        offsetLeft += testTableColumnsWidth[1] + testTableSpaceBetweenColumns;

        const iconSize = 8;
        if (table.rows[i].result === "FAILURE") {
            addBase64Image(error_outlined_icon, offsetLeft - iconSize / 2, currentYPosition, iconSize, iconSize);
        } else if (table.rows[i].result === "SUCCESS") {
            addBase64Image(success_outlined_icon, offsetLeft - iconSize / 2, currentYPosition, iconSize, iconSize);
        }

        currentYPosition += Math.max.apply(Math, currentHeight);
        if (i < table.rows.length - 1)
            currentYPosition += spaceBetweenRows;
    }

    if (table.note) {
        currentYPosition += testTableSpaceBetweenElements;
        currentYPosition += addNote(table.note);
    }
}

const resultToColor = result => {
    if (result === "FAILURE") {
        return "red-50";
    } else if (result === "SUCCESS") {
        return "green-50";
    }

    return "black";
}

function getTestTableHeaderHeight(header) {
  let height = 0;
  if (!header || header.trim() === '') return height;
  height = addTableHeader(header, currentYPosition, 0, testTableColumnsWidth[1], Font.VALUE);
  return height;
 }

function getTesttableRowHeight(row) {
    let height = addTableCell(row.label, currentYPosition, 0, testTableColumnsWidth[1], Font.LABEL);
    let height2 = addKeyValueCell(row.key, row.value, row.value_color, currentYPosition, 0, testTableColumnsWidth[1]);
    if (height2 > height)
        height = height2;

    return height;
}

function addNote(note) {
    let height = 0;
    if (!note.key || note.key.trim() === '') return height;
    if (!note.content || note.content.trim() === '') return height;

    height = addTableHeader(note.key, currentYPosition, marginLeft, testProtocolNoteHeaderWidth);
    height += spaceBetweenRows;
    height += addFreeText(note.content, contentWidth, currentYPosition + height, marginLeft);
    return height;
}

function addDescription(testDescription) {
    let height = 0;
    if (!testDescription.content || testDescription.content.trim() === '') return height;
    height += addFreeText(testDescription.content, contentWidth, currentYPosition + height, marginLeft);
    return height;
}