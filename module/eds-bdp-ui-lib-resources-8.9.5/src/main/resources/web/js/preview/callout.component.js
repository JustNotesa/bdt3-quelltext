Vue.component('callout-component', {
    props: {
        callout: {
            type: Object,
            required: true
        }
    },
    computed: {
        levelClass() {
            let level = this.callout.level
            if (level) {
                return "callout-" + level.toLowerCase()
            }
            return ""
        }
    },
    template: `
        <div class="callout" :class="levelClass" :id="createElementId('callout')">
            <img v-if="callout.level==='ERROR'" src="img/error_outlined_black.png" width="12" height="12"/>
            <p class="textnote">{{callout.text.text}}</p>
        </div>
    `
});