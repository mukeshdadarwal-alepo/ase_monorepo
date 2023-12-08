<%@ include file="../../init.jsp"%>

<%
	String checkbox = "<input type='checkbox' name='check' onClick=" + 
    	"checkAll(this,'deleteItem','openContractFirst');></input>";

	PortletURL deleteContractProductAssociationUrl = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	String strutsPath = "/ase/services_plan_action";
	deleteContractProductAssociationUrl.setParameter("mvcPath", strutsPath);
	deleteContractProductAssociationUrl.setParameter("CMD", "disassociateContractFromProduct");
	deleteContractProductAssociationUrl.setParameter("ENTITY", PlanContractMapping.class.getName());
	
%>

<script type="text/javascript">
	jQuery(document).ready(function() 
	{
		jQuery("#accordionDiv").accordion({
			header : 'h5',
			autoHeight : false,
			collapsible: true,
		});
		
		$('#openContractFirst').click( function ()
		{
	        $('#accordionDiv').accordion('activate',1);
	    });
		
		$('#load-contractcreatePage').click( function ()
	    {
	        $('#accordionDiv').accordion('activate',2);
			getContractCreatePageUrl();
	    });
		
		$("#load-createContract").click(function(){
			getContractCreatePageUrl();
		});
		
	});
	
	function associatedContract(searchFormId,aoData)
	{
		var planindex=$('#planIndex').val();
		if(planindex != '')
		{
			aoData.push({ 'name':'appFilter','value':'table.P.planIndex:'+planindex});
		}
	}
	
	function bindBackButton(result)
	{
		oTablePlanContract.draw(true);
		oTableAvailableContract.draw(true);
	}
	
	function disassociteContract()
	{
		var count = getSelectedContractCount();
		confirmDelRecords('delmultiple', '<%=deleteContractProductAssociationUrl.toString()%>',oTablePlanContract,' ','Are you sure to disassociate?','json','deleteItem','check');
		//$('#oTablePlanServicesCost-list').find('.delete-button').css('display','none');
		oTableAvailableContract.draw(true);
		oTablePlanContract.draw(true);
	}
	
	function getSelectedContractCount() 
	{
		var items = document.getElementsByName("deleteItem");
		var checkedCount=0;
		for (i=0; i< items.length; i++)
		{
	        if(items[i].checked)
	        {
	        	checkedCount += 1;
	        }
		}
		return checkedCount;
	}
	
	
	function getContractCreatePageUrl(){
		var url = Liferay.PortletURL.createRenderURL();
		url.setWindowState("exclusive");
		url.setPlid('<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "contract_WAR_productcatalog5231")%>');
		url.setPortletId('contract_WAR_productcatalog5231');
		url.setPortletMode("view");
		url.setParameter("mvcPath", "/ase/contract_action");
		url.setParameter("CMD", "form");
		url.setParameter("ENTITY", '<%=Contract.class.getName()%>');
		url.setParameter("pIndex", $('#planIndex').val());
		url.setParameter("requestFrom", "planAssociation");
		displayPage(url.toString(), 'contractCreatePageHolder', 'onContractCreatePageUrlSuccess');
	}
	
	function onContractCreatePageUrlSuccess(data){
		$('#contract-fm').attr("onsuccess",'afferContractAdded');
	}
	
	function afferContractAdded(data)
	{
		$("#contractCreatePageHolder").html("");
		oTablePlanContract.draw(true);	   
	}
</script>

<div id="accordionDiv">
	<div id="content-panel">
		<h5 class="portlet-msg-accordian"><a href="#"><liferay-ui:message key="ASSOCIATED_CONTRACT"/></a></h5>
		<div class="ui-accordion ui-accordion-content ui-widget-content">   	
			<div id="contractServicesHolder">
				<alepo-datatable:datatable tableIdentifier="oTablePlanContract" 
					datatableColumns="table.PM.plancontractmappingindex,
					table.contract.name,
					table.contract.tenure,
					[d]table.contract.availableFrom,
					[d]table.contract.withdrawOn,
					table.contract.description,
					checkbox"
					queryId="planContractMapping.list"
					deleteVisible="false"
					languageKeyPrefix="PlanContractMapping"
					entityClass="<%=PlanContractMapping.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath=""
					hidddenColumnsIndex="0"
					beforecallbackfunction="associatedContract"
					addVisible="false">
					<actionHTML>
						<input id="openContractFirst" type="Button" value='<liferay-ui:message key="ASSOCIATE_WITH_EXISTING_CONTRACT"/>'/>
						<input id="load-contractcreatePage" class="add-button" type="Button" value='<liferay-ui:message key="ASSOSIATE_NEW_CONTRACT"/>'/>
						<input class="delete-button" id="deleteContractAssociation" type="Button" style="display: none;" value='<liferay-ui:message key="DELETE_PLAN_ASSOCIATION"/>' onclick="disassociteContract();"/>
					</actionHTML>
					<fnrender columnIndex="6"> 
						return "<input type='checkbox' name='deleteItem' value='"+ row[0] + "' onClick='checkAllRev()' />";
					</fnrender>
				</alepo-datatable:datatable>
			</div>
		</div>
		<h5 class="portlet-msg-accordian"><a href="#" id="load-contract-listPage"><liferay-ui:message key="ASSOCIATE_WITH_EXISTING_CONTRACT"/></a></h5>
		<div class="ui-accordion ui-accordion-content ui-widget-content">
			<jsp:include page="disassociated_contract.jsp"/>
		</div>
		<h5 class="portlet-msg-accordian"><a href="#" id="load-createContract"><liferay-ui:message key="ASSOSIATE_NEW_CONTRACT"/></a></h5>
		<div class="ui-accordion ui-accordion-content ui-widget-content" id="openCreateContract" style="display:none;">
			<div id="contractCreatePageHolder"> </div>
		</div>
	</div>
</div>