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
	renderURL.setParameter("mvcPath", "/subscriberdetails/customerdetails_form.jsp");
	
	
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
		parent.$('#reload-account-summary').click();
		$('#update-button').css('display','none');
		$('#comment').hide();
	}	
</script>
<alepo-core:div class="container-fluid">
	<form id="alepo-manualrenew-fm" name="<portlet:namespace/>fm" action="<%=actionURL%>" method="POST">
		<input type="hidden" id="loggedInUserId" name="loggedInUserId" value="<%=sessionInstance.getAttribute(RoleBasedAccessConstants.LOGGEDINUSER)%>"/>
	<%	if(sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX) != null) { %>
	    	<input type="hidden" id="affiliateIndex" name="affiliateIndex" value="<%=sessionInstance.getAttribute(RoleBasedAccessConstants.AFFILIATEINDEX)%>"/>
	<%	} %>
		<alepo-core:div class="taglib-search-iterator">
			<alepo-core:div class="row px-4">
				<alepo-core:div class="col-md-12 pb-2">
					<alepo-core:div class="taglib-search-iterator">
						<alepo-core:div class="row" id="comment">
						<%	if (mode.equals("manualrenew") || mode.equals("warn")) { %>
								<alepo-core:div class="col-md-12 pb-2"><%=renewMessage%></alepo-core:div>
						<%	} %>
						</alepo-core:div>
						<alepo-core:div class="row">
							<alepo-core:div class="col-md-12 pb-2">
								<label><liferay-ui:message key="Comments" /><font color="red">*</font></label>
							</alepo-core:div>
							<alepo-core:div class="col-md-12 pb-2">
								<textarea name="<portlet:namespace/>operationComment" class="required" maxchars="750"></textarea>
							</alepo-core:div>
						</alepo-core:div>
					</alepo-core:div>
				</alepo-core:div>
			</alepo-core:div>
		</alepo-core:div>
		
		<alepo-core:div class="actions alepo-card-footer p-3 mx-2"> 
		<%	if (mode.equals("manualrenew")) { %>
			<button id="update-button" type="submit">
				<liferay-ui:message key="RENEW" />
			</button>
		<%	} else if (mode.equals("warn")) { %>
			<button id="update-button" type="submit" value="Renew Anyway">
			</button>
		<%	} %>
		<button type="button" class="cancel-button" onclick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL"/>
		</button>
		</alepo-core:div>
	</form>
</alepo-core:div>