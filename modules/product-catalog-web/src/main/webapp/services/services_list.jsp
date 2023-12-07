<jsp:directive.page  import="com.alepo.ase.util.datatable.SearchCriteriasHelper"/>
<jsp:directive.page import="com.alepo.product.ase.model.Services"/>
<jsp:directive.page import="com.alepo.product.ase.service.ServicesLocalServiceUtil"/>
<%@ include file="../init.jsp"%>
<%
	session.setAttribute("selectedTab","SERVICE_PARAMETER_LIST");
	
	String mode=request.getParameter("CMD");
	
    String strutsPath = "/ase/services_action";
	actionURL.setParameter("struts_action", strutsPath);
	actionURL.setParameter("CMD","deleteServiceDefination");
	actionURL.setParameter("ENTITY",Services.class.getName());
	
	PortletURL editURL = renderResponse.createRenderURL();
	editURL.setParameter("struts_action",strutsPath);
	editURL.setParameter("CMD","update360");
	editURL.setParameter("recId","recId_value");
	editURL.setParameter("ENTITY",Services.class.getName());
	
	PortletURL addURL = renderResponse.createRenderURL();
	addURL.setParameter("struts_action", strutsPath);
	addURL.setParameter("CMD", "form360");
	addURL.setParameter("ENTITY",Services.class.getName());
	
	PortletURL cloneURL = renderResponse.createRenderURL();
    cloneURL.setParameter("struts_action", strutsPath);
    cloneURL.setParameter("CMD", "update360");
    cloneURL.setParameter("recId", "recId_value");
	cloneURL.setParameter("clone", "cloned");
  
    Map<String, String> subscriptionType = ConfUtil.getInstance().getKeyValues("[SubscriptionTypes]", "Message.properties");
	
%>
<alepo-core:help name="service-guide"/>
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
	 oTableServices.fnDraw(true);
 }
 
 function openAddServicePage()
 {
	 location.href='<%=addURL.toString()%>';
 }
	

</script>
<alepo-datatable:datatable tableIdentifier="oTableServices"
	datatableColumns="
	          table.services.serviceIndex,
			  table.services.serviceName,
			  table.services.subscriptionType,
			  table.services.description,
			  Clone,
			  checkBox"
	
	searchColumns="
	        table.services.serviceName,
			table.services.subscriptionType"

	queryId="services.list"
    languageKeyPrefix="services"
    entityClass="<%=Services.class.getName() %>"
    hidddenColumnsIndex="0,2"
	addVisible="false"
	sortedColumnIndex="0,1"
	deleteVisible="true" deleteCMD="deleteServiceDefination">
	
	<searchColumnCriterias columnName="table.services.serviceIndex">
            eq=Is,ge=Greater Than Equals,le=Less Than Equals
	</searchColumnCriterias>
	
	<searchColumnCriterias columnName="table.services.subscriptionType">
	</searchColumnCriterias>
	<searchColumnValues columnName="table.services.subscriptionType">
			  <%=SearchCriteriasHelper.getCriteriaByMap(subscriptionType,true) %>			
	</searchColumnValues>
	
	<fnrender columnIndex="1"> 
        return '<a href="javascript:;;"  onclick=getUrl("'+oObj.aData[0]+'","update") >'+oObj.aData[1]+'</a>';
    </fnrender>	
	
	<fnrender columnIndex="4"> 
	    return '<a href="javascript:;;"  onclick=getUrl("'+oObj.aData[0]+'","clone") >Clone</a>';
    </fnrender>	
	
	<actionHTML>
		<alepo-core:button  id="add-button" languageKey="SERVICES_ADD_SERVICES" onClick="openAddServicePage()" dependson="add"/> 
	</actionHTML>
	
</alepo-datatable:datatable>	
