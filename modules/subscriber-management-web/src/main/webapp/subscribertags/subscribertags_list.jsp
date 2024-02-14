<jsp:directive.page import="com.alepo.ase.util.datatable.SearchCriteriasHelper"/>
<jsp:directive.page isELIgnored="false"/>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.alepo.product.ase.model.SystemConfigurations"%>
<%@page import="com.alepo.ase.utils.CommonUtils"%>
<%@page import="com.liferay.portal.kernel.language.LanguageUtil"%> 
<jsp:directive.include file="../init.jsp" />
<%
	String struts_path = "/ase/subscribertags_action";
	actionURL.setParameter("struts_action", struts_path);
	actionURL.setParameter("CMD","deleteSubscriberTags");
	actionURL.setParameter("ENTITY", SystemConfigurations.class.getName());
	
	PortletURL renderEdit = renderResponse.createRenderURL();
 	renderEdit.setParameter("struts_action", struts_path);
 	renderEdit.setParameter("CMD", "view");
 	renderEdit.setWindowState(LiferayWindowState.NORMAL);
	
	PortletURL openDeletePopup = renderResponse.createRenderURL();
	openDeletePopup.setParameter("struts_action", struts_path);
	openDeletePopup.setParameter("CMD", "delete"); 
	openDeletePopup.setWindowState(LiferayWindowState.EXCLUSIVE);
	
	PortletURL addSubscriberTagsURL = renderResponse.createRenderURL();
    addSubscriberTagsURL.setParameter("struts_action", struts_path);
    addSubscriberTagsURL.setParameter("CMD", "form");
    addSubscriberTagsURL.setParameter("ENTITY", SystemConfigurations.class.getName());
    addSubscriberTagsURL.setWindowState(LiferayWindowState.POP_UP);
%>
<script>
function deleteSubscriberTag(configKey,tagaction){
	var popupurl = '<%=openDeletePopup %>';
	popupurl = '<%= openDeletePopup %>' 
	+ '&tagaction='+ tagaction
	+ '&configKey=' + configKey;
	modalPopup('<liferay-ui:message key="DELETE_AND_DIS"/>', popupurl);	
}
function addSubscriberTags(){
	popup('<liferay-ui:message key="ADD_SUBSCRIBER_TAG"/>',"<%=addSubscriberTagsURL.toString()%>",500,550);
}
	
</script>
<alepo-datatable:datatable tableIdentifier="oTableSubscriberTags"	
	datatableColumns="
		table.subscribertags.configKey,
		table.subscribertags.configGroup,
		table.subscribertags.configValue,
		table.subscribertags.description,
		Delete,
		DELETE_AND_DIS"
	searchColumns="table.subscribertags.configKey"
	queryId="SUBSCRIBERTAGS.LIST" 	
	languageKeyPrefix="BANKTYPES"
	entityClass="<%=SystemConfigurations.class.getName()%>"
	hidddenColumnsIndex="0,1,4" 
	addVisible="true" 
	addUpdateWithPopup="true">
	
	<fnrender columnIndex="4"> 
        return '<a href="javascript:;;"  onclick=deleteSubscriberTag("'+oObj.aData[0]+'","delete") ><liferay-ui:message key="DELETE" /></a>';
    </fnrender>	
	
	<fnrender columnIndex="5"> 
	    return '<a href="javascript:;;"  onclick=deleteSubscriberTag("'+oObj.aData[0]+'","disassociate") ><liferay-ui:message key="DELETE_AND_DIS"/></a>';
    </fnrender>
</alepo-datatable:datatable>