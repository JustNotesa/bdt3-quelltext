Vue.component('chart-component', {
    props: {
        chart: {
            type: Object,
            required: true
        }
    },
    template: `
        <div :id="createElementId('chart')">
            <img :src="chart.image" :style="{ height: chart.image_height + 'px', width: chart.image_width + 'px' }">
        </div>
    `
});