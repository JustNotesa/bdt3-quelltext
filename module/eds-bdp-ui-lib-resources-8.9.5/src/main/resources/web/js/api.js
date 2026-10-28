
/**
 * The document api is used by the Java side to interact with the web engine.
 */
document.api = {
    // build layout from given JSON data
    buildLayoutFromJsonData,

    // print the report preview to PDF
    printToPdf,

    // For development purposes.
    // Starts a pdf download of the currently displayed report
    downloadPdf,

    // get input fields from pdf address and contact form
    getContactInfo
};
