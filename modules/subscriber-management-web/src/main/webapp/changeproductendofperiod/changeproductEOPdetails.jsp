<%@ include file="../init.jsp"%>
<%@page import="com.alepo.se.crm.subscriber.activity.processor.switchproduct.SubscriberEOPRequestDetailsProcessor" %>
<%@page import="com.liferay.portal.kernel.json.JSONArray" %>
<%@page import="com.liferay.portal.kernel.json.JSONObject" %>
<%@page import="com.liferay.portal.kernel.json.JSONFactoryUtil" %>
<%
    Log logger = LogFactoryUtil.getLog("changeproductEOPdetails.jsp");
    long subscriberIndex = ParamUtil.getLong(request, "userIndex",0);
    long productIndex = ParamUtil.getLong(request, "productIndex",0);
	JSONArray jsonArray = JSONFactoryUtil.createJSONArray();
    Plan plandetail=PlanLocalServiceUtil.getPlan(productIndex);
    StringJoiner appFilter = new StringJoiner(",");
    String pushVariables="";
    pushVariables="appFilter=table.switchproductconfigeop.userIndex:" + subscriberIndex;
    if(productIndex != 0){
        pushVariables +=",table.switchproductconfigeop.OperationType:SWITCHPRODUCT_EOP";
    }
        
	try {
		DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(SwitchProductConfigEOPDetails.class);
		dynamicQuery.add(PropertyFactoryUtil.forName("userIndex").eq(subscriberIndex));
		dynamicQuery.add(PropertyFactoryUtil.forName("planIndex").eq(productIndex));
		
		List<Object> queryResults = SwitchProductConfigEOPDetailsLocalServiceUtil.dynamicQuery(dynamicQuery);
		SubscriberEOPRequestDetailsProcessor processor = new SubscriberEOPRequestDetailsProcessor();
		for (Object result : queryResults) {
			if (result instanceof SwitchProductConfigEOPDetails) {
				SwitchProductConfigEOPDetails details = (SwitchProductConfigEOPDetails) result;
				JSONObject jsonParameters = JSONFactoryUtil.createJSONObject();
				Map<String, String> extractedParameters = processor.buildServiceParametersMap(details);
				for (Map.Entry<String, String> entry : extractedParameters.entrySet()) {
					jsonParameters.put(entry.getKey(), entry.getValue());
				}
				jsonParameters.put("planChangeDetailsIndex",details.getPlanChangeDetailsIndex());
				jsonArray.put(jsonParameters);
			} else {
				logger.warn("Unexpected object type in query results: " + result.getClass().getName());
			}
		}
	} catch (SystemException e) {
		logger.error("Error fetching planChangeDetailsIndex values: " + e.getMessage(), e);
		throw e;
	} catch (ClassCastException e) {
		logger.error("Error casting query results: " + e.getMessage(), e);
		throw new SystemException("Error processing query results", e);
	}
%>

<script type="text/javascript">
    var oTableSwitchEopDetails;
	var extractedParameters = <%= jsonArray.toString() %>;
	function showDetails(id) 
	{
		var nTr = id.parentNode.parentNode;
		if ( id.src.match('minus') )
		{
		    id.src = "/o/wintersky-theme/images/ase/plus.png";
		    oTableSwitchEopDetails.fnClose(nTr);
		}
		else
		{
		   id.src = "/o/wintersky-theme/images/ase/minus.png";
		   var aData = oTableSwitchEopDetails.fnGetData( nTr );
		   oTableSwitchEopDetails.fnOpen(nTr, showServiceDetails(aData), 'details');
		}
	}
	function showServiceDetails(aData )
	{
        var planChangeDetailsIndex = aData[3]; 
		
        var sOut = '<table class="taglib-search-iterator" width="100%">';
        extractedParameters.forEach(function(params) {
            if (params.planChangeDetailsIndex == planChangeDetailsIndex) {
                for (var key in params) {
                    if (params.hasOwnProperty(key) && key != 'planChangeDetailsIndex') {
                        sOut += '<tr>';
                        sOut += '<td width="30%"><b>' + key + '</b></td>';
                        sOut += '<td>' + params[key] + '</td>';
                        sOut += '</tr>';
                    }
                }
            }
        });
        sOut += '</table>';
        return sOut;	
	}
</script>

<alepo-core:div class="container-fluid">
	<alepo-core:div class="row px-4">
		<alepo-core:div class="col-md-12 pb-2 px-4 mx-2">
			<alepo-core:div class="row">
				<liferay-ui:message key="PRODUCTS_PRODUCT_NAME" />
				<label for="destinationPlanName"> :  <%=plandetail.getPlanName() %></label>
			</alepo-core:div>
			<alepo-core:div class="row">
				<liferay-ui:message key="NEW_PLAN_DESCRIPTION" />
				<label for="description"> :  <%=plandetail.getDescription()%></label>
			</alepo-core:div>
		</alepo-core:div>
	</alepo-core:div>
	<alepo-core:div>
		<alepo-datatable:datatable tableIdentifier="oTableSwitchEopDetails"
		    datatableColumns=
		        "table.services.SERVICENAME,
		        table.serviceoptions.SERVICEOPTIONNAME,
				table.switchproductconfigeopdetails.commandState,
				table.switchproductconfigeopdetails.PlanChangeDetailsIndex,
				table.switchproductconfigeopdetails.PlanChangeRequestIndex,
		        Service Parameters"
		    queryId="EOPPRODUCTDETAILS.QUERY"
		    pushVariables="<%=pushVariables%>"
		    deleteVisible="false"
		    languageKeyPrefix="switchproductconfigeopdetails"
		    entityClass="<%=SwitchProductConfigEOP.class.getName()%>"
		    processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
		    hiddenColumnsIndex="3,4"
			addVisible="false">
		<fnrender columnIndex="2">
			if(row['commandState']==0){
				return 'Purchase';
			}
			else if(row['commandState']==1){
				return 'Cancel';
			}
			else if(row['commandState']==2){
				return 'Carry Forward'
			}
		</fnrender>
		<fnrender columnIndex="5">
		    return '<img class="expand" src="/o/wintersky-theme/images/ase/plus.png" onclick="showDetails(this)">';
		</fnrender>
		</alepo-datatable:datatable>
		<button type="button" class="cancel-button cancel-button-userpopu float-right" onclick="Liferay.Popup.close(this);" name="popup-close"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL"/>
		</button>
	</alepo-core:div>
</alepo-core:div>