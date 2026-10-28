/**
 * Create header element and add it to document
 */
function addHeader(header, amountOfPages) {
    const headline = amountOfPages + " | " + header.headline;
    console.debug("Adding header for " +amountOfPages + " pages at (x=" + marginLeft + ",y=" + currentYPosition + "): "  + headline)
    setFont(Font.PAGEINFO);
    doc.text(headline, marginLeft, currentYPosition + spaceBetweenViewElements + 6);
    if (Bosch_Supergraphic !== undefined) {
        const supergraphic_height = 5;
        const yPos = currentYPosition - supergraphic_height + (2 * spaceBetweenViewElements);
        addBase64Image(Bosch_Supergraphic, marginLeft, yPos, contentWidth, supergraphic_height);
    }
    currentYPosition += headerHeight + spaceBetweenViewElements;
}

/**
 * Called only once for the first page to place the Bosch logo
 */
function addBoschLogo(header) {
    if (header.logo !== undefined) {
        console.debug("Adding Bosch logo");
        const bosch_logo_width = 95;
        let logo = header.logo.trim();
        const dimensions = getImageDimensions(logo, bosch_logo_width);
        addBase64Image(logo, pageWidth - marginRight - dimensions.width, currentYPosition - (dimensions.height) + 21, dimensions.width, dimensions.height);
    }
}