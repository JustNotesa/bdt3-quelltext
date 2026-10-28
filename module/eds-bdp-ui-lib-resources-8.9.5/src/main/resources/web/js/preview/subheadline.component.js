Vue.component('subheadline-component', {
    props: {
        subheadline: {
            type: Object,
            required: true
        },
        halfpage: {
            type: Boolean,
            default: false,
            required: false
        }
    },
    template: `
        <div class="subheadline-container" :id="createElementId('subheadline-'+subheadline.text)">
            <div class="subheadline-std" v-if="!subheadline.image_left && !subheadline.image_right">
                <p class="sub-headline">{{subheadline.text}}
                    <span class="value special-state">{{subheadline.special_state}}</span>
                </p>
            </div>
            <div v-if="subheadline.image_left">
                <div class="image-left">
                    <img :src="subheadline.image_left" width="50px">
                </div>
                <div class="subheadline-img-left">
                    <p class="sub-headline">{{subheadline.text}}
                        <span class="value special-state">{{subheadline.special_state}}</span>
                    </p>
                </div>
            </div>
            <div v-if="subheadline.image_right && ! halfpage">
                <div class="subheadline-img-right">
                    <p class="sub-headline">{{subheadline.text}}
                        <span class="value special-state">{{subheadline.special_state}}</span>
                    </p>
                </div>
                <div class="image-right">
                    <img :src="subheadline.image_right" class="image-resize">
                </div>
            </div>
            <div v-if="subheadline.image_right && halfpage" class="subheadline-img-right-wrapper">
                <div class="subheadline-img-right-halfpage">
                    <p class="sub-headline">{{subheadline.text}}
                        <span class="value special-state">{{subheadline.special_state}}</span>
                    </p>
                </div>
                <div class="image-right">
                    <img :src="subheadline.image_right" class="image-resize">
                </div>
            </div>
            <hr v-if="!subheadline.line || subheadline.line === 'continuous'" class="continuous">
            <hr v-if="subheadline.line === 'dashed'" class="dashed">
        </div>
    `
});
