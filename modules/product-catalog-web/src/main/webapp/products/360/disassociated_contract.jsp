<%@ include file="../../init.jsp"%>

<%
	String strutsPath = "/ase/products_action";
	String checkbox = "<input type='checkbox' name='check' onClick=" + 
	"checkAll(this,'associateItem','associateContract-button');></input>";
	
	PortletURL associateContractURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	associateContractURL.setParameter("CMD", "associateContract");
	associateContractURL.setParameter("planIndex", "PLAN_INDEX");
	associateContractURL.setParameter("ENTITY", PlanContractMapping.class.getName());
%>
<script type="text/javascript">
	jQuery(document).ready(function() 
	{
		jQuery("#accordion").accordion({
			header : 'h5',
			autoHeight : false,
			collapsible: true,
		});
		
		$('input[name=check]').click(function () 
		{
		    if($("input[name=check]").is(':checked')){
		        $('#associateContract-button').show();
		    }else{
		        $('#associateContract-button').hide();
		    }
		});
	});
	
	function onSuccessExecute(data)
	{
		oTableAvailableContract.draw(true);
		oTablePlanContract.draw(true);
	}
	
	function availableContract(searchFormId,data)
	{
		var planindex=$('#planIndex').val();
		if(planindex != '')
		{
			data['appFilter']="table.pmc.planIndex:"+ planindex;
		}
	}
	
	function associateContract()
	{
		var planIndex = $("#planIndex").val();
		console.log("Call associateContract");
		var actionContractUrl = "<%=associateContractURL%>";
		actionContractUrl = actionContractUrl.replace("PLAN_INDEX", planIndex);
		confirmDelRecords('delmultiple', actionContractUrl, oTableAvailableContract, '', 'Are you sure you want to associate this contract to plan '+ planName +'?','json','associateItem','check',false,onSuccessCallBackAssociated); 
		oTablePlanContract.draw(true);
	}
	var onSuccessCallBackAssociated = function(data){
		showSuccessAlert('#oTableAvailableContract','<liferay-ui:message key="associateContract_AssociatePlanWithContract_SUCCESS"/>');
	}
</script>

<alepo-datatable:datatable tableIdentifier="oTableAvailableContract" 
	datatableColumns="
	checkbox,
	table.contract.contractIndex,
	table.contract.name,
	table.contract.tenure,
	[d]table.contract.availableFrom,
	[d]table.contract.withdrawOn,
	table.contract.description"
	queryId="contractNotAssociatedWithPlan.list"
	deleteVisible="false"
	languageKeyPrefix="PlanContractMapping"
	entityClass="<%=PlanContractMapping.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	hiddenColumnsIndex="1"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	beforecallbackfunction="availableContract"
	addVisible="false">
	<actionHTML>
		<button id="associateContract-button" class="associate-button add-button float-right" type="button" 
        onClick="javascript: associateContract();" style="display:none;">
    <i class="fa-solid fa-plus btn-icon"></i> <liferay-ui:message key='ASSOCIATE_WITH_CONTRACT'/>
</button>
	</actionHTML>
	<fnrender columnIndex="0">
		return "<input type='checkbox' name='associateItem' value='"+ row['contractIndex'] + "' onClick=\"checkAllRev('associateItem','check','associateContract-button');\" />";
	</fnrender>
</alepo-datatable:datatable>