<jsp:directive.page isELIgnored="false"/>
<jsp:directive.include file="../../init.jsp"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.LogFactoryUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.portlet.LiferayWindowState"/>
<jsp:directive.page import="com.liferay.portal.service.LayoutLocalServiceUtil"/>
<jsp:directive.page import="com.liferay.portal.kernel.log.Log"/>
<jsp:directive.page import="com.alepo.product.ase.service.SubscriberLocalServiceUtil"/>
<jsp:directive.page import="com.alepo.product.ase.model.Subscriber"/>
<%
	final Log logger = LogFactoryUtil.getLog("changepassword.jsp");
	String recId = (String) request.getParameter("recId");
		if(recId==null){
			recId = (String) request.getAttribute("recId");
		}
		
	Subscriber users  = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recId));		
	
	boolean forceChangePassword=SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recId)).getForceChangePassword();	
	logger.info("force change password :"+forceChangePassword);
			
	actionURL.setParameter("struts_action", "/ase/customerview_action");
	actionURL.setParameter("CMD", "changePassword");
	actionURL.setParameter("ENTITY", Subscriber.class.getName());
%>
<script type="text/javascript">
	 jQuery(document).ready(function() {
		 makeAjaxSubmit('alepo-changePassword-fm', true, false);
	 });
	
	function chkPWD()
	{
		var el, msg = '';
		/*if ($("#passwordId").val()=='' || $("#confirmPasswordId").val()=='') {
			$('#passwordAlert').html('<div class="response portlet-msg-error">Password or Confirm Password cannot be empty.</div>');
			return false;
		}*/
		var pass=$("#passwordId").val();
		var conpass=$("#confirmPasswordId").val();
		if(pass.indexOf(' ') >= 0){
		$('#passwordAlert').html('<div class="response portlet-msg-error">Password should not contain white space.</div>');
		 return false;
		 }

		if ($("#passwordId").val() != $("#confirmPasswordId").val()) {
			$('#passwordAlert').html('<div class="response portlet-msg-error"><liferay-ui:message key="MATCH_PASSWORD"/></div>');
			return false;
		}
		$('.response').remove();
		return true;
	}
	</script>
	
<fieldset>	
	<form id="alepo-changePassword-fm" name="fm" action="<%= actionURL %>" method="POST">
		<DIV id="passwordAlert"></div>
		<input type="hidden" name="subscriberIndex" value="<%=recId%>" />
		<table class="taglib-search-iterator" width="100%" >
			<alepo-core:tr dependson="password">
				<alepo-core:td><label><alepo-core:message key="NEW_PASSWORD" /><font color="red">*</font></label></alepo-core:td>
				<alepo-core:td>
				<input type="hidden" name="oldPassword" value="<%=users.getPassword() %>" />
				<input class="alepo-customtag-element required" type="password" name="password" autocomplete="off" 
					id="passwordId" onmouseover="Liferay.Portal.ToolTip.show(event,this,'<font size=1><alepo-core:message key="TT_PASSWORD"/></font>')" value=""/></alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr dependson="password">
				<alepo-core:td><label><alepo-core:message key="CONFIRM_PASSWORD" /><font color="red">*</font></label></alepo-core:td>
				<alepo-core:td><input class="alepo-customtag-element required" type="password"	name="confirmPassword" autocomplete="off"   id="confirmPasswordId" onblur="chkPWD();"  			
					onmouseover="Liferay.Portal.ToolTip.show(event,this,'<font size=1><alepo-core:message key="TT_CONFIRM_PASSWORD"/></font>')" /></alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr dependson="forcePassword">
				<alepo-core:td><label><alepo-core:message key="BYPASS_PASSWORD_POLICY" /></label></alepo-core:td>
				<alepo-core:td>
					<select class="alepo-customtag-element"   name="forcePassword" id="forcePassword" >
						<option value="1" selected="selected">Yes</option>
						<option value="0">No</option>
					</select>
				</alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr dependson="forceChangePassword">
				<alepo-core:td><label> <alepo-core:message key="FORCE_PASSWORD_CHANGE" /></label></alepo-core:td>
				<alepo-core:td>
					<select  class="alepo-customtag-element"  name="forceChangePassword" >
						<option value="true" <%=users.isForceChangePassword() ? "selected" : "" %>>Enable</option>
						<option value="false" <%=!users.isForceChangePassword() ? "selected" : "" %>>Disable</option>
					</select>
				</alepo-core:td>
			</alepo-core:tr>
			<alepo-core:tr dependson="operationcomment">
				<alepo-core:td><label><alepo-core:message key="Comments"/><font color="red">*</font></label>
				</alepo-core:td>
				<alepo-core:td>
				<textarea name="operationcomment" class="required"  maxchars="750"></textarea>
				</alepo-core:td>
			</alepo-core:tr>
		</table>
		<br/>
		<hr/>
		<br/>
		<div class="actions"> 
			<alepo-core:submit id="update-button" onclick="return chkPWD()" class="submitbutton" languageKey='UPDATE'/>
			<alepo-core:button class="cancel-button"  languageKey="CANCEL" onClick="Liferay.Popup.close(this);"/> 
		</div>
	</form>
</fieldset>
