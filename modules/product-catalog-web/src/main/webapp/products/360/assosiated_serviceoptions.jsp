<%@page import="com.alepo.product.ase.model.Plan"%>
<%@page import="com.alepo.product.ase.model.Services"%>
<%@page import="com.liferay.portal.kernel.util.HttpUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="com.alepo.product.ase.model.ServiceOptions"%>
<%@page import="com.alepo.product.ase.model.PlanServiceOptions"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@ include file="../../init.jsp"%>

<%
    Log logger=LogFactoryUtil.getLog(Plan.class.getName());
	String checkBox = "<input type='checkbox' name='check' onClick='checkAll(this);'/>";
	logger.debug("testing" +request.getParameter("planrecId"));
	String recId = "";
	if(request.getParameter("planrecId") == null)
	{
	    recId = "0";
	}
	else
	{
	    recId = request.getParameter("planrecId");
	}
	String serviceOptionIndex = request.getParameter("serviceoptionindex");
	
	PortletURL deleteUrl = renderResponse.createActionURL();
	String strutsPath = "/ase/services_plan_action";
	deleteUrl.setParameter("struts_action", strutsPath);
	deleteUrl.setParameter("CMD","deleteProductAssociation");
	deleteUrl.setParameter("planrecId","ServiceOption");
	deleteUrl.setParameter("ENTITY",PlanServiceOptions.class.getName());
 %>


<script type="text/javascript">

	function getEditUrl(pKey)
	{
		var urledit = Liferay.PortletURL.createRenderURL();
	    urledit.setWindowState("NORMAL");
		urledit.setPlid('<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "services_WAR_productcatalog5231")%>');
		urledit.setPortletId('services_WAR_productcatalog5231');
		urledit.setParameter("CMD","update360");
		urledit.setPortletMode("view");
		urledit.setParameter("struts_action","/ase/services_action");
		urledit.setParameter("ENTITY",'<%=Services.class.getName()%>');
		urledit.setParameter("recId",pKey);
		window.open(urledit, '_blank');
	}
	
	function getEditUrl1(pKey,serviceIndex)
	{
	    var urledit = Liferay.PortletURL.createRenderURL();
	    urledit.setWindowState("NORMAL");
		urledit.setPlid('<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "services_WAR_productcatalog5231")%>');
		urledit.setPortletId('services_WAR_productcatalog5231');
		urledit.setParameter("CMD","update");
		urledit.setPortletMode("view");
		urledit.setParameter("struts_action","/ase/servicescost_action");
		urledit.setParameter("ENTITY",'<%=ServiceOptions.class.getName()%>');
		urledit.setParameter("recId",pKey);
		urledit.setParameter("serviceIndex",serviceIndex);
		urledit.setParameter("isOptionAddEvent","1");
		//window.location=urledit;
		window.open(urledit, '_blank');
	}

	function getServiceOptionCreatePageUrl(){
		var url = Liferay.PortletURL.createRenderURL();
		url.setWindowState("exclusive");
		url.setPlid('<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "services_WAR_productcatalog5231")%>');
		url.setPortletId('services_WAR_productcatalog5231');
		url.setParameter("CMD","form360");
		url.setPortletMode("view");
		url.setParameter("struts_action","/ase/servicescost_action");
		url.setParameter("ENTITY",'<%=ServiceOptions.class.getName()%>');
		url.setParameter("serviceName","");
		url.setParameter("serviceIndex","-1");
		url.setParameter("isOptionAddEvent","1");
		url.setParameter("plan360", "back");
		url.setParameter("pIndex",$('#planIndex').val());
		displayPage(url.toString(), 'serviceOptionCreatePageHolder', 'onServiceOptionCreatePageUrlSuccess');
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
		url.setPlid('<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "products_WAR_ocsbusinessconfig5231")%>');
		url.setPortletId('products_WAR_ocsbusinessconfig5231');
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
		oTablePlanServicesCost.fnDraw(true);	   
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
		
		oTablePlanServicesCost.fnDraw(true);
	}


	function dissacisateServiceOptions()
	{
		$('#resultMessage').hide();
		var count=getCheckedcount();
		confirmDelRecords('delmultiple', '<%=deleteUrl.toString()%>',oTablePlanServicesCost,' ',count +' Record(s) selected. Are you sure to disassociate?','json');
		//$('#oTablePlanServicesCost-list').find('.delete-button').css('display','none');
		oTableDisPlanServicesCost.fnDraw(true);
		oTablePlanServicesCost.fnDraw(true);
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
	
	function pushfunction(searchFormId,aoData)
	{
		var planindex=$('#planIndex').val();
		if(planindex != '')
		{
			aoData.push({ 'name':'appFilter','value':'table.planserviceoptions.planIndex:'+planindex});
		}
	}
  

	jQuery(document).ready(function() 
	{
		jQuery("#accordion").accordion({
			header : 'h5',
			autoHeight : false,
			collapsible: true,
		});
		
	    $('#openfirst').click( function ()
		{
	        $('#accordion').accordion('activate',1);
	    });
	 
		$('#load-serviceOptioncreatePage').click( function ()
	    {
	        $('#accordion').accordion('activate',2);
			getServiceOptionCreatePageUrl();
	    });
		$("#load-serviceList").click(function(){
			getServiceOptionCreatePageUrl();
		});
	});
</script>

<div id="accordion">
	<div id="content-panel">
		<h5 class="portlet-msg-accordian"><a href="#"><liferay-ui:message key="AssociatedServices_LIST"/></a></h5>
		<div class="ui-accordion ui-accordion-content ui-widget-content">   	
			<div id="assosiatedServicesHolder">
				<alepo-datatable:datatable tableIdentifier="oTablePlanServicesCost"
					datatableColumns="
					  table.planserviceoptions.planserviceoptionindex,
					  table.services.serviceIndex,
					  table.planserviceoptions.planindex,
					  table.serviceoptions.serviceOptionIndex,
					  table.services.serviceName,
					  table.services.serviceDisplayName,
					  table.serviceoptions.serviceoptionname,
					  table.serviceoptions.serviceoptiondisplayname,
					  table.serviceoptions.description,

					  checkbox"			  
					queryId="plansServices.list"
					deleteVisible="false"
					languageKeyPrefix="AssociatedServices"
					entityClass="<%=ServiceOptions.class.getName() %>"
					hidddenColumnsIndex="0,1,2,3,5,7"
					beforecallbackfunction="pushfunction"
					addVisible="false">
					
					<actionHTML>
						   <label  id="resultMessage" style="display:none" > Association done successfully </label>
							<input id="openfirst" type="Button" value='<liferay-ui:message key="ASSOSIATE_WITH_EXISTING_SERVICEOPTION"/>'/>
							<input id="load-serviceOptioncreatePage" class="add-button" type="Button" value='<liferay-ui:message key="ASSOSIATE_NEW_SERVICEOPTION"/>'/>
						   <input  class="delete-button" id="delete1" type="Button" style="display: none;"  value='<liferay-ui:message key="DELETE_PLAN_ASSOSIATION"/>' onclick="dissacisateServiceOptions();"/>
					</actionHTML>
					<searchColumnCriterias columnName="table.services.serviceIndex">
						eq=Is,ge=Greater Than Equals,le=Less Than Equals
					</searchColumnCriterias>
			
					<searchColumnCriterias columnName="table.planserviceoptions.planserviceoptionindex">
						eq=Is,ge=Greater Than Equals,le=Less Than Equals
					</searchColumnCriterias>
			
					<searchColumnCriterias columnName="table.planserviceoptions.planindex">
						eq=Is,ge=Greater Than Equals,le=Less Than Equals
					</searchColumnCriterias>
			
					<searchColumnCriterias columnName="table.serviceOptions.serviceOptionIndex">
						eq=Is,ge=Greater Than Equals,le=Less Than Equals
					</searchColumnCriterias>
			
				
					
					<fnrender columnIndex="1"> 
						return oObj.aData[1];
					</fnrender>
				
					<fnrender columnIndex="4"> 
						return '<a href="javascript:;;" onclick=getEditUrl("'+oObj.aData[1]+'") >'+oObj.aData[4]+'</a>';
					</fnrender>	
			
					<fnrender columnIndex="6"> 
						return '<div id="'+oObj.aData[0]+'" class="idHolder" >'+'<a href="javascript:;;" onclick=getEditUrl1("'+oObj.aData[3]+'","'+oObj.aData[1]+'")>'+(oObj.aData[6])+'</a></div>';
					</fnrender>	
			
					<fnrender columnIndex="9"> 
						
						return '<input type="checkbox" name="deleteItem"' +  ' value="'+ oObj.aData[0] + '"' + ' onClick="checkAllRev();" />';
					</fnrender>	
				</alepo-datatable:datatable>
			</div> 
		</div>
		<h5 class="portlet-msg-accordian"><a href="#" id="load-serviceOption-listPage"><liferay-ui:message key="ASSOSIATE_WITH_EXISTING_SERVICEOPTION"/></a></h5>
		<div class="ui-accordion ui-accordion-content ui-widget-content">
			<jsp:include page="disassosiated_serviceoptions.jsp"/>
		</div>    	
		<h5 class="portlet-msg-accordian"><a href="#" id="load-serviceList"><liferay-ui:message key="ASSOSIATE_NEW_SERVICEOPTION"/></a></h5>
		<div class="ui-accordion ui-accordion-content ui-widget-content" id="open1" style="display:none;">
			<div id="serviceOptionCreatePageHolder"> </div>
		</div>
	</div>
</div>