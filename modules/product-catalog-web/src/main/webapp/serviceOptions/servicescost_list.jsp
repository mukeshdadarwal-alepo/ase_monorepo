
















<%@ include file="../init.jsp"%>

<%
	session.setAttribute("selectedTab","SERVICE_OPTION");
	String serviceIndex="-1",serviceName="";
	serviceIndex=(String)request.getParameter("recId");
	
	if(serviceIndex!=null && !serviceIndex.equals("-1"))
	{
		serviceName=ServicesLocalServiceUtil.getServices(new Long(serviceIndex)).getServiceName();
	}
	
	String mode = request.getParameter("CMD");
		
	PortletURL editURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	editURL.setParameter("mvcPath","/serviceOptions/servicescost_update.jsp");
	editURL.setParameter("CMD","update");
	editURL.setParameter("recId","recId_value");
	editURL.setParameter("ENTITY",ServiceOptions.class.getName());
	editURL.setParameter("isOptionAddEvent","1");
	editURL.setWindowState(LiferayWindowState.NORMAL);
	
	PortletURL addURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	addURL.setParameter("mvcPath","/serviceOptions/servicecost_form_360.jsp");
	addURL.setWindowState(LiferayWindowState.NORMAL);
	addURL.setParameter("CMD","form360");
	addURL.setParameter("ENTITY",ServiceOptions.class.getName());
	
	PortletURL cloneURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	cloneURL.setParameter("mvcPath","/serviceOptions/servicescost_update.jsp");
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
    	 PortletURL actionURLAjax = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
 		actionURLAjax.setParameter("mvcPath","/ase/products_tag");
 		actionURLAjax.setParameter("CMD","getTokens");
 		actionURLAjax.setParameter("serviceOptionIndex","test");
    
 		 boolean isMysql = (DBUtil.getInstance().getType() == DBUtil.TYPE_MYSQL);
		 
	ResourceURL resourceURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RESOURCE_PHASE);
	resourceURL.setParameter("BLOCK_MODE", "true");
	resourceURL.setParameter("appFilter", "table.serviceOptions.serviceIndex:"+request.getParameter("recId"));
    
	cleanResourceURL.setParameter("BLOCK_MODE", "true");
	cleanResourceURL.setParameter("appFilter", "table.serviceOptions.serviceIndex:"+request.getParameter("recId"));
	
	DynamicQuery query = TagsAndTokensLocalServiceUtil.dynamicQuery().add(PropertyFactoryUtil.forName("type").eq(0));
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

	function addNameToUrl()
	{
		var url="<%= addURL%>";
		url=url.replace("serviceNameValue",$('#serviceName').html());
		location.href=url;
		
	}
</script>

<alepo-datatable:datatable tableIdentifier="oTableServicesCost"
	datatableColumns="
			  checkBox,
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
			  table.systemconfigurations.configvalue,
			  clone"
	
	searchColumns="
	        table.serviceOptions.serviceOptionName,
			table.serviceOptions.providesTokens,
			table.plans.planName"

	queryId="servicescost.list"
	deleteVisible="true"
	usePostMethod="true"
	deleteCMD="deleteServiceOption"
	deleteKeyColumnIndex="1"
    languageKeyPrefix="serviceOptions"
    entityClass="<%=ServiceOptions.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
    hidddenColumnsIndex="1,6,10,11,12,13,14,15,16,17,18"
	sAjaxSource="<%=cleanResourceURL.toString()%>"
	addVisible="false">
	<actionHTML>
		
		<alepo-core:button id="add-button" class="float-right" languageKey="SERVICECOST_ADD_SERVICESCOST" onClick="javascript:addNameToUrl();" dependson="addServiceOptions"/>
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

	<searchColumnCriterias columnName="table.serviceOptions.setupFee">
				eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>	
	<searchColumnCriterias columnName="table.serviceOptions.perPeriodFee">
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
				String key=Long.toString(serviceOptionsObj.getServiceOptionIndex());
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
				String key=Long.toString(serviceOptionsObj.getServiceOptionIndex());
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
				String key=Long.toString(serviceOptionsObj.getServiceOptionIndex());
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
	 
	<fnrender columnIndex="3"> 
		return '<a id="'+row['serviceOptionIndex']+'" href="javascript: ;;" class="idHolder" onclick=getEditUrl("'+row['serviceOptionIndex']+'") >'+(row['serviceOptionName'])+'</a>';
	</fnrender>
	
	<fnrender columnIndex="5">
	   
          if(row['expiresaftercycles']=="0" && row['recurringFeeCycle']=="0" && row['validityHours']=="0" && row['validityDays']=="0" && row['perpetual']!="0" ){
	         return "Perpetual service";	
         }
         else if(row['expiresaftercycles']!="0" && row['recurringFeeCycle']=="0" && row['validityHours']=="0" && row['validityDays']=="0"){
		   return "Expires after "+row['expiresaftercycles'] + " "+ "cycle(s)";
	    }
			else if(row['validityDays']!="" && row['recurringFeeCycle']=="0" && row['validityHours']=="0" && row['expiresaftercycles']=="0"){
				return "Expires after "+row['validityDays'] + " "+ "days";
			}else if(row['validityHours']!="" && row['recurringFeeCycle']=="0" && row['validityDays']=="0" && row['expiresaftercycles']=="0"){
				return "Expires after "+row['validityHours'] + " "+ "hours";
			}else if(row['recurringFeeCycle']!=""){
				return "Renew after "+row['recurringFeeCycle']+" cycle(s)";
			}
		
    </fnrender>	
	
	<fnrender columnIndex="20"> 
        return '<a href="javascript: ;;" onclick=returnCloneURL("'+row['serviceOptionIndex']+'") >Clone</a>';
    </fnrender>	
	
</alepo-datatable:datatable>		