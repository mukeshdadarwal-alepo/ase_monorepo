





<%@ page import="com.alepo.se.crm.pc.model.Plan" %>







<%@ include file="../../init.jsp"%>

<%
	String strutsPath = "/ase/products_action";
	String checkbox = "<input type='checkbox' name='checkServiceOptions' onClick=" + 
	"checkAll(this,'soIndex','assosiateServiceOption-button');></input>";
	
	PortletURL assosiateServiceOptionURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	assosiateServiceOptionURL.setParameter("mvcPath", strutsPath);
	assosiateServiceOptionURL.setParameter("CMD", "associateProducts");
	assosiateServiceOptionURL.setParameter("planIndex", "PLAN_INDEX");
	assosiateServiceOptionURL.setParameter("ENTITY", PlanServiceOptions.class.getName());
	
	List<BillingPolicy> accountTypesList = BillingPolicyLocalServiceUtil.getBillingPolicies(0, BillingPolicyLocalServiceUtil.getBillingPoliciesCount());
	
	PortletURL actionURLAjax = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
	actionURLAjax.setParameter("mvcPath", "/ase/products_tag");
	actionURLAjax.setParameter("CMD", "getTokens");
	actionURLAjax.setParameter("serviceOptionIndex", "test");
	
	boolean isMysql = (DBUtil.getInstance().getType() == DBUtil.TYPE_MYSQL);	
	
	DynamicQuery query = TagsAndTokensLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("type").eq(0));
	List<TagsAndTokens> tagsandtokensList = (List) TagsAndTokensLocalServiceUtil.dynamicQuery(query); 
	
	List<ServiceOptions> serviceOptionsList = ServiceOptionsLocalServiceUtil.getServiceOptionses(0, ServiceOptionsLocalServiceUtil.getServiceOptionsesCount());
%>

<script type="text/javascript">

	function getEditUrl1(pKey,serviceIndex)
	{
	    var urledit = Liferay.PortletURL.createRenderURL();
	    urledit.setWindowState("NORMAL");
		urledit.setPlid('<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "services_WAR_productcatalog5231")%>');
		urledit.setPortletId('services_WAR_productcatalog5231');
		urledit.setParameter("CMD","update");
		urledit.setPortletMode("view");
		urledit.setParameter("mvcPath","/ase/servicescost_action");
		urledit.setParameter("ENTITY",'<%=ServiceOptions.class.getName()%>');
		urledit.setParameter("recId",pKey);
		urledit.setParameter("serviceIndex",serviceIndex);
		urledit.setParameter("isOptionAddEvent","1");
		//window.location=urledit;
		window.open(urledit, '_blank');
	}

	function getEditUrl(pKey)
	{
		var urledit = Liferay.PortletURL.createRenderURL();
	    urledit.setWindowState("NORMAL");
		urledit.setPlid('<%=LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(), true, "services_WAR_productcatalog5231")%>');
		urledit.setPortletId('services_WAR_productcatalog5231');
		urledit.setParameter("CMD","update360");
		urledit.setPortletMode("view");
		urledit.setParameter("mvcPath","/ase/services_action");
		urledit.setParameter("ENTITY",'<%=Services.class.getName()%>');
		urledit.setParameter("recId",pKey);
		//window.location=urledit;
		window.open(urledit, '_blank');
	}

	jQuery(document).ready(function() 
	{
		$('#check').click(function () 
		{
		    if($("#check").is(':checked')){
		        $('#assosiateServiceOption-button').show();
		    }else{
		        $('#assosiateServiceOption-button').hide();
		    }
		});
		planName = $('#planName_to_display_on_tab').val();
	});
	
	function onSuccessExecute(data)
	{
		bindBackButton(data);
	}
	
	function associateServiceOption()
	{
		var planIndex = $("#planIndex").val();
		var actionUrl = "<%=assosiateServiceOptionURL%>";
		actionUrl = actionUrl.replace("PLAN_INDEX", planIndex);
		confirmDelRecords('delmultiple', actionUrl, oTableDisPlanServicesCost,'', 'Are you sure you want to associate this service option to plan '+ planName +' ?','json','soIndex','check'); 
		oTablePlanServicesCost.draw(true);
	}

	function pushfunctionInDisassociate(searchFormId,aoData)
	{
    	var planindex=$('#planIndex').val();
		if(planindex != '')
		{
			aoData.push({ 'name': 'replaceValues', 'value':'planIndex='+planindex });  
		}
	}
</script>

<alepo-datatable:datatable tableIdentifier="oTableDisPlanServicesCost"
	datatableColumns="
		table.services.serviceIndex,
		table.serviceOptions.serviceOptionIndex,
		table.services.serviceName,
		table.serviceOptions.serviceOptionName,
		table.serviceOptions.description,

		table.serviceOptions.providesTokens,
		checkbox"
	searchColumns="
		table.serviceOptions.serviceOptionName,
	    table.services.serviceName"
	queryId="serviceOptionNotAssosiatedWithPlans.list"
	deleteVisible="false"
	beforecallbackfunction="pushfunctionInDisassociate"
	languageKeyPrefix="DisassociatedServices"
	entityClass="<%=ServiceOptions.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
	addMvcPath=""
	updateMvcPath=""
	hidddenColumnsIndex="0,1"
	addVisible="false" >
	<actionHTML>
		<input id="assosiateServiceOption-button" class="add-button" type="Button" value="<liferay-ui:message key='ASSOSIATE_WITH_SERVICEOPTION'/>" 
		onClick="associateServiceOption();" style='display:none';/>
	</actionHTML>
	
	<searchColumnCriterias columnName="table.services.serviceIndex">
		eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>
	
	<searchColumnCriterias columnName="table.serviceOptions.serviceOptionIndex">
		eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>
	
	<searchColumnValues columnName="table.serviceOptions.providesTokens">
	[multiselect]=All,
	<% 	int count=0;
		for (Object obj : serviceOptionsList) 
		{
			ServiceOptions serviceOptionsObj = (ServiceOptions) obj;
			String key=serviceOptionsObj.getServiceOptionIndex().toString();
			String value=serviceOptionsObj.getProvidesTokens();
	 		count++;
	%>
			<%=value%>=<%=value%>
			<% if(count!=serviceOptionsList.size()) { %>
				,
			<% } %>
	<% 	} %> 
	</searchColumnValues>
	
	<fnrender columnIndex="1">
		return row[1];
	</fnrender>
	
	<fnrender columnIndex="2">
		return '<a href="javascript:;;" onclick=getEditUrl("'+row[0]+'") >'+row[2]+'</a>';
	</fnrender>	
	
	<fnrender columnIndex="3">
		return '<a href="javascript:;;" onclick=getEditUrl1("'+row[1]+'","'+row[0]+'")>'+(row[3])+'</a>';
	</fnrender>	
	

	
	<fnrender columnIndex="6"> 
	
		return "<input type='checkbox' name='soIndex'" +  " value='"+ row[1] + "'" + " 
		onClick=\"checkAllRev('soIndex','check' ,'assosiateServiceOption-button');\" />";
	</fnrender>	
</alepo-datatable:datatable>
<br/><br/>