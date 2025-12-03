<%@ include file="../init.jsp" %>

<%
	//added ajax specific code
	String strutsActionPath = "/notify/eventtype_action";
	actionURL.setParameter("struts_action", strutsActionPath);
	//actionURL.setParameter("CMD", "process");
	actionURL.setParameter("ENTITY", EventType.class.getName());	
	
	
	Set eventTypeClasses = new ClassFinder().findSubclasses("com.alepo.notification",Notification.class);

%>
<script type="text/javascript">
	// Ajax function for duplicacy check
	
	
	jQuery(document).ready(function() {		
		$('#variables-fm').ajaxForm({
			dataType: 'json',
			beforeSubmit: function(){		
				checkUserLoggedStatus(); //checking login status before proceeding
				$('.response').remove();
				if($('#variables-fm').valid()){
					$('[type=submit]').attr("disabled","disabled");
					return true;
				}
				return false;
			}, 
		    success:    function(data) { 
		    	
		    	$('[type=submit]').removeAttr("disabled");
		    	if(isSucceeded(data.statusCode)){
		    		resetTemplateForm();
					showSuccessAlert('#variables-fm',data.statusText);
		    	}
		    	else{
                    showErrorAlert($('#variables-fm'), data.statusText);
		    	}
		    	$('.response').fadeOut(10000);
		    	oTableEventType.draw(true);
			},
			error: function(data)
			{
				$('[type=submit]').removeAttr("disabled");
				showErrorAlert($('#variables-fm'), " Failed to Process Request ");
			}
		});		
	});
	
</script> 

<div class="card">
<form id="variables-fm" class="crudform" name="<portlet:namespace/>fm" action="<%= actionURL %>" method="POST">
  <h4 class="alepo-card-header generic-text-color">Event Types</h4>
	<div class="alepo-card-body">
		<div class="row px-4">
			<div class="col-md-6 pb-2" >
				<div class="row">
					<label><liferay-ui:message key="TYPENAME"/> <font color="red">*</font></label> 
				</div>
				<div class="row">
					<input type="text" name="<portlet:namespace/>typename"  class="required">
				</div>
			</div>
			<div class="col-md-6 pb-2" >
				<div class="row">
					<label><liferay-ui:message key="CLASS"/> <font color="red">*</font></label> 
				</div>
				<% 
				if(eventTypeClasses.size()>0){
				%>
				<div class="row">
					<select name="<portlet:namespace/>classname" class="required selectClass" >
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
			</select>
				</div>
				<% }else{ %>
				<div class="row">
					<input type="text" name="<portlet:namespace/>classname" class="required">
				</div>
				<% } %>
			</div>
			
			<div class="col-md-6 pb-2" >
				<div class="row">
					<label><liferay-ui:message key="FIELDS_CONFIG"/></label>
				</div>
				<div class="row">
					<textarea name="<portlet:namespace/>fieldconfig" class="description mulsel-ht-70"  ></textarea>
				</div>
			</div>
			
			<div class="col-md-6 pb-2 pt-4" >
				<div class="row">
					<label><liferay-ui:message key="ISHTML"/></label>
					<label><input type="radio" name="<portlet:namespace/>htmlcontents" value="1" checked="checked" class="ml-3"/> <span class="radio-text">Yes</span> </label>
					<label><input type="radio" name="<portlet:namespace/>htmlcontents" value="0" class="ml-3"/><span class="radio-text">No</span> </label>
				</div>
			</div>
			
		</div>
	</div>
	<div class="actions alepo-card-footer mx-2">
		<button class="add-button"  id="save-button" type="submit"><i class="fa-solid fa-floppy-disk btn-icon"></i><liferay-ui:message key="SAVE" />
		</button>
		<input type="hidden" id="eventtypeid" name="<portlet:namespace/>eventtypeid" value="" />
		<input type="hidden"  name="<portlet:namespace/>uniqueCheckColumns" value="typename" />
		<input type="hidden"  name="<portlet:namespace/>CMD" value="addNotificationEventType" />	
		<button id="reset-button" type="reset" onClick="resetTemplateForm()"><i class="fa-solid fa-arrows-rotate btn-outline-icon"></i><liferay-ui:message key="RESET" />
		</button>
	</div>
</form>
</div>
