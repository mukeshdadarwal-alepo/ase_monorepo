<%@ include file="../init.jsp" %>
<%@ include file="../js/portlet_js.jsp" %>
<%
	actionURL.setParameter("CMD", "bulkModifyTickets");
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
<div class="card">
	<form id="confirm-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
		<div class="alepo-card-body">
			<div class="actions alepo-card-footer p-3 mx-2">
				<div class="row px-4">
					<div class="col-md-6 pb-2">
						<div class="row"><input id="updatechilds" name="updatechilds" type="checkbox"></div>
						<div class="row">Change child ticket status</div>
					</div>
				</div>
				<br/><hr/><br/>
				<input type="submit" class="save-button" value="<liferay-ui:message key='UPDATE' />" onclick="callUpdate();Liferay.Popup.close(this);" />
				<input class="cancel-button" type="button" value="<liferay-ui:message key='CANCEL' />" onclick="callCancel();Liferay.Popup.close(this);">
			</div>
		</div>
	</form>
</div>