<%@ include file="../init.jsp" %>
<%@ include file="../js/portlet_js.jsp" %>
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