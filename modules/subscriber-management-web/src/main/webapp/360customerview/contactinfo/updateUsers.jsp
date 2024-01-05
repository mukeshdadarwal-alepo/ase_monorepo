
<%@page import="javax.portlet.PortletURL"%>
<%@ include file="../../init.jsp" %>

<%

actionURL.setParameter("struts_action", "/ase/customerview_action");
actionURL.setParameter("CMD", "changePersonnelDetails");
actionURL.setParameter("ENTITY", SubscriberDetail.class.getName());
String formId=request.getParameter("formId");
String operationComment=request.getParameter("operationComment");
%>

<%@page import="com.alepo.product.ase.model.SubscriberDetail"%><script>
	
		$("#u1").click(function(){
				if($('#updateusers-fm').valid()){
				$("#<%=operationComment%>").val($("#operationComment").val());
				$('#<%=formId%>').submit();
				$('[name=popup-close]').click();
			}
			
		});
		
	
</script>

<form id="updateusers-fm" action="<%= actionURL %>"  method="POST">
	<br/>
	<table>
		<tr>
			<td><label>
					<liferay-ui:message key="Comments" />
					<font color="red">*</font>
				</label>
				<br/>
				<textarea id="operationComment" style="width:600px;" name="<portlet:namespace/>operationComment" maxlength="750"
										cols="100" rows="5" class="required"></textarea></td>
		</tr>
	</table>
	<br>
	<hr>
	<br>
	<div class="actions">
	<input id="u1" type="button" class="save-button"
		value="<liferay-ui:message key="UPDATE"/>">
	<input type="button" class="cancel-button" value="Cancel" onclick="Liferay.Popup.close(this);" name="popup-close">
	</div>
</fieldset>
</form>	