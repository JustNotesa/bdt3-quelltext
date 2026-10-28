const BATTERY_CHARGE_IMAGE_HEIGHT = 80; // also adjust in css

Vue.component('battery-charge-table-component', {
    props: {
        chargeTable: {
            type: Object,
            required: true
        }
    },
    methods: {
        isLastElement: function (index) {
            return index === this.chargeTable.charges.length - 1
        }
    },
    template: `
        <div class="battery-charge-table" :id="createElementId('battery-charge-table')">
            <battery-charge-component v-for="(charge, index) of this.chargeTable.charges"
                :class="{ 'battery-charge-table-element': !isLastElement(index) }" :charge="charge"></battery-charge-component>
        </div>
    `
});

Vue.component('battery-charge-component', {
    props: {
        charge: {
            type: Object,
            required: true
        }
    },
    computed: {
        batteryHeight() {
            return Math.round(Math.sqrt(this.charge.capacityPercentage / 100) * BATTERY_CHARGE_IMAGE_HEIGHT);
        },
        batteryColor() {
            return this.charge.isGrey ? "#C1C7CC" : "#007BC0";
        }
    },
    template: `
        <div>
            <p class="value">{{charge.title}}</p>
            <div class="battery-charge-container">
                <div class="battery-charge-image">
                    <svg v-bind:height="batteryHeight" viewBox="0 0 80 146" fill="none" xmlns="http://www.w3.org/2000/svg">
                        <path fill-rule="evenodd" clip-rule="evenodd"
                            d="M18.1818 21.8177L18.1818 -0.000442288L61.8182 -0.000441768L61.8182 21.8177L80 21.8177L80 145.454L0 145.454L1.47435e-06 21.8177L18.1818 21.8177ZM72.728 138.181L72.728 29.0898L7.27344 29.0898L7.27344 138.181L72.728 138.181ZM54.546 7.27193L54.546 21.8174L25.4551 21.8174L25.4551 7.27193L54.546 7.27193ZM14.5449 130.907L14.5449 90.6943L14.5449 71.1406L14.5449 36.3621L65.454 36.3621L65.454 71.1406L65.454 90.6943L65.454 130.907L14.5449 130.907Z"
                            v-bind:fill="batteryColor"/>
                    </svg>
                </div>
                <div class="battery-charge-text" :class="{ 'battery-charge-grey': charge.isGrey }">
                    <p class="sub-headline">{{charge.capacityPercentage}}%</p>
                    <p class="textnote">({{charge.capacityWh}})</p>
                </div>
            </div>
        </div>
    `
});