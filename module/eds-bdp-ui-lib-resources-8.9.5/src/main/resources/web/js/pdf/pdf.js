window.jsPDF = window.jspdf.jsPDF
/**
 * Global variables for temporary storage
 */
let header;
let footer;
let currentYPosition = 0;
let lastViewElement;
let pages = [];
let amountOfPages = 0;
let doc;

/*****************************
 * Methods for PDF generation
 *****************************/

/**
 * Print the current HTML preview as a PDF document.
 */
async function printToPdf(size, margins = [marginTop, marginLeft, marginBottom, marginRight]) {
    console.info("Print the current HTML preview as a PDF document.");
    try {
        const content = app.content;
        header = app.header;
        footer = app.footer;
        return await createPDF(size, content, margins);
    } catch (e) {
        console.warn(e);
        console.warn(e.stack);
        throw e;
    }
}

/**
 * Downloads a pdf for test purposes. Can be run in browser terminal.
 */
async function downloadPdf() {
    const content = app.content;
    header = app.header;
    footer = app.footer;
    const pdf = await createPDF([pageWidth, pageHeight], content, [marginTop, marginLeft, marginBottom, marginRight]);
    const link = document.createElement('a')
    link.href = pdf
    link.download = 'report.pdf'
    link.click()
}

/**
 * Create PDF using the given json
 */
async function createPDF(size, content, margins) {
    [pageWidth, pageHeight] = size;
    [marginTop, marginLeft, marginBottom, marginRight] = margins;

    contentWidth = pageWidth - marginLeft - marginRight;
    contentHeight = pageHeight - marginTop - marginBottom;
    maxYPosition = marginTop + contentHeight;
    // first simulate PDF creation once to get page layout (page breaks)
    preCalculatePages(size, content);
    // then fill the pages with the actual content
    await writePages(size);
    // output the created PDF
    return doc.output('dataurlstring');
}

/**
 * Return empty initialization of jsPDF document with basic configuration
 */
function getInitializedDoc(size) {
    // noinspection JSPotentiallyInvalidConstructorUsage
    const newDoc = new jsPDF('p', 'pt', size);
    setCustomFonts(newDoc);
    newDoc.page = 1;
    return newDoc;
}

/**
 * Allocates the content to pages on given pagebreak rules
 * @param size an array [height, width]
 * @param {*} viewElements content of the pdf as json
 */
function preCalculatePages(size, viewElements) {
    console.info('PDF report: precalculating pages');
    doc = getInitializedDoc(size);
    currentYPosition = marginTop;
    amountOfPages = doc.internal.getNumberOfPages();
    addHeader(header, amountOfPages);
    pages = [];
    currentPage = 0;
    pages[currentPage] = [];
    for (let viewElement of viewElements) {
        breakInPages(viewElement);
    }
    if (footer !== null && typeof footer !== "undefined") {
        breakInPages(footer);
    }
}

/**
 * Writes the previous allocated content for each page
 */
async function writePages(size) {
    console.info('PDF report: writing pages');
    lastViewElement = {type: null};
    doc = getInitializedDoc(size);
    currentYPosition = marginTop;
    amountOfPages = doc.internal.getNumberOfPages();
    addBoschLogo(header);
    addHeader(header, amountOfPages);
    await writePage(pages[0]);
    for (let page = 1; page < pages.length; page++) {
        addNewPage();
        await writePage(pages[page]);
    }
    addFooter(footer);
}

/**
 * Writes the content of one page
 */
async function writePage(page) {
    for (let viewElement of page) {
        console.debug("Write to PDF page: " + JSON.stringify(viewElement).substring(0, 100) + " ...")
        if (viewElement.type === ViewElement.TITLE) {
            addTitle(viewElement);
        } else if (viewElement.type === ViewElement.SUBHEADLINE) {
            if (viewElement.image_left || viewElement.image_right) {
                await addSubheadline(viewElement, currentYPosition + (subHeadlineHeightWithImg - spaceBetweenViewElements), marginLeft, contentWidth);
                currentYPosition += subHeadlineHeightWithImg - spaceBetweenViewElements;
            } else {
                await addSubheadline(viewElement, currentYPosition, marginLeft);
            }
        } else if (viewElement.type === ViewElement.TABLE) {
            addTable(viewElement);
        } else if (viewElement.type === SubElement.HALF_PAGE) {
            await addHalfpages(viewElement);
        } else if (viewElement.type === ViewElement.UPDATE_BLOCK) {
            addUpdateBlockTable(viewElement);
        } else if (viewElement.type === SubElement.TEXT) {
            currentYPosition += addFreeText(viewElement.text);
        } else if (viewElement.type === ViewElement.STATISTICS) {
            await addStatistics(viewElement);
        } else if (viewElement.type === SubElement.CHECK_TABLE) {
            addChecktable(viewElement);
        } else if (viewElement.type === SubElement.TEST_TABLE) {
            addTestTable(viewElement);
        } else if (viewElement.type === ViewElement.TEXT_NOTE) {
            currentYPosition += addTextNote(viewElement);
        } else if (viewElement.type === ViewElement.CALLOUT) {
            currentYPosition += addCallout(viewElement);
        } else if (viewElement.type === ViewElement.BATTERY_CHARGE_TABLE) {
            currentYPosition += addBatteryChargeTable(viewElement);
        } else if (viewElement.type === ViewElement.BATTERY_CHARGE) {
            currentYPosition += addBatteryCharge(viewElement);
        } else if (viewElement.type === ViewElement.COLORED_TEXT_ICON) {
            currentYPosition += addColoredTextIcon(viewElement);
        }
        lastViewElement = viewElement.type;
        currentYPosition += spaceBetweenViewElements;
    }
}
