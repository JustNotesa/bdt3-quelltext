Vue.component('statistics-component', {
    props: {
        statistics: {
            type: Object,
            required: true
        }
    },
    template: `
        <div :id="createElementId('statistics')">
            <subheadline-component :subheadline="statistics.subheadline"></subheadline-component>
            <div v-if="statistics.text">
                <pre class="table-cell label">{{statistics.text.text}}</pre>
                <div class="row-space"></div>
            </div>
            <div v-if="statistics.table">
                <table-component :table="statistics.table"></table-component>
                <div class="row-space"></div>
            </div>
            <chart-component class="component-element" :chart="statistics.chart"></chart-component>
        </div>
    `
});