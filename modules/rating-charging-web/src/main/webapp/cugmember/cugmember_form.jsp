<%@ include file="../init.jsp"%>

<%
	String cugId = (String) request.getParameter("cugId");
    long msisdnNumber = GetterUtil.getLong(request.getParameter("msisdnNumber"));
    actionURL.setParameter("struts_action", "/ase/cugmember_action");
    actionURL.setParameter("CMD","addCugMember");
    request.setAttribute("actionURL", actionURL);
%>
<script type="text/javascript">
	jQuery(document).ready(function()
	{
		makeAjaxSubmit("alepo-cugmember-fm", false, true);
	});
	function onSuccessExecute(data) 
	{
		oTableCugMember.fnDraw(true);
	}
</script>
<form id="alepo-cugmember-fm" name="<portlet:namespace/>fm"action="<%=actionURL%>" method="POST">
		<table class="taglib-search-iterator" width="90%">
		<input type="hidden" name="primaryCheckColumns" value="cugId,msisdnNumber">
			<alepo-core:tr valign="top">
				<alepo-core:td>
					<table class="taglib-search-iterator">
						<alepo-core:tr dependson="cugId">
							<alepo-core:td>
								<label><alepo-core:message key="cugId" dependson="cugId"/></label>
							</alepo-core:td>
							<alepo-core:td>
								<input  id="cugHiddenId" type="hidden" name="<portlet:namespace/>cugId" value="<%=cugId%>"/>
								<b id="cugId"  name="cugId"><%=cugId%></b>
							</alepo-core:td>
						</alepo-core:tr>
						<alepo-core:tr dependson="msisdnNumber">
							<alepo-core:td>
								<label><alepo-core:message key="msisdnNumber" dependson="msisdnNumber"/></label>
							</alepo-core:td>
							<alepo-core:td>
								<input type="text" id="msisdnNumberId" name="<portlet:namespace/>msisdnNumber" size="30" maxchars="16" class="digits" />
							</alepo-core:td>
						</alepo-core:tr>
					</table>
				</alepo-core:td>
			</alepo-core:tr>
		</table>
	<br />
	<hr />
	<br />
	<div class="actions">
		<alepo-core:submit id="save-button"  languageKey="SAVE" dependson="save-cugmember-button"/>
		<input id="reset-button" type="button" value="<liferay-ui:message key="RESET" />" onclick="resetForm('alepo-cugmember-fm');" />
		<input id="cancel-button" type="button" value="<liferay-ui:message key="CANCEL"/>" onclick="Liferay.Popup.close(this);">
	</div>
</form>
