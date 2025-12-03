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
// 		DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(SwitchProductConfigEOPDetails.class);
// 		dynamicQuery.add(PropertyFactoryUtil.forName("userIndex").eq(subscriberIndex));
// 		dynamicQuery.add(PropertyFactoryUtil.forName("planIndex").eq(productIndex));
		
		DynamicQuery dynamicQuery = SwitchProductConfigEOPDetailsLocalServiceUtil.dynamicQuery().add(
	            PropertyFactoryUtil.forName("userIndex").eq(subscriberIndex)).add(PropertyFactoryUtil.forName("planIndex").eq(productIndex));
		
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

$(document).ready(function() {
	// Add event listener for opening and closing details
	$('#oTableSwitchEopDetails-table tbody').on('click', 'td.dt-control', function() {
		var tr = $(this).closest('tr');
		var row = oTableSwitchEopDetails.row(tr);
		console.log('row: ',row)
         var icon = $(this).find('i');
		if (row.child.isShown()) {
			// This row is already open - close it
			row.child.hide();
			tr.removeClass('shown');
			icon.removeClass('fa-angle-up').addClass('fa-angle-down');
		} else {
			// Open this row
			row.child(getTable(row.data())).show();
			tr.addClass('shown');
			icon.removeClass('fa-angle-down').addClass('fa-angle-up');
		}
	});
});
	function onSuccessExecute(data){		
		oTableSwitchEopDetails.draw(true);	
		$('#reload-account-summary').click();		
	}

    var oTableSwitchEopDetails;
	var extractedParameters = <%= jsonArray.toString() %>;
	console.log('extractedParameters', extractedParameters);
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
	function getTable(row)
	{
        var planChangeDetailsIndex = row['PlanChangeDetailsIndex']; 
		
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


<style>
	.tooltip-container {
		display: flex;
		align-items: center;
	}
	.tooltip-text {
		margin-top: 0.5rem;
		margin-left: 0.3rem;
		max-width: 53rem;
		white-space: nowrap;
		overflow: hidden;
		text-overflow: ellipsis;
	}
	.tooltip {
		visibility: hidden;
		width: 300px;
		background-color: #555;
		color: #fff;
		text-align: center;
		border-radius: 6px;
		padding: 5px;
		position: absolute !important;
		z-index: 1;
		top: 7rem;
 	    left: 30rem;
		opacity: 0;
		transition: opacity 0.3s;
	}
	.tooltip-container:hover .tooltip {
		visibility: visible;
		opacity: 1;
	}
</style>

<alepo-core:div class="container-fluid">
	<form id="changeproduct-eopdetails-fm" name="<portlet:namespace/>fm"  action="<%= actionURL %>" method="POST">
		<alepo-core:div class="row px-4">
			<alepo-core:div class="col-md-12 pb-2 mx-2">
				<alepo-core:div class="row">
					<alepo-core:div class="col-6 pb-2">
						<liferay-ui:message key="PRODUCTS_PRODUCT_NAME" />
					</alepo-core:div>
					<alepo-core:div class="col-6 pb-2">
						<label for="destinationPlanName"><%=plandetail.getPlanName() %></label>
					</alepo-core:div>
				</alepo-core:div>
				<alepo-core:div class="row tooltip-container">
				<alepo-core:div class="col-6 pb-2">
					<liferay-ui:message key="NEW_PLAN_DESCRIPTION" />
				</alepo-core:div>
				<alepo-core:div class="col-6 pb-2">	
					<label for="description" style="text-wrap: balance;"><%=plandetail.getDescription()%></
					</label>
					<span class="tooltip"><%=plandetail.getDescription()%></span>
				</alepo-core:div>	
				</alepo-core:div>
			</alepo-core:div>
		</alepo-core:div>
	</form>
<alepo-core:div>
		<alepo-datatable:datatable tableIdentifier="oTableSwitchEopDetails"
		    datatableColumns=
		        "table.services.SERVICENAME,
		        table.serviceoptions.SERVICEOPTIONNAME,
				table.switchproductconfigeopdetails.commandState,
				table.switchproductconfigeopdetails.PlanChangeDetailsIndex,
				table.switchproductconfigeopdetails.PlanChangeRequestIndex,
		        details"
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
		
		</alepo-datatable:datatable>
		<button type="button" class="cancel-button cancel-button-userpopu float-right" onclick="Liferay.Popup.close(this);" name="popup-close"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL"/>
		</button>
	</alepo-core:div>
</alepo-core:div>