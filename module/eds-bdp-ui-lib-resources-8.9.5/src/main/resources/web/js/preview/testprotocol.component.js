Vue.component('testprotocol-component', {
    props: {
        testprotocol: {
            type: Object,
            required: true
        }
    },
    template: `
        <div :id="createElementId('testprotocol')">
            <div v-if="testprotocol.tests.length > 0">
                <subheadline-component :subheadline="testprotocol.subheadline"></subheadline-component>
                <div v-for="(test, index) in testprotocol.tests">
                    <div v-if="test.testDescription">
                        <div class="testprotocol-space"></div>
                        <p class="label">{{test.testDescription.content}}</p>
                        <div class="testprotocol-space"></div>
                    </div>
                    <testtable-component v-if="test.testtable.type === SubElement.TEST_TABLE" :testtable="test.testtable"></testtable-component>
                    <div v-if="test.note">
                        <div class="testprotocol-space"></div>
                        <pre class="label testprotocol-note-key">{{test.note.key}}</pre>
                        <p class="label">{{test.note.content}}</p>
                    </div>
                    <div v-if="index !== testprotocol.tests.length - 1">
                        <div class="testprotocol-test-seperator"></div>
                        <hr class="dashed">
                        <div class="testprotocol-space"></div>
                    </div>
                </div>
            </div>
        </div>
    `
});