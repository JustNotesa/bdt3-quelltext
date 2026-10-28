Vue.component('updateblock-component', {
    props: {
        updateblock: {
            type: Object,
            required: true
        }
    },
    template: `
        <div>
            <subheadline-component :subheadline="updateblock.subheadline"></subheadline-component>
            <table v-if="updateblock.table.rows[0].columns.length === 3" cellspacing="0" cellpadding="0">
                <tr v-if="updateblock.table.header && updateblock.table.header.length === 3">
                    <td class="update-cell-0">
                        <pre class="table-cell label update-cell-0">{{updateblock.table.header[0]}}</pre>
                    </td>
                    <td class="update-cell-1">
                        <pre class="table-cell label update-cell-1">{{updateblock.table.header[1]}}</pre>
                    </td>
                    <td class="update-cell-2">
                        <pre class="table-cell label update-cell-2">{{updateblock.table.header[2]}}</pre>
                    </td>
                </tr>
                <tr v-for="(row, index) of updateblock.table.rows">
                    <td class="update-cell-0">
                        <div v-if="!row.columns[0].type && (typeof row.columns[0] === 'string' || row.columns[0] instanceof String)">
                            <pre class="table-cell value update-cell-0">{{row.columns[0]}}</pre>
                            <div v-if="index !== updateblock.table.rows.length - 1" class="row-space"></div>
                        </div>
                    </td>
                    <td class="update-cell-1">
                        <div v-if="!row.columns[1].type && (typeof row.columns[1] === 'string' || row.columns[1] instanceof String)">
                            <pre class="table-cell value update-cell-1">{{row.columns[1]}}</pre>
                            <div v-if="index !== updateblock.table.rows.length - 1" class="row-space"></div>
                        </div>
                    </td>
                    <td class="update-cell-2">
                        <div v-if="!row.columns[2].type && (typeof row.columns[2] === 'string' || row.columns[2] instanceof String)">
                            <pre class="table-cell value update-cell-2">{{row.columns[2]}}</pre>
                            <div v-if="index !== updateblock.table.rows.length - 1" class="row-space"></div>
                        </div>
                    </td>
                </tr>
            </table>
        </div>
    `
});