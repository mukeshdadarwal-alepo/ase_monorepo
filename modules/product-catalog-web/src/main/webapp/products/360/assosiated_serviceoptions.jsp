











<%@ include file="../../init.jsp"%>

<%
	PortletURL deleteUrl = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
		themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	deleteUrl.setParameter("CMD","deleteProductAssociation");
	deleteUrl.setParameter("planrecId","ServiceOption");
	deleteUrl.setParameter("ENTITY",PlanServiceOptions.class.getName());
	
	long plidVal=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true, "services_WAR_productcatalog");
	
	PortletURL editURL = PortletURLFactoryUtil.create(request, "services_WAR_productcatalog", plidVal, PortletRequest.RENDER_PHASE);
	editURL.setParameter("mvcPath", "/services/services_update360.jsp");
	editURL.setParameter("CMD", "update360");
	editURL.setParameter("recId", "recIdValue");
	editURL.setParameter("ENTITY", Services.class.getName());
	editURL.setWindowState(LiferayWindowState.NORMAL);
	
	PortletURL editURL1 = PortletURLFactoryUtil.create(request, "services_WAR_productcatalog", plidVal, PortletRequest.RENDER_PHASE);
	editURL1.setParameter("mvcPath", "/serviceOptions/servicescost_update.jsp");
	editURL1.setParameter("CMD", "update");
	editURL1.setParameter("recId", "recIdValue");
	editURL1.setParameter("serviceIndex", "serviceIndexValue");
	editURL1.setParameter("isOptionAddEvent", "1");
	editURL1.setParameter("ENTITY", ServiceOptions.class.getName());
	editURL1.setWindowState(LiferayWindowState.NORMAL);
	
    PortletURL editURL2 = PortletURLFactoryUtil.create(request, "services_WAR_productcatalog", plidVal, PortletRequest.RENDER_PHASE);
	editURL2.setParameter("mvcPath", "/serviceOptions/servicecost_form_360.jsp");
	editURL2.setParameter("CMD", "form360");
	editURL2.setParameter("pIndex", "pIndexValue");
	editURL2.setParameter("serviceName", "");
	editURL2.setParameter("serviceIndex", "-1");
	editURL2.setParameter("isOptionAddEvent", "1");
	editURL2.setParameter("plan360", "back");
	editURL2.setParameter("ENTITY", ServiceOptions.class.getName());
	editURL2.setWindowState(LiferayWindowState.POP_UP);
	
 %>
<script type="text/javascript">

	function getEditUrl(pKey)
	{
		var url='<%=editURL%>';
		url = url.replace("recIdValue",pKey);
		window.open(url, '_blank');
	}
	
	function getEditUrl1(pKey,serviceIndex)
	{
		var url='<%=editURL1%>';
		url = url.replace("recIdValue",pKey);
		url = url.replace("serviceIndexValue",serviceIndex);
		window.open(url, '_blank');
	}

	function getServiceOptionCreatePageUrl()
	{
		var url='<%=editURL2%>';
		url = url.replace("pIndexValue",$('#planIndex').val());
		displayPage(url, 'serviceOptionCreatePageHolder', 'onServiceOptionCreatePageUrlSuccess');
	}
	
	function onServiceOptionCreatePageUrlSuccess(data){
		$('#alepo-servicecost-fm').attr("onsuccess",'afferServiceOptionAdded');
		$("#alepo-servicecost-fm").append("<input type='hidden' name='planIndex' value='"+$("#serviceOptionIndex").val()+"'>");
		$("#alepo-servicecost-fm").append("<input type='hidden' name='pIndex' value='"+$('#planIndex').val()+"' >");
		$("#alepo-servicecost-fm").find('.actions').append("<input class='cancel-button' type='button' value='Cancel' onClick='displayPage(backurl(),\"serviceOptionCreatePageHolder\",\"extendSuccessActionOnBack\");' >");
	}


	function backurl(){
		var url = Liferay.PortletURL.createRenderURL();
		url.setWindowState("exclusive");
		url.setPlid('<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "products_WAR_ocsbusinessconfig")%>');
		url.setPortletId('products_WAR_ocsbusinessconfig');
		url.setParameter("CMD","assasoisiatedServiceOptions");
		url.setPortletMode("view");
		url.setParameter('recId',"<%=request.getParameter("planrecId")%>");
		url.setParameter("struts_action","/ase/products_action");
		return url;
	}

	function afferServiceOptionAdded(data)
	{
		$('#serviceName').html($('#serviceNameId').text());
		$('#serviceIndex').val($('#serviceIndexhiddenId').val());
		$('#serviceOptionName').html(data.entity.ServiceOptionName);
 		$('#serviceOptionIndex').val(data.entity.ServiceOptionIndex);
		$("#serviceOptionCreatePageHolder").html("");
		oTablePlanServicesCost.draw(true);
		$('#collapseThree').collapse('hide');
	}

	function bindBackButton(result)
	{
		$("#assosiatedServicesHolder").show();
		$("#serviceOptionCreatePageHolder").html("");
		$("#serviceOptionCreatePageHolder").hide();
		//$("#serviceOptionListPageHolder").html("");
		$("#serviceOptionListPageHolder").hide("");
		$("#servicesHolder").hide();
		$("#servicescostSearch").show();
		if(result.statusCode==0)
		{ 		
			$('#resultMessage').show();
			$('#resultMessage').attr('class','portlet-msg-success');
		}
		else
		{
		   	$('#resultMessage').hide();
		}
		
		oTablePlanServicesCost.draw(true);
	}

	var onSuccessCallBack = function(data){
		showSuccessAlert('#assosiatedServicesHolder', '<liferay-ui:message key="deleteProductAssociation_SUCCESS"/>');
	}

	function dissacisateServiceOptions()
	{
		$('#resultMessage').hide();
		var count=getCheckedcount();
		confirmDelRecords('delmultiple', '<%=deleteUrl.toString()%>',oTablePlanServicesCost,' ',count +' Record(s) selected. Are you sure to disassociate?','json','deleteItem','check',false,onSuccessCallBack);
		//$('#oTablePlanServicesCost-list').find('.delete-button').css('display','none');
		oTableDisPlanServicesCost.draw(true);
		oTablePlanServicesCost.draw(true);
	}  
 

	function getCheckedcount() 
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
	
	function pushfunction(formId, data)
	{
		var planindex=$('#planIndex').val();
		if(planindex != '')
		{
			data['appFilter']="table.planserviceoptions.planIndex:"+ planindex;
		}
	}
  
	jQuery(document).ready(function() 
	{
		$('#openfirst').click( function ()
		{
			$('#collapseTwo').collapse('show');
		});
		$('#load-serviceOptioncreatePage').click( function ()
		{
			getServiceOptionCreatePageUrl();
			$('#collapseThree').collapse('show');
		});
		$("#createAssociate_ServiceOptions").click(function()
		{		
			getServiceOptionCreatePageUrl();
		});
	});
</script>
<alepo-core:div class="card">
	<alepo-core:div class="alepo-card-body">
		<alepo-core:div class="accordion" id="alepo-serviceoptions-accordion">
	 
			<alepo-core:div class="card">
				<alepo-core:div class="alepo-accordion-header card-header" data-toggle="collapse" data-target="#collapseOne" aria-expanded="true" id="associated_ServiceOptions">
					<a class="accordion-toggle generic-text-color" data-toggle="collapse" data-parent="#accordion" href="#collapseOne">
						<liferay-ui:message key="AssociatedServices_LIST"/>
					</a>
				</alepo-core:div>
				<alepo-core:div id="collapseOne" class="collapse show" data-parent="#alepo-serviceoptions-accordion">
					<alepo-core:div class="card-body">
						<div id="assosiatedServicesHolder">
							<alepo-datatable:datatable tableIdentifier="oTablePlanServicesCost"
								datatableColumns="
								  checkbox,
								  table.planserviceoptions.planserviceoptionindex,
								  table.services.serviceIndex,
								  table.planserviceoptions.planindex,
								  table.serviceoptions.serviceOptionIndex,
								  table.services.serviceName,
								  table.services.serviceDisplayName,
								  table.serviceoptions.serviceoptionname,
								  table.serviceoptions.serviceoptiondisplayname,
								  table.serviceoptions.description"
								queryId="plansServices.list"
								deleteVisible="false"
								languageKeyPrefix=""
								entityClass="<%=ServiceOptions.class.getName() %>"
								processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
								sAjaxSource="<%=cleanResourceURL.toString() %>"
								hiddenColumnsIndex="1,2,3,4,6,8"
								beforecallbackfunction="pushfunction"
								addVisible="false">
								
								<actionHTML>
									   <label  id="resultMessage" style="display:none" > Association done successfully </label>
									   <button id="load-serviceOptioncreatePage" class="add-button float-right" type="button">
										<i class="fa-solid fa-plus btn-icon"></i> <liferay-ui:message key="ASSOSIATE_NEW_SERVICEOPTION"/>
									</button>
									<button id="openfirst" class="add-button float-right" type="button">
										<i class="fa-solid fa-plus btn-icon"></i> <liferay-ui:message key="ASSOSIATE_WITH_EXISTING_SERVICEOPTION"/>
									</button>
									<button id="oTablePlanServicesCost_delete-button" class="delete-button float-right" type="button" style="display: none;" onclick="dissacisateServiceOptions();">
										<i class="fa-solid fa-minus btn-icon"></i> <liferay-ui:message key="DELETE_PLAN_ASSOSIATION"/>
									</button>
								</actionHTML>
								
								<fnrender columnIndex="2"> 
									return row['serviceIndex'];
								</fnrender>


								<fnrender columnIndex="5"> 
									return '<a href="javascript:;;" onclick=getEditUrl("'+row['serviceIndex']+'") >'+row['serviceName']+'</a>';
								</fnrender>	
						
								<fnrender columnIndex="7"> 
									return '<div id="'+row['planserviceoptionindex']+'" class="idHolder" >'+'<a href="javascript:;;" onclick=getEditUrl1("'+row['serviceOptionIndex']+'","'+row['serviceIndex']+'")>'+(row['serviceoptionname'])+'</a></div>';
								</fnrender>	
						
					
								<fnrender columnIndex="0"> 
									return '<input type="checkbox" name="deleteItem" value="'+ row['planserviceoptionindex'] + '" onClick="checkAllRev(\'deleteItem\',\'check\',\'oTablePlanServicesCost_delete-button\',\'oTablePlanServicesCost-table\');" />';
								</fnrender>	
							</alepo-datatable:datatable>
						</div> 
					</alepo-core:div>
				</alepo-core:div>
			</alepo-core:div>
		
			<alepo-core:div class="card">
				<alepo-core:div class="alepo-accordion-header card-header bdr-bottom-radius collapsed " data-toggle="collapse" data-target="#collapseTwo" aria-expanded="false" id="disassociated_ServiceOptions">
					<a class="accordion-toggle generic-text-color collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapseTwo">
						<liferay-ui:message key="ASSOSIATE_WITH_EXISTING_SERVICEOPTION"/>
					</a>
				</alepo-core:div>
				<alepo-core:div id="collapseTwo" class="collapse" data-parent="#alepo-serviceoptions-accordion">
					<alepo-core:div class="card-body">
						<jsp:include page="disassosiated_serviceoptions.jsp" />
					</alepo-core:div>
				</alepo-core:div>
			</alepo-core:div>
		
			<alepo-core:div class="card">
				<alepo-core:div class="alepo-accordion-header card-header bdr-bottom-radius collapsed" data-toggle="collapse" data-target="#collapseThree" aria-expanded="false" id="createAssociate_ServiceOptions">
					<a class="accordion-toggle generic-text-color collapsed" data-toggle="collapse" data-parent="#accordion" href="#collapseThree">
						<liferay-ui:message key="ASSOSIATE_NEW_SERVICEOPTION"/>
					</a>
				</alepo-core:div>
				<alepo-core:div id="collapseThree" class="collapse" data-parent="#alepo-serviceoptions-accordion">
					<alepo-core:div class="card-body">
						<alepo-core:div id="serviceOptionCreatePageHolder"> </alepo-core:div>
					</alepo-core:div>
				</alepo-core:div>
			</alepo-core:div>
			
		</alepo-core:div>
	</alepo-core:div>
</alepo-core:div>