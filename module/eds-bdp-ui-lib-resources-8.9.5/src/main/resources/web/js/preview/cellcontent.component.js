Vue.component('cellcontent-component', {
    props: {
        cellcontent: {
            type: Object,
            required: true
        },
        column: {
            type: Number,
            required: true
        }
    },
    template: `
        <div>
            <subheadline-component v-if="cellcontent.type === ViewElement.SUBHEADLINE" :subheadline=cellcontent :halfpage=true></subheadline-component>
            <address-component v-if="cellcontent.type === ViewElement.ADDRESS" :column=column :address=cellcontent></address-component>
            <contactinfo-component v-if="cellcontent.type === ViewElement.CONTACT_INFO" :column=column :contactinfo=cellcontent></contactinfo-component>
            <table-component v-if="cellcontent.type === ViewElement.TABLE" :table="cellcontent"></table-component>
        </div>
    `
});