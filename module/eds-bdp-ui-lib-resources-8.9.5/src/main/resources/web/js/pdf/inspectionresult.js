function addChecktable(checktable) {
    currentYPosition += addInspectionresultHeader(checktable.header, currentYPosition);
    for (let i = 0; i < checktable.rows.length; i++) {
        currentYPosition += addInspectionresultRow(checktable.rows[i]);
        if (i < checktable.rows.length - 1)
            currentYPosition += inspectionSpaceBetweenRows;
    }
}

function addInspectionresultHeader(header, offsetTop = currentYPosition) {
    // header
    const baseLine = getFontSizeToBaseline(Font.VALUE);
    setFont(Font.VALUE);
    let lines = getRows(header, inspectionColumnsWidth[0]);
    doc.text(lines[0], marginLeft, offsetTop + baseLine);
    // icons
    const iconHeight = 16;
    const iconWidth = 16;
    const baseLineImg = iconHeight / 2 - baseLine / 2;
    let offsetLeft = marginLeft + inspectionColumnsWidth[0] + inspectionSpaceBetweenColumns;
    addBase64Image(checkmark_icon, offsetLeft, offsetTop - baseLineImg, iconWidth, iconHeight);
    offsetLeft += inspectionColumnsWidth[1] + inspectionSpaceBetweenColumns;
    addBase64Image(abort_icon, offsetLeft, offsetTop - baseLineImg, iconWidth, iconHeight);
    offsetLeft += inspectionColumnsWidth[2] + inspectionSpaceBetweenColumns;
    addBase64Image(wrench_icon, offsetLeft, offsetTop - baseLineImg, iconWidth, iconHeight);
    return inspectionHeaderHeight;
}

function addInspectionresultRow(row, offsetTop = currentYPosition) {
    setFont(Font.LABEL);
    let lines = getRows(row.description, inspectionColumnsWidth[0]);
    let height = addTableCellLine(lines, offsetTop, marginLeft, Font.LABEL);
    // dots
    const dotSize = 8;
    const baseLineDot = height / 2 - dotSize / 2;
    let offsetLeft = marginLeft + inspectionColumnsWidth[0] + inspectionSpaceBetweenColumns;
    if (row.OK) {
        addBase64Image(dot_icon, offsetLeft + inspectionColumnsWidth[1] / 2 - dotSize / 2, offsetTop + baseLineDot / 2, dotSize, dotSize);
    }
    offsetLeft += inspectionColumnsWidth[1] + inspectionSpaceBetweenColumns;
    if (row.NOK) {
        addBase64Image(dot_icon, offsetLeft + inspectionColumnsWidth[2] / 2 - dotSize / 2, offsetTop + baseLineDot / 2, dotSize, dotSize);
    }
    offsetLeft += inspectionColumnsWidth[2] + inspectionSpaceBetweenColumns;
    if (row.repaired) {
        addBase64Image(dot_icon, offsetLeft + inspectionColumnsWidth[3] / 2 - dotSize / 2, offsetTop + baseLineDot / 2, dotSize, dotSize);
    }

    return height;
}
