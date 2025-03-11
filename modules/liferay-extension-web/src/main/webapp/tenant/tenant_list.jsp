<%@ include file="../init.jsp"%>
<%@page import="com.liferay.portal.kernel.model.Company"%>
<%
    PortletURL editURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(),
            themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
    editURL.setParameter("mvcPath", "/tenant/tenant_form.jsp");
    editURL.setParameter("CMD", "form");
    editURL.setParameter("recId", "recId_value");
    cleanResourceURL.setParameter("BLOCK_MODE", "true");
%>

<alepo-datatable:datatable tableIdentifier="oTableTenant"
    datatableColumns="
        table.company.companyId,
        table.company.webId,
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
    hiddenColumnsIndex="0,3,4,7"
    sortedColumnIndex="1" 
    addVisible="true"
    linkColumnIndex="1"
    addMvcPath="/tenant/tenant_form.jsp?renderAjaxForm=false"
    updateMvcPath="/tenant/tenant_form.jsp?renderAjaxForm=false"
    aaSorting="[[ 1, 'asc' ]]" 
    deleteKeyColumnIndex="0"
    deleteCMD="deleteTenants" 
    deleteVisible="false" 
    showUpdateLink="true"
    addUpdateWithPopup="false">
    
    <searchColumnCriterias columnName="table.company.active_">           
    </searchColumnCriterias>
    
    <searchColumnValues columnName="table.company.active_">
        =All,0=No,1=Yes
    </searchColumnValues>
    
    <fnrender columnIndex="5">
        return row['active_'] == '1'?'Yes':'No';
    </fnrender>
    
</alepo-datatable:datatable>