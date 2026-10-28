const COLORED_TEXT_ICON_SIZE = 8
const COLORED_TEXT_ICON_PADDING = 5

function addColoredTextIcon(coloredTextIcon, offsetTop = currentYPosition, offsetLeft = marginLeft, width = contentWidth) {
    let height = calculateColoredTextIconHeight(coloredTextIcon, width);
    let colorName = 'black';

    let icon = null
    if (coloredTextIcon.level === textIconLevel.ERROR.description) {
        colorName = 'var(--bosch-red)';
        icon = error_outlined_icon
    } else if (coloredTextIcon.level === textIconLevel.SUCCESS.description) {
        colorName = 'var(--bosch-green-50)';
        icon = success_outlined_icon
    }
    let iconHeightWidth = COLORED_TEXT_ICON_SIZE + 2 * COLORED_TEXT_ICON_PADDING;
    if (coloredTextIcon.text && coloredTextIcon.text.trim() !== '') {
        addFreeText(coloredTextIcon.text, width - iconHeightWidth, offsetTop, offsetLeft, Font.LABEL, colorName);
    }

    let textWidth = width - COLORED_TEXT_ICON_SIZE - COLORED_TEXT_ICON_PADDING;
    if (icon != null) {
        addBase64Image(icon, offsetLeft + textWidth, offsetTop, COLORED_TEXT_ICON_SIZE, COLORED_TEXT_ICON_SIZE);
    }

    return height;
}

function calculateColoredTextIconHeight(coloredTextIcon, width = contentWidth) {
    let iconHeightWidth = COLORED_TEXT_ICON_SIZE + 2 * COLORED_TEXT_ICON_PADDING;
    let fontType = Font.LABEL;

    let textHeight = 0;
    let text = coloredTextIcon.text;
    if (text && text.trim() !== '') {
        const rows = getRows(text, width - iconHeightWidth);
        const lineHeight = getFontSize(fontType) + jsPDFSpaceBetweenRows;
        textHeight = rows.length * lineHeight;
    }

    return (textHeight > iconHeightWidth) ? textHeight : iconHeightWidth;
}