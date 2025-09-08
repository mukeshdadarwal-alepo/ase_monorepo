<%@ include file="../init.jsp"%>
<%@page import="java.util.*"%>
<%@page import="com.liferay.portal.kernel.model.Company"%>
<%@page import="com.liferay.portal.kernel.service.CompanyLocalServiceUtil"%>

<%
	String defaultTenantWebId=PropsUtil.get(PropsKeys.COMPANY_DEFAULT_WEB_ID);
	Map<Long, String> virtualHostMap = new HashMap<>();
	List<Company> companyItemList=CompanyLocalServiceUtil.getCompanies();
	for (Company companyItem : companyItemList) {
		virtualHostMap.put(companyItem.getCompanyId(), companyItem.getVirtualHostname());
	}
	String isTenantAdditionAllowed="true";
	if(GetterUtil.getBoolean(PropsUtil.get("legacy.application")) && companyItemList.size()>=2)
	{
		isTenantAdditionAllowed="false";
	}
%>

<script>
    var virtualHosts = {};
    <% for (Map.Entry<Long, String> entry : virtualHostMap.entrySet()) { %>
    	virtualHosts[<%= entry.getKey() %>] = "<%= entry.getValue() %>";
    <% } %>
    
    function getVirtualHostName(companyId) {
        return virtualHosts[companyId] || "";
    }
    
    function pushFunction(formId, data){
    	data['appFilter']= "table.company.webId:<%=defaultTenantWebId%>:!=";
    }
</script>

<alepo-datatable:datatable tableIdentifier="oTableTenant"
    datatableColumns="
        table.company.companyId,
        table.company.webId,
        Host,
        table.company.mx,
        table.company.homeURL,
        table.company.accountId,
        table.company.active_,
        table.company.maxUsers,
        table.company.system_"
    searchColumns="
        table.company.webId,
        table.company.active_,
        table.company.mx"
    queryId="COMPANY.LIST"
    sAjaxSource="<%=cleanResourceURL.toString()%>"
    languageKeyPrefix="TENANT"
    processorClass="<%=DataTableAjaxProcessor.class.getName()%>"
    entityClass="<%=Company.class.getName()%>" 
    hiddenColumnsIndex="0,4,5,8"
    sortedColumnIndex="1" 
    addVisible="<%=isTenantAdditionAllowed%>"
    linkColumnIndex="1"
    addMvcPath="/tenant/tenant_form.jsp?renderAjaxForm=false"
    updateMvcPath="/tenant/tenant_form.jsp?renderAjaxForm=false"
    aaSorting="[[ 1, 'asc' ]]" 
    deleteKeyColumnIndex="0"
    deleteCMD="deleteTenants" 
    deleteVisible="false" 
    showUpdateLink="true"
    beforecallbackfunction="pushFunction"
    addUpdateWithPopup="false">
    
    <searchColumnCriterias columnName="table.company.active_">           
    </searchColumnCriterias>
    
    <searchColumnValues columnName="table.company.active_">
        =All,0=No,1=Yes
    </searchColumnValues>
    
    <fnrender columnIndex="2"> 
		   return getVirtualHostName(row['companyId']);
	</fnrender>
	
    <fnrender columnIndex="6">
        return row['active_'] == '1'?'Yes':'No';
    </fnrender>
    
    <fnrender columnIndex="7"> 
		return row['maxUsers'] == '0'? 'Unlimited': row['maxUsers'];
	</fnrender>
	
</alepo-datatable:datatable>