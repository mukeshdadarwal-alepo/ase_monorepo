<%@ include file="../init.jsp" %>

<%
    String finalizeParam = request.getParameter("finalize");
    boolean isFinalize = "true".equals(finalizeParam);
%>
<script type="text/javascript">
    jQuery(document).ready(function () {
        // Initialize any needed setup
    });

    function proceedDetails(event) {
        event.preventDefault();
        try {
            var parentWindow = Liferay.Util.getOpener();
            if (parentWindow && typeof parentWindow.forceCancellationOfEsimService === 'function') {
                parentWindow.forceCancellationOfEsimService();
                closePopup('esimPopup');
            } else {
                console.error('Parent function not found');
            }
        } catch (error) {
            console.error('Error accessing parent window:', error);
        }

        return false;
    }
</script>

<alepo-core:div class="container-fluid">
    <form id="alepo-esimswitchservice-fm" name="<portlet:namespace/>mangeservice-fm">
        <alepo-core:div class="col-md-12 pb-2 px-4">
            <alepo-core:div class="row mt-1">
                <% if (isFinalize) { %>
                <label><liferay-ui:message key="ESIM_SERVICE_FINALIZATION"/></label>
                <% } else { %>
                <label><liferay-ui:message key="ESIM_SIM_REPLACEMENT"/></label>
                <% } %>
            </alepo-core:div>

        </alepo-core:div>

        <div class="actions alepo-card-footer pt-2 mr-0 pr-0">
            <button type="submit" id="savebutton" class="save-button" onClick="return proceedDetails(event);"><i
                    class="fa-solid fa-floppy-disk btn-icon"></i> <liferay-ui:message key="PROCEED"/>
            </button>
            <button type="button" class="cancel-button" onclick="closePopup('esimPopup');"><i
                    class="fa-solid fa-xmark btn-outline-icon"></i> <liferay-ui:message key="CANCEL"/>
            </button>
        </div>
    </form>
</alepo-core:div>