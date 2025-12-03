<%@ include file="../init.jsp" %>
<%
String recId = (String) request.getParameter("recId");
		if(recId==null){
			recId = (String) request.getAttribute("recId");
		}
 %>
 <% 	
	PortletURL editURL = renderResponse.createActionURL(); 
	String strutsPath = "/ase/accounthistory_action";
    editURL.setParameter("struts_action", strutsPath); 
    editURL.setParameter("CMD", "edit"); 
	editURL.setParameter("ENTITY", OperationsHistory.class.getName());
    editURL.setParameter("recId", recId);
    System.out.println("recid:-"+recId);
    String comments=OperationsHistoryLocalServiceUtil.getOperationsHistory(Long.parseLong(recId)).getOperationComment();
    

	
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
	action="<%=editURL.toString() %>" method="POST">
	<table class="taglib-search-iterator" WIDTH="100%">
		<tr align="left">
			<td>
			<input type="hidden" name="eventLogIndex" value="<%=recId %>"/>
			</td>
		</tr>
		<tr align="left">
			<td valign="top">
				<label>
					<liferay-ui:message key="EVENT_COMMENTS" />
					<font color="red">*</font>
				</label>
				<br/>
				<textarea name="<portlet:namespace/>operationComment" maxlength="500"
										cols="100" rows="5" class="required"><%=comments %></textarea>
			</td>
			
		</tr>
		</table>
		<br/><hr/><br/>
		<div class="actions">
				<button id="save-button" type="submit"><i class="fa-solid fa-floppy-disk btn-icon"></i><liferay-ui:message key="SAVE" />
				</button>
				<button id="cancel-button" type="button" onClick="Liferay.Popup.close(this);"><i class="fa-solid fa-xmark btn-outline-icon"></i>
				<liferay-ui:message key="CLOSE" />
				</button>
	</div>
</form>
</fieldset>