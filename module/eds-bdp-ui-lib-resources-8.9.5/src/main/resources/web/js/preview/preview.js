let chartImages = [];
/**
 * Activate the Vue template engine.
 */
const app = new Vue({
    el: '#app',
    data: {
        content: [],
        header: {},
        footer: {}
    },
    updated: function () {
        console.debug("Vue: app content changed and view update finished")
    },
    beforeUpdate: function () {
        console.debug("Vue: before app content change")
    },
    mounted: function () {
        console.info("Vue: Mounted preview app");
    },
});

/**
 * Re-build the layout from given JSON data.
 */
function buildLayoutFromJsonData(json) {
    idx = 0
    console.info("Re-build the layout from given JSON data.");
    const data = parseJsonData(json);

    console.info("Initialize app to generate preview.");
    app.content = data.content;
    app.header = data.header;
    app.footer = data.footer;
    // using globally available object reserved for language.
    app.language = data.fontfamily;
}

/**
 * Parse JSON to JS object.
 */
function parseJsonData(json) {
    console.info("Parse JSON to JS object.");
    try {
        return JSON.parse(json);
    } catch (error) {
        console.error("Couldn't parse json data", error);
        throw error;
    }
}

function getContactInfo() {
    let contactInfo = [];
    let numberOfContactInfoBlocks = document.getElementsByName("inputAddressName").length;
    if (numberOfContactInfoBlocks === 1) {
        //report contains only dealer/manufacturer information
        contactInfo.push(getContactInfoByIndex(0, "website"));
    } else if (numberOfContactInfoBlocks > 1) {
        //report contains customer and dealer information
        contactInfo.push(getContactInfoByIndex(0, "customerNumber"));
        contactInfo.push(getContactInfoByIndex(1, "website"));
    }
    return JSON.stringify(contactInfo);
}

function getContactInfoByIndex(index, thirdFieldName) {
    let contactInfo = {
        'name': document.getElementsByName("inputAddressName")[index].value,
        'street': document.getElementsByName("inputAddressStreet")[index].value,
        'city': document.getElementsByName("inputAddressCity")[index].value,
        'telephone': document.getElementsByName("contactinfo-table")[index].rows[0].cells[1].childNodes[0].value,
        'email': document.getElementsByName("contactinfo-table")[index].rows[1].cells[1].childNodes[0].value
    };
    contactInfo[thirdFieldName] = document.getElementsByName("contactinfo-table")[index].rows[2].cells[1].childNodes[0].value;
    return contactInfo;
}