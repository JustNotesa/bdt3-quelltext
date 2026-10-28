Vue.component('component-component', {
    props: {
        component: {
            type: Object,
            required: true
        }
    },
    methods: {
        getComponentName: function () {
            let name = this.component.properties.find(element => element.type === ViewElement.SUBHEADLINE).text
            return createElementId(name)
        },
    },
    template: `
        <div>
            <div v-for="(prop, index) in component.properties" :key="prop.type">
                <subheadline-component v-if="prop.type === ViewElement.SUBHEADLINE && component.properties[index + 1] && component.properties[index + 1].type === ViewElement.TABLE" :subheadline="prop"></subheadline-component>
                <table-component v-if="prop.type === ViewElement.TABLE" class="component-element" :table="prop" :id="getComponentName()"></table-component>
                <updateblock-component v-if="prop.type === ViewElement.UPDATE_BLOCK" :updateblock="prop"></updateblock-component>
            </div>
        </div>
    `
});