Vue.component('supportmodes-component', {
    props: {
        supportmodes: {
            type: Object,
            required: true
        }
    },
    template: `
        <div :id="createElementId('supportmodes')">
            <div v-for="(prop, index) in supportmodes.supportModeTable" :key="prop.type">
                <subheadline-component v-if="prop.type === ViewElement.SUBHEADLINE && supportmodes.supportModeTable[index + 1] && supportmodes.supportModeTable[index + 1].type === ViewElement.TABLE" :subheadline="prop"></subheadline-component>
                <table-component v-if="prop.type === ViewElement.TABLE" class="component-element" :table="prop"></table-component>
                <updateblock-component v-if="prop.type === ViewElement.UPDATE_BLOCK" :updateblock="prop"></updateblock-component>
            </div>
            <div v-if="supportmodes.supportModeTextNote && supportmodes.supportModeTextNote.type === ViewElement.TEXT_NOTE">
                <p v-if="!supportmodes.supportModeTextNote.text.editable" class="textnote">{{supportmodes.supportModeTextNote.text.text}}</p>
                <input v-if="supportmodes.supportModeTextNote.text.editable" class="textnote input-textnote" v-model="supportmodes.supportModeTextNote.text.text"/>
            </div>
            <div v-for="(prop, index) in supportmodes.miscellaneous" :key="prop.type">
                <div class="row-space-supportmodes"/>
                <subheadline-component v-if="prop.type === ViewElement.SUBHEADLINE && supportmodes.miscellaneous[index + 1] && supportmodes.miscellaneous[index + 1].type === ViewElement.TABLE" :subheadline="prop"></subheadline-component>
                <table-component v-if="prop.type === ViewElement.TABLE" class="component-element" :table="prop"></table-component>
                <updateblock-component v-if="prop.type === ViewElement.UPDATE_BLOCK" :updateblock="prop"></updateblock-component>
            </div>
        </div>
    `
});