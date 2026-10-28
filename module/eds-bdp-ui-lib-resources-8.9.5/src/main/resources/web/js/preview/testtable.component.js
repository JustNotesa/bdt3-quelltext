Vue.component('testtable-component', {
    props: {
        testtable: {
            type: Object,
            required: true
        }
    },
    methods: {
        isLastRow: function (index) {
            return index === this.testtable.rows.length - 1
        },
        isSuccess: function (row) {
            return row.result && row.result === 'SUCCESS'
        },
        isFailure: function (row) {
            return row.result && row.result === 'FAILURE'
        },
        isNotEmpty: function (text) {
            return text && text.trim() !== ''
        },
    },
    template: `
        <div :id="createElementId('testtable')">
            <table class="testprotocol" cellspacing="0" cellpadding="0">
                <tr>
                  <template v-for="(header, index) of testtable.header">
                    <th v-if="isNotEmpty(header)" class = "testtable-cell-1" scope="col">{{header}}</th>
                  </template>
                </tr>
                <tr v-for="(row, index) of testtable.rows">
                    <td v-if="isNotEmpty(row.label)" class="testtable-cell-1">
                        <div class="testtable-cell-1">
                            <pre class="table-cell label testtable-cell-1">{{row.label}}</pre>
                            <div v-if="!isLastRow(index)" class="row-space"></div>
                        </div>
                    </td>
                    <td class="testtable-cell-1">
                        <div class="testtable-cell-1" v-if="row.key || row.value">
                            <pre v-if="row.key && row.key.trim() !== ''" class="table-cell value testtable-cell-1">{{row.key}} <span v-if="!row.result || row.result==='SKIPPED'">{{row.value}}</span><span v-if="row.result==='SUCCESS'" class="testtable-cell-green">{{row.value}}</span><span v-if="row.result==='FAILURE'" class="testtable-cell-red">{{row.value}}</span></pre>
                            <pre v-if="!row.key || row.key.trim() === ''" class="table-cell value testtable-cell-1"><span v-if="!row.result || row.result==='SKIPPED'">{{row.value}}</span><span v-if="row.result==='SUCCESS'" class="testtable-cell-green">{{row.value}}</span><span v-if="row.result==='FAILURE'" class="testtable-cell-red">{{row.value}}</span></pre>
                            <div v-if="!isLastRow(index)" class="row-space"></div>
                        </div>
                    </td>
                    <td class="testtable-cell-1">
                        <div class="value">
                            <img v-if="isSuccess(row)" src="img/success_outlined.png" width="12" height="12"/>
                            <img v-if="isFailure(row)" src="img/error_outlined.png" width="12" height="12"/>
                        </div>
                    </td>
                </tr>
            </table>
        </div>
    `
});