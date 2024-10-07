<%@page import="com.alepo.se.administrator.utils.CommonUtils"%>
<%@page import="com.liferay.portal.kernel.util.GetterUtil"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@ include file="../init.jsp"%>
<%@page import="com.liferay.portal.kernel.log.LogFactoryUtil"%>
<%@page import="com.liferay.portal.kernel.log.Log"%>
<%
long recId = GetterUtil.getLong(request.getParameter("recId"));
ServerNode record = null;
String serverNodesTableIdentifier = request.getParameter("serverNodesTableIdentifier");
PortletURL createURL = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.ACTION_PHASE);
createURL.setParameter("ENTITY", ServerNode.class.getName());
String mode = "view";

if(recId!=0L){
	createURL.setParameter("CMD", "updateServerNode");
	record = ServerNodeLocalServiceUtil.getServerNode(recId);
	mode = "edit";
}else{
	createURL.setParameter("CMD", "addServerNode");
	record = ServerNodeLocalServiceUtil.createServerNode(0L);
	mode = "add";
}
createURL.setParameter("generatePrimaryKey", String.valueOf(false));

PortletURL renderEdit = PortletURLFactoryUtil.create(request, themeDisplay.getPortletDisplay().getId(), themeDisplay.getPlid(), PortletRequest.RENDER_PHASE);
	renderEdit.setParameter("mvcPath", "/servernodes/view.jsp");
	renderEdit.setParameter("CMD", "view");
	renderEdit.setWindowState(LiferayWindowState.NORMAL);
%>
<alepo-core:div class="card">
   <form id="<%=mode%>_alepo-servernodes-fm" name="<portlet:namespace/>fm" action="<%=createURL%>"	method="POST">
           <h4 class="alepo-card-header generic-text-color"> <alepo-core:message key="SERVERNODES_INFORMATION"/></h4>
           <alepo-core:div class="alepo-card-body">
               <div class="row px-2">
                   <div class="col-md-6 pb-2">
                       <label><liferay-ui:message key="SERVERNODES_SERVERNAME"/><font color="red">*</font></label>
                       <input type="text" size="30" name="<portlet:namespace/>serverName" class="required" maxlength="180" value="<%=GetterUtil.getString(record.getServerName()) %>">
                   </div>
                   <div class="col-md-6 pb-2">
                       <label><liferay-ui:message key="NASCONFIG_NAS_SECRET"/><font color="red">*</font></label>
                       <input type="password" size="30" name="<portlet:namespace/>secret" id="nasSecretId<%=mode%>" value="<%=GetterUtil.getString(record.getSecret()) %>" class="required">
                   </div>
               </div>
               <div class="row px-2">
                   <div class="col-md-6 pb-2">
                       <label><liferay-ui:message key="SERVERNODES_IP"/><font color="red">*</font></label>
                       <input type="text" size="30" name="<portlet:namespace/>dummyip" <%=record.getPort()!=0? " readonly=readonly ":"" %> value="<%=record.getPort()==0?"":String.valueOf(CommonUtils.getInstance().convertIpToString(record.getServerIp())) %>" class="ipAddress required">
                       <input type="hidden" name="<portlet:namespace/>serverIp" value="<%=record.getServerIp() %>">
                   </div>

                   <div class="col-md-6 pb-2">
                       <label><liferay-ui:message key="NASCONFIG_CONFIRM_SECRET"/><font color="red">*</font></label>
                       <input type="password" size="30" value="<%=GetterUtil.getString(record.getSecret()) %>" name="<portlet:namespace/>nasConfirmSecret" id="nasConfirmSecretId<%=mode%>" equalTo="#nasSecretId<%=mode%>" class="required">
                   </div>
               </div>
               <div class="row px-2">
                   <div class="col-md-6 pb-2">
                       <label><liferay-ui:message key="SERVERNODES_PORT"/><font color="red">*</font></label>
                       <input type="text" size="30" name="<portlet:namespace/>port" class="required digits" maxlength="10" value="<%=record.getPort()==0?"":record.getPort() %>">
                   </div>
               </div>
           </alepo-core:div>
           <div class="actions alepo-card-footer p-3 mx-2">
            <button class="save-button" type="submit" onclick="copyServerNodeIp('<%=mode%>_alepo-servernodes-fm')"><i class="fa-solid fa-floppy-disk btn-icon"></i><liferay-ui:message key="SAVE" />
            </button>
            <button class="reset-button" type="reset" onclick="resetForm('<%=mode%>_alepo-servernodes-fm');"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i><liferay-ui:message key="RESET" />
            </button>
            <input type="hidden" name="<portlet:namespace/>uniqueCheckColumns" value="serverIp,serverName">
            <% if(mode.equals("edit")) { %>
            <button id="cancel-button" type="button" onClick="Liferay.Popup.close(this)"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL" />
            </button>
              <%} %>
           </div>
   </form>
</alepo-core:div>
<script type="text/javascript">
    $(document).ready(function() {
        var frm ='<%=mode%>_alepo-servernodes-fm';
        makeAjaxSubmit(frm , false, true);
    });
    function onSuccessExecute(data){
        console.log('onSuccessExecute redraw...');
        <% if(mode.equals("edit")){%>
        parent.window['<%=serverNodesTableIdentifier%>'].draw(true);
        Liferay.Popup.close();
        <%}%>
    }

    function copyServerNodeIp(formId){
        var ipAddress = $('#' + formId).find('[name=<portlet:namespace/>dummyip]').val();
        $('#' + formId).find('[name=<portlet:namespace/>serverIp]').val('[ip]' + ipAddress);
    }
</script>