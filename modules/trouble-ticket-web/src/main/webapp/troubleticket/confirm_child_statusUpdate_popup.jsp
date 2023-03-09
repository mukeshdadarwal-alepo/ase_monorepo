<%@page import="org.apache.commons.lang.StringUtils"%>
<%@ include file="../init.jsp" %>
<%@ include file="../js/portlet_js.jsp" %>
<%@page import="com.liferay.portal.service.UserLocalServiceUtil"%>
<%@page import="com.liferay.portal.model.User"%>
<%@page import="com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@page import="com.alepo.product.ase.model.impl.TroubleTicketsImpl"%>
<%@page import="java.util.Date"%>
<%@page import="com.alepo.utils.AjaxHelper"%>
<%@page import="com.liferay.portlet.PortletURLImpl"%>
<%@page import="com.liferay.portal.service.LayoutLocalServiceUtil"%>
<%@page import="com.liferay.portal.service.persistence.RoleUtil"%>
<%@page import="com.alepo.product.ase.common.utils.ConfUtil"%>
<%@page import="com.alepo.product.ase.model.TTStandardReply"%>
<%@page import="com.alepo.product.ase.model.TroubleTicketSubcategory"%>
<%@page import="com.alepo.product.ase.model.TroubleTicketCategory"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.liferay.portal.service.UserGroupLocalServiceUtil"%>
<%@page import="com.liferay.portal.model.UserGroup"%>
<%@page import="org.hibernate.criterion.Order"%>
<%@page import="javax.portlet.PortletURL"%>
<%@page import="com.alepo.product.ase.service.CustomQueryLocalServiceUtil"%>
<%@page import="com.alepo.utils.SqlQueriesUtil"%>
<%@page import="java.util.StringJoiner"%>
<%@page import="org.apache.commons.lang.StringUtils"%>
<%@page import="com.liferay.portal.kernel.util.StringPool"%>

<%
	actionURL.setParameter("CMD", "bulkModifyTickets");
	actionURL.setParameter("struts_action", "/ase/troubleticket_action");
    actionURL.setParameter("ENTITY", TroubleTickets.class.getName());
	
	String mbrTickets = ParamUtil.getString(request, "mbrTickets", StringPool.BLANK);
	String updateChild = ParamUtil.getString(request, "updateChild", StringPool.BLANK);
%>

<script type="text/javascript">
	jQuery(document).ready(function() {
		makeAjaxSubmit('confirm-fm', false, true);
	});
	
	function callUpdate() {
		var check = $("#updatechilds").is(":checked");
		$('<%=updateChild%>').val(check);
	}
	
	function callCancel() {
		$('<%=updateChild%>').val("0");
	}
</script>
<b>Master Ticket <%=mbrTickets%> has child tickets under it. Do you want to change the status of child tickets as well?</b>
<br/><br/>
<form id="confirm-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
	<div class="actions">
		<table>
		<tr>
		<td width="5%"><input id="updatechilds" name="updatechilds" type="checkbox"></td>
		<td width="37%">Change child ticket status</td>
		</tr>
		</table>
		<br/><hr/><br/>
		<input type="submit" class="save-button" value="<liferay-ui:message key='UPDATE' />" onclick="callUpdate();Liferay.Popup.close(this);" />
		<input class="cancel-button" type="button" value="<liferay-ui:message key='CANCEL' />" onclick="callCancel();Liferay.Popup.close(this);">
	</div>
</form>