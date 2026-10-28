function addUpdateBlockTable(table) {
    let headerHeight = 0;
    let tmpheaderHeight = 0;
    let offsetLeft = marginLeft;
    
    if(table.header) {
        for(let i = 0; i < updatetableColumnsWidth.length; i++) {
            tmpheaderHeight = addTableHeader(table.header[i], currentYPosition, offsetLeft, updatetableColumnsWidth[i]);
            if(tmpheaderHeight > headerHeight) {
                headerHeight = tmpheaderHeight;
            }
            offsetLeft += updatetableColumnsWidth[i] + updatetableSpaceBetweenColumns;
        }
        headerHeight += spaceBetweenRows;
    }
    currentYPosition += headerHeight;

    let currentHeight = [];
    for(let i = 0; i < table.rows.length; i++) {
        offsetLeft = marginLeft
        currentHeight[0] = addTableCell(table.rows[i].columns[0], currentYPosition, offsetLeft, updatetableColumnsWidth[0]);
        offsetLeft += updatetableColumnsWidth[0] + updatetableSpaceBetweenColumns;
        currentHeight[1] = addTableCell(table.rows[i].columns[1], currentYPosition, offsetLeft, updatetableColumnsWidth[1]);
        offsetLeft += updatetableColumnsWidth[1] + updatetableSpaceBetweenColumns;
        currentHeight[2] = addTableCell(table.rows[i].columns[2], currentYPosition, offsetLeft, updatetableColumnsWidth[2]);
 
        currentYPosition += Math.max.apply(Math, currentHeight);
        if(i < table.rows.length - 1)
            currentYPosition += spaceBetweenRows;
    }
}

function getUpdatetableHeaderHeight(header) {
    let height = 0;
    let tmpHeight = 0;
    for(let i = 0; i < updatetableColumnsWidth.length; i++) {
        tmpHeight = addTableHeader(header[i], currentYPosition, 0, updatetableColumnsWidth[i]);
        if(tmpHeight > height)
            height = tmpHeight;
    }
    return height;
}

function getUpdatetableRowHeight(row) {
    let height = 0;
    let tmpHeight = 0;
    for(let i = 0; i < updatetableColumnsWidth.length; i++) {
        tmpHeight = addTableCell(row.columns[i], currentYPosition, 0, updatetableColumnsWidth[i]);
        if(tmpHeight > height)
            height = tmpHeight;
    }
    return height;
}