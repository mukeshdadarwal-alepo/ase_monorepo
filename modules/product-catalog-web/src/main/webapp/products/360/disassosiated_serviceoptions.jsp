<%@page import="com.liferay.portal.kernel.language.LanguageUtil"%>
<%@ include file="../../init.jsp"%>

<%
	PortletURL assosiateServiceOptionURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
			themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	assosiateServiceOptionURL.setParameter("CMD", "associateProducts");
	assosiateServiceOptionURL.setParameter("planIndex", "PLAN_INDEX");
	assosiateServiceOptionURL.setParameter("ENTITY", PlanServiceOptions.class.getName());
	
	List<ServiceOptions> serviceOptionsList = ServiceOptionsLocalServiceUtil.getServiceOptionses(0, ServiceOptionsLocalServiceUtil.getServiceOptionsesCount());
	
	Layout layout4=LayoutLocalServiceUtil.getFriendlyURLLayout(themeDisplay.getScopeGroupId(), true, "/add-on-service");
	PortletURL editURL3 = PortletURLFactoryUtil.create(request, "services_WAR_productcatalog", layout4.getPlid(), PortletRequest.RENDER_PHASE);
	editURL3.setParameter("mvcPath", "/serviceOptions/servicescost_update.jsp");
	editURL3.setParameter("CMD", "update");
	editURL3.setParameter("ENTITY", ServiceOptions.class.getName());
	editURL3.setParameter("serviceIndex", "serviceIndexValue");
	editURL3.setParameter("isOptionAddEvent", "1");
	editURL3.setParameter("recId", "recIdValue");
	editURL3.setWindowState(LiferayWindowState.NORMAL);
	
	Layout layout5=LayoutLocalServiceUtil.getFriendlyURLLayout(themeDisplay.getScopeGroupId(), true, "/add-on-service");
	PortletURL editURL4 = PortletURLFactoryUtil.create(request, "services_WAR_productcatalog", layout5.getPlid(), PortletRequest.RENDER_PHASE);
	editURL4.setParameter("mvcPath", "/services/services_update360.jsp");
	editURL4.setParameter("CMD", "update360");
	editURL4.setParameter("ENTITY", Services.class.getName());
	editURL4.setParameter("recId", "recIdValue");
	editURL4.setWindowState(LiferayWindowState.NORMAL);
%>
<script type="text/javascript">

	function getEditUrl1(pKey,serviceIndex)
	{
		var url='<%=editURL3%>';
		url = url.replace("recIdValue",pKey);
		url = url.replace("serviceIndexValue",serviceIndex);
		window.open(url, '_blank');
	}

	function getEditUrl(pKey)
	{
		var url='<%=editURL4%>';
		url = url.replace("recIdValue",pKey);
		window.open(url, '_blank');
	}

	jQuery(document).ready(function() 
	{
		planName = $('#planName_to_display_on_tab').val();
	});
	
	function onSuccessExecute(data)
	{
		bindBackButton(data);
	}
	var onSuccessCallBackAssociatedSO = function(data){
		showSuccessAlert('#oTableDisPlanServicesCost','<liferay-ui:message key="associateProducts_AssociatePlans_ASSOCIATION_SUCCESS"/>');
	}
	
	function associateServiceOption()
	{
		var planIndex = $("#planIndex").val();
		var actionUrl = "<%=assosiateServiceOptionURL%>";
		actionUrl = actionUrl.replace("PLAN_INDEX", planIndex);
		confirmDelRecords('delmultiple', actionUrl, oTableDisPlanServicesCost,'', 'Are you sure you want to associate this service option to plan '+ planName +' ?','json','soIndex','check',false,onSuccessCallBackAssociatedSO); 
		oTablePlanServicesCost.draw(true);
	}

	function pushfunctionInDisassociate(formId, data)
	{
    	var planindex=$('#planIndex').val();
		if(planindex != '')
		{
			data['replaceValues']='planIndex='+planindex;
		}
	}
</script>

<alepo-datatable:datatable tableIdentifier="oTableDisPlanServicesCost"
	datatableColumns="
		checkbox,
		table.services.serviceIndex,
		table.serviceOptions.serviceOptionIndex,
		table.services.serviceName,
		table.serviceOptions.serviceOptionName,
		table.serviceOptions.description,
		table.serviceOptions.providesTokens"
	searchColumns="
		table.serviceOptions.serviceOptionName,
	    table.services.serviceName"
	queryId="serviceOptionNotAssosiatedWithPlans.list"
	deleteVisible="false"
	beforecallbackfunction="pushfunctionInDisassociate"
	languageKeyPrefix=""
	entityClass="<%=ServiceOptions.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	sAjaxSource="<%=cleanResourceURL.toString() %>"
	hiddenColumnsIndex="1,2"
	sortedColumnIndex="2"
	aaSorting="[[2,'asc']]"
	addVisible="false" >
	<actionHTML>
		<button id="associateServiceOption-button" class="add-button float-right" type="button"><i class="fa-solid fa-plus btn-icon"></i> <liferay-ui:message key='ASSOCIATE_WITH_SERVICEOPTION'/>
		</button>
		<button id="oTableDisPlanServicesCost_delete-button" class="delete-button float-right" type="button" 
        onClick="associateServiceOption();" style="display:none;"><i class="fa-solid fa-plus btn-icon"></i> <liferay-ui:message key='ASSOSIATE_WITH_SERVICEOPTION'/>
       </button>
	</actionHTML>
	
	<fnrender columnIndex="2">
		return row['serviceOptionIndex'];
	</fnrender>
	
	<fnrender columnIndex="3">
		return '<a href="javascript:;;" onclick=getEditUrl("'+row['serviceIndex']+'") >'+row['serviceName']+'</a>';
	</fnrender>	
	
	<fnrender columnIndex="4">
		return '<a href="javascript:;;" onclick=getEditUrl1("'+row['serviceOptionIndex']+'","'+row['serviceIndex']+'")>'+(row['serviceOptionName'])+'</a>';
	</fnrender>	
	

	
	<fnrender columnIndex="0"> 
	
		return "<input type='checkbox' name='soIndex'" +  " value='"+ row['serviceOptionIndex'] + "'" + " onClick=\"checkAllRev('soIndex','check' ,'oTableDisPlanServicesCost_delete-button','oTableDisPlanServicesCost-table');\" />";
	</fnrender>	
</alepo-datatable:datatable>
<br/><br/>