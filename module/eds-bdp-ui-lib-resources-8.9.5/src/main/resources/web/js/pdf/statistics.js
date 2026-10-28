async function addStatistics(statistics) {
  if (statistics.subheadline) {
    if (statistics.subheadline.image_left || statistics.subheadline.image_right) {
      await addSubheadline(statistics.subheadline, currentYPosition + (subHeadlineHeightWithImg - spaceBetweenViewElements), marginLeft, contentWidth);
      currentYPosition += spaceBetweenViewElements + subHeadlineHeightWithImg - spaceBetweenViewElements;
    } else {
      await addSubheadline(statistics.subheadline, currentYPosition, marginLeft);
      currentYPosition += spaceBetweenViewElements;
    }
  }
  if (statistics.text) {
    currentYPosition += addFreeText(statistics.text.text);
    currentYPosition += spaceBetweenTables;
  }
  if (statistics.table) {
    addTable(statistics.table);
    currentYPosition += spaceBetweenTables;
  }
  if (statistics.chart) {
    currentYPosition += addChart(statistics.chart);
  }
}

function addChart(chart) {
  addBase64Image(chart.image, marginLeft, currentYPosition, chart.image_width, chart.image_height);
  return chart.image_height
}
