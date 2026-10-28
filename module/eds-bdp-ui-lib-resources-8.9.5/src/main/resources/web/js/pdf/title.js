/**
 * Add a title to the document
 */
function addTitle(title) {
    setFont(Font.HEADLINE);
    currentYPosition += getFontSizeToBaseline(Font.HEADLINE);
    doc.text(title.title, marginLeft, currentYPosition);
    currentYPosition += spaceBetweenViewElements - getFontSizeToBaseline(Font.HEADLINE);
    if(title.subtitle1) {
        setFont(Font.HINTLABEL);
        currentYPosition += getFontSizeToBaseline(Font.HINTLABEL);
        doc.text(title.subtitle1, marginLeft, currentYPosition);
        if(title.subtitle2) {
            let offsetWidth = doc.getTextWidth(title.subtitle1 + " ");
            setFont(Font.HINTVALUE);
            doc.text(title.subtitle2, marginLeft + offsetWidth, currentYPosition);
        }
        currentYPosition += spaceBetweenViewElements - getFontSizeToBaseline(Font.HINTLABEL);
    }
}