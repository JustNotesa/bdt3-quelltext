Vue.component('textblock-component', {
    props: {
        textblock: {
            type: Object,
            required: true
        }
    },
    template: `
        <div>
            <subheadline-component :subheadline="textblock.subheadline"></subheadline-component>
            <div v-if="textblock.text">
                <p class="textnote">{{textblock.text.text}}</p>
            </div>
        </div>
    `
});
