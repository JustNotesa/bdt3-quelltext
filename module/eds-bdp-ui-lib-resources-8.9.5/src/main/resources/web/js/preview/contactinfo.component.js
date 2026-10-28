Vue.component('contactinfo-component', {
    props: {
        contactinfo: {
            type: Object,
            required: true
        },
        column: {
            type: Number,
            required: true
        }
    },
    methods: {
        isLastRow: function (index) {
            return index === this.contactinfo.rows.length - 1
        },
        getTabindex: function (index) {
            return 10 * this.column + 4 + index
        }
    },
    template: `
        <table name="contactinfo-table" cellspacing="0" cellpadding="0" :id="createElementId('contact-info')">
            <tr class="contactinfo-row" v-for="(row, index) of contactinfo.rows">
                <td v-if="row.type.editable" class="contactinfo-key">
                    <input class="label-contactinfo input-contactinfo-key" v-model="row.type.text" v-bind:tabindex="getTabindex(index)"></input>
                    <div v-if="!isLastRow(index)" class="row-space"></div>
                </td>
                <td v-if="!row.type.editable" class="label-contactinfo contactinfo-key">
                    {{row.type.text}}
                    <div v-if="!isLastRow(index)" class="row-space"></div>
                </td>
                <td v-if="row.value.editable" class="contactinfo-value">
                    <input class="value input-contactinfo-value" v-model="row.value.text" v-bind:tabindex="getTabindex(index)"></input>
                    <div v-if="!isLastRow(index)" class="row-space"></div>
                </td>
                <td v-if="!row.value.editable" class="value contactinfo-value">
                    {{row.value.text}}
                    <div v-if="!isLastRow(index)" class="row-space"></div>
                </td>
            </tr>
        </table>
    `
});