


<%@ include file="../init.jsp"%>

<%	
	actionURL.setParameter("ENTITY", SystemUserExtended.class.getName());
	actionURL.setParameter("CMD", "processChangePassword");
	
	User selectedUser = PortalUtil.getSelectedUser(renderRequest,false);
	boolean myaccount = ParamUtil.getBoolean(request,"myaccount");
%>
<script type="text/javascript">
 jQuery(document).ready(function() {
	 makeAjaxSubmit('alepo-changePassword-fm', true, false);
 });
</script>

	
    <div class="card">
        <form id="alepo-changePassword-fm" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
            <h4 class="alepo-card-header generic-text-color">
                <fieldset>
                    <input type="hidden" name="<portlet:namespace/>p_u_i_d" value="<%=selectedUser.getUserId() %>" />
                    <div class="taglib-search-iterator row px-4">
                        <div class="col-md-6 pb-2">
                            <div class="row"><label><liferay-ui:message key="SYSUSERPASSWORD" /><font color="red">*</font></label></div>
                            <div class="row"><input type="password"  id="nasSecretId"  name="<portlet:namespace/>password" autocomplete="off"  style="width: 200px;" class="required " value=""/></div>
                        </div>
                        <div class="col-md-6 pb-2">
                            <div class="row"><label><liferay-ui:message key="SYSUSERCONFIRMPASSWORD" /><font color="red">*</font></label></div>
                            <div class="row"><input type="password" id="confirmPassword" equalTo="#nasSecretId"	name="<portlet:namespace/>confirmPassword" autocomplete="off"  style="width: 200px;"  class="required" /></div>
                        </div>
                        <% if(!myaccount){ %>
                        <div class="col-md-6 pb-2">
                            <div class="row" colspan="2"><input type="checkbox" id="systemUserPasswordReset" name="<portlet:namespace/>passwordReset" /> <span><b><liferay-ui:message key="SYSUSERRESETPASSWORD" /></b></span></div>				
                        </div>
                        <% } %>
                    </div>
                </fieldset>
            </h4>
            <div class="alepo-card-body">
                <hr>
                <div class="actions alepo-card-footer p-3 mx-2"> 
                    <input type="submit" id="update-button" value="<liferay-ui:message key="UPDATE"/>" />
                    <input type="button" class="cancel-button" onclick="Liferay.Popup.close(this);" value="<liferay-ui:message key="CANCEL"/>" />
                </div>
            </div>
        </form>
    </div>
