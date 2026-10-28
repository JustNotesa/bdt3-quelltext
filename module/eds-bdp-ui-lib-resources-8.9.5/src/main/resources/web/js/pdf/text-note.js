function addTextNote(text) {
    let height = 0;
    if (!text.content || text.content.trim() === '') return height;
    height += addFreeText(text.content, contentWidth, currentYPosition + height, marginLeft);
    return height;
}