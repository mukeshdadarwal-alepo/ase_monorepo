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
    <div class="alepo-card-header rose-gradient-background generic-text-color">
        <h4>
            <liferay-ui:message key="ADDRESS_DETAILS"/>
        </h4>
    </div>
	<div class="alepo-card-body">
        <input type="hidden" name="<portlet:namespace/>userIndex" value="<%=usersHistoryObject.getUserIndex()%>" />
        <div class="row px-4 ml-4">
        	<alepo-core:div class="col-md-6 pb-2">
        	
                <alepo-core:div class="row nowrap">
        			<div class="col-lg-4 col-md-4 col-xs-4 mt-2">
                        <label>
                            <liferay-ui:message key="ADDRESS1" />
                        </label>
                    </div>
                    <div class="col-lg-6 col-md-6 col-xs-6">
                      	<input type="text" name="<portlet:namespace/>address1" class="<%=getRequiredClass("address1")%>" value="<%=userDetailsHistoryObject.getAddress1()%>" />
                    </div>
                </alepo-core:div>
                <alepo-core:div class="row nowrap">
        			<div class="col-lg-4 col-md-4 col-xs-4 mt-2">
                        <label>
                            <liferay-ui:message key="ADDRESS2" />
                        </label>
                    </div>
                    <div class="col-lg-6 col-md-6 col-xs-6">
                      	<input type="text" name="<portlet:namespace/>address2" class="<%=getRequiredClass("address2")%>" value="<%=userDetailsHistoryObject.getAddress2()%>" />
                    </div>
                </alepo-core:div>
                <alepo-core:div class="row nowrap">
        			<div class="col-lg-4 col-md-4 col-xs-4 mt-2">
                        <label>
                            <liferay-ui:message key="CITY" />
                        </label>
                    </div>
                    <div class="col-lg-6 col-md-6 col-xs-6">
                      	<input type="text" name="<portlet:namespace/>city" class="<%=getRequiredClass("city")%>" value="<%=userDetailsHistoryObject.getCity()%>" />
                    </div>
                </alepo-core:div>
                
            </alepo-core:div>
    		<alepo-core:div class="col-md-6 pb-2">
                
                <alepo-core:div class="row nowrap">
        			<div class="col-lg-4 col-md-4 col-xs-4 mt-2">
                        <label>
                            <liferay-ui:message key="COUNTRY" />
                        </label>
                    </div>
                    <div class="col-lg-6 col-md-6 col-xs-6">
                      	<select name="<portlet:namespace/>country" id="<portlet:namespace/>country" class="<%=getRequiredClass("country")%>" />
                    </div>
                </alepo-core:div>
                <alepo-core:div class="row nowrap">
        			<div class="col-lg-4 col-md-4 col-xs-4 mt-2">
                        <label>
                            <liferay-ui:message key="STATE" />
                        </label>
                    </div>
                    <div class="col-lg-6 col-md-6 col-xs-6">
                      	<select id="<portlet:namespace/>state" name="<portlet:namespace/>state" class="<%=getRequiredClass("state")%>" />
                    </div>
                </alepo-core:div>
                <alepo-core:div class="row nowrap">
        			<div class="col-lg-4 col-md-4 col-xs-4 mt-2">
                        <label>
                            <liferay-ui:message key="ZIP" />
                        </label>
                    </div>
                    <div class="col-lg-6 col-md-6 col-xs-6">
                      	<input type="text" name="<portlet:namespace/>zip" class="<%=getRequiredClass("zip")%> digits" value="<%=userDetailsHistoryObject.getZip()%>" />
                    </div>
                </alepo-core:div>
                  
        	</alepo-core:div>
        	
        </div>
    </div>
</alepo-core:div>