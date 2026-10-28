Vue.component('address-component', {
    props: {
        address: {
            type: Object,
            required: true
        },
        column: {
            type: Number,
            required: true
        }
    },
    methods: {
        getTabindex: function (index) {
            return 10 * this.column + index
        }
    },
    template: `
        <div class="address" :id="createElementId('address')">
            <p v-if="!address.name.editable" class="value">{{address.name.text}}</p>
            <input name="inputAddressName" v-if="address.name.editable" class="value input-address" v-model="address.name.text" v-bind:tabindex="getTabindex(1)"></input>
            <div class="row-space"></div>
            <p v-if="!address.street.editable" class="value">{{address.street.text}}</p>
            <input name="inputAddressStreet" v-if="address.name.editable" class="value input-address" v-model="address.street.text" v-bind:tabindex="getTabindex(1)"></input>
            <div class="row-space"></div>
            <p v-if="!address.city.editable" class="value">{{address.city.text}}</p>
            <input name="inputAddressCity" v-if="address.name.editable" class="value input-address" v-model="address.city.text" v-bind:tabindex="getTabindex(1)"></input>
        </div>
    `
});