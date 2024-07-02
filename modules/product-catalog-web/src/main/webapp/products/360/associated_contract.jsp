<%@ include file="../../init.jsp"%>

<%
	String checkbox = "<input type='checkbox' name='check' onClick=" + 
    	"checkAll(this,'deleteItem','openContractFirst');></input>";
	
    long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true, "contract_WAR_productcatalog");	
	PortletURL deleteContractProductAssociationUrl = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	deleteContractProductAssociationUrl.setParameter("CMD", "disassociateContractFromProduct");
	deleteContractProductAssociationUrl.setParameter("ENTITY", PlanContractMapping.class.getName());
	PortletURL url = PortletURLFactoryUtil.create(request, "contract_WAR_productcatalog", plidVal, PortletRequest.RENDER_PHASE);
	url.setParameter("mvcPath", "/contract/contract_form.jsp");
	url.setParameter("CMD", "form");
	url.setParameter("pIndex", "pIndexValue");
	url.setParameter("requestFrom", "planAssociation");
	url.setParameter("ENTITY", Contract.class.getName());
	url.setWindowState(LiferayWindowState.POP_UP);
	
%>

<script type="text/javascript">
	jQuery(document).ready(function() 
	{	
		$('#openContractFirst').click( function ()
		{
			$('#collapseContractTwo').collapse('show');
	    });
		
		$('#load-contractcreatePage').click( function ()
	    {

			$('#collapseContractThree').collapse('show');
			$('#openCreateContract').click();
			getContractCreatePageUrl();
			datepickerDestroyandRecreate();
			
	    });
		
		$("#openCreateContract").click(function()
		{		
			getContractCreatePageUrl();
			datepickerDestroyandRecreate();
		});
		
	});
	
	function associatedContract(searchFormId,data)
	{
		var planindex=$('#planIndex').val();
		console.log("PlanIndex :",planindex);
		if(planindex != '')
		{
			data['appFilter']="table.P.planIndex:"+ planindex;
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
		var url='<%=url%>';
		url = url.replace("pIndexValue",$('#planIndex').val());
		displayPage(url.toString(), 'contractCreatePageHolder', 'onContractCreatePageUrlSuccess');
	}
	
	function onContractCreatePageUrlSuccess(data){
		$('#contract-fm').attr("onsuccess",'afferContractAdded');
	}
	
	function afferContractAdded(data)
	{
		//$("#contractCreatePageHolder").html("");
		oTablePlanContract.draw(true);	   
	}
</script>

<alepo-core:div class="card">
    <alepo-core:div class="alepo-card-body">
        <alepo-core:div class="accordion" id="alepo-contracts-accordion">
     
            <alepo-core:div class="card">
                <alepo-core:div class="alepo-accordion-header card-header" data-toggle="collapse" data-target="#collapseContractOne" aria-expanded="true" id="associated_contracts">
                    <a class="accordion-toggle generic-text-color" data-toggle="collapse" data-parent="#accordion" href="#collapseContractOne"><liferay-ui:message key="ASSOCIATED_CONTRACT"/></a>
                </alepo-core:div>
                <alepo-core:div id="collapseContractOne" class="collapse show" data-parent="#alepo-contracts-accordion">
                    <alepo-core:div class="card-body">
                        <div id="contractServicesHolder">
                            <alepo-datatable:datatable tableIdentifier="oTablePlanContract" 
                                    datatableColumns="checkbox,
                                    table.PM.plancontractmappingindex,
                                    table.contract.name,
                                    table.contract.tenure,
                                    [d]table.contract.availableFrom,
                                    [d]table.contract.withdrawOn,
                                    table.contract.description"
                                    queryId="planContractMapping.list"
                                    deleteVisible="false"
                                    languageKeyPrefix="PlanContractMapping"
                                    entityClass="<%=PlanContractMapping.class.getName() %>"
                                    processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
                                    sAjaxSource="<%=cleanResourceURL.toString() %>"
                                    hiddenColumnsIndex="1"
                                    beforecallbackfunction="associatedContract"
                                    addVisible="false">
                                    <actionHTML>
                                        <button id="openContractFirst" class="add-button float-right" type="button">
											<i class="fa-solid fa-plus btn-icon"></i> <liferay-ui:message key="ASSOCIATE_WITH_EXISTING_CONTRACT"/>
										</button>
										<button id="load-contractcreatePage" class="add-button float-right" type="button">
											<i class="fa-solid fa-plus btn-icon"></i> <liferay-ui:message key="ASSOSIATE_NEW_CONTRACT"/>
										</button>
										<button id="deleteContractAssociation" class="delete-button float-right" type="button" style="display: none;" onclick="disassociteContract();">
											<i class="fa-regukar fa-trash-can btn-icon"></i> <liferay-ui:message key="DELETE_PLAN_ASSOCIATION"/>
										</button>
                                    </actionHTML>
                                    <fnrender columnIndex="0"> 
                                        return "<input type='checkbox' name='deleteItem' value='"+ row['plancontractmappingindex'] + "' onClick='checkAllRev()' />";
                                    </fnrender>
                            </alepo-datatable:datatable>
                        </div> 
                    </alepo-core:div>
                </alepo-core:div>
            </alepo-core:div>
        
		  	<alepo-core:div class="card">
                <alepo-core:div class="alepo-accordion-header card-header collapsed" data-toggle="collapse" data-target="#collapseContractThree" aria-expanded="false" id="openCreateContract">
                   <a class="accordion-toggle generic-text-color collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapseContractThree"><liferay-ui:message key="ASSOSIATE_NEW_CONTRACT"/></a>
                </alepo-core:div>
                <alepo-core:div id="collapseContractThree" class="collapse" data-parent="#alepo-contracts-accordion">
                    <alepo-core:div class="card-body">
                        <div id="contractCreatePageHolder"> </div>
                    </alepo-core:div>
                </alepo-core:div>
            </alepo-core:div>

            <alepo-core:div class="card">
                <alepo-core:div class="alepo-accordion-header card-header collapsed" data-toggle="collapse" data-target="#collapseContractTwo" aria-expanded="false" id="disassociated_contracts">
                    <a class="accordion-toggle generic-text-color collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapseContractTwo"><liferay-ui:message key="ASSOCIATE_WITH_EXISTING_CONTRACT"/></a>
                </alepo-core:div>
                <alepo-core:div id="collapseContractTwo" class="collapse" data-parent="#alepo-contracts-accordion">
                    <alepo-core:div class="card-body">
                        <jsp:include page="disassociated_contract.jsp"/>
                    </alepo-core:div>
                </alepo-core:div>
            </alepo-core:div>
        
		</alepo-core:div>
    </alepo-core:div>
</alepo-core:div>
