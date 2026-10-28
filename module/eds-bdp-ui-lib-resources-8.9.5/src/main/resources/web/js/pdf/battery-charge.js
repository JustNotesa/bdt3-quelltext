function addBatteryChargeTable(batteryChargeTable, offsetTop = currentYPosition, offsetLeft = marginLeft) {
    let currentLeftOffset = offsetLeft;
    for (let i = 0; i < batteryChargeTable.charges.length; i++) {
        addBatteryCharge(batteryChargeTable.charges[i], offsetTop, currentLeftOffset);
        currentLeftOffset += calculateBatteryChargeWidth(batteryChargeTable.charges[i]);

        if ((i + 1) < batteryChargeTable.charges.length) {
            currentLeftOffset += 21;
        }
    }

    return getBatteryChargeHeight();
}

function addBatteryCharge(batteryCharge, offsetTop = currentYPosition, offsetLeft = marginLeft) {
    let batteryChargeWidth = calculateBatteryChargeWidth(batteryCharge);
    offsetTop += addFreeText(batteryCharge.title, batteryChargeWidth, offsetTop, offsetLeft, Font.VALUE);

    offsetTop += 12; // spacer

    let imageWidth = calculateBatteryChargeIconWidth(batteryCharge),
        imageHeight = Math.round(Math.sqrt(batteryCharge.capacityPercentage / 100) * BATTERY_CHARGE_IMAGE_HEIGHT),
        additionalImageOffsetTop = BATTERY_CHARGE_IMAGE_HEIGHT - imageHeight,
        image = batteryCharge.isGrey ? bct_battery_grey_icon : bct_battery_blue_icon;
    if (imageWidth > 0 && imageHeight > 0) {
        addBase64Image(image, offsetLeft, offsetTop + additionalImageOffsetTop, imageWidth, imageHeight);
    }

    offsetLeft += imageWidth + 10;

    let textWidth = batteryChargeWidth - imageWidth - 10,
        percentageText = batteryCharge.capacityPercentage + "%",
        percentageTextWidth = calcTextWidth(percentageText, Font.BATTERYVALUE),
        percentageTextHeight = getFontSize(Font.BATTERYVALUE),
        whText = "(" + batteryCharge.capacityWh + ")",
        whTextWidth = calcTextWidth(whText, Font.VALUE),
        whTextHeight = getFontSize(Font.VALUE);

    offsetTop += (BATTERY_CHARGE_IMAGE_HEIGHT - percentageTextHeight - whTextHeight);
    let textColor = batteryCharge.isGrey ? 'grey-80' : 'black';
    addFreeText(percentageText, percentageTextWidth, offsetTop, offsetLeft + (textWidth - percentageTextWidth) / 2, Font.BATTERYVALUE, textColor);
    addFreeText(whText, whTextWidth, offsetTop + percentageTextHeight, offsetLeft + (textWidth - whTextWidth) / 2, Font.LABEL, textColor);

    return getBatteryChargeHeight();
}

function getBatteryChargeHeight() {
    return BATTERY_CHARGE_IMAGE_HEIGHT + getFontSize(Font.VALUE) + 12;
}

function calculateBatteryChargeIconWidth(batteryCharge) {
    // initial scaling factor * percentage scaling * image (file) width
    return Math.round((BATTERY_CHARGE_IMAGE_HEIGHT / 146) * Math.sqrt(batteryCharge.capacityPercentage / 100) * 80);
}

function calculateBatteryChargeWidth(batteryCharge) {
    let sizeHeading = calcTextWidth(batteryCharge.title, Font.VALUE);
    let sizePercentage = calcTextWidth(batteryCharge.capacityPercentage + "%", Font.BATTERYVALUE);
    let sizeWh = calcTextWidth("(" + batteryCharge.capacityWh + ")", Font.LABEL);
    let sizeIconWithText = calculateBatteryChargeIconWidth(batteryCharge) + 10 + Math.max(sizePercentage, sizeWh);
    return (sizeHeading > sizeIconWithText) ? sizeHeading : sizeIconWithText;
}