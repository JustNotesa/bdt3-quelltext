Vue.component('table-component', {
    props: {
        table: {
            type: Object,
            required: true
        },
    },
    computed: {
        isNested: function () {
            for (let row of this.table.rows) {
                for (let cell of row.columns) {
                    if (cell.type && cell.type === ViewElement.TABLE || cell.type === ViewElement.CONTACT_INFO) {
                        return true;
                    }
                }
            }
            return false
        },
        columnCount: function () {
            if (this.table.rows[0]) {
                return this.table.rows[0].columns.length;
            }
            return 0;
        }
    },
    methods: {
        isString: function (column) {
            return !column.type && (typeof column === 'string' || column instanceof String)
        },
        isBatteryChargeTable: function (column) {
            return column.type === ViewElement.BATTERY_CHARGE_TABLE
        },
        isColoredTextIcon: function (column) {
            return column.type === ViewElement.COLORED_TEXT_ICON
        },
        isSubheadline: function (column) {
            return column.type === ViewElement.SUBHEADLINE
        },
        isLastRow: function (index) {
            return index === this.table.rows.length - 1
        },
    },
    template: `
        <div>
            <table v-if="columnCount === 2 && isNested" cellspacing="0" cellpadding="0">
                <tr v-for="(row, index) of table.rows">
                    <td v-if="!isSubheadline(row.columns[0])" class="halfpage">
                        <cellcontent-component :cellcontent=row.columns[0] :column="0"></cellcontent-component>
                        <div v-if="!isLastRow(index)" class="nested-row-space"></div>
                    </td>
                    <td v-if="isSubheadline(row.columns[0])" class="halfpage subheadline-alignment">
                        <cellcontent-component :cellcontent=row.columns[0] :column="0"></cellcontent-component>
                     </td>
                    <td class="middle"></td>
                    <td v-if="!isSubheadline(row.columns[1])" class="halfpage">
                        <cellcontent-component :cellcontent=row.columns[1] :column="1"></cellcontent-component>
                        <div v-if="!isLastRow(index)" class="nested-row-space"></div>
                    </td>
                    <td v-if="isSubheadline(row.columns[1])" class="halfpage subheadline-alignment">
                        <cellcontent-component :cellcontent=row.columns[1] :column="1"></cellcontent-component>
                    </td>
                </tr>
            </table>

            <table class="two-colums-table" v-if="columnCount === 2 && !isNested" cellspacing="0" cellpadding="0">
                <tr v-for="(row, index) of table.rows">
                    <td class="two-columns-0">
                        <div class="two-columns-0" v-if="isString(row.columns[0])">
                            <pre class="table-cell label two-columns-0">{{row.columns[0]}}</pre>
                            <div v-if="!isLastRow(index)" class="row-space"></div>
                        </div>
                    </td>
                    <td class="two-columns-1">
                        <div class="two-columns-1" v-if="!row.moreWidth && isString(row.columns[1])">
                            <pre class="table-cell value two-columns-1" :id="createElementId(row.columns[0])">{{row.columns[1]}}</pre>
                            <div v-if="!isLastRow(index)" class="row-space"></div>
                        </div>
                        <div class="two-columns-1" v-if="row.moreWidth && isString(row.columns[1])">
                            <pre class="table-cell value two-columns-1-more-width" :id="createElementId(row.columns[0])">{{row.columns[1]}}</pre>
                            <div v-if="!isLastRow(index)" class="row-space"></div>
                        </div>
                        <div class="two-columns-1" v-if="isBatteryChargeTable(row.columns[1])">
                            <battery-charge-table-component class="table-cell value two-columns-1-more-width"
                                :chargeTable="row.columns[1]" :id="createElementId(row.columns[0])"></battery-charge-table-component>
                            <div v-if="!isLastRow(index)" class="row-space"></div>
                        </div>
                        <div class="two-columns-1" v-if="isColoredTextIcon(row.columns[1])">
                            <colored-text-icon-component class="table-cell value two-columns-1-more-width"
                                :coloredTextIcon="row.columns[1]" :id="createElementId(row.columns[0])"></colored-text-icon-component>
                        </div>
                    </td>
                </tr>
            </table>

            <table v-if="columnCount === 3" cellspacing="0" cellpadding="0">
                <tr v-if="table.header && table.header.length === 3">
                    <td class="three-columns-0">
                        <pre class="table-cell label three-columns-0">{{table.header[0]}}</pre>
                    </td>
                    <td class="three-columns-1">
                        <pre class="table-cell label three-columns-1">{{table.header[1]}}</pre>
                    </td>
                    <td class="three-columns-2">
                        <pre class="table-cell label three-columns-2">{{table.header[2]}}</pre>
                    </td>
                </tr>
                <tr v-for="(row, index) of table.rows">
                    <td class="three-columns-0">
                        <div v-if="isString(row.columns[0])">
                            <pre class="table-cell value three-columns-0" :id="createElementId(table.header[0]+index)">{{row.columns[0]}}</pre>
                            <div v-if="!isLastRow(index)" class="row-space"></div>
                        </div>
                    </td>
                    <td class="three-columns-1">
                        <div v-if="isString(row.columns[1])">
                            <pre class="table-cell value three-columns-1" :id="createElementId(table.header[1]+index)">{{row.columns[1]}}</pre>
                            <div v-if="!isLastRow(index)" class="row-space"></div>
                        </div>
                    </td>
                    <td class="three-columns-2">
                        <div v-if="isString(row.columns[2])">
                            <pre class="table-cell value three-columns-2" :id="createElementId(table.header[2]+index)">{{row.columns[2]}}</pre>
                            <div v-if="!isLastRow(index)" class="row-space"></div>
                        </div>
                    </td>
                </tr>
            </table>


            <table v-if="columnCount === 4" cellspacing="0" cellpadding="0">
                <tr v-if="table.header && table.header.length === 4">
                    <td class="four-columns-0">
                        <pre class="table-cell label four-columns-0">{{table.header[0]}}</pre>
                    </td>
                    <td class="four-columns-1">
                        <pre class="table-cell label four-columns-1">{{table.header[1]}}</pre>
                    </td>
                    <td class="four-columns-2">
                        <pre class="table-cell label four-columns-2">{{table.header[2]}}</pre>
                    </td>
                    <td class="four-columns-3">
                        <pre class="table-cell label four-columns-3">{{table.header[3]}}</pre>
                    </td>
                </tr>
                <tr v-for="(row, index) of table.rows">
                    <td class="four-columns-0">
                        <div v-if="isString(row.columns[0])">
                            <pre class="table-cell value four-columns-0" :id="createElementId(table.header[0]+index)">{{row.columns[0]}}</pre>
                            <div v-if="!isLastRow(index)" class="row-space"></div>
                        </div>
                    </td>
                    <td class="four-columns-1">
                        <div v-if="isString(row.columns[1])">
                            <pre class="table-cell value four-columns-1" :id="createElementId(table.header[1]+index)">{{row.columns[1]}}</pre>
                            <div v-if="!isLastRow(index)" class="row-space"></div>
                        </div>
                    </td>
                    <td class="four-columns-2">
                        <div v-if="isString(row.columns[2])">
                            <pre class="table-cell value four-columns-2" :id="createElementId(table.header[2]+index)">{{row.columns[2]}}</pre>
                            <div v-if="!isLastRow(index)" class="row-space"></div>
                        </div>
                    </td>
                    <td class="four-columns-3">
                        <div v-if="isString(row.columns[3])">
                            <pre class="table-cell value four-columns-3" :id="createElementId(table.header[3]+index)">{{row.columns[3]}}</pre>
                            <div v-if="!isLastRow(index)" class="row-space"></div>
                        </div>
                    </td>
                </tr>
            </table>
        </div>
    `
});