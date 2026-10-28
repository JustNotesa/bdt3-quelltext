/*****************************
 * Global constants/variables for PDF generation
 *****************************/
/**
 * RGB colors as arrays
 */
const black = [0, 0, 0];
const lightgrey = [191, 192, 194];
const grey = [135, 135, 135];
const w50 = [223, 223, 224];
const red = [168, 0, 15];
const violet = [61, 26, 94];
const lightblue = [0, 107, 156];
const lightgreen = [89, 143, 23];
const yellow = [252, 175, 23];

/**
 * Bosch font types
 */
const Font = {
    PAGEINFO: 'page-info',
    HINTLABEL: 'hint-label',
    VALUE: 'value',
    SUBHEADLINE: 'sub-headline',
    HINTVALUE: 'hint-value',
    HEADLINE: 'headline',
    LABEL: 'label',
    BATTERYVALUE: 'battery-value'
};

/**
 * Fixed margins, sizes and other constants
 */
pageWidth = 595;
pageHeight = 842;
marginTop = 43;
marginBottom = 43;
marginLeft = 58;
marginRight = 57;
const spaceBetweenViewElements = 21; // due to measurment pdf
contentWidth = pageWidth - marginLeft - marginRight;
contentHeight = pageHeight - marginTop - marginBottom;
maxYPosition = marginTop + contentHeight;
const headerHeight = 42; // due to measurment pdf
const subHeadlineHeight = 21; // due to measurment pdf
const subHeadlineHeightWithImg = 63; // due to measurment pdf
const imageHeight = 50;
const imageWidth = 50;
const spaceBetweenRows = 3; // due to measurment pdf with jsPDFSpaceBetweenRows
const jsPDFSpaceBetweenRows = 1; // the space jspdf puts between two lines
const spaceBetweenTables = 5;

/**
 * Table column width in px
 */
const columnsWidth = [];
const spaceBetweenColumns = [];
// two columns
columnsWidth[2] = [];
columnsWidth[2][0] = 130;
columnsWidth[2][1] = 90;

spaceBetweenColumns[2] = 5;
// three columns
columnsWidth[3] = [];
columnsWidth[3][0] = 45;
columnsWidth[3][1] = 180;
columnsWidth[3][2] = 225;

spaceBetweenColumns[3] = 15;
// four columns
columnsWidth[4] = [];
columnsWidth[4][0] = 75;
columnsWidth[4][1] = 75;
columnsWidth[4][2] = 105;
columnsWidth[4][3] = 180;

spaceBetweenColumns[4] = 15;

// if moreWidth is set, then we want to have all the space to the right end of contentWidth
const additionalWidth = contentWidth - columnsWidth[2][0] - columnsWidth[2][1];

//updateblock table
const updatetableColumnsWidth = [];
updatetableColumnsWidth[0] = 45;
updatetableColumnsWidth[1] = 120;
updatetableColumnsWidth[2] = 185;

const updatetableSpaceBetweenColumns = 15;

// contactinfo table
const contactColumnWidth = [];
contactColumnWidth[0] = 70;
contactColumnWidth[1] = 170;

// inspection results
const inspectionHeaderHeight = 21; // due to measurment pdf 
const inspectionColumnsWidth = [];
inspectionColumnsWidth[0] = 382;
inspectionColumnsWidth[1] = 16;
inspectionColumnsWidth[2] = 16;
inspectionColumnsWidth[3] = 16;
const inspectionSpaceBetweenColumns = 15;
const inspectionSpaceBetweenRows = 5;

// test protocol
const testProtocolSpaceBetweenTests = 15;
const testProtocolWidth = 305;
const testTableSpaceBetweenElements = 10;
const testTableSpaceBetweenColumns = 5;
const testTableColumnsWidth = [];
testTableColumnsWidth[0] = 130;
testTableColumnsWidth[1] = 170;
const testProtocolNoteHeaderWidth = 130;

/**
 * statistics measurements
 */
const maxBarHeight = 140;
const minBarHeight = 5;
const barWidth = 15;
const spaceBetweenBars = 10;
const groupWidth = (2 * barWidth) + (3 * spaceBetweenBars);
const spaceBetweenChartAndLegend = 10;
const offsetLeftLegend = 30;

const textIconLevel = Object.freeze({
    ERROR: Symbol("ERROR"),
    SUCCESS: Symbol("SUCCESS")
});