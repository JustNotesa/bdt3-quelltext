Vue.component('title-component', {
    props: {
        title: {
            type: Object,
            required: true
        }
    },
    template: `
        <div class="title" :id="createElementId('title')">
            <p class="headline">{{title.title}}</p>
            <span class="hint-label subtitle1_2" v-if="title.subtitle1">
                {{title.subtitle1}}
                <span class="hint-value subtitle1_2">
                    {{title.subtitle2}}
                </span>
            </span>
      </div>
    `
});