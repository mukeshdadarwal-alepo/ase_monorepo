<%@ include file="../init.jsp" %>
<%@page import="com.alepo.util.tools.ajax.SQLTableAjaxProcessor"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="javax.portlet.PortletRequest"%>
<%@page import="com.liferay.portlet.PortletURLImpl"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="com.liferay.portal.kernel.json.JSONObject"%>
<%@page import="com.liferay.portal.kernel.json.JSONFactoryUtil"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="org.apache.commons.lang.StringUtils"%>
<%@page import="com.alepo.product.ase.model.Affiliates" %>

<script type="text/javascript">

<%
	String pushVariables="";
	boolean enableParentQuery = GetterUtil.getBoolean(request.getParameter("ENABLE_MBQ_QUERY"), true);
	String affiliateName = "";
	Long affiliateIndex = 0L;
	int partnerType =1; // by deafult partnerType is
	String queryId="customerTroubleTicket.query";
	if(session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) != null)
	{
		affiliateIndex = (Long)session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX);
		Affiliates affiliate = AffiliatesLocalServiceUtil.getAffiliates(affiliateIndex);
		affiliateName = affiliate.getAffiliateName();
		partnerType = affiliate.getPartnerType();
	}
	if (enableParentQuery){
		queryId="customerMbr.query";					
	}							
	if(partnerType==3){
		pushVariables="appFilter=table.userDetails.affiliateindex:"+affiliateIndex;
	}
%>
	function returnJavascript( userIndex, userName)
	{
		jQuery("#index").val(userIndex);
		jQuery("#name").val(userName);
		setUser(userIndex , userName );
		$('.ui-dialog-titlebar-close').click();
	}

</script>

<alepo-datatable:datatable tableIdentifier="oTableCustomerDetails"
	datatableColumns="
	   table.users.userIndex,
	   table.users.userId,
	   table.userDetails.firstName,
	   table.userDetails.lastName,
	   table.userDetails.email,
	   completeName"
	searchColumns="
		table.users.userId,table.userDetails.firstName"
	queryId="<%=queryId%>"
	pushVariables="<%=pushVariables%>"
	languageKeyPrefix="USERS"
	entityClass="<%=Affiliates.class.getName()%>" 
	hidddenColumnsIndex="0,2,3,4" addVisible="false" >
	<fnrender columnIndex="1"> 
		return "<a href=\"javascript:;;\" onclick=\"returnJavascript(\'"+ oObj.aData[0] + "\',\'" + oObj.aData[1] +"\');\">" + oObj.aData[1] + "</a>";
	</fnrender>
	<fnrender columnIndex="5">
	  return  oObj.aData[2] + " " + oObj.aData[3];
	</fnrender>
</alepo-datatable:datatable>