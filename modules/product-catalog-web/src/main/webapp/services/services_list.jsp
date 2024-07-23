<%@ include file="../init.jsp"%>
<%
	session.setAttribute("selectedTab","SERVICE_PARAMETER_LIST");
	
	PortletURL editURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
			themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	editURL.setParameter("mvcPath","/services/services_update360.jsp");
	editURL.setParameter("CMD","update360");
	editURL.setParameter("recId","recId_value");
	editURL.setParameter("ENTITY",Services.class.getName());
	
	PortletURL addURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
			themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	addURL.setParameter("mvcPath", "/services/service_form360.jsp");
	addURL.setParameter("CMD", "form360");
	addURL.setParameter("ENTITY",Services.class.getName());
	
	PortletURL cloneURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), 
			themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    cloneURL.setParameter("mvcPath", "/services/services_update360.jsp");
    cloneURL.setParameter("CMD", "update360");
    cloneURL.setParameter("recId", "recId_value");
	cloneURL.setParameter("clone", "cloned");
  
    Map<String, String> subscriptionType = ConfUtil.getInstance().getKeyValues("[SubscriptionTypes]", "Message.properties");
	
%>

<script type="text/javascript">
	function getUrl(pKey,operationName)
	{
		if(operationName=="clone"){
			url="<%=cloneURL%>";
		}else{
			url="<%=editURL%>";
		}
		url=url.replace('recId_value',pKey);
		window.location=url;
		return url;
	}
	
 function onfailureExecute(data){
	 oTableServices.draw(true);
 }
 
 function openAddServicePage()
 {
	 location.href='<%=addURL.toString()%>';
 }
	
</script>
<alepo-datatable:datatable tableIdentifier="oTableServices"
	datatableColumns="
			  checkBox,
	          table.services.serviceIndex,
			  table.services.serviceName,
			  table.services.subscriptionType,
			  table.services.description,
			  Clone"
	searchColumns="
	        table.services.serviceName,
			table.services.subscriptionType"
	queryId="services.list"
    languageKeyPrefix="services"
    entityClass="<%=Services.class.getName() %>"
	processorClass="<%=DataTableAjaxProcessor.class.getName() %>"
    hiddenColumnsIndex="1,3"
	addVisible="false"
	deleteKeyColumnIndex="1"
	sortedColumnIndex="1,2"
	deleteVisible="true" deleteCMD="deleteServiceDefination">
	
	<searchColumnCriterias columnName="table.services.serviceIndex">
            eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>
	
	<searchColumnCriterias columnName="table.services.subscriptionType">
	</searchColumnCriterias>
	<searchColumnValues columnName="table.services.subscriptionType">
			  <%=SearchCriteriasHelper.getCriteriaByMap(subscriptionType,true) %>			
	</searchColumnValues>
	
	<fnrender columnIndex="2"> 
        return '<a href="javascript:;;"  onclick=getUrl("'+row['serviceIndex']+'","update") >'+row['serviceName']+'</a>';
    </fnrender>	
	
	<fnrender columnIndex="5"> 
    	return '<a href="javascript:;" onclick=\'getUrl("' + row['serviceIndex'] + '","clone")\'><i class="fa-regular fa-clone gray-icon"></i></a>';
    </fnrender>	
	
	<actionHTML>
		<alepo-core:button  id="add-button" class="float-right" languageKey="SERVICES_ADD_SERVICES" iconClass="fa-solid fa-plus btn-icon" onClick="openAddServicePage()" dependson="add"/> 
	</actionHTML>
	
</alepo-datatable:datatable>	