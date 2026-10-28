function addAddress(address, offsetTop = currentYPosition, offsetLeft = 0, width = contentWidth) {
    setFont(Font.VALUE);
    let value = splitTextToSize(address.content, width);
    return addKeyToTableCellLine(value, offsetTop, offsetLeft, Font.VALUE);
}

function addContactInfo(contactInfo, offsetTop = currentYPosition, offsetLeft = 0) {
    const space = 5;
    let height = [];

    // write key
    let key = [];
    key.push(contactInfo.content.key);
    let cntKeyElements = getCountOfNestedArrayElements(key);
    height[0] = addKeyToTableCellLine(key, offsetTop, offsetLeft);

    // write value
    let value = [];
    value.push(contactInfo.content.value);
    height[1] = addValueToTableCellLine(value, cntKeyElements, offsetTop, offsetLeft + contactColumnWidth[0] + space)

    return Math.max.apply(Math, height);
}