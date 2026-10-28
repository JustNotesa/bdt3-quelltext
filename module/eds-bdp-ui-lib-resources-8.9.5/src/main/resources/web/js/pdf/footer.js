/**
 * Create footer element and add it to document
 */
function addFooter(footer) {
    if (footer !== null && typeof footer !== "undefined") {
        const headline = footer.headline;
        const text = footer.text;
        addLine("continuous", marginLeft, currentYPosition, pageWidth - marginRight - marginLeft);
        currentYPosition += 10;

        addBase64Image(flow_app_icon, marginLeft, currentYPosition, imageHeight, imageWidth);
        addBase64Image(flow_app_qr_code, pageWidth - marginRight - imageWidth, currentYPosition, imageHeight, imageWidth);
        console.debug("Adding footer at (x=" + marginLeft + ",y=" + currentYPosition + "): " + headline)
        setFont(Font.SUBHEADLINE);
        doc.text(headline, marginLeft + 60, currentYPosition += 15, {
            maxWidth: pageWidth - marginRight - imageWidth - marginLeft - 60 - spaceBetweenViewElements
        });

        setFont(Font.LABEL);
        doc.text(text, marginLeft + 60, currentYPosition += 15, {
            maxWidth: pageWidth - marginRight - imageWidth - marginLeft - 60 - spaceBetweenViewElements
        });
    }
}

function calculateFooterHeight(footer) {
    let spaceHeight = spaceBetweenViewElements + 11;
    let allTextHeight = 15;

    let headlineHeight = getFontSize(Font.SUBHEADLINE) + jsPDFSpaceBetweenRows
    const rows = getRows(footer.text, pageWidth - marginRight - imageWidth - marginLeft - 60 - spaceBetweenViewElements);
    const textLineHeight = getFontSize(Font.LABEL) + jsPDFSpaceBetweenRows
    let textHeight = rows.length * textLineHeight

    allTextHeight += headlineHeight + textHeight

    return (imageHeight > allTextHeight) ? (imageHeight + spaceHeight) : (allTextHeight + spaceHeight);
}