<%@page import="com.alepo.notification.processors.vo.Notification"%>
<%@page import="com.alepo.notification.processors.intf.EventProducerIntf"%>
<%@page import="com.alepo.notification.util.ClassFinder"%>
<%@page import="com.alepo.product.ase.model.EventType"%>

<%@page import="com.liferay.portal.kernel.log.Log"%>
<%@page import="com.liferay.portal.kernel.portlet.LiferayWindowState"%>
<%@ include file="../init.jsp" %>

<%
	//added ajax specific code
	String strutsActionPath = "/notify/eventtype_action";
	actionURL.setParameter("struts_action", strutsActionPath);
	//actionURL.setParameter("CMD", "process");
	actionURL.setParameter("ENTITY", EventType.class.getName());	
	
	
	Set eventTypeClasses = new ClassFinder().findSubclasses("com.alepo.notification",Notification.class.getName());

%>
	
<script type="text/javascript">
	// Ajax function for duplicacy check
	
	
	jQuery(document).ready(function() {		
		$('#variables-fm').ajaxForm({
			dataType: 'json',
			beforeSubmit: function(){				
				$('.response').remove();
				if($('#variables-fm').valid()){
					$('[type=submit]').attr("disabled","disabled");
					return true;
				}
				return false;
			}, 
		    success:    function(data) { 
		    	
		    	oTableevent.fnDraw(false);
		    	$('[type=submit]').removeAttr("disabled");
		    	if(data.statusCode == 0){
		    		resetTemplateForm();
					$("#variables-fm").before('<span class="response portlet-msg-success"> '+ data.statusText +' </span>');
		    	}
		    	else{
		    		$('#variables-fm').before('<span class="response portlet-msg-error"> '+ getResponseMessageWithCovertedCode(data) +' </span>');
		    	}
		    	$('.response').fadeOut(10000);
			},
			error: function(data)
			{
				$('[type=submit]').removeAttr("disabled");
				$('#variables-fm').before('<span class="response portlet-msg-error"> Failed to Process Request </span>');
			}
		});		
	});
	
</script> 
	


<form id="variables-fm" class="crudform" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
		
	<table class="taglib-search-iterator" style="width: 50%">
		<tr>
			<td><label><liferay-ui:message key="TYPENAME"/> <font color="red">*</font></label> </td>
			<td><input type="text" name="<portlet:namespace/>typename"  class="required"></td>
		</tr>	
		
		<tr>
			<td><label><liferay-ui:message key="CLASS"/> <font color="red">*</font></label> </td>
			<% 
				if(eventTypeClasses.size()>0){
			%>
			<td><select name="<portlet:namespace/>classname" class="required selectClass" >
				<option value=""><liferay-ui:message key="SELECT"/></option>
				<% for(Object className :eventTypeClasses){ 
					String simpleClassName = String.valueOf(className);
					simpleClassName = simpleClassName.substring(simpleClassName.lastIndexOf(".")+1);
					
					simpleClassName = simpleClassName.replaceAll(
						      String.format("%s|%s|%s",
						         "(?<=[A-Z])(?=[A-Z][a-z])",
						         "(?<=[^A-Z])(?=[A-Z])",
						         "(?<=[A-Za-z])(?=[^A-Za-z])"
						      ),
						      " "
						   );
					
				%>
					<option value="<%=className+"" %>"><%=String.valueOf(simpleClassName)%></option>
				<% } %>
			</select></td>
			<% }else{ %>
			<td><input type="text" name="<portlet:namespace/>classname" class="required"></td>
			<% } %>
		</tr>
		<tr>
			<td><label><liferay-ui:message key="ISHTML"/></label></td>
			<td>
				<input type="radio" name="<portlet:namespace/>htmlcontents" value="1" checked="checked"/> Yes 
				<input type="radio" name="<portlet:namespace/>htmlcontents" value="0" /> No
			</td>			
		</tr>	
		<tr>
			<td><label><liferay-ui:message key="FIELDS_CONFIG"/></label></td>
			<td><textarea name="<portlet:namespace/>fieldconfig" class="description"  class="required"  ></textarea></td>
		</tr>		
	</table>
	<br/>
	<hr/>
	<br/>
	<input type="submit" id="save-button" class="add-button" value="Save" />
	<input type="hidden" id="eventtypeid" name="<portlet:namespace/>eventtypeid" value="" />
	<input type="hidden"  name="<portlet:namespace/>uniqueCheckColumns" value="typename" />
	<input type="hidden"  name="<portlet:namespace/>CMD" value="addNotificationEventType" />
	
	<input id="reset-button" type="reset" value="Reset" onClick="resetTemplateForm()">	
			
</form>
