<jsp:directive.page import="org.apache.commons.lang.StringUtils"/>
<jsp:directive.page import="com.alepo.product.ase.service.ServiceOptionsLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.service.TagsAndTokensLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.TagsAndTokens"/>
<jsp:directive.page import="com.alepo.product.ase.model.Plan"/>
<jsp:directive.page import="com.alepo.product.ase.service.PlanLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.BillingPolicy"/>
<jsp:directive.page import="com.alepo.product.ase.service.BillingPolicyLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.service.ServicesLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.ServiceOptions"/>
<jsp:directive.page import="com.liferay.portal.tools.sql.DBUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.util.HttpUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<jsp:directive.page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.Log"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.LogFactoryUtil"/>
<jsp:directive.page import="com.alepo.product.ase.common.utils.ConfUtil"/>
<%@ include file="../init.jsp"%>

<%
	session.setAttribute("selectedTab","SERVICE_OPTION");
	Log logger=LogFactoryUtil.getLog(ServiceOptions.class);
	String serviceIndex="-1",serviceName="";
	serviceIndex=(String)request.getParameter("recId");
	
	
	logger.debug("serviceIndex:::: "+serviceIndex);
	
	if(serviceIndex!=null && !serviceIndex.equals("-1"))
	{
		serviceName=ServicesLocalServiceUtil.getServices(new Long(serviceIndex)).getServiceName();
	}
	logger.info("serviceIndex --- " + serviceIndex);
	
	String mode = request.getParameter("CMD");
	logger.info("mode --- " +mode);
		
	String strutsPath = "/ase/servicescost_action";
	actionURL.setParameter("struts_action", strutsPath);
	actionURL.setParameter("CMD", "deleteServiceOption");
	actionURL.setParameter("ENTITY",ServiceOptions.class.getName());
	
	String checkBox1 = "<input type='checkbox' name='check' onClick='checkAll(this);'/>";
	
	PortletURL editURL = renderResponse.createRenderURL();
	editURL.setParameter("struts_action",strutsPath);
	editURL.setParameter("CMD","update");
	editURL.setParameter("recId","recId_value");
	editURL.setParameter("ENTITY",ServiceOptions.class.getName());
	editURL.setParameter("isOptionAddEvent","1");
	
	PortletURL addURL = renderResponse.createRenderURL();
	addURL.setParameter("struts_action",strutsPath);
	addURL.setWindowState(LiferayWindowState.NORMAL);
	addURL.setParameter("CMD","form360");
	addURL.setParameter("ENTITY",ServiceOptions.class.getName());
	
	PortletURL cloneURL = renderResponse.createRenderURL();
	cloneURL.setParameter("struts_action",strutsPath);
	cloneURL.setParameter("CMD","clone");
	cloneURL.setParameter("recId","recId_value");
	
	if(mode!=null && mode.equals("update360"))
	{
		editURL.setParameter("serviceIndex",serviceIndex);
		cloneURL.setParameter("serviceIndex",serviceIndex);
	}
	addURL.setParameter("serviceName","serviceNameValue");
	addURL.setParameter("serviceIndex",request.getParameter("recId"));
	addURL.setParameter("isOptionAddEvent","1");

	Map<String, String> constantsMap = ConfUtil.getInstance().getKeyValues("[Constants]", "rbs.conf");
    String currencySymbol = constantsMap.get("CurrencySymbol");
    
    List<BillingPolicy> accountTypesList=BillingPolicyLocalServiceUtil.getBillingPolicies(0,BillingPolicyLocalServiceUtil.getBillingPoliciesCount());
    
    List<Plan> autoRegAccountsList=PlanLocalServiceUtil.getPlans(0,PlanLocalServiceUtil.getPlansCount());
    
     int countColumn=0;
     int countColumns=1;    
    	 PortletURL actionURLAjax = renderResponse.createActionURL();
 		actionURLAjax.setParameter("struts_action","/ase/products_tag");
 		actionURLAjax.setParameter("CMD","getTokens");
 		actionURLAjax.setParameter("serviceOptionIndex","test");
    
 		 boolean isMysql = (DBUtil.getInstance().getType() == DBUtil.TYPE_MYSQL);
		 
	ResourceURL resourceURL = renderResponse.createResourceURL();
	resourceURL.setParameter("BLOCK_MODE", "true");
	resourceURL.setParameter("appFilter", "table.serviceOptions.serviceIndex:"+request.getParameter("recId"));
	
	DynamicQuery query = DynamicQueryFactoryUtil.forClass(TagsAndTokens.class).add(PropertyFactoryUtil.forName("type").eq(0));
    List<TagsAndTokens> tagsandtokensList = (List) TagsAndTokensLocalServiceUtil.dynamicQuery(query); 
	
	List<ServiceOptions> serviceOptionsList=ServiceOptionsLocalServiceUtil.getServiceOptionses(0,ServiceOptionsLocalServiceUtil.getServiceOptionsesCount());

	int count=0;
	String provideTokens="=ALL,";
	for (Object obj : serviceOptionsList) 
	{
		ServiceOptions serviceOptionsObj = (ServiceOptions) obj;
		String value=serviceOptionsObj.getProvidesTokens();
		String values[]=value.split(",");
		for(String newvalue :values){
		    if(StringUtils.isNotEmpty(newvalue)){
		    provideTokens=provideTokens+newvalue+ "="+ newvalue ;
	    if(count!=serviceOptionsList.size()) { 
	        provideTokens = provideTokens + ",";
	       }
	    } count++;
		}
	   } 
	
%>
<script type="text/javascript">
	function getEditUrl(pKey)
	{
		var url="<%= editURL %>";
		url=url.replace('recId_value',pKey);
		window.location=url;
		return url;
	}
	function returnCloneURL(pKey)
	{
		var url="<%= cloneURL %>";
		url=url.replace('recId_value',pKey);
		window.location=url;
		return url;
	}
	function getIndex(columns,column,index){
	var returnindex = index - (parseInt(columns) - parseInt(column));
	return returnindex;
	}
	
	
	


	
</script>
<script type="text/javascript">

function addNameToUrl()
{
	var url="<%= addURL%>";
	url=url.replace("serviceNameValue",$('#serviceName').html());
	location.href=url;
	
}
</script>
<alepo-datatable:datatable tableIdentifier="oTableServicesCost"
	datatableColumns="
	          table.serviceOptions.serviceOptionIndex,
			  table.serviceOptions.serviceIndex,
			  table.serviceOptions.serviceOptionName,
			  table.serviceOptions.description,
			  Validity,
			  table.serviceOptions.purchaseOption,
			  table.serviceOptions.purchaseCount,
			  table.serviceOptions.providesTokens,
			  table.serviceOptions.requiredTokens,
			  table.serviceOptions.disallowedTokens,			 
			  table.serviceOptions.ratingTokens,
			  table.serviceOptions.validityDays,
			  table.serviceOptions.validityHours,
			  table.serviceOptions.recurringFeeCycle,
			  table.serviceOptions.expiresaftercycles,
			  table.serviceOptions.perpetual,
			  [d]table.serviceOptions.startDate,
			  [d]table.serviceOptions.enddate,
			  clone,
			  checkBox,
			  table.systemconfigurations.configvalue "
	
	searchColumns="
	        table.serviceOptions.serviceOptionName,
			table.serviceOptions.providesTokens,
			table.plans.planName"

	queryId="servicescost.list"
	deleteVisible="false"
    languageKeyPrefix="serviceOptions"
    entityClass="<%=ServiceOptions.class.getName() %>"
    hidddenColumnsIndex="0,1,5,5,9,10,11,12,13,14,15,16,17"
	sAjaxSource="<%=resourceURL.toString()%>"
	addVisible="false">
	<actionHTML>
		
		<alepo-core:button id="add-button" languageKey="SERVICECOST_ADD_SERVICESCOST" onClick="javascript:addNameToUrl();" dependson="addServiceOptions"/>
		
		
		<input id="delete-button2" type="Button" class="delete-button"
			value="<liferay-ui:message key="SERVICECOST_DELETE_SERVICESCOST"/>"
			onClick="javascript:confirmDelRecords('delmultiple', '<%=actionURL.toString()%>',oTableServicesCost,'oTableServicesCost-list','','json');"  style="display: none;"/>
		
	</actionHTML>
	
	<searchColumnCriterias columnName="table.serviceOptions.serviceOptionIndex">
				eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>
	<searchColumnCriterias columnName="table.serviceOptions.serviceIndex">
				eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>


	
	<searchColumnCriterias columnName="table.serviceOptions.autoRenew">
				eq=Is
	</searchColumnCriterias>
	
	<searchColumnValues columnName="table.serviceOptions.autoRenew">
          =All,0=False,1=True
	</searchColumnValues>
	
	<searchColumnCriterias columnName="table.serviceOptions.validityDays">
				eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>
	
	<searchColumnCriterias columnName="table.serviceOptions.validityHours">
				eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>
	
	<searchColumnCriterias columnName="table.serviceOptions.purchaseOption">
				eq=Is
	</searchColumnCriterias>
	
	<searchColumnValues columnName="table.serviceOptions.purchaseOption">
          =All,
		<%
		   Map<String,String> purchaseOptionValues=ConfUtil.getInstance().getKeyValues("[PurchaseOption]","admin.conf");
		   Set<String> keySet=purchaseOptionValues.keySet();
		   int count1=0;
		   for(Iterator<String> iterator=keySet.iterator();iterator.hasNext();)
		   {
			String key=iterator.next();
			String value=purchaseOptionValues.get(key);
		 count1++;
		%>
		<%=value%>=<%=value%>
		<%if(count1!=keySet.size()) {%>,<%}%>
		<%          
		 }
		%> 
	</searchColumnValues>
	
	<searchColumnCriterias columnName="table.serviceOptions.purchaseCount">
				eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>

	
	<searchColumnCriterias columnName="table.serviceOptions.recurringFeeCycle">
				eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>
	
    <searchColumnCriterias columnName="table.serviceOptions.providesTokens">
	</searchColumnCriterias>
	
	<searchColumnValues columnName="table.serviceOptions.providesTokens">
		  <%=provideTokens%>
	 </searchColumnValues>
	  <searchColumnCriterias columnName="table.serviceOptions.requiredTokens">
					like=Contains
	</searchColumnCriterias>
	
	<searchColumnValues columnName="table.serviceOptions.requiredTokens">
			=All,<% 
			int count2=0;
			for (Object obj : serviceOptionsList) 
			{
				ServiceOptions serviceOptionsObj = (ServiceOptions) obj;
				String key=serviceOptionsObj.getServiceOptionIndex().toString();
				String value=serviceOptionsObj.getRequiredTokens();
				String values[]=value.split(",");
				for(String newvalue :values){
				    if(StringUtils.isNotEmpty(newvalue)){
			 %> 
			  <%=newvalue.replaceAll("\\s","")%>=<%=newvalue.replaceAll("\\s","")%>	 
			<% 
			if(count!=serviceOptionsList.size()) {%>,
			
			<%}}
			  count2++;
			%>
			<%          
			 }
			}
			%> 
	 </searchColumnValues>
	   	  <searchColumnCriterias columnName="table.serviceOptions.disallowedTokens">
					like=Contains
	</searchColumnCriterias>
	
		<searchColumnValues columnName="table.serviceOptions.disallowedTokens">
			=All,<% 
			int count3=0;
			for (Object obj : serviceOptionsList) 
			{
				ServiceOptions serviceOptionsObj = (ServiceOptions) obj;
				String key=serviceOptionsObj.getServiceOptionIndex().toString();
				String value=serviceOptionsObj.getDisallowedTokens();
				String values[]=value.split(",");
				for(String newvalue :values){
				    if(StringUtils.isNotEmpty(newvalue)){
			 %> 
			  <%=newvalue.replaceAll("\\s","")%>=<%=newvalue.replaceAll("\\s","")%>	 
			<% 
			if(count!=serviceOptionsList.size()) {%>,<%}}count3++; }}%>
			 
		</searchColumnValues>
	   
	  <searchColumnCriterias columnName="table.serviceOptions.ratingTokens">
				like=Contains
	</searchColumnCriterias>
		<searchColumnValues columnName="table.serviceOptions.ratingTokens">
			=All,<% 
			int count4=0;
			for (Object obj : serviceOptionsList) 
			{
				ServiceOptions serviceOptionsObj = (ServiceOptions) obj;
				String key=serviceOptionsObj.getServiceOptionIndex().toString();
				String value=serviceOptionsObj.getRatingTokens();
				String values[]=value.split(",");
				for(String newvalue :values){
				    if(StringUtils.isNotEmpty(newvalue)){
			 %> 
			  <%=newvalue.replaceAll("\\s","")%>=<%=newvalue.replaceAll("\\s","")%>	 
			<% 
			if(count!=serviceOptionsList.size()) {%>,
			
			<%}}
			  count4++;
			%>
			<%          
			 }
			}
			%> 
		</searchColumnValues>
	 
	<fnrender columnIndex="2"> 
		return '<a id="'+oObj.aData[0]+'" href="javascript: ;;" class="idHolder" onclick=getEditUrl("'+oObj.aData[0]+'") >'+(oObj.aData[2])+'</a>';
	</fnrender>	
	<fnrender columnIndex="4"> 
	if(oObj.aData[14] == "0" && oObj.aData[13] == "0" && oObj.aData[12] == "0" && oObj.aData[11] == "0" && oObj.aData[15] != "0" ) 
		{
			return "Perpetual service";	
		}
        else if(oObj.aData[14] != "0" && oObj.aData[13] == "0" && oObj.aData[12] == "0" && oObj.aData[11] == "0") 
        {
		   return "Expires after "+oObj.aData[14] + " "+ "cycle(s)";
	    }
		else if(oObj.aData[11] != "" && oObj.aData[13] == "0" && oObj.aData[12] == "0" && oObj.aData[14] == "0") 
		{
			return "Expires after "+oObj.aData[11] + " "+ "days";
		}
		else if(oObj.aData[12] != "" && oObj.aData[13] == "0" && oObj.aData[11] == "0" && oObj.aData[14] == "0")
		{
			return "Expires after "+oObj.aData[12] + " "+ "hours";
		}
		else if(oObj.aData[13] != "")
		{
			return "Renew after "+oObj.aData[13]+" cycle(s)";
		}
	</fnrender>	
	
	<fnrender columnIndex="18"> 
        return '<a href="javascript: ;;" onclick=returnCloneURL("'+oObj.aData[0]+'")>Clone</a>';
    </fnrender>	
	
	<fnrender columnIndex="19"> 
        var checkboxHtml ='<input type="checkbox" name="deleteItem" onclick="checkAllRev(this);" value="'+(oObj.aData[0])+'" />';
        return checkboxHtml;
    </fnrender>	
    
    <dataTableAdditionalJs>
 		"oColVis": {
			"aiExclude": [15,14,13,12,11]
      },
	</dataTableAdditionalJs>
</alepo-datatable:datatable>		
