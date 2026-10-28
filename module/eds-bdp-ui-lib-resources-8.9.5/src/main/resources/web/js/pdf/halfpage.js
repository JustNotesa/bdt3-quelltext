function createHalfPageObject(table) {
    let halfPage = [];

    let rowIndex = 0;
    for (let row of table.rows) {
        if (row.columns.length !== 2) {
            throw Error("Only tables with two colums are allowed to have nested tables.");
        }
        let rowsLeft = getRowsOfNestedTable(row.columns[0]);
        let rowsRight = getRowsOfNestedTable(row.columns[1]);
        let amountOfRows;
        if (rowsLeft.length > rowsRight.length)
            amountOfRows = rowsLeft.length;
        else
            amountOfRows = rowsRight.length;
        for (let i = 0; i < amountOfRows; i++) {
            halfPage[halfPage.length] = {columns: []};
            if (i < rowsLeft.length) {
                halfPage[halfPage.length - 1].columns.push(rowsLeft[i]);
            } else {
                // placeholder
                halfPage[halfPage.length - 1].columns.push({
                    type: ViewElement.ADDRESS,
                    content: ' '
                });
            }
            if (i < rowsRight.length) {
                halfPage[halfPage.length - 1].columns.push(rowsRight[i]);
            } else {
                // placeholder
                halfPage[halfPage.length - 1].columns.push({
                    type: ViewElement.ADDRESS,
                    content: ' '
                });
            }
        }
        if (rowIndex < table.rows.length - 1) {
            if (halfPage[halfPage.length - 1].columns[0].type !== ViewElement.SUBHEADLINE
                && halfPage[halfPage.length - 1].columns[1].type !== ViewElement.SUBHEADLINE) {
                // the placeholder between two nested tables
                let rowSeperator = {
                    type: SubElement.ROW_SEPERATOR,
                    content: ''
                }
                halfPage[halfPage.length] = {columns: []};
                halfPage[halfPage.length - 1].columns.push(rowSeperator);
                halfPage[halfPage.length - 1].columns.push(rowSeperator);
            }
        }
        rowIndex++;
    }
    return {
        type: SubElement.HALF_PAGE,
        rows: halfPage
    }
}

function getRowsOfNestedTable(object) {
    if (object.type === ViewElement.SUBHEADLINE) {
        let subheadline = {
            type: object.type,
            content: {
                text: object.text,
                line: object.line,
            }
        };
        if (object.image_left)
            subheadline.content.image_left = object.image_left;
        if (object.image_right)
            subheadline.content.image_right = object.image_right;
        return [subheadline];
    } else if (object.type === ViewElement.ADDRESS) return [
        {
            type: object.type,
            content: object.name.text
        },
        {
            type: object.type,
            content: object.street.text
        },
        {
            type: object.type,
            content: object.city.text
        }
    ];

    else if (object.type === ViewElement.TABLE) {
        let rows = [];
        for (let row of object.rows) {
            if (row.columns.length !== 2) {
                throw Error("Nested table must have exactly two columns!");
            }
            if (row.columns[0].type || row.columns[1].type) {
                throw Error("Nested tables are not allowed to include further nested tables or objects. Only strings are allowed.");
            }

            let width = [];
            width[0] = columnsWidth[2][0];
            width[1] = columnsWidth[2][1];

            setFont(Font.LABEL); // necessary to get the correct text width
            let key = getRows(row.columns[0], width[0]);

            setFont(Font.VALUE);
            const moreWidthIfRequested = row.moreWidth ? additionalWidth : 0;
            let value = getRows(row.columns[1], width[1] + moreWidthIfRequested);

            let amountOfRows;
            if (key.length > value.length) amountOfRows = key.length;
            else amountOfRows = value.length;

            let moreRowsInLeftThanRight = Math.max(0, key.length - value.length);
            for (let i = 0; i < amountOfRows; i++) {
                let newRow = {
                    type: object.type,
                    content: {}
                }
                if (i < key.length) {
                    newRow.content['key'] = key[i];
                } else {
                    newRow.content['key'] = " ";
                }

                if (i < moreRowsInLeftThanRight) {
                    newRow.content['value'] = " ";
                } else {
                    newRow.content['value'] = value[i - moreRowsInLeftThanRight];
                }

                rows.push(newRow);
            }
        }
        return rows;
    } else if (object.type === ViewElement.CONTACT_INFO) {
        let rows = [];
        for (let row of object.rows) {

            let width = [];
            width[0] = contactColumnWidth[0];
            width[1] = contactColumnWidth[1];

            setFont(Font.LABEL); // necessary to get the correct text width
            let keylines = row.type.text.split("\n");
            let key = [];
            for (let keyline of keylines) {
                key = key.concat(splitTextToSize(keyline, width[0]));
            }
            setFont(Font.VALUE);
            let valuelines = row.value.text.split("\n");
            let value = [];
            for (let valueline of valuelines) {
                value = value.concat(splitTextToSize(valueline, width[1]));
            }
            let amountOfRows;
            if (key.length > value.length) amountOfRows = key.length;
            else amountOfRows = value.length;

            for (let i = 0; i < amountOfRows; i++) {
                let newRow = {
                    type: object.type,
                    content: {}
                }
                if (i < key.length) {
                    newRow.content['key'] = key[i];
                } else {
                    newRow.content['key'] = " ";
                }

                if (i < value.length) {
                    newRow.content['value'] = value[i];
                } else {
                    newRow.content['value'] = " ";
                }

                rows.push(newRow);
            }
        }
        return rows;
    }
}

async function addHalfpages(halfpage, offsetTop = currentYPosition) {
    const halfpageWidth = 225;
    const spaceInTheMiddle = 30;
    let heightLeftColumn = 0;
    let heightRightColumn = 0;
    for (let row of halfpage.rows) {
        if (row.columns[0].type === ViewElement.SUBHEADLINE && (row.columns[0].content.image_left || row.columns[0].content.image_right))
            offsetTop += 2 * spaceBetweenViewElements;
        else if (row.columns[1].type === ViewElement.SUBHEADLINE && row.columns[1].content.image_right && lastViewElement === ViewElement.TITLE
            && row === halfpage.rows[0])
            offsetTop += 10;
        else if (row.columns[1].type === ViewElement.SUBHEADLINE && (row.columns[1].content.image_left || row.columns[1].content.image_right)) {
            offsetTop += 2 * spaceBetweenViewElements;
        }
        heightLeftColumn = await addCellContent(row.columns[0], offsetTop, marginLeft, halfpageWidth);
        heightRightColumn = await addCellContent(row.columns[1], offsetTop, marginLeft + halfpageWidth + spaceInTheMiddle, halfpageWidth);
        if (heightLeftColumn > heightRightColumn) {
            offsetTop += heightLeftColumn;
        } else {
            offsetTop += heightRightColumn;
        }

        if ((row.columns[0].type !== ViewElement.SUBHEADLINE && row.columns[1].type !== ViewElement.SUBHEADLINE
                && row.columns[0].type !== SubElement.ROW_SEPERATOR && row.columns[1].type !== SubElement.ROW_SEPERATOR)
            && halfpage.rows[halfpage.rows.length - 1] !== row) {
            offsetTop += spaceBetweenRows;
        }
    }
    currentYPosition = offsetTop;
}

async function addCellContent(content, offsetTop = currentYPosition, offsetLeft = 0, width = contentWidth) {
    if (content.type === ViewElement.SUBHEADLINE) {
        return addSubheadline(content.content, offsetTop, offsetLeft, width);
    } else if (content.type === SubElement.ROW_SEPERATOR) {
        currentYPosition += spaceBetweenTables;
        return spaceBetweenTables;
    } else if (content.type === ViewElement.ADDRESS) {
        return addAddress(content, offsetTop, offsetLeft, width);
    } else if (content.type === ViewElement.CONTACT_INFO) {
        return addContactInfo(content, offsetTop, offsetLeft);
    } else if (content.type === ViewElement.TABLE) {
        return addNestedTableRow(content, offsetTop, offsetLeft);
    } else {
        return 0;
    }
}

/**
 * Add 2-columns table in halfpage
 * @param {*} table
 * @param {*} offsetTop
 * @param {*} offsetLeft
 */
function addNestedTableRow(table, offsetTop = currentYPosition, offsetLeft = 0) {
    const space = 5;
    let height = [];

    // write key
    let key = [];
    key.push(table.content.key);
    let cntKeyElements = getCountOfNestedArrayElements(key);
    height[0] = addKeyToTableCellLine(key, offsetTop, offsetLeft);

    // write value
    let value = [];
    value.push(table.content.value);
    height[1] = addValueToTableCellLine(value, cntKeyElements, offsetTop, offsetLeft + columnsWidth[2][0] + space)

    return Math.max.apply(Math, height);
}

function getRowHeightNestedTable(row, rowIndex) {
    if (!row) return 0;
    if (row.height) return row.height;
    let height = 0;
    let columnHeight = 0;
    let colIndex = 0;
    for (let col of row.columns) {
        if (!col.type) columnHeight = 0;
        else if (col.type === ViewElement.SUBHEADLINE) {
            if (!col.content.image_left && !col.content.image_right)
                columnHeight = subHeadlineHeight;
            else if (rowIndex === 0 && colIndex === 1 && col.content.image_right && !col.content.image_left && lastViewElement === ViewElement.TITLE)
                columnHeight = subHeadlineHeight + 10;
            else
                columnHeight = subHeadlineHeightWithImg;
        } else if (col.type === ViewElement.ADDRESS) {
            columnHeight = addAddress(col, currentYPosition, marginLeft, 225);
        } else if (col.type === ViewElement.CONTACT_INFO) {
            columnHeight = addContactInfo(col, currentYPosition, marginLeft);
        } else if (col.type === ViewElement.TABLE) {
            columnHeight = addNestedTableRow(col, currentYPosition, marginLeft);
        } else if (col.type === SubElement.ROW_SEPERATOR) {
            columnHeight = spaceBetweenTables;
        }

        if (columnHeight > height)
            height = columnHeight;
        colIndex++;
    }
    row['height'] = height; // to avoid multiple calculations of the height
    return height;
}