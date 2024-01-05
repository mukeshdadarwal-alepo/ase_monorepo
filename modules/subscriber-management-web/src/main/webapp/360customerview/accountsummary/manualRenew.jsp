<%@ include file="../../init.jsp"%>

<%
	String mode = (String) request.getParameter("CMD");
	String userId = (String) request.getParameter("userId");
	String renewMessage = "";

	if (session.getAttribute("renewMessage") != null) 
	{
		renewMessage = (String) session.getAttribute("renewMessage");
		session.setAttribute("renewMessage", null);
	}
	renderURL.setParameter("struts_action","/ase/customerdetails_action");
	
	actionURL.setParameter("struts_action", "/ase/customerview_action");
	actionURL.setParameter("CMD", "manualRenew");
	
	if (userId != null) 
	{
		actionURL.setParameter("subscriberId", userId);
	}
%>
<script type="text/javascript">
	jQuery(document).ready(function() 
	{
		 makeAjaxSubmit('alepo-manualrenew-fm', true, true);
	});

	function onSuccessExecute(data)
	{
		$('#reload-account-summary').click();
		$('#update-button').css('display','none');
		$('#comment').hide();
	}	
</script>
<fieldset>
	<form id="alepo-manualrenew-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
		<input type="hidden" id="loggedInUserId" name="loggedInUserId" value="<%=session.getAttribute("loggedInUser")%>"/>
	<%	if(session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) != null) { %>
	    	<input type="hidden" id="affiliateIndex" name="affiliateIndex" value="<%=session.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX)%>"/>
	<%	} %>
		<table class="taglib-search-iterator" width="90%">
			<tr valign="top">
				<td>
					<table class="taglib-search-iterator">
						<tr id="comment">
						<%	if (mode.equals("manualrenew") || mode.equals("warn")) { %>
								<td colspan="4"><%=renewMessage%></td>
						<%	} %>
						</tr>
						<tr>
							<td>
								<label><liferay-ui:message key="Comments" /><font color="red">*</font></label>
							</td>
							<td>
								<textarea name="<portlet:namespace/>operationComment" class="required" maxchars="750"></textarea>
							</td>
						</tr>
					</table>
				</td>
			</tr>
		</table>
		<br>
		<hr>
		<br>
		<div class="actions"> 
		<%	if (mode.equals("manualrenew")) { %>
				<input id="update-button" type="submit" value="<liferay-ui:message key="RENEW" />">
		<%	} else if (mode.equals("warn")) { %>
				<input id="update-button" type="submit" value="Renew Anyway">
		<%	} %>
			<input type="button" class="cancel-button" onclick="Liferay.Popup.close(this);" value="<liferay-ui:message key="CANCEL"/>" />
		</div>
	</form>
</fieldset>