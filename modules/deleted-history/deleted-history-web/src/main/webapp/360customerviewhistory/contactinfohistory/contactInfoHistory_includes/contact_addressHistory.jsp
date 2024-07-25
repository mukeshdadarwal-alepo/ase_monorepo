<%@page import="com.liferay.portal.kernel.util.LocaleUtil"%>
<%@page import="com.liferay.portal.util.PropsValues"%>

<script type="text/javascript">
    jQuery(function() 
    {
        new Liferay.DynamicSelect([
            {
                select: "<portlet:namespace/>country",
                selectId: "countryId",
                selectDesc: "name",
                selectVal: "<%=userDetailsHistoryObject.getCountry() %>",
                selectData: Liferay.Address.getCountries
            },
            {
                select: "<portlet:namespace/>state",
                selectId: "regionId",
                selectDesc: "name",
                selectVal: "<%=userDetailsHistoryObject.getState()%>",
                selectData: Liferay.Address.getRegions
            }
        ]);
    });

    $(document).ready(function() 
    {
        $('[name=<portlet:namespace/>country]').val('<%=userDetailsHistoryObject.getCountry()%>').prop('disabled', true);
        loadState('<%=userDetailsHistoryObject.getCountry()%>', $('[name=<portlet:namespace/>country]').attr('stateElementName'));
        $('[name=<portlet:namespace/>state]').val('<%=userDetailsHistoryObject.getState()%>').prop('disabled', true);
    });
</script>


<alepo-core:div class="card customer360card">
	<alepo-core:div class="customer-card-header">
		<h4>
			<liferay-ui:message key="ADDRESS_DETAILS"/>
		</h4>
	</alepo-core:div>
    <alepo-core:div class="alepo-card-body">
        <alepo-core:div class="row px-4">
             <input type="hidden" name="<portlet:namespace/>userIndex" value="<%=usersHistoryObject.getUserIndex()%>" />
        </alepo-core:div>
        <alepo-core:div class="row px-4">
        	<alepo-core:div class="col-md-6 pb-2 nowrap">
        			<alepo-core:div class="row">
                    	<label>
                        	<liferay-ui:message key="ADDRESS1" />
                        </label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <input type="text" name="<portlet:namespace/>address1" class="<%=getRequiredClass("address1")%> multiSelect" value="<%=userDetailsHistoryObject.getAddress1()%>" />
                    </alepo-core:div>
             </alepo-core:div>
        	
        	<alepo-core:div class="col-md-6 pb-2 nowrap">
        			<alepo-core:div class="row">
                    	<label>
                    		<liferay-ui:message key="ADDRESS2" />
                    	</label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <input type="text" name="<portlet:namespace/>address2" class="<%=getRequiredClass("address2")%> multiSelect" value="<%=userDetailsHistoryObject.getAddress2()%>" />
                    </alepo-core:div>
        	</alepo-core:div>
        	
        	<alepo-core:div class="col-md-6 pb-2 nowrap">
        			<alepo-core:div class="row">
                        <label>
                        	<liferay-ui:message key="CITY" />
                        </label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <input type="text" name="<portlet:namespace/>city" class="<%=getRequiredClass("city")%> multiSelect" value="<%=userDetailsHistoryObject.getCity()%>" />
                    </alepo-core:div>
        	</alepo-core:div>
        	
        	<alepo-core:div class="col-md-6 pb-2 nowrap">
        			<alepo-core:div class="row">
                        <label>
                        	<liferay-ui:message key="COUNTRY" />
                        </label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <select name="<portlet:namespace/>country" id="<portlet:namespace/>country" class="<%=getRequiredClass("country")%> multiSelect" />
                    </alepo-core:div>
        	</alepo-core:div>
        	
        	<alepo-core:div class="col-md-6 pb-2 nowrap">
        			<alepo-core:div class="row">
                        <label>
                                <liferay-ui:message key="STATE" />
                        </label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                            <select id="<portlet:namespace/>state" name="<portlet:namespace/>state" class="<%=getRequiredClass("state")%> multiSelect" />
                    </alepo-core:div>
        	</alepo-core:div>
        	
        	<alepo-core:div class="col-md-6 pb-2 nowrap">
        			<alepo-core:div class="row">
                        <label>
                        	<liferay-ui:message key="ZIP" />
                        </label>
                    </alepo-core:div>
                    <alepo-core:div class="row">
                        <input type="text" name="<portlet:namespace/>zip" class="<%=getRequiredClass("zip")%> digits multiSelect" value="<%=userDetailsHistoryObject.getZip()%>" />
                    </alepo-core:div>
        	</alepo-core:div>
        	
        </alepo-core:div>
    </alepo-core:div>
</alepo-core:div>