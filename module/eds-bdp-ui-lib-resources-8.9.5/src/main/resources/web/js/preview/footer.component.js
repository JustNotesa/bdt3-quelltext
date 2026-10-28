Vue.component('footer-component', {
    props: {
        flowApp: {
            type: Object,
        }
    },
    template: `
<div :id="createElementId('footer')">

<hr class="continuous"/>
    <table class="footer">
        <tr>
            <td class="footer-image" > 
                <img src="img/ebike_flow_app_icon.png" width="50" height="50"/>
            </td>
            <td class="footer-text">
                <p class="sub-headline">{{flowApp.headline}}</p>
                <p class="label">{{flowApp.text}}</p>
            </td>
            <td class="footer-image">
                <img src="img/ebike_flow_app_qr_code.png" width="50" height="50"/>
            </td>
        </tr>
    </table>
</div>
    `
});