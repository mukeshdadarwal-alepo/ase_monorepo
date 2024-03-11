<%@page import="com.alepo.se.administrator.service.OperationsEventLocalServiceUtil"%>
<jsp:directive.page isELIgnored="false"/>
<jsp:directive.include file="../init.jsp"/>

<%
	
	String roleRequestName = GetterUtil.getString(request.getParameter("roleName"));
	Map<Long, String> applicationRoleMap = RoleBasedAccessUtility.getInstance().getRoleMap();
	long recId = ParamUtil.getLong(request, "recId");
	OperationsEvent event = null;
	if(recId == 0)
	{
	    event = OperationsEventLocalServiceUtil.createOperationsEvent(recId);
	    actionURL.setParameter("CMD", "addOperationEvent");	
	}
	else
	{
	    event = OperationsEventLocalServiceUtil.getOperationsEvent(recId);
	    actionURL.setParameter("CMD", "updateOperationEvent");
	}
	
	request.setAttribute("event", event);
	long plidVal = LayoutLocalServiceUtil.getDefaultPlid(layout.getGroupId(),true,"rolelimits_WAR_liferayextension");
	PortletURL renderManageRBA2 =PortletURLFactoryUtil.create(request, "rolelimits_WAR_liferayextension",plidVal, PortletRequest.RENDER_PHASE);
	renderManageRBA2.setParameter("mvcPath", "/imposerestriction/imposerestriction_rolelimit.jsp");
	renderManageRBA2.setWindowState(LiferayWindowState.EXCLUSIVE);
	renderManageRBA2.setParameter("recId",String.valueOf(recId));
%>
 
<script type="text/javascript">
	jQuery(document).ready(function() {	
		makeAjaxSubmit('roleconfig', <%= (recId == 0) %>, true);	
		displayPage('<%=renderManageRBA2%>','role-limits-panel');
	});
</script>

<div class="card">
<form  id="roleconfig" action="<%=actionURL%>" method="POST">
  <input type="hidden" id="operationsEventIndex"  name="operationsEventIndex" value="${event.operationsEventIndex}" />				
  <h4 class="alepo-card-header generic-text-color"><alepo-core:message key="ROLE_CONFIGURATION"/></h4>
	<div class="alepo-card-body">
		<div class="row px-4">
			<div class="col-md-6 pb-2">
				<div class="row">
					<label><alepo-core:message key="OPERATION"/><font style="color:red">*</font></label> 
				</div>
				<div class="row">
					<alepo-core:input type="text" id="commandName"  name="commandName" readonly="readonly" value="${event.commandName}" />
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row">
					<label><alepo-core:message key="DISPLAY_NAME"/></label>
				</div>
				<div class="row">
					<alepo-core:input type="text" id="disEventName" name="displayEventName" value="${event.displayEventName}" />
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row">
				<label><alepo-core:message key="FIELDPERMISSIONKEY"/></label>
				</div>
				<div class="row">
					<alepo-core:input type="text"   name="fieldPermissionKey" value="${event.fieldPermissionKey}" /><br/>
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row">
					<label><alepo-core:message key="IS_RELATIVE"/></label>
				</div>
				<div class="row">
					<select  name="relative">
						<option value="true" <%=event.isRelative()?"selected='selected'":"" %>>The time of event</option>
						<option value="false" <%=!event.isRelative()?"selected='selected'":"" %>>Start of the Day/Week/Month</option>
					</select>
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row">
					<alepo-core:check  id="rollBackSupported" dependson="rollBackSupported"   checked="${event.rollBackSupported eq true}" name="rollBackSupported" />
					<label><alepo-core:message key="ROLLBACKSUPPORTED"/></label>
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row">
					<alepo-core:check  id="operationHistorySupported" dependson="operationHistorySupported"   checked="${event.operationHistorySupported eq true}"  name="operationHistorySupported" />
					<label><alepo-core:message key="OPERATIONHISTORYSUPPORTED"/></label>
				</div>
			</div>
			<div class="col-md-6 pb-2">
				<div class="row">
					<label><alepo-core:message key="FIELDSALLOWEDTOUPDATE"/></label>
				</div>
				<div class="row">
					<alepo-core:textarea  id="fieldsUpdated" dependson="fieldsUpdated"  name="fieldsUpdated">${event.fieldsUpdated}</alepo-core:textarea>
				</div>
			</div>
		</div>
	</div>
	<div class="actions alepo-card-footer p-3 mx-2">
		<input type="submit" class="save-button" value="<alepo-core:message key="UPDATE" />" /> 		
		<input type="button" class="cancel-button"  value="<alepo-core:message key="CANCEL" />" onclick="oTableOperationEvents_cancelPage()">
	</div>
</form>
</div>
</div>

<div id="role-limits-panel"></div>
