# Bosch eBike Diagnostic PDF Report

1. [Description](#description)
2. [Development](#development)
    1. [Run test app in IntelliJ IDEA](#run-in-intellij)
    2. [Livereload with IntelliJ IDEA](#livereload-intellij)
    3. [Obsolete - Livereload dev webserver](#livereload-webserver)
    4. [Javascript logs in IntelliJ console](#js-log)
3. [How to add a new element](#new-element)
    1. [New content in json](#new-element-json)
    2. [How to add a new element to preview](#new-element-preview)
    3. [How to add a new element to pdf](#new-element-pdf)
    4. [Example PR for new element](#new-element-pr)
4. [Lessons Learned](#lessons-learned)
5. [Libraries](#lib)

## Description <div id='description'/>

Visualization of a preview of a PDF and creating a PDF file based on well-formed JSON inputs.

/!\ the JSON validation is done in Java.

![](doc\structure.png)

## Development <div id='development'/>

Required: at least Java 11.0.7

### Run test app in IntelliJ IDEA <div id='run-in-intellij'/>

1. Run `DiagnosticReportViewTestApp.java`
2. Edit `DiagnosticReportViewTestApp` run configuration
    1. click 'Modify options' dropdown
    2. add VM options
    3. enter the SDK to your module path and the used modules (Windows example, replace path to javafx sdk):   
       `--enable-preview --module-path C:\path\to\SDK\javafx-sdk-11.0.2\lib --add-modules=javafx.swing,javafx.graphics,javafx.fxml,javafx.media,javafx.web --add-exports javafx.graphics/com.sun.javafx.sg.prism=ALL-UNNAMED`
3. Run `DiagnosticReportViewTestApp.java`

### Livereload with IntelliJ IDEA <div id='livereload-intellij'/>

Setup: Nothing to do here as far as we know

Start debugging:

1. set your breakpoints in IntelliJ in the JavaScript - Files you want to stop [optional]
2. search for the file index.html
3. right-click on the file and select `Debug 'index.html'` ![](doc\intelliJStartDebug.png)
4. the default browser will now be started (takes a little time)
5. go back to IntelliJ and define in the `Console` a variable e.g. `var x={...}` replace `{...}` e.g. with the content
   from [example1.json] (Alternatively you can use the console of the browser - e.g. Ctrl + Shift + J in Chrome)
6. now call the JavaScript method `document.api.buildLayoutFromJsonData(JSON.stringify(x))` in the Console of IntelliJ
7. debugger should now stop at your breakpoints

If you want that IntelliJ uses another browser then:

1. Right-click on the file and select `Modify run configurations`
2. change the selected Browser ![](doc\intelliJChangeBrowser.png)

### Livereload dev webserver (Obsolete) <div id='livereload-webserver'/>

Easier way is to do it in IntelliJ see [Livereload with IntelliJ IDEA](#livereload-intellij)

Setup:

* install python
* launch a terminal
* navigate to your local path for `\bdp\bdp-ui\src\main\resources\web`
* start a webserver `python -m http.server`
* if python can not be found you may need to specify the path to the python installation

Browser:

* Go to `http://localhost:8000/`
* open the developer tools
* open the console
* `x = {...}` replace ... e.g. with the content from example.json
* `document.api.buildLayoutFromJsonData(JSON.stringify(x))`
* `document.api.downloadPdf()`

Example view of browser developer tools:
![](doc\DeveloperToolBrowser.png)

### Javascript logs in IntelliJ console <div id='js-log'/>

* use e.g. `console.log("some text");` in the javascript code
* you could also use `console.debug()`, `console.info`, `warn` and `error` as log levels
* for debug messages in the test view application, set the Logback logging level to "DEBUG" in the file logback.xml:
    ```
   <logger name="com.bosch.ebike.diagnostic.bdp.ui.view.report" level="DEBUG"/>
   ```
* for DEBUG messages in the whole BDP application, add the previous line to the `logback.xml` in the bdp-controlservice
  project.

## How to add a new element <div id='new-element'/>

### New content in json <div id='new-element-json'/>

- update [report.schema.json]
    - add the new element; e.g.
      ```
      "supportmodes": {
           "required": ["type", "supportModeTable", "miscellaneous"],
           "properties": {
              ...
      ```
    - add a reference  `"$ref": "#/definitions/supportmodes"`
- add the new element in [ViewElement.js]
    - this will be the id that can be used in the preview/pdf js files
    - e.g. `SUPPORT_MODES: 'supportmodes'` (use the same writing as in [report.schema.json])
- add a check for the new content in `BdpJsonValidation.java`
- update [example1.json] for testing with the Demo Application
- update css files if necessary (`screen.css`, `screen_jp.css`, `screen_chs.css`, `screen_cht.css`, `screen_ko.css`)

### How to add a new element to preview <div id='new-element-preview'/>

- create a new js file in the preview folder
- most likely you can reuse everything from the other js files except for the `template` section and the component name
- ***the component name in the js file has to be all lowercase otherwise it won't be executed***
    - for more details see section [Lessons Learned](#lessons-learned)
- add the layout and content in the `template` section
- add the new component and files to `index.html`, `index_jp.html`, `index_chs.html`, `index_cht.html`
  and `index_ko.html`
    - example: add new component:
        ```
      <supportmodes-component class="view-elements" v-if="viewElement.type === ViewElement.SUPPORT_MODES"
      :supportmodes="viewElement"></supportmodes-component>
        ```
    - example: add new files:
      ```
      <script src="js/preview/supportmodes.component.js"></script>
      ```

### How to add a new element to PDF <div id='new-element-pdf'/>

- add a new js file in the pdf folder if necessary, but most likely you can reuse a lot of the existing methods
    - this new file should contain helper functions for the new element
    - e.g. `text-note.js`
- update `pagebreak.js`
    - this is used to calculate the height of the elements and determine when a pagebreak should occur
- update `pdf.js`
    - add new element if necessary
- add the new file(s) to `index.html`, `index_jp.html`, `index_chs.html`, `index_cht.html`  and `index_ko.html` e.g.:
  ```
  <script src="js/preview/supportmodes.component.js"></script>
  ```

### Example PR for new element <div id='new-element-pr'/>

- pull request from 10/2021 for adding support mode element to preview and
  pdf: https://dev-bosch.com/bitbucket/projects/BES3/repos/bdp/pull-requests/3665/overview

## Lessons Learned <div id='lessons-learned'/>

- the Vue component name in the js file has to be all lowercase (kebab-case), otherwise it won't be executed:
    - `Vue.component('supportmodes-component', {...` will work
    - `Vue.component('supportModes-component', {...` will ***not*** work
    - see the [Vue component guide](https://v2.vuejs.org/v2/guide/components-registration.html#Name-Casing) for more
      details
- do not forget to add all new files (including images) to
    - [index.html]
    - [index_jp.html]
    - [index_chs.html]
    - [index_cht.html]
    - [index_ko.html]

## Libraries <div id='lib'/>

- [JSPDF] - Client-side JavaScript PDF generation for everyone
- [jsPDF-CustomFonts] - jsPDF plugin for embedding custom fonts
- [vue.js] - JavaScript framework for dynamically loading data to HTML
- [chart.js] - JavaScript framework for creating charts
- [vue-chart.js] - JavaScript framework for using chart.js with vue.js

[JSPDF]: <https://github.com/MrRio/jsPDF>

[jsPDF-CustomFonts]: <https://github.com/sphilee/jsPDF-CustomFonts-support>

[vue.js]: <https://vuejs.org>

[chart.js]: <https://www.chartjs.org>

[vue-chart.js]: <https://vue-chartjs.org/#/>

[index.html]: <web/index.html>

[index_jp.html]: <web/index_jp.html>

[index_chs.html]: <web/index_chs.html>

[index_cht.html]: <web/index_cht.html>

[index_ko.html]: <web/index_ko.html>

[ViewElement.js]: <web/js/ViewElement.js>

[report.schema.json]: <json/report.schema.json>

[example1.json]: <../../test/resources/demo/json_example/example1.json>
