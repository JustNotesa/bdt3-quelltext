/*****************************
 * Global helper functions
 *****************************/

/**
 * Add a new page with initial header and footer
 */
function addNewPage() {
    doc.addPage();
    doc.page++;
    amountOfPages++;
    currentYPosition = marginTop;
    addHeader(header, amountOfPages);
}

/*****************************
 * Text helper functions
 *****************************/

function getRows(text, width) {
    let linebreaks = text.split("\n");
    let lines = [];
    for (let line of linebreaks) {
        lines = lines.concat(splitTextToSize(line, width));
    }
    return lines;
}

function splitTextToSize(text, width) {
    let calculatedWidth = doc.getTextWidth(text);
    if (calculatedWidth > width) {
        let lines = [];
        let splittedText = text.split(' ');
        let currentLine = "";

        for (let i = 0; i < splittedText.length; i++) {
            let textPart = splittedText[i];
            if (doc.getTextWidth(currentLine + " " + textPart) < width) {
                currentLine += textPart + " ";
            } else {
                if (doc.getTextWidth(textPart) < width) {
                    if (currentLine !== "") {
                        lines.push(currentLine);
                    }
                    currentLine = textPart + " ";
                } else {
                    let wordParts = splitWordToLines(textPart, width);
                    // add currentLine before textPart if text part
                    // was splitted to multiple lines
                    if (wordParts.length > 1 && currentLine !== "") {
                        wordParts = splitWordToLines(currentLine + textPart, width)
                        currentLine = "";
                    }
                    // make sure that there is no linebreak before the next textPart
                    // if the last wordParts element is smaller than the width
                    if (doc.getTextWidth(wordParts[wordParts.length - 1]) < width
                        && i < (splittedText.length - 1)) {
                        currentLine = wordParts.pop() + " ";
                    }
                    lines.push(wordParts);
                }
            }
        }
        if (currentLine !== "") {
            lines.push(currentLine);
        }

        return lines;

    } else return [text];
}

function splitWordToLines(word, width) {
    let calculatedWidth = doc.getTextWidth(word);
    let splittedText = [];
    let tmp = "";
    while (calculatedWidth > width) {
        for (let i = 2; doc.getTextWidth(word.substring(0, i)) < width; i++) {
            tmp = word.substring(0, i);
        }
        splittedText.push(tmp);
        word = word.slice(tmp.length, word.length);
        calculatedWidth = doc.getTextWidth(word);
    }
    splittedText.push(word);
    return splittedText;
}

function calcTextWidth(text, font) {
    setFont(font);
    return doc.getTextWidth(text);
}

function addFreeText(text, width = contentWidth, offsetTop = currentYPosition, offsetLeft = marginLeft, font = Font.LABEL, colorName = 'black') {
    setFont(font);

    if (colorName !== 'black') {
        let color = getRGBColor(colorName);
        doc.setTextColor(color[0], color[1], color[2]);
    }

    let lines = getRows(text, width);
    let textHeight = addTableCellLine(lines, offsetTop, offsetLeft, font)

    if (colorName !== 'black') {
        let defaultColor = getRGBColor('black');
        doc.setTextColor(defaultColor[0], defaultColor[1], defaultColor[2]);
    }

    return textHeight;
}

function replaceTabWithWhitespace(text) {
    if (typeof text === 'string') {
        // use two whitespaces as tab since lib sets approximately this space for leading tabs in css
        return text.replace(/\t/g, "  ")
    } else {
        console.warn("Couldn't fix whitespaces in text '" + text + "'. Object type is " + typeof text)
        return text
    }

}

/*****************************
 * Font and Color helper functions
 *****************************/

/**
 * Add fonts to document
 */
function setCustomFonts(doc) {
    const language = app.language;
    switch (language) {
        case "CHINESE":
            // import Fonts as Base64
            doc.addFileToVFS('BoschSans-CHS-BoldRegular.ttf', BoschSans_CHS_Bold);
            doc.addFont('BoschSans-CHS-BoldRegular.ttf', 'BoschSans-CHS-Bold', 'normal');
            doc.addFileToVFS('BoschSans-CHS-NormalRegular.ttf', BoschSans_CHS_Regular);
            doc.addFont('BoschSans-CHS-NormalRegular.ttf', 'BoschSans-CHS-Regular', 'normal');
            doc.addFileToVFS('BoschSans-CHS-BoldRegular.ttf', BoschSans_CHS_Medium);
            doc.addFont('BoschSans-CHS-BoldRegular.ttf', 'BoschSans-CHS-Medium', 'normal');
            doc.addFileToVFS('BoschSans-CHS-NormalRegular.ttf', BoschSans_CHS_Light);
            doc.addFont('BoschSans-CHS-NormalRegular.ttf', 'BoschSans-CHS-Light', 'normal');
            break;
        case "TAIWANESE":
            // import Fonts as Base64
            doc.addFileToVFS('BoschSans-CHT-BoldRegular.ttf', BoschSans_CHT_Bold);
            doc.addFont('BoschSans-CHT-BoldRegular.ttf', 'BoschSans-CHT-Bold', 'normal');
            doc.addFileToVFS('BoschSans-CHT-NormalRegular.ttf', BoschSans_CHT_Regular);
            doc.addFont('BoschSans-CHT-NormalRegular.ttf', 'BoschSans-CHT-Regular', 'normal');
            doc.addFileToVFS('BoschSans-CHT-BoldRegular.ttf', BoschSans_CHT_Medium);
            doc.addFont('BoschSans-CHT-BoldRegular.ttf', 'BoschSans-CHT-Medium', 'normal');
            doc.addFileToVFS('BoschSans-CHT-NormalRegular.ttf', BoschSans_CHT_Light);
            doc.addFont('BoschSans-CHT-NormalRegular.ttf', 'BoschSans-CHT-Light', 'normal');
            break;
        case "JAPANESE":
            doc.addFileToVFS('BoschSans-JP-BoldRegular.ttf', BoschSans_JP_Bold);
            doc.addFont('BoschSans-JP-BoldRegular.ttf', 'BoschSans-JP-Bold', 'normal');
            doc.addFileToVFS('BoschSans-JP-NormalRegular.ttf', BoschSans_JP_Regular);
            doc.addFont('BoschSans-JP-NormalRegular.ttf', 'BoschSans-JP-Regular', 'normal');
            doc.addFileToVFS('BoschSans-JP-BoldRegular.ttf', BoschSans_JP_Medium);
            doc.addFont('BoschSans-JP-BoldRegular.ttf', 'BoschSans-JP-Medium', 'normal');
            doc.addFileToVFS('BoschSans-JP-NormalRegular.ttf', BoschSans_JP_Light);
            doc.addFont('BoschSans-JP-NormalRegular.ttf', 'BoschSans-JP-Light', 'normal');
            break;
        case "KOREAN":
            doc.addFileToVFS('BoschSans-KO-BoldRegular.ttf', BoschSans_KO_Bold);
            doc.addFont('BoschSans-KO-BoldRegular.ttf', 'BoschSans-KO-Bold', 'normal');
            doc.addFileToVFS('BoschSans-KO-NormalRegular.ttf', BoschSans_KO_Regular);
            doc.addFont('BoschSans-KO-NormalRegular.ttf', 'BoschSans-KO-Regular', 'normal');
            doc.addFileToVFS('BoschSans-KO-BoldRegular.ttf', BoschSans_KO_Medium);
            doc.addFont('BoschSans-KO-BoldRegular.ttf', 'BoschSans-KO-Medium', 'normal');
            doc.addFileToVFS('BoschSans-KO-NormalRegular.ttf', BoschSans_KO_Light);
            doc.addFont('BoschSans-KO-NormalRegular.ttf', 'BoschSans-KO-Light', 'normal');
            break;
        case "DEFAULT":
        default:
            // the default languages will be added anyhow.
            break;
    }
    // add the default fonts in any case
    doc.addFileToVFS('BoschSans-Bold-normal.ttf', BoschSans_Bold);
    doc.addFont('BoschSans-Bold-normal.ttf', 'BoschSans-Bold', 'normal');
    doc.addFileToVFS('BoschSans-Regular-normal.ttf', BoschSans_Regular);
    doc.addFont('BoschSans-Regular-normal.ttf', 'BoschSans-Regular', 'normal');
    doc.addFileToVFS('BoschSans-Medium-normal.ttf', BoschSans_Medium);
    doc.addFont('BoschSans-Medium-normal.ttf', 'BoschSans-Medium', 'normal');
    doc.addFileToVFS('BoschSans-Light-normal.ttf', BoschSans_Light);
    doc.addFont('BoschSans-Light-normal.ttf', 'BoschSans-Light', 'normal');
}

function setFont(fontType) {
    const language = app.language;
    switch (language) {
        case "CHINESE":
            setFontFamily(fontType, "CHS");
            break;
        case "TAIWANESE":
            setFontFamily(fontType, "CHT");
            break;
        case "JAPANESE":
            setFontFamily(fontType, "JP");
            break;
        case "KOREAN":
            setFontFamily(fontType, "KO");
            break;
        default:
            setFontFamily(fontType, "");
            break;
    }
}

function setFontFamily(fontType, languageCode) {
    // use empty language code for default font face
    const langCode = (languageCode.length === 0) ? "" : languageCode + "-";

    if (fontType === Font.PAGEINFO) {
        doc.setFont('BoschSans-' + langCode + 'Regular');
    } else if (fontType === Font.HINTLABEL) {
        doc.setFont('BoschSans-' + langCode + 'Medium');
    } else if (fontType === Font.VALUE) {
        doc.setFont('BoschSans-' + langCode + 'Medium');
    } else if (fontType === Font.SUBHEADLINE) {
        doc.setFont('BoschSans-' + langCode + 'Bold');
    } else if (fontType === Font.BATTERYVALUE) {
        doc.setFont('BoschSans-' + langCode + 'Bold');
    } else if (fontType === Font.HINTVALUE) {
        doc.setFont('BoschSans-' + langCode + 'Bold');
    } else if (fontType === Font.HEADLINE) {
        doc.setFont('BoschSans-' + langCode + 'Light');
    } else if (fontType === Font.LABEL) {
        doc.setFont('BoschSans-' + langCode + 'Light');
    }

    doc.setFontSize(getFontSize(fontType));
}

function getFontSize(fontType) {
    if (fontType === Font.PAGEINFO) {
        return 7.5; // due to measurement pdf
    } else if (fontType === Font.HINTLABEL) {
        return 7.5;
    } else if (fontType === Font.VALUE) {
        return 9;
    } else if (fontType === Font.SUBHEADLINE) {
        return 9;
    } else if (fontType === Font.HINTVALUE) {
        return 7.5;
    } else if (fontType === Font.HEADLINE) {
        return 18;
    } else if (fontType === Font.LABEL) {
        return 9;
    } else if (fontType === Font.BATTERYVALUE) {
        return 12;
    }
}

function addColoredRect(colorName, x, y, width, height) {
    let color = getRGBColor(colorName);
    doc.setFillColor(color[0], color[1], color[2]);
    doc.rect(x, y, width, height, "F");
}

function getRGBColor(colorName) {
    // Bosch defined color values
    if (colorName === 'red') {
        return [168, 0, 15]; // #A8000F
    } else if (colorName === 'green') {
        return [89, 143, 23]; // #598F17
    } else if (colorName === 'light-grey') {
        return [191, 192, 194]; // #BFC0C2
    } else if (colorName === 'grey-80') {
        return [193, 199, 204]; // #C1C7CC
    } else if (colorName === 'red-40') {
        return [190, 0, 4]; // #BE0004
    } else if (colorName === 'red-50') {
        return [237, 0, 7]; // #ED0007
    } else if (colorName === 'red-90') {
        return [255, 217, 217]; // #FFD9D9
    } else if (colorName === 'green-50') {
        return [0, 136, 74]; // #00884A
    } else if (colorName === 'white') {
        return [255, 255, 255]; // #FFFFFF
    }
    return [0, 0, 0]; // default is black #000000
}

function getFontSizeToBaseline(fontType) {
    switch (fontType) {
        case Font.HEADLINE:
            return 14;
        case Font.BATTERYVALUE:
            return 9;
        case Font.SUBHEADLINE:
        case Font.LABEL:
        case Font.VALUE:
            return 7;
        case Font.HINTLABEL:
        case Font.HINTVALUE:
            return 5.5;
        case Font.PAGEINFO:
        default:
            return 6;
    }
}

/*****************************
 * Image/Icon helper functions
 *****************************/

/**
 * Add Base64 image to document, prepare base64 string
 */
function addBase64Image(dataURL, x, y, width, height) {
    const fixedDataURL = dataURL.replace(/[\r\n]/g, "");
    if (isNaN(x)) {
        console.warn("x is NaN for dataURL=" + dataURL, x)
    }
    if (isNaN(y)) {
        console.warn("y is NaN for dataURL=" + dataURL, y)
    }

    doc.addImage(fixedDataURL, 'PNG', x, y, width, height, '', 'FAST');
}

/**
 * Get height and width of base64 image
 */
function getImageDimensions(base64, maxWidth, maxHeight) {
    base64 = base64.split(',')[1];
    let header = base64.slice(0, 50);
    let uint8 = Uint8Array.from(atob(header), c => c.charCodeAt(0));
    let dataView = new DataView(uint8.buffer, 0, 28);
    let width = dataView.getInt32(16);
    let height = dataView.getInt32(20);
    let widthRatio;
    let heightRatio;

    if (maxWidth !== undefined && maxWidth < width) {
        widthRatio = maxWidth / width;
    }
    if (maxHeight !== undefined && maxHeight < height) {
        heightRatio = maxHeight / height;
    }
    if ((widthRatio !== undefined && heightRatio === undefined) || (widthRatio !== undefined && widthRatio < heightRatio)) {
        width = maxWidth;
        height = height * widthRatio;
    }
    if ((heightRatio !== undefined && widthRatio === undefined) || (heightRatio !== undefined && heightRatio < widthRatio)) {
        height = maxHeight;
        width = width * heightRatio;
    }

    return {width, height};
}

/**
 * Returns true if this table contains other table elements.
 * @param table
 * @returns {boolean}
 */
function hasNested(table) {
    for (let row of table.rows) {
        for (let cell of row.columns) {
            if (cell.type === ViewElement.TABLE || cell.type === ViewElement.CONTACT_INFO) {
                return true;
            }
        }
    }
    return false;
}