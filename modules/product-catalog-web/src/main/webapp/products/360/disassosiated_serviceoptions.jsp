<%@page import="com.alepo.product.ase.model.Services"%>
<%@page import="com.alepo.product.ase.service.ServiceOptionsLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.ServiceOptions"%>
<%@page import="com.alepo.product.ase.service.TagsAndTokensLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.TagsAndTokens"%>
<%@page import="com.liferay.portal.tools.sql.DBUtil"%>
<%@ page import="com.alepo.product.ase.model.Plan" %>
<%@page import="com.liferay.portal.kernel.util.HttpUtil"%>
<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>
<%@page import="com.alepo.product.ase.service.BillingPolicyLocalServiceUtil"%>
<%@page import="com.alepo.product.ase.model.BillingPolicy"%>
<%@page import="java.util.List"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="javax.portlet.PortletURL"%>
<%@ include file="../../init.jsp"%>

<%
	String strutsPath = "/ase/products_action";
	String checkbox = "<input type='checkbox' name='checkServiceOptions' onClick=" + 
	"checkAll(this,'soIndex','assosiateServiceOption-button');></input>";
	
	PortletURL assosiateServiceOptionURL = renderResponse.createActionURL();
	assosiateServiceOptionURL.setParameter("struts_action", strutsPath);
	assosiateServiceOptionURL.setParameter("CMD", "associateProducts");
	assosiateServiceOptionURL.setParameter("planIndex", "PLAN_INDEX");
	assosiateServiceOptionURL.setParameter("ENTITY", PlanServiceOptions.class.getName());
	
	List<BillingPolicy> accountTypesList = BillingPolicyLocalServiceUtil.getBillingPolicies(0, BillingPolicyLocalServiceUtil.getBillingPoliciesCount());
	
	PortletURL actionURLAjax = renderResponse.createActionURL();
	actionURLAjax.setParameter("struts_action", "/ase/products_tag");
	actionURLAjax.setParameter("CMD", "getTokens");
	actionURLAjax.setParameter("serviceOptionIndex", "test");
	
	boolean isMysql = (DBUtil.getInstance().getType() == DBUtil.TYPE_MYSQL);	
	
	DynamicQuery query = DynamicQueryFactoryUtil.forClass(TagsAndTokens.class).add(PropertyFactoryUtil.forName("type").eq(0));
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
		urledit.setParameter("struts_action","/ase/servicescost_action");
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
		urledit.setParameter("struts_action","/ase/services_action");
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
		oTablePlanServicesCost.fnDraw(true);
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
		return oObj.aData[1];
	</fnrender>
	
	<fnrender columnIndex="2">
		return '<a href="javascript:;;" onclick=getEditUrl("'+oObj.aData[0]+'") >'+oObj.aData[2]+'</a>';
	</fnrender>	
	
	<fnrender columnIndex="3">
		return '<a href="javascript:;;" onclick=getEditUrl1("'+oObj.aData[1]+'","'+oObj.aData[0]+'")>'+(oObj.aData[3])+'</a>';
	</fnrender>	
	

	
	<fnrender columnIndex="6"> 
	
		return "<input type='checkbox' name='soIndex'" +  " value='"+ oObj.aData[1] + "'" + " 
		onClick=\"checkAllRev('soIndex','check' ,'assosiateServiceOption-button');\" />";
	</fnrender>	
</alepo-datatable:datatable>
<br/><br/>