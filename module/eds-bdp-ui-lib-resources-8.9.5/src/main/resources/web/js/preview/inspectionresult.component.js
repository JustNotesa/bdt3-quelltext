Vue.component('inspectionresult-component', {
    props: {
        inspectionresult: {
            type: Object,
            required: true
        }
    },
    template: `
        <div>
            <subheadline-component :subheadline="inspectionresult.subheadline" :id="createElementId('inspection-result')"></subheadline-component>
            <table cellspacing="0" cellpadding="0">
                <tr>
                    <td class="inspectionresult-header-0">
                        <pre class="table-cell value inspectionresult-header-0">{{inspectionresult.checktable.header}}</pre>
                    </td>
                    <td class="inspectionresult-header-check">
                        <img src="img/checkmark_frame.png" width="16" height="16"/>
                    </td>
                    <td class="inspectionresult-header-check">
                        <img src="img/abort_frame.png" width="16" height="16"/>
                    </td>
                    <td class="inspectionresult-header-check">
                        <img src="img/wrench.png" width="16" height="16"/>
                    </td>
                </tr>
                <tr v-for="(row, index) of inspectionresult.checktable.rows">
                    <td class="inspectionresult-cell-0">
                        <pre class="table-cell label inspectionresult-cell-0">{{row.description}}</pre>
                    </td>
                    <td class="inspectionresult-cell-check" >
                        <img v-if="row.OK" src="img/dot.png" width="8" height="8"/>
                    </td>
                    <td class="inspectionresult-cell-check">
                        <img v-if="row.NOK" src="img/dot.png" width="8" height="8"/>
                    </td>
                    <td class="inspectionresult-cell-check">
                        <img v-if="row.repaired" src="img/dot.png" width="8" height="8"/>
                    </td>

                </tr>
            </table>
        </div>
    `
});
