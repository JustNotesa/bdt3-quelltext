const addSubheadline = async (subheadline, offsetTop = currentYPosition, offsetLeft = 0, width = contentWidth) => {
  let contentHeight = 0;
  const imageWidth = 50;
  const spaceToImg = 5;
  const baseLine = getFontSizeToBaseline(Font.SUBHEADLINE);
  setFont(Font.SUBHEADLINE);
  let text = [];

  if (subheadline.image_left) {
    text = splitTextToSize(subheadline.text, width - imageWidth - spaceToImg);
    doc.text(text, offsetLeft + imageWidth + spaceToImg, offsetTop + baseLine);
    if (subheadline.special_state) {
      addSpecialState(subheadline.special_state, offsetLeft + width, offsetTop + baseLine);
    }
    const dimensionsImgLeft = await getImageDimensionsScaled(subheadline.image_left, null, imageWidth)
    addBase64Image(subheadline.image_left, offsetLeft, offsetTop + baseLine - dimensionsImgLeft.height - 1, dimensionsImgLeft.width, dimensionsImgLeft.height);
  } else if (subheadline.image_right) {
    text = splitTextToSize(subheadline.text, width - imageWidth - spaceToImg);
    doc.text(text, offsetLeft, offsetTop + baseLine);
    if (subheadline.special_state) {
      addSpecialState(subheadline.special_state, offsetLeft + width - imageWidth - spaceToImg, offsetTop + baseLine);
    }
    const dimensionsImgRight = await getImageDimensionsScaled(subheadline.image_right, 50, 100)
    addBase64Image(subheadline.image_right, offsetLeft + width - dimensionsImgRight.width, offsetTop + baseLine - dimensionsImgRight.height - 1, dimensionsImgRight.width, dimensionsImgRight.height);
  } else {
    text = splitTextToSize(subheadline.text, width);
    doc.text(text, offsetLeft, offsetTop + baseLine);
    if (subheadline.special_state) {
      addSpecialState(subheadline.special_state, offsetLeft + width, offsetTop + baseLine);
    }
  }
  contentHeight += baseLine * text.length;
  let lineHeight = addLine(subheadline.line, offsetLeft, offsetTop + contentHeight + 3, width);
  contentHeight += lineHeight + 3;
  if (contentHeight < spaceBetweenViewElements) {
    return subHeadlineHeight;
  } else {
    return contentHeight + 9;
  }
}

function parseImage(imageBase64) {
  return new Promise((resolve, _) => {
    const i = new Image();
    i.onload = () => {
      resolve({width: i.width, height: i.height});
    }
    i.src = imageBase64;
  });
}

const getImageDimensionsScaled = async (dataUrl, newHeight, newWidth) => {
  const image = await parseImage(dataUrl)

  let scale = 1.0;
  if (newHeight && newWidth) {
    const verScale = image.height / newHeight;
    const horScale = image.width / newWidth;
    if ((1.0 <= horScale) || (1.0 <= verScale)) {
      scale = Math.max(horScale, verScale);
    } else {
      scale = Math.min(horScale, verScale);
    }
  } else if (newHeight) {
    scale = image.height / newHeight;
  } else if (newWidth) {
    scale = image.width / newWidth;
  }
  const scaledWidth = image.width / scale;
  const scaledHeight = image.height / scale;
  return {
    width: scaledWidth,
    height: scaledHeight
  }
}


const addSpecialState = (specialState, maxXPosition, offsetTop) => {
  const width = doc.getTextWidth(specialState);
  setFont(Font.VALUE);
  doc.text(specialState, maxXPosition - width, offsetTop);
}
const addLine = (type = 'continuous', offsetLeft = 0, offsetTop = 0, width = contentWidth) => {
  setFont(Font.LABEL);
  const lineHeight = 0.25;
  doc.setLineWidth(lineHeight);
  if (type === 'continuous') {
    doc.line(offsetLeft, offsetTop + lineHeight, offsetLeft + width, offsetTop + lineHeight);
  } else if (type === 'dashed') {
    const lengthOfDash = 3;
    addDashedLine(lengthOfDash, offsetLeft, offsetTop + lineHeight, offsetLeft + width, offsetTop + lineHeight);
  }
  return lineHeight;
}
const addDashedLine = (lengthOfDash, xStart, yStart, xDest, yDest) => {
  const dX = Math.abs(xDest - xStart);
  const dY = Math.abs(yDest - yStart);
  const totalLength = computeDistance(dX, dY);
  const numberOfDashes = totalLength / lengthOfDash;
  let lengthOfDashForOddNumberOfDashes = totalLength / Math.floor(numberOfDashes);
  if (isEven(Math.floor(numberOfDashes))) {
    lengthOfDashForOddNumberOfDashes = totalLength / Math.ceil(numberOfDashes);
  }
  const dXPerDash = lengthOfDashForOddNumberOfDashes * (dX / totalLength);
  const dyPerDash = lengthOfDashForOddNumberOfDashes * (dY / totalLength);
  for (let x = xStart, y = yStart; x < xDest && y <= yDest; x = x + 2 * dXPerDash, y + dyPerDash) {
    doc.line(x, y, x + dXPerDash, y + dyPerDash);
  }
}
const isEven = (n) => {
  return n % 2;
}
const computeDistance = (dX, dY) => {
  return Math.sqrt(Math.pow(dX, 2) + Math.pow(dY, 2));
}
