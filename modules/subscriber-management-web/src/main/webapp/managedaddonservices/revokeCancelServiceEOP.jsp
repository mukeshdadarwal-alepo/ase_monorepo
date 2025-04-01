<jsp:directive.include file="../init.jsp" />

<%
    String userIndex = (String) request.getParameter("subscriberIndex");
    Log logger = LogFactoryUtil.getLog("revokeCancelServiceEOP.jsp");
    String serviceName = ParamUtil.getString(request, "serviceName");
    String serviceOptionName = ParamUtil.getString(request, "serviceOptionName");
    String serviceTransactionIndex = ParamUtil.getString(request, "serviceTransactionIndex");

    PortletURL revokeCancelEopURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
	themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
    revokeCancelEopURL.setParameter("CMD", "RevokeCancelServiceEOP");
    revokeCancelEopURL.setParameter("mvcPath", "/managedaddonservices/revokeCancelServiceEOP.jsp");
    revokeCancelEopURL.setParameter("subscriberIndex",userIndex);
    revokeCancelEopURL.setParameter("serviceTransactionIndex",serviceTransactionIndex);  
    

%>
<script type="text/javascript">
    jQuery(document).ready(function() {
        makeAjaxSubmit('revoke-cancelService-eop-fm', false, true);
    });
    
    function onSuccessExecute(data){
        $('.update-button').hide();
        parent.oTableCancelServiceEOP.draw(true);
        $('#reload-account-summary').click();
    }
</script>
<alepo-core:div class="container-fluid">
<form id="revoke-cancelService-eop-fm" name="<portlet:namespace/>fm"  action="<%= revokeCancelEopURL %>" method="POST">
    <input type="hidden" name="subscriberIndex" value="<%=userIndex%>"/>
    <input type="hidden" name="serviceTransactionIndex" value="<%=serviceTransactionIndex%>">
        <alepo-core:div  class="taglib-search-iterator" >
            <alepo-core:div class="row px-1">
	 			<alepo-core:div class="col-6 pb-2">
	 				<label><liferay-ui:message key="services_serviceName"/></label>
	 			</alepo-core:div>
                <alepo-core:div class="col-6 pb-2">
                	<span><%= serviceName %></span>
				</alepo-core:div>
		    </alepo-core:div>
		    
             <alepo-core:div class="row px-1">
                <alepo-core:div class="col-6 pb-2">
                	<label><liferay-ui:message key="SERVICES_SERVICEOPTIONNAME"/></label>
                </alepo-core:div>
                <alepo-core:div class="col-6 pb-2">
                	<span><%= serviceOptionName %></span>
                </alepo-core:div>
            </alepo-core:div>
            <alepo-core:div class="row mx-1">
	             <alepo-core:div class="col-md-6 pb-2">
				    <alepo-core:div class="row">
				    	<label><liferay-ui:message key="Comments"/><font color="red">*</font></label> 
	                </alepo-core:div>
	                <alepo-core:div class="row">
	                    <textarea id="operationComment" name="<portlet:namespace/>operationComment" maxchars="750" cols="50" rows="5" class="required"></textarea>
	                </alepo-core:div>
			    </alepo-core:div>
		    </alepo-core:div>
        </alepo-core:div>

        <alepo-core:div class="actions alepo-card-footer p-3 mx-2">
            <alepo-core:submit class="update-button" languageKey="UPDATE" />
            <button type="button" class="cancel-button" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CLOSE"/>
			</button>
        </alepo-core:div>
</form>
</alepo-core:div>