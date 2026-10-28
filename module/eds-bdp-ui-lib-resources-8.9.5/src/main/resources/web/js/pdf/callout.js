const CALLOUT_ICON_SIZE = 8
const CALLOUT_PADDING = 5
const CALLOUT_TEXT_WIDTH = contentWidth - CALLOUT_ICON_SIZE - 3 * CALLOUT_PADDING

function addCallout(callout) {
    let height = calculateCalloutHeight(callout);
    let backgroundColorName = 'white';
    if (callout.level === "ERROR") {
        backgroundColorName = 'red-90';
    }
    addColoredRect(backgroundColorName, marginLeft, currentYPosition, contentWidth, height);

    let offsetTop = currentYPosition + CALLOUT_PADDING;
    let offsetLeft = marginLeft + CALLOUT_PADDING;
    if (callout.level === "ERROR") {
        addBase64Image(error_outlined_black_icon, offsetLeft, offsetTop, CALLOUT_ICON_SIZE, CALLOUT_ICON_SIZE);
    }

    offsetLeft += CALLOUT_ICON_SIZE + CALLOUT_PADDING
    if (callout.text?.text && callout.text?.text.trim() !== '') {
        addFreeText(callout.text?.text, CALLOUT_TEXT_WIDTH, offsetTop, offsetLeft);
    }

    return height;
}

function calculateCalloutHeight(callout) {
    let iconHeight = 0;
    if (callout.level === "ERROR") {
        iconHeight = CALLOUT_ICON_SIZE;
    }

    let textHeight = 0;
    let text = callout.text?.text;
    if (text && text.trim() !== '') {
        const rows = getRows(text, CALLOUT_TEXT_WIDTH);
        const lineHeight = getFontSize(Font.LABEL) + jsPDFSpaceBetweenRows;
        textHeight = rows.length * lineHeight;
    }

    let height = (textHeight > iconHeight) ? textHeight : iconHeight;
    if (height > 0) {
        height += 2 * CALLOUT_PADDING;
    }
    return height;
}