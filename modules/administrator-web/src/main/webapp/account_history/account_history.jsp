<%@ include file="../init.jsp"%>
<%
String operationsEventIndex = (String) request.getParameter("operationsEventIndex");
		if(operationsEventIndex==null){
			operationsEventIndex = (String) request.getAttribute("operationsEventIndex");
		}
 %>
 <% 	
	PortletURL addURL = renderResponse.createActionURL(); 
    addURL.setParameter("struts_action", "/ase/accounthistory_action"); 
    addURL.setParameter("CMD", "process"); 
	addURL.setParameter("ENTITY", OperationsHistory.class.getName());
    

	
 %>
 <script type="text/javascript">
jQuery(document).ready(function() {
	 makeAjaxSubmit('event-fm', false, true);
 });
function onSuccessExecute(data){
	oTablehistoryLog.fnDraw(true);
}
 </script>
 
 <fieldset>
<form id="event-fm" name="<portlet:namespace/>fm"
	action="<%=addURL.toString() %>" method="POST">
	<table class="taglib-search-iterator" WIDTH="100%">
	
		<input type="hidden" name="<portlet:namespace/>eventLogIndex" value="0" /><br/>
		<input type="hidden" name="<portlet:namespace/>operationsEventIndex" value="<%=operationsEventIndex %>" /><br/>
		<input type="hidden" name="<portlet:namespace/>source" value="Customer Care" /><br/>
		<input type="hidden" name="<portlet:namespace/>updateSummary" value="" /><br/>
		<%
		DateFormat df=new SimpleDateFormat(ConfUtil.get("admin.date.format")+" "+ConfUtil.get("admin.time.format"));
		 %>
		<input type="hidden" name="<portlet:namespace/>eventDate" value="<%=AjaxHelper.getCurrentDateTimeAsString() %>" /><br/>
		<% String userIndex= request.getParameter("userIndex");
		if(userIndex==null)
		userIndex=String.valueOf(sessionInstance.getAttribute(RoleBasedAccessConstants.LOGGEDINUSERINDEX));
		System.out.println("User Index in account history ="+userIndex);
		%>
		<input type="hidden" name="<portlet:namespace/>userIndex" value="<%=userIndex %>" /><br/>
		<input type="hidden" name="<portlet:namespace/>operatorID" value="<%=sessionInstance.getAttribute(RoleBasedAccessConstants.LOGGEDINUSER) %>" /><br/>
		
		<tr align="left">
			<td valign="top">
				<label>
					<liferay-ui:message key="EVENT_COMMENTS"/>
					<font color="red">*</font>:
				</label>
				<br/>
				<textarea name="<portlet:namespace/>operationComment" maxlength="500"
										cols="100" rows="5" class="required"></textarea>
			</td>
			
		</tr>
		</table>
		<br/><hr/><br/>
		<div class="actions">
				<button type="submit" id="save-button"><i class="fa-solid fa-floppy-disk btn-icon"></i><liferay-ui:message key="SAVE" />
				</button>
				<button type="button" class="cancel-button" onclick="closePopup()"><i class="fa-solid fa-xmark btn-outline-icon"></i><liferay-ui:message key="CANCEL" />
				</button>
		</div>
</form>
</fieldset>