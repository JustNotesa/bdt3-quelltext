Vue.component('colored-text-icon-component', {
    props: {
        coloredTextIcon: {
            type: Object,
            required: true
        }
    },
    computed: {
        isErrorLevel() {
            return this.coloredTextIcon.level === textIconLevel.ERROR.description;
        },
        isSuccessLevel() {
            return this.coloredTextIcon.level === textIconLevel.SUCCESS.description;
        },
        textColorClass() {
            if (this.isSuccessLevel) return "colored-text-green"
            if (this.isErrorLevel) return "colored-text-red"
        },
        iconUnicode() {
            if (this.isSuccessLevel) return "\ueb0b"
            if (this.isErrorLevel) return "\ueb09"
        }

    },
    template: `
                <div class="colored-text-icon-component" >
                    <p class="label" :class="textColorClass">{{coloredTextIcon.text}}</p>
                    <p class="label colored-text-icon-component-icon" :class="textColorClass">{{iconUnicode}}</p>
                </div>   
`
})
;
