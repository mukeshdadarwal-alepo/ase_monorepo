
<jsp:directive.include file="../../init.jsp"/>






<%
	final Log logger = LogFactoryUtil.getLog("changepassword.jsp");
	String recId = (String) request.getParameter("recId");
		if(recId==null){
			recId = (String) request.getAttribute("recId");
		}
		
	Subscriber users  = SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recId));		
	
	boolean forceChangePassword=SubscriberLocalServiceUtil.getSubscriber(Long.parseLong(recId)).getForceChangePassword();	
	logger.info("force change password :"+forceChangePassword);
			
	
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
	

<div class="container-fluid">
  <form id="alepo-changePassword-fm" name="fm" action="<%= actionURL %>" method="POST">
    <DIV id="passwordAlert"></div>
    <input type="hidden" name="subscriberIndex" value="<%=recId%>" />
      <alepo-core:div class="taglib-search-iterator row px-4">
        <alepo-core:div class="col-md-12 pb-2" dependson="password">
          <alepo-core:div class="row"><label><alepo-core:message key="NEW_PASSWORD" /><font color="red">*</font></label></alepo-core:div>
          <alepo-core:div class="row">
          <input type="hidden" name="oldPassword" value="<%=users.getPassword() %>" />
          <input class="alepo-customtag-element  w-100 required" type="password" name="password" autocomplete="off"
            id="passwordId" onmouseover="Liferay.Portal.ToolTip.show(event,this,'<font size=1><alepo-core:message key="TT_PASSWORD"/></font>')" value=""/></alepo-core:div>
        </alepo-core:div>
        <alepo-core:div class="col-md-12 pb-2" dependson="password">
          <alepo-core:div class="row"><label><alepo-core:message key="CONFIRM_PASSWORD" /><font color="red">*</font></label></alepo-core:div>
          <alepo-core:div class="row"><input class="alepo-customtag-element w-100 required" type="password"	name="confirmPassword" autocomplete="off"   id="confirmPasswordId" onblur="chkPWD();"
            onmouseover="Liferay.Portal.ToolTip.show(event,this,'<font size=1><alepo-core:message key="TT_CONFIRM_PASSWORD"/></font>')" /></alepo-core:div>
        </alepo-core:div>
        <alepo-core:div class="col-md-12 pb-2" dependson="forcePassword">
          <alepo-core:div class="row"><label><alepo-core:message key="BYPASS_PASSWORD_POLICY" /></label></alepo-core:div>
          <alepo-core:div class="row">
            <select class="alepo-customtag-element w-100"   name="forcePassword" id="forcePassword" >
              <option value="1" selected="selected">Yes</option>
              <option value="0">No</option>
            </select>
          </alepo-core:div>
        </alepo-core:div>
        <alepo-core:div class="col-md-12 pb-2" dependson="forceChangePassword">
          <alepo-core:div class="row"><label> <alepo-core:message key="FORCE_PASSWORD_CHANGE" /></label></alepo-core:div>
          <alepo-core:div class="row">
            <select  class="alepo-customtag-element w-100"  name="forceChangePassword" >
              <option value="true" <%=users.isForceChangePassword() ? "selected" : "" %>>Enable</option>
              <option value="false" <%=!users.isForceChangePassword() ? "selected" : "" %>>Disable</option>
            </select>
          </alepo-core:div>
        </alepo-core:div>
        <alepo-core:div class="col-md-12 pb-2" dependson="operationcomment">
          <alepo-core:div class="row"><label><alepo-core:message key="Comments"/><font color="red">*</font></label>
          </alepo-core:div>
          <alepo-core:div class="row">
          <textarea name="operationcomment" class="w-100 required"  maxchars="750"></textarea>
          </alepo-core:div>
        </alepo-core:div>
      </alepo-core:div>
    <div class="actions alepo-card-footer p-2 mx-2">
      <alepo-core:submit id="update-button" onclick="return chkPWD()" class="submitbutton" iconClass="fa-solid fa-floppy-disk btn-icon" languageKey='UPDATE'/>
      <alepo-core:button class="cancel-button"  languageKey="CANCEL" iconClass="fa-solid fa-xmark btn-outline-icon" onClick="Liferay.Popup.close(this);"/> 
    </div>
  </form>
</div>
